@GatekeeperSuite

Feature: Gatekeeper Suite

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

  @DIGIX-T2010
  Scenario Outline: DIGIX-T2010_[US][Registration] Registration flow after using the app as a guest from [Mega menu >Account Details]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    Then user close location popup
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    And user go to account details section
    When the user taps on SignInOrRegister from guest user
#    When the Guest user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "39216"
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<zipCode>"

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode |
      | 5550001445   | 1445@testmail.com | Amberly   | Abshire  | US      | 30297   |

  @DIGIX-T1890
  Scenario Outline: DIGIX-T1890_[CA][Registration] Verify that a new [user can register on the 7N App using New Valid Phone Number
    Given The app is launched
    Then user close location popup
    And user clicks on privacy policy link
    And validates privacy policy section for US and CA
    And user clicks on back button on privacy policy and terms of use screen
    And the user clicks on terms of use link
    And validates terms and conditions links for US and CA
    And user clicks on back button on privacy policy and terms of use screen
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then user close location popup
    Then user select the delivery address "32107"
    And the user clicks on User profile
    And user clicks on account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<zipCode>"
    And the user clicks on back button on account details page
    And user logs out from profile screen

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode |
      | 5550001144   | 1144@testmail.com | Tyson     | Robel    | Canada  | V1B 2V9 |

  @DIGIX-T2011
  Scenario Outline:  DIGIX-T2011_[CA][Registration] Registration flow after using the app as a guest from [Mega menu >Account Details]
    Given The app is launched
    Then user close location popup
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    And user go to account details section
    When the user taps on SignInOrRegister from guest user
#    When the Guest user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "32107"
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<zipCode>"

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode |
      | 5550001453   | 1453@testmail.com | Amberly   | Abshire  | Canada  | V1B 2V9 |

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

  @DIGIX-T1467 @ParallelTesting @prodnewbuild
  Scenario Outline: DIGIX-T1467_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Core Category > Product Detail Page]
    Given the user logs in the app
    Then  user select the pickup store "38463"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user add 1 product from PDP convenience category page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009664 |

  @DIGIX-T1480 @ParallelTesting
  Scenario Outline: DIGIX-T1480_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product from [Core sub Category_1 > Product List Page]
    Given the user logs in the app
    Then  user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000767 |

  @DIGIX-T1543 @ParalleTesting
  Scenario Outline:DIGIX-T1543_[US][Pickup][Product Discovery] Place a Convenience order by  adding Single product(s) from [Upsell page]
    Given the user logs in the app
#    And user change the pickup address to "26369"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then user add 1 product on  upsell screen
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006326 |

  @DIGIX-T1547
  Scenario: DIGIX-T1547_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Search Results by Keyword Search]
    Given the user logs in the app
    And user select the pickup store "26369"
    And User search for "Drinks" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

  @DIGIX-T1551 @ParallelTesting
  Scenario: DIGIX-T1551_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Recent Search Results]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Chips" by using search type "Recent"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

  @DIGIX-T1553 @ParallelTesting
  Scenario: DIGIX-T1553_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Popular Search Results]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Chips" by using search type "Popular"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

    #This test case is applicable only for 7Now Application
  @DIGIX-T1556
  Scenario: DIGIX-T1556_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from the [Global Footer > Offers Tab > Deals]
    Given the user logs in the app
    Then user select the pickup store "41940"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

  @DIGIX-T1560
  Scenario: DIGIX-T1560_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from the [Global Footer - Carts Tab -> Shop Now]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Chips" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user waits for "5" seconds
    And User go the cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

  @DIGIX-T1578
  Scenario Outline: DIGIX-T1578_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Best Sellers > Product Details page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    When the user taps on category "Best Sellers"
    And the user the adds products 1 from PDP page
  #  And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004687 |

  @DIGIX-T1709
  Scenario Outline:DIGIX-T1709_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from the [Order Details (Reorder)]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    And user is navigated to user profile screen
    And user reorder products from order history
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550007335 |

    ##Order Placement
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

  @DIGIX-T2016
  Scenario Outline:DIGIX-T2016_[CA][Pickup][Order Status & Order Details] Validate the order status page [Order Placed]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName           |
      | Cadbury Mini Eggs 38g |
    Then user select the pickup store "32107"
