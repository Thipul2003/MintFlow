package com.mintflow.personal.data

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.mintflow.personal.model.Transaction
import androidx.core.content.edit
import com.mintflow.personal.model.Budget
import com.mintflow.personal.model.Category

object PrefsHelper {
    private const val PREF_NAME = "mint_flow_prefs"
    private const val USER = "user"
    private const val MONTHS = "months"
    private const val CATEGORIES = "categories"
    private const val BUDGET = "categoryBudget"
    private const val TRANSACTIONS = "transactions"
    private const val SELECTED_COUNTRY = "selected_country"
    private const val BUDGET_NOTIFY = "budget_notify"
    private const val REMINDER_NOTIFY = "reminder_notify"
    private const val SELECTED_COUNTRY_SYMBOL = "selected_country_symbol"

    fun saveUser(context: Context, user: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit() { putString(USER, user) }
    }

    fun saveSelectedCountry(context: Context, countryCode: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit() { putString(SELECTED_COUNTRY, countryCode) }
    }

    fun saveBudgetNotificationStatus(context: Context, status: Boolean) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit() { putBoolean(BUDGET_NOTIFY, status) }
    }

    fun saveReminderStatus(context: Context, status: Boolean) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit() { putBoolean(REMINDER_NOTIFY, status) }
    }

    fun saveSelectedCountrySymbol(context: Context, countrySymbol: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit() { putString(SELECTED_COUNTRY_SYMBOL, countrySymbol) }
    }

    fun saveTransactions(context: Context, transactionList: List<Transaction>) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit() {
            val gson = Gson()
            val json = gson.toJson(transactionList)
            putString(TRANSACTIONS, json)
        }
    }

    fun saveCategoryBudgets(context: Context, budgets: List<Budget>) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit() {
            val json = Gson().toJson(budgets)
            putString(BUDGET, json)
        }
    }

    fun saveCategories(context: Context, categoryList: List<Category>) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit() {
            val gson = Gson()
            val json = gson.toJson(categoryList)
            putString(CATEGORIES, json)
        }
    }

    fun saveMonths(context: Context, monthList: List<String>) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit() {
            val gson = Gson()
            val json = gson.toJson(monthList)
            putString(MONTHS, json)
        }
    }

    fun updateTransaction(context: Context, updatedTxn: Transaction) {
        val transactions = loadTransactions(context).toMutableList()
        val index = transactions.indexOfFirst { it.id == updatedTxn.id }
        if (index != -1) {
            transactions[index] = updatedTxn
            saveTransactions(context, transactions)
        }
    }

    fun updateAllBudgetSpent(context: Context) {
        // 1. load existing budgets
        val budgets = PrefsHelper.loadCategoryBudgets(context)

        // 2. load all transactions
        val allTxns = PrefsHelper.loadTransactions(context)

        // calendar instance to reuse
        val cal = android.icu.util.Calendar.getInstance()

        budgets.forEach { budget ->
            // sum matching expenses
            val spent = allTxns
                .asSequence()
                .filter { txn ->
                    if (txn.type != "Expense" || txn.category != budget.category) return@filter false

                    // set calendar to the transaction's date
                    cal.time = txn.date
                    val txnMonth = cal.get(android.icu.util.Calendar.MONTH)      // 0–11
                    val txnYear = cal.get(android.icu.util.Calendar.YEAR)

                    txnMonth == budget.month && txnYear == budget.year
                }
                .sumOf { it.price }

            budget.spent = spent
        }

        // 4. save budgets back
        PrefsHelper.saveCategoryBudgets(context, budgets)
    }

    fun getNotificationStatus(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(BUDGET_NOTIFY, false)
    }

    fun getReminderStatus(context: Context): Boolean {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getBoolean(REMINDER_NOTIFY, false)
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
        val json = sharedPreferences.getString(TRANSACTIONS, null)
        val type = object : TypeToken<MutableList<Transaction>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }

    fun loadCategories(context: Context): MutableList<Category> {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val gson = Gson()
        val json = sharedPreferences.getString(CATEGORIES, null)
        val type = object : TypeToken<MutableList<Category>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }

    fun loadMonths(context: Context): MutableList<String> {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val gson = Gson()
        val json = sharedPreferences.getString(MONTHS, null)
        val type = object : TypeToken<MutableList<String>>() {}.type
        return gson.fromJson(json, type) ?: mutableListOf()
    }


    fun loadCategoryBudgets(context: Context): MutableList<Budget> {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val json = prefs.getString(BUDGET, null)
        val type = object : TypeToken<MutableList<Budget>>() {}.type
        return Gson().fromJson(json, type) ?: mutableListOf()
    }


    fun removeUser(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit() { remove(USER) }
    }

}