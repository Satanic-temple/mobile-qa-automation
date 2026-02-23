@Test
Feature: Order Placement

  @Scenario1 @Test
  Scenario Outline: Order placement- with Regular Products using Default card on the account
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    When the user taps on category "Best Sellers"
    And the user adds any "2" products in the cart
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
   And click on view order status and get "StoreID" and "OrderID"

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

    Examples:
      | TestDataFile   |
      | LoginData.json |

  @Scenario2
  Scenario Outline: Order with Search Products using Change card on the account
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And the user search for "Chips"
    And the user add product after viewing
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then User makes payment with "Change" card
    And click on view order status and get "StoreID" and "OrderID"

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

    Examples:
      | TestDataFile   |
      | LoginData.json |

  @Scenario3
  Scenario Outline: Order with Search Products using Change card on the account
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And the user search for "Monster 16Oz"
    And the user add product after viewing
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 3
    Then verify the discounted price
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user enters mobile number "9158363394" on checkout page
    When User makes payment with "New" card
    And click on view order status and get "StoreID" and "OrderID"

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

    Examples:
      | TestDataFile   |
      | LoginData.json |

  @Scenario4
  Scenario Outline: Order with Search Products using Change card on the account
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user make the "Visa" payment method default
    And the user search for "Monster 16Oz"
    And the user add product after viewing
    And the user taps on view cart button
    And verify user is on the cart page
#    And user update the product quantity to 3
#    Then verify the discounted price
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user enters mobile number "9158363394" on checkout page
    When User makes payment with "Default" card
    And click on view order status and get "StoreID" and "OrderID"

    Examples:
      | TestDataFile   |
      | LoginData.json |


  @Scenario5
  Scenario Outline: Order placement- with Regular Products using Default card on the account
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    When the user scroll to "Sweet Treats" category
    And the user adds any 4 products in the cart from HOME > "Sweet Treats"
    #When the user taps on category "Best Sellers"
    #And the user the add 4 product from PLP
    #And the user go to product "7-Select Iced Honey Bun 6oz"
    #And the user go to product 1
    #And the user go back to previous page


    Examples:
      | TestDataFile   |
      | LoginData.json |
      
      
 @Scenario5
    Scenario Outline: Reorder products from Order History screen
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user reorder products from order history
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "StoreID" and "OrderID"
 
    Examples:
      | TestDataFile   |
      | LoginData.json |     
      
      
  @Scenario6
  Scenario Outline: Order with Keyword Search Products by PDP
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And the user search for "Chips"
    And the user add product after viewing
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then User makes payment with "Default" card
    And click on view order status and get "StoreID" and "OrderID"    
    
   Examples:
      | TestDataFile   |
      | LoginData.json | 
      
      
 @Scenario7
  Scenario Outline:  Order with Keyword Search Products by Product List page
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And User search for "Chips" by using search type "Recent"
    And User add product from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then User makes payment with "Default" card
    And click on view order status and get "StoreID" and "OrderID"    
    
   Examples:
      | TestDataFile   |
      | LoginData.json |  
      
  @Scenario8
  Scenario Outline:  Order Products from offers page
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And User adds products from offers page
    And User add product from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then User makes payment with "Default" card
    And click on view order status and get "StoreID" and "OrderID"    
    
   Examples:
      | TestDataFile   |
      | LoginData.json |  
      
  @Scenario9
  Scenario Outline:  Order Products from Cart page
    Given The app is launched using testData <TestDataFile>
    Then verify user is on the home page
    And User adds products from cart page
   # And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And User go the cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then User makes payment with "Default" card
    And click on view order status and get "StoreID" and "OrderID"    
    
   Examples:
      | TestDataFile   |
      | LoginData.json |
 #   And validate the order info in Order collection in DB for "OrderID" with below details
