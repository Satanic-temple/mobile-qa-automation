@CheckoutStripe
Feature: Checkout with Stripe Card Payment

  @DIGIX-T4176
  Scenario Outline: DIGIX-T4176_Verify user can add card payment method and make transaction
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
    And the user clicks on "Credit or Debit Card" in payment methods bottom sheet
    Then the Add Card details screen is displayed
    When the user adds the card:
      | cardNumber       | expiryDate | cvv | cardName  | zipCode |
      | 4111111111111111 | 12/32      | 123 | Test User | 75035   |
    Then the user navigates to the checkout screen
    And the transaction amount is stored
    Then the primary payment method in the widget is "1111"
    And user clicks on pay button
    And the user clicks the order details button
    And the order total for single tender transaction is verified
    And the payment method used for single tender transaction is "1111"

    Examples:
      | mobileNumber | email                     | firstName | lastName | country | zipCode |
      | 5550005781   | 5550005781@tcstestmail.com | Renata    | Metz     | US      | 75035   |

  @DIGIX-T4177
  Scenario Outline: DIGIX-T4177_Verify the display of error alert while making transaction with declined card in checkout.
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
    And the user clicks on "Credit or Debit Card" in payment methods bottom sheet
    Then the Add Card details screen is displayed
    When the user adds the card:
      | cardNumber                | expiryDate | cvv | cardName  | zipCode |
      | 4000000000000341 | 12/30      | 123 | Test User | 75035   |
    Then the user navigates to the checkout screen
    Then the primary payment method in the widget is "0341"
    And the transaction amount is stored
    And user clicks on pay button
    Then Declined card alert displayed
    Then verify declined card alert
    Then dismiss declined card alert

    Examples:
      | mobileNumber | email                     | firstName | lastName | country | zipCode |
      | 5550003425   | 550003425@tcstestmail.com | Renata    | Metz     | US      | 75035   |

  @DIGIX-T4178
  Scenario Outline: DIGIX-T4178_Verify user able to make transaction with different payment method, if default card is expired
    Given the user logs in with "<mobileNumber>"
    And user taps on "Order" tab from home for "7Eleven" app
    And user adds the "27283" delivery address in the 7NOW channel within the 7‑Eleven app
    And user search for product "donut" in 7eleven app
    And User add product from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then the user navigates to the checkout screen
    And verify expired card message displayed
    And verify Pay CTA is disabled
    Then click on default payment method
    Then verify Payment Method bottom sheet
    Then Select "7-Eleven Wallet" payment method from bottom sheet
    Then the primary payment method in the widget is "7-Eleven Wallet"
    And  Pay CTA is enabled
    And the transaction amount is stored
    And user clicks on pay button
    And the user clicks the order details button
    And the order total for single tender transaction is verified
    And the payment method used for single tender transaction is "7-Eleven Wallet"

    Examples:
      | mobileNumber |
      | 6102442759   |

  @DIGIX-T4179
  Scenario Outline: DIGIX-T4179_Verify the display of error alert while making transaction with Insufficient funds card in checkout.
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
    And the user clicks on "Credit or Debit Card" in payment methods bottom sheet
    Then the Add Card details screen is displayed
    When the user adds the card:
      | cardNumber                | expiryDate | cvv | cardName  | zipCode |
      | 4000058400000071 | 12/30      | 123 | Test User | 75035   |
    Then the user navigates to the checkout screen
    Then the primary payment method in the widget is "0071"
    And the transaction amount is stored
    And user clicks on pay button
    Then Insufficient funds alert displayed
    Then verify Insufficient funds alert
    Then dismiss Insufficient funds alert

    Examples:
      | mobileNumber | email                         | firstName | lastName | country | zipCode |
      |  5550004817  | 5550004817@tcstestmail.com    | Test User | Test     | US      | 75035   |


  @DIGIX-T4183
  Scenario Outline: DIGIX-T4183_Verify the display of duplicate payment method alert while adding existing card in checkout flow.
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
    And the user clicks on "Credit or Debit Card" in payment methods bottom sheet
    Then the Add Card details screen is displayed
    When the user adds the card:
      | cardNumber                    | expiryDate | cvv | cardName  | zipCode |
      | 5555555555554444 | 12/30      | 123 | Test User | 75035   |
    Then the user navigates to the checkout screen
    Then the primary payment method in the widget is "4444"
    Then click on default payment method
    Then the payment methods bottom sheet is displayed
    And the user clicks on "Credit or Debit Card" in payment methods bottom sheet
    Then the Add Card details screen is displayed
    When the user adds the card:
      | cardNumber                    | expiryDate | cvv | cardName  | zipCode |
      | 5555555555554444 | 12/30      | 123 | Test User | 75035   |
    Then Duplicate Payment method alert displayed
    Then verify Duplicate Payment method alert
    Then dismiss Duplicate Payment method alert

    Examples:
      | mobileNumber | email                         | firstName | lastName | country | zipCode |
      |  5550004817  | 5550004817@tcstestmail.com    | Test User | Test     | US      | 75035   |

