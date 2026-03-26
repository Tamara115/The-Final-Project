@web
Feature: Cart functionality

  Background:
    Given user is on home page


  Scenario: Verifying cart functionality
    When user searches for "Georgian Painters in Paris" in search box
    And user clicks on search button
    And user opens the product "Georgian Painters in Paris"
    And user adds product to cart
    And user opens cart
    Then cart should contain "Georgian Painters in Paris"


  Scenario: Removing product from cart
    Given user searches for "Georgian Painters in Paris" in search box
    And user clicks on search button
    And user opens the product "Georgian Painters in Paris"
    And user adds product to cart
    When user opens cart
    And user removes the product "Georgian Painters in Paris" from cart
    Then cart should not contain product "Georgian Painters in Paris"