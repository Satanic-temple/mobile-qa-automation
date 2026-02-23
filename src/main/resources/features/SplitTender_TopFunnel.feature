@SplitTender_TopFunnel

Feature:  Split Tender TopFunnel Validations

  @DIGIX-T3694 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3694[7E7N][Split Tender][CANOWV2-T10944]- Verify both order history and transaction history for an order with wallet + card
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName  |
      | Doritos Cool Ranch 9.25oz |
    Then verify user is on the home page
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user increase the product quantity for "Doritos Cool Ranch 9.25oz" by 2 by using product name
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "WalletAndCard"
    And the user click on pay button
    And click on view order status and get "OrderID"
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "WalletAndCard"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550003871  |

  @DIGIX-T3690 @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3690 :[7E7N][Split Tender] [CANOWV2-T10862]- Verify bundle order to use cashback for qsr(full amount) and some amount to conv
    Given the user loads Partial cashBack balance for "<mobileNumber>" for Bundle order
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "38077"
    And user validates CashBack Banner with Amount on Order Page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And click on back button from category "Deals"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
#    And the user taps on view cart button
#    And the user closes the cart
    Then click on back arrow from restaurant page
    And the user navigates to cart screen
#    And user validate details for Cart screen
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    When the user validates cashBack and Wallet Amount "CashBack"
    And the user click on pay button
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And user close feedback screen
    And user click on order details of "Chicken Tendis ToGo (7 Eleven)" section for bundle order
    Then user verify Payment methods for order placed "CashBack"

    Examples:
      | mobileNumber |DeliveryAddress         |
      | 5550003869   |1004 Bahama Dr, orlando |

#2432
  @DIGIX-T3691 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3691 :[7E7N][Split Tender][CANOWV2-T10864]- Verify Order/Transaction history screens for the CONV canceled orders - customer/skipkart/driver/merchant canceled
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user validates CashBack Banner with Amount on Order Page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user clicks on arrow beside Driver tip
    Then user click on element Other for first cart in Driver Tip
    Then user input the value "29.90" as a driver tip
    Then user click on element "Add Tip"
    Then user click on element "Add Tip"

    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And user click on element "Cancel Order"
    Then the user close the order details page using cross button
    Then user click on back button on help screen
    And user close order status screen
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    Then user verify Payment methods for order placed "CashBack_Wallet_Card"

    Examples:
      | mobileNumber | storeId | product                   |DeliveryAddress         |
      | 5550003863   | 26369   | Small Slurpee Cherry 12oz |1004 Bahama Dr, orlando |

  @DIGIX-T3696 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3696 :[7E7N][Split Tender][CANOWV2-T11055]- Verify CONV order for LIE - Substitute with Higher Price – Place an order with Card + Wallet + Cashback in Order/Transaction History screens
    Given the user loads Partial cashBack balance for "<mobileNumber>" for Substitute with higher price
    Given the user logs in with "<mobileNumber>"

    Then user update the delivery address "39216"

    And user is navigated to user profile screen

    And user is navigated to Manage Wallet details
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu

    And user validates CashBack Banner with Amount on Order Page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Deals"

    And the user navigates to cart screen
    And user stores item subtotal
    When the user taps on manage substitutions link in cart page
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a product with higher price
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product from Substitution Screen
    When the user click on save button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    Then user validates order status screen when orderType is "delivery" and order status "Order Placed"

    And the user navigates to Order Details
    Then user verifies the item subtotal
    And the user go back from Order Details

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response body should contain the expected OrderLookUp attributes

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200

    When Order_Substitution_Fulfil_Status api is updated with order id
    Then the response status should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"

    Examples:
      | mobileNumber |DeliveryAddress         |storeId |
      | 5550003864  |1004 Bahama Dr, orlando | 39216  |

  @DIGIX-T3695 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3695 :[7E7N][Split Tender][CANOWV2-T11054]- Verify CONV order for LIE - Substitute with Lower Price – Place an order with Card + Wallet + Cashback in Order/Transaction History screens
    Given the user loads cashBack balance for conv order for Substitute with Lower Price "<mobileNumber>" for cashback wallet and card payment
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                    |
      | Red Bull 12oz                  |
