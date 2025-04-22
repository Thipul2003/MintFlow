package com.mintflow.personal.fragment

import android.content.Context
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.FrameLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.lifecycle.findViewTreeViewModelStoreOwner
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.mintflow.personal.R
import com.mintflow.personal.activity.CreateBudgetActivity
import com.mintflow.personal.activity.IncomeExpenseActivity
import com.mintflow.personal.adapter.BudgetAdapter
import com.mintflow.personal.adapter.CategoryAdapter
import com.mintflow.personal.adapter.MonthAdapter
import com.mintflow.personal.adapter.TransactionAdapter
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.model.Budget
import com.mintflow.personal.model.Category

class BudgetFragment : Fragment() {

    private lateinit var context: Context
    private lateinit var recyclerView: RecyclerView
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_budget, container, false)
        val spinner = view.findViewById<Spinner>(R.id.spinner2)
        recyclerView = view.findViewById(R.id.recyclerView2)
        val emptyFrame = view.findViewById<FrameLayout>(R.id.frameLayout2)
        val createBudgetBtn = view.findViewById<MaterialButton>(R.id.createBudgetBtn)
        context = requireContext()
        val monthList: MutableList<String> = mutableListOf()

        monthList.add("January")
        monthList.add("February")
        monthList.add("March")
        monthList.add("April")
        monthList.add("May")
        monthList.add("June")
        monthList.add("July")
        monthList.add("August")
        monthList.add("September")
        monthList.add("October")
        monthList.add("November")
        monthList.add("December")
        spinner.adapter = MonthAdapter(context, R.layout.month_view_item, monthList)
        val currentMonthIndex = Calendar.getInstance().get(Calendar.MONTH)
        spinner.setSelection(currentMonthIndex)

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                loadBudgetData(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Optional: Handle case where nothing is selected
            }
        }

        val budgetList = PrefsHelper.loadCategoryBudgets(context)
        val budgetAdapter = BudgetAdapter(budgetList, context)

        val manager1 = LinearLayoutManager(context, RecyclerView.VERTICAL, false)
        recyclerView.layoutManager = manager1
        recyclerView.adapter = budgetAdapter

        createBudgetBtn.setOnClickListener {
            val intent = Intent(requireContext(), CreateBudgetActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

        if (budgetList.isEmpty()) {
            emptyFrame.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyFrame.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
        return view
    }

    private fun loadBudgetData(month: Int) {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val transactions = PrefsHelper.loadTransactions(context)
        val categoryExpenseMap = mutableMapOf<String, Double>()

        for (transaction in transactions) {
            val calendar = Calendar.getInstance()
            calendar.time = transaction.date
            val transactionYear = calendar.get(Calendar.YEAR)
            val transactionMonth = calendar.get(Calendar.MONTH)

            if (transaction.type == "Expense" && transactionMonth == month && transactionYear == currentYear) {
                val category = transaction.category
                val amount = transaction.price
                categoryExpenseMap[category] =
                    categoryExpenseMap.getOrDefault(category, 0.0) + amount
            }
        }

        val allBudgets = PrefsHelper.loadCategoryBudgets(context)
        val filteredBudgets = allBudgets
            .filter { it.month == month && it.year == currentYear }
            .map {
                it.spent = categoryExpenseMap[it.category] ?: 0.0
                it
            }

        recyclerView.adapter = BudgetAdapter(filteredBudgets, context)
    }


}