@QSR_Regression
Feature:  Quick Service Restaurant Cart

  #Dinesh - 13
  @DIGIX-T1963
  Scenario Outline: DIGIX-T1963_[US][Delivery][QSR][Order Status & Order Details] Validate the order status page[Order Placed]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user validates details on view order status page
    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    Then user click on back button on help screen
    And user close order status screen
    And user clicks on View Status from homepage
    Then user click on "Order Details"
#    Then user verify text "In Progress" is displayed.
    And verify user is on the Order Details Page and user validates order details
    And the user scroll up
    And the user click up arrow of "ORDER DETAILS"
    And the user click down arrow of "ORDER DETAILS"
    And the user click up arrow of "DELIVERY DETAILS"
    And the user click down arrow of "DELIVERY DETAILS"
    And the user scroll down
    And the user click up arrow of "PURCHASED ITEMS"
    And the user click down arrow of "PURCHASED ITEMS"
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2161
  Scenario Outline:DIGIX-T2161-[US][Delivery][QSR] View and access Restaurant options from [Home Page and Footer]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details

    Examples:
      | mobileNumber |
      | 5550001409  |

  @DIGIX-T2162 @7NOrderDetails
  Scenario Outline: DIGIX-T2162_[US][Delivery][QSR][Order Status & Order Details] Validate the order status page[In Progress]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    And user validates details on view order status page
    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    Then user click on back button on help screen
    And user close order status screen
    And user clicks on View Status from homepage
    Then user click on "Order Details"
#    Then user verify text "In Progress" is displayed.
    And verify user is on the Order Details Page and user validates order details
    And the user scroll up
    And the user click up arrow of "ORDER DETAILS"
    And the user click down arrow of "ORDER DETAILS"
    And the user click up arrow of "DELIVERY DETAILS"
    And the user click down arrow of "DELIVERY DETAILS"
    And the user scroll down
    And the user click up arrow of "PURCHASED ITEMS"
    And the user click down arrow of "PURCHASED ITEMS"
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details

    Examples:
      | mobileNumber |
      | 5550001505   |

  @DIGIX-T2163
  Scenario Outline: DIGIX-T2163_[US][Delivery][QSR] OLO : Place an order from Product Detail Page by adding [multiple Items with Modifiers]
#    Given the user logs in the application
    And user verifies restaurant details in DB for "122262" and "OLO"
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "122262"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Kitchen Sink Houston"
    Then user select restaurant "Sides & Drinks" subcategory
#              And user add product "Baked Beans" with modifiers
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details
    Examples:
      | mobileNumber |
      | 5550001410  |

  @DIGIX-T2164  @qsrharifix
  Scenario Outline: DIGIX-T2164_[US][Delivery][QSR] OTTER : Place an order from Product List Page by adding [Item without Modifiers]
    And user verifies restaurant details in DB for "882e5311-6283-4b62-826c-ae281a35760b" and "OTTER"
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "33126"
#    Then user update the delivery address "33126"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Otter test store for automation"
    Then user select restaurant "Drinks" subcategory if banner not available
#    Then user select restaurant "Drinks" subcategory if banner available
#    Then user select restaurant "Drinks" subcategory
    And user add product "Chocolate Milk" with "Small" modifiers for restaurant
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details
    Examples:
      | mobileNumber |
      | 5550001614  |

  @DIGIX-T2165
  Scenario Outline: DIGIX-T2165_[US][Delivery][QSR][Order Status & Order Details] Validate the order status page[Out for Delivery]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user validates details on view order status page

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

    And the user waits for "20" seconds
    And user close feedback popup on order status page

    Then user click on "Order Details"
#    Then user verify text "Out for delivery" or "Out for Delivery" is displayed.
    And verify user is on the Order Details Page and user validates order details
    And the user scroll up
    And the user click up arrow of "ORDER DETAILS"
    And the user click down arrow of "ORDER DETAILS"
    And the user click up arrow of "DELIVERY DETAILS"
    And the user click down arrow of "DELIVERY DETAILS"
    And the user scroll down
    And the user click up arrow of "PURCHASED ITEMS"
    And the user click down arrow of "PURCHASED ITEMS"
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details

    Examples:
      | mobileNumber |
      | 5550001506   |

  @DIGIX-T2166 @test27Nov12
  Scenario Outline: DIGIX-T2166_[US][Delivery][QSR] Validate the [Absence of Free Utensils in Cart]
#    Given the user logs in the application
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And verify the Add utensils option is not available
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details
    Examples:
      | mobileNumber |
      | 5550001423  |

  @DIGIX-T2168 @test27Nov1 @7NOrderDetails
  Scenario Outline: DIGIX-T2168_[US][Delivery][QSR][Order Status & Order Details] Validate the order status page[Delivered]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user validates details on view order status page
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200

    And the user waits for "20" seconds
    And user close feedback popup on order status page

    Then user click on "Order Details"

