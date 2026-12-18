package com.example.enrollment.exception

class CourseNotFoundException(courseId: Long) : RuntimeException("Course $courseId not found")

class EnrollmentNotFoundException(enrollmentId: Long) : RuntimeException("Enrollment $enrollmentId not found")

class NotYourEnrollmentException(enrollmentId: Long) : RuntimeException("Enrollment $enrollmentId belongs to someone else")

class RefundFailedException(studentEmail: String) : RuntimeException("Refund failed for $studentEmail")
