package com.example.enrollment.bdd.integration;

import com.example.enrollment.infrastructure.CourseEntity;
import com.example.enrollment.infrastructure.CourseJpaRepository;
import com.example.enrollment.infrastructure.EnrollmentJpaRepository;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;
import tools.jackson.databind.json.JsonMapper;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class EnrolmentSteps {

    private final RestTestClient client;
    private final CourseJpaRepository courses;
    private final EnrollmentJpaRepository enrollments;
    private final JsonMapper json = JsonMapper.builder().build();

    // what this scenario remembers between its steps: Cucumber creates a new step object for every scenario
    private int status;
    private String body = "";
    private long lastEnrolmentId;

    public EnrolmentSteps(@Autowired RestTestClient client, @Autowired CourseJpaRepository courses,
                          @Autowired EnrollmentJpaRepository enrollments) {
        this.client = client;
        this.courses = courses;
        this.enrollments = enrollments;
    }

    @Given("an empty database with the two Learnly courses")
    public void emptyDatabase() {
        enrollments.deleteAll();
        courses.deleteAll();
        courses.saveAll(List.of(
                new CourseEntity(1L, "Spring Boot Essentials", new BigDecimal("499.00")),
                new CourseEntity(2L, "SQL for Beginners", new BigDecimal("299.00"))));
    }

    @When("{string} enrols in course {long} with coupon {string}")
    public void enrolsWithCoupon(String email, long courseId, String coupon) {
        enrol(email, courseId, coupon);
    }

    @When("{string} enrols in course {long}")
    public void enrols(String email, long courseId) {
        enrol(email, courseId, null);
    }

    @Then("the API answers with status {int}")
    public void responseStatusIs(int expected) {
        assertEquals(expected, status);
    }

    @Then("the student was charged {bigdecimal}")
    public void studentPays(BigDecimal expected) {
        BigDecimal actual = json.readTree(body).get("amountPaid").decimalValue();
        assertEquals(expected.setScale(2), actual.setScale(2));
    }

    @Then("the enrolment can be read back")
    public void canBeReadBack() {
        client.get().uri("/api/enrollments/" + lastEnrolmentId).exchange().expectStatus().isOk();
    }

    private void enrol(String email, long courseId, String coupon) {
        Map<String, Object> request = new HashMap<>();
        request.put("courseId", courseId);
        request.put("studentEmail", email);
        request.put("couponCode", coupon);
        var result = client.post().uri("/api/enrollments")
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .returnResult(String.class);
        status = result.getStatus().value();
        body = result.getResponseBody() == null ? "" : result.getResponseBody();
        if (status == 201) {
            lastEnrolmentId = json.readTree(body).get("id").asLong();
        }
    }
}
