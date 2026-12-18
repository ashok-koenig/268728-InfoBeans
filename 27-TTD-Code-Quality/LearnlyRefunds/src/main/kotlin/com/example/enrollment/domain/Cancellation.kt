package com.example.enrollment.domain

import java.math.BigDecimal

data class Cancellation(val enrollmentId: Long, val refund: BigDecimal)
