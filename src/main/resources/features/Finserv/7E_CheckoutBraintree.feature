@CheckoutBraintree

Feature: Checkout with Braintree Payment

  @DIGIX-T4171
  Scenario Outline: DIGIX-T4171_Add PayPal as a payment method during the checkout flow and complete the transaction.
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user taps on "Order" tab from home for "7Eleven" app
    And user adds the "27283" delivery address in the 7NOW channel within the 7‑Eleven app
    And user search for product "donut" in 7eleven app
    And User add product from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then the user navigates to the checkout screen
    And the user clicks on + Add Payment Method button
    Then the payment methods bottom sheet is displayed
    And the user clicks on "PayPal" in payment methods bottom sheet
    Then verify PayPal login screen displayed
    And user logs in to PayPal
      | email                                | password  |
      | sb-c6kvp6518840@personal.example.com | Test@1234 |
    Then the user navigates to the checkout screen
    And the transaction amount is stored
    Then the primary payment method in the widget is "PayPal"
    And user clicks on pay button
    And the user clicks the order details button
    And verify order total in order details
    And the payment method used for single tender transaction is "PayPal"

    Examples:
      | mobileNumber | email                     | firstName | lastName | country | zipCode |
      | 5550005780   | 5550005780@tcstestmail.com | Renata    | Metz     | US      | 75035   |