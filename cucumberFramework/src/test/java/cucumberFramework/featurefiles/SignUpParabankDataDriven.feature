@Regression
Feature: To sifnup for new user account

  Scenario Outline: Signup for new user account
    Given launch the application
    And user is naavigating to signup page
    When enter first name as "<FirstName>" and last name "<LastName>"
    And enter addres as "<Address>", city as "<City>", state as "<State>" and zip code as "<ZipCode>"
    And enter phone number as "<Phonenumber>"
    And enter SSN as "<SSN>"
    And username as "<Username>", password as "<Password>" and confirmpassword as "<ConfirmPassword>"
    And click on register button
    Then Validate successful registration message
    And logout the application
    And close the application

    Examples:
      | FirstName | LastName | Address | City  | State | ZipCode | Phonenumber | SSN   | Username | Password | ConfirmPassword |
      | Elian     | NAd      | Address | Citty | stati | 92228   | 944898      | 2221  | katy8    | katy8    | katy8           |
      | maira     | NAwerd   | Addrr   | Cir   | stati | 888     | 944555898   | 22521 | Rosse1   | Rosse1   | Rosse1          |
