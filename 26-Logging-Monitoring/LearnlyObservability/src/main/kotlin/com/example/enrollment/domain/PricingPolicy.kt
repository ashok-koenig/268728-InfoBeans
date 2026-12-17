package com.example.enrollment.domain

import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.math.RoundingMode

@Component
class PricingPolicy {

    fun priceFor(course: Course, couponCode: String?): BigDecimal {
        val price = if (couponCode == STUDENT_COUPON) course.price.multiply(STUDENT_FACTOR) else course.price
        return price.setScale(2, RoundingMode.HALF_UP)
    }

    companion object {
        const val STUDENT_COUPON = "STUDENT10"
        private val STUDENT_FACTOR = BigDecimal("0.90")
    }
}
