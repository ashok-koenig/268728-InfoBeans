package com.example.catalogjson.model

import com.fasterxml.jackson.annotation.JsonIgnore
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.Instant
import java.time.LocalDate

data class CourseDto(
    val id: Long,
    @get:JsonProperty("name") val title: String,
    val subtitle: String?,
    val level: Level,
    val price: Money,
    val launchDate: LocalDate,
    val publishedAt: Instant?,
    @get:JsonIgnore val internalNote: String,
    val instructor: String,
    val tags: List<String>
) {
    companion object {
        fun from(c: Course)= CourseDto(
            c.id, c.title, c.subtitle, c.level, c.price,c.launchDate, c.publishedAt, c.internalNote,
            c.instructor.name, c.tags
        )
    }
}