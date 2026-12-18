package com.example.enrollment.application

import com.example.enrollment.domain.Cancellation
import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.RefundPolicy
import com.example.enrollment.exception.CourseNotFoundException
import com.example.enrollment.exception.EnrollmentNotFoundException
import org.springframework.stereotype.Service
import java.time.Clock
import java.time.LocalDate

@Service
class CancellationService(
    private val enrollments: EnrollmentRepository,
    private val courses: CourseRepository,
    private val payments: PaymentGateway,
    private val clock: Clock,
    private val refunds: RefundPolicy = RefundPolicy()
) {

    fun cancel(enrollmentId: Long, studentEmail: String): Cancellation {
        val enrollment = enrollments.findById(enrollmentId) ?: throw EnrollmentNotFoundException(enrollmentId)
        val course = courses.findById(enrollment.courseId) ?: throw CourseNotFoundException(enrollment.courseId)

        val refund = refunds.refundFor(enrollment.amountPaid, course.startDate, LocalDate.now(clock))
        if(refund.signum() > 0) {
            payments.refund(studentEmail, refund)
        }

        enrollments.delete(enrollmentId)
        return Cancellation(enrollmentId, refund)
    }
}