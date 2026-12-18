package com.example.enrollment.domain

import java.math.BigDecimal

data class PaymentResult(val approved: Boolean)

interface PaymentGateway {
    fun refund(studentEmail: String, amount: BigDecimal): PaymentResult
}
