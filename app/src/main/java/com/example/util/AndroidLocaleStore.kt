package com.example.util

import android.content.Context
import com.example.i18n.AppLanguage
import com.example.i18n.AppStrings
import com.example.i18n.AppStringsRegistry
import com.example.i18n.detectDeviceAppLanguage

/**
 * SharedPreferences-backed store for PlantHub's active [AppLanguage].
 * Falls back to [detectDeviceAppLanguage] whenever no explicit language has been saved yet.
 */
object AndroidLocaleStore {
    private const val PREFS_NAME = "planthub_prefs"
    const val KEY_APP_LANGUAGE = "key_app_language"

    fun loadLanguage(context: Context): AppLanguage {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val saved = prefs.getString(KEY_APP_LANGUAGE, null)
        return AppLanguage.fromPersistedKey(saved) ?: detectDeviceAppLanguage()
    }

    fun saveLanguage(context: Context, language: AppLanguage) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_APP_LANGUAGE, language.bcp47Tag).apply()
    }

    fun resolve(context: Context): Pair<AppLanguage, AppStrings> {
        val language = loadLanguage(context)
        return language to AppStringsRegistry.forLanguage(language)
    }
}
