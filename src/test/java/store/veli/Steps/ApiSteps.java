package store.veli.Steps;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import store.veli.Utils.ApiManager;
import store.veli.Utils.ConfigReader;
import org.testng.Assert;

import java.util.List;

/**
 * Step definitions for API scenarios.
 * Covers response status, content validation and field verification.
 */

public class ApiSteps {
    private Response response;


    @Given("The base URI is configured")
    public void theBaseURIIsConfigured() {
        new ApiManager(ConfigReader.get("api.base.url"));
    }


    @When("I send a GET request to {string}")
    public void iSendAGETRequestTo(String endpoint) {
        response = ApiManager.get(endpoint);
    }

    @Then("response status code should be {int}")
    public void responseStatusCodeShouldBe(int expectedStatusCode) {
        Assert.assertEquals(response.statusCode(), expectedStatusCode, "Status codes mismatched");

    }

    @And("response should not be empty")
    public void responseShouldNotBeEmpty() {
        List<Object> products = response.jsonPath().getList("products");
        Assert.assertFalse(products.isEmpty(), "response is empty");

    }


    @And("each product description should not be empty")
    public void eachProductDescriptionShouldNotBeEmpty() {
        List<String> descriptions = response.jsonPath().getList("products.description");
        for (String description : descriptions) {
            Assert.assertNotNull(description, "description is null!");
            Assert.assertFalse(description.trim().isEmpty(), "description is empty");

        }
    }

    @And("product price should be >= {int}")
    public void productPriceShouldBe(float minPrice) {
        List<Float> prices = response.jsonPath().getList("products.price");
        for (Float price : prices) {
            Assert.assertNotNull(price, "price is null!");
            Assert.assertTrue(price >= minPrice, "Invalid price: " + price);

        }
    }


    @And("product title should contain {string}")
    public void productTitleShouldContain(String text) {
        String title = response.jsonPath().getString("title");
        Assert.assertNotNull(title);
        Assert.assertTrue(title.contains(text));
    }


}
