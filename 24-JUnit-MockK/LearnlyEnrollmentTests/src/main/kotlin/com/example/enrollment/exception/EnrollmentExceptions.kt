package com.example.enrollment.exception

class CourseNotFoundException(courseId: Long) : RuntimeException("Course $courseId not found")

class CourseFullException(courseId: Long) : RuntimeException("Course $courseId has no free seats")

class AlreadyEnrolledException(studentEmail: String, courseId: Long) :
    RuntimeException("$studentEmail is already enrolled in course $courseId")

class PaymentDeclinedException(studentEmail: String) : RuntimeException("Payment declined for $studentEmail")
