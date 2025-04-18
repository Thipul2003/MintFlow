package com.mintflow.personal.activity

import android.annotation.SuppressLint
import android.app.Fragment
import android.content.res.ColorStateList
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.mintflow.personal.R
import com.mintflow.personal.fragment.BudgetFragment
import com.mintflow.personal.fragment.HomeFragment
import com.mintflow.personal.fragment.ProfileFragment
import com.mintflow.personal.fragment.TransactionFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val homeNav = findViewById<TextView>(R.id.home_nav)
        val transactionNav = findViewById<TextView>(R.id.transaction_nav)
        val budgetNav = findViewById<TextView>(R.id.budget_nav)
        val profileNav = findViewById<TextView>(R.id.profile_nav)
        val fragmentViewId = R.id.fragmentContainerView

        changeFragment(
            homeNav,
            transactionNav,
            budgetNav,
            profileNav,
            HomeFragment(),
            fragmentViewId
        )

        homeNav.setOnClickListener {
            changeFragment(
                homeNav,
                transactionNav,
                budgetNav,
                profileNav,
                HomeFragment(),
                fragmentViewId
            )
        }
        transactionNav.setOnClickListener {
            changeFragment(
                transactionNav,
                homeNav,
                budgetNav,
                profileNav,
                TransactionFragment(),
                fragmentViewId
            )
        }
        budgetNav.setOnClickListener {
            changeFragment(
                budgetNav,
                transactionNav,
                homeNav,
                profileNav,
                BudgetFragment(),
                fragmentViewId
            )
        }
        profileNav.setOnClickListener {
            changeFragment(
                profileNav,
                budgetNav,
                transactionNav,
                homeNav,
                ProfileFragment(),
                fragmentViewId
            )
        }


    }

    @SuppressLint("UseCompatTextViewDrawableApis")
    private fun changeFragment(
        selectedView: TextView,
        other1: TextView,
        other2: TextView,
        other3: TextView,
        fragment: androidx.fragment.app.Fragment,
        fragmentViewId: Int
    ) {
        selectedView.compoundDrawableTintList =
            ColorStateList.valueOf(resources.getColor(R.color.primary))
        other1.compoundDrawableTintList =
            ColorStateList.valueOf(resources.getColor(R.color.light_grey))
        other2.compoundDrawableTintList =
            ColorStateList.valueOf(resources.getColor(R.color.light_grey))
        other3.compoundDrawableTintList =
            ColorStateList.valueOf(resources.getColor(R.color.light_grey))
        supportFragmentManager.beginTransaction()
            .replace(fragmentViewId, fragment).commit()
    }
}