#      |itemName                         | itemNumber   |OrderStatus|substitution_eligible|product_oos_option|  substituted|
#      |7-Select Fruit Punch Juice 23.9oz | 241173-0-1  |Submitted  |true                 |REPLACE           |   false     |


  @deliveryaddress
  Scenario Outline: Set Delivery test
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "33006"
    Examples:
      | mobileNumber   |
     |                |

  @ScenarioPromo
  Scenario Outline: promo validations
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the pickup store "33006"
    And User search for "Chips" by using search type "Keyword"
    And the user the add 1 product from PLP
    Then the following promotions should be validated
      |PromotionType        |Page| Promo Code| Expected Discount|ProductName|
      |BOGO                 |cart|           |                  |           |
      |Buy x Get Y          |cart|           |                  |           |
      |promo Code Discount  |cart|  Save50   |                  |           |
      |Fixed$               | cart|          |3                 |     ,     |

    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "StoreID" and "OrderID"
    Examples:
      | mobileNumber   |
      |  7324866713    |

  @BXGY
  Scenario Outline:  BXGY Test
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the delivery address "39216"
    And User search for "Coke Classic 2L" by using search type "Keyword"
    And the user go to product "Coke Classic 2L"
    And the user add product to cart
    And the user taps on view cart button
    And the user taps on add items on cart page
    And User search for "Sprite 2L" by using search type "Keyword"
    Then user check if promo label "Buy Coke get Sprite" present for "Sprite 2L" product
    And the user go to product "Sprite 2L"
    And the user add product to cart
    And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    Then the following promotions should be validated
      |PromotionType|Page|PromoCode|ExpectedDiscount|ProductName|Label|
      |Buy X Get Y|cart|  |  |Sprite 2L|Buy Coke get Sprite|
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated
      |PromotionType|Page|PromoCode|ExpectedDiscount|ProductName|Label|
      |Buy X Get Y|checkout|           |                  |Sprite 2L|Buy Coke get Sprite|
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated
      |PromotionType|Page|PromoCode|ExpectedDiscount|ProductName|Label|
      |Buy X Get Y|order details|           |       |Sprite 2L|Buy Coke get Sprite|
    And the user go back from Order Details

    Examples:
      | mobileNumber   |
      | 5550008045     |


  @parallel @DIGIX-T1111
  Scenario:  Dynamic Test Data1-Login
    Given The app is launched
    And the user deletes the existing cart
    When the user taps on SignInOrRegister
    Given the user logs in the app
    And verify user is on the home page
    Then user select the pickup store
    And User search for product and add it to cart
    And the user taps on view cart button
    Then the user validates "Continue to Checkout" text is present on the screen


  @parallel @DIGIX-T1112
  Scenario Outline:  Dynamic Test Data2-Registration
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Examples:
      | firstName | lastName | zipCode  | country |
      | Ikea      | Towner   | 30297    | US      |

 #   And validate the order info in Order collection in DB for "OrderID" with below details
#      |itemName                         | itemNumber   |OrderStatus|substitution_eligible|product_oos_option|  substituted|
#      |7-Select Fruit Punch Juice 23.9oz | 241173-0-1  |Submitted  |true                 |REPLACE           |   false     |

  @parallel @DIGIX-T1113
  Scenario Outline:  Dynamic Test Data2-SPW Registration
    Given The app is launched
    And the user deletes the existing account for speedway
    And the user taps on SignInOrRegister
    Then user register the new user for speed way "<firstName>", "<lastName>", "<country>"
    Examples:
     | firstName | lastName | country |
      | Adriene   | Renner   | US      |


  @DIGIX-T1806 @canada24apr
  Scenario Outline:DIGIX-T1806_[CA][Delivery][Product Discovery] Place a Convenience order by adding the single product from [Core Category]
