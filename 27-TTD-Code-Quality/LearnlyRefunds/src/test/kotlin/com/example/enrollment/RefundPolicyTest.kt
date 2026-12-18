package com.example.enrollment

import com.example.enrollment.domain.RefundPolicy
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import java.math.BigDecimal
import java.time.LocalDate
import kotlin.test.assertEquals

class RefundPolicyTest {

    private val policy = RefundPolicy()
    private val start = LocalDate.of(2027, 3, 1)
    private val paid = BigDecimal("499.00")

    @Test
    fun `full refund when the course starts in 10 days`() {
        assertEquals(BigDecimal("499.00"),
            policy.refundFor(paid, start, start.minusDays(10)))
    }

    @Test
    fun `half refund when the course starts in 3 days`() {
        assertEquals(BigDecimal("249.50"),
            policy.refundFor(paid, start, start.minusDays(3)))
    }

    @Test
    fun `no refund on the day the course starts`() {
        assertEquals(BigDecimal("0.00"),
            policy.refundFor(paid, start, start))
    }

    @ParameterizedTest(name = "{0} days before the start refunds {1}")
    @CsvSource("30,100.00", "7,100.00", "6,50.00", "1,50.00", "0,0.00", "-2,0.00")
    fun `refund follows the tiers`(daysBefore: Long, expected: BigDecimal) {
        assertEquals(expected, policy.refundFor(BigDecimal("100.00"), start, start.minusDays(daysBefore)))
    }

}