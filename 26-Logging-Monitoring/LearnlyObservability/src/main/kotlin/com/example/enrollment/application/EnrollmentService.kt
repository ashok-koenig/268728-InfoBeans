package com.example.enrollment.application

import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PricingPolicy
import com.example.enrollment.exception.AlreadyEnrolledException
import com.example.enrollment.exception.CourseNotFoundException
import com.example.enrollment.exception.EnrollmentNotFoundException
import com.example.enrollment.exception.PaymentDeclinedException
import org.springframework.stereotype.Service

@Service
class EnrollmentService(
    private val courses: CourseRepository,
    private val enrollments: EnrollmentRepository,
    private val payments: PaymentGateway,
    private val pricing: PricingPolicy
) {

    fun enroll(courseId: Long, studentEmail: String, couponCode: String?): Enrollment {
        val course = courses.findById(courseId) ?: throw CourseNotFoundException(courseId)
        if (enrollments.exists(courseId, studentEmail)) throw AlreadyEnrolledException(studentEmail, courseId)

        val amount = pricing.priceFor(course, couponCode)
        if (!payments.charge(studentEmail, amount)) throw PaymentDeclinedException(studentEmail)

        return enrollments.save(Enrollment(null, courseId, studentEmail, amount))
    }

    fun get(enrollmentId: Long): Enrollment =
        enrollments.findById(enrollmentId) ?: throw EnrollmentNotFoundException(enrollmentId)
}
