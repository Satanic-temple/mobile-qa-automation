@helpCenter

Feature: Help Center

  @DIGIX-T3110
  Scenario: DIGIX-T3110-[7E7N] [Help Center] [ZEN-T2104] Verify“I want to Cancel my order”is coming up on Active Order Help Screen
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And click on close order status
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
#    Then user validates help center screen
    Then user click on active order banner
    Then user validates Help screen for active screen
    And the user validates "I want to cancel my order" text is present on the screen
#    Then user verifies "I want to cancel my order" option is displayed

  @DIGIX-T3111
  Scenario: DIGIX-T3111-[7E7N] [Help Center] [ZEN-T2105] Verify Cancel Order popup should have the Cancel Reasons options
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And click on close order status
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
#    Then user validates help center screen
    Then user click on active order banner
    Then user validates Help screen for active screen
    And the user validates "I want to cancel my order" text is present on the screen
#    Then user verifies "I want to cancel my order" option is displayed
    Then user click on "I want to cancel my order"
    Then user verifies Cancel Order options

  @DIGIX-T3112
  Scenario: DIGIX-T3112-[7E7N] [Help Center] [ZEN-T2106] Verify customer is able to cancel Order (Order Status should be Submitted,Inprogress,Ready, Out for Delivery Only)
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And click on close order status
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then user click on active order banner
    Then user validates Help screen for active screen
    And the user validates "I want to cancel my order" text is present on the screen
#    Then user verifies "I want to cancel my order" option is displayed
    Then user click on "I want to cancel my order"
    Then user verifies Cancel Order options
    Then user click on "I no longer want it"
    Then user click on "Continue"
    Then user click on Cancel Order on confirmation popup
    Then user validates if the order got cancelled

  @DIGIX-T3115
  Scenario: DIGIX-T3115-[7N7E][Help Center][ZEN-T2124]Verify “I want to track my order” is coming up on Active Order Help Screen
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And click on close order status
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
#    Then user validates help center screen
    Then user click on active order banner
    Then user validates Help screen for active screen
    And the user validates "I want to track my order" text is present on the screen
#    Then user verifies "I want to track my order" option is displayed

  @DIGIX-T3123
  Scenario: DIGIX-T3123-[7E7N] [Help Center] [ZEN-T2163] - Verify user should be able to select any one of the options below after clicking any item in the list.1)Incorrect item(s)2)Missing item(s)3)Item quality issue.4)Damaged item(s)
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And click on close order status
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    Then user validates Help screen for completed order
    And user click on "Issue with order"
    Then select the item user needs help with
    Then user should see list of issues and select one of them
    Then user click on "Item quality issue"
    And user click on "Save"
    Then the user validates "1 Item quality issue" text is present on the screen

  @DIGIX-T3225
  Scenario: DIGIX-T3225-[7E7N][Help Center][ZEN-9644] - US - Verify user able to cancel the active delivery order from Cancel My Order deeplink 'Help' screen
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
#    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close Order Status Screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user waits for "15" seconds
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
#    And the user scroll down
    And user click on Order Changes and Issues in Help Center
    And user click on element "Can I cancel an order that was already placed?"
    And user waits explicitly 10 seconds max for element "Cancel My Order" to appear
    And user click on "Cancel My Order"
    And user click on "I want to cancel my order"
#    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And the user click on Cancel Order button on cancel order popup
    Then verify the order status is 'Canceled'

  @DIGIX-T3171
  Scenario: DIGIX-T3171-[7E7N] [Help Center] [ZEN-T2969] US- Verify 'Check Order Status' deeplink button should be available for active delivery orders
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And user close Order Status Screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
#    And the user scroll down
    And user click on Order Changes and Issues in Help Center
    And user click on element "How do I check the status of my order?"
    And user scroll down to "Check Order Status" be visible
    And user verify text "Check Order Status" is displayed

  @DIGIX-T3200
  Scenario: DIGIX-T3200-[7E7N][Help Center][ZEN-T3266] -Verify that Order details (Delivery Address, Order Items) is removed from the Order Help Screen for Conv Delivery Order
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And click on help icon on order details screen
    And the user validates "DELIVERY DETAILS" text is not present on the screen

  @DIGIX-T3207
  Scenario: DIGIX-T3207-[7E7N][Help Center][ZEN-T3854] - Verify whether Auto Refund is happening for Issue with Order-Item Quality Issue
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
    And user click on "Issue with order"
    Then select the item user needs help with
    Then user click on "Item quality issue"
    And the user click on save button
    Then user click on "Continue"
    And the user adds the text "Received wrong product" for submitting ticket in help center
    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
