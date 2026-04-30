package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * TestRunner — entry point for the Cucumber BDD suite.
 *
 * Tags:
 *   @smoke     — critical path, run on every build
 *   @login     — login scenarios only
 *   @inventory — product listing/sorting scenarios
 *   @cart      — cart scenarios
 *   @checkout  — checkout scenarios
 *   @logout    — logout scenarios
 *   @negative  — negative/error path scenarios
 *
 * To run only smoke tests:
 *   mvn clean test -Dcucumber.filter.tags="@smoke"
 */
@CucumberOptions(
        features  = "src/test/resources/features",
        glue      = {"steps", "hooks"},
        tags      = "not @ignore",
        plugin    = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "summary"
        },
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
