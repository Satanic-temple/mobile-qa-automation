@ItemTypeFullSuite @FullTestSuiteRun
Feature: Item Type

  @DIGIX-T1575  @USItemType
  Scenario Outline: DIGIX-T1575_[US][Delivery][Item Type] Place a Convenience order to validate a Single [Taxable Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user waits for "5" seconds
#    #Then user swipe and add 1 "Large Pizza - Cheese" product from "Pizza"
    And user tap on product category "Pizza"
    And the user taps on specific product by name "Large Pizza - Cheese"
    And the user add product to cart
    #And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
#    #And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      | Fee Name           | Expected Value |
      | Small Basket Fee   | greater_than_0 |
      | Tax                | greater_than_0 |
      | Taxes & Fees | greater_than_0 |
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
      |mobileNumber|
      |5550005349|


  @DIGIX-T1591  @USItemType
  Scenario Outline: DIGIX-T1591_[US][Delivery][Item Type] Place a Convenience order to validate a Single [Non-Taxable Item]
#    Given The app is launched
#    And the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app using "<mobileNumber>"
#    And verify user is on the home page
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "33006"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    Then user adds 1 products from PDP page from "Fruits & Veggies"
    #And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validate tax available for "No Tax"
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
      |mobileNumber|
      | 5550007449 |

  @DIGIX-T1642  @USItemType
  Scenario Outline:DIGIX-T1642_[US][Delivery][Item Type] Place a Convenience Order to validate the Single [Non Taxable Item > Product Details Page]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "33006"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
#     Then user adds 1 products from PDP page from "Sports Drink"
    Then user adds 1 products from PDP page from "Fruits & Veggies"
    #And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      |Fee Name|Expected Value|
      |Tax     |equal_to_0|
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
      |mobileNumber|
      | 5550003980 |

  @DIGIX-T1643  @USItemType
  Scenario Outline:DIGIX-T1643_[US][Delivery][Item Type]7Eleven_Registered User Placing a Convenience Delivery Order by adding the Multiple products (Non Taxable Item) from the Product Display Page of convenience Category - Fresh Food
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "33006"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user taps on category "Fruits & Veggies"
    And the user the adds products 2 from PDP page
#    Then user adds 2 products from PDP page from "Sports Drink"
#    Then user adds 2 products from PDP page from "Breakfast"
#    Then user adds 1 products from PDP page from "Fruits & Veggies"
    ##And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validate tax available for "No Tax"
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
      |mobileNumber|
      | 5550006375 |


  @DIGIX-T1646  @USItemType
  Scenario Outline:DIGIX-T1646 [US][Delivery][Item Type] Place a Convenience Order to validate the Single [Item with multiple flavors/sizes & modifiers]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "38463"
    And User search for "Extra Large Coffee - 7 Reserve Colombian 24oz" by using search type "Keyword"
    And the user waits for "5" seconds
#    Then user clicks on "convenience" Category
#    Then user select "Drinks" subcategory
#    When the user taps on category "Coffee"
    And the user taps on specific product by name "Extra Large Coffee - 7 Reserve Colombian 24oz"
    And user selected a size "<size>" "<flavor>" flavor
    And the user scroll to text "Half & Half Creamers"
    And the quantity of modifier 2 for selected modifier "Half & Half Creamers"
    And the user scroll to text "White Packets (Sugar)"
    And the quantity of modifier 2 for selected modifier "White Packets (Sugar)"
    And the user taps on add to cart on PDP
    And the user taps on view cart button
    And verify user is on the cart page
    And validate updated product name "<productName>" "<size>" "<flavor>"
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      |Fee Name|Expected Value|
      |Tax     |greater_than_0|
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
      | mobileNumber | size  | flavor     | productName                     |
      | 5550007285   | 12oz | House Blend | Small Coffee - House Blend 12oz |


  @DIGIX-T1649  @USItemType
  Scenario Outline: DIGIX-T1649_[US][Delivery][Item Type] Place a Convenience Order to validate Multiple [Hot Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    And the user scroll to "Coffee" category
    Then user swipe and go to product "Extra Large Coffee - 7 Reserve Colombian 24oz" from "Coffee"
    And user selected a "<flavor1>" of user choice
    And the user add product to cart
    Then user swipe and go to product "Extra Large Coffee - House Blend 24oz" from "Coffee"
    And user selected a "<flavor2>" of user choice
#    And user selected a size "<flavor>" "<size>" flavor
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
      | mobileNumber | size | flavor1         | flavor2     |
      | 5550007958   | 24oz | Colombian Blend | House Blend |


  @DIGIX-T1650  @USItemType
  Scenario Outline: DIGIX-T1650_[US]7Eleven_Registered User Placing a Convenience Delivery Order by adding the Cold Item_ Slurpee with Single Product from convenience Category-Drinks
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Slurpee"
#    And the user scroll to "Slurpee" category
#    Then user swipe and go to product "Small Slurpee Cherry 12oz" from "Slurpee"
    And the user taps on specific product by name "Small Slurpee Coke 12oz"
    And user selected a size "<size>" "<flavor>" flavor
    And the user add product to cart
    #And the user verifies that 1 product added on View Cart button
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
      | mobileNumber | size | flavor |
      | 5550009042   | 30oz  | Cherry |

  @DIGIX-T1651  @USItemType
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

  @DIGIX-T1667  @USItemType
  Scenario Outline:DIGIX-T1667 [US][Delivery][Item Type] Place a Convenience Order to validate a Single [Bottle Deposit Fee Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    Then the user validates "Energy" text is present on the screen
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then the user validates "Bottle Deposit Fee" text is present on the screen
    Then user calculate bottle deposit fee plus convenience fee plus small basket fee and plus tax equal to taxes and fees
    Then user close taxes and fees details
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
      |mobileNumber|
      | 5550002593 |

  @DIGIX-T1669  @USItemType
  Scenario Outline: DIGIX-T1669 [US][Delivery][Item Type] Place a Convenience Order to validate the Single [Equipment Dependent Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And the user waits for "3" seconds
    And verify user is on the home page
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user taps on specific product by name "Ready to Bake Pizza - Buffalo"
    And the user taps on add to cart on PDP
    And the user taps on view cart button
    And verify user is on the cart page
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
      |mobileNumber|
      | 5550008301 |


  @DIGIX-T1670  @USItemType
  Scenario Outline: DIGIX-T1670_[US]7 Now Registered User Placing a Convenience pickup order by adding multiple product(s) from convenience sub Category - Fresh Food->Pizza
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user taps on specific product by name "Stuffed Pepperoni Pizza"
    And the user taps on add to cart on PDP
    And the user taps on specific product by name "Large Pizza - Cheese"
    And the user taps on add to cart on PDP
    And the user taps on view cart button
    And verify user is on the cart page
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
      |mobileNumber|
      | 5550001998 |

  @DIGIX-T1671   @USItemType
  Scenario Outline: DIGIX-T1671_[US]7Now_Registered User Placing a Convenience Delivery Order by adding the Single product(s) from the Convenience Sub Category - Drinks > Starbucks Frappuccino
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Coffee"
    And the user taps on specific product by name "Starbucks Frappuccino Vanilla 13.7oz"
#    And the user scroll to "Coffee" category
#    Then user swipe and go to product "Starbucks Frappuccino Vanilla 13.7oz" from "Coffee"
    And user selected a size "<size>" "<flavor>" flavor
    And the user add product to cart
    #And the user verifies that 1 product added on View Cart button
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
      | mobileNumber | size   | flavor |
      | 5550001813   | 13.7oz | Mocha  |

  @DIGIX-T1672  @USItemType
  Scenario Outline: DIGIX-T1672_[US][Delivery][Item Type] Place a Convenience order to validate [Fee items]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Lays Classic 8oz|
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the delivery address "38463"
#    And User search for "Lays Classic 8oz" by using search type "Keyword"
#    And the user waits for "3" seconds
#    And the user the add 1 product from PLP
#    And the user taps on view cart button
#    And verify user is on the cart page
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      | Fee Name         | Expected Value |
      | Convenience Fee  | greater_than_0 |
      | Small Basket Fee | greater_than_0 |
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
      |mobileNumber|
      | 5550006701 |


  @DIGIX-T1673  @USItemType
  Scenario Outline: DIGIX-T1673_[US]7Now_Registered User Placing a Convenience Delivery Order by adding the Multiple product(s) from the Convenience Sub Category - Drinks > Starbucks Frappuccino
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Coffee"
    And the user taps on specific product by name "7-Select Iced Cappuccino Salted Caramel 13.7oz"
    And user selected a "<flavor1>" of user choice
    And the user add product to cart
    And the user taps on specific product by name "Extra Large Coffee - House Blend 24oz"
    And user selected a "<flavor2>" of user choice
#    Then user swipe and go to product "Starbucks Frappuccino Vanilla 13.7oz" from "Coffee"
#    And user selected a size "<size>" "<flavor>" flavor
#    And user selected a "<flavor>" of user choice
    And the user add product to cart
    And the user verifies that 2 product added on View Cart button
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
      | mobileNumber | size   | flavor1        | flavor2     |
      | 5550001828   | 13.7oz | Salted Caramel | House Blend |


  @DIGIX-T1674  @USItemType
  Scenario Outline: DIGIX-T1674-[US][Delivery][Item Type] Place a Convenience Order with Single[Multiple flavor and size item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Coffee"
#    Then user swipe and go to product "7-Select Iced Cappuccino Salted Caramel 13.7oz" from "Coffee"
    And the user taps on specific product by name "Starbucks Frappuccino Vanilla 13.7opz"
    And user selected a "<flavor>" of user choice
    And the user add product to cart
    #And the user verifies that 1 product added on View Cart button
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
      | mobileNumber |  | flavor |
      | 5550007132   |  | Mocha  |

  @DIGIX-T1675  @USItemType
  Scenario Outline: DIGIX-T1675_[US]7Eleven_Registered User Placing a Convenience Delivery Order by  adding  the Hot item with Single product(s) from the Convenience Sub Category - Drinks-> Coffee
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
#    #And the user scroll to "Coffee" category
#    #And the user scroll to text "Coffee"
#    #Then user swipe and go to product "Extra Large Coffee - House Blend 24oz" from "Coffee"
    And user tap on product category "Coffee"
    And the user taps on specific product by name "Starbucks Doubleshot Energy White Chocolate 15oz"
    And user selected a size "<size>" "<flavor>" flavor
    And the user add product to cart
    #And the user verifies that 1 product added on View Cart button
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
      | mobileNumber | size  | flavor            |
      | 5550002495   | 9.6oz | Black Unsweetened |


  @DIGIX-T1676  @USItemType
  Scenario Outline: DIGIX-T1676_[US]7Now_Registered User Placing a Convenience Delivery Order by adding the Slurpee item with Multiple product(s) from the Convenience Sub Category - Drinks-> Slurpee
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
#    And the user scroll to "Slurpee" category
    When the user taps on category "Slurpee"
#    Then user swipe and go to product "Small Slurpee Cherry 12oz" from "Slurpee"
    And the user taps on specific product by name "Small Slurpee Coke 12oz"
    And user selected a "<flavor1>" of user choice
    And the user add product to cart
    And the user taps on specific product by name "Small Slurpee Cherry 12oz"
#    Then user swipe and go to product "Small Slurpee Coke 12oz" from "Slurpee"
    And user selected a "<flavor2>" of user choice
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
      | mobileNumber | flavor1     | flavor2 |
      | 5550007613   | Coke        | Cherry  |

  @DIGIX-T1678  @CAItemType
  Scenario Outline: DIGIX-T1678_[CA]7Eleven_Registered User Placing a Convenience Delivery Order by adding the Eco Fee Item with Single product(s) from the Convenience Sub Category - Eco Fee
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    Then user select "Beverages" subcategory
#    And the user scroll to "Soft Drinks - 2L Take Home" category
    When the user taps on category "Soft Drinks - 2L Take Home"
    And the user taps on specific product by name "Coke Classic 2L"
    And the user taps on add to cart on PDP
    #And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validate tax available for "Eco Fee"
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
      |mobileNumber|
      | 5550007005 |

  @DIGIX-T1679  @CAItemType
  Scenario Outline: DIGIX-T1679_ [CA]7Eleven_Registered User Placing a Convenience Delivery Order by  adding  the  Eco Fee Item with Multiple product(s) from the Convenience Sub Category - Eco Fee
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    Then user select "Beverages" subcategory
    When the user taps on category "Soft Drinks - 2L Take Home"
    And the user taps on specific product by name "Coke Classic 2L"
    And the user taps on add to cart on PDP
    And the user taps on specific product by name "Pepsi 2L"
    And the user taps on add to cart on PDP
    #And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validate tax available for "Eco Fee"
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
      |mobileNumber|
      | 5550002816 |


  @DIGIX-T1680  @USItemType
  Scenario Outline:DIGIX-1680_[US][Delivery][Item Type] Place a Convenience order to validate Single [Item with Multipliers]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    Then user adds 1 products from PDP page from "Breakfast"
    #And the user verifies that 1 product added on View Cart button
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
      | mobileNumber |
      | 5550000656   |

  @DIGIX-T1681  @USItemType
  Scenario Outline:DIGIX-1681_[US]7Now_Registered User Placing a Convenience Delivery order by adding the Multiple Product(s) from the Product Display page of convenience sub Category - Fresh Food -> Breakfast
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user taps on category "Breakfast"
    And the user the adds products 2 from PDP page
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
      |mobileNumber|
      | 5550009114 |

  @DIGIX-T1690  @USItemType
  Scenario Outline:DIGIX-T1690_[US]7-Eleven Registered User Placing a Convenience Delivery order by adding multiple product(s) with no substitution from Convenience Category
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |24/7 Life Stomach Relief 6 Tablets|
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
#    And User search for "24/7 Life Stomach Relief 6 Tablets" by using search type "Keyword"
#    And the user waits for "5" seconds
#    And the user taps on specific product by name "24/7 Life Stomach Relief 6 Tablets"
#    And the user taps on add to cart on PDP
##    And the user the add 1 product from PLP
#    #And the user verifies that 1 product added on View Cart button
#    And the user taps on view cart button
    And the user navigates to cart screen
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
      |mobileNumber|
      | 5550005199 |


  @DIGIX-T1717   @USItemType
  Scenario Outline: DIGIX-T1717_ [US]7-Eleven Registered User Placing a Convenience Delivery Order by  adding  the  Ignore Carry status Item from the convenience Category
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Muscle Milk Chocolate Shake 14oz|
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
#    And User search for "Muscle Milk Chocolate Shake 14oz" by using search type "Keyword"
#    And the user waits for "5" seconds
#    And the user the add 1 product from PLP
#    And the user taps on view cart button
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

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200
    Then user verifies transaction details in DB for "OrderID"

   # And user close feedback popup
  #   And the user logs out from the app

    Examples:
      |mobileNumber|
      | 5550007910 |


  @DIGIX-T1817  @CAItemType
  Scenario Outline:DIGIX-T1817 [CA][Delivery][Item Type] Place a Convenience order with a single [Taxable Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Beverages" subcategory
    When the user taps on category "Sports Drink"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
#    And user click on taxes and fee icon
    Then user click on taxes and fee icon for delivery
    Then user calculate convenience fee plus small basket fee and plus tax equal to taxes and fees
    Then following fees should be displayed
      |Fee Name|Expected Value|
      |Tax     |greater_than_0|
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
      |mobileNumber|
      | 5550001012 |

  @DIGIX-T1818  @CAItemType
  Scenario Outline: DIGIX-T1818 [CA][Delivery][Item Type] Place a Convenience order with a single [Non-Taxable Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Grocery" subcategory
    When the user taps on category "Eggs & Dairy"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon for delivery
    Then user calculate convenience fee plus small basket fee and plus tax equal to taxes and fees
    Then following fees should be displayed
      |Fee Name|Expected Value|
      |Tax     |equal_to_0|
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
      |mobileNumber|
      | 5550001013 |

  @DIGIX-T1825  @CAItemType
  Scenario Outline: DIGIX-T1825_[CA][Pick-Up][Item Type] Place a Convenience Order by  adding Multiple [Cold Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "32107"
    Then user clicks on "convenience" Category
    Then user select "Beverages" subcategory
    When the user taps on category "Soft Drinks - Single Serve"
    And the user the adds products 2 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      |Fee Name|Expected Value|
      |Tax     |greater_than_0|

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

    When Order checkout is posted using checkoutInitiated api
    Then the response status should be 200
    And the response body should contain the expected checkout attributes

    When order is requested for picked up using OrderPickedUp api
    Then the response status should be 200
    And the response body should contain the expected OrderPickedUp attributes

    Then user verifies transaction details in DB for "OrderID"
   # And user close feedback popup
  #   And the user logs out from the app
#    And the user validates "Your order is picked up" text is present on the screen


    Examples:
      |mobileNumber|
      | 5550001032 |

  @DIGIX-T1828  @CAItemType
  Scenario Outline: DIGIX-T1828_[CA][Pick-Up][Item Type] Place a Convenience Order with a  Single [Bottle Deposit Fee Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "32107"
    Then user clicks on "convenience" Category
    Then user select "Healthy To Go" subcategory
    When the user taps on category "Juice - Single Serve"
    And the user taps on specific product by name "7-Select Immunity Juice Shot"
#    And the user scroll to "Juice - Single Serve" category
#    Then user swipe and go to product "7 Select BOOST Juice Shot 60ml"
    And the user taps on add to cart on PDP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      |Fee Name|Expected Value|
      |Bottle Deposit Fee|greater_than_0|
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

    When Order checkout is posted using checkoutInitiated api
    Then the response status should be 200
    And the response body should contain the expected checkout attributes

    When order is requested for picked up using OrderPickedUp api
    Then the response status should be 200
    And the response body should contain the expected OrderPickedUp attributes

    Then user verifies transaction details in DB for "OrderID"
   # And user close feedback popup
  #   And the user logs out from the app
#    And the user validates "Your order is picked up" text is present on the screen


    Examples:
      |mobileNumber|
      | 5550001034 |

  @DIGIX-T1830  @CAItemType
  Scenario Outline:DIGIX-T1830_[CA][Delivery][Item Type] Place a Convenience order by adding multiple product(s) with [No substitution]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
#    And user add following products to cart via API when order type is "delivery", store is "32107", country is "US" and mobileNumber is "<mobileNumber>"
#      |productName|
#      |Chocolate|
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    And User search for "Chocolate" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 2 product from PLP
    #And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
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
    Then user verifies transaction details in DB for "OrderID"

   # And user close feedback popup
  #   And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001556   |


  @DIGIX-T1831  @CAItemType
  Scenario Outline: DIGIX-T1831_[CA][Pick-Up][Item Type] Place a Convenience Order with a Single [Equipment Dependent Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "32107"
    Then user clicks on "convenience" Category
    Then user select "Meals & Bites" subcategory
    And the user scroll to "Pizza" category
    And the user the add 1 product from PLP
    #And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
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
    Then user verifies transaction details in DB for "OrderID"

   # And user close feedback popup
  #   And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001554   |

  @DIGIX-T1832  @CAItemType
  Scenario Outline:DIGIX-T1832 [CA][Delivery][Item Type] Place a Convenience Order by adding the [Ignore Carry status Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Beverages" subcategory
    When the user taps on category "Coffee"
    And the user taps on specific product by name "Medium 16oz Exclusive Blend Coffee"
    And the user taps on add to cart on PDP
    And the user click on view cart button
    And verify user is on the cart page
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
      | mobileNumber |
      | 5550001557   |

  @DIGIX-T1842 @CAItemType
  Scenario Outline:DIGIX-T1842_[CA][Delivery][Item Type] Place a Convenience Order by adding Single item with [Flavor/sizes/modifiers]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Beverages" subcategory
    And the user scroll to "Coffee" category
    Then user swipe and go to product "Medium 16oz Exclusive Blend Coffee" from "Coffee"
    And the user selects modifier type "Sugar"
     ##And the quantity of modifier 2
    And the quantity of modifier 2 for selected modifier "Sugar"
    And the user taps on add to cart on PDP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      | Fee Name | Expected Value |
      | Tax      | greater_than_0 |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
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
    Then user verifies transaction details in DB for "OrderID"

   # And user close feedback popup
  #   And the user logs out from the app


    Examples:
      | mobileNumber |
      | 5550001047   |


  @DIGIX-T1844 @CAItemType
  Scenario Outline:DIGIX-T1844-[CA][Delivery][Item Type] Place a Convenience Order by adding the [Ignore Quantity status Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Beverages" subcategory
    When the user taps on category "Coffee"
    And the user taps on specific product by name "Medium 16oz Exclusive Blend Coffee"
    And the user taps on add to cart on PDP
    And the user click on view cart button
    And verify user is on the cart page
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
      |mobileNumber|
      | 5550001558 |

  @DIGIX-T1845 @CAItemType
  Scenario Outline: DIGIX-T1845_[CA][Pick-Up][Item Type] Place a Convenience Order by  adding Single [Cold Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "32107"
    Then user clicks on "convenience" Category
    Then user select "Beverages" subcategory
    When the user taps on category "Soft Drinks - Single Serve"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then following fees should be displayed
      |Fee Name|Expected Value|
      |Tax     |greater_than_0|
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

    When Order checkout is posted using checkoutInitiated api
    Then the response status should be 200
    And the response body should contain the expected checkout attributes

    When order is requested for picked up using OrderPickedUp api
    Then the response status should be 200
    And the response body should contain the expected OrderPickedUp attributes

    Then user verifies transaction details in DB for "OrderID"
   # And user close feedback popup
  #   And the user logs out from the app
#    And the user validates "Your order is picked up" text is present on the screen

    Examples:
      |mobileNumber|
      | 5550001555 |

