package com.dev.groomi.shared.ui.darkmode

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class DarkModePreference(context: Context) {

    companion object {
        private const val PREF_NAME = "app_preferences"
        private const val KEY_DARK_MODE = "is_dark_mode"
    }

    val sharedPreferences: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    private val editor: SharedPreferences.Editor = sharedPreferences.edit()

    // MutableState to trigger recomposition in Jetpack Compose
    var isDarkMode by mutableStateOf(getDarkModePreference())

    // Listener for shared preferences
    private val preferenceChangeListener =
        SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
            if (key == KEY_DARK_MODE) {
                isDarkMode = getDarkModePreference()
            }
        }

    init {
        sharedPreferences.registerOnSharedPreferenceChangeListener(preferenceChangeListener)
    }

    /**
     * Save dark mode preference.
     */
    fun updateDarkMode(isDarkMode: Boolean) {
        editor.putBoolean(KEY_DARK_MODE, isDarkMode).apply()
    }

    /**
     * Retrieve the current dark mode preference.
     */
    private fun getDarkModePreference(): Boolean {
        return sharedPreferences.getBoolean(KEY_DARK_MODE, false)
    }

    /**
     * Clean up the listener to avoid memory leaks.
     */
    fun unregisterListener() {
        sharedPreferences.unregisterOnSharedPreferenceChangeListener(preferenceChangeListener)
    }
}

