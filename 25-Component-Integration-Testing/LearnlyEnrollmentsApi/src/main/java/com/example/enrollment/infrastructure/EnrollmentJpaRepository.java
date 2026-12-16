package com.example.enrollment.infrastructure;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentJpaRepository extends JpaRepository<EnrollmentEntity, Long> {

    boolean existsByCourseIdAndStudentEmail(long courseId, String studentEmail);
}