#    Then user verify text "Complete" is displayed.
    And verify user is on the Order Details Page and user validates order details
    And the user scroll up
    And the user click up arrow of "ORDER DETAILS"
    And the user click down arrow of "ORDER DETAILS"
    And the user click up arrow of "DELIVERY DETAILS"
    And the user click down arrow of "DELIVERY DETAILS"
    And the user scroll down
    And the user click up arrow of "PURCHASED ITEMS"
    And the user click down arrow of "PURCHASED ITEMS"
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details

    Examples:
      | mobileNumber |
      | 5550001507   |

  @DIGIX-T2169
  Scenario Outline: DIGIX-T2169_[US][Delivery][QSR] Validate Active Cart Screen with [Items in Cart]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user waits for "3" seconds
    And click on back arrow from restaurant page
    When the user navigates to Active Cart
    Then verify user is on the active cart page
    Then validate active cart page for "<restaurant>" with the following products:
      | 1 x Apple Crisp          |

    When the user taps on "<restaurant>" restaurant image in active cart
    Then verify user is on the restaurant menu listing page
    And click on back arrow from restaurant page
    Then verify user is on the active cart page

    When the user taps on "<restaurant>" restaurant title in active cart
    Then verify user is on the restaurant menu listing page
    And click on back arrow from restaurant page
    Then verify user is on the active cart page

    And the user taps on View Cart button from Active Carts page
    And verify user is on the cart page
    And user click on close cart screen button
    Then verify user is on the active cart page

    And user click on add items in active cart page
    Then verify user is on the restaurant menu listing page


    Examples:
      | mobileNumber | restaurant                       |
      | 5550001411   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2171
  Scenario Outline: DIGIX-T2171_[US][Delivery][QSR/Active Carts] Validate Active Cart Screen when user clicks on [+Add Items]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user waits for "3" seconds
    And click on back arrow from restaurant page
    When the user navigates to Active Cart
    Then verify user is on the active cart page
    And user click on add items in active cart page
    Then verify user is on the restaurant menu listing page
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 2
    And user decrease the product quantity by 1
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"

    Examples:
      | mobileNumber | Restaurant                      |
      | 5550001413   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2197 @Test27Nov
  Scenario Outline: DIGIX-T2197_[US][Delivery][QSR] Verify the [Elements in the Checkout page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    Then user verifies details on the cart screen for qsr added product 1
    And user taps on continue to checkout button
    And user validates checkout page for "<mobileNumber>","delivery"
#    And user navigates to home screen from checkout page for qsr
#    And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001435   |

  @DIGIX-T2198
  Scenario Outline: DIGIX-T2198_[US][Delivery][QSR] Verify the Checkout page for [Delivery Time]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user verifies that the delivery time is between 20 and 50 minutes
    And user click on delivery time i button
    Then user verifies delivery time i button close buttons

    Examples:
      | mobileNumber |
      | 5550001637  |

  @DIGIX-T2212 @Test27Nov
  Scenario Outline: DIGIX-T2212_[US][Delivery][QSR] Verify the Checkout page for [Price summary]
#    Given the user logs in the application
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify the Checkout page for "Price summary"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details
    Examples:
      | mobileNumber |
      | 5550001543   |

    #Amruta - 9

  @DIGIX-T2172
  Scenario Outline: DIGIX-T2172_[US][Delivery][QSR] Validate Active Cart screen when user clicks on [Bin icon]

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And click on back arrow from restaurant page
    When the user click on carts tab
    Then verify user is on the active cart page
    Then validate active cart page for "<restaurant>" with the following products:
      | 1 x Apple Crisp          |

    And user click on bin icon in active cart
    And the user verify delete cart slide opened
    And the user click on Cancel button
    Then verify user is on the active cart page

    And user click on bin icon in active cart
    And user click on cross button on Delete cart slide
    Then verify user is on the active cart page

    And user click on bin icon in active cart
    And user swipe down delete Cart slide
    Then verify user is on the active cart page

    And user click on bin icon in active cart
    And user click outside the delete cart slide
    Then verify user is on the active cart page

    And user click on bin icon in active cart
    And user taps on Delete Cart button
    Then verify the user is on empty cart page

    Examples:
      | mobileNumber | restaurant       |
      | 5550001414   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2177  @qsrharifix1111
  Scenario Outline: DIGIX-T2177_[US][Delivery][QSR] Validate Banner Display When Restaurant is[Closed]

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "21744"
    Then user taps on Restaurants icon in footer navigation bar for placing restaurant order
    And the user taps on restaurant "Texas de Brazil"
    And verify banner message for closed restaurant in restaurant page
    Then user select restaurant "Beverages" subcategory
#    Then user select restaurant "DRINKS" subcategory
#    And the user add 1 "Coke" products from restaurant product list page
    And the user add 1 "Sprite" products from restaurant product list page
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify banner message for closed restaurant in active cart
    Examples:
      | mobileNumber |
      | 5550001416 |

  @DIGIX-T2178  @qsrharifix1111
  Scenario Outline: DIGIX-T2178_[US][Delivery][QSR] Validate Cart screen when the restaurant is [Closed]

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "21744"
    Then user taps on Restaurants icon in footer navigation bar for placing restaurant order
    And the user taps on restaurant "Texas de Brazil"
    And verify banner message for closed restaurant in restaurant page
    Then user select restaurant "Beverages" subcategory
#    Then user select restaurant "DRINKS" subcategory
#    And the user add 1 "Coke" products from restaurant product list page
    And the user add 1 "Sprite" products from restaurant product list page
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify banner message for closed restaurant in active cart

    Examples:
      | mobileNumber |
      | 5550001418   |

  @DIGIX-T2179
  Scenario Outline: DIGIX-T2179_[US][Delivery][QSR] Validate Banner Display When restaurant is [Out of Delivery Range]

    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress1>" "21744"
    Then user update the delivery address "21744"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page

    And click on back arrow from restaurant page
    And user click on home page
#    Then user change the "<DeliveryAddress2>" "33126"
    Then user update the delivery address for "8701 Cypress Waters Blvd Irving"
    When the user click on carts tab
    Then verify user is on the active cart page
    And verify banner message for out of delivery range restaurant in active cart screen
    And user click on add items in active cart page
    And verify banner message for out of delivery range restaurant in restaurant listing page

    Examples:
      | mobileNumber | DeliveryAddress1              | DeliveryAddress2                |
      | 5550001537   |  2506 Taylor Ave, Orlando, FL | 8701 Cypress Waters Blvd Irving |

  @DIGIX-T2181
  Scenario Outline: DIGIX-T2181_[US][Delivery][QSR] Validate Active cart behaviour when Switching from Delivery to Pickup
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    Then user update the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And click on back arrow from restaurant page
    And user click on home page
    And user select the order option "Pickup" and verify banner message
#    Then user change the pickup address "<PickupAddress>" "38077"
    Then user change the pickup address new flow to "38077"
#    Then user update the delivery address "38077"
#    And the user navigate to Restaurants page
    Then the user taps on "Restaurants" icon in footer navigation bar
    Then verify Restaurants not available for pickup message
    When the user click on carts tab
    Then verify user is on the active cart page
    And verify banner message in active cart page

    Examples:
      | mobileNumber | PickupAddress |
      | 5550001421 | 1932 Lake Fountain Orlando |

  @DIGIX-T2191 @test27Nov1 @finalrerunqsr
  Scenario Outline: DIGIX-T2191_[US][Delivery][QSR] Validate Cart Screen [After item quantity update]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "122262"
    Then the user taps on "Restaurants" icon in footer navigation bar
#    And the user taps on restaurant "Kitchen Sink Houston"
#    Then user select restaurant "Sides & Drinks" subcategory
#    And the user add 1 "Baked Beans" products from restaurant product detail page
#    And the user add 2 "Sweetened Iced Tea" products from restaurant product detail page
#    And the user add 3 "Bottled Water" products from restaurant product detail page
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Sandwiches & Fries" subcategory
    And the user add 1 "French Fries" products from restaurant product detail page
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
#    And the user add 1 "Maple Bacon Chicken Croissant" products from restaurant product list page
#    And the user add 3 "Sausage, Egg & Swiss Croissant" products from restaurant product list page
#    And the user add 1 "Cheese Fries" products from restaurant product list page
    And the user add 1 "French Fries" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
#    When verify once "Baked Beans" is deleted the item below it shifts one place up maintaining the order total products are 3
    When verify once "Apple Crisp" is deleted the item below it shifts one place up maintaining the order total products are 3
    And user update the product quantity to 4

    Examples:
      | mobileNumber |
      | 5550001440  |

  @DIGIX-T2202
  Scenario Outline: DIGIX-T2202_[US][Delivery][QSR] Verify the Checkout page for [Cart Summary element]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
    And the user taps on pay button
    And click on view order status and get "OrderID"

    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details

    Examples:
      | mobileNumber |
      |  5550001540 |

  @DIGIX-T2227
  Scenario Outline: DIGIX-T2227_[US][Delivery][QSR] Verify the Checkout page for [Convenience Fee -Subscribed User]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button

    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then click on i button of Taxes & Fees and verify the screen
    Then verify the convenience fee should be 14.75 of the cart subtotal
    And user verifies item subtotal on checkout

    And the user taps on pay button
    And click on view order status and get "OrderID"

    Then user click on "Order Details"
    Then verify the Convenience fee on the Order Details page

    Examples:
      | mobileNumber |
      | 5550001552   |

  @DIGIX-T2228
  Scenario Outline: DIGIX-T2228_[US][Delivery][QSR] Verify the Checkout page for [Convenience Fee - Non Subscribed User]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then click on i button of Taxes & Fees and verify the screen
    Then verify the convenience fee should be 14.75 of the cart subtotal
    And user verifies item subtotal on checkout
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    Then verify the Convenience fee on the Order Details page

    Examples:
      | mobileNumber |
      | 5550001553   |

    #Mahesh - 7

  @DIGIX-T2186
  Scenario Outline: DIGIX-T2186_[US][Delivery][QSR] Validate Banner Display When store is [not accepting orders]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "33126"
    Then user update the delivery address "21744"
    Then the user taps on "Restaurants" icon in footer navigation bar
#    And the user taps on restaurant "Mooyah"
#    Then user select restaurant "Drinks" subcategory
#    And the user add 1 "Bottled Water" products from restaurant product list page
    And the user taps on restaurant "Mooyah"
    Then user select restaurant "Drinks" subcategory
    And the user add 1 "Bottled Water" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user taps on "Carts" icon in footer navigation bar
    Then user validates banner display for store is not accepting orders
    Examples:
      | mobileNumber |
      | 5550001443   |

  @DIGIX-T2190
  Scenario Outline: DIGIX-T2190_[US][Delivery][QSR/Cart] Validate Cart Screen when user clicks on [+Add Items]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    Then user update the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user waits for "3" seconds
#    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    Then user checks the item subtotal and tax
    And the user scroll up
    And the user waits for "2" seconds
    And the user taps on add items on cart page
    And the user waits for "3" seconds
    And verify details on restaurant menu listing screen for "<restaurant>"
    And the user add 1 "Salt & Vinegar" products from restaurant product detail page
#    When user add 1 "Salt & Vinegar" product without modifier using plus icon
#    And user searches for food item without modifiers of type "Desserts" inside selected restaurant
#    And the user add 1 "Maple Bacon Chicken Croissant" products restaurants product list page after searching item type
#    And the user click on Cancel
    And the user waits for "5" seconds
#    And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And the user scroll down
    Then user verifies the increase in item subtotal and tax
    And user click on close cart screen button
    And the user waits for "3" seconds
    And verify details on restaurant menu listing screen for "<restaurant>"
    And the user click on view cart button
    Then verify user is on cart page

    Examples:
      | mobileNumber | restaurant       |
      | 5550001441   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2210 @Test27Nov
  Scenario Outline: DIGIX-T2210_[US][Delivery][QSR] Verify the Checkout page for [Driver Tip element]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on continue to checkout button
    Then user verifies driver tip
    Then user clicks on i button
    Then  user clicks on X
    Then user clicks on arrow beside Driver tip
    Then user selecting $4
    Then user click on element "Add Tip"
    Then user clicks on the arrow button again
    Then user click on element "Other"
    Then user input the value "20.00" as a driver tip
    Then user click on element "Add Tip"
    Then  user clicks on X
#    Then clicks on Add Tip
    Then user clicks on the arrow button again
    Then user click on element "Other"
    Then user input the value "40.00" as a driver tip
    Then user verify driver tip text "Maximum tip is $30" is displayed
    Then  user clicks on X
    Then user click on back button of DriverTip
    Then user  will go inside the Driver's tip
    Then user click on back button of DriverTip
    Then user clicks on the arrow button again
    Then clicks on option Other
    Then user input the value "20.00" as a driver tip
    Then user click on element "Add Tip"
    Then  user clicks on X
#    Then clicks on Add Tip
    And user verifies driver tip is "4.00"

    Examples:
      | mobileNumber |
      | 5550001541   |

  @DIGIX-T2211
  Scenario Outline: DIGIX-T2211_[US][Delivery][QSR] Verify the Checkout page for Driver Tip population based on Item Total [Maximum Tip]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on continue to checkout button
    Then user  will go inside the Driver's tip
    Then user verifies under driver tip of item subtotal

    Examples:
      | mobileNumber |
      | 5550001542   |

  @DIGIX-T2214
  Scenario Outline: DIGIX-T2214_[US][Delivery][QSR] Verify the Checkout page for [Small Basket Fee]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user click on taxes and fee icon
    And Click on i in the Taxes & Fees and verify popup screen
    Then verify small basket fee is "1.99"
    And user close taxes and fees details
    And user click on back arrow
    And user update the product quantity to 10
    And user taps on continue to checkout button
    And user click on taxes and fee icon
    Then verify small basket fee is "0.00"
    And user close taxes and fees details
    Then the user click on pay button
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    Then verify small basket fee in order details Page

    Examples:
      | mobileNumber |
      | 5550001544  |

  @DIGIX-T2215
  Scenario Outline: DIGIX-T2215_[US][Delivery][QSR] Verify the Checkout page for [Delivery Fee - Non Subscribed User]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    Then user verify item subtotal is less than "20.00"
    And user taps on continue to checkout button
    And user validates checkout page for "<mobileNumber>","delivery"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then verify delivery fee is "2.99"


    Examples:
      | mobileNumber  |
      | 5550001545    |

  @DIGIX-T2216  @bundlefix
  Scenario Outline: DIGIX-T2216_[US][Delivery][QSR] Verify the Checkout page for [Delivery Fee - Subscribed User]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then verify delivery fee is zero
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then verify delivery fee is "0.00" for subscribed user

    Examples:
      | mobileNumber |
      | 5550001546   |

    #Nishank - 11

  @DIGIX-T2176
  Scenario Outline: DIGIX-T2176_[US][Delivery][QSR][Order Status & Order Details] Place and fulfill an order through a restaurant associated with[OLO-aggregator]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "122262"
    Then user update the delivery address "122262"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Kitchen Sink Houston"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
    Then user verifies transaction details in DB for "OrderID"

    And the user waits for "20" seconds
    And user close feedback popup on order status page
    And user validates details on view order status page
    Then user click on "Order Details"
#    And verify user is on the Order Details Page and user validates order details
    And the user scroll up
    And the user click up arrow of "ORDER DETAILS"
    And the user click down arrow of "ORDER DETAILS"
    And the user click up arrow of "DELIVERY DETAILS"
    And the user click down arrow of "DELIVERY DETAILS"
    And the user click up arrow of "PURCHASED ITEMS"
    And the user click down arrow of "PURCHASED ITEMS"
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details
    And the user clicks on User profile
    And user select currently placed order in order history page
#    And user validate order history page for recent order for status "Completed" "US"
#    And user rates the order as 1 star
#    And user submits rating

    Examples:
      | mobileNumber |  | DeliveryAddress       |
      | 5550001508   |  | 2118 Lamar St Houston |

  @DIGIX-T2187
  Scenario Outline: DIGIX-T2187_[US][Delivery][QSR][Order Status & Order Details] Place and fulfill an order through a restaurant associated with[Checkmate-aggregator]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "38077"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
    Then user verifies transaction details in DB for "OrderID"

    And the user waits for "20" seconds
    And user close feedback popup on order status page
    And user validates details on view order status page

    Then user click on "Order Details"
#      And verify user is on the Order Details Page and user validates order details
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details
    And the user clicks on User profile
    And user select currently placed order in order history page
      #    And user validate order history page for recent order for status "Completed" "US"
    And user rates the order as 1 star
    And user submits rating

    Examples:
      | mobileNumber |  | DeliveryAddress                |
      | 5550001510   |  | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2188  @qsrharifix
  Scenario Outline: DIGIX-T2188_[US][Delivery][QSR][Order Status & Order Details] Place and fulfill an order through a restaurant associated with[Otter-aggregator]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "33126"
#    Then user change the "<DeliveryAddress>" "33126"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Otter test store for automation"

#    And the user add 1 "Bottled SmartWater (591 ml)" products from restaurant product list page
#    And the user add 1 "Bottled Dasani Water (591 ml)" products from restaurant product list page
#    Then user select restaurant "Drinks" subcategory if banner not available
    Then user select restaurant "Drinks" subcategory if banner available
#    Then user select restaurant "Drinks" subcategory
    And user add product "Chocolate Milk" with "Small" modifiers for restaurant
    And the user taps on view cart button
#    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
    Then user verifies transaction details in DB for "OrderID"

    And the user waits for "20" seconds
    And user close feedback popup on order status page
    And user validates details on view order status page

    Then user click on "Order Details"
#      And verify user is on the Order Details Page and user validates order details
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details
    And the user clicks on User profile
    And user select currently placed order in order history page
      #    And user validate order history page for recent order for status "Completed" "US"
    And user rates the order as 1 star
    And user submits rating

    Examples:
      | mobileNumber |  | DeliveryAddress |
      | 5550001511   |  | 8701 Cypress Waters Blvd Irving |

  @DIGIX-T2192
  Scenario Outline: DIGIX-T2192_[US][Delivery][QSR] Validate PDP navigation from Cart [Click on item in Cart]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "38077"
    Then user update the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    And user scroll to "<item>"
    And the user add 2 "<item>" products from restaurant product detail page
    And the user click on view cart button
    And user clicks on product title
    And user validates details in selected product pdp page
    And user closes pdp page
    And user click on product image in cart page
    And user validates details in selected product pdp page
    And user closes pdp page

    Examples:
      | mobileNumber |  | item           |  | DeliveryAddress                |
      | 5550001439   |  | Salt & Vinegar |  | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2193 @test27Nov12
  Scenario Outline: DIGIX-T2193_[US][Delivery][QSR/Cart] Verify the Cart screen for [Small Basket Fee]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "38077"
    Then user update the delivery address for "1932 Lake Fountain Dr, Orlando"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user verify small basket fee message for item subtotal less than $15
    And user update the product quantity to 3
    And user verifies item subtotal greater than or equal to 15 dollars to be eligible for promotion
    And user validate details for Cart screen

    Examples:
      | mobileNumber |  | DeliveryAddress                |
      | 5550003798   |  | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2195 @test27Nov12 @7NOrderDetails
  Scenario Outline: DIGIX-T2195_[US][Delivery][QSR][Order Status & Order Details] Validate the order status page [Order Placed-> Customer-Cancelled, Non Refundable]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "38077"
    Then user update the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page

    And the user taps on view cart button
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

    And user validates checkout page for "<mobileNumber>","delivery"
    Then user verifies that the delivery time is between 20 and 50 minutes

    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user validates details on view order status page

    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Don't Cancel"
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
#    Then user validates order details screen when orderType is "Delivery" and order status "CANCELED" and "OrderID" and products added 1 and country "US"
    And the user taps on i button in the Taxes and Fees on Order Details page
    And verify taxes and fees popup appeared with details
    And user close taxes and fees details
    And the user close the order details page using cross button
    And user click on back button on help screen in order details
    And user is navigated to user profile screen
    And user validate order history page for recent order for status "Canceled" "US"
#    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"

    Examples:
      | mobileNumber |  | DeliveryAddress                |
      | 5550001513   |  | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2199  @qsrharifix @finalrerunqsr
  Scenario Outline: DIGIX-T2199_[US][Delivery][QSR] Verify the Checkout page for [Delivery To element]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress1>" "38077"
    Then user update the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
    And user is navigated to checkout screen
    And the user scroll up
    And user validates checkout screen for delivery address "1932 Lake Fountain Drive"
    And user navigates to home screen from checkout page for qsr
    Then user update the delivery address "38077"
    Then the user taps on "Carts" icon in footer navigation bar
    And the user taps on View Cart button from Active Carts page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates checkout screen for delivery address "1932 Lake Fountain Drive"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    Then user verifies the delivery address from order details page "<DeliveryAddress2>"

    Examples:
      | mobileNumber |  | DeliveryAddress1               |  | DeliveryAddress2        |
      | 5550001438   |  | 1932 Lake Fountain Dr, Orlando |  | 1004 Bahama Dr, Orlando |


  @DIGIX-T2205
  Scenario Outline: DIGIX-T2205_[US][Delivery][QSR][Order Status & Order Details] Validate the order status page [In Progress-> Customer-Cancelled, Non Refundable]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "38077"
    Then user update the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button

    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

    And user validates checkout page for "<mobileNumber>","delivery"
    Then user verifies that the delivery time is between 20 and 50 minutes

    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    And user validates details on view order status page
    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Don't Cancel"
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
#    Then user validates order details screen when orderType is "Delivery" and order status "CANCELED" and "OrderID" and products added 1 and country "US"
    And the user taps on i button in the Taxes and Fees on Order Details page
    And verify taxes and fees popup appeared with details
    And user close taxes and fees details
    And the user close the order details page using cross button
    And user click on back button on help screen in order details
    And user is navigated to user profile screen
    And user validate order history page for recent order for status "Canceled" "US"
#    And user verifies transaction detail in DB for status "CANCELED" and "OrderID"

    Examples:
      | mobileNumber |  | DeliveryAddress                |
      | 5550001514   |  | 1932 Lake Fountain Dr, Orlando |


  @DIGIX-T2208 @finalrerunqsr
  Scenario Outline: DIGIX-T2208_[US][Delivery][QSR] Validate that a user can add items from [Multiple Cuisine categories]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "38077"
    Then user update the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    Then user swipe and go to cuisine "Mexican" from carousel
    And the user taps on "Man vs Fries"
    And the user add 1 "QUESO" products from restaurant product detail page
    And user taps on back arrow button
    Then user swipe and go to cuisine "Indian" from carousel
##            And the user taps on "Hooters"
##            And the user add 1 "Celery" products from restaurant product detail page
    And the user taps on "Veda"
    Then user select restaurant "DESSERT" subcategory
    And the user add 1 "RAS MALAI" products from restaurant product list page
    And user taps on back arrow button
    When the user navigates to Active Cart
    And validate active cart page for "Veda" with the following products:
      | 1 x RAS MALAI |
    And validate active cart page for "Man vs Fries" with the following products:
      | 1 x QUESO |

    Examples:
      | mobileNumber |  | DeliveryAddress                |
      | 5550001432   |  | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2204
  Scenario Outline: DIGIX-T2204_[US][Delivery][QSR] Validate that a user can search for item and add it to the cart from [Available Restaurant]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
#    And user searches for "Taco"
#    And the user selects restaurant "Hooters"
#    And the user add 1 "Fish Tacos Fried" products from restaurant product detail page
    Then the user taps on "Restaurants" icon in footer navigation bar
#    And the user selects restaurant "Veda"
#    And user searches for "RAS MALAI"
#    And the user add 1 "RAS MALAI" products from restaurant product detail page
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001428   |

    #Hari - 11

  @DIGIX-T2147
  Scenario Outline: DIGIX-T2147_[US][Delivery][QSR] CHECKMATE : Place an Order with Multiple Items from an [Open Restaurant]
    And user verifies restaurant details in DB for "225631" and "Checkmate"
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details

    Examples:
      | mobileNumber | Restaurant                      | address                            |
      | 5550001604   | Chicken Tendis ToGo (7 Eleven)) | 1956 Lake Fountain Dr, Orlando, FL |

  @DIGIX-T2159
  Scenario Outline:DIGIX-T2159_[US][Delivery][QSR] Attempt to place an Order by adding items from a [Closed Restaurant]
    Given the user logs in with "<mobileNumber>"
    Then user taps on Restaurants icon in footer navigation bar for placing restaurant order
