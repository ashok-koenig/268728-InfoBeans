package com.example.enrollment.dto;

import com.example.enrollment.domain.Enrollment;

import java.math.BigDecimal;

public record EnrollmentResponse(long id, long courseId, String studentEmail, BigDecimal amountPaid) {

    public static EnrollmentResponse from(Enrollment e) {
        return new EnrollmentResponse(e.id(), e.courseId(), e.studentEmail(), e.amountPaid());
    }
}
