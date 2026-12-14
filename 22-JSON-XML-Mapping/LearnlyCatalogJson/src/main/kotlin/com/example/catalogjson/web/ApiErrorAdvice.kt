package com.example.catalogjson.web

import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler

@RestControllerAdvice
class ApiErrorAdvice : ResponseEntityExceptionHandler()
