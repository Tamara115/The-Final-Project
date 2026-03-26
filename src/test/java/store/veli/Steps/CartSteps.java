

package store.veli.Steps;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import store.veli.Driver.DriverManager;
import store.veli.Utils.Utils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

/**
 * Step definition for Cart functionality.
 * Covers adding, verifying and removing product.
 * Language: English (configured via base.url = veli.store/en)
 * All element locators are based on English UI text
 */

public class CartSteps {
    WebDriver driver;
    Utils utils;

    /**
     * Constructor -initializes WebDriver and utility class for step definitions.
     */
    public CartSteps() {
        driver = DriverManager.getDriver();
        utils = new Utils(driver);
    }


    @And("user opens the product {string}")
    public void userOpensTheProduct(String product) {
        utils.click(By.xpath
                ("//a[contains(@class,'product-title-link') and contains(text(),'" + product + "')]"));


    }


    @And("user adds product to cart")
    public void userAddsProductToCart() {
        utils.closeAdPopup();
        utils.click(By.id("cart-button-z"));

    }

    @And("user opens cart")
    public void userOpensCart() {
        utils.click(By.id("cart-button"));
    }

    @Then("cart should contain {string}")
    public void cartShouldContain(String product) {
        WebElement item = utils.waitForElementToBeVisible(
                By.xpath("//a[contains(text(),'" + product + "')]"));
        String actual = item.getText();
        Assert.assertEquals(actual.toLowerCase(), product.toLowerCase(), "Product not found");


    }

    @And("user removes the product {string} from cart")
    public void userRemovesTheProductFromCart(String productName) {
        utils.closeAdPopup();
        By deleteBtn = By.xpath
                ("//a[contains(text(),'" + productName + "')]/ancestor::div[contains(@class, 'styled__CartItemCard')]//button[@class='delete']");
        utils.click(deleteBtn);
    }


    @Then("cart should not contain product {string}")
    public void cartShouldNotContainProduct(String product) {
        Boolean item = utils.waitForElementToBeInvisible(
                By.xpath("//div[contains(@class,'text')]//a[contains(text(),'"
                        + product + "')]"));
        Assert.assertTrue(item, "Product found in cart");
    }


}



