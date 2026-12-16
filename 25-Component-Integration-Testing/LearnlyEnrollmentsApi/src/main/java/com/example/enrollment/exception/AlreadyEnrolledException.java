package com.example.enrollment.exception;

public class AlreadyEnrolledException extends RuntimeException {

    public AlreadyEnrolledException(String studentEmail, long courseId) {
        super(studentEmail + " is already enrolled in course " + courseId);
    }
}