#    And the user taps on restaurant "Saucy Pasta"
    And the user taps on restaurant "Little Curry House"
    And verify banner message for closed restaurant in restaurant page
#    Then user select restaurant "Beverages" subcategory
    Then user select restaurant "DRINKS" subcategory
#    And the user add 1 "Coke" products from restaurant product list page
    And the user add 1 "COCA COLA" products from restaurant product list page
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify banner message for closed restaurant in active cart
    Examples:
      | mobileNumber |
      | 5550001408   |

  @DIGIX-T2170
  Scenario Outline: DIGIX-T2170_[US][Delivery][QSR] Validate Active Cart Screen with [more than three items]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Kitchen Sink Houston"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user add 1 "Sweetened Iced Tea" products from restaurant product detail page
    And the user add 1 "Bottled Water" products from restaurant product list page
    And user taps on back arrow button
    And the user taps on "Carts" icon in footer navigation bar
    Then validate active cart page for "Kitchen Sink Houston" with the following products:
      | 1 x Baked Beans        |
      | 1 x Sweetened Iced Tea |
      | 1 x Bottled Water      |
    And the user taps on view cart button
    When verify once "Baked Beans" is deleted the item below it shifts one place up maintaining the order total products are 3
    And the user closes the cart
    Then validate active cart page for "Kitchen Sink Houston" with the following products:
      | 1 x Sweetened Iced Tea |
      | 1 x Bottled Water      |

    Examples:
      | mobileNumber |
      | 5550001412   |

  @DIGIX-T2174 @Failed_27Sep @finalrerunqsr
  Scenario Outline:DIGIX-T2174-[US][Delivery][QSR] Verify the promotion is applied correctly for [Spend $X Amount, Get Free Delivery Promotion]

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 4
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
    Then the following promotions should be validated
      | PromotionType                        | Page     | PromoCode | ExpectedDiscount | ProductName | Label | Quantity | CartThresholdAmount |
      | free delivery qsr on $x amount spent | checkout |           |                  | Apple Crisp |       | 4        | 20                  |

    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType                        | Page          | PromoCode | ExpectedDiscount | ProductName | Label | OrderStatus |
      | free delivery qsr on $x amount spent | order details |           |                  | Apple Crisp |       | In Progress |

    Examples:
      | mobileNumber | restaurant                      |
      | 5550001426   | Chicken Tendies ToGo (7 Eleven) |

  @DIGIX-T2180
  Scenario Outline: DIGIX-T2180_[US][Delivery][QSR] Validate Cart screen When store is [Out of Delivery Range]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress1>" "38077"
    Then user update the delivery address for "1932 Lake Fountain Dr, Orlando"
    Then user taps on Restaurants icon in footer navigation bar for placing restaurant order
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And user taps on back arrow button
    And user click on home page
