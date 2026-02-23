@7NowOrderHistory
Feature:7NowOrderHistory

  @DIGIX-T3379 @7NOrderHistory
  Scenario: DIGIX-T3379_Order History: Validate all the fields inside Order Details are having correct values
    And the user logs in the app
    And verify user is on the home page
    And user update the delivery address "39216"
    And user change the pickup address new flow to "39216"
    And the user scroll to text "Best Sellers"
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates price Summary on checkout screen with applicable discount when products added are 1 for "pickup" and country "US"
    And the user scroll up
    And the user scroll up
    Then user verifies checkout page when OrderType is "pickup", store is "33660"
    And the user taps on pay button
    And click on view order status and get "OrderID"
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And the user waits for "30" seconds
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user click on element "Order History"
    And user click on first order from order history or transaction history
    And user validates order details screen when orderType is "pickup" and order status "Complete" and "OrderID" and products added 1 and country "US"

#    Examples:
#      | mobileNumber |
#      | 5550004202   |

  @DIGIX-T3380 @7NOrderHistory
  Scenario: DIGIX-T3380_Order History: Validate "Get Help" link from Order Details does not show "Cancel Order"
    And the user logs in the app
    And verify user is on the home page
    Then user update the delivery address "39216"
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And the user waits for "10" seconds
    And the user taps on pay button
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    And the user waits for "30" seconds
    And user close feedback screen
    Then user clicks on help icon
    Then the user validates "Cancel Order" text is not present on the screen
    Then the user validates "I want to cancel my order" text is not present on the screen
    Then the user validates "HOW MAY WE HELP YOU" text is present on the screen
    Then the user validates "re eligible for a refund through" text is present on the screen
    And the user clicks on back button on Help Screen
    And user close order status screen
    And user is navigated to user profile screen
    And user click on element "Order History"
    And user click on first order from order history or transaction history
    And user verifies order status "delivered|complete|completed" in order details
    Then user clicks on help icon order details
    Then the user validates "Cancel Order" text is not present on the screen
    Then the user validates "I want to cancel my order" text is not present on the screen
    Then the user validates "HOW MAY WE HELP YOU" text is present on the screen
    Then the user validates "re eligible for a refund through" text is present on the screen
    And the user clicks on back button on Help Screen
    And user go back from Order Details

#    Examples:
#      | mobileNumber |
#      | 5550004203   |

  @DIGIX-T3377 @7NOrderHistory
  Scenario: DIGIX-T3377-[7N] Order History: Verify if latest order is appearing on top of the list after fulfilling it
    And the user logs in the app
    And verify user is on the home page
    Then user update the delivery address "39216"
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And the user waits for "30" seconds
    And user close feedback screen
    And user close order status screen
#    And user close feedback popup
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user click on first order from order history or transaction history
    And user verifies order status "delivered|complete|completed" in order details
    And user go back from Order Details
    And user clicks on back arrow button
#And user click on back button on Order History
    And user taps on cross button in User Profile
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then user verify order status for order placed
    And user cancels order
    And the user close the order details page using cross button
    And the user clicks on back button on Help Screen
    And user close order status screen
    And the user waits for "30" seconds
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
#    Then user click on 2 order in the list
    And user click on first order from order history or transaction history
    And user verify Canceled label

#    Examples:
#      | mobileNumber |
#      | 5550004200|

  @DIGIX-T3382 @7NOrderHistory
  Scenario Outline: DIGIX-T3382-[7N] Order History UI: Validate the UI of Order History
    Given the user logs in with "<mobileNumber1>"
    And verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user verify text "Order History" is displayed
    Then user verifies "Chicken Tendis ToGo (7 Eleven)" "$10.88" "Nov 06" "Canceled" "" "" is present in the 1 index of order history
  #Bundle Delivery
    Then user verifies "7-Eleven" "$8.83" "Nov 06" "Canceled" "" "" is present in the 2 index of order history
    #  "PDE Order only Pickup"
    Then user verifies "7-Eleven" "$16.50" "Nov 03" "Complete" "7-Eleven Cash" "+$0.38" is present in the 4 index of order history
    # Canada Address Delivery
    Then user verifies "7-Eleven" "$12.60" "Nov 03" "Complete" "" "" is present in the 5 index of order history
     #Conv Address delivery
    Then user verifies "7-Eleven" "$12.26" "Nov 03" "Complete" "7-Eleven Cash" "+$0.18" is present in the 6 index of order history
      #UPX Address only Delivery
    Then user verifies "7-Eleven" "$10.00" "Nov 03" "Complete" "7-Eleven Cash" "+$0.07" is present in the 7 index of order history
    And user click on back button on Order History
    Then the user click on Sign Out button
    Given the user logs in with "<mobileNumber2>"
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user verify text "Order History" is displayed
    #PDI pickup
    Then user verifies "7-Eleven" "$3.22" "Nov 12" "Complete" "" "" is present in the 1 index of order history
    #Canada Pickup
    Then user verifies "7-Eleven" "$2.39" "Nov 12" "Complete" "7-Eleven Cash" "+$0.12" is present in the 2 index of order history
#    #Uxp Pickup
    Then user verifies "7-Eleven" "$3.93" "Nov 12" "Complete" "7-Eleven Cash" "+$0.16" is present in the 3 index of order history
#    #Pickup
    Then user verifies "7-Eleven" "$9.73" "Nov 12" "Canceled" "" "" is present in the 4 index of order history
