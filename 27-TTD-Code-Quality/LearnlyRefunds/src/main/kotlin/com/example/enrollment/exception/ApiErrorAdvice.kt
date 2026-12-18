package com.example.enrollment.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ApiErrorAdvice {

    @ExceptionHandler(CourseNotFoundException::class, EnrollmentNotFoundException::class)
    fun notFound(e: RuntimeException): ProblemDetail = problem(HttpStatus.NOT_FOUND, e)

    @ExceptionHandler(NotYourEnrollmentException::class)
    fun forbidden(e: NotYourEnrollmentException): ProblemDetail = problem(HttpStatus.FORBIDDEN, e)

    @ExceptionHandler(RefundFailedException::class)
    fun refundFailed(e: RefundFailedException): ProblemDetail = problem(HttpStatus.PAYMENT_REQUIRED, e)

    private fun problem(status: HttpStatus, e: RuntimeException) = ProblemDetail.forStatusAndDetail(status, e.message)
}
