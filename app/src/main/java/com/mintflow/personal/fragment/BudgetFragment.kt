package com.mintflow.personal.fragment

import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.mintflow.personal.R
import com.mintflow.personal.activity.CreateBudgetActivity
import com.mintflow.personal.activity.IncomeExpenseActivity
import com.mintflow.personal.adapter.CategoryAdapter
import com.mintflow.personal.adapter.MonthAdapter
import com.mintflow.personal.model.Category

class BudgetFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_budget, container, false)
        val context = requireContext()
        val spinner = view.findViewById<Spinner>(R.id.spinner2)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView2)
        val emptyFrame = view.findViewById<FrameLayout>(R.id.frameLayout2)
        val createBudgetBtn = view.findViewById<MaterialButton>(R.id.createBudgetBtn)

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

        createBudgetBtn.setOnClickListener {
            val intent = Intent(requireContext(), CreateBudgetActivity::class.java)
            startActivity(intent)
        }
        return view
    }

}