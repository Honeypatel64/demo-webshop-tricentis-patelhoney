package com.tricentis.demowebshop.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
        (
                features = "src/test/resources/features",       //content root path
                glue = "com/tricentis/demowebshop/steps",   //source path
                plugin = {"html:target/cucumber-reports/cucumber.html",
                        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
                tags = "@smoke")

public class RunCukeTestSmoke extends AbstractTestNGCucumberTests {
}
