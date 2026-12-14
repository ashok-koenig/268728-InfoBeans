package com.example.catalogjson.model

import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonIgnore
import com.fasterxml.jackson.annotation.JsonInclude
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.annotation.JsonRootName
import tools.jackson.dataformat.xml.annotation.JacksonXmlProperty
import java.time.Instant
import java.time.LocalDate

//@JsonInclude(JsonInclude.Include.ALWAYS)
@JsonRootName("course")
data class CourseDto(
    @get:JacksonXmlProperty(isAttribute = true)
    val id: Long,
    @get:JsonProperty("name") val title: String,
    val subtitle: String?,
    val level: Level,
    val price: Money,
    @get:JsonFormat(pattern = "dd MMM yyyy")
    val launchDate: LocalDate,
    val publishedAt: Instant?,
    @get:JsonIgnore val internalNote: String,
    val instructor: String,
    @get:JsonInclude(JsonInclude.Include.NON_EMPTY)
    val tags: List<String>
) {
    companion object {
        fun from(c: Course)= CourseDto(
            c.id, c.title, c.subtitle, c.level, c.price,c.launchDate, c.publishedAt, c.internalNote,
            c.instructor.name, c.tags
        )
    }
}