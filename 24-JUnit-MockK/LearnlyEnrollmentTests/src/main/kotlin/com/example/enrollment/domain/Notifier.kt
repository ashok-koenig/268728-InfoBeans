package com.example.enrollment.domain

import java.math.BigDecimal

interface Notifier {
    fun sendReceipt(studentEmail: String, courseTitle: String, amount: BigDecimal)
}