#    | Small Slurpee Pina Colada 12oz |
    Then user select the delivery address "<storeId>"
    And user validates CashBack Banner with Amount on Order Page
    And the user navigates to cart screen
    And verify user is on the cart page
    When the user taps on manage substitutions link in cart page
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a product with lower price
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product from Substitution Screen
    When the user click on save button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response body should contain the expected OrderLookUp attributes

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200

    When Order_Substitution_Fulfil_Status api is updated with order id
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback popup
    And user click on home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    Then user verify Payment methods for order placed "CashBack_WalletAndCard"


    Examples:
      | mobileNumber |storeId |
      | 5550003862   | 41940  |


  @DIGIX-T3697 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3697_[7E7N][Split Tender][CANOWV2-T10390]- Verify CONV order Paid only with Cashback in both order history and transaction history screens
    Given The app is launched
    Given the user loads cashBack balance for conv order "<mobileNumber>" for cashback
    And the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user click on home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And click on back button from category "Deals"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    When the user validates cashBack and Wallet Amount "CashBack"
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback popup
    And user click on home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    Then user verify Payment methods for order placed "CashBack"

    Examples:
      | mobileNumber |
      | 5550003868   |


  @DIGIX-T3700 @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3700_[7E7N][Split Tender][CANOWV2-T10863]- Verify Bundle order Order on Transaction history screens for Item level discount + basket level discount + Cashback+Card+Wallet
    Given The app is launched
    Given the user loads cashBack balance for Bundle order "<mobileNumber>" for cashback wallet and card payment
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And user set Wallet as default pay in Manage Wallet details page
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu
    Then verify user is on the home page
    Then user update the delivery address "38077"
    And user validates CashBack Banner with Amount on Order Page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    And user add product "Bacon Cheeseburger" with "Ketchup" modifiers for restaurant
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 discounted product from PLP
    And click on back button from category "Deals"
    And the user navigates to cart screen
    And user clicks on bundle button in cart screen
    And the user scroll up
    And the user scroll up
    And user increase the product quantity for "Bacon Cheeseburger" by 5 by using product name
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then verify small basket fee is "0.00"
    And user close taxes and fees details
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And user close feedback screen
    And user click on order details of "Chicken Tendis ToGo (7 Eleven)" section for bundle order
    Then user verify Payment methods for order placed "CashBack_WalletAndCard"

    Examples:
      | mobileNumber |
      | 5550003861   |

  @DIGIX-T3699 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3699:[7E7N][Split Tender][CANOWV2-T10393]- Verify CONV order with age restricted + non age restricted + Paid with Cashback + Card + wallet in both order history and transaction history screens
    Given the user loads cashBack balance for conv order for age restricted item "<mobileNumber>" for cashback wallet and card payment
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And user set Wallet as default pay in Manage Wallet details page
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu
    Then verify user is on the home page
    Then user update the delivery address "38077"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And click on back button from category "Deals"
    And User search for "Tobacco" by using search type "Keyword"
    And the user the add 1 product from PLP

    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user clicks on arrow beside Driver tip
    Then user click on element Other for first cart in Driver Tip
    Then user input the value "29.00" as a driver tip
    Then user click on element "Add Tip"
    Then user click on element "Add Tip"
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"


    Examples:
      | mobileNumber |
      | 5550003867   |


  @DIGIX-T3690 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3690:[7E7N] [Split Tender] [CANOWV2-T10943] -Verify order history and transaction history for an order that Cashback applies to taxes, fees and tips, it should not apply to age-restricted items
    Given the user loads cashBack balance for conv order for age restricted item "<mobileNumber>" for cashback
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    Then user update the delivery address "38077"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And User search for "Tobacco" by using search type "Keyword"
    And the user the add 1 product from PLP

    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then the user validates cashBack On InEligible Items


    Examples:
      | mobileNumber  |
      | 5550003865    |

  @DIGIX-T3701 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3701_[7E7N][Split Tender][CANOWV2-T10945]- Verify pick up order Paid with Cashback + Card + wallet in both order history and transaction history screens
    Given the user loads cashback for "<mobileNumber>" to make payments for pickup order
    Given the user logs in with "<mobileNumber>"
