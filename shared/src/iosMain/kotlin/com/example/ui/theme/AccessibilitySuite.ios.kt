/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

/**
 * iOS actual for [rememberSystemAccessibilityState].
 *
 * Returns baseline accessibility tokens cleanly inside KMP SharedKit without forcing fragile
 * UIKit notification bridges onto Swift hosts that didn't ask for them yet.
 */
@Composable
actual fun rememberSystemAccessibilityState(): SystemAccessibilityState {
    return remember { SystemAccessibilityState() }
}
