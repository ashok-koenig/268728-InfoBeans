package com.example.enrollment.domain

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class RefundPolicy {

    fun refundFor(amountPaid: BigDecimal, courseStart: LocalDate, today: LocalDate): BigDecimal {
        val daysBefore = ChronoUnit.DAYS.between(today, courseStart)
        val tier = RefundTier.forDaysBefore(daysBefore)
        return amountPaid.multiply(tier.share).setScale(2, RoundingMode.HALF_UP)
    }
}

enum class RefundTier(val share: BigDecimal){
    FULL(BigDecimal("1.00")),
    HALF(BigDecimal("0.50")),
    NONE(BigDecimal("0.00"));

    companion object {
        fun forDaysBefore(daysBefore: Long): RefundTier = when {
            daysBefore >= 7 -> FULL
            daysBefore >= 1 -> HALF
            else -> NONE
        }
    }
}