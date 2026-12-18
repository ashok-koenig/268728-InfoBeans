package com.example.enrollment.application

import com.example.enrollment.domain.Cancellation
import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.EnrollmentRepository
import com.example.enrollment.domain.PaymentGateway
import com.example.enrollment.domain.RefundPolicy
import org.springframework.stereotype.Service
import java.time.Clock

@Service
class CancellationService(
    private val enrollments: EnrollmentRepository,
    private val courses: CourseRepository,
    private val payments: PaymentGateway,
    private val clock: Clock,
    private val refunds: RefundPolicy = RefundPolicy()
) {

    fun cancel(enrollmentId: Long, studentEmail: String): Cancellation = TODO("not written yet")
}