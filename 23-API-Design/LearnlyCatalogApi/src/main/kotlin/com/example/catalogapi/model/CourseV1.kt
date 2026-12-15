package com.example.catalogapi.model

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "A course v1 schema")
data class CourseV1(
    @field:Schema(description = "Id of the course", example = "1")
    val id: Long,
    @field:Schema(description = "Name of the course", example = "Spring Boot Basics")
    val title: String,
    @field:Schema(description = "BEGINNER, INTERMEDIATE or ADVANCED", example = "BEGINNER")
    val level: String,
    @field:Schema(description = "Price of the course", example = "200.00")
    val price: Double
) {
    companion object {
        fun from(c: Course) = CourseV1(c.id, c.title, c.level.name, c.price.toDouble())
    }
}
