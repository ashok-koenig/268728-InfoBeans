package com.example.enrollment

import com.example.enrollment.application.EnrollmentService
import com.example.enrollment.domain.Course
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.exception.AlreadyEnrolledException
import com.example.enrollment.exception.CourseFullException
import com.example.enrollment.exception.CourseNotFoundException
import com.example.enrollment.exception.EnrollmentNotFoundException
import com.example.enrollment.exception.NotYourEnrollmentException
import com.example.enrollment.exception.PaymentDeclinedException
import com.example.enrollment.exception.RefundFailedException
import java.math.BigDecimal
import java.time.Clock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneOffset
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

class EnrollmentServiceTest {
    private val course = Course(1L, "Spring Boot Essentials", BigDecimal("499.00"), LocalDate.of(2027, 3, 1), 1)
    private val courses = FakeCourses(course)
    private val enrollments = FakeEnrollments()
    private val payments = FakePayments()
    private val notifier = RecordingNotifier()
    private val email = "asha@mail.example"

    private fun serviceOn(day: String) =
        EnrollmentService(
            courses,
            enrollments,
            payments,
            notifier,
            Clock.fixed(Instant.parse("${day}T10:00:00Z"), ZoneOffset.UTC),
        )

    private fun enrolledOn(
        day: String,
        amount: String = "424.15",
    ): Enrollment = enrollments.save(Enrollment(null, 1L, email, BigDecimal(amount), LocalDate.parse(day)))

    @Test
    fun `a student who enrols 19 days ahead gets the early bird price`() {
        val saved = serviceOn("2027-02-10").enroll(1L, email, null)

        assertEquals(BigDecimal("424.15"), saved.amountPaid)
        assertEquals(listOf(BigDecimal("424.15")), payments.charges)
    }

    @Test
    fun `the student coupon takes ten percent off the full price`() {
        val saved = serviceOn("2027-02-20").enroll(1L, email, "STUDENT10")

        assertEquals(BigDecimal("449.10"), saved.amountPaid)
    }

    @Test
    fun `early bird and coupon add up to 381 74`() {
        val saved = serviceOn("2027-02-10").enroll(1L, email, "STUDENT10")

        assertEquals(BigDecimal("381.74"), saved.amountPaid)
    }

    @Test
    fun `the enrolment is stored and the receipt is sent`() {
        val saved = serviceOn("2027-02-10").enroll(1L, email, null)

        assertNotNull(saved.id)
        assertEquals(listOf(saved), enrollments.all())
        assertEquals(listOf("$email:Spring Boot Essentials:424.15"), notifier.receipts)
    }

    @Test
    fun `an unknown course is rejected`() {
        assertFailsWith<CourseNotFoundException> { serviceOn("2027-02-10").enroll(99L, email, null) }
    }

    @Test
    fun `the same student cannot enrol twice`() {
        enrolledOn("2027-02-01")

        assertFailsWith<AlreadyEnrolledException> { serviceOn("2027-02-10").enroll(1L, email, null) }
    }

    @Test
    fun `a full course is rejected and nothing is charged`() {
        enrollments.save(Enrollment(null, 1L, "ravi@mail.example", BigDecimal("499.00"), LocalDate.of(2027, 2, 1)))

        assertFailsWith<CourseFullException> { serviceOn("2027-02-10").enroll(1L, email, null) }

        assertTrue(payments.charges.isEmpty())
    }

    @Test
    fun `a declined payment stores nothing`() {
        payments.approveCharges = false

        assertFailsWith<PaymentDeclinedException> { serviceOn("2027-02-10").enroll(1L, email, null) }

        assertTrue(enrollments.all().isEmpty())
        assertTrue(notifier.receipts.isEmpty())
    }

    @Test
    fun `a broken mail server does not fail the enrolment`() {
        notifier.failing = true

        val saved = serviceOn("2027-02-10").enroll(1L, email, null)

        assertEquals(listOf(saved), enrollments.all())
    }

    @Test
    fun `cancelling a week ahead refunds everything`() {
        val saved = enrolledOn("2027-02-01")

        val refund = serviceOn("2027-02-22").cancel(saved.id!!, email)

        assertEquals(BigDecimal("424.15"), refund)
        assertEquals(listOf(BigDecimal("424.15")), payments.refunds)
        assertNull(enrollments.findById(saved.id!!))
        assertEquals(listOf("$email:Spring Boot Essentials:424.15"), notifier.cancellations)
    }

    @Test
    fun `the refund tier changes exactly at 7 and 1 days`() {
        val expected =
            mapOf(
                "2027-02-22" to "424.15",
                "2027-02-23" to "212.08",
                "2027-02-28" to "212.08",
                "2027-03-01" to "0.00",
            )

        expected.forEach { (day, refund) ->
            val saved = enrolledOn("2027-02-01")
            assertEquals(BigDecimal(refund), serviceOn(day).cancel(saved.id!!, email), "cancelled on $day")
        }
    }

    @Test
    fun `cancelling on the start day refunds nothing and never calls the gateway`() {
        val saved = enrolledOn("2027-02-01")

        val refund = serviceOn("2027-03-01").cancel(saved.id!!, email)

        assertEquals(BigDecimal("0.00"), refund)
        assertTrue(payments.refunds.isEmpty())
        assertNull(enrollments.findById(saved.id!!))
    }

    @Test
    fun `an unknown enrolment cannot be cancelled`() {
        assertFailsWith<EnrollmentNotFoundException> { serviceOn("2027-02-10").cancel(99L, email) }
    }

    @Test
    fun `someone else cannot cancel the enrolment`() {
        val saved = enrolledOn("2027-02-01")

        assertFailsWith<NotYourEnrollmentException> {
            serviceOn("2027-02-10").cancel(saved.id!!, "mallory@mail.example")
        }

        assertNotNull(enrollments.findById(saved.id!!))
    }

    @Test
    fun `a failed refund keeps the enrolment`() {
        val saved = enrolledOn("2027-02-01")
        payments.approveRefunds = false

        assertFailsWith<RefundFailedException> { serviceOn("2027-02-10").cancel(saved.id!!, email) }

        assertNotNull(enrollments.findById(saved.id!!))
        assertTrue(notifier.cancellations.isEmpty())
    }

    @Test
    fun `an enrolment of a course that has disappeared cannot be cancelled`() {
        val orphan = enrollments.save(Enrollment(null, 42L, email, BigDecimal("100.00"), LocalDate.of(2027, 2, 1)))

        assertFailsWith<CourseNotFoundException> { serviceOn("2027-02-10").cancel(orphan.id!!, email) }
    }
}
