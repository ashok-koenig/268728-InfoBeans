package com.example.enrollment.infrastructure;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class CourseSeeder implements CommandLineRunner {

    private final CourseJpaRepository courses;

    public CourseSeeder(CourseJpaRepository courses) {
        this.courses = courses;
    }

    @Override
    public void run(String... args) {
        if (courses.count() == 0) {
            courses.saveAll(List.of(
                    new CourseEntity(1L, "Spring Boot Essentials", new BigDecimal("499.00")),
                    new CourseEntity(2L, "SQL for Beginners", new BigDecimal("299.00"))));
        }
    }
}
