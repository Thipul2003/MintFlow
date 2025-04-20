package com.mintflow.personal.activity

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.mintflow.personal.R
import com.mintflow.personal.adapter.CategoryAdapter
import com.mintflow.personal.model.Category
import com.mintflow.personal.model.Transaction
import java.util.Date

class IncomeExpenseActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_income_expense)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val backBtn = findViewById<ImageView>(R.id.imageView11)
        val coverBack = findViewById<ImageView>(R.id.imageView10)
        val title = findViewById<TextView>(R.id.textView25)
        val titleEditText = findViewById<EditText>(R.id.editTextTitle)
        val amountEditText = findViewById<EditText>(R.id.editTextAmount)
        val dateEditText = findViewById<EditText>(R.id.editTextDate)
        val continueBtn = findViewById<MaterialButton>(R.id.continueBtn)
        val spinner = findViewById<Spinner>(R.id.spinner)
        val intent = intent
        val type = intent.getStringExtra("type")

        backBtn.setOnClickListener {
            finish()
        }

        val categoryList: MutableList<Category> = mutableListOf()

        categoryList.add(Category("Select Category"))
        categoryList.add(Category("Shopping"))
        categoryList.add(Category("Bills"))
        categoryList.add(Category("Entertainment"))
        categoryList.add(Category("Food"))
        spinner.adapter = CategoryAdapter(this, R.layout.category_view_item, categoryList)
        spinner.setSelection(0)

        if (type.equals("Income")) {
            title.text = "Add Income"
            coverBack.setImageResource(R.drawable.design_cover_green)
            continueBtn.setBackgroundColor(ContextCompat.getColor(this, R.color.green))

            continueBtn.setOnClickListener {
                val title = titleEditText.text.toString()
                val amount = amountEditText.text.toString()
                val date = dateEditText.text.toString()
                val selectedItem = spinner.selectedItem.toString()
            }
        } else if (type.equals("Expense")) {
            title.text = "Add Expense"
            coverBack.setImageResource(R.drawable.design_cover_red)
            continueBtn.setBackgroundColor(ContextCompat.getColor(this, R.color.red))

            continueBtn.setOnClickListener {
                val title = titleEditText.text.toString()
                val amount = amountEditText.text.toString()
                val date = dateEditText.text.toString()
                val selectedItem = spinner.selectedItem.toString()
            }

        }


    }
}