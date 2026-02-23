@CheckoutWallet
Feature: Checkout with Stripe Card Payment

  @DIGIX-T4264
  Scenario Outline: DIGIX-T4264_Verify user able to activate Wallet with Gift Card in checkout.
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then user is on the home page validation
    And user taps on "Order" tab from home for "7Eleven" app
    And user adds the "27283" delivery address in the 7NOW channel within the 7‑Eleven app
    And user search for product "donut" in 7eleven app
    And User add product from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then the user navigates to the checkout screen
    And the transaction amount is stored
    And the system ensures the gift card "<GiftCardNumber>" has sufficient balance
    And the user clicks on + Add Payment Method button
    Then the payment methods bottom sheet is displayed
    And the user clicks on "7-Eleven Wallet" in payment methods bottom sheet
    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    And user closes the wallet onboarding sheet
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And the user navigates to the checkout screen
    And the primary payment method in the widget is "7-Eleven Wallet"
    And the "primary" payment method "7-Eleven Wallet" transaction amount is saved for verification
    And user clicks on pay button
    And the user clicks the order details button
    And verify order total in order details
    And verify 7-Eleven Wallet payment method and transaction amount in order details

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode | GiftCardNumber   |
      | 5550005782   | 5550005782@tcstestmail.com | Renata    | Metz     | US      | 75035   | 7777231777373160 |