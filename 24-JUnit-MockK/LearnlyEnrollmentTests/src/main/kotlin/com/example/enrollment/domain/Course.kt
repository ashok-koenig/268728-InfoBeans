package com.example.enrollment.domain

import java.math.BigDecimal
import java.time.LocalDate

data class Course(
    val id: Long,
    val title: String,
    val price: BigDecimal,
    val startDate: LocalDate,
    val seats: Int
)
