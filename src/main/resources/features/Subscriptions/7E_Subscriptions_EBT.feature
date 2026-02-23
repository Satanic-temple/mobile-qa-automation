@subscription
Feature: 7-Eleven Gold Landing Page - EBT Flow

  @DIGIX-T4182
  Scenario Outline: EBT banner shows on Gold Pass Landing Page after adding EBT card
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user is redirected to the home page
    And the user navigate to user profile from home page
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user validate EBT Payment along with New label is present
    And click on EBT card
    And verifies user is on Add EBT Card Page and About SNAP is displayed
    And Add EBT card number "<ebtCardNumber>"
    And navigate back form EBT
    And user close user profile
    When user opens gold pass from mega menu entry point
    Then verify user navigates to gold pass subscription screen
    And verify gold pass landing page with EBT banner is displayed
    Examples:
      | mobileNumber | email                     | firstName | lastName | country | zipCode | ebtCardNumber       |
      | 7112345681   | 7112345681@testmail.com   | Renata    | Metz     | US      | 75035   | 9999 9999 9999 9999 |