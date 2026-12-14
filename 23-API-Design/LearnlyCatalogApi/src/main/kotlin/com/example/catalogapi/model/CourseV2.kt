package com.example.catalogapi.model

data class CourseV2(
    val id: Long,
    val name: String,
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
