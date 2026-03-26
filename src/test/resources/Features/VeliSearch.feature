@web
Feature: Search Functionality

  Background:
    Given Browser is launched and home page is opened

  Scenario: Search for existing product
    When user searches for "Georgian Painters in Paris" in search box
    And user clicks on search button
    Then searched results should contain "Georgian Painters in Paris"


  Scenario: Search for non-existing product
    When user searches for "lkjlkjlkjlkj" in search box
    And user clicks on search button
    Then message should be displayed "Products not found"
