package com.mintflow.personal.activity

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.mintflow.personal.data.PrefsHelper


class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this@SplashActivity, OnBoardingActivity::class.java))
        finish()

        if (PrefsHelper.getUser(this) != null) {
            startActivity(Intent(this@SplashActivity, MainActivity::class.java))
            finish()
        } else {
            PrefsHelper.saveSelectedCountry(this, "USD")
            PrefsHelper.saveSelectedCountrySymbol(this, "$")
            startActivity(Intent(this@SplashActivity, OnBoardingActivity::class.java))
            finish()
        }
    }
}