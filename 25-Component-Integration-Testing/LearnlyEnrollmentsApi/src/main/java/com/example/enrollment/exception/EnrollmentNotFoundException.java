package com.example.enrollment.exception;

public class EnrollmentNotFoundException extends RuntimeException {

    public EnrollmentNotFoundException(long enrollmentId) {
        super("Enrollment " + enrollmentId + " not found");
    }
}
