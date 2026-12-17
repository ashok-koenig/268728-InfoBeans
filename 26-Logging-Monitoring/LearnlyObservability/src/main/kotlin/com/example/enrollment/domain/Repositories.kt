package com.example.enrollment.domain

interface CourseRepository {
    fun findById(id: Long): Course?
}

interface EnrollmentRepository {
    fun save(enrollment: Enrollment): Enrollment
    fun exists(courseId: Long, studentEmail: String): Boolean
    fun findById(id: Long): Enrollment?
}
