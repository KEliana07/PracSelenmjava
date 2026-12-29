Feature: Account holder ttransfer money using NEFT option

  Scenario: Money transfer within bank
    When select transfer using neft option
    And select from account
    And Select to account
    And click on transfer button
    Then money transfered successfull