#    Then user change the "<DeliveryAddress2>" "33126"
    Then user update the delivery address for "3200 Hackberry RD Irving"
    And the user taps on "Carts" icon in footer navigation bar
    And the user taps on View Cart button from Active Carts page
    And user taps on continue to checkout button
    And verify banner message for out of delivery range restaurant in active cart screen
    Examples:
      | mobileNumber | DeliveryAddress1               | DeliveryAddress2         |
      | 5550001420   | 1932 Lake Fountain Dr, Orlando | 3200 Hackberry RD Irving |


  @DIGIX-T2189 @Test23Aug @Failed_27Sep @QSR_regression_6oct @QSR_regression_6oct_2run  @qsrharifix
  Scenario Outline: DIGIX-T2189_[US][Delivery][QSR] Validate Cart screen When store is [not accepting orders]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Mooyah"
    Then user select restaurant "Drinks" subcategory
    And the user add 1 "Bottled Water" products from restaurant product list page
    And the user taps on view cart button
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And user verify restaurant not accepting orders at this time
    Examples:
      | mobileNumber |
      | 5550001442   |

  @DIGIX-T2200 @TestQSR_14Aug
  Scenario Outline: DIGIX-T2200_[US][Delivery][QSR] Verify the Checkout page for [Your Contact Number element]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
    And user click on mobile number checkout
    And user scrolls up and enters new mobile number "<mobileNumber>" "<newMobileNumber>" on checkout page
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And user validates updated contact number "<newMobileNumber>" on order details page
    Examples:
      | mobileNumber | newMobileNumber | restaurant                       |
      | 5550001538   | 5550003121      | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2201 @TestQSR_14Aug
  Scenario Outline: DIGIX-T2201_ [US][Delivery][QSR] Verify the Checkout page for [Driver Instructions element]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress1>" "38077"
    Then user update the delivery address "38077"
    Then user taps on Restaurants icon in footer navigation bar for placing restaurant order
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
    And user validates default selected driver instruction Leave at door
    And user updates driver instructions to "Hand it to me"
    And user verifies able to exit from Driver instructions
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user verifies updated driver instructions in order details

    Examples:
      | mobileNumber | restaurant                      | DeliveryAddress1               |
      | 5550001539   | Chicken Tendis ToGo (7 Eleven) | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2220 @7NOrderDetails
  Scenario Outline: DIGIX-T2220_[US][Delivery][QSR][Order Status & Order Details] Validate the order status page [Out for delivery-> Customer-Cancelled, Non Refundable]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user validates details on view order status page for "<restaurant>" and order status "placed"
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

    When Handed to driver put request with order id
    Then the response status should be 200

    When Skipkart_OutForDelivery post request is sent for orderID
    Then the response status should be 200

