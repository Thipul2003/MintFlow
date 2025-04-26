package com.mintflow.personal.data

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.google.gson.Gson
import com.mintflow.personal.R
import com.mintflow.personal.model.Transaction
import com.mintflow.personal.model.User

class NotifyManager {

    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "CategoryBudget Alerts"
            val descriptionText = "Alerts when you exceed or approach your budget"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel("BUDGET_ALERTS", name, importance).apply {
                description = descriptionText
            }

            val notificationManager: NotificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    fun checkAndNotifyCategoryBudgetStatus(
        context: Context,
        user: User,
        newTransaction: Transaction
    ) {
        val budgetList = PrefsHelper.loadCategoryBudgets(context, user.email)

        for (budget in budgetList) {
            if (budget.category == newTransaction.category) {
                val percent =
                    ((budget.spent / budget.budget) * 100).coerceAtMost(100.0).toInt()
                val remaining = budget.budget - budget.spent

                val message = when {
                    remaining < 0 -> "You've exceeded your ${budget.category} budget!"
                    remaining.toInt() == 0 -> "You've at your ${budget.category} budget limit!"
                    percent in 81..99 -> "You've near your ${budget.category} budget!"
                    else -> null
                }

                message?.let {
                    sendBudgetNotification(context, budget.category, it)
                }

            }

        }
    }

    private fun sendBudgetNotification(context: Context, category: String, message: String) {
        val builder = NotificationCompat.Builder(context, "BUDGET_ALERTS")
            .setSmallIcon(R.drawable.notification)
            .setContentTitle("CategoryBudget Alert: $category")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        val notificationManager = NotificationManagerCompat.from(context)
        val notificationId = category.hashCode()
        notificationManager.notify(notificationId, builder.build())
    }

    public fun sendBudgetExceedNotification(context: Context, message: String) {
        val builder = NotificationCompat.Builder(context, "BUDGET_ALERTS")
            .setSmallIcon(R.drawable.calender)
            .setContentTitle("Monthly Budget")
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)

        val notificationManager = NotificationManagerCompat.from(context)
        notificationManager.notify(100, builder.build())
    }


}