package com.example.enrollment.domain

import java.math.BigDecimal

data class Enrollment(val id: Long?, val courseId: Long, val studentEmail: String, val amountPaid: BigDecimal)
