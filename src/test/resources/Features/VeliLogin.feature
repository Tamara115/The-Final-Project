@web
Feature: Login with valid and invalid data

  Background:
    Given user is on home page

  Scenario: Successful login with valid data
    When user clicks on login button
    And  user enters valid data
    And user clicks on log in button
    Then user should be successfully logged in


  Scenario: Login with incorrect password
    When user clicks on login button
    And user enters valid email and wrong password "12345678"
    And user clicks on log in button
    Then error message should be displayed "Invalid Email or Password"


  Scenario: login with non-existed email
    When user clicks on login button
    And user enters non-existed email "m@gmail.com" and valid password
    And user clicks on log in button
    Then error message should be displayed "Invalid Email or Password"


  Scenario: login with empty fields
    When user clicks on login button
    And user keeps email and password fields empty
    And user clicks on log in button
    Then "Email is required" and "Password is required" validation messages should be displayed

  Scenario: Login with password below minimum length
    When user clicks on login button
    And user enters valid email and short password "12345"
    And user clicks on log in button
    Then Password validation message should be displayed "Password must be 8 characters long"



