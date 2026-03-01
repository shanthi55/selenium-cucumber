package com.tau.runners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
	    glue = {"com.tau.steps"},
	    features = "classpath:",
	    plugin = {
	        "pretty",
	        "html:target/cucumber-report.html",
	        "json:target/cucumber-report.json"
	    },
	    monochrome = true
	)
public class RunCucumberTests {
}