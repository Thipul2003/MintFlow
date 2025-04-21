package com.mintflow.personal.data

import android.content.Context

object PrefsHelper {
    private const val PREF_NAME = "my_app_prefs"
    private const val SELECTED_COUNTRY = "selected_country"
    private const val SELECTED_COUNTRY_SYMBOL = "selected_country_symbol"

    fun saveSelectedCountry(context: Context, countryCode: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(SELECTED_COUNTRY, countryCode).apply()
    }
    fun saveSelectedCountrySymbol(context: Context, countrySymbol: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(SELECTED_COUNTRY_SYMBOL, countrySymbol).apply()
    }

    fun getSelectedCountry(context: Context): String? {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(SELECTED_COUNTRY, null)
    }
}