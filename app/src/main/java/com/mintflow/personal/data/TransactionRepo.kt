package com.mintflow.personal.data

import com.mintflow.personal.model.Transaction

class TransactionRepo {
    private val transactionList = mutableListOf<Transaction>()

    fun addTransaction(transaction: Transaction) {
        transactionList.add(transaction)
    }

    fun getAllTransactions(): List<Transaction> {
        return transactionList
    }

    fun deleteTransaction(transaction: Transaction) {
        transactionList.remove(transaction)
    }

    fun clearAll() {
        transactionList.clear()
    }
}
