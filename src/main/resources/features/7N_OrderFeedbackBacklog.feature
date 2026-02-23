Feature: 7Now_OrderFeedback

  @DIGIX-T3683 @OrderFeedback @7Now_OrderFeedback
  Scenario:DIGIX-T3683_[7N][Order Feedback Backlog]-Feedback: Validate Customer Feedback shows up after Order is fulfilled and app status changes
    Given the user logs in the app
    Then user select the delivery address "39216"
    And the user clicks on 7-Eleven icon in footer navigation bar

    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user taps on view cart button

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user verify feedback popup is visible

    And the user keep app in background and again keep in foreground
    And user verify feedback popup is visible
    Then user kills app
    Then user relaunch app alone
    And user verify feedback popup is visible
    And user uninstall app
    And user install the app
    And user verify feedback popup is visible


  @DIGIX-T3684 @OrderFeedback @7Now_OrderFeedback
  Scenario: DIGIX-T3684_[7N][Order Feedback Backlog]-Feedback: Verify if convenience feedback gets saved in db when User selects any star and taps on close X
    Given the user logs in the app
    Then user select the delivery address "33660"
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200

    And the user click on rating 2
    And user close feedback popup on order status page
    Then user verifies rating details in DB for "OrderID" and "BundleOrderID"

  @DIGIX-T3685 @OrderFeedback @7Now_OrderFeedback
  Scenario: DIGIX-T3685_[7N][Order Feedback Backlog]-Feedback: Verify that feedback is getting saved in db when User selects any star and taps on “Send Feedback”
    Given the user logs in the app
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200

    And user rates the order as 1 star
    And user submits rating
    Then user verifies rating details in DB for "OrderID" and "BundleOrderID"

  @DIGIX-T3686 @7Now_OrderFeedback
  Scenario: DIGIX-T3686_[7N][Order Feedback Backlog] - Feedback : check all options on feedback screen can be selected
    Given the user logs in the app
    Then user select the delivery address "38077"

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product detail page

    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"

    Then the user fulfills the delivery order using "OrderID" and response code should be 200

    And verify feedback popup and give rating 5
    Then user verifies rating details in DB for "OrderID" and "BundleOrderID"

  @DIGIX-T3687 @OrderFeedback @7Now_OrderFeedback
  Scenario:DIGIX-T3687_[7N][Order Feedback Backlog] - Unified experience store-Feedback for completed orders
    Given the user logs in the app
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user taps on view cart button

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And verify feedback popup and give rating 5
    Then user verifies rating details in DB for "OrderID" and "BundleOrderID"
    Then user close order status screen

    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user click on first order from order history or transaction history
    And user verify feedback popup is not visible on order details screen

  @DIGIX-T3688 @OrderFeedback @7Now_OrderFeedback
  Scenario: DIGIX-T3688_[7N][Order Feedback Backlog]-Feedback: Confirm Feedback works for PDI address
    Given the user logs in the app
    Then user select the delivery address "17545"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    Then user taps on cart for both apps
    And the user taps on view cart button

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And verify feedback popup and give rating 5
    Then user verifies rating details in DB for "OrderID" and "BundleOrderID"
    Then user close order status screen

    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user click on first order from order history or transaction history
    And user verify feedback popup is not visible on order details screen

  @DIGIX-T3710 @7Now_OrderFeedback
  Scenario: DIGIX-T3710_[7N][Order Feedback Backlog] - MP Only experience store-Feedback for completed orders
    Given the user logs in the app
    Then user select the delivery address "38077"

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product detail page

    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"

    Then the user fulfills the delivery order using "OrderID" and response code should be 200

    And verify feedback popup and give rating 5
    Then user verifies rating details in DB for "OrderID" and "BundleOrderID"
    Then user close order status screen
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user click on first order from order history or transaction history
    And verify Rate Your order section not display


  @DIGIX-T3711 @OrderFeedback @7Now_OrderFeedback
  Scenario: DIGIX-T3711_[7N][Order Feedback Backlog] - Convenience Only experience store-Feedback for completed orders
    Given the user logs in the app
    Then user select the delivery address "38077"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"

    Then user taps on cart for both apps
    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And verify feedback popup and give rating 5
    Then user verifies rating details in DB for "OrderID" and "BundleOrderID"
    Then user close order status screen

    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user click on first order from order history or transaction history
    And user verify feedback popup is not visible on order details screen

