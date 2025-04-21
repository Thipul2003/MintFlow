package com.mintflow.personal.activity

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mintflow.personal.R
import com.mintflow.personal.data.PrefsHelper

class SettingsActivity : AppCompatActivity() {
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
        val currency = findViewById<TextView>(R.id.textView63)
        val currencyBtn = findViewById<ConstraintLayout>(R.id.currency)
        val themeBtn = findViewById<ConstraintLayout>(R.id.theme)

       val countryCurrency =  PrefsHelper.getSelectedCountry(this)
        currency.text = countryCurrency

        backBtn.setOnClickListener {
            finish()
        }
        currencyBtn.setOnClickListener {
            val intent = Intent(this, CurrencyActivity::class.java)
            startActivity(intent)
            finish()
        }
        themeBtn.setOnClickListener {
//            val intent = Intent(this, ThemeActivity::class.java)
//            startActivity(intent)
        }


    }
}