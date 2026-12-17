package com.example.enrollment.exception

class CourseNotFoundException(courseId: Long) : RuntimeException("Course $courseId not found")

class AlreadyEnrolledException(studentEmail: String, courseId: Long) :
    RuntimeException("$studentEmail is already enrolled in course $courseId")

class PaymentDeclinedException(studentEmail: String) : RuntimeException("Payment declined for $studentEmail")

class EnrollmentNotFoundException(enrollmentId: Long) : RuntimeException("Enrollment $enrollmentId not found")