#    And user verify full or partial text "has been issued to your visa card" is displayed

  @DIGIX-T3209
  Scenario: DIGIX-T3209-[7E7N][Help Center][ZEN-T3856] - Verify whether Auto Refund is happening for Problem with driver-I didn't receive my order
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user waits for "5" seconds
    And user close feedback popup
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
    And user click on "Problem with driver"
    And the user select "I didn't receive my order" radio button
    Then user click on "Continue"
    And the user adds the text "Received wrong product" for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
#    And user verify full or partial text "has been issued to your visa card" is displayed

  @DIGIX-T3114
  Scenario: DIGIX-T3114-[7E7N] [Help Center] [ZEN-T2111] Verify Continue Button is Enabled only when you select any one of the Cancel Reasons options on Cancel Order popup
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "38463"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
#    Then the user fulfills the delivery order till in progress using "OrderID" and response code should be 200
    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and verify continue button is enabled

#    Examples:
#      | mobileNumber |
#      | 5550003039 |

  @DIGIX-T3116
  Scenario: DIGIX-T3116-[7E7N] [Help Center] [ZEN-T2128] Verify“Select Entire order”is coming up on Recent Order Help Screen
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
    And user click on element "Issue with order"
    And verify text on the screen "Select entire order"

#    Examples:
#      | mobileNumber |
#      | 5550003138 |

  @DIGIX-T3117
  Scenario: DIGIX-T3117-[7E7N] [Help Center] [ZEN-T2132] Verify“Order Never Delivered”is coming up on Recent Order Help Screen
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "38463"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
#    And user click on element "Help Center"
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
#    And user click on element "Order never delivered"
    And user verify text "Order never delivered" is displayed

#    Examples:
#      | mobileNumber |
#      | 5550003040 |

  @DIGIX-T3136
  Scenario: DIGIX-T3136-[7E7N] [Help Center] [ZEN-T2954] Verify that change order deep link should be available when user having  an active order -US user
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
#    And the user scroll down
    And user click on Order Changes and Issues in Help Center
#    And user validates help center screen
#    And user click on "Delivery & Pickup"
#    And user click on "Order Changes and Issues"
#    And user click on element "Order Changes and Issues"
#    And user click on chevron of "Can I change my order once it is placed?"
    And user click on chevron of "Can I change an order once it is placed?"
    And the user validates "Help with Order" text or content is present on the screen
    And user click on element "Help with Order"
    And the user validates "Help" text or content is present on the screen

#    Examples:
#      | mobileNumber |
#      | 5550001853   |

  @DIGIX-T3121
  Scenario: DIGIX-T3121-[7N7E] [Help Center] [ZEN-T2161] Verify "Issue with items" self service option is present for delivered/Pickedup orders in Help Screen.
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user close feedback screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user verify text "Issue with order" is displayed

#    Examples:
#      | mobileNumber |
#      | 5550003142  |

  @DIGIX-T3129 @only7Eleven
  Scenario: DIGIX-T3129-[7E] [Help Center] [ZEN-T2550] Verify users to be re-directed to the ‘Help’ screen for active orders if they select the help icon on the Order Status screen for active orders
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
#    Then the user fulfills the delivery order till in progress using "OrderID" and response code should be 200
    And click on help icon on order details screen
    And verify user is on Active order help screen
    And user close feedback screen

