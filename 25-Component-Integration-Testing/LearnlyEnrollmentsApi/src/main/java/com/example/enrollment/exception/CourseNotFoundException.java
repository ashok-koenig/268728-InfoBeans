package com.example.enrollment.exception;

public class CourseNotFoundException extends RuntimeException {

    public CourseNotFoundException(long courseId) {
        super("Course " + courseId + " not found");
    }
}
