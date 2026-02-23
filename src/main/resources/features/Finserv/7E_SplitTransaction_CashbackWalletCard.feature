@SplitTender
Feature: Checkout with Split Payment (Cashback, Wallet and Card )

  @DIGIX-T4192
  Scenario Outline: DIGIX-T4192_[7E]_Verify user able to make transaction with cashback, wallet & card when wallet is primary payment & wallet balance low
    Given The app is launched
    And the user logs in with "<mobileNumber>"
    And user taps on "Order" tab from home for "7Eleven" app
    Then the user app login stage account "<mobileNumber>"
    And user adds the "27283" delivery address in the 7NOW channel within the 7‑Eleven app
    Then the user add product "donut" with quantity 3 selection and navigates to checkout
    And the transaction amount is stored
    And system ensures "Cashback" balance at 10% of order total for "5550003430"
    And system ensures "Wallet" balance at 60% of order total for "5550003430"
    And And user navigates back and returns to checkout screen for updated balances
    Then the user navigates to the checkout screen
    And user verifies display of cashback component
    Then the primary payment method in the widget is "7-Eleven Wallet"
    And verify low wallet balance banner is displayed
    And verify Additional payment button is displayed
    And user enables cashback toggle
    And user clicks on Additional payment button
    And user stores and selects the 1 card from additional payment bottom sheet
    And verify secondary payment method in widget is "card"
    And user stores 7-Eleven Cash transaction amount
    And the "primary" payment method "7-Eleven Wallet" transaction amount is saved for verification
    And the "secondary" payment method "card" transaction amount is saved for verification
    And verify total of all payment amounts equals order total
    And user clicks on pay button
    And the user clicks the order details button
    And user stores the order number
    And verify 7-Eleven Cash payment method and transaction amount in order details
    And verify 7-Eleven Wallet payment method and transaction amount in order details
    And verify card payment method and transaction amount in order details
    And verify order total in order details
    And the user clicks the back button in the order details screen
    Then the user fulfills the delivery order with stored order ID and response code should be 200
    And user close rate your order bottom sheet
    And the user verifies that the order is delivered
    And the user clicks the close button in the order status screen
    And the user clicks left arrow in 7Now search results screen
    And user taps on "Home" tab from home for "7Eleven" app
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user clicks on first order in transaction history
    And verify 7-Eleven Cash payment method and transaction amount in transaction history
    And verify 7-Eleven Wallet payment method and transaction amount in transaction history
    And verify card payment method and transaction amount in transaction history
    And verify order total in transaction history

    Examples:
      | mobileNumber |
      | 5550005783   |