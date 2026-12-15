package com.example.catalogapi.web

import com.example.catalogapi.data.CatalogData
import com.example.catalogapi.model.CourseV2
import com.example.catalogapi.model.PageV2
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import io.swagger.v3.oas.annotations.media.Content
import io.swagger.v3.oas.annotations.media.Schema
import org.springframework.web.server.ResponseStatusException
import org.springframework.http.ProblemDetail

@Tag(name = "Courses v2", description = "The current catalogue contract: paging, price with currency")
@RestController
//@RequestMapping("/api/v2/courses")
@RequestMapping("/api/courses")
class CourseV2Controller(private val catalog: CatalogData) {

    @Operation(summary = "List courses", description = "One page of courses; use page and size")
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

    @Operation(summary = "Get one course")
    @ApiResponse(responseCode = "200", description = "The course")
    @ApiResponse(
        responseCode = "404", description = "No course with this id",
        content = [Content(schema = Schema(implementation = ProblemDetail::class))]
    )

    @GetMapping(path = ["/{id}"] , version = "2.0")
    fun get(@PathVariable id: Long): CourseV2 = catalog.find(id)?.let { CourseV2.from(it) }
        ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Course $id not found")
}