package store.veli.Hooks;


import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import store.veli.Driver.DriverManager;

import java.io.File;
import java.io.IOException;


/**
 * Contains Cucumber hooks for test setup and cleanup.
 * Used to prepare browser state before UI scenarios and close browser after execution.
 */
public class Hooks {
    WebDriver driver;

    // runs before each UI scenario
    @Before("not @api")
    public void setup() {
        driver = DriverManager.getDriver();
        driver.manage().window().maximize();


    }

    // runs after each UI scenario
    @After("not @api")
    public void tearDown(Scenario scenario) {
        takeScreenshotIfFailed(scenario);
        DriverManager.quitDriver();

    }

    // takes screenshots if scenario fails
    public void takeScreenshotIfFailed(Scenario scenario) {
        WebDriver driver = DriverManager.getDriver();
        if (scenario.isFailed()) {
            try {
                // Captures screenshot for Cucumber HTML report
                byte[] reportScreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(reportScreenshot, "image/png", "Failed scenario screenshot");

                // Captures and save screenshot to local folder
                File folderScreenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
                FileUtils.copyFile(folderScreenshot, new File("screenshots/" + scenario.getName() + ".png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}