#    Examples:
#      | mobileNumber |
#      | 5550001836   |


  @DIGIX-T3120
  Scenario: DIGIX-T3120-[7E7N][Help Center][ZEN-T2146] - Verify Customer can submit a ticket using Problem with driver Fl
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Problem with driver"
    And the user select "Other" option and click on continue
    And the user adds the text "I wasn’t able to contact the driver" for submitting ticket in help center
    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center

#    Examples:
#      | mobileNumber |
#      | 5550003038 |
#5550003038

  @DIGIX-T3130
  Scenario Outline: DIGIX-T3130-[7E7N][Help Center][ZEN-T2596] - Verify Substituted items are showing up in Help screen “Issue with items“ self service flow.

    Given the user logs in and add products when order type is "delivery", country is "US",store is "39216" from Excel sheet category "availableProducts_39216"
      | productName                    |
      | Gatorade Cool Blue 28oz      |
      | Small Slurpee Pina Colada 12oz |

    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user gets product quantity and price for 2 products "<product1>" "<product2>"
    And verify user is on the cart page
    Then the user taps on manage substitutions link in cart page
    When the user selects "Replace with a similar item" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Replace with a similar item" dropdown option for product "<product2>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    When Order_Multiple_Substitution_Fulfil_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    When the order is processed using Skipkart and response code should be 200

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Issue with order"
#    And user verifies substituted items present in Help screen

    Examples:
      |product1                | product2                       |
      | Gatorade Cool Blue 28oz | Small Slurpee Pina Colada 12oz |
#  5550003039


  @DIGIX-T3172 #7NowAndroid
  Scenario: DIGIX-T3172-[7E7N] [Help Center] [ZEN-T2970] - US- Verify 'Check Order Status' deeplink should redirect user to the Help screen for active deliver orders
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user click on Order Changes and Issues in Help Center
#    And user click on element "How do I check the status of my order?"
    And user click on "How do I check the status of my order?" from Order Changes and Issues
#    And the user scroll down
    And user scroll down to "Check Order Status" be visible
    And user click on "Check Order Status"
    And verify "Order Status" screen after clicking on CTA button

#    Examples:
#      | mobileNumber |
#      | 5550003101 |
#  5550003051

  @DIGIX-T3173
  Scenario: DIGIX-T3173-[7E7N] [Help Center] [ZEN-T2971] - US- Verify 'Check Order Status' deeplink button should be hidden if there are no active delivery orders
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user click on Order Changes and Issues in Help Center
    And user click on "How do I check the status of my order?" from Order Changes and Issues
#    And user click on element "How do I check the status of my order?"
    And user verify text "Check Order Status" button is not displayed

#    Examples:
#      | mobileNumber |
#      | 5550003102 |

  @DIGIX-T3202
  Scenario: DIGIX-T3202-[7E7N] [Help Center] [ZEN-T3270] - Verify that user should only see the option to allow 7E/7N to access my camera when prompted to add a photo for Self Service Ticket
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user click on help center from user profile
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Order never delivered"
    And the user adds the text "Didn't receive order yet" for submitting ticket in help center
    And the user verify access to camera popup is present and add image
#    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center

#    Examples:
#      | mobileNumber |
#      | 5550003141 |

  @DIGIX-T3204
  Scenario: DIGIX-T3204-[7E7N][Help Center][ZEN-T3852] - Verify whether Auto Refund is happening for Issue with Order-Incorrect Items
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And click on help icon on order details screen
    And user close feedback screen
    And user click on element "Issue with order"
    And the user click down arrow button of select items screen for help center
    And user click on element "Incorrect item(s)"
    And the user scroll down
    And the user click on save button
    And the user clicks on continue button
    And the user adds the text "receive Incorrect item" for submitting ticket in help center
    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
    And user verify full or partial text "has been issued to your visa card" is displayed

  @DIGIX-T3208
  Scenario: DIGIX-T3208-[7E7N][Help Center][ZEN-T3852] - Verify whether Auto Refund is happening for Issue with Order-Damaged Items
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And click on help icon on order details screen
    And user close feedback screen
    And user click on element "Issue with order"
    And the user click down arrow button of select items screen for help center
    And user click on element "Damaged item(s)"
    And the user click on save button
    And the user clicks on continue button
    And the user adds the text "receive Damaged item" for submitting ticket in help center
    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