#    And user change the pickup address new flow to "39216"
    And user validates CashBack Banner with Amount on Order Page
    And the user adds any 2 products in the cart from HOME > "Deals"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user close order status screen
    And user close feedback popup
    And user click on home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack_Wallet_Card"

    Examples:
      | mobileNumber|
      | 5550003866  |

  @DIGIX-T3698 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3698_[7E7N][Split Tender][CANOWV2-T10391]- Verify CONV order Paid with Cashback + Card in both order history and transaction history screens
    Given the user loads cashBack balance for conv order "<mobileNumber>" for cashback and card payment
    And the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user validates CashBack Banner with Amount on Order Page
    And the user adds any 2 products in the cart from HOME > "Deals"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    When the user validates cashBack and Wallet Amount "CashBackAndCard"
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBackAndCard"
    And the user go back from Order Details
    And user close feedback popup
    And user click on home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBackAndCard"

    Examples:
      | mobileNumber |
      | 5550003864   |

  @DIGIX-T3692 @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3692_[7E7N][Split Tender][CANOWV2-T10941]- Verify Order/Transaction history screens for the bundle canceled orders - customer/skipkart/driver/merchant canceled
    Given the user loads Partial cashBack balance for "<mobileNumber>" to cancel bundle Order
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user validates CashBack Banner with Amount on Order Page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify Last chance before checkout screen

    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    When User makes payment with "Default" card

    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order till in progress using "OrderID" and response code should be 200
    And user click on help icon in order status screen of bundle order

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup
    And user close Order Status Screen

    And the user clicks on User profile
    And user validate order history page for 1st Canceled order for status "Canceled" "US"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"

    Examples:
      | mobileNumber | restaurant                     |
      | 5550003861   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T3702 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3702_[7E7N][Split Tender][CANOWV2-T11052]- Verify CONV order for LIE Substitute/Remove with Wallet + Card + Cashback in Order/Transaction History screens
#    Given the user loads cashBack balance for "<mobileNumber>" with LIE Substitute
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                      |
      | Tostitos Con Queso Dip 15oz test |
    Then user select the delivery address "<storeId>"
    And user validates CashBack Banner with Amount on Order Page
    And the user navigates to cart screen
    And user gets product quantity and price for 1 products "<product>"
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a replacement product
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    And the user click on pay button
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When item is replaced with substituted item and order is bulk fulfilled using fulfil api
    And the user waits for "2" seconds
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And user validates name "SubstitutedProduct1" status "Substitution" quantity "ProductQuantity1" price "ProductPrice1" original and substituted item details in order details page
    And user validates name "ProductName1" status "Out Of Stock" quantity "ProductQuantity1" original and substituted item details in order details page
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"

    Then user verify Payment methods for order placed "CashBack_Wallet_Card"
    And the user go back from Order Details
    And user close feedback popup
    And user click on home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack_Wallet_Card"

    Examples:
      | mobileNumber | storeId | product                          |
      | 5550003864   | 41940   | Tostitos Con Queso Dip 15oz test |

  @DIGIX-T3703 @7E_SplitTender_TopFunnel @7N_SplitTender_TopFunnel
  Scenario Outline: DIGIX-T3703_[7E7N][Split Tender][CANOWV2-T11053]- Verify pick up order LIE partial substitution with Wallet + Card + Cashback in Order/Transaction History screens
#    Given the user loads cashBack balance for "<mobileNumber>" with LIE Substitute
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                      |
      | Tostitos Con Queso Dip 15oz test |
      | Kit Kat King Size 3oz            |
#    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user taps on manage substitutions link in cart page
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Replace with a similar item" dropdown option for product "<product2>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And the user scroll down
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "CashBack_Wallet_Card"
    And the user click on pay button
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[1].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[1].status                | pending   |
      | items[0].product_oos_option    | REPLACE   |
      | items[1].product_oos_option    | REMOVE    |
      | items[1].substitution_eligible | true      |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[1].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[1].status                | pending     |
      | items[0].product_oos_option    | REPLACE     |
      | items[1].product_oos_option    | REMOVE      |
      | items[1].substitution_eligible | true        |
      | order_status                   | in_progress |
    And the user waits for "10" seconds
    When Order_Partial_Substitution_Fulfil_Status api is updated with order id
    ####Added for API response is slow
    Then the response status should be 200
    And the user waits for "5" seconds

    When Order checkout is posted using checkoutInitiated api
    Then the response status should be 200
    And the response body should contain the expected checkout attributes

    When order is requested for picked up using OrderPickedUp api
    Then the response status should be 200
    And the response body should contain the expected OrderPickedUp attributes

    And user close feedback screen
    And the user waits for "2" seconds
    And the user validates "Your order is picked up" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 2 product is "Out of Stock"
    And the user validates 1 product is "Substitution"

    Then user verify Payment methods for order placed "CashBack_Wallet_Card"
    And the user go back from Order Details
    And user close feedback popup
    And user click on home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack_Wallet_Card"

    Examples:
      | mobileNumber | storeId | product1                         | product2              |
      | 5550003866   | 39216   | Tostitos Con Queso Dip 15oz test | Kit Kat King Size 3oz |