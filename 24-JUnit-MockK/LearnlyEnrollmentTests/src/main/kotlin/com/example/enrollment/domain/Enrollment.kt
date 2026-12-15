package com.example.enrollment.domain

import java.math.BigDecimal
import java.time.LocalDate

data class Enrollment(
    val id: Long?,
    val courseId: Long,
    val studentEmail: String,
    val amountPaid: BigDecimal,
    val enrolledOn: LocalDate
)