#    And user verify full or partial text "has been issued to your visa card" is displayed

  @DIGIX-T3135 #7EiOS
  Scenario: DIGIX-T3135-[7E7N] [Help Center] [ZEN-T2891] - Verify message "To help us solve this quickly please upload an image of the label for the incorrect item(s). Limit of 1 image.) on “Entire order incorrect” flow help screen for Delivery Order.
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close Order Status Screen
    And user close feedback screen
#    And the user go back to previous page
    And user click on home page
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Issue with order"
    And user click on element "Select entire order"
    And the user clicks on continue button
    And verify message for issue with order in help center

#    Examples:
#      | mobileNumber |
#      | 5550001805   |

#  @DIGIX-T3113 #In review
#  Scenario Outline: DIGIX-T3113-[7E7N] [Help Center] [ZEN-T2107] Verify Cancel confirmation Popup Message(Refund eligible)
#    Given the user logs in with "<mobileNumber>"
#    Then the user clicks on 7-Eleven icon in footer navigation bar
#    When the user taps on category "Deals"
#    And the user the add 2 product from PLP
#    And the user taps on view cart button
#    And user taps on continue to checkout button
#    Then verify Last chance before checkout screen
#    And user is navigated to checkout screen
#    When User makes payment with "Default" card
#    And click on view order status and get "OrderID"
#
#    And user close Order Status Screen
#    And user clicks on View Status from homepage
#    Then user clicks on help icon
#    And the user want to perform following action on help page "I want to cancel my order"
#    And the user select "I made a mistake" option and click on continue
#    And verify message refund is eligible for cancel order popup
#
#    Examples:
#      | mobileNumber |
#      | 5550001707   |
#    And verify message for issue with order in help center
#    And verify text on the screen "To help us solve this quickly please upload an image of the label for the incorrect item(s). Limit of 1 image.) (Size: 1MB or less. Format: png, jpeg, jpg, tiff, gif, HEIC)"
  @DIGIX-T3118
  Scenario: DIGIX-T3118-[7E7N] [Help Center] [ZEN-T2133] - Verify Customer can submit a ticket using Order Never Delivered Flow
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close Order Status Screen
    And user click on home page
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Order never delivered"
    And the user adds the text "Didn't receive order yet" for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center

#    Examples:
#      | mobileNumber |
#      | 5550001808   |

  @DIGIX-T3119 #7E
  Scenario: DIGIX-T3119-[7E7N] [Help Center] [ZEN-T2143] Verify “Problem with driver” popup should present the user with the options
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close Order Status Screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Problem with driver"
    And user checks problem with driver popup for the options in help center
#    And the user verify continue button is not displayed
    And user click on element "Driver behavior"
    And the user verify continue button is enabled

#    Examples:
#      | mobileNumber |
#      | 5550001809   |

  @DIGIX-T3132 #7E
  Scenario: DIGIX-T3132-[7E7N][Help Center][ZEN-T2879]Verify image required is removed if customer selected only missing item for Delivery Order
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close Order Status Screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Issue with order"
    And the user click down arrow button of select items screen for help center
    And user click on element "Missing item(s)"
    And the user click on save button
    And the user clicks on continue button
    And the user adds the text "Order not delivered" for submitting ticket in help center
    And verify image required is removed from the screen
    And the user taps on Submit button
    And verify ticket submitted successfully from help center

  @DIGIX-T3122 #7E
  Scenario: DIGIX-T3122-[7E7N] [Help Center] [ZEN-T2162] Verify "Select the item(s) you need help with" prompt is present with the items list and quantity with right arrow to the right of title of item under the "Help" title.
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close Order Status Screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Issue with order"
    And verify help screen to select items for recent order from help center

