package com.example.enrollment.application

import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.Notifier
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PricingPolicy
import com.example.enrollment.exception.AlreadyEnrolledException
import com.example.enrollment.exception.CourseFullException
import com.example.enrollment.exception.CourseNotFoundException
import com.example.enrollment.exception.PaymentDeclinedException
import java.time.LocalDate

class EnrollmentService(
    private val courses: CourseRepository,
    private val enrollments: EnrollmentRepository,
    private val payments: PaymentGateway,
    private val notifier: Notifier,
    private val pricing: PricingPolicy
) {

    fun enroll(courseId: Long, studentEmail: String, couponCode: String?, today: LocalDate): Enrollment {
        val course = courses.findById(courseId) ?: throw CourseNotFoundException(courseId)
        if (enrollments.exists(courseId, studentEmail)) throw AlreadyEnrolledException(studentEmail, courseId)
        if (enrollments.countByCourse(courseId) >= course.seats) throw CourseFullException(courseId)

        val amount = pricing.priceFor(course, today, couponCode)

        val payment = payments.charge(studentEmail, amount)
        if (!payment.approved) throw PaymentDeclinedException(studentEmail)

        val saved = enrollments.save(Enrollment(null, courseId, studentEmail, amount, today))
        notifier.sendReceipt(studentEmail, course.title, amount)
        return saved
    }
}
