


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
 * Step definition for Login functionality.
 * Covers negative and positive test cases.
 * Language: English (configured via base.url = veli.store/en)
 * All element locators are based on English UI text
 */

public class LoginSteps {
    WebDriver driver;
    Utils utils;

    /**
     * Constructor -initializes WebDriver and utility class for step definitions.
     */
    public LoginSteps() {
        driver = DriverManager.getDriver();
        utils = new Utils(driver);
    }


    @Given("user is on home page")
    public void userIsOnHomePage() {
        driver.get(ConfigReader.get("base.url"));

    }

    @When("user clicks on login button")
    public void userClicksOnLoginButton() {
        utils.click(By.xpath("//button[@class='account glass-hover']"));
    }

    @And("user enters valid data")
    public void userEntersValidData() {
        utils.sendKeys(By.id("sigin-email"), ConfigReader.get("valid.user.email"));
        utils.sendKeys(By.id("signin-password"), ConfigReader.get("valid.user.password"));
    }

    @And("user clicks on log in button")
    public void userClicksOnLogInButton() {
        utils.click(By.xpath("//button[@class='styled__AuthPrimaryBtn-mh0716-2 dCwCil']"));


    }

    @Then("user should be successfully logged in")
    public void userShouldBeSuccessfullyLoggedIn() {
        By myAccountBtn = By.xpath("//button[normalize-space()='My account']");
        Assert.assertTrue(utils.isDisplayed(myAccountBtn), "User is not logged in");
        utils.refreshPage();
        Assert.assertTrue(utils.isDisplayed(myAccountBtn), "User is not logged  after refresh");

    }


    @And("user enters valid email and wrong password {string}")
    public void userEntersValidEmailAndWrongPassword(String password) {
        utils.sendKeys(By.id("sigin-email"), ConfigReader.get("valid.user.email"));
        utils.sendKeys(By.id("signin-password"), password);
    }


    @Then("error message should be displayed {string}")
    public void errorMessageShouldBeDisplayed(String error) {

        String errorMsg = utils.getText(
                By.xpath("//p[normalize-space()='" + error + "']"));
        Assert.assertEquals(errorMsg, error, "no error message is displayed");
    }


    @And("user enters non-existed email {string} and valid password")
    public void userEntersNonExistedEmailAndValidPassword(String email) {
        utils.sendKeys(By.id("sigin-email"), email);
        utils.sendKeys(By.id("signin-password"), ConfigReader.get("valid.user.password"));
    }


    @And("user keeps email and password fields empty")
    public void userKeepsEmailAndPasswordFieldsEmpty() {
        WebElement emailFld = utils.waitForElementToBeVisible(By.id("sigin-email"));
        WebElement passwordFld = utils.waitForElementToBeVisible(By.id("signin-password"));
        emailFld.clear();
        passwordFld.clear();
    }

    @Then("{string} and {string} validation messages should be displayed")
    public void andValidationMessagesShouldBeDisplayed(String emailValidation, String passwordValidation) {
        String emailFld = utils.getText(By.xpath("//span[normalize-space()='" + emailValidation + "']"));
        String passwordFld = utils.getText(By.xpath("//span[normalize-space()='" + passwordValidation + "']"));
        Assert.assertEquals(emailFld, emailValidation, "No validation message is displayed");
        Assert.assertEquals(passwordFld, passwordValidation, "No validation message is displayed");

    }


    @And("user enters valid email and short password {string}")
    public void userEntersValidEmailAndShortPassword(String password) {
        utils.sendKeys(By.id("sigin-email"), ConfigReader.get("valid.user.email"));
        utils.sendKeys(By.id("signin-password"), password);


    }

    @Then("Password validation message should be displayed {string}")
    public void passwordValidationMessageShouldBeDisplayed(String text) {
        String validationMsg = utils.getText(
                By.xpath("//span[normalize-space()='" + text + "']"));
        Assert.assertEquals(validationMsg, text, "No validation message is displayed");


    }
}


