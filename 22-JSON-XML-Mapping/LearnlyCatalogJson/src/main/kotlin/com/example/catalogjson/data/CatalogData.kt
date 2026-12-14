package com.example.catalogjson.data

import com.example.catalogjson.model.Course
import com.example.catalogjson.model.Instructor
import com.example.catalogjson.model.Level
import com.example.catalogjson.model.Money
import com.example.catalogjson.model.QuizLesson
import com.example.catalogjson.model.VideoLesson
import org.springframework.stereotype.Component
import java.math.BigDecimal
import java.time.Instant
import java.time.LocalDate

@Component
class CatalogData {
    private val asha = Instructor("Asha Rao", "asha@learnly.example")
    private val ravi = Instructor("Ravi Menon", "ravi@learnly.example")

    private val courses = listOf(
        Course(
            1L, "Spring Boot Essentials", null, Level.BEGINNER, Money(BigDecimal("499.00"), "INR"),
            LocalDate.of(2026, 3, 1), Instant.parse("2026-02-20T09:30:00Z"), "margin 40 percent", asha,
            listOf(VideoLesson("Welcome", 5), QuizLesson("Check yourself", 3)), listOf("java", "spring")
        ),
        Course(
            2L, "SQL for Beginners", "Query data with confidence", Level.BEGINNER, Money(BigDecimal("299.00"), "INR"),
            LocalDate.of(2026, 2, 10), Instant.parse("2026-02-01T08:00:00Z"), "bundle with Data Visualisation", ravi,
            listOf(VideoLesson("Your first SELECT", 12)), listOf()
        ),
        Course(
            3L, "Advanced Spring Data", null, Level.ADVANCED, Money(BigDecimal("999.50"), "INR"),
            LocalDate.of(2026, 11, 30), null, "not announced yet", asha,
            listOf(), listOf("java", "data")
        )
    )

    fun all(): List<Course> = courses

    fun find(id: Long): Course? = courses.firstOrNull { it.id == id }
}
