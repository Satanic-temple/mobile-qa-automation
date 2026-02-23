@OrderDetails
Feature:OrderDetails

  @DIGIX-T3593 @7NOrderDetails
  Scenario: DIGIX-T3593 7N Reorder: Validate if Reordering items from delivery to pickup and vice versa is working
    And the user logs in the app
    And user update the delivery address "39216"
    And user change the pickup address new flow to "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user click on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When the user click on pay button
    And click on view order status and get "OrderID"
    And the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And the user waits for "5" seconds
    And user close feedback screen
    And user close order status screen
    Then user update the delivery address "39216"
    And the user clicks on User profile
    And user reorder products from order history
    And user validates the basket popup screen
    And verify user is on the cart page
    And the user verifies the cart page
    And user validate details for Cart screen
    And user clicks on continue to checkout button

    @DIGIX-T3590 @7NOrderDetails
    Scenario: DIGIX-T3590 7N Reorder: Verify Reorder with items added to basket not same as reorder items
      And the user logs in the app
      And user update the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And the user taps on view cart button
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And click on view order status and get "OrderID"
      And the user fulfills the delivery order using "OrderID" and response code should be 200
      And user close feedback screen
      And user close order status screen
      And the user adds any 1 products in the cart from HOME > "Deals"
      And the user clicks on User profile
      And user reorder products from order history
      And user validates the basket popup screen
      And validate one product added is not same as reorder item
      And verify user is on the cart page
      And the user verifies the cart page
      And user validate details for Cart screen
      And user clicks on continue to checkout button

    @DIGIX-T3591 @7NOrderDetails
    Scenario: DIGIX-T3591 7N Reorder: Verify Reorder with items added already to basket which are same as reorder items
      And the user logs in the app
      And user update the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Deals"
      And the user taps on view cart button
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And click on view order status and get "OrderID"
      And the user fulfills the delivery order using "OrderID" and response code should be 200
      And user close feedback screen
      And user close order status screen
      And the user scroll to text "Deals"
      And the user taps on category "Deals"
      And the user the add 1 product from PLP
      And click on back button from category "Deals"
      And the user clicks on User profile
      And user reorder products from order history
      And user validates the basket popup screen
      And validate one product added is same as reorder item
      And verify user is on the cart page
      And the user verifies the cart page
      And user validate details for Cart screen
      And user clicks on continue to checkout button
      #kukendhyl road address used earlier to place order so items in your cart have changed is coming when added products,

  @DIGIX-T3596 @7NOrderDetails
  Scenario: DIGIX-T3596 7N validate for PDI stores promo & cashback is Not showing up
    And the user logs in the app
    And user update the delivery address "40950"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects RECENT transaction in transaction or Order  history
    And user validates the promo tags and cashBack should Not appear in Rewards and savings section on order details page

  @DIGIX-T3592 @7NOrderDetails
  Scenario: DIGIX-T3592 7N Reorder: Validate if Reorder from an order having item qty more than 1 is working
    And the user logs in the app
    Then user update the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    Then user update the product quantity to 2
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    And the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects RECENT transaction in transaction or Order  history
    And the user scroll to text "Item Subtotal"
    And user notes the quantity and name and item amount from the purchased items section
    And the user scroll to text "Reorder"
    And user click on element "Reorder"
    And the user waits for "10" seconds
    And user validates the basket popup screen
    And verify user is on the cart page
    And the user verifies the cart page
    And user validate details for Cart screen
    And user checks whether the item name and item amount and item quantity is same as the order details page on reorder
    And user clicks on continue to checkout button

    @DIGIX-T3597 @7NOrderDetails @7EOrderDetails
    Scenario: DIGIX-T3597 [7E][7N] GP Free Item: Verify that the Gold pass free item on the post transaction receipt should have the Gold Pass free item tag in yellow
      And the user logs in the app
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And the user taps on view cart button
      And the user validates able for free item banner
      Then user click on add item
      And the user waits for "15" seconds
      And user validate yellow Gold Pass Free Item is displayed
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And the user waits for "10" seconds
      And click on view order status and get "OrderID"
      And the user fulfills the delivery order using "OrderID" and response code should be 200
      And user close feedback screen
      And user close order status screen
      And the user clicks on User profile
      And user clicks on transaction or order history in user profile
      And user selects RECENT transaction in transaction or Order  history
      And the user scroll down
      And the user scroll to text "Item Subtotal"
      And user verify text SevenEleven Gold Pass Free Item is displayed
      #pixel 9 scroll works fine but in samsung issue over pay and gp free item text

    @DIGIX-T3598 @7EOrderDetails @7NOrderDetails
    Scenario:DIGIX-T3598 Reorder: Verify Reorder of an order works  with items added to basket not same as reorder items
      And the user logs in the app
      Then user update the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And the user taps on view cart button
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And click on view order status and get "OrderID"
      And the user fulfills the delivery order using "OrderID" and response code should be 200
      And user close feedback screen
      And user close order status screen
      And the user adds any 1 products in the cart from HOME > "Deals"
      And the user clicks on User profile
      And user reorder products from order history
      And user validates the basket popup screen
      And validate one product added is not same as reorder item
      And verify user is on the cart page
      And the user verifies the cart page
      And user validate details for Cart screen
      And user clicks on continue to checkout button

    #    Examples:
    #      |mobileNumber|
    #      |5550004226|

    @DIGIX-T3600 @7NOrderDetails
    Scenario:DIGIX-T3600 Help Center from Order Status for in-progress order (from Order Details)
      And the user logs in the app
      And user update the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And user taps on back arrow button
      And the user taps on view cart button
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And the user waits for "10" seconds
      And click on view order status and get "OrderID"
      And user close feedback screen
      And user close order status screen
      And user clicks on View Status from homepage
      And user click on help icon on order status
      And user verify In progress order status
      Then user verify text "I want to track my order" is displayed.
      Then user verify text "I want to cancel my order" is displayed.
      Then user verify text "Something else" is displayed.
      And user click on something else option
      And user verify text "Contact Support" is displayed.
      And user verify Chat Support btn is displayed.
      And user verify text "Call Support" is displayed.
      And user click on cross utility Button
      And user taps on back arrow button
      And user click on cross button on order status page
      And verify user is on the home page
      And user update the delivery address "32806"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And user taps on back arrow button
      And the user taps on view cart button
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And the user waits for "10" seconds
      And click on view order status and get "OrderID"
      And user close feedback screen
      And user close order status screen
      And user clicks on View Status from homepage
      And user click on help icon on order status
      And user verify In progress order status
      Then user verify text "I want to track my order" is displayed.
      Then user verify text "I want to cancel my order" is displayed.
      Then user verify text "Something else" is displayed.
      And user click on something else option
      And user verify text "Contact Support" is displayed.
      And user verify Chat Support btn is displayed.
      And user verify text "Call Support" is displayed.
      And user click on cross utility Button

  #  Examples:
  #  |mobileNumber|
  #  |5550004230  |

    @DIGIX-T3599 @7NOrderDetails
    Scenario:DIGIX-T3599 Help Center access from Order Details opened from Order History
      And the user logs in the app
      And user is navigated to user profile screen
      And user clicks on transaction or order history in user profile
      And user selects RECENT transaction in transaction or Order  history
      And user click on Question icon
      And user Verify Order status
  #      And user click on something else option
      And user click on Contact us for Cancelled Order
      And user verify text "Contact Support" is displayed.
      And user verify Chat Support btn is displayed.
      And user verify text "Call Support" is displayed.
      And user click on cross utility Button
      And user taps on back arrow button
      And user go back from Order Details
      And the user waits for "5" seconds
      Then user click on second order in order history
      And the user waits for "10" seconds
      And user click on Question icon
      And user Verify Order status
      And user click on Contact us for Cancelled Order
      And user verify text "Contact Support" is displayed.
      And user verify Chat Support btn is displayed.
      And user verify text "Call Support" is displayed.

  #      Examples:
  #      |mobileNumber|
  #      |5550004227  |