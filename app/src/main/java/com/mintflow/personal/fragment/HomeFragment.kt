package com.mintflow.personal.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.mintflow.personal.R
import com.mintflow.personal.adapter.TransactionAdapter
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.model.Transaction
import com.mintflow.personal.model.User
import java.util.Calendar
import java.util.Date

class HomeFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val context = view.context;
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        val name = view.findViewById<TextView>(R.id.textView6)
        val welcomeText = view.findViewById<TextView>(R.id.textView8)
        val balanceText = view.findViewById<TextView>(R.id.textView10)
        val incomeText = view.findViewById<TextView>(R.id.textView11)
        val expenseText = view.findViewById<TextView>(R.id.textView13)

        val userJson = PrefsHelper.getUser(context)
        val currency = PrefsHelper.getSelectedCountrySymbol(context)
        val user = Gson().fromJson(userJson, User::class.java)

        val calendar = Calendar.getInstance()
        val hour = calendar.get(Calendar.HOUR_OF_DAY)
        val period = getTimePeriod(hour)
        welcomeText.text = "Good $period,"
        balanceText.text = currency + " 2548.00"
        incomeText.text = currency + " 1840.00"
        expenseText.text = currency + " 284.00"



        name.text = user.fullName

        val transactions: MutableList<Transaction> = mutableListOf()

        transactions.add(
            Transaction(
                "1",
                "Buy some grocery",
                "Shopping",
                90.0,
                Date(),
                "Expense"
            )
        )
        transactions.add(
            Transaction(
                "2",
                "Movies",
                "Entertainment",
                190.0,
                Date(),
                "Expense"
            )
        )
        transactions.add(Transaction("3", "Pizza", "Food", 790.0, Date(), "Expense"))
        transactions.add(
            Transaction(
                "4",
                "Netflix",
                "Subscription",
                90.0,
                Date(),
                "Expense"
            )
        )
        transactions.add(
            Transaction(
                "5",
                "Salary from Youtube",
                "Salary",
                10000.0,
                Date(),
                "Income"
            )
        )
        val transaction = PrefsHelper.loadTransactions(context)
        val transactionAdapter = TransactionAdapter(transaction, context)

        val manager1 = LinearLayoutManager(context, RecyclerView.VERTICAL, false)
        recyclerView.layoutManager = manager1
        recyclerView.adapter = transactionAdapter

        return view
    }

    private fun getTimePeriod(hour: Int): String {
        return when (hour) {
            in 5..11 -> "Morning"
            in 12..16 -> "Afternoon"
            in 17..20 -> "Evening"
            else -> "Night"
        }
    }

}