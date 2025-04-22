package com.mintflow.personal.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mintflow.personal.model.Transaction

object PrefsHelper {
    private const val PREF_NAME = "mint_flow_prefs"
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

    fun saveTransactions(context: Context, transactionList: List<Transaction>) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        val gson = Gson()
        val json = gson.toJson(transactionList)
        editor.putString("transactions", json)
        editor.apply()
    }

    fun updateTransaction(context: Context, updatedTxn: Transaction) {
        val transactions = loadTransactions(context).toMutableList()
        val index = transactions.indexOfFirst { it.id == updatedTxn.id }
        if (index != -1) {
            transactions[index] = updatedTxn
            saveTransactions(context, transactions)
        }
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

    fun loadTransactions(context: Context): MutableList<Transaction> {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val gson = Gson()
        val json = sharedPreferences.getString("transactions", null)
        val type = object : TypeToken<MutableList<Transaction>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }


    fun removeUser(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().remove(USER).apply()
    }

}