#    And the user verifies that 1 product added on View Cart button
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
    Then user click on "Get Directions"
    Then user is redirected to maps

    Examples:
      | mobileNumber   |
      | 5550001283     |

  @DIGIX-T1903
  Scenario Outline: DIGIX-1903_[US][Pickup][Order Placement/Cart] Validate Cart Screen when user click on [+Add Items]
    Given the user logs in with "<mobileNumber>"
    Then  user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    And User search for "Chips" by using search type "Keyword"
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user navigates to cart screen
    Then user checks the item subtotal and tax
    And the user taps on add items button on cart page
    And the user scroll down till "Gold Pass Exclusive Deals" reached
    And the user adds any 1 products in the cart from HOME > "Gold Pass Exclusive Deals"
    And the user taps on view cart button
    And the user scroll down
    Then user verifies the increase in item subtotal and tax
    And user click on close cart screen button
    And click on back button from SRP (ios only)
    Then User verifies Seven-Eleven landing screen is displayed.
    And the user click on view cart button
    Then verify user is on cart page

    Examples:
      | mobileNumber |
      | 5550001063 |

  @DIGIX-T1907 @re17i
  Scenario Outline: DIGIX_T1907_[US][Delivery][Order Placement/Cart] Validate Substitutions Screen [Manage Substitutions]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName             |
      | Mtn Dew Baja Blast 20oz |
      | Coca Cola Original 20oz |
      | Sprite 20oz             |
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    Then user clicks on Manage Substitutions link
    And user selects the don't substitute any items option
    And user validate substitution screen
    Then user clicks on Manage Substitutions link
    And user deselects the don't substitute any items option
    And user remove a product from substitution list and verify in cart and substitution page

    Examples:
      | mobileNumber |
      | 5550001065  |

  @DIGIX-T1946
  Scenario Outline: DIGIX-T1946_7Now Registered User 'Cart' functionality validation when items qty updated in 7Now appear in 7-Eleven App when logged in with the same account and vice versa
    Given user launches sevenNow app
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the delivery address "38463"
    And the user search for "Chips"
    And the user waits for "2" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for Cart screen
    And the user closes the cart
    And user click on cancel in search bar
    And the user logs out from the app
    And user kills app
    And user launches sevenEleven app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And the user taps on view cart button
    And user validate details for Cart screen
    And user compares product name on cart screen
    Then the user Click on Delete icon and delete the few items
    And the user waits for "3" seconds
    And the user search for "Tea"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for Cart screen
    And the user closes the cart
    And user click on cancel in search bar
    And user click on home page
    And the user logs out from the app
    And user kills app
    Given user launches sevenNow app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    And the user taps on view cart button
    And user validate details for Cart screen
    And user compares product name on cart screen
    Then the user Click on Delete icon and delete the few items
    And verify user is on the home page
    And the user search for "Tea"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for Cart screen
    And user click on close cart screen button
    And user click on back button on convenience category screen
    And user click on cancel in search bar
    And user click on home page
    And the user logs out from the app
    And user kills app
    And user launches sevenEleven app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And the user taps on view cart button
    And user validate details for Cart screen
    And user compares product name on cart screen
    Then the user Click on Delete icon and delete the few items
    And the user search for "Chips"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for Cart screen
    And the user closes the cart
    And user click on cancel in search bar
    And user click on home page
    And the user logs out from the app
    And user kills app

    Examples:

      |mobileNumber|
      |5550001091|

  @DIGIX-T2084
  Scenario Outline:DIGIX-T2084_[US][Pickup][Order Placement/Checkout] Verify the [Elements in the Checkout page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<StoreID>"
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And verify pickup elements on checkout screen are visible for section "pickup time"
    And verify pickup elements on checkout screen are visible for section "pickup store" with "<StoreID>"
    And verify pickup elements on checkout screen are visible for section "your contact number" with "<mobileNumber>"
    And verify pickup elements on checkout screen are visible for section "update contact number" with "<updatedMobileNumber>"
    And verify pickup elements on checkout screen are visible for section "cart summary"
    And verify pickup elements on checkout screen are visible for section "item subtotal"
    And verify pickup elements on checkout screen are visible for section "taxes and fees"
    And verify pickup elements on checkout screen are visible for section "total"
    And verify pickup elements on checkout screen are visible for section "pay button"
    And verify delivery elements are not visible on checkout screen for pickup

    Examples:
      | mobileNumber | StoreID | updatedMobileNumber |
      | 5550001391   | 41940   | 5550001605          |

  @DIGIX-T1938
  Scenario Outline: DIGIX-T1938_[US][Delivery][Order Placement/Checkout] Verify the [Elements in the Checkout page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates checkout screen for "<mobileNumber>","delivery","<storeId>"
    Then user click on back arrow
    And the user closes the cart
    Then the user taps on back button for category "Best Sellers" in PLP page if exists

    Examples:
      | mobileNumber | storeId |
      | 5550001322   | 39216   |

  @DIGIX-T2089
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

    ## Fulfillment
  @DIGIX-T2150
  Scenario Outline: DIGIX-T2150_[CA][Delivery][Fulfillment]Validate the order details reflects the partial substitution and removal when[Store do partial fulfil-some Removal-some substitution]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName                     |
      | Aero Milk 63g                   |
      | Aero Milk 63g                   |
      | Powerade 946ml -ION4 Mixd Berry |
      | Diet Pepsi 2L                   |
      | Dairyland 1% Chocolate Milk 1L  |
      | Coca-Cola Slurpee - Medium      |
      | Milk2Go - Chocolate             |

    Then user select the delivery address "<storeId>"
#    And User search for "<product1>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 2 "<product1>" products from product detail page
#    And the user waits for "1" seconds
#
#    And User search for "<product2>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "<product2>" products from product list page
#    And the user waits for "1" seconds
#
#    And User search for "<product3>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "<product3>" products from product list page
#    And the user waits for "1" seconds
#
#    And User search for "<product4>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 2 "<product4>" products from product detail page
#    And the user waits for "1" seconds
#
#    And User search for "<product5>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "<product5>" products from product list page
#    And the user waits for "1" seconds
#
#    And User search for "<product6>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "<product6>" products from product list page
#    And the user waits for "1" seconds
#
#    And user verifies that 8 product added on View Cart button
#    And the user taps on view cart button
#    And verify user is on the cart page
    And the user navigates to cart screen
#    And user increase the product quantity for "<product1>" by 2 by using product name
    And the user scroll to visible text "<product6>"
    And user increase the product quantity for "<product4>" by 2 by using product name
    And the user waits for "5" seconds
    And the user scroll up
    And user waits explicitly 5 seconds max for element "Manage substitutions" to appear
    And the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Remove from order" dropdown option for product "<product2>" in Choose your substitutions page
#    And the user scroll to text "<product3>"
    And the user scroll to visible text "<product3>"
    And the user click on replace with a similar item button and select sub2 for "<product3>"
#    And the user scroll to text "<product4>"
    And the user scroll to visible text "<product4>"
    And the user click on replace with a similar item button and select sub2 for "<product4>"
#    And the user scroll to text "<product5>"
    And the user scroll to visible text "<product5>"
    When the user selects "Replace with a similar item" dropdown option for product "<product5>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And the user scroll down
    And the user scroll down
    And user waits explicitly 5 seconds max for element "Continue to Checkout" to appear
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
#      | items[4].quantity_status[0] | pending   |
#      | items[4].quantity_status[1] | pending   |
#      | items[1].quantity_status[0] | pending   |
#      | items[1].quantity_status[0] | pending   |
#      | items[3].quantity_status[0] | pending   |
      | order_status                | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | order_status | in_progress |

    When store do partial fulfil-some Removal-some substitution
    Then the response status should be 200
    ###And the response body should contain the expected Order_Cancelled_Status attributes

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status | complete |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    #And user close feedback screen
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    ##And user verifies order details with substituted items
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1      | product2                        | product3      | product4                       | product5                   | product6            |
      | 5550001466   | 32107   | Aero Milk 63g | Powerade 946ml -ION4 Mixd Berry | Diet Pepsi 2L | Dairyland 1% Chocolate Milk 1L | Coca-Cola Slurpee - Medium | Milk2Go - Chocolate |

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

  @DIGIX-T2118
  Scenario Outline: DIGIX-T2118_[US][Delivery][Fulfillment]Validate the order details reflects the partial substitution when[Store Fulfil some quantities with original item and rest with sub1]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName         |
      | Twix Caramel 1.79oz |

    Then user select the delivery address "<storeId>"
#    And User search for "Snickers Bar 1.86oz" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "Snickers Bar 1.86oz" products from product detail page
#    And the user waits for "1" seconds
#    And the user taps on view cart button
#    And verify user is on the cart page
    And the user navigates to cart screen
    And user update the product quantity to 3
    And the user waits for "2" seconds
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
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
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
      | items[0].quantity_status[0]    | pending   |
      | items[0].quantity_status[1]    | pending   |
      | items[0].quantity_status[2]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].quantity_status[1]    | pending     |
      | items[0].quantity_status[2]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When one item is replaced with substituted item and order is bulk fulfilled using fulfil api
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete    |
      | items[1].quantity_status[0] | complete    |
      | items[1].quantity_status[1] | complete    |
      | items[1].quantity_status[2] | substituted |
      | items[0].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | order_status                | ready       |

    When the order is processed using Skipkart and response code should be 200

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | order_status | delivered |

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    #And user close feedback screen
    And user verifies order status "delivered|complete|completed" in order details
   ## And validate order status "Out for Delivery" and "Out of Stock" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1            |
      | 5550008045   | 26369   | Twix Caramel 1.79oz |

  @DIGIX-T2071
  Scenario Outline: DIGIX-T2071_[US][Delivery][Fulfillment]Validate the order details reflects the cancellation when[customer choice is 'Remove from order' and Store removes the only item in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                       |
      | Skittles Gummies Wild Berry 5.8oz |
    And user select the delivery address "<storeId>"
#    And User search for "<product>" by using search type "Keyword"
#    And the user waits for "2" seconds
#    And the user add 1 "<product>" products from product list page
#    And the user waits for "1" seconds
#    And the user taps on view cart button
#    And verify user is on the cart page
    And the user navigates to cart screen
    Then the user click on manage substitutions link
    When the user selects "Remove from order" dropdown option for product "<product>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | order_status                | submitted |

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | REMOVE      |
      | order_status                | in_progress |

    When Order_Cancel_Status api is updated with order id for single item
    Then the response status should be 200
    And the user waits for "5" seconds
    ###And user verifies cancelled status in order status
    Then the user validates "7-Eleven has canceled your order. A refund has been issued." text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "Canceled" in order details
    ##And the user validates "A refund has been issued to your original payment method" text or content is present on the screen
    ##And user verifies order status "Canceled" and "Out of Stock" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                           |
      | 5550001232   | 38463   | Skittles Gummies Wild Berry 5.8oz |

    ##ItemType
  @DIGIX-T1591
  Scenario Outline: DIGIX-T1591_[US][Delivery][Item Type] Place a Convenience order to validate a Single [Non-Taxable Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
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

  @DIGIX-T1575
  Scenario Outline: DIGIX-T1575_[US][Delivery][Item Type] Place a Convenience order to validate a Single [Taxable Item]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    Then user swipe and add 1 "Large Pizza - Cheese" product from "Pizza"
    #And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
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

  @DIGIX-T1646
  Scenario Outline:DIGIX-T1646 [US][Delivery][Item Type] Place a Convenience Order to validate the Single [Item with multiple flavors/sizes & modifiers]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Coffee"
    And the user taps on specific product by name "Extra Large Coffee - House Blend 24oz"
    And user selected a size "<size>" "<flavor>" flavor
    And the user selects creamer type "Half & Half Creamers"
    And the quantity of creamers 2
    And the user selects sweetner type "White Packets (Sugar)"
    And the quantity of sweetner 2
    And the user taps on add to cart on PDP
    And the user taps on view cart button
    And verify user is on the cart page
    And validate updated product name "<productname>" "<size>" "<flavor>"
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
      | mobileNumber |  | size |  | flavor      | productname                           |
      | 5550007285   |  | 24oz |  | House Blend | Extra Large Coffee - House Blend 24oz |

  @DIGIX-T1649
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
    When the user taps on category "Coffee"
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

    ##Subscription
  @DIGIX-T2238_ @TestRun2238
  Scenario Outline: DIGIX-T2238_[USA][Delivery]?[GoldPass Subscription]Validate Student GP subscription from Cart Menu [New Student Monthly Subscription]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    Then user validates the gold pass saving banner
    When user click on subscribe now button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    And verify "40%" offer for students message
    When user click on verify with id me
    And check your connection is not private shows up in browser
    Then verify user navigates to sign in to id me page
    And close cookie consent banner if displayed
    And the user sign in to id me using "<IdMeEmail>" "<IdMePassword>"
    And check your connection is not private shows up in browser
    And verify id me verification complete header success screen
    And user click on back button in community discounts screen if displayed
    Then verify user navigates to gold pass subscription screen
    And verify student discount applied "40%" off banner for "Monthly"
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!) |
      | Subscription Status | Trial                     |
      | Payment Amount      | $5.95(plus tax)           |
      | Next Payment Due    |                           |
    And verify gold pass "Student" "Monthly" subscription details in payment history
    When user click on back button in "Payment History" screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen
    And user navigates to transaction or order history based on community discounts screen display
    Then verify gold pass subscription details in transaction or order history
    When user click on right arrow beside zero in transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete                       |
      | Type               | Gold Pass Subscription         |
      | Date               |                                |
      |Transaction #       |                                |
      | Subscription Type  | Daily Student (internal) Trial |
      | Subscription Price | $0.00                          |
      | Taxes              | $0.00                          |
      | Total              | $0.00                          |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | IdMeEmail | IdMePassword |
      | 5550001690   | 1690@testmail.com | Teressa   | Ziemann  | 44122   | US      | partner+7-eleven-test-mil-240502-d571d0@id.me | GGmAb6wwy7g! |

  @DIGIX-T2239_  @AppSwitchTest
  Scenario Outline: DIGIX-T2239_[USA][Delivery][GoldPass Subscription]Validate standard user GP subscription from Fuel Tab [New Standard Monthly Subscription]
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    When user taps on fuel icon in footer or taps on "Subscribe" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!) |
      | Subscription Status | Trial             |
      | Payment Amount      | $9.95(plus tax)   |
      | Next Payment Due    |                   |
    And verify gold pass "Standard" "Monthly" subscription details in payment history
    When user click on back button in "Payment History" screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen
    And user navigates to transaction or order history based on app switch for entry point "Fuel"
    Then verify gold pass subscription details in transaction or order history
    When user click on right arrow beside zero in transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete               |
      | Type               | Gold Pass Subscription |
      | Date               |                        |
      |Transaction #       |                        |
      | Subscription Type  | Daily (internal) Trial |
      | Subscription Price | $0.00                  |
      | Taxes              | $0.00                  |
      | Total              | $0.00                  |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country |
      | 5550001686   | 1686@testmail.com | Megan     | Wolf     | 94133   | US      |

  @DIGIX-T2249_  @TestRun2249
  Scenario Outline: DIGIX-T2249_[USA][Delivery]?[GoldPass Subscription]Validate Student GP subscription from Cart Menu [New Student Yearly Subscription]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    Then user validates the gold pass saving banner
    When user click on subscribe now button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    And verify "40%" offer for students message
    When user click on verify with id me
    And check your connection is not private shows up in browser
    Then verify user navigates to sign in to id me page
    And close cookie consent banner if displayed
    And the user sign in to id me using "<IdMeEmail>" "<IdMePassword>"
    And check your connection is not private shows up in browser
    And verify id me verification complete header success screen
    And user click on back button in community discounts screen if displayed
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    And verify student discount applied "40%" off banner for "Yearly"
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Yearly Student    |
      | Subscription Status | Trial             |
      | Payment Amount      | $55.00(plus tax)  |
      | Next Payment Due    |                   |
    And verify gold pass "Student" "Yearly" subscription details in payment history
    When user click on back button in "Payment History" screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen
    And user navigates to transaction or order history based on community discounts screen display
    Then verify gold pass subscription details in transaction or order history
    When user click on right arrow beside zero in transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete                        |
      | Type               | Gold Pass Subscription          |
      | Date               |                                 |
      |Transaction #       |                                 |
      | Subscription Type  | Daily Student (internal) Trial  |
      | Subscription Price | $0.00                           |
      | Taxes              | $0.00                           |
      | Total              | $0.00                           |


    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | IdMeEmail | IdMePassword |
      | 5550001694   | 1694@testmail.com | Ingeborg  | Funk     | 07306   | US      | partner+7-eleven-test-mil-240502-d571d0@id.me | GGmAb6wwy7g! |

  @DIGIX-T2278_  @TestRun2278
  Scenario Outline: DIGIX-T2278_[US][Delivery][GoldPass Subscription]Validate Billed Standard user GP subscription [Cancel Subscription][Yearly]
   #Registration - Backup steps to have the GP registered user(Standard-Yearly) with active status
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
#Cancel steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Yearly     |
      | Subscription Status | Canceled   |
      | Payment Amount      |            |
      | Next Payment Due    |            |

    Examples:
      | mobileNumber | email             | firstName | lastName  | zipCode | country | InitialLoginMobileNumber |
      | 5550001695   | 1695@testmail.com | Milford   | Powlowski | 07306   | US      | 5550001685               |

  @DIGIX-T2280_ @TestRun2280
  Scenario Outline: DIGIX-T2280_[US][Delivery][GoldPass Subscription]Validate Billed student GP subscription [Cancel Subscription][Monthly]
#   Registration - Backup steps to have the GP registered user(Student-Monthly) with active status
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
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    And verify "40%" offer for students message
    When user click on verify with id me
    And check your connection is not private shows up in browser
    Then verify user navigates to sign in to id me page
    And close cookie consent banner if displayed
    And the user sign in to id me using "<IdMeEmail>" "<IdMePassword>"
    And check your connection is not private shows up in browser
    And verify id me verification complete header success screen
    And user click on back button in community discounts screen if displayed
    Then verify user navigates to gold pass subscription screen
    And verify student discount applied "40%" off banner for "Monthly"
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!)  |
      | Subscription Status | Active                     |
      | Payment Amount      | $5.95(plus tax)            |
      | Next Payment Due    |                            |
