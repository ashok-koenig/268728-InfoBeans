package com.example.catalogapi.web

import com.example.catalogapi.data.CatalogData
import com.example.catalogapi.model.CourseV1
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
@Tag(name = "Course V1", description = "The original catalogue contract (deprecated)")
@RestController
@RequestMapping("/api/courses")
class CourseController(private val catalog: CatalogData) {

    @Operation(summary = "List courses", description = "All courses, optionally only one level")
    @GetMapping(version = "1.0")
    fun list(@RequestParam(required = false) level: String?): List<CourseV1> =
        catalog.all()
            .filter { level == null || it.level.name.equals(level, true) }
            .map { CourseV1.from(it) }

    @Operation(summary = "Get one course")
    @ApiResponse(responseCode = "200", description = "The course")
    @ApiResponse(
        responseCode = "404",
        description = "No course with this id",
        content = [Content(schema = Schema(implementation = ProblemDetail::class))]
    )
    @GetMapping(path = ["/{id}"] , version = "1.0")
    fun get(@PathVariable id: Long): CourseV1? = catalog.find(id)?.let { CourseV1.from(it) }

}