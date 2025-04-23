package com.mintflow.personal.activity

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.github.mikephil.charting.animation.Easing
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.mintflow.personal.R
import com.mintflow.personal.adapter.CustomSpinnerAdapter
import com.mintflow.personal.databinding.ActivitySummaryBinding
import com.mintflow.personal.model.Category

class SummaryActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySummaryBinding

    private val iconColorMap = HashMap<String, Int>()

    init {
        iconColorMap["Food"] = R.color.food_icon
        iconColorMap["Transport"] = R.color.transport_icon
        iconColorMap["Bills"] = R.color.bills_icon
        iconColorMap["Entertainment"] = R.color.enter_icon
        iconColorMap["Housing"] = R.color.house_icon
        iconColorMap["Shopping"] = R.color.shopping_icon
        iconColorMap["Health"] = R.color.health_icon
        iconColorMap["Education"] = R.color.education_icon
        iconColorMap["Personal Care"] = R.color.personal_icon
        iconColorMap["Salary"] = R.color.work_icon
        iconColorMap["Savings"] = R.color.savings_icon
        iconColorMap["Travel"] = R.color.travel_icon
        iconColorMap["Gifts"] = R.color.gift_icon
        iconColorMap["Pets"] = R.color.pets_icon
        iconColorMap["Debt Payment"] = R.color.debt_icon
        iconColorMap["Subscription"] = R.color.subscription_icon

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySummaryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupMonthSpinner()
        setupCategorySpinner()
        binding.pieChart.post {
            setupPieChart()
        }
    }

    private fun setupMonthSpinner() {
        val months = listOf("Month", "January", "February", "March", "April")
        val adapter = CustomSpinnerAdapter(
            this,
            R.layout.rounded_spinner_view,
            R.layout.month_dropdown_item,
            months
        )
        binding.spinner5.adapter = adapter
    }

    private fun setupCategorySpinner() {
        val categoryList = listOf(
            Category("Category"),
            Category("Shopping"),
            Category("Bills"),
            Category("Entertainment"),
            Category("Food")
        )
        val categoryAdapter = CustomSpinnerAdapter(
            this,
            R.layout.rounded_spinner_view,
            R.layout.month_dropdown_item,
            categoryList
        )
        binding.spinner6.adapter = categoryAdapter
    }

    private fun setupPieChart() {
        val pieEntryList = ArrayList<PieEntry>()
        pieEntryList.add(PieEntry(10f, "Shopping"))
        pieEntryList.add(PieEntry(20f, "Bills"))
        pieEntryList.add(PieEntry(30f, "Entertainment"))

        val pieDataSet = PieDataSet(pieEntryList, "Expense Categories")

        val colorList = ArrayList<Int>()
        colorList.add(ContextCompat.getColor(this, R.color.primary))
        colorList.add(ContextCompat.getColor(this, R.color.green))
        colorList.add(ContextCompat.getColor(this, R.color.gift_icon))
        pieDataSet.colors = colorList

        val pieData = PieData(pieDataSet).apply {
            setValueTextSize(18f)
            setValueTextColor(ContextCompat.getColor(this@SummaryActivity, R.color.primary))
        }

        Handler(Looper.getMainLooper()).postDelayed({
            binding.pieChart.data = pieData
            binding.pieChart.animateY(1000, Easing.EaseInCirc)
            binding.pieChart.invalidate()
        }, 300)
    }
}