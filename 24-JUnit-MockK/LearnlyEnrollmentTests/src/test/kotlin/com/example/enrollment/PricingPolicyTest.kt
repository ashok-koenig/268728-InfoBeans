package com.example.enrollment

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.PricingPolicy
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import java.math.BigDecimal
import java.time.LocalDate
import kotlin.test.assertEquals

class PricingPolicyTest {

    val course = Course(1L,
        "Spring Boot Essentials",
        BigDecimal("499.00"),
        LocalDate.of(2027, 3, 1),
        30)

    @Test
    fun `full price when enrolling a week before the start`() {
        val policy = PricingPolicy()

        val price = policy.priceFor(course,
            LocalDate.of(2027, 2, 22),
            null)

        assertEquals(BigDecimal("499.00"), price)
    }

    @Test
    @DisplayName("early bird: 15 percent off from 14 days before the start")
    fun earlyBird() {
        val policy = PricingPolicy()

        val price = policy.priceFor(course,
            LocalDate.of(2027, 2, 15),
            null)

        assertEquals(BigDecimal("424.15"), price)
    }

    @Test
    fun `early bird price is lower than the list price`() {
        val policy = PricingPolicy()

        val price = policy.priceFor(course, LocalDate.of(2027, 2, 15), null)

        assertTrue(price < course.price)
    }

    @Test
    fun `price keeps two decimals and rounds half up`() {
        val policy = PricingPolicy()
        val odd = course.copy(price = BigDecimal("333.33"))

        val price = policy.priceFor(odd, LocalDate.of(2027, 2, 15), null)

        assertEquals(BigDecimal("283.33"), price)
        assertEquals(2, price.scale())
    }

    @Test
    fun `price breakdown checked with assertAll`() {
        val policy = PricingPolicy()

        val price = policy.priceFor(course, LocalDate.of(2027, 2, 15), "STUDENT10")

        assertAll(
            { assertEquals(BigDecimal("381.74"), price) },
            { assertEquals(2, price.scale()) },
            { assert(price < course.price) }
        )
    }

}