package com.example.catalogjson.model

import java.time.LocalDate

data class CreateCourseRequest(
    val title: String?,
    val subtitle: String?,
    val level: Level?,
    val price: Money?,
    val launchDate: LocalDate?,
    val tags: List<String>?
)