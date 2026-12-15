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
import com.example.enrollment.exception.AlreadyEnrolledException
import com.example.enrollment.exception.CourseFullException
import com.example.enrollment.exception.CourseNotFoundException
import io.mockk.Called
import io.mockk.clearMocks
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import io.mockk.spyk
import io.mockk.verify
import io.mockk.verifyOrder
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import java.math.BigDecimal
import java.time.LocalDate

class EnrollmentServiceTest {

    private val courses = mockk<CourseRepository>()
    private val enrollments = mockk<EnrollmentRepository>()
    private val payments = mockk<PaymentGateway>()
    private val notifier = mockk<Notifier>(relaxed = true)
    private val today = LocalDate.of(2027, 2, 1)
    private val course = Course(1L,
        "Spring Boot Essentials",
        BigDecimal("499.00"),
        LocalDate.of(2027, 3, 1), 2)

    private lateinit var service: EnrollmentService

    @BeforeEach
    fun setUp() {
        service = EnrollmentService(courses, enrollments, payments, notifier, PricingPolicy())
        every { courses.findById(1L) } returns course
        every { enrollments.exists(any(), any()) } returns false
        every { enrollments.countByCourse(1L) } returns 0
        every { payments.charge(any(), any()) } returns PaymentResult(true, "PAY-1")
        every { enrollments.save(any()) } answers { firstArg<Enrollment>().copy(id = 7L) }
    }

    @Test
    fun `charges the discounted price and saves the enrollment`() {
        val result = service.enroll(1L, "asha@example.com", null, today)

        assertEquals(7L, result.id)

        verify(exactly = 1) { enrollments.save(any())  }
        verify(exactly = 1) { payments.charge("asha@example.com", BigDecimal("424.15"))  }
    }

    @Test
    fun `unknown course never reaches payment`() {
        every { courses.findById(99L) } returns null

        assertThrows<CourseNotFoundException> {
            service.enroll(99L, "asha@mail.example", null, today)
        }

        verify(exactly = 0) { payments.charge(any(), any()) }
    }

    @Test
    fun `full course is rejected`() {
        every { enrollments.countByCourse(1L) } returns 2

        assertThrows<CourseFullException> {
            service.enroll(1L, "asha@mail.example", null, today)
        }

        verify(exactly = 0) { enrollments.save(any()) }
    }

    @Test
    fun `duplicate enrolment is rejected`() {
        every { enrollments.exists(1L, "asha@mail.example") } returns true

        assertThrows<AlreadyEnrolledException> {
            service.enroll(1L, "asha@mail.example", null, today)
        }

        verify { payments wasNot Called }
    }

    @Test
    fun `captures the enrolment that is saved`() {
        val saved = slot<Enrollment>()
        every { enrollments.save(capture(saved)) } answers { saved.captured.copy(id = 8L) }

        service.enroll(1L, "asha@mail.example", "STUDENT10", today)

        assertEquals(1L, saved.captured.courseId)
        assertEquals(BigDecimal("381.74"), saved.captured.amountPaid)
        assertEquals(LocalDate.of(2027, 2, 1), saved.captured.enrolledOn)
        verify { enrollments.save(match { it.courseId == 1L }) }
    }

    @Test
    fun `sends the receipt after the enrolment is saved`() {
        service.enroll(1L, "asha@mail.example", null, today)

        verifyOrder {
            enrollments.save(any())
            notifier.sendReceipt("asha@mail.example", "Spring Boot Essentials", BigDecimal("424.15"))
        }
    }

    @Test
    fun `a spy keeps the real pricing and records the call`() {
        val pricing = spyk(PricingPolicy())
        val spied = EnrollmentService(courses, enrollments, payments, notifier, pricing)

        spied.enroll(1L, "asha@mail.example", null, today)

        verify(exactly = 1) { pricing.priceFor(course, LocalDate.of(2027, 2, 1), null) }
    }


    @Test
    fun `clearMocks resets recorded calls but keeps nothing else`() {
        service.enroll(1L, "asha@mail.example", null, today)
        clearMocks(enrollments, answers = false)

        verify(exactly = 0) { enrollments.save(any()) }
    }


}