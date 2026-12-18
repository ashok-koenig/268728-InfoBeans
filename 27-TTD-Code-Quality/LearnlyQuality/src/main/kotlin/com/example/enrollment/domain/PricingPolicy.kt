package com.example.enrollment.domain

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class PricingPolicy {
    fun priceFor(
        course: Course,
        today: LocalDate,
        coupon: String?,
    ): BigDecimal {
        val daysAhead = ChronoUnit.DAYS.between(today, course.startDate)
        val earlyBirdApplied = if (daysAhead > EARLY_BIRD_DAYS) course.price * EARLY_BIRD_FACTOR else course.price
        val couponApplied = if (coupon == STUDENT_COUPON) earlyBirdApplied * STUDENT_FACTOR else earlyBirdApplied
        return couponApplied.setScale(PRICE_SCALE, RoundingMode.HALF_UP)
    }

    companion object {
        const val STUDENT_COUPON = "STUDENT10"
        const val EARLY_BIRD_DAYS = 14L
        const val PRICE_SCALE = 2
        val EARLY_BIRD_FACTOR = BigDecimal("0.85")
        val STUDENT_FACTOR = BigDecimal("0.90")
    }
}
