package com.mintflow.personal.activity

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.materialswitch.MaterialSwitch
import com.mintflow.personal.R
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.model.CountryCurrency

class SettingsActivity : AppCompatActivity() {
    private lateinit var currency: TextView
    private lateinit var countryCurrency: String
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val backBtn = findViewById<TextView>(R.id.textView61)
        currency = findViewById(R.id.textView63)
        val currencyBtn = findViewById<ConstraintLayout>(R.id.currency)
        val themeBtn = findViewById<ConstraintLayout>(R.id.theme)
        val budgetAlert = findViewById<MaterialSwitch>(R.id.switch2)

        countryCurrency = PrefsHelper.getSelectedCountry(this).toString()
        currency.text = countryCurrency

        budgetAlert.isChecked = PrefsHelper.getNotificationStatus(this)

        budgetAlert.setOnCheckedChangeListener { _, isChecked ->
            PrefsHelper.saveBudgetNotificationStatus(this, isChecked)
        }

        backBtn.setOnClickListener {
            finish()
        }
        currencyBtn.setOnClickListener {
            val intent = Intent(this, CurrencyActivity::class.java)
            startActivity(intent)
        }
        themeBtn.setOnClickListener {
//            val intent = Intent(this, ThemeActivity::class.java)
//            startActivity(intent)
        }


    }

    override fun onResume() {
        super.onResume()
        countryCurrency = PrefsHelper.getSelectedCountry(this).toString()
        currency.text = countryCurrency

    }
}