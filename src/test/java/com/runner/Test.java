package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;



@RunWith(Cucumber.class)
@CucumberOptions(

		features = "C:\\Users\\praka\\Selenium\\Singleton\\TestNG\\EcommerceCucumber\\src\\test\\java\\Features\\SampleLogin.feature",
		glue = "StepDefinitions",
		plugin = {"pretty", "html:reports/cucumberReport.html"},
		dryRun = false
		
		
		

		
		
		
)

public class Test {

}
