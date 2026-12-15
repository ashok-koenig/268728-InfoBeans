package com.example.enrollment.domain

interface CourseRepository {
    fun findById(id: Long): Course?
}
