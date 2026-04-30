package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Hooks — runs before and after every Cucumber scenario.
 * Handles browser setup, teardown, and screenshot on failure.
 */
public class Hooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("▶ Starting scenario: " + scenario.getName());
        DriverManager.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        // Take screenshot on failure and embed in report
        if (scenario.isFailed()) {
            System.out.println("✗ Scenario FAILED: " + scenario.getName());
            try {
                byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Screenshot on failure");
            } catch (Exception e) {
                System.out.println("Could not capture screenshot: " + e.getMessage());
            }
        } else {
            System.out.println("✓ Scenario PASSED: " + scenario.getName());
        }
        DriverManager.quitDriver();
    }
}
