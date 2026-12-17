package com.example.enrollment.application

import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.PricingPolicy
import com.example.enrollment.domain.maskEmail
import com.example.enrollment.exception.AlreadyEnrolledException
import com.example.enrollment.exception.CourseNotFoundException
import com.example.enrollment.exception.EnrollmentNotFoundException
import com.example.enrollment.exception.PaymentDeclinedException
import io.micrometer.core.instrument.MeterRegistry
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class EnrollmentService(
    private val courses: CourseRepository,
    private val enrollments: EnrollmentRepository,
    private val payments: PaymentGateway,
    private val pricing: PricingPolicy,
    private val meters: MeterRegistry
) {

    private val log = LoggerFactory.getLogger(EnrollmentService::class.java)

    fun enroll(courseId: Long, studentEmail: String, couponCode: String?): Enrollment {
        log.atInfo().setMessage("Enrollment requested")
            .addKeyValue("event", "enrollment.requested")
            .addKeyValue("courseId", courseId)
            .addKeyValue("student", maskEmail(studentEmail))
            .log()
        val course = courses.findById(courseId)
        if(course == null) {
            log.atWarn().setMessage("Enrollment rejected")
                .addKeyValue("event", "enrollment.rejected")
                .addKeyValue("reason", "course_not_found")
                .addKeyValue("courseId", courseId).log()
            throw CourseNotFoundException(courseId)
        }
        if (enrollments.exists(courseId, studentEmail)){
            log.atWarn().setMessage("Enrollment rejected")
                .addKeyValue("event", "enrollment.rejected")
                .addKeyValue("reason", "already_enrolled")
                .addKeyValue("courseId", courseId).log()
            throw AlreadyEnrolledException(studentEmail, courseId)
        }

        val amount = pricing.priceFor(course, couponCode)
        if (!payments.charge(studentEmail, amount)) {
            log.atWarn().setMessage("Payment declined")
                .addKeyValue("event", "payment.declined")
                .addKeyValue("reason", "payment_failed")
                .addKeyValue("courseId", courseId)
                .addKeyValue("student", maskEmail(studentEmail))
                .log()
            throw PaymentDeclinedException(studentEmail)
        }

        val saved = enrollments.save(Enrollment(null, courseId, studentEmail, amount))
        log.atInfo().setMessage("Student enrolled")
            .addKeyValue("event", "enrollment.created")
            .addKeyValue("enrollmentId", saved.id)
            .addKeyValue("courseId", courseId)
            .addKeyValue("course", course.title)
            .addKeyValue("amount", amount)
            .addKeyValue("student", maskEmail(studentEmail))
            .log()

        meters.counter("enrollments.created", "courseId", courseId.toString()).increment()

        return saved
    }

    fun get(enrollmentId: Long): Enrollment =
        enrollments.findById(enrollmentId) ?: throw EnrollmentNotFoundException(enrollmentId)
}
