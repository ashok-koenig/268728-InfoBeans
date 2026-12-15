package com.example.enrollment

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.PricingPolicy
import org.junit.jupiter.api.Test
import java.math.BigDecimal
import java.time.LocalDate
import kotlin.test.assertEquals

class PricingPolicyTest {

    @Test
    fun `full price when enrolling a week before the start`() {
        val policy = PricingPolicy()
        val course = Course(1L,
            "Spring Boot Essentials",
            BigDecimal("499.00"),
            LocalDate.of(2027, 3, 1),
            30)
        val price = policy.priceFor(course,
            LocalDate.of(2027, 2, 22),
            null)

        assertEquals(BigDecimal("499.00"), price)
    }
}