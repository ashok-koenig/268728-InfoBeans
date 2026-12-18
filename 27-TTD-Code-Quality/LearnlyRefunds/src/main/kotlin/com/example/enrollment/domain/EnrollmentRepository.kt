package com.example.enrollment.domain

interface EnrollmentRepository {
    fun findById(id: Long): Enrollment?

    fun delete(id: Long)
}