#    #Conv Pickup
    Then user verifies "7-Eleven" "$4.56" "Nov 09" "Complete" "7-Eleven Cash" "+$0.19" is present in the 5 index of order history

    Examples:
      | mobileNumber1 |  | mobileNumber2 |
      | 5550004204|      | 5550004224|


  @DIGIX-T3378 @7NOrderHistory
  Scenario: DIGIX-T3378 Order History: Verify if the total amount seen on Order History matches with the Order Details receipt
    And the user logs in the app
    And verify user is on the home page
    Then user update the delivery address "39216"
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user notes the amount for the recent order in Order History
    And user selects RECENT transaction in transaction or Order  history
    And user verify text "Order Details" is displayed.
    And the user scroll to text "PAYMENT METHOD"
    And observe the total amount in receipt if it matches the Total Saved above

  @DIGIX-T3383 @7NOrderHistory
  Scenario Outline: DIGIX-T3383 Order History: Validate MP-only orders also appear on Conv-only experience.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "32504"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user verify text "Order History" is displayed
    Then user verifies "Chicken Tendis ToGo (7 Eleven)" "$10.62" "Nov 07" "Complete" "" "" is present in the 1 index of order history

    Examples:
      | mobileNumber |
      | 5550004211   |

  @DIGIX-T3385 @7NOrderHistory
  Scenario: DIGIX-T3385 Order History: User without Orders_All experiences
    And the user logs in the app
    And verify user is on the home page
    Then user update the delivery address "39216"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user checks order history UI screen view
    And user click on back button on Order History
    And user taps on cross button in User Profile
    Then user update the delivery address "32504"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user checks order history UI screen view
    And user click on back button on Order History
    And user taps on cross button in User Profile
    Then user update the delivery address "33660"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user checks order history UI screen view

  @DIGIX-T3381 @7NOrderHistory
  Scenario: DIGIX-T3381 Order History: Validate Convenience-only orders (Delivery and Pickup) also appear on MP-only experience.
    And the user logs in the app
    And verify user is on the home page
    Then user update the delivery address "33660"
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    Then user update the delivery address "33660"
    And user change the pickup address new flow to "33660"
    And the user scroll to text "Best Sellers"
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    And the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user close order status screen
    Then user update the delivery address "32504"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user verifies Pickup and Delivery Order Type details and status "delivered|complete|completed" are present on the Order History

  @DIGIX-T3384 @7NOrderHistory
  Scenario Outline: DIGIX-T3384-Order History: Validate UXP orders appear in MP-only & Conv-Only Order Tab
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address for "<deliveryAddressUX>"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user click on 2 order in the list
    And user verifies Unified address "<deliveryAddressUX>" orders are visible in "MP" order tab
    And user click on back button on Order History
    And user click on back button on Order History
    And user close user profile
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user click on 1 order in the list
    And user verifies Unified address "<deliveryAddressConvnc>" orders are visible in "Convenience" order tab

    Examples:
      | mobileNumber | deliveryAddressUX                      | deliveryAddressConvnc                    | deliveryAddressMP                   |
      | 5550004213   | 3200 Hackberry Road, Irving, TX, 75063 | 515 Saw Mill Road, West Haven, CT, 06516 | 5100 N 9th Ave, Pensacola, FL 32504 |

  @DIGIX-T3386 @7NOrderHistory @7NOrderDetails
  Scenario Outline: DIGIX-T3386-Order History: Verify 7-11 orders are appearing correctly in 7NOW Order History
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user validates order history visible in seven now application for recently played seven eleven app convenience orders

    Examples:
      | mobileNumber |
      | 5550004209   |

  @DIGIX-T3387 @7EOrderHistory @7NOrderDetails
  Scenario Outline: DIGIX-T3387-Order History: Verify 7NOW orders are appearing correctly in 7-11 Txn History
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    And the user clicks on User profile
    Then user clicks on transaction history in user profile
    #delivery cancel
    Then user click on 2 order in the list
    And user verifies Unified address "<deliveryAddressConvnc>" orders are visible in "QSR" order tab
    And the user scroll up
    Then the user validates "Canceled" text is displayed
    Then the user validates "7NOW Delivery" text is displayed
    And  user clicks on back arrow button
    #pickup complete
    Then user click on 3 order in the list
    Then the user validates "Complete" text is displayed
    Then the user validates "7NOW Pickup" text is displayed
    And  user clicks on back arrow button
    #pickup cancel
    Then user click on 4 order in the list
    Then the user validates "Canceled" text is displayed
    Then the user validates "7NOW Pickup" text is displayed
    And  user clicks on back arrow button
    #delivery complete
    Then user click on 5 order in the list
    And user verifies Unified address "<deliveryAddressConvnc>" orders are visible in "QSR" order tab
    And the user scroll up
    Then the user validates "Complete" text is displayed
    Then the user validates "7NOW Delivery" text is displayed
    And  user clicks on back arrow button

    Examples:
      | mobileNumber | deliveryAddressConvnc                    |
      | 5550005000   | 515 Saw Mill Road, West Haven, CT 06516 |

  @DIGIX-T3388 @7NOrderHistory
  Scenario Outline: DIGIX-T3388-Order History: Validate the cashback amount for Conv/QSR/bundle orders
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user verify text "Order History" is displayed
    Then user click on 6 order in the list
    Then the user validates "Complete" text is displayed
    And  user clicks on back arrow button
    Then user click on 5 order in the list
    Then verify label Cashback should be added to wallet
    And  user clicks on back arrow button
    Then user click on 4 order in the list
    Then the user validates "Complete" text is displayed
    And  user clicks on back arrow button
    Then user click on 3 order in the list
    Then verify Cashback should be added to wallet
    And  user clicks on back arrow button
    Then user click on 2 order in the list
    Then the user validates "Complete" text is displayed
    And  user clicks on back arrow button
    Then user verifies that no cashback is awarded after three transactions on the same day

    Examples:
      | mobileNumber |
      | 5550004211   |




