package com.example.catalogjson.model

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonFormat
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.annotation.JsonRootName
import java.time.LocalDate

@JsonRootName("course")
data class CreateCourseRequest(
    @param:JsonProperty("name") @param:JsonAlias("title", "test")  val title: String?,
    val subtitle: String?,
    val level: Level?,
    val price: Money?,
    @param:JsonFormat(pattern = "dd MMM yyyy")
    val launchDate: LocalDate?,
    val tags: List<String>?
)