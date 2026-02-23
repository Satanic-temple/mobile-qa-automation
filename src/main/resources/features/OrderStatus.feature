@orderStatus  @OrderPlacement_7E  @OrderPlacement_7N

Feature: Order Status and Details

  @DIGIX-T2094
  Scenario Outline: DIGIX-T2094_[US][Pickup][Order Status & Order Details] Validate the order status page [Picked Up]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    Then user verifies transaction details in DB for "OrderID"
    And the user submit the rating
    Then user validates order status screen when orderType is "Pickup" and order status "Out for Delivery"
    And the user navigates to Order Details
    Then user validates order details screen for contact number "<mobileNumber>"


    Examples:
      | mobileNumber   |
      | 5550001286    |

@iOS
  @DIGIX-T1997 @7NOrderDetails
  Scenario Outline:DIGIX-T1997_[US][Delivery][Order Status & Order Details] Validate the order status page [Order Placed]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                   |
      | Ice Breakers Ice Cubes Spearmint 3.24oz |
    Then verify user is on the home page
    Then user select the delivery address "39216"
    And user navigates to 7-Eleven tab
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then verify order details on checkout for delivery "<mobileNumber>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "Delivery" and order status "Order Placed"
    Then user clicks on help icon
    Then user click on back button on help screen
    Then click on close order status
    And user clicks on View Status from homepage
    Then the user navigates to Order Details
    And user validates order details screen for contact number "<mobileNumber>"

    Examples:
      | mobileNumber   |
      | 5550001294     |

  @DIGIX-T2016 @7NOrderDetails
  Scenario Outline:DIGIX-T2016_[CA][Pickup][Order Status & Order Details] Validate the order status page [Order Placed]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName           |
      | Cadbury Mini Eggs 38g |
    Then user select the pickup store "32107"
    When the user places the order using "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "pickup" and order status "Order Placed"
    Then user clicks on help icon
    Then the user validates "I want to track my order" text is present on the screen
    Then the user validates "I want to cancel my order" text is present on the screen
    Then the user validates "Something else" text is present on the screen
    Then user click on back button on help screen
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details
    Then user clicks on help icon order details
    Then the user validates "Help" text is present on the screen
    Then the user validates "I want to track my order" text is present on the screen
    Then the user validates "I want to cancel my order" text is present on the screen
    Then the user validates "Something else" text is present on the screen
    Then user click on back button on help screen
    Then user click on back button on help screen
    Then user click on "Get Directions"
    Then user is redirected to maps

    Examples:
      | mobileNumber   |
      | 5550001283     |

  @DIGIX-T2093
  Scenario Outline: DIGIX-T2093_[CA][Pickup][Order Status & Order Details] Validate the order status page [Ready for Pickup]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName             |
      | Enlightened Caramel Fudge |
    Then user select the pickup store "32107"
    And the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When order is bulk fulfilled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    When Order checkout is posted using checkoutInitiated api
    Then the response status should be 200

    Then user validates order status screen when orderType is "Pickup" and order status "Ready for Pickup"
    Then user close Order Status Screen
    And user click on cancel in search bar
    Then user clicks on View Status from homepage

    Then user click on "Order Details"
    Then user validates order details screen for contact number "<mobileNumber>"
    Then user clicks on help icon order details
    Then the user validates "Help" text is present on the screen
    Then the user validates "I want to track my order" text is present on the screen
    Then the user validates "Something else" text is present on the screen

    Examples:
      |mobileNumber|
      | 5550001285 |

  @DIGIX-T2092
  Scenario Outline: DIGIX-T2092_[CA][Pickup][Order Status & Order Details] Validate the order status page [In Progress]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName |
      | Pepsi 2L    |
    Then user select the pickup store "32107"
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    Then user validates order status screen when orderType is "Pickup" and order status "In Progress"
    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    Then user click on back button on help screen
    Then user clicks on back button on order status
    Then user click on cancel in search bar
    Then user clicks on View Status from homepage
    Then user click on "Order Details"
    Then user validates order details screen for contact number "<mobileNumber>"


    Examples:
      | mobileNumber |
      | 5550001284   |

  ###Hitesh
  @Suite
  @DIGIX-T2067 @7NOrderDetails
  Scenario Outline: DIGIX-T2067_[US][Delivery][Order Status & Order Details] Validate the order status page [Out for Delivery]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "Delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Large Pizza - Ultimate Pepperoni|
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When order is bulk fulfilled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes

    When Skipkart_Confirmed accept post request is sent for orderID
    Then the response status should be 200

    When Skipkart_EnrouteToPickup post request is sent for orderID
    Then the response status should be 200

    When Handed to driver put request with order id
    Then the response status should be 200

    When Skipkart_OutForDelivery post request is sent for orderID
    Then the response status should be 200

    When Skipkart_GeoFenceDropOff post request is sent for orderID
    Then the response status should be 200

    Then user validates order status screen when orderType is "Delivery" and order status "Out for Delivery"
    Then user clicks on help icon
    Then the user validates "I want to track my order" text is present on the screen
    Then the user validates "I want to cancel my order" text is present on the screen
    Then the user validates "Something else" text is present on the screen
    Then user click on back button on help screen
    And the user navigates to Order Details

    Examples:
      |mobileNumber|
      |5550001292  |

  @DIGIX-T2114 @7NOrderDetails
  Scenario Outline: DIGIX-T2114_[CA][Delivery][Order Status & Order Details] Validate the order status page [Order Placed-> Cancelled, Refundable]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "Delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Large Pepperoni Ultimate Pizza 14"  |
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And verify order details on checkout for delivery "<mobileNumber>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user verify order status for order placed
    And user cancels order
    And user validates order details for 1 product
