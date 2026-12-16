package com.example.enrollment.bdd.web;

import com.example.enrollment.application.EnrollmentService;
import com.example.enrollment.controller.EnrollmentController;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@CucumberContextConfiguration
@WebMvcTest(EnrollmentController.class)
public class WebCucumberConfiguration {

    @MockitoBean
    EnrollmentService enrollmentService;
}
