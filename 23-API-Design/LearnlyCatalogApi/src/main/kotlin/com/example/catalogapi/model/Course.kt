package com.example.catalogapi.model

import java.math.BigDecimal

data class Course(
    val id: Long,
    val title: String,
    val level: Level,
    val price: BigDecimal,
    val currency: String,
    val tags: List<String>
)
