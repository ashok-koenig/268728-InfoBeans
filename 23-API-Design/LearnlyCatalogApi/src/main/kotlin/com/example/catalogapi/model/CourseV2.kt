package com.example.catalogapi.model

import io.swagger.v3.oas.annotations.media.Schema

data class CourseV2(
    @field:Schema(description = "Id of the course", example = "1")
    val id: Long,
    @field:Schema(description = "Name of the course", example = "Spring Boot Essentials")
    val name: String,
    @field:Schema(description = "beginner, intermediate or advanced", example = "beginner")
    val level: String,
    val price: PriceV2,
    val tags: List<String>
) {
    companion object {
        fun from(c: Course) = CourseV2(
            c.id,
            c.title,
            c.level.name.lowercase(),
            PriceV2(c.price, c.currency),
            c.tags
        )
    }
}
