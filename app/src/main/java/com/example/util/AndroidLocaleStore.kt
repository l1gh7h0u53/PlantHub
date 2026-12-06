/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */
package com.example.util

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import android.view.View
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.AppStringsRegistry
import com.example.i18n.detectDeviceAppLanguage
import java.util.Locale

/**
 * SharedPreferences-backed store and OS locale synchronizer for PlantHub's active [AppLanguage].
 *
 * Compose's `LocalLayoutDirection` only mirrors Compose containers — Android's `Toast`,
 * `BiometricPrompt`, permission dialogs, and resource configurations happily stay LTR unless we
 * also push the selected locale and layout direction down into [Locale.setDefault],
 * [Configuration], and the Activity `decorView`.
 */
object AndroidLocaleStore {
    private const val PREFS_NAME = "planthub_prefs"
    const val KEY_APP_LANGUAGE = "key_app_language"

    /**
     * Loads the user's persisted [AppLanguage], falling back cleanly to the current device locale
     * on fresh installations so users aren't greeted in English by surprise.
     */
    fun loadLanguage(context: Context): AppLanguage {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val saved = prefs.getString(KEY_APP_LANGUAGE, null)
        return AppLanguage.fromPersistedKey(saved) ?: detectDeviceAppLanguage()
    }

    /**
     * Persists [language] synchronously/async into SharedPreferences and updates the JVM default
     * [Locale] so system formatters and notifications react immediately.
     */
    fun saveLanguage(context: Context, language: AppLanguage) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_APP_LANGUAGE, language.bcp47Tag).apply()
        syncRuntimeLocale(language)
    }

    /**
     * Convenience resolver returning both the active [AppLanguage] and its [AppStrings] table
     * for non-Composable contexts such as foreground services, broadcast receivers, and Toasts.
     */
    fun resolve(context: Context): Pair<AppLanguage, AppStrings> {
        val language = loadLanguage(context)
        return language to AppStringsRegistry.forLanguage(language)
    }

    /**
     * Builds the Java [Locale] corresponding to [language] (without stripping script hints).
     */
    fun toJavaLocale(language: AppLanguage): Locale = Locale.forLanguageTag(language.bcp47Tag)

    /**
     * Updates [Locale.setDefault] so Android system components and standard library helpers agree
     * on the active language.
     */
    fun syncRuntimeLocale(language: AppLanguage) {
        val target = toJavaLocale(language)
        if (Locale.getDefault() != target) {
            Locale.setDefault(target)
        }
    }

    /**
     * Produces a cloned [Configuration] carrying [language]'s locale and native `layoutDirection`
     * for Compose `LocalConfiguration` without clobbering `LocalContext` (which must remain the
     * host `FragmentActivity` so `BiometricPrompt` and `FLAG_SECURE` keep working).
     */
    fun buildLocalizedConfiguration(base: Configuration, language: AppLanguage): Configuration {
        val targetLocale = toJavaLocale(language)
        return Configuration(base).apply {
            setLocale(targetLocale)
            setLayoutDirection(targetLocale)
        }
    }

    /**
     * Pushes [language]'s locale and layout direction onto the host [Activity] window so native
     * Android Toasts, system dialogs, permission prompts, and BiometricPrompt switch to true RTL
     * or LTR immediately without tearing down the Activity.
     */
    @Suppress("DEPRECATION")
    fun applyLocaleToActivity(activity: Activity, language: AppLanguage) {
        syncRuntimeLocale(language)
        val resources = activity.resources
        val updatedConfig = buildLocalizedConfiguration(resources.configuration, language)
        resources.updateConfiguration(updatedConfig, resources.displayMetrics)
        activity.window?.decorView?.layoutDirection = if (language.isRtl) {
            View.LAYOUT_DIRECTION_RTL
        } else {
            View.LAYOUT_DIRECTION_LTR
        }
    }
}
