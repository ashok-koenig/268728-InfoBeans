package com.example.enrollment.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record EnrollmentRequest(
        @NotNull @Positive Long courseId,
        @NotBlank @Email String studentEmail,
        String couponCode) {
}
