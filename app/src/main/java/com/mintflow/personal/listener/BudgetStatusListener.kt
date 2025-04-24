package com.mintflow.personal.listener

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.mintflow.personal.R
import com.mintflow.personal.data.PrefsHelper

class BudgetStatusListener {
    fun checkAndNotifyBudgetStatus(context: Context) {
        val budgetList = PrefsHelper.loadCategoryBudgets(context)

        for (budget in budgetList) {
            val budgetAmount = budget.budget
            val spentAmount = budget.spent
            val remainingAmount = budgetAmount - spentAmount
            val percent =
                ((spentAmount / budgetAmount) * 100).coerceAtMost(100.0).toInt()
            val message = when {
                remainingAmount <= 0 -> "You've exceeded your ${budget.category} budget!"
                percent in 81..99 -> "You're nearing the limit for ${budget.category}!"
                else -> null
            }
            message?.let {
//                sendBudgetNotification(context, budget.category, it)
            }
        }
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun sendBudgetNotification(context: Context, category: String, message: String) {
        val builder = NotificationCompat.Builder(context, "BUDGET_ALERTS")
            .setSmallIcon(R.drawable.debt) // Replace with your icon
            .setContentTitle("Budget Alert: $category")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        val notificationManager = NotificationManagerCompat.from(context)
        val notificationId = category.hashCode() // unique ID per category
        notificationManager.notify(notificationId, builder.build())
    }


}