Feature: MegaMenu
  @DIGIX-T2781
  Scenario Outline:  @DIGIX-T2781 Basket: Verify "Referral code applied " text should not display on the basket page if new user does not apply referral code during registrtaion flow
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And usr clicks on no button
#    Then user select the delivery address "39216"
    Then user adds different delivery address for "39216"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    Then user checks Referral code applied is not displayed

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | referralCode | country |
      | 5550001760   | 1760@testmail.com |   Emery   |   Swift  |  75035  |              | US      |
