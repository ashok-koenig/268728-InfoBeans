package com.example.enrollment.infrastructure;

import com.example.enrollment.domain.Enrollment;
import com.example.enrollment.domain.EnrollmentRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class JpaEnrollmentRepository implements EnrollmentRepository {

    private final EnrollmentJpaRepository jpa;

    public JpaEnrollmentRepository(EnrollmentJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        return jpa.save(EnrollmentEntity.from(enrollment)).toDomain();
    }

    @Override
    public boolean exists(long courseId, String studentEmail) {
        return jpa.existsByCourseIdAndStudentEmail(courseId, studentEmail);
    }

    @Override
    public Optional<Enrollment> findById(long id) {
        return jpa.findById(id).map(EnrollmentEntity::toDomain);
    }
}
