package com.mintflow.personal.activity

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.icu.util.Calendar
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.CompoundButton
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.materialswitch.MaterialSwitch
import com.google.gson.Gson
import com.mintflow.personal.R
import com.mintflow.personal.adapter.CategoryAdapter
import com.mintflow.personal.data.NotifyManager
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.listener.AmountListener
import com.mintflow.personal.model.Budget
import com.mintflow.personal.model.Category
import com.mintflow.personal.model.User

class CreateBudgetActivity : AppCompatActivity() {

    private lateinit var user: User

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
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
        val addBudgetBtn = findViewById<MaterialButton>(R.id.addBudgetBtn)
        val userJson = PrefsHelper.getUser(this)
        user = Gson().fromJson(userJson, User::class.java)

        NotifyManager().createNotificationChannel(this)

        checkForPermission()

        currency.text = PrefsHelper.getSelectedCountrySymbol(this)

        val categoryList = PrefsHelper.loadCategories(this)

        spinner.adapter = CategoryAdapter(this, R.layout.category_view_item, categoryList)
        spinner.setSelection(0)

        backBtn.setOnClickListener {
            navigateToHome()
        }


        addBudgetBtn.setOnClickListener {
            val amount = budgetEditText.text.toString()
            val categoryObj = spinner.selectedItem as Category
            val selectedCategory = categoryObj.name
            val clearText = amount.replace(",", "")

            if (amount.isEmpty()) {
                budgetEditText.error = "Enter amount"
                Toast.makeText(this, "Select category", Toast.LENGTH_SHORT).show()
            } else if (clearText == "0" || clearText == "0.00") {
                budgetEditText.error = "Enter valid amount"
                Toast.makeText(this, "Enter valid amount", Toast.LENGTH_SHORT).show()
            } else if (selectedCategory == "Select Category") {
                Toast.makeText(this, "Select category", Toast.LENGTH_SHORT).show()
            } else {

                val newBudget = Budget(
                    category = selectedCategory,
                    spent = 0.0,
                    budget = clearText.toDouble(),
                    month = Calendar.getInstance().get(Calendar.MONTH),
                    year = Calendar.getInstance().get(Calendar.YEAR),
                )

                val budgets = PrefsHelper.loadCategoryBudgets(this, user.email)
                budgets.add(newBudget)

                PrefsHelper.saveCategoryBudgets(this, budgets, user.email)
                PrefsHelper.updateAllBudgetSpent(
                    this, user.email
                )
                if (PrefsHelper.getNotificationStatus(this)) {
                    NotifyManager().checkAndNotifyBudgetStatus(this, user)
                }


                Toast.makeText(this, "Budget added", Toast.LENGTH_SHORT).show()
                navigateToHome()

            }
        }

        AmountListener().divide(budgetEditText)
    }

    private fun navigateToHome() {
        val intent = Intent(this, MainActivity::class.java)
        intent.putExtra("from", "createBudget")
        startActivity(intent)
        finish()
    }

    override fun onResume() {
        super.onResume()
        PrefsHelper.updateAllBudgetSpent(this, user.email)
    }


    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 101) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            } else {
//                checkForPermission()
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    private fun checkForPermission() {
        if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            requestPermissions(
                arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                101
            )
        }

    }
}