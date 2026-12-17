package com.example.enrollment.dto

import com.example.enrollment.domain.Enrollment
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Positive
import java.math.BigDecimal

data class EnrollmentRequest(
    @field:Positive
    val courseId: Long,
    @field:NotBlank @field:Email
    val studentEmail: String,
    val couponCode: String? = null
)

data class EnrollmentResponse(val id: Long, val courseId: Long, val studentEmail: String, val amountPaid: BigDecimal) {
    companion object {
        fun from(e: Enrollment) = EnrollmentResponse(e.id!!, e.courseId, e.studentEmail, e.amountPaid)
    }
}
