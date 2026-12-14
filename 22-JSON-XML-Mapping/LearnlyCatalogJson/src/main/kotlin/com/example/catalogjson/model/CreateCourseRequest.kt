package com.example.catalogjson.model

import com.fasterxml.jackson.annotation.JsonAlias
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDate

data class CreateCourseRequest(
    @param:JsonProperty("name") @param:JsonAlias("title", "test")  val title: String?,
    val subtitle: String?,
    val level: Level?,
    val price: Money?,
    val launchDate: LocalDate?,
    val tags: List<String>?
)