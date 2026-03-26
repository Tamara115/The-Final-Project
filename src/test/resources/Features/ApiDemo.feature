@api

Feature: Validate DummyJson API products

  Background:
    Given The base URI is configured


  Scenario: Validate retrieving all products
    When I send a GET request to "/products"
    Then response status code should be 200
    And response should not be empty


  Scenario: Validate product description is not empty
    When I send a GET request to "/products"
    Then response status code should be 200
    And each product description should not be empty


  Scenario: Validate product price
    When I send a GET request to "/products"
    Then response status code should be 200
    And product price should be >= 0


  Scenario Outline: Validate status code of endpoints
    When I send a GET request to "<endpoint>"
    Then response status code should be <statusCode>

    Examples:
      | endpoint      | statusCode |
      | /products/2   | 200        |
      | /products/3   | 200        |
      | /products/500 | 404        |


  Scenario: Validate product title contains expected text
    When I send a GET request to "/products/30"
    Then response status code should be 200
    And product title should contain "Kiwi"



























