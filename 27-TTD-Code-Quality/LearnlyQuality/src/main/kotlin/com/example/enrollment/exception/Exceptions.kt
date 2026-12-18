package com.example.enrollment.exception

class CourseNotFoundException(
    courseId: Long,
) : RuntimeException("Course $courseId not found")

class CourseFullException(
    courseId: Long,
) : RuntimeException("Course $courseId has no free seats")

class AlreadyEnrolledException(
    studentEmail: String,
    courseId: Long,
) : RuntimeException("$studentEmail is already enrolled in course $courseId")

class PaymentDeclinedException(
    studentEmail: String,
) : RuntimeException("Payment declined for $studentEmail")

class EnrollmentNotFoundException(
    enrollmentId: Long,
) : RuntimeException("Enrollment $enrollmentId not found")

class NotYourEnrollmentException(
    enrollmentId: Long,
) : RuntimeException("Enrollment $enrollmentId belongs to someone else")

class RefundFailedException(
    studentEmail: String,
) : RuntimeException("Refund failed for $studentEmail")

class NotificationException(
    message: String,
) : RuntimeException(message)
