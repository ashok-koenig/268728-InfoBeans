package com.example.enrollment.domain

import java.math.BigDecimal
import java.math.RoundingMode
import java.time.LocalDate
import java.time.temporal.ChronoUnit

class PricingPolicy {

    fun priceFor(course: Course, enrollDate: LocalDate, couponCode: String?): BigDecimal {
        var price = course.price
        if (ChronoUnit.DAYS.between(enrollDate, course.startDate) >= EARLY_BIRD_DAYS) {
            price = price.multiply(EARLY_BIRD_FACTOR)
        }
        if (couponCode == STUDENT_COUPON) {
            price = price.multiply(STUDENT_FACTOR)
        }
        return price.setScale(2, RoundingMode.HALF_UP)
    }

    companion object {
        const val EARLY_BIRD_DAYS = 14L
        const val STUDENT_COUPON = "STUDENT10"
        private val EARLY_BIRD_FACTOR = BigDecimal("0.85")
        private val STUDENT_FACTOR = BigDecimal("0.90")
    }
}
