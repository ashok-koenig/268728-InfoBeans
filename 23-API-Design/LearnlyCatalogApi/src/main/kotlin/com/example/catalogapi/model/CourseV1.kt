package com.example.catalogapi.model

data class CourseV1(
    val id: Long,
    val title: String,
    val level: String,
    val price: Double
) {
    companion object {
        fun from(c: Course) = CourseV1(c.id, c.title, c.level.name, c.price.toDouble())
    }
}
