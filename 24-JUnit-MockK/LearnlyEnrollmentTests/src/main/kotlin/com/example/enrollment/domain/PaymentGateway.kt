package com.example.enrollment.domain

import java.math.BigDecimal

data class PaymentResult(val approved: Boolean, val reference: String?)

interface PaymentGateway {
    fun charge(studentEmail: String, amount: BigDecimal): PaymentResult
}
