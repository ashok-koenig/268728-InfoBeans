package com.example.enrollment.domain;

import java.util.Optional;

public interface EnrollmentRepository {
    Enrollment save(Enrollment enrollment);

    boolean exists(long courseId, String studentEmail);

    Optional<Enrollment> findById(long id);
}
