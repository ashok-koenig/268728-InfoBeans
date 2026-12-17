package com.example.enrollment.domain

import java.math.BigDecimal

interface PaymentGateway {
    /** true when the payment is approved */
    fun charge(studentEmail: String, amount: BigDecimal): Boolean
}