#    And user validates details on view order status page for "<restaurant>" and order status "out for delivery"
    Then user clicks on help icon
    Then the user validates "Help" text is present on the screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details

#   Then user validates order details screen when orderType is "Delivery" and order status "Canceled" and "OrderID" and products added 1 and country "US" "<address>" "<restaurant>"
    And the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user close order status screen
    And user is navigated to user profile screen
    And user validate order history page for recent order for status "Canceled" "US"
#    And user verifies transaction detail in DB for status "CANCELED" and "OrderID"

    Examples:
      | mobileNumber | restaurant                        |
      | 5550001515   | Chicken Tendis ToGo (7 Eleven) |


  @DIGIX-T2221 @22Aug
  Scenario Outline: DIGIX-T2221_[US][Delivery][QSR][Order Status & Order Details]OLO:Validate the order status page [Order Placed-> Merchant-Cancelled, Refundable]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "122262"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Kitchen Sink Houston"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user validates details on view order status page for "<restaurant>" and order status "placed"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    Examples:
      | mobileNumber | restaurant                      |
      | 5550001516   | Kitchen Sink Houston |

  @DIGIX-T2226 @TestQSR_14Aug @qsrharifix @7NOrderDetails
  Scenario Outline: DIGIX-T2226_[US][Delivery][QSR] Place an Order with [Re-order option]

    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user reorder products from order history
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Examples:
      | mobileNumber | address                            |
      | 5550001525   | 1956 Lake Fountain Dr, Orlando, FL |


  ######################## New Developement Sept #########################

  @DIGIX-T2167 @NewDevRegression10OCT1
  Scenario Outline: DIGIX-T2167_[US][Delivery][QSR] Verify the promotion is applied correctly for [Basket Discounts_$Amount Off Promotion]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "122262"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Kitchen Sink Houston"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    Then user will increase the qty 5 of existing added product from cart
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
#    Then user verify checkout page for "Delivery" "122262"
    And the user verify the promo code discount on checkout page "5.0"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And the user verify the promo code discount on order details page "5.0"

    Examples:
      |mobileNumber|
      | 5550001424 |

  @DIGIX-T2173 @NewDevRegression10OCT1
  Scenario Outline: DIGIX-T2173 [US][Delivery][QSR] Verify the promo code is applied correctly for [Basket level $Amount Off Promo Code]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Kitchen Sink Houston"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    Then user will increase the qty 9 of existing added product from cart
    Then user enter Promo Code "QSR15"
    And user validates "QSR15" promo code is applied
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
#    Then user verify checkout page for "Delivery" "122262"
    And user verify promo code label on checkout screen "Promo Code Applied" and "QSR15"
    And the user verify the promo code discount on checkout page "20.0"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And the user verify the promo code discount on order details page "20.0"

    Examples:
      | mobileNumber |
      | 5550001425   |

  @DIGIX-T2175 @NewDevRegression10OCT1
  Scenario Outline: DIGIX-T2175_[US][Delivery][QSR] Validate Active Carts Sorting
    Given the user logs in with "<mobileNumber>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Pei Wei"
