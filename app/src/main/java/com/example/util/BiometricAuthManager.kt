/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.util

import android.content.Context
import android.content.ContextWrapper
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity

/** Honest assessment of whether this phone can actually scan your thumb or is pretending to. */
enum class BiometricAvailability {
    READY,
    NO_HARDWARE,
    HARDWARE_UNAVAILABLE,
    NONE_ENROLLED
}

/** Normalized outcomes from the system biometric sheet so callers don't memorize error codes. */
sealed interface BiometricAuthResult {
    data object Success : BiometricAuthResult
    data object Cancelled : BiometricAuthResult
    data class Error(val errorCode: Int, val message: String) : BiometricAuthResult
}

/**
 * Coordinates AndroidX [BiometricPrompt] authentication supporting fingerprint,
 * face unlock, and device credential fallback across API 24–36 — saving us from rolling
 * yet another dubious custom PIN screen.
 */
object BiometricAuthManager {

    /** Picks the broadest authenticator bitmask each Android API level won't throw IllegalArgumentException on. */
    private fun preferredAuthenticators(): Int {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            BiometricManager.Authenticators.BIOMETRIC_STRONG or
                BiometricManager.Authenticators.BIOMETRIC_WEAK or
                BiometricManager.Authenticators.DEVICE_CREDENTIAL
        } else {
            BiometricManager.Authenticators.BIOMETRIC_WEAK or
                BiometricManager.Authenticators.DEVICE_CREDENTIAL
        }
    }

    /** Probes biometric readiness, gracefully stepping down to legacy BIOMETRIC_WEAK on quirky OEM ROMs. */
    private fun resolveSupportedAuthenticators(context: Context): Pair<Int, Int> {
        val manager = BiometricManager.from(context)
        val preferred = preferredAuthenticators()
        val preferredStatus = manager.canAuthenticate(preferred)
        if (preferredStatus != BiometricManager.BIOMETRIC_ERROR_UNSUPPORTED) {
            return preferred to preferredStatus
        }
        val legacyBiometricOnly = BiometricManager.Authenticators.BIOMETRIC_WEAK
        val legacyStatus = manager.canAuthenticate(legacyBiometricOnly)
        return legacyBiometricOnly to legacyStatus
    }

    /** Maps raw [BiometricManager] status integers into an enum the UI can actually explain to humans. */
    fun checkAvailability(context: Context): BiometricAvailability {
        val (_, status) = resolveSupportedAuthenticators(context)
        return when (status) {
            BiometricManager.BIOMETRIC_SUCCESS -> BiometricAvailability.READY
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED -> BiometricAvailability.NONE_ENROLLED
            BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE -> BiometricAvailability.HARDWARE_UNAVAILABLE
            else -> BiometricAvailability.NO_HARDWARE
        }
    }

    /** Builds a system Settings intent to enroll a fingerprint/PIN because no one remembers where OEMs hide it. */
    fun createEnrollIntent(): Intent {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            Intent(Settings.ACTION_BIOMETRIC_ENROLL).apply {
                putExtra(Settings.EXTRA_BIOMETRIC_AUTHENTICATORS_ALLOWED, preferredAuthenticators())
            }
        } else {
            Intent(Settings.ACTION_SECURITY_SETTINGS)
        }
    }

    /** Unwraps nested [ContextWrapper] shells to rescue the host [FragmentActivity] BiometricPrompt demands. */
    fun Context.findFragmentActivity(): FragmentActivity? {
        var current: Context? = this
        while (current is ContextWrapper) {
            if (current is FragmentActivity) return current
            current = current.baseContext
        }
        return current as? FragmentActivity
    }

    /**
     * Fires the OS biometric prompt and translates callbacks into [BiometricAuthResult].
     * Always invokes [onBeforePrompt] first so the app doesn't re-lock itself the instant
     * Android pauses the activity to show its own system sheet.
     */
    fun authenticate(
        context: Context,
        title: String,
        subtitle: String,
        negativeButtonText: String,
        onBeforePrompt: () -> Unit = {},
        onResult: (BiometricAuthResult) -> Unit
    ) {
        val activity = context.findFragmentActivity()
        if (activity == null) {
            onResult(BiometricAuthResult.Error(-1, "No FragmentActivity host available"))
            return
        }

        val (authenticators, status) = resolveSupportedAuthenticators(context)
        if (status != BiometricManager.BIOMETRIC_SUCCESS) {
            onResult(BiometricAuthResult.Error(status, "Biometric authentication unavailable ($status)"))
            return
        }

        val executor = ContextCompat.getMainExecutor(activity)
        val prompt = BiometricPrompt(
            activity,
            executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    onResult(BiometricAuthResult.Success)
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    if (
                        errorCode == BiometricPrompt.ERROR_USER_CANCELED ||
                        errorCode == BiometricPrompt.ERROR_NEGATIVE_BUTTON ||
                        errorCode == BiometricPrompt.ERROR_CANCELED
                    ) {
                        onResult(BiometricAuthResult.Cancelled)
                    } else {
                        onResult(BiometricAuthResult.Error(errorCode, errString.toString()))
                    }
                }
            }
        )

        val builder = BiometricPrompt.PromptInfo.Builder()
            .setTitle(title)
            .setSubtitle(subtitle)
            .setConfirmationRequired(false)
            .setAllowedAuthenticators(authenticators)

        // DEVICE_CREDENTIAL cannot be combined with setNegativeButtonText
        val allowsDeviceCredential =
            (authenticators and BiometricManager.Authenticators.DEVICE_CREDENTIAL) != 0
        if (!allowsDeviceCredential) {
            builder.setNegativeButtonText(negativeButtonText)
        }

        onBeforePrompt()
        prompt.authenticate(builder.build())
    }
}
