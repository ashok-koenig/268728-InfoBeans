package com.example.enrollment.bdd.web;

import com.example.enrollment.application.EnrollmentService;
import com.example.enrollment.domain.Enrollment;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import java.math.BigDecimal;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

public class EnrolmentHttpSteps {

    private final MockMvc mockMvc;
    private final EnrollmentService service;

    private ResultActions response;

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

    @When("the client enrols {string} in course {long}")
    public void enrol(String email, long courseId) throws Exception {
        postBody("""
                {"courseId": %d, "studentEmail": "%s"}
                """.formatted(courseId, email));
    }

    @Then("the response status is {int}")
    public void responseStatusIs(int expected) throws Exception {
        response.andExpect(status().is(expected));
    }

    @Then("the Location header is {string}")
    public void location(String expected) throws Exception {
        response.andExpect(header().string("Location", expected));
    }

    @Then("the response field {string} is {bigdecimal}")
    public void numberField(String field, BigDecimal expected) throws Exception {
        response.andExpect(jsonPath("$." + field).value(expected.doubleValue()));
    }

    @When("the client posts this body")
    public void postThisBody(String body) throws Exception {
        postBody(body);
    }

    @Then("the response is a problem detail")
    public void problemDetail() throws Exception {
        response.andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_PROBLEM_JSON));
    }

    @Then("the service was never asked to enrol anyone")
    public void neverEnrolled() {
        verify(service, never()).enroll(anyLong(), anyString(), any());
    }

    private void postBody(String body) throws Exception {
        response = mockMvc.perform(post("/api/enrollments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body)
        );
    }
}
