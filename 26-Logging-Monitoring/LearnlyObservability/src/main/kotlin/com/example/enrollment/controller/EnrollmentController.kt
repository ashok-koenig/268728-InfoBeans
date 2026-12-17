package com.example.enrollment.controller

import com.example.enrollment.application.EnrollmentService
import com.example.enrollment.dto.EnrollmentRequest
import com.example.enrollment.dto.EnrollmentResponse
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.net.URI

@RestController
@RequestMapping("/api/enrollments")
class EnrollmentController(private val service: EnrollmentService) {

    @PostMapping
    fun enroll(@Valid @RequestBody request: EnrollmentRequest): ResponseEntity<EnrollmentResponse> {
        val enrollment = service.enroll(request.courseId, request.studentEmail, request.couponCode)
        val body = EnrollmentResponse.from(enrollment)
        return ResponseEntity.created(URI.create("/api/enrollments/${body.id}")).body(body)
    }

    @GetMapping("/{id}")
    fun get(@PathVariable id: Long): EnrollmentResponse = EnrollmentResponse.from(service.get(id))
}
