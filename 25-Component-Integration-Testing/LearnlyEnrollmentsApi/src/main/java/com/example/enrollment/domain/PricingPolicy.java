package com.example.enrollment.domain;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Component
public class PricingPolicy {

    public static final String STUDENT_COUPON = "STUDENT10";
    private static final BigDecimal STUDENT_FACTOR = new BigDecimal("0.90");

    public BigDecimal priceFor(Course course, String couponCode) {
        BigDecimal price = course.price();
        if (STUDENT_COUPON.equals(couponCode)) {
            price = price.multiply(STUDENT_FACTOR);
        }
        return price.setScale(2, RoundingMode.HALF_UP);
    }
}
