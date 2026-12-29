@Sanity
Feature: To signup for new customer account

  Background:
    Given launch the application

  Scenario: Signup for new account
    Given user is naavigating to signup page
    When user entered signup details
      | Eliana | NA | Address | Citty | stati | 92222 | 9448848 | 222 | Ricardo7 | eliana7 | eliana7 |
    Then click on register button
    And Validate successful registration message
    And logout the application
    And close the application
