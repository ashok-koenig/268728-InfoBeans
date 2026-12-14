package com.example.catalogapi.data

import com.example.catalogapi.model.Course
import com.example.catalogapi.model.Level
import org.springframework.stereotype.Component
import java.math.BigDecimal

@Component
class CatalogData {
    private val courses = mutableListOf(
        Course(1L, "Spring Boot Essentials", Level.BEGINNER, BigDecimal("499.00"), "INR", listOf("java", "spring")),
        Course(2L, "SQL for Beginners", Level.BEGINNER, BigDecimal("299.00"), "INR", listOf()),
        Course(3L, "Advanced Spring Data", Level.ADVANCED, BigDecimal("999.50"), "INR", listOf("java", "data"))
    )

    fun all(): List<Course> = courses.toList()

    fun find(id: Long): Course? = courses.firstOrNull { it.id == id }

    fun add(title: String, level: Level, price: BigDecimal): Course {
        val course = Course(courses.size + 1L, title, level, price, "INR", listOf())
        courses.add(course)
        return course
    }
}
