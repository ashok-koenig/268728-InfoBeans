package com.example.enrollment.infrastructure;

import com.example.enrollment.domain.Enrollment;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

import java.math.BigDecimal;

@Entity
@Table(name = "enrollments",
        uniqueConstraints = @UniqueConstraint(name = "uk_course_student", columnNames = {"courseId", "studentEmail"}))
public class EnrollmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private long courseId;
    private String studentEmail;
    @Column(precision = 10, scale = 2)
    private BigDecimal amountPaid;

    protected EnrollmentEntity() {
    }

    public EnrollmentEntity(Long id, long courseId, String studentEmail, BigDecimal amountPaid) {
        this.id = id;
        this.courseId = courseId;
        this.studentEmail = studentEmail;
        this.amountPaid = amountPaid;
    }

    public static EnrollmentEntity from(Enrollment e) {
        return new EnrollmentEntity(e.id(), e.courseId(), e.studentEmail(), e.amountPaid());
    }

    public Enrollment toDomain() {
        return new Enrollment(id, courseId, studentEmail, amountPaid);
    }
}
