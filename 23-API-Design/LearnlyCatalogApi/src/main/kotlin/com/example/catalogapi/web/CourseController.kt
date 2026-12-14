package com.example.catalogapi.web

import com.example.catalogapi.data.CatalogData
import com.example.catalogapi.model.CourseV1
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/courses")
class CourseController(private val catalog: CatalogData) {

    @GetMapping(version = "1.0")
    fun list(@RequestParam(required = false) level: String?): List<CourseV1> =
        catalog.all()
            .filter { level == null || it.level.name.equals(level, true) }
            .map { CourseV1.from(it) }

    @GetMapping(path = ["/{id}"] , version = "1.0")
    fun get(@PathVariable id: Long): CourseV1? = catalog.find(id)?.let { CourseV1.from(it) }

}