@Smoke
Feature: To test the customer login for parabank

  Background:
    Given launch the application

@Regression
  Scenario: Login using invalid credentials
    When enter the username as "" and password as ""
    And click on login button
    Then validate error message
    And close the application
