package com.example.enrollment.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler

@RestControllerAdvice
class ApiErrorAdvice : ResponseEntityExceptionHandler() {

    @ExceptionHandler(CourseNotFoundException::class, EnrollmentNotFoundException::class)
    fun notFound(e: RuntimeException): ProblemDetail = problem(HttpStatus.NOT_FOUND, e)

    @ExceptionHandler(AlreadyEnrolledException::class)
    fun conflict(e: RuntimeException): ProblemDetail = problem(HttpStatus.CONFLICT, e)

    @ExceptionHandler(PaymentDeclinedException::class)
    fun declined(e: RuntimeException): ProblemDetail = problem(HttpStatus.PAYMENT_REQUIRED, e)

    private fun problem(status: HttpStatus, e: RuntimeException) = ProblemDetail.forStatusAndDetail(status, e.message)
}