#    And user verifies taxAndFees orderDetails
#    And user verifies status and refund from DB for "OrderID"

    Examples:
      | mobileNumber |
      | 5550001290   |



  @Suite
  @DIGIX-T2063 @orderplachari @7NOrderDetails
  Scenario Outline: DIGIX-T2063_[US][Delivery][Order Status & Order Details] Validate the order status page [In Progress]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "Delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |7-Select Glazed Honey Bun 5oz  |
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    Then user clicks on help icon
    And the user waits for "3" seconds
    Then user click on back button on help screen
    Then click on close order status
    Then user verifies order status in home page
    And the user navigates to Order Details

    Examples:
      |mobileNumber|
      |5550001293  |

  @DIGIX-T2116 @7NOrderDetails
  Scenario Outline: DIGIX-T2116_[US][Pickup][Order Status & Order Details] Validate the order status page [Order Placed-> Cancelled, Refundable]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    Then the user taps on category "Energy"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    When User makes payment with "Default" card
    Then user validates order status screen when orderType is "Pickup" and order status "Order Placed"
    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    And the user waits for "10" seconds
    Then the user validates "I want to cancel my order" text is present on the screen
    And user click on "I want to cancel my Order" option
    Then the user validates "Cancel Order" text is present on the screen
    And user click on "I no longer want it" option on cancel order screen
#    Then user click on continue button from Cancel Order
    And user click on Cancel order button
#    And user verifies status and refund from DB for "OrderID"

    Examples:
      | mobileNumber |
      | 5550001287   |


  @DIGIX-T2089 @7NOrderDetails
  Scenario Outline:DIGIX-T2089_[CA][Delivery][Order Status & Order Details] Validate the order status page [Delivered]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "Delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Large Pepperoni Ultimate Pizza 14"  |
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    Then user close feedback screen
    And the user waits for "5" seconds
    Then user validates order status screen when orderType is "Delivery" and order status "Delivered"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Then user clicks on help icon order details
    Then user click on back button on help screen

    Examples:
      |mobileNumber|
      | 5550001291 |

  @DIGIX-T2012
  Scenario Outline: DIGIX-T2012_[US][Delivery][Order Placement/Cart] Validate Cart screen [Unavailable Item]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber2>"
    Given the user logs in with "<mobileNumber1>"
    Then user select the delivery address "39216"
    And User search for "Granny Smith Green Apple" by using search type "Keyword"
    And the user the add 1 product from PLP
    Then the user taps on view cart button
    Then user will increase the qty 5 of existing added product from cart
    Then user click on close button in cart screen
    And user click on back button on convenience category screen
    And click on back button from PLP category "Granny Smith Green Apple"
    Then user click on home page
    And user is navigated to user profile screen
    Then the user scroll to text "Sign Out"
    Then the user click on Sign Out button
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber2>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "39216"
    And User search for "Granny Smith Green Apple" by using search type "Keyword"
    And the user the add 1 product from PLP
    Then the user taps on view cart button
    Then user will increase the qty 5 of existing added product from cart
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    Then user is navigated to user profile screen
    Then the user scroll to text "Sign Out"
    Then the user click on Sign Out button
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber1>"
    And verify user is on the home page
    And the user navigate to Cart Page from view cart and active cart
    And user validates the basket popup screen

    Examples:
      | mobileNumber1 | mobileNumber2 | email                      | firstName | lastName | zipCode | country |  |
      | 5550001307    | 5550005193    | 5550005193@tcstestmail.com | Adam      | Mills    | 75035   | US      |  |

  @DIGIX-T2115 @7NOrderDetails
  Scenario Outline: DIGIX-T2115_[CA][Delivery][Order Status & Order Details] Validate the order status page [Out for Delivery-> Cancelled, Non refundable]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "Delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Large Pepperoni Ultimate Pizza 14"  |
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When order is bulk fulfilled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes

    When Skipkart_Confirmed accept post request is sent for orderID
    Then the response status should be 200

    When Skipkart_EnrouteToPickup post request is sent for orderID
    Then the response status should be 200

    When Handed to driver put request with order id
    Then the response status should be 200

    When Skipkart_OutForDelivery post request is sent for orderID
    Then the response status should be 200

    When Skipkart_GeoFenceDropOff post request is sent for orderID
    Then the response status should be 200

    Then user validates order status screen when orderType is "Delivery" and order status "Out for Delivery"
    And the user waits for "5" seconds
    And click on help icon on order details screen
    Then user click on "I want to cancel my order"
    And the user waits for "5" seconds
    And user select Other from cancel order options
    And user enters "other reason entered" on Other option in Cancel Order in Help Center
    And user select the option from popup "Don't Cancel"
    Then user click on "I want to cancel my order"
    And user select Other from cancel order options
    And user enters "other reason entered" on Other option in Cancel Order in Help Center
    And user select the option from popup "Cancel Order"
    And verify order details page for cancelled order
    And user click on TaxAndFee on OrderDetails page
    And user click on i button of taxes & Fees
    And the user close taxes and fees popup

    Examples:
      |mobileNumber|
      |5550006104  |