#    Then user select restaurant "SMALL SIDES" subcategory if banner available
    Then user select restaurant "SMALL SIDES" subcategory if banner not available
#    Then user select restaurant "SMALL SIDES" subcategory
    And the user add 1 "Side of White Rice" products from restaurant product list page
    Then click on back arrow from restaurant page
    And the user taps on restaurant "Blaze Pizza"
    Then user select restaurant "Drinks" subcategory if banner available
#    Then user select restaurant "Drinks" subcategory
    And the user add 1 "Bottled Water" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user taps on "Carts" icon in footer navigation bar

    And user try to modify items in first selected restaurant "Pei Wei"
    Then user select restaurant "SMALL SIDES" subcategory if banner available
    And the user add 1 "Side of Brown Rice" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user taps on "Carts" icon in footer navigation bar
    And user verifies sorted active cart after modifying items in first selected restaurant
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Hooters"
    Then user select restaurant "Drinks" subcategory if banner available
#    Then user select restaurant "Sides" subcategory
    And the user add 1 "Bottle Water" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user taps on "Carts" icon in footer navigation bar
    And user delete the cart of middle positioned restaurant "Pei Wei" in active cart page
    And user clicks on delete cart button in delete cart sheet

    Examples:
      | mobileNumber |
      | 5550001415   |

  @DIGIX-T2182 @NewDevRegression10OCT
  Scenario Outline: DIGIX-T2182_[US][Pickup][QSR] Validate cart screen behaviour when Switching from Delivery to Pickup
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    Then user update the delivery address for "1932 Lake Fountain Dr, Orlando"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And click on back arrow from restaurant page
    And user click on home page
    And user select the order option "Pickup" and verify banner message
