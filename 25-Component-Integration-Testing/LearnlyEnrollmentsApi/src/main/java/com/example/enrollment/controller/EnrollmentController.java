package com.example.enrollment.controller;

import com.example.enrollment.application.EnrollmentService;
import com.example.enrollment.domain.Enrollment;
import com.example.enrollment.dto.EnrollmentRequest;
import com.example.enrollment.dto.EnrollmentResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EnrollmentResponse> enroll(@Valid @RequestBody EnrollmentRequest request) {
        Enrollment enrollment = service.enroll(request.courseId(), request.studentEmail(), request.couponCode());
        EnrollmentResponse body = EnrollmentResponse.from(enrollment);
        return ResponseEntity.created(URI.create("/api/enrollments/" + body.id())).body(body);
    }

    @GetMapping("/{id}")
    public EnrollmentResponse get(@PathVariable long id) {
        return EnrollmentResponse.from(service.get(id));
    }
}
