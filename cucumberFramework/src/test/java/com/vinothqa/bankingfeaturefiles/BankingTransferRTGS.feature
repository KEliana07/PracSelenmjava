Feature: Account holder ttransfer money using RTGS option

  Scenario: Money transfer within bank
    When select transfer using rtgs option
    And select from account
    And Select to account
    And click on transfer button
    Then money transfered successfull
