package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources", // Correct path to the feature file
        glue = "stepdefinitions", // Path to step definitions
        plugin = {"pretty", "html:target/cucumber-reports"} // Generate HTML report
)

public class TestRunner extends AbstractTestNGCucumberTests {
}
