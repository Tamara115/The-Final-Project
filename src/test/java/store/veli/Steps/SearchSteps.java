
package store.veli.Steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import store.veli.Driver.DriverManager;
import store.veli.Utils.ConfigReader;
import store.veli.Utils.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

/**
 * Step definition for product search functionality.
 * Covers existing and non-existing product searches.
 * Language: English (configured via base.url = veli.store/en)
 * All element locators are based on English UI text
 */


public class SearchSteps {
    WebDriver driver;
    Utils utils;

    /**
     * Constructor -initializes WebDriver and utility class for step definitions.
     */
    public SearchSteps() {
        driver = DriverManager.getDriver();
        utils = new Utils(driver);
    }


    @Given("Browser is launched and home page is opened")
    public void browserIsLaunchedAndHomePageIsOpened() {
        driver.get(ConfigReader.get("base.url"));
    }


    @When("user searches for {string} in search box")
    public void userSearchesForInSearchBox(String item) {
        utils.sendKeys(By.xpath("//input[@placeholder='Search for anything']"), item);

    }


    @And("user clicks on search button")
    public void userClicksOnSearchButton() {
        utils.click(By.xpath("//button[@title='search']"));


    }

    @Then("searched results should contain {string}")
    public void searchedResultsShouldContain(String product) {
        WebElement item = utils.waitForElementToBeVisible(
                By.xpath("(//a[@class='product-title-link'])[1]"));
        Assert.assertTrue(item.getText().contains(product));
    }


    @Then("message should be displayed {string}")
    public void messageShouldBeDisplayed(String expected) {
        WebElement message = utils.waitForElementToBeVisible(
                By.xpath("//*[normalize-space()='" + expected + "']"));
        String actual = message.getText();
        Assert.assertEquals(actual, expected);

    }


}
