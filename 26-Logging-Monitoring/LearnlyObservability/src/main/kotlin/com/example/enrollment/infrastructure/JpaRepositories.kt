package com.example.enrollment.infrastructure

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.CourseRepository
import com.example.enrollment.domain.Enrollment
import com.example.enrollment.domain.EnrollmentRepository
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Component

interface CourseJpaRepository : JpaRepository<CourseEntity, Long>

interface EnrollmentJpaRepository : JpaRepository<EnrollmentEntity, Long> {
    fun existsByCourseIdAndStudentEmail(courseId: Long, studentEmail: String): Boolean
}

@Component
class JpaCourseRepository(private val jpa: CourseJpaRepository) : CourseRepository {
    override fun findById(id: Long): Course? = jpa.findById(id).map { it.toDomain() }.orElse(null)
}

@Component
class JpaEnrollmentRepository(private val jpa: EnrollmentJpaRepository) : EnrollmentRepository {
    override fun save(enrollment: Enrollment): Enrollment = jpa.save(EnrollmentEntity.from(enrollment)).toDomain()

    override fun exists(courseId: Long, studentEmail: String): Boolean =
        jpa.existsByCourseIdAndStudentEmail(courseId, studentEmail)

    override fun findById(id: Long): Enrollment? = jpa.findById(id).map { it.toDomain() }.orElse(null)
}
