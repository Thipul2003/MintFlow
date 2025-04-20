package com.mintflow.personal.activity

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mintflow.personal.R
import com.mintflow.personal.adapter.CategoryAdapter
import com.mintflow.personal.model.Category
import java.text.NumberFormat
import java.util.Locale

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

        budgetEditText.addTextChangedListener(object : TextWatcher {
            private var current = ""

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                if (s.toString() != current) {
                    budgetEditText.removeTextChangedListener(this)

                    val cleanString = s.toString().replace(",", "")
                    if (cleanString.isNotEmpty()) {
                        try {
                            val formatted = NumberFormat.getNumberInstance(Locale.US)
                                .format(cleanString.toLong())

                            current = formatted
                            budgetEditText.setText(formatted)
                            budgetEditText.setSelection(formatted.length)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }

                    budgetEditText.addTextChangedListener(this)
                }
            }
        })


    }
}