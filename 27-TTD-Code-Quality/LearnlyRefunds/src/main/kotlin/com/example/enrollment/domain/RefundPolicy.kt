package com.example.enrollment.domain

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class RefundPolicy {

    fun refundFor(amountPaid: BigDecimal, courseStart: LocalDate, today: LocalDate): BigDecimal {
        val daysBefore = ChronoUnit.DAYS.between(today, courseStart)
        return if (daysBefore >= 7) amountPaid
        else amountPaid.multiply(BigDecimal("0.50")).setScale(2, RoundingMode.HALF_UP)
    }
}