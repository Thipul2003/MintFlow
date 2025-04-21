package com.mintflow.personal.data

import android.content.Context

object PrefsHelper {
    private const val PREF_NAME = "my_app_prefs"
    private const val USER = "user"
    private const val SELECTED_COUNTRY = "selected_country"
    private const val SELECTED_COUNTRY_SYMBOL = "selected_country_symbol"

    fun saveUser(context: Context, user: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(USER, user).apply()
    }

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

    fun getSelectedCountrySymbol(context: Context): String? {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(SELECTED_COUNTRY_SYMBOL, null)
    }

    fun getUser(context: Context): String? {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(USER, null)
    }

    fun removeUser(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(USER).apply()

    }

}