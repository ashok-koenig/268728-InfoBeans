package com.example.enrollment.domain;

import java.util.Optional;

public interface CourseRepository {
    Optional<Course> findById(long id);
}
