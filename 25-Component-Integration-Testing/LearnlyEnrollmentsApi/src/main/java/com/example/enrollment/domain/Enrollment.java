package com.example.enrollment.domain;

import java.math.BigDecimal;

public record Enrollment(Long id, long courseId, String studentEmail, BigDecimal amountPaid) {
}
