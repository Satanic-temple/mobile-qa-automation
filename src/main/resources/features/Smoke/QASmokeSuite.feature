@QASmokeSuite

Feature: Smoke Suite QA

    ##Login
  @DIGIX-T1809 @qapoc
  Scenario Outline:DIGIX-T1809- [Registration]  Verify the New User Registration on 7Eleven Consumer App  With New Phone Number
    Given The app is launched
#    And user clicks on privacy policy link
#    And validates privacy policy section for US and CA
#    And validates terms and conditions links for US and CA
#    And user clicks on back button on privacy policy and terms of use screen
    When the user taps on SignInOrRegister
    Then the user register the new user with invalid zipcode on QA build "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<invalid zipCode>"
    And user verifies Continue button is "not displayed"
    And user enters valid zipCode "<valid zipcode>"
    And the user clicks on continue button
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "39216"
    And user is navigated to user profile screen
    And user clicks on account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<valid zipcode>"
    And the user clicks on back button on account details page
    And user logs out from profile screen

    Examples:
      | mobileNumber | email               | firstName | lastName  | invalid zipCode |valid zipcode|
      | 5550009110   | 9110@testemail.com | Randy     | Strosin   | 3029            |     75035   |
