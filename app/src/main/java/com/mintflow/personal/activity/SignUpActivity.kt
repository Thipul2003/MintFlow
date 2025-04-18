package com.mintflow.personal.activity

import android.content.Intent
import android.graphics.Paint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mintflow.personal.R


class SignUpActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_up)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signupBtn = findViewById<Button>(R.id.signUpBtn)
        val navigateToLoginBtn = findViewById<TextView>(R.id.navigateToLogin)

        navigateToLoginBtn.paintFlags = navigateToLoginBtn.paintFlags or Paint.UNDERLINE_TEXT_FLAG


        signupBtn.setOnClickListener {
            // Handle signup button click
        }

        navigateToLoginBtn.setOnClickListener {
            startActivity(Intent(this, LogInActivity::class.java))
        }


    }
}