package com.example.enrollment.bdd.web;

import com.example.enrollment.application.EnrollmentService;
import com.example.enrollment.domain.Enrollment;
import io.cucumber.java.en.Given;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;

import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.when;

public class EnrolmentHttpSteps {

    private final MockMvc mockMvc;
    private final EnrollmentService service;


    public EnrolmentHttpSteps(@Autowired MockMvc mockMvc,@Autowired EnrollmentService service) {
        this.mockMvc = mockMvc;
        this.service = service;
        reset(service);
    }

    @Given("the service enrols {string} in course {long} as enrolment {long} for {bigdecimal}")
    public void serviceEnrols(String email, long courseId, long id, BigDecimal amount){
        when(service.enroll(courseId, email, null)).thenReturn(new Enrollment(id, courseId, email
        , amount));
    }
}
