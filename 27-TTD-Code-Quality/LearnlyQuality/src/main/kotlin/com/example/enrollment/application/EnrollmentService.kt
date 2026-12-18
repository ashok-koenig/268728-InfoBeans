package com.example.enrollment.application

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.Notifier
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PricingPolicy
import com.example.enrollment.domain.RefundPolicy
import com.example.enrollment.exception.AlreadyEnrolledException
import com.example.enrollment.exception.CourseFullException
import com.example.enrollment.exception.CourseNotFoundException
import com.example.enrollment.exception.EnrollmentNotFoundException
import com.example.enrollment.exception.NotYourEnrollmentException
import com.example.enrollment.exception.NotificationException
import com.example.enrollment.exception.PaymentDeclinedException
import com.example.enrollment.exception.RefundFailedException
import java.math.BigDecimal
import java.time.Clock
import java.time.LocalDate
import java.util.logging.Logger

class EnrollmentService(
    private val courses: CourseRepository,
    private val enrollments: EnrollmentRepository,
    private val payments: PaymentGateway,
    private val notifier: Notifier,
    private val clock: Clock,
    private val pricing: PricingPolicy = PricingPolicy(),
    private val refunds: RefundPolicy = RefundPolicy(),
) {
    fun enroll(
        courseId: Long,
        email: String,
        coupon: String?,
    ): Enrollment {
        val course = courses.findById(courseId) ?: throw CourseNotFoundException(courseId)
        ensureCanEnroll(course, email)

        val today = LocalDate.now(clock)
        val price = pricing.priceFor(course, today, coupon)
        if (!payments.charge(email, price).approved) throw PaymentDeclinedException(email)

        val saved = enrollments.save(Enrollment(null, courseId, email, price, today))
        tellStudent("receipt", email) { notifier.sendReceipt(email, course.title, price) }
        return saved
    }

    fun cancel(
        enrollmentId: Long,
        email: String,
    ): BigDecimal {
        val enrollment = findOwnedEnrollment(enrollmentId, email)
        val course = courses.findById(enrollment.courseId) ?: throw CourseNotFoundException(enrollment.courseId)

        val refund = refunds.refundFor(enrollment, course, LocalDate.now(clock))
        refundStudent(email, refund)

        enrollments.delete(enrollmentId)
        tellStudent("cancellation", email) { notifier.sendCancellation(email, course.title, refund) }
        return refund
    }

    private fun findOwnedEnrollment(
        enrollmentId: Long,
        email: String,
    ): Enrollment {
        val enrollment = enrollments.findById(enrollmentId) ?: throw EnrollmentNotFoundException(enrollmentId)
        if (enrollment.studentEmail != email) throw NotYourEnrollmentException(enrollmentId)
        return enrollment
    }

    private fun ensureCanEnroll(
        course: Course,
        email: String,
    ) {
        if (enrollments.exists(course.id, email)) throw AlreadyEnrolledException(email, course.id)
        if (enrollments.countByCourse(course.id) >= course.seats) throw CourseFullException(course.id)
    }

    private fun refundStudent(
        email: String,
        refund: BigDecimal,
    ) {
        if (refund.signum() > 0 && !payments.refund(email, refund).approved) throw RefundFailedException(email)
    }

    private fun tellStudent(
        kind: String,
        email: String,
        send: () -> Unit,
    ) {
        try {
            send()
        } catch (failure: NotificationException) {
            log.warning("Could not send $kind to $email: ${failure.message}")
        }
    }

    private companion object {
        val log: Logger = Logger.getLogger(EnrollmentService::class.java.name)
    }
}
