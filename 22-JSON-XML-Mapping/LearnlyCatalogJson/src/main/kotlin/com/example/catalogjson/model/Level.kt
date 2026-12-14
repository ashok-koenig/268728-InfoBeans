package com.example.catalogjson.model

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonValue

enum class Level(private val label: String) {
    BEGINNER("beginner"), INTERMEDIATE("intermediate"), ADVANCED("advanced");

    @JsonValue
    fun label(): String = label

    companion object {
        @JvmStatic
        @JsonCreator
        fun fromLabel(text: String): Level =
            entries.firstOrNull { it.label.equals(text, ignoreCase = true)}
                ?: throw IllegalArgumentException("Unknown level: $text")
    }
}
