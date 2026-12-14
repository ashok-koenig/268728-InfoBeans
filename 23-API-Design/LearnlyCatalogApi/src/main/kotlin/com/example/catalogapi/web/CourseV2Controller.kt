package com.example.catalogapi.web

import com.example.catalogapi.data.CatalogData
import com.example.catalogapi.model.CourseV2
import com.example.catalogapi.model.PageV2
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
//@RequestMapping("/api/v2/courses")
@RequestMapping("/api/courses")
class CourseV2Controller(private val catalog: CatalogData) {
    @GetMapping(version = "2.0")
    fun list(
        @RequestParam(defaultValue = "0") page: Int,
        @RequestParam(defaultValue = "20") size: Int
    ): PageV2<CourseV2> {
        val all = catalog.all()
        val from = minOf(page * size, all.size)
        val to = minOf(page + size, all.size)
        return PageV2(
            all.subList(from, to).map { CourseV2.from(it) },
            page,
            size,
            all.size.toLong())
    }

    @GetMapping(path = ["/{id}"] , version = "2.0")
    fun get(@PathVariable id: Long): CourseV2 = catalog.find(id)?.let { CourseV2.from(it) }
        ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Course $id not found")
}