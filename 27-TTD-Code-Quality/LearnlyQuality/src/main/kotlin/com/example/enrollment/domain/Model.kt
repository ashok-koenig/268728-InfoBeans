package com.example.enrollment.domain

import java.math.BigDecimal
import java.time.LocalDate

data class Course(
    val id: Long,
    val title: String,
    val price: BigDecimal,
    val startDate: LocalDate,
    val seats: Int,
)

data class Enrollment(
    val id: Long?,
    val courseId: Long,
    val studentEmail: String,
    val amountPaid: BigDecimal,
    val enrolledOn: LocalDate,
)

data class PaymentResult(
    val approved: Boolean,
    val reference: String?,
)
