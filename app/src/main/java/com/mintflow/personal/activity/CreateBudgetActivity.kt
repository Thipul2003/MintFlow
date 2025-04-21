package com.mintflow.personal.activity

import android.os.Bundle
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.gson.Gson
import com.mintflow.personal.R
import com.mintflow.personal.adapter.CategoryAdapter
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.listener.AmountListener
import com.mintflow.personal.model.Category
import com.mintflow.personal.model.User

class CreateBudgetActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_create_budget)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val backBtn = findViewById<TextView>(R.id.textView36)
        val currency = findViewById<TextView>(R.id.textView39)
        val budgetEditText = findViewById<EditText>(R.id.editTextBudget)
        val spinner = findViewById<Spinner>(R.id.spinner4)

        currency.text = PrefsHelper.getSelectedCountrySymbol(this)

        val categoryList: MutableList<Category> = mutableListOf()

        categoryList.add(Category("Select Category"))
        categoryList.add(Category("Shopping"))
        categoryList.add(Category("Bills"))
        categoryList.add(Category("Entertainment"))
        categoryList.add(Category("Food"))
        spinner.adapter = CategoryAdapter(this, R.layout.category_view_item, categoryList)
        spinner.setSelection(0)


        backBtn.setOnClickListener {
            finish()
        }

        AmountListener().divide(budgetEditText)
    }
}