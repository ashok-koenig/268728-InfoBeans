package com.example.catalogjson.web

import com.example.catalogjson.data.CatalogData
import com.example.catalogjson.model.Course
import com.example.catalogjson.model.CourseDto
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/courses")
class CourseController(
    private val catalog: CatalogData
) {
    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): CourseDto = CourseDto.from(find(id))

    private fun find(id: Long): Course = catalog.find(id)
        ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Course $id not found")
}