#    Examples:
#      | mobileNumber |
#      | 5550001807   |


  @DIGIX-T3131
  Scenario: DIGIX-T3131-[7E7N] [Help Center] [ZEN-T2878] - Verify  image required is removed  if customer selected only missing item for Pick Up Order
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the pickup store "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
# And user click on help center from user profile
#    And user click on recent order in help center
    Then select the order from transaction history
    And user click on element "Issue with order"
    And the user click down arrow button of select items screen for help center
    And user click on element "Missing item(s)"
    And the user scroll down
    And the user click on save button
    And the user clicks on continue button
    And the user adds the text "Order not delivered" for submitting ticket in help center
    And verify image required is removed from the screen
    And the user taps on Submit button
    And verify ticket submitted successfully from help center


  @DIGIX-T3168
  Scenario: DIGIX-T3168-[7E] [Help Center] [ZEN-T2963]  US- Verify 'Cancel My Order' deeplink button should be available for active delivery orders
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
#    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user click on Order Changes and Issues in Help Center
#    And user scroll to "Delivery & Pickup"
#    And user click on element "Delivery & Pickup"
#    And user click on element "Order Changes and Issues "
    And user click on element "Can I cancel an order that was already placed?"
    And user scroll to "Cancel My Order"
    And user verify text "Cancel My Order" is displayed


  @DIGIX-T3169
  Scenario: DIGIX-T3169-[7E] [Help Center] [ZEN-T2965] US- Verify 'Cancel My Order' deeplink button should be hidden if there are no active delivery orders
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user click on Order Changes and Issues in Help Center
#    And the user scroll down till "Delivery & Pickup" reached
#    And user scroll to "Delivery & Pickup"
#    And user click on element "Delivery & Pickup"
#    And user verify text "Order Changes and Issues " is displayed.
#    And user click on element "Order Changes and Issues "
#    And user verify text "Can I cancel an order that was already placed?" is displayed.
    And user click on chevron of "Can I cancel an order that was already placed?"
    And user verify text "Cancel My Order" is not displayed


  @DIGIX-T3170
  Scenario: DIGIX-T3170-[7E] [Help Center] [ZEN-T2964] US- Verify 'Cancel My Order' deeplink should redirect user to the Help screen for active deliver orders
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user click on Order Changes and Issues in Help Center
#    And user scroll to "Delivery & Pickup"
#    And user click on element "Delivery & Pickup"
#    And user click on element "Order Changes and Issues "
    And user click on element "Can I cancel an order that was already placed?"
#    And the user scroll down
#    And the user scroll down
    And user verify text "Cancel My Order" is displayed
    And user click on element "Cancel My Order"
    And user verify text "Help" is displayed.


  @DIGIX-T3206
  Scenario: DIGIX-T3206-[7E7N][Help Center][ZEN-T3854] - Verify whether Auto Refund is happening for Issue with Order-Item Quality Issue
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback popup
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then select the order from transaction history
    And user click on "Issue with order"
    Then select the item user needs help with
    Then user click on "Missing item(s)"
    And user click on element "Save"
    Then the user validates "1 Missing item(s)" text is present on the screen
    Then user click on "Continue"
    And the user adds the text "Received wrong product" for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
#    Then verify "We've received your request and will process it within 24-48 hours." message

  @DIGIX-T3197
  Scenario: DIGIX-T3197-[7E7N] [Help Center] [ZEN-T3208] - Verify that all Help Center options should be hidden except for “Contact us” when a user submits a refund
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
#  And user selects a seven eleven transaction in transaction history
    And user selects RECENT transaction in transaction or Order  history
    And user click on Question icon
    And user click on Order never delivered
    And the user validates "Contact Support" text is present on the screen
    And the user adds the text "Didn't receive order yet" for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
    And user verify Help is displayed
    And user verify Contact us is displayed


  @DIGIX-T3198
  Scenario: DIGIX-T3198-[7E7N][Help Center][ZEN-T3248] 7N/7E -Verify that User should see the options (Issue with Order,Order never delivered,Problem with Driver,Something Else) when an order is less than 24 hours old
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user close feedback screen
    And user close Order Status Screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user validates "How may we help you?" text is present on the screen
    And user click on recent order in help center
    And user validates order number "OrderID" in the screen
    And the user validates "Issue with order" text is present on the screen
    And the user validates "Order never delivered" text is present on the screen
    And the user validates "Problem with driver" text is present on the screen
    And the user validates "Something else" text is present on the screen


  @DIGIX-T3199
  Scenario: DIGIX-T3199-[7E7N][Help Center][ZEN-T3249] -Verify that User should see the options (Issue with Order,Order never delivered,Something Else) when an order is greater than 24 hours old & less than 7 days old
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
#    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And the user waits for "20" seconds
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user close Order Status Screen
    And user is navigated to user profile screen
    And user click on "Help Center"
    And the user validates "How may we help you?" text is present on the screen
