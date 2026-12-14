package com.example.catalogjson.model

import java.time.Instant
import java.time.LocalDate

class Course(
    val id: Long,
    val title: String,
    val subtitle: String?,
    val level: Level,
    val price: Money,
    val launchDate: LocalDate,
    val publishedAt: Instant?,
    val internalNote: String,
    val instructor: Instructor,
    val lessons: List<Lesson>,
    val tags: List<String>
)
