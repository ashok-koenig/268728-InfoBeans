package com.example.enrollment.domain

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.temporal.ChronoUnit

enum class RefundTier(
    val share: BigDecimal,
) {
    FULL(BigDecimal("1.00")),
    HALF(BigDecimal("0.50")),
    NONE(BigDecimal("0.00")),
}

class RefundPolicy {
    fun tierFor(
        course: Course,
        today: LocalDate,
    ): RefundTier {
        val daysAhead = ChronoUnit.DAYS.between(today, course.startDate)
        return when {
            daysAhead >= FULL_REFUND_DAYS -> RefundTier.FULL
            daysAhead >= HALF_REFUND_DAYS -> RefundTier.HALF
            else -> RefundTier.NONE
        }
    }

    fun refundFor(
        enrollment: Enrollment,
        course: Course,
        today: LocalDate,
    ): BigDecimal = (enrollment.amountPaid * tierFor(course, today).share).setScale(REFUND_SCALE, RoundingMode.HALF_UP)

    private companion object {
        const val FULL_REFUND_DAYS = 7L
        const val HALF_REFUND_DAYS = 1L
        const val REFUND_SCALE = 2
    }
}