#    And the user validates "Need help with something" text is present on the screen
    And user click on recent order in help center
    And user validates order number "OrderID" in the screen
    And the user validates "Issue with order" text is present on the screen
    And the user validates "Order never delivered" text is present on the screen
    And the user validates "Problem with driver" text is present on the screen
    And the user validates "Something else" text is present on the screen
    And the user clicks on back button
    And the user validates "How may we help you?" text is present on the screen
#    And the user validates "Need help with something" text is present on the screen
    And user backdate the order created date in DB for "OrderID"
    And user click on recent order in help center
#    And user validates order number "OrderID" in the screen
    And the user validates "Issue with order" text is present on the screen
    And the user validates "Problem with driver" text is present on the screen
    And the user validates "Something else" text is present on the screen
    And the user validates "Order never delivered" text is not present on the screen

#  5550003207
#  5550003208
#  5550003209
#  5550003210

  @DIGIX-T3215
  Scenario: DIGIX-T3215-[7E7N] [Help Center] [ZEN-T2109] - Verify that refund issued message is displayed after order is Cancelled(Refund eligible)
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
#    And click on view order status and get "OrderID"
    And user close Order Status Screen
    And the user clicks on User profile
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on active order banner
#    And user validates order number "OrderID" in the screen
    And the user validates "HOW MAY WE HELP YOU" text is present on the screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And user select the option from popup "Don't Cancel"
    And the user want to perform following action on help page "I want to cancel my order"
    And user click on "Other"
    And user enters "other reason entered" on Other option in Cancel Order in Help Center
    And user select the option from popup "Cancel Order"
    And the user waits for "5" seconds
    And user verifies order status "Canceled" in order details
    #####And the user validates "A refund has been issued to your original payment method" text or content is present on the screen
    And the user close the order details page using cross button
    And the user validates "HOW MAY WE HELP YOU" text is present on the screen
    And the user clicks on back button
    And the user validates "How may we help you?" text is present on the screen
    And user click on view recent orders or transactions
    And user click on first order from order history or transaction history
    And user validates order number "OrderID" in the screen
    And the user validates "A refund has been issued to your original payment method" text or content is present on the screen
    And the user validates "Canceled" text or content is present on the screen

#  5550003211
#  5550003212
#  5550003213
#  5550003214

  @DIGIX-T3216
  Scenario: DIGIX-T3216-[7E7N][Help Center][ZEN-T2129] Verify Customer can submit a ticket using Entire Order incorrect Flow
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Issue with order"
    And user click on "Select entire order"
    And user click on "Continue"
    And the user adds the text "did not received the item" for submitting ticket in help center
    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center

  @DIGIX-T3452
  Scenario: DIGIX-T3452_[7E7N][Refundability/Self-cancellation][Pickup] - Verify customer self cancellation message when order is READY
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the pickup store "39216"

    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button

    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When Order checkout is posted using checkoutInitiated api
    Then the response status should be 200
    And the response body should contain the expected checkout attributes

    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And the user validates "The store is working on your order. You can cancel now and receive a full refund." text or content is present on the screen

  @DIGIX-T3456
  Scenario: DIGIX-T3456_[7E7N][Refundability/Self-cancellation] [Pickup]- Verify customer self cancellation message when order is Submitted
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the pickup store "39216"

    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button

    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And the user validates "The store has received your order and is in the process of putting it together." text or content is present on the screen

  @DIGIX-T3457
  Scenario: DIGIX-T3457_[7E7N][Refundability/Self-cancellation] [Pickup] - Verify customer self cancellation message when order in Progress
    Given the user logs in the app
