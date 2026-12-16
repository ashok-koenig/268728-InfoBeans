package com.example.enrollment.application;

import com.example.enrollment.domain.Course;
import com.example.enrollment.domain.CourseRepository;
import com.example.enrollment.domain.Enrollment;
import com.example.enrollment.domain.EnrollmentRepository;
import com.example.enrollment.domain.PricingPolicy;
import com.example.enrollment.exception.AlreadyEnrolledException;
import com.example.enrollment.exception.CourseNotFoundException;
import com.example.enrollment.exception.EnrollmentNotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class EnrollmentService {

    private final CourseRepository courses;
    private final EnrollmentRepository enrollments;
    private final PricingPolicy pricing;

    public EnrollmentService(CourseRepository courses, EnrollmentRepository enrollments, PricingPolicy pricing) {
        this.courses = courses;
        this.enrollments = enrollments;
        this.pricing = pricing;
    }

    public Enrollment enroll(long courseId, String studentEmail, String couponCode) {
        Course course = courses.findById(courseId).orElseThrow(() -> new CourseNotFoundException(courseId));
        if (enrollments.exists(courseId, studentEmail)) {
            throw new AlreadyEnrolledException(studentEmail, courseId);
        }
        BigDecimal amount = pricing.priceFor(course, couponCode);
        return enrollments.save(new Enrollment(null, courseId, studentEmail, amount));
    }

    public Enrollment get(long enrollmentId) {
        return enrollments.findById(enrollmentId).orElseThrow(() -> new EnrollmentNotFoundException(enrollmentId));
    }
}