# Cancel steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!)  |
      | Subscription Status | Canceled                   |
      | Payment Amount      |                            |
      | Next Payment Due    |                            |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | IdMeEmail                                      | IdMePassword  | InitialLoginMobileNumber |
      | 5550001696   | 1696@testmail.com | Ashely    | Flatley  | 44122   | US      | partner+7-eleven-test-mil-240502-d571d0@id.me  |  GGmAb6wwy7g! | 5550001685               |

  @DIGIX-T2291_ @TestRun2291
  Scenario Outline: DIGIX-T2291_[US][Delivery][GoldPass Subscription]Validate Billed Standard user GP subscription -[cancelling state][Reactivation][Monthly]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page

#     Cancel steps - Backup to have the 'Reactive' status for each run of current reactivation test case
    When the user navigate to user profile from home page
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Active             |
      | Payment Amount      | $9.95(plus tax)    |
      | Next Payment Due    |                    |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Canceled           |
      | Payment Amount      |                    |
      | Next Payment Due    |                    |

#    Reactivate steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on reactivate button in user profile
    Then verify user navigates to gold pass subscription screen
    And the user taps on reactivate button in benefits screen
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Active             |
      | Payment Amount      | $9.95(plus tax)    |
      | Next Payment Due    |                    |

    Examples:
      | mobileNumber |
      | 5550001698   |

  @DIGIX-T2458_ @TestRun2458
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

  @DIGIX-T2459_  @AppSwitchTest
  Scenario Outline: DIGIX-T2459_[USA][Delivery][GoldPass Subscription]Validate standard user GP subscription from Fuel Tab [New Standard Monthly Subscription with out trial]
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
    When user taps on fuel icon in footer or taps on "Subscribe" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!) |
      | Subscription Status | Active            |
      | Payment Amount      | $9.95(plus tax)   |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550001687   | 1687@testmail.com | Roselee   | Gleason  | 94133   | US      | 5550001685               |

  @DIGIX-T2460_ @TestRun2460
  Scenario Outline: DIGIX-T2460_[USA][Delivery][GoldPass Subscription]Validate Student GP subscription from Cart Menu [New Student Yearly Subscription with out trial pass]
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
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    Then user validates the gold pass saving banner
    When user click on subscribe now button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    And verify "40%" offer for students message
    When user click on verify with id me
    And check your connection is not private shows up in browser
    Then verify user navigates to sign in to id me page
    And close cookie consent banner if displayed
    And the user sign in to id me using "<IdMeEmail>" "<IdMePassword>"
    And check your connection is not private shows up in browser
    And verify id me verification complete header success screen
    And user click on back button in community discounts screen if displayed
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    And verify student discount applied "40%" off banner for "Yearly"
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student     |
      | Subscription Status | Active             |
      | Payment Amount      | $55.00(plus tax)   |
      | Next Payment Due    |                    |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country |IdMeEmail | IdMePassword | InitialLoginMobileNumber |
      | 5550001693   | 1693@testmail.com | Bev       | Price    | 94133   | US      | partner+7-eleven-test-mil-240502-d571d0@id.me | GGmAb6wwy7g! | 5550001685 |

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

  @DIGIX-T1852  @11AugRun2 @amruta
  Scenario Outline: DIGIX-T1852_[US][Pickup][Promotions] User is able to get the Basket level $Amount Off discount with a valid Promo Code
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Old Trapper Hot & Spicy Beef Jerky 4oz           |
    Then user select the pickup store "39216"
    Then the user navigates to cart screen
    And user validate details for Cart screen
    And user enter Promo Code "BASKETOFF"
    Then the user validates "This Promo code cannot be applied." text is displayed
    Then user click on back button
    And user update the product quantity to 4
    And user enter Promo Code "BASKETOFF"
    Then the user validates "BASKETOFF" is applied
    Then the following promotions should be validated
      | PromotionType              | Page | PromoCode         | ExpectedDiscount | ProductName                        | Label   | Quantity | CartThresholdAmount |
      |basket discounts_$off        | cart | BASKETOFF         |  7.50            |Old Trapper Hot & Spicy Beef Jerky 4oz   |         |         |   40               |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType            | Page     | PromoCode | ExpectedDiscount | ProductName                         | Label | Quantity | CartThresholdAmount |OrderType|
      | basket discounts_$off     | checkout |  BASKETOFF   | 7.50           | Old Trapper Hot & Spicy Beef Jerky 4oz  |       |         | 40                  |pickup   |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType            | Page          | PromoCode | ExpectedDiscount | ProductName                           | Label | Quantity | CartThresholdAmount | OrderStatus  |OrderType|
      | basket discounts_$off     | order details | BASKETOFF  |  7.50           |  Old Trapper Hot & Spicy Beef Jerky 4oz    |       |         |  40                 | Order Placed |pickup   |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType           | Page          | PromoCode | ExpectedDiscount | ProductName                          | Label | Quantity | CartThresholdAmount | OrderStatus |OrderType|
      | basket discounts_$off    | order details | BASKETOFF  | 7.50            | Old Trapper Hot & Spicy Beef Jerky 4oz     |       |           |  40                | Complete   |pickup   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

    Examples:
      |mobileNumber|
      | 5550001042 |

  @DIGIX-T1855  @11AugRun2 @amruta
  Scenario:DIGIX-T1855_[US][Pickup][Promotions] User is able to get the $Off Amount per each item while ordering an Item with a valid [Product Discounts_ $ Off - Each Item]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the pickup store
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page |
      | $Off_Each     | cart |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | OrderType |
      | $Off_Each     | checkout | pickup    |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page           | OrderType | Order Status |
      | $Off_Each     | order details  | pickup    | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page      | OrderType | Order Status |
      | $Off_Each     | order details  | pickup    | Complete     |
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

  @DIGIX-T2195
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

    ##Bundle
  @DIGIX-T2318 @BundleRegression16Oct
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

  @DIGIX-T2260
  Scenario Outline: DIGIX-T2260_[US][Delivery][Bundle/Active Carts] Bundle order by [adding convenience store items to a cart containing restaurant items]
    Given the user logs in with "<mobileNumber>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on Add Items Now to bundle the order
    Then user select "Fresh Food" subcategory
    When the user taps on category "Breakfast"
    And the user the add 1 product from PLP of seven eleven after restaurant for bundle
    And the user go back to previous page
    And the user taps on view cart button
    And the user waits for "5" seconds


    Examples:
      | mobileNumber |    |  Restaurant  |
      | 5550001739  |     | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2308 @BundleRegression16Oct
  Scenario Outline: DIGIX-T2308_[US][Delivery][Bundle/Cart] Verify the [Elements in the Cart page]
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on 7-Eleven icon in footer navigation bar
#    Then user select "Fresh Food" subcategory
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user go back to previous page
    And the user taps on view cart button
    And the user waits for "5" seconds
    And user click on cross button on cart page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And user update the product quantity to 5
    And user clicks on bundle button in cart screen after updating product quantity
    And the user waits for "5" seconds
    And the user scroll to text "Total before tax"
    And user clicks on i icon of subtotal
    And verify the subtotal 2 restaurant and store carts
    And user click on cross button on subtotal slide
    And user clicks on i icon of order details
    And verify the order discount for 2 restaurant and store carts
    And user click on cross button on order discount slide

    Examples:
      | mobileNumber |    |  Restaurant  |                     |    DeliveryAddress           |
      | 5550001743  |     | Chicken Tendis ToGo (7 Eleven) |  | 1008 Bahama Dr, Orlando   |

  @DIGIX-T2339
  Scenario Outline: DIGIX-T2339_[US][Delivery][Bundle/Checkout] Verify the [Elements in the Checkout page]
    Given the user logs in with "<mobileNumber>"
   #Then user change the "<DeliveryAddress>" "10033"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then user select "Fresh Food" subcategory
    When the user taps on category "Breakfast"
    And the user the add 1 product from PLP of seven eleven after restaurant for bundle
    And the user taps on view cart button
    And verify user is on the cart page
    And user validates details in cart screen for bundle order for selected "<Restaurant>"
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates checkout screen for bundle "<mobileNumber>","delivery"

    Examples:
      | mobileNumber | Restaurant|DeliveryAddress|
      | 5550001435  | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|