#    Then user change the pickup address "<PickupAddress>" "38077"
#    Then user select the pickup store "38077"
    Then user change the pickup address new flow to "38077"
    And the user waits for "5" seconds
    And the user navigate to Restaurants page
    Then verify Restaurants not available for pickup message
    When the user click on carts tab
    Then verify user is on the active cart page
    And verify banner message in active cart page

    And the user taps on View Cart button from Active Carts page
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify alert message in cart for pickup
    And the user click on got it in alert message

    Examples:
      | mobileNumber |  PickupAddress |
      | 5550001422 | 1932 Lake Fountain Orlando |

  @DIGIX-T2183 @NewDevRegression10OCT1
  Scenario Outline: DIGIX-T2183_[US][Delivery][QSR] TOAST : Place an order by adding products from [Categories in the Restaurant]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "10033"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Toast Test store for QA Automation"
    Then user select restaurant "Soda" subcategory
    And the user add 1 "Pepsi" products from restaurant product detail page
#    Then click on back arrow from restaurant page
#    And the user taps on restaurant "Toast Test store for QA Automation"
#    Then user select restaurant "Kids" subcategory
#    And the user add 1 "Hot Dog" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And user validates order details for 1 product

    Examples:
      | mobileNumber |  | DeliveryAddress         |
      | 5550001440   |  | 1000 Bahama Dr, Orlando |

  @DIGIX-T2184 @NewDevRegression10OCT1 @finalrerunqsr
  Scenario Outline: DIGIX-T2184_[US][Delivery][QSR] Place an order by selecting the restaurant listed under [multiple cuisine categories]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    Then user swipe and go to cuisine "American" from carousel
    And the user taps on "Rails Test Vendor"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Tiramisu" products from restaurant product detail page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then the user taps on "Restaurants" icon in footer navigation bar
    Then user swipe and go to cuisine "Indian" from carousel
    And the user taps on "Rails Test Vendor"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Creme Brulee" products from restaurant product detail page

    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And user validates order details for 2 product
#    Then verify user is on the Order Details Page and user validates order details page for 2 products
    #Then user validates order details screen when orderType is "Delivery" and order status "Order Placed" and "OrderID" and products added 1 and country "US"
    Examples:
      | mobileNumber |
      | 5550001427   |
#
  @DIGIX-T2185 @NewDevRegression10OCT
  Scenario Outline: DIGIX-T2185_[US][Delivery][QSR][Order Status & Order Details] Place and fulfill an order through a restaurant associated with[stream-aggregator]
    Given the user logs in with "<mobileNumber>"
  #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Drinks" subcategory
    And user add product "Soft Drink" with "Large Soft Drink" modifiers for restaurant
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
#    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
    And the user waits for "50" seconds
    And user close feedback screen

    Then user click on "Order Details"
#      And verify user is on the Order Details Page and user validates order details
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details
    And the user clicks on User profile
    And user select currently placed order in order history page
      #    And user validate order history page for recent order for status "Completed" "US"
    And user rates the order as 1 star
    And user submits rating

    Examples:
      | mobileNumber | address                 | restaurant                      | DeliveryAddress1               |
      | 5550001509   | 1004 Bahama Dr, orlando | Stream test store for automation | 1004 Bahama Dr, orlando |

  @DIGIX-T2194 @NewDevRegression10OCT @finalrerunqsr
  Scenario Outline: DIGIX-T2194_[US][Delivery][QSR] Validate Active Cart sync functionality [Restaurant update]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    #    Then user select restaurant "Kids" subcategory
    Then user select restaurant "Soda" subcategory
#    And the user add 1 "Hot Dog" products from restaurant product list page
    And the user add 1 "Pepsi" products from restaurant product list page
    And user taps on back arrow button
    And user navigates to active cart page
    Then validate active cart page for "<restaurant>" with the following products:
      | 1 x Hot Dog        |
    And user click on home page
    And the user logs out from the user profile


    And user launches sevenEleven app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select order tab for restaurant
    And user navigates to active cart page for restaurant
    Then validate active cart page for "<restaurant>" with the following products:
      | 1 x Hot Dog        |
    And user click on close cart screen button
    And the user taps on restaurant "New to Delivery"
    And the user taps on category "Toast Test store for QA Automation"
    Then user select restaurant "Kids" subcategory
    And the user add 1 "Hamburger" products from restaurant product detail page
    And user taps on back arrow button

    And user launches sevenNow app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    And user navigates to active cart page for 7 now restaurant
    Then validate active cart page for "<restaurant>" with the following products:
      | 1 x Hot Dog      |
      | 1 x Hamburger   |

    Examples:
      | mobileNumber | restaurant |
      | 5550001437   |     Toast Test store for QA Automation       |
#
  @DIGIX-T2203 @NewDevRegression10OCT
  Scenario Outline: DIGIX-T2203_[US][Delivery][QSR][Order Status & Order Details] Place and fulfill an order through a restaurant associated with[Toast-aggregator]
    Given the user logs in with "<mobileNumber>"
  #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
#    Then user select restaurant "Kids" subcategory
    Then user select restaurant "Soda" subcategory
#    And the user add 1 "Hot Dog" products from restaurant product list page
    And the user add 1 "Pepsi" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
#    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
#    Then user verifies transaction details in DB for "OrderID"

    And the user waits for "50" seconds
    And user close feedback screen

    Then user click on "Order Details"
