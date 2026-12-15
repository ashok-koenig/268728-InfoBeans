package com.example.enrollment

import com.example.enrollment.application.EnrollmentService
import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.Notifier
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PaymentResult
import com.example.enrollment.domain.PricingPolicy
import io.mockk.every
import io.mockk.impl.annotations.MockK
import io.mockk.impl.annotations.RelaxedMockK
import io.mockk.impl.annotations.SpyK
import io.mockk.junit5.MockKExtension
import io.mockk.verify
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import java.math.BigDecimal
import java.time.LocalDate
import kotlin.test.assertEquals

@ExtendWith(MockKExtension::class)
class AnnotatedStyleTest {

    @MockK
    lateinit var courses: CourseRepository

    @MockK
    lateinit var enrollments: EnrollmentRepository

    @MockK
    lateinit var payments: PaymentGateway

    @RelaxedMockK
    lateinit var notifier: Notifier

    @SpyK
    var pricing = PricingPolicy()

    private val today = LocalDate.of(2027, 2, 1)
    private val course = Course(1L, "Spring Boot Essentials", BigDecimal("499.00"), LocalDate.of(2027, 3, 1), 2)

    private lateinit var service: EnrollmentService

    @BeforeEach
    fun setUp() {
        service = EnrollmentService(courses, enrollments, payments, notifier, pricing)
        every { courses.findById(1L) } returns course
        every { enrollments.exists(any(), any()) } returns false
        every { enrollments.countByCourse(1L) } returns 0
        every { payments.charge(any(), any()) } returns PaymentResult(true, "PAY-1")
        every { enrollments.save(any()) } answers { firstArg<Enrollment>().copy(id = 9L) }
    }

    @Test
    fun `annotated mocks and a spy work like the plain ones`() {
        val result = service.enroll(1L, "asha@mail.example", null, today)

        assertEquals(9L, result.id)
        assertEquals(BigDecimal("424.15"), result.amountPaid)
        verify(exactly = 1) { pricing.priceFor(course, LocalDate.of(2027, 2, 1), null) }
    }
}
