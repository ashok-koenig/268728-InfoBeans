package com.example.enrollment.domain

import java.math.BigDecimal

interface CourseRepository {
    fun findById(id: Long): Course?
}

interface EnrollmentRepository {
    fun save(enrollment: Enrollment): Enrollment

    fun countByCourse(courseId: Long): Int

    fun exists(
        courseId: Long,
        studentEmail: String,
    ): Boolean

    fun findById(id: Long): Enrollment?

    fun delete(id: Long)
}

interface PaymentGateway {
    fun charge(
        studentEmail: String,
        amount: BigDecimal,
    ): PaymentResult

    fun refund(
        studentEmail: String,
        amount: BigDecimal,
    ): PaymentResult
}

interface Notifier {
    fun sendReceipt(
        studentEmail: String,
        courseTitle: String,
        amount: BigDecimal,
    )

    fun sendCancellation(
        studentEmail: String,
        courseTitle: String,
        refund: BigDecimal,
    )
}