#      And verify user is on the Order Details Page and user validates order details
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And  user clicks on help icon order details
    And user click on back button on help screen in order details
    And the user clicks on User profile
    And user select currently placed order in order history page
      #    And user validate order history page for recent order for status "Completed" "US"
    And user rates the order as 1 star
    And user submits rating

    Examples:
      | mobileNumber |     |  restaurant                        |
      | 5550001512   |     | Toast Test store for QA Automation |

  @DIGIX-T2206 @NewDevRegression10OCT1  @finalrerunqsr
  Scenario Outline: DIGIX-T2206_[US][Delivery][QSR] Validate the promotion is applied correctly for [Refer to a Friend]
    Given The app is launched
    And the user deletes the existing account for "<unRegUserMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<unRegUserMobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "<referralCode>"
    And the user taps on apply button
    Then Verify user is on Congratulations page
    And verify "You just got $10 off your first order of %15" is display
    Then the user click on Start Shopping
#    Then user adds different delivery address for "32806"
#  32806  Then user update the delivery address "32806"
    And verify user is on the home page

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product detail page
    And the user taps on view cart button

    And verify user is on the cart page
    And user update the product quantity to 3
    And Validate Order Discount section with -10.00 value
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user scroll to "Pay"
    And Validate Order Discount section with -10.00 value
    Then user scroll to "Pay"
    And user select the add payment method
    And user add new Credit or Debit card for account
    And the user taps on pay button
    And click on view order status and get "OrderID"
#
    Then user click on "Order Details"
    Then user scroll to "Total"
    And Validate Order Discount section with -10.00 value
    And the user go back from Order Details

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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
#    Then user verifies transaction details in DB for "OrderID"

    And user close feedback popup
    And the user logs out from the app

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32806"
    And verify user is on the home page

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
#    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user add 1 "Apple Crisp" products from restaurant product detail page
    And the user taps on view cart button

    And verify user is on the cart page
    And user update the product quantity to 5
    And Validate Order Discount section with -10.00 value


    Examples:
      | mobileNumber | unRegUserMobileNumber | email             | firstName | lastName | zipCode | referralCode | country |
      | 5550001429   | 5550005236           | 1645@testmail.com | Jerome    | Schuster |  32806  | dq5su5       | US      |

  @DIGIX-T2209 @Bundleqsr #7ElevenOnly
  Scenario Outline:DIGIX-T2209_[US][Delivery][QSR] Place an order from the [only available restaurant in 7Eleven]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    And the user taps on restaurant "New to Delivery"
    And the user taps on restaurant "Toast Test store for QA Automation"
#    Then user select restaurant "Kids" subcategory
#    And the user add 1 "Hot Dog" products from restaurant product list page
    Then user select restaurant "Soda" subcategory
    And the user add 1 "Pepsi" products from restaurant product list page
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "Toast Test store for QA Automation"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details

    Examples:
      | mobileNumber |
      | 5550001433   |

  @DIGIX-T2217 @NewDevRegression10OCT1
  Scenario Outline: DIGIX-T2217_[US][Delivery][QSR] Verify the Checkout page for [Payment method when Payment is saved - Credit/Debit card]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    Then user validate card details under payment methods in order details page

    Examples:
      | mobileNumber |
      | 5550001547   |

  @DIGIX-T2218 @NewDevRegression10OCT
  Scenario Outline:DIGIX-T2218_[US][Delivery][QSR] Verify the Checkout page for [Payment method when Payment is saved - 7E Wallet]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    Then user validate payment method in order details page

    Examples:
      | mobileNumber |
      | 5550001548   |

  @DIGIX-T2507 @NewDevRegression10OCT1
  Scenario Outline: DIGIX-T2507 [US][Delivery][QSR/Cart] Validate the functionality of [Promo Codes]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "122262"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Kitchen Sink Houston"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    Then user opens and close the promo code
    Then user enter Promo Code "<In-valid promocode>"
    And user checks the invalid promocode message displyed
    Then user will increase the qty 9 of existing added product from cart
    Then user enter Promo Code "QSR15"
    And user validates "QSR15" promo code is applied

    Examples:
      | mobileNumber |In-valid promocode|
      | 5550001854   |AAA                |

  @DIGIX-T2207 @NewDevRegression10OCT1
  Scenario Outline: DIGIX-T2207_[US][Delivery][QSR] Place an order by adding products from a restaurant with an [Active Restaurant-Level Promotion]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    Then user will increase the qty 8 of existing added product from cart
#    And the user verify the promo code discount on checkout page "10.00"
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "Chicken Tendis ToGo (7 Eleven)"
    And the user verify the promo code discount on checkout page "5.00"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And the user verify the promo code discount on order details page "5.00"

    Examples:
      |mobileNumber|
      | 5550001432 |

#  @DIGIX-T3720 @PDNewTest
#  Scenario Outline: DIGIX-T3720_Verify that user is able to find the Products with Promotions(Buy1 Get1) in the given Unified Address
#    Given the user logs in with "<mobileNumber>"
#    #Then user select the delivery address "34997"
#    And User search for "Snickers Bar 1.86oz" by using search type "Keyword"
#    And the user waits for "5" seconds
#    And the user the add 1 product from PLP
#    And the user taps on view cart button
#    And verify user is on the cart page
#    And user update the product quantity to 2
#    And user verify promo label "Buy1Get1" and price "1.59" for "Snickers Bar 1.86oz" product after promo applied
#
#    Examples:
#      |mobileNumber|
#      | 5550004350 |
#
#  @DIGIX-T3724 @PDNewTest
#  Scenario Outline: DIGIX-T3724_Verify that user is able to find the Products with tag "Out of Stock" in the given Unified Address
#    Given the user logs in with "<mobileNumber>"
#    #Then user select the delivery address "34997"
#    And User search for "Totino's Pizza Rolls Pepperoni" by using search type "Keyword"
#    And the user waits for "5" seconds
#    Then user verify text "Out Of Stock" is displayed
#
#    Examples:
#      |mobileNumber|
#      | 5550004351 |

#    @DIGIX-T3727
#   Scenario Outline: DIGIX-T3727_Verify that user is able to find the Products with tag "Sponsored" in the given Unified Address
#      Given the user logs in with "<mobileNumber>"
#    #Then user select the delivery address "34997"
#    And User search for "Pizza" by using search type "Keyword"
#    And the user waits for "5" seconds
#    Then user verify text "Sponsored" is displayed
#
#    Examples:
#      |mobileNumber|
#      | 5550004352 |