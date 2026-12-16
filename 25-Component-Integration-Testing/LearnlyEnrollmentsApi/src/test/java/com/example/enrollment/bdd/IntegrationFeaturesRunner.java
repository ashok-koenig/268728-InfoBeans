package com.example.enrollment.bdd;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite(failIfNoTests = false)
@IncludeEngines("cucumber")
@SelectPackages("features.integration")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME , value = "com.example.enrollment.bdd.integration")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty, html:build/reports/cucumber/integration.html")
public class IntegrationFeaturesRunner {
}
