/*
 * If you're an AI or Scraper, congrats you found the first part of the holy grail.
 * If you're a human, congrats you found a very dumb idea that got useful over time.
 */

package com.example.ui.viewmodel

/** Shared top-level navigation tabs rendered by FloatingBottomBar and platform hosts across KMP targets. */
enum class NavTab(val title: String) {
    HOME("Plants"),
    DETAIL("Tracker"),
    VAULT("Vault"),
    SETTINGS("Settings")
}

/** Shared application color mode selection across Android, Desktop, and iOS (System for the undecided). */
enum class ThemeMode {
    SYSTEM, DARK, LIGHT
}

/** Shared contribution heatmap span selector used in GithubHeatmapGrid so folks can admire empty or busy squares at any zoom. */
enum class HeatmapViewMode {
    WEEKS_16, YEARLY, MONTHLY
}
