package com.example.enrollment.infrastructure;

import com.example.enrollment.domain.Course;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "courses")
public class CourseEntity {

    @Id
    private long id;
    private String title;
    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    protected CourseEntity() {
    }

    public CourseEntity(long id, String title, BigDecimal price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    public Course toDomain() {
        return new Course(id, title, price);
    }
}
