@SmokeSuite

Feature: Smoke Suite

    ##Login
  @DIGIX-T1809
  Scenario Outline:DIGIX-T1809- [Registration]  Verify the New User Registration on 7Eleven Consumer App  With New Phone Number
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And user clicks on privacy policy link
    And validates privacy policy section for US and CA
    And validates terms and conditions links for US and CA
    And user clicks on back button on privacy policy and terms of use screen
    When the user taps on SignInOrRegister
    Then the user register the new user with invalid zipcode "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<invalidzipCode>"
    And user verifies Continue button is "not displayed"
    And user enters valid zipCode "<validzipcode>"
    And the user clicks on continue button
#    And the user taps on Do not locate me
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "39216"
#    Then user change the "<deliveryAddress1>" "38463"
    And user is navigated to user profile screen
    And user clicks on account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<validzipcode>"
    And the user clicks on back button on account details page
    And user logs out from profile screen

    Examples:
      | mobileNumber | email             | firstName | lastName  | invalidzipCode |validzipcode|
      | 4196982034   | 2034@testmail.com | Randy     | Strosin   | 3029           |     75035  |

    ##ProductDiscovery
  @DIGIX-T1449 @ParallelTesting
  Scenario Outline: DIGIX-T1449_[US][Pickup][Product Discovery] Place a Convenience order by adding the single product from [Core Category - Fresh Food]
    Given the user logs in the app
    Then user select the pickup store "26369"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user adds any 1 products in the cart from HOME > "Desserts"
#    Then user adds 1 products from the subcategory
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550005790 |

    ##OrderPlacement
  @DIGIX-T1997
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

    ##Fulfillment
  @DIGIX-T2140
  Scenario Outline:DIGIX-T2140-[US][Delivery][Fulfillment]Validate the order details reflects the Partial fulfillment when[Store removes one item from the order and fulfill the second item]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                      |
      | Gatorade Cool Blue 28oz          |
      | 7-Select Dill Pickle Bites 3.5oz |

    Then user select the delivery address "<storeId>"
#    And User search for "<product1>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "<product1>" products from product list page
#    And the user waits for "1" seconds
#    And User search for "<product2>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "<product2>" products from product list page
#    And the user waits for "1" seconds
#    And the user taps on view cart button
#    And verify user is on the cart page
    And the user navigates to cart screen
    And user gets product quantity and price for 2 products "<product1>" "<product2>"
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Remove from order" dropdown option for product "<product2>" in Choose your substitutions page
    Then user get product id and upc for added product
#    Then user get product id and upc for substituted product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200

    When order is bulk fulfilled using fulfil api for completed and canceled
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200
    And the user waits for "8" seconds
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    #And user close feedback screen
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And user validates name "ProductName1" status "Out Of Stock" quantity "ProductQuantity1" original and substituted item details in order details page
    And user validates name "ProductName2" status "" quantity "ProductQuantity2" price "ProductPrice2" original and substituted item details in order details page
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                | product2                         |
      | 5550001405   | 38463   | Gatorade Cool Blue 28oz | 7-Select Dill Pickle Bites 3.5oz |

    ##ItemType
  @DIGIX-T1651
  Scenario Outline: DIGIX-T1651_[US]7Eleven_Registered User Placing a Convenience Delivery Order by adding the Cold Item_ Slurpee with Multiple Product from convenience Category-Drinks
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Slurpee"
    And the user taps on specific product by name "Slurpee Coke 30oz"
#    Then user swipe and go to product "Slurpee Coke 30oz" from "Slurpee"
    And user selected a size "<size>" "<flavor>" flavor
    And the user add product to cart
    And the user taps on specific product by name "Slurpee Cherry 30oz"
    And user selected a size "<size>" "<flavor>" flavor
    And the user add product to cart
    #And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
    Then user verifies transaction details in DB for "OrderID"

   # And user close feedback popup
  #   And the user logs out from the app

    Examples:
      | mobileNumber | size | flavor         |
      | 5550006754   | 30oz | Blue Raspberry |

    ##Subscriptions
  @DIGIX-T2458 @TestRun2458
  Scenario Outline: DIGIX-T2458_[USA][Delivery][GoldPass Subscription]Validate standard user GP subscription from Profile Menu [New Standard Yearly Subscription with out trial pass]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly            |
      | Subscription Status | Active            |
      | Payment Amount      | $95.00(plus tax)  |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550001689   | 1689@testmail.com | Norman    | Murazik  | 07306   | US      | 5550001685               |

    ##Promotions
  @DIGIX-T1850   @11AugRun2 @mayank
  Scenario: DIGIX-T1850_[US][Pickup][Promotions] User is able to get the second quantity of the Item free while ordering an Item with a valid [BOGO promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "US"
    Then user select the pickup store "26369"
    And the user navigates to cart screen
    And the user verifies promotion is not applied when quantity is 1
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | BOGO          | cart | 2        |
    Then user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | BOGO          | checkout | 2        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | BOGO          | order details | 2        | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus      |
      | BOGO          | order details | 2        | Ready for Pickup |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

    ##QSR
  @DIGIX-T2168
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

    ##Bundle
  @DIGIX-T2318 @BundleRegression16Oct @rerunbundle
  Scenario Outline: DIGIX-T2318_[US][Delivery][Bundle][Order Status & Order Details] Validate the  order status page[Delivered]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
#    Then user select "Fresh Food" subcategory
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<restaurant>"
    When User makes payment with "Default" card

    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
#    And user verifies order status bar for both restaurant and store cart

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
#    Then user verifies transaction details in DB for "OrderID"
    And the user waits for "50" seconds
    And user close feedback popup
#    And user verifies order status bar for both restaurant and store cart

#    And user click on help icon in order status screen of bundle order
#    And user validates Get Help screen for bundle order
#    And user select help of "<restaurant>" section for bundle order in Get Help page
#    And user click on back button on help screen
#    And user clicks on View Status from homepage
#    And user click on help icon in order status screen of bundle order
#    And user validates Get Help screen for bundle order
#    And user select help of Seven-Eleven store section for bundle order in Get Help page
#    And user click on back button on help screen in order details
#    And user clicks on View Status from homepage

#    And the user close the order details page using cross button
#    And user clicks on View Status from homepage

    And user click on order details of seven eleven section for bundle order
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
    And user click on back button on order details screen
    And user close feedback popup
    And user click on order details of "<restaurant>" section for bundle order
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
      | mobileNumber |  restaurant |
      | 5550001715   |  Chicken Tendis ToGo (7 Eleven) |