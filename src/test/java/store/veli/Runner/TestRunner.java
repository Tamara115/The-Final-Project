package store.veli.Runner;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

/**
 * Main test runner class that executes Cucumber scenarios using TestNG
 */


@CucumberOptions(
        features = "src/test/resources/Features",
        glue = {"store.veli.Steps", "store.veli.Hooks"},
        plugin = {"pretty", "html:target/cucumber-report.html"},
        tags = "@web or @api"
)


public class TestRunner extends AbstractTestNGCucumberTests {

}


