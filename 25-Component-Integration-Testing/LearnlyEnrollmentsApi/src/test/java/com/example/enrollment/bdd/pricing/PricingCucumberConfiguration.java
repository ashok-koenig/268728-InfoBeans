package com.example.enrollment.bdd.pricing;

import com.example.enrollment.domain.PricingPolicy;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.test.context.ContextConfiguration;

@CucumberContextConfiguration
@ContextConfiguration(classes = PricingPolicy.class)
public class PricingCucumberConfiguration {
}
