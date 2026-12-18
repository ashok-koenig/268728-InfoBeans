package com.example.enrollment

import com.example.enrollment.application.CancellationService
import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PaymentResult
import io.mockk.Called
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.BeforeEach
import java.math.BigDecimal
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import kotlin.test.Test
import kotlin.test.assertEquals


class CancellationServiceTest {

    private val enrollments = mockk<EnrollmentRepository>()
    private val courses = mockk<CourseRepository>()
    private val payments = mockk<PaymentGateway>()

    private val course = Course(1L,
        "Spring Boot Essentials",
        LocalDate.of(2027, 3, 1))
    private val enrollment = Enrollment(5L, 1L,
        "asha@email.com", BigDecimal("499.00"))

    @BeforeEach
    fun setUp() {
        every { enrollments.findById(5L) } returns enrollment
        every { courses.findById(1L) } returns course
        every { enrollments.delete(any()) } returns Unit
        every { payments.refund(any(), any()) } returns PaymentResult(true)
    }

    private fun serviceOn(day: String) = CancellationService(
        enrollments,
        courses,
        payments,
        Clock.fixed(Instant.parse("${day}T10:00:00Z"), ZoneId.of("UTC"))
    )

    @Test
    fun `a late cancellation refunds half and removes the enrollment`() {
        val result = serviceOn("2027-02-26").cancel(5L, "asha@email.com")

        assertEquals(BigDecimal("249.50"), result.refund)
        verify { payments.refund("asha@email.com", BigDecimal("249.50")) }
        verify { enrollments.delete(5L) }
    }

    @Test
    fun `nothing is refunded on the day the course starts`() {
        val result = serviceOn("2027-03-01").cancel(5L, "asha@email.com")

        assertEquals(BigDecimal("0.00"), result.refund)
        verify { payments wasNot Called }
        verify { enrollments.delete(5L) }
    }
}