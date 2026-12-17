package com.example.enrollment.infrastructure

import com.example.enrollment.domain.Course
import com.example.enrollment.domain.Enrollment
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import jakarta.persistence.UniqueConstraint
import java.math.BigDecimal

@Entity
@Table(name = "courses")
class CourseEntity(
    @Id
    var id: Long = 0,
    var title: String = "",
    @Column(precision = 10, scale = 2)
    var price: BigDecimal = BigDecimal.ZERO
) {
    fun toDomain() = Course(id, title, price)
}

@Entity
@Table(
    name = "enrollments",
    uniqueConstraints = [UniqueConstraint(name = "uk_course_student", columnNames = ["courseId", "studentEmail"])]
)
class EnrollmentEntity(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,
    var courseId: Long = 0,
    var studentEmail: String = "",
    @Column(precision = 10, scale = 2)
    var amountPaid: BigDecimal = BigDecimal.ZERO
) {
    fun toDomain() = Enrollment(id, courseId, studentEmail, amountPaid)

    companion object {
        fun from(e: Enrollment) = EnrollmentEntity(e.id, e.courseId, e.studentEmail, e.amountPaid)
    }
}
