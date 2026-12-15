package com.example.enrollment

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.PricingPolicy
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Disabled
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource
import java.math.BigDecimal
import java.time.LocalDate
import kotlin.test.assertEquals

@Tag("pricing")
class PricingPolicyTest {

    val course = Course(1L,
        "Spring Boot Essentials",
        BigDecimal("499.00"),
        LocalDate.of(2027, 3, 1),
        30)

    private lateinit var policy: PricingPolicy

    @BeforeEach
    fun setUp() {
        policy = PricingPolicy()
    }

    @ParameterizedTest
    @ValueSource(longs = [14, 20 ,100])
    fun `early bird applies from 14 days on`(daysBefore: Long) {
        val price = policy.priceFor(course,
            course.startDate.minusDays(daysBefore),
            null)
        assertEquals(BigDecimal("424.15"), price)
    }

    @ParameterizedTest
    @CsvSource("30, 424.15", "14, 424.15", "13, 499.00", "1, 499.00", "0, 499.00")
    fun `early bird starts at 14 days`(daysBefore: Long, expected: BigDecimal) {
        val price = policy.priceFor(course,
            course.startDate.minusDays(daysBefore),
            null)
        assertEquals(expected, price)
    }

    @Disabled("coupon expiry is not specified yet")
    @Test
    fun `expired coupon is rejected`() {
    }

    @Nested
    inner class Coupons {

        @Test
        fun `student coupon takes 10 percent off`() {
            val price = policy.priceFor(course,
                LocalDate.of(2027,2,22),
                "STUDENT10")

            assertEquals(BigDecimal("449.10"), price)
        }

        @Test
        fun `unknown coupon is ignored`() {
            val price = policy.priceFor(course,
                LocalDate.of(2027,2,22),
                "FREEBIE")

            assertEquals(BigDecimal("499.00"), price)
        }
    }


    @Test
    fun `full price when enrolling a week before the start`() {

        val price = policy.priceFor(course,
            LocalDate.of(2027, 2, 22),
            null)

        assertEquals(BigDecimal("499.00"), price)
    }

    @Test
    @DisplayName("early bird: 15 percent off from 14 days before the start")
    fun earlyBird() {

        val price = policy.priceFor(course,
            LocalDate.of(2027, 2, 15),
            null)

        assertEquals(BigDecimal("424.15"), price)
    }

    @Test
    fun `early bird price is lower than the list price`() {

        val price = policy.priceFor(course, LocalDate.of(2027, 2, 15), null)

        assertTrue(price < course.price)
    }

    @Test
    fun `price keeps two decimals and rounds half up`() {

        val odd = course.copy(price = BigDecimal("333.33"))

        val price = policy.priceFor(odd, LocalDate.of(2027, 2, 15), null)

        assertEquals(BigDecimal("283.33"), price)
        assertEquals(2, price.scale())
    }

    @Test
    fun `price breakdown checked with assertAll`() {

        val price = policy.priceFor(course, LocalDate.of(2027, 2, 15), "STUDENT10")

        assertAll(
            { assertEquals(BigDecimal("381.74"), price) },
            { assertEquals(2, price.scale()) },
            { assert(price < course.price) }
        )
    }

}