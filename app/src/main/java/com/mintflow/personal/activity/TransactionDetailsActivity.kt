package com.mintflow.personal.activity

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.gson.Gson
import com.mintflow.personal.R
import com.mintflow.personal.adapter.CategoryAdapter
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.listener.AmountListener
import com.mintflow.personal.model.Category
import com.mintflow.personal.model.Transaction
import java.text.SimpleDateFormat
import java.util.Locale

class TransactionDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_transaction_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main2)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val intent = intent
        val transactionJson = intent.getStringExtra("transaction")
        val transaction = Gson().fromJson(transactionJson, Transaction::class.java)
        val backBtn = findViewById<TextView>(R.id.textView52)
        val dateTime = findViewById<TextView>(R.id.textView53)
        val currency = findViewById<TextView>(R.id.textView54)
        val deleteBtn = findViewById<TextView>(R.id.textView55)
        val type = findViewById<TextView>(R.id.textView58)
        val category = findViewById<TextView>(R.id.textView59)
        val amount = findViewById<EditText>(R.id.editTextBudget2)
        val title = findViewById<EditText>(R.id.editTextBudget3)
        val spinner = findViewById<Spinner>(R.id.spinner4)
        val editBtn = findViewById<MaterialButton>(R.id.editTransactionBtn)
        val background = findViewById<ConstraintLayout>(R.id.main2)

        AmountListener().divide(amount)
        dateTime.text =
            SimpleDateFormat("EEEE d MMMM yyyy hh:mm a", Locale.ENGLISH).format(transaction.date)
        currency.text = PrefsHelper.getSelectedCountrySymbol(this)
        title.setText(transaction.title)
        type.text = transaction.type
        category.text = transaction.category
        amount.setText(transaction.price.toString())

        if (transaction.type == "Income")
            background.setBackgroundColor(ContextCompat.getColor(this, R.color.green))
        else if (transaction.type == "Expense")
            background.setBackgroundColor(ContextCompat.getColor(this, R.color.red))


        val categoryList: MutableList<Category> = mutableListOf()

        categoryList.add(Category("Select Category"))
        categoryList.add(Category("Shopping"))
        categoryList.add(Category("Bills"))
        categoryList.add(Category("Entertainment"))
        categoryList.add(Category("Food"))
        spinner.adapter = CategoryAdapter(this, R.layout.category_view_item, categoryList)
        backBtn.setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            startActivity(i)
            finish()
        }


    }
}