package com.example.enrollment.bdd.pricing;

import com.example.enrollment.domain.Course;
import com.example.enrollment.domain.PricingPolicy;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PricingSteps {
    private final PricingPolicy policy;
    private Course course;
    private BigDecimal price;

    public PricingSteps(PricingPolicy policy) {
        this.policy = policy;
    }

    @Given("a course that costs {bigdecimal}")
    public void aCourseThatCosts(BigDecimal listPrice){
        course = new Course(1, "Spring Boot Essentials", listPrice);
    }

    @When("a student enrols without a coupon")
    public void enrolsWithoutCoupon() {
        price = policy.priceFor(course, null);
    }

    @When("a student enrols with the coupon {string}")
    public void enrolsWithCoupon(String coupon) {
        price = policy.priceFor(course, coupon);
    }

    @Then("the student pays {bigdecimal}")
    public void theStudentPays(BigDecimal expected){
        assertEquals(expected.setScale(2), price.setScale(2));
    }


}