#    Given The app is launched
#    And the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app using "<mobileNumber>"
#    And verify user is on the home page
#    Then user select the delivery address "33036"
    Then user clicks on "convenience" Category
    Then user select "Grocery" subcategory
    When the user taps on category "Frozen Food"
    And the user the add 1 product from PLP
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

    And user close feedback popup

    And the user logs out from the app


    Examples:
      |mobileNumber|
      | 5550001007 |

  @addToCartDelivery @DIGIX-T8883
  Scenario Outline:  Add to cart functionality-delivery
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "delivery", store is "<store>", country is "<country>" and mobileNumber is "<mobileNumber>"
      |productName|
    |Small Slurpee Cherry 12oz|
    |Small Slurpee Pina Colada 12oz|
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the delivery address "39216"
    Then the user navigates to cart page

    Examples:
      |mobileNumber|store|country|
      | 5550001231 |39216|US     |

  @addToCartPickup @DIGIX-T8884
  Scenario Outline:  Add to cart functionality-pickup
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "pickup", store is "<store>", country is "<country>" and mobileNumber is "<mobileNumber>"
      |productName|
      |Gatorade Cool Blue 28oz|
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the pickup store "<store>"
    Then the user navigates to cart page

    Examples:
      |mobileNumber|store|country|
      | 5550001361 |39216|US     |


  @DIGIX-T1449 @Modular
  Scenario Outline: DIGIX-T1449_[US][Pickup][Product Discovery] Place a Convenience order by adding the single product from [Core Category - Fresh Food]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
#    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user adds any 1 products in the cart from HOME > "Fresh Bakery"

#    Then user adds 1 products from the subcategory
#    And the user taps on view cart button
#    And verify user is on the cart page
#    And user taps on continue to checkout button
#    And verify Last chance before checkout screen
#    And user is navigated to checkout screen
#    When User makes payment with "Default" card
#    And click on view order status and get "OrderID"

    When the user places the order using "Default" card
    When Get OrderLookUp api is requested with order id "OrderID"

    Examples:
      |mobileNumber|
      | 5550005790 |

  @DIGIX-Tmodularized
  Scenario Outline: Login
    Given the user logs in with "<mobileNumber>"

    Examples:
      |mobileNumber|
      |  |

  @DIGIX-Tmodularized2
  Scenario Outline: Login and add product
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Quarter Pound Big Bite|
    Examples:
      | mobileNumber|
      | |

  @DIGIX-Tmodularized3

  Scenario Outline: Delivery
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Quarter Pound Big Bite|
    Then user select the delivery address "38463"
    When the user places the order using "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    When the order is processed using Skipkart and response code should be 200

    And user clicks on "Home" screen banner
    And user clicks on banner



    Examples:
      | mobileNumber|
      | |

  @DIGIX-T1449 @Modular
  Scenario Outline: DIGIX-T1449_[US][Pickup][Product Discovery] Place a Convenience order by adding the single product from [Core Category - Fresh Food]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user adds any 1 products in the cart from HOME > "Fresh Bakery"
    When the user places the order using "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And the user logs out

    Examples:
      | mobileNumber |
      | 5550001057   |

  @DIGIX-T1507 @Modular
  Scenario Outline: DIGIX-T1507_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Home page Merch Enabled Category - Best Sellers]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    When the user places the order using "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And the user logs out

    Examples:
      |mobileNumber|
      | 5550002795 |

  @DIGIX-T1532
  Scenario Outline: DIGIX-T1532_Registered User Placing a Convenience pickup order by  adding Single product(s) from the Product list page of Dynamic Category Best Sellers
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "33006"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    When the user places the order using "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And the user logs out

    Examples:
      |mobileNumber|
      | 5550000510 |

  @DIGIX-T9999
  Scenario Outline: DIGIX-T1532_Registered User Placing a Convenience pickup order by  adding Single product(s) from the Product list page of Dynamic Category Best Sellers
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then user launches speedway app
    Then the user logs in the speedway app using "<mobileNumber>"
    Examples:
      |mobileNumber|
      | 5550000510 |


    @DIGIX-T8888
    Scenario: Remove Thread sleep
      Given the user logs in the app
      Given the user logs in with "<mobileNumber>"
      Given the user logs in with "5550003842"Given the user logs in with "<mobileNumber>" and add product when order type is "delivery/pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
        | productName |
        |             |
      And the user taps on view cart button
