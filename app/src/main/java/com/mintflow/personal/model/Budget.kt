package com.mintflow.personal.model

import java.util.Calendar

data class Budget(
    var category: String,
    var amount: Double,
    var month: Int = Calendar.getInstance().get(Calendar.MONTH),
    var year: Int = Calendar.getInstance().get(Calendar.YEAR)
)