#    Then user add "1" products with quantity 1 to cart via API when order type is "pickup" and country is "US",store is "39216" from Excel sheet category "availableProducts_39216"
    Then user select the pickup store "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button

    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And the user validates "The store is working on your order. You can cancel now and receive a full refund." text or content is present on the screen

  @DIGIX-T3431
  Scenario: DIGIX-T3431_[7E7N][Refundability/Self-cancellation] [Delivery] - Verify customer self cancellation message when order is submitted and driver is not assigned
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And the user validates "The store has received your order and is in the process of putting it together." text or content is present on the screen

  @DIGIX-T3432
  Scenario: DIGIX-T3432_[7E7N][Refundability/Self-cancellation] [Delivery] - Verify customer self cancellation message when order is in Progress AND Driver is not assigned
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And the user validates "The store has received your order and is in the process of putting it together." text or content is present on the screen
    And user click on element "Cancel Order"
    And the user validates "Canceled" text or content is present on the screen



  @DIGIX-T3434
  Scenario: DIGIX-T3434-[7E7N][Refundability/Self-cancellation] [Delivery] - Verify customer self cancellation message when order is Ready and Driver is not assigned
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When Order_Ready_Status api is updated with order id
    Then the response status should be 200

#    And the response body should contain the expected Order_OutForDelivery_Status attributes

    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    Then the user validates "I want to cancel my order" text is present on the screen
    And user click on "I want to cancel my Order" option
    Then the user validates "Cancel Order" text is present on the screen
    And user click on "I no longer want it" option on cancel order screen
    And the user validates "The store has received your order and is in the process of putting it together." text or content is present on the screen


  @DIGIX-T3435
  Scenario: DIGIX-T3435-[7E7N][Refundability/Self-cancellation] [Delivery]  - Verify customer self cancellation message when order is Ready and Driver is Assigned
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When Order_Out_for_delivery_Status api is updated with order id
    Then the response status should be 200

#    And the response body should contain the expected Order_Ready_Status attributes

    When Skipkart_Confirmed accept post request is sent for orderID
    Then the response status should be 200

    When Skipkart_EnrouteToPickup post request is sent for orderID
    Then the response status should be 200

    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    Then the user validates "I want to cancel my order" text is present on the screen
    And user click on "I want to cancel my Order" option
    Then the user validates "Cancel Order" text is present on the screen
    And user click on "I no longer want it" option on cancel order screen
    And the user validates "We're on track to deliver your order. If you cancel now you'll be charged the full amount of your order." text or content is present on the screen





  @DIGIX-T3433
  Scenario: DIGIX-T3433-[7E7N][Refundability/Self-cancellation] [Delivery] - Verify customer self cancellation message when order is in progress and driver is assigned
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button

    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When Skipkart_Confirmed accept post request is sent for orderID
    Then the response status should be 200

    When Skipkart_EnrouteToPickup post request is sent for orderID
    Then the response status should be 200

    Then click on close order status
    Then click on back button from category "Best Sellers"
    And user is navigated to user profile screen
    And user click on help center from user profile
    Then user click on active order banner

#    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And the user validates "We're on track to deliver your order. If you cancel now you'll be charged the full amount of your order." text or content is present on the screen

  @DIGIX-T3178
  Scenario: DIGIX-T3178-[7E7N][Help Center][ZEN-T3197][ZenDesk] - Refund with Review -Verify that refund issue tracker should update the status Review to Resolution( approved)
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user click on help center from user profile
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Issue with order"
    #And user click on "Select entire order"
    And the user click down arrow button of select items screen for help center
    And user click on element "Incorrect item(s)"
    And the user click on save button
    And user click on "Continue"
    And the user adds the text "receive Incorrect item" for submitting ticket in help center
    #And the user adds the text "did not received the item" for submitting ticket in help center
    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
    And get ticket id from DB for "OrderID"
    And approved and refund api is requested for "OrderID" and ticket id stored in "ticketId"
    Then the user close the order details page using cross button
    Then user click on back button on help screen
    And user click on message box in help center
    And user click on recent message
    And user verify full or partial text "You should receive it in 5-10 business days." is displayed


  @DIGIX-T3174
  Scenario: DIGIX-T3174-[7E7N][Help Center][ZEN-T3197][ZenDesk] - Auto refund Eligible -Verify that refund issue tracker should be appear in Mobile app once self ticket is created and that is eligible for auto refund
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user is navigated to user profile screen
    And user click on help center from user profile
#    Then select the order from transaction history
    And user click on recent order in help center
    And user click on element "Issue with order"
    And user click on "Select entire order"
    And user click on "Continue"
    And the user adds the text "did not received the item" for submitting ticket in help center
    And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
    And get ticket id from DB for "OrderID"
    And approved and refund api is requested for "OrderID" and ticket id stored in "ticketId"
    Then the user close the order details page using cross button
    Then user click on back button on help screen
    And user click on message box in help center
    And user click on recent message
    And user verify full or partial text "You should receive it in 5-10 business days" is displayed
#    And user verify full or partial text "has been added to your 7-Eleven Wallet. Your funds are available now" is displayed


#    Examples:
#      | mobileNumber |
#      | 5550003730   |
#      | 5550003731   |
#      | 5550003732   |
#      | 5550003733   |

  @DIGIX-T3177
  Scenario: DIGIX-T3177_[7E7N] [Help Center] [ZEN-T3196] [Zendesk] - Auto-Refund Not Eligible (Refund with Escalation) -Verify that refund issue tracker should update the status from Review to Escalate and approved
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
    And user is navigated to user profile screen
    And user click on help center from user profile
    Then select the order from transaction history
#    And user click on recent order in help center
    And user click on element "Issue with order"
    #And user click on "Select entire order"
    And the user click down arrow button of select items screen for help center
    And user click on element "Missing item(s)"
    And the user click on save button
    And user click on "Continue"
    And the user adds the text "did not received the item" for submitting ticket in help center
    And verify image required is removed from the screen
    #And the user add the image for submitting ticket in help center
    And the user taps on Submit button
    And verify ticket submitted successfully from help center
    And get ticket id from DB for "OrderID"
#    And approved and refund api is requested for "OrderID" and ticket id stored in "ticketId"
    And Escalated and refund api is request for "OrderID" and ticket id stored in "ticketId"
    Then the user close the order details page using cross button
    Then user click on back button on help screen
    And user click on message box in help center
    And user click on recent message

#    Examples:
#      | mobileNumber |
#      | 5550003492   |

  @DIGIX-T3226 @12345
  Scenario: DIGIX-T3226-[7E7N] [Help Center] [ZEN-T2110] [ZenDesk] Verify that non-refund eligible message is displayed after order is Cancelled-Refund NOT eligible.
    Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
#    And the user waits for "20" seconds
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When Order_Out_for_delivery_Status api is updated with order id
    Then the response status should be 200

#   And the response body should contain the expected Order_OutForDelivery_Status attributes

    When Skipkart_Confirmed accept post request is sent for orderID
    Then the response status should be 200

    When Skipkart_EnrouteToPickup post request is sent for orderID
    Then the response status should be 200

    Then click on close order status
    Then click on back button from category "Best Sellers"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    Then user click on active order banner

    And user click on "I want to cancel my Order" option
    Then the user validates "Cancel Order" text is present on the screen
    And user click on "I no longer want it" option on cancel order screen
#    And user click on element "Cancel Order"
    And user click on Cancel order button popup
    And the user waits for "5" seconds
    Then the user close the order details page using cross button
    Then user click on back button on help screen
    And user click on "View all"
    And user selects recent transaction in help center view all
    And the user validates "We have cancelled your order. This order is not eligible for a refund." text or content is present on the screen


#    Examples:
#      | mobileNumber |
#      | 5550003750   |