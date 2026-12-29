Feature: Account holder ttransfer money using within bank option

  Scenario: Money transfer within bank
    When select transfer using within bank option
    And select from account
    And Select to account
    And click on transfer button
    Then money transfered successfull
