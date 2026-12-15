package com.example.enrollment.domain

interface EnrollmentRepository {
    fun save(enrollment: Enrollment): Enrollment
    fun countByCourse(courseId: Long): Int
    fun exists(courseId: Long, studentEmail: String): Boolean
}
