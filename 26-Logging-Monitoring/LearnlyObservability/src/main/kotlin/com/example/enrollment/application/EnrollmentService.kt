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
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class EnrollmentService(
    private val courses: CourseRepository,
    private val enrollments: EnrollmentRepository,
    private val payments: PaymentGateway,
    private val pricing: PricingPolicy
) {

    private val log = LoggerFactory.getLogger(EnrollmentService::class.java)

    fun enroll(courseId: Long, studentEmail: String, couponCode: String?): Enrollment {
        log.info("Enrolment requested by $studentEmail for course $courseId")
        val course = courses.findById(courseId)
        if(course == null) {
            log.warn("course $courseId not found")
            throw CourseNotFoundException(courseId)
        }
        if (enrollments.exists(courseId, studentEmail)){
            log.warn("$studentEmail is already enrolled in course $courseId")
            throw AlreadyEnrolledException(studentEmail, courseId)
        }

        val amount = pricing.priceFor(course, couponCode)
        if (!payments.charge(studentEmail, amount)) {
            log.warn("Payment declined for $studentEmail")
            throw PaymentDeclinedException(studentEmail)
        }

        val saved = enrollments.save(Enrollment(null, courseId, studentEmail, amount))
        log.info("$studentEmail enrolled in course $courseId and paid $amount")
        return saved
    }

    fun get(enrollmentId: Long): Enrollment =
        enrollments.findById(enrollmentId) ?: throw EnrollmentNotFoundException(enrollmentId)
}
