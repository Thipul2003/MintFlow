package com.mintflow.personal.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.mintflow.personal.R
import com.mintflow.personal.adapter.TransactionAdapter
import com.mintflow.personal.model.Transaction
import java.util.Date

class HomeFragment : Fragment() {


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        val context = view.context;
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        val transaction: MutableList<Transaction> = mutableListOf()

        transaction.add(Transaction("1", "Buy some grocery", "Shopping", 90.0, Date(),"Income"))
        transaction.add(Transaction("2", "Buy some grocery", "Entertainment", 190.0, Date(),"Income"))
        transaction.add(Transaction("3", "Buy some grocery", "Food", 790.0, Date(),"Expense"))
        transaction.add(Transaction("4", "Buy some grocery", "Subscription", 90.0, Date(),"Income"))
        transaction.add(Transaction("5", "Buy some grocery", "Salary", 10000.0, Date(),"Expense"))
        val statusAdapter = TransactionAdapter(transaction, context)

        val manager1 = LinearLayoutManager(context, RecyclerView.VERTICAL, false)
        recyclerView.layoutManager = manager1
        recyclerView.adapter = statusAdapter

        return view
    }

}