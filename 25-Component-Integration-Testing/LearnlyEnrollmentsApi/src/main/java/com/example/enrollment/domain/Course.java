package com.example.enrollment.domain;

import java.math.BigDecimal;

public record Course(long id, String title, BigDecimal price) {
}
