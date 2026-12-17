package com.example.enrollment.infrastructure

import org.springframework.boot.CommandLineRunner
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class CourseSeeder(private val courses: CourseJpaRepository) : CommandLineRunner {
    override fun run(vararg args: String) {
        if (courses.count() == 0L) {
            courses.saveAll(
                listOf(
                    CourseEntity(1L, "Spring Boot Essentials", BigDecimal("499.00")),
                    CourseEntity(2L, "SQL for Beginners", BigDecimal("299.00")),
                    CourseEntity(3L, "Docker Basics", BigDecimal("349.00"))
                )
            )
        }
    }
}
