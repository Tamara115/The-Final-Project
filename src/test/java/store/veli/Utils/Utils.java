package store.veli.Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


/**
 * Provides reusable utility methods for common WebDriver operations.
 * Includes methods for waits, clicks, element visibility, refresh.
 */

public class Utils {

    final WebDriver driver;
    private final WebDriverWait wait;


    public Utils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getLong("wait")));
    }


    public WebElement waitForElementToBeVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

    }


    public Boolean waitForElementToBeInvisible(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));

    }


    public WebElement waitForElementToBeClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));

    }

    // Sends text to element after waiting for visibility
    public void sendKeys(By locator, String text) {
        WebElement element = waitForElementToBeVisible(locator);
        element.clear();
        element.sendKeys(text);
    }

    // Clicks element after waiting for it to be clickable
    public void click(By locator) {
        WebElement element = waitForElementToBeClickable(locator);
        element.click();
    }

    // Returns text of visible element
    public String getText(By locator) {
        return waitForElementToBeVisible(locator).getText();

    }


    public void refreshPage() {
        driver.navigate().refresh();
    }

    //Checks if an element is displayed on the page
    public boolean isDisplayed(By locator) {
        return waitForElementToBeVisible(locator).isDisplayed();
    }


    // Closes ad popup if it appears on the page or inside an iframe.
    public void closeAdPopup() {
        By closeBtn = By.id("interactive-close-button");

        try {
            if (!driver.findElements(closeBtn).isEmpty()) {
                click(closeBtn);
                return;
            }

            for (WebElement frame : driver.findElements(By.tagName("iframe"))) {
                driver.switchTo().frame(frame);

                if (!driver.findElements(closeBtn).isEmpty()) {
                    click(closeBtn);
                    driver.switchTo().defaultContent();
                    return;
                }

                driver.switchTo().defaultContent();
            }
        } catch (Exception e) {
            driver.switchTo().defaultContent();
        }
    }


}



