package com.example.enrollment.infrastructure;

import com.example.enrollment.domain.Course;
import com.example.enrollment.domain.CourseRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaCourseRepository implements CourseRepository {

    private final CourseJpaRepository jpa;

    public JpaCourseRepository(CourseJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Course> findById(long id) {
        return jpa.findById(id).map(CourseEntity::toDomain);
    }
}
