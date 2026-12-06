/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import java.awt.Toolkit

/**
 * Desktop JVM actual for [rememberSystemAccessibilityState].
 *
 * Politely asks AWT if Windows High Contrast is enabled and avoids crashing on Linux/macOS where
 * `win.highContrast.on` returns null like it doesn't care.
 */
@Composable
actual fun rememberSystemAccessibilityState(): SystemAccessibilityState {
    return remember {
        val highContrast = runCatching {
            val raw = Toolkit.getDefaultToolkit().getDesktopProperty("win.highContrast.on")
            raw == true
        }.getOrDefault(false)
        SystemAccessibilityState(highContrastText = highContrast)
    }
}
