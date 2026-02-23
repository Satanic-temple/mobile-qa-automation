@ActiveCart_Cart


Feature:  Active Cart and Cart

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1909
  Scenario Outline: DIGIX-1909_[US][Delivery][Order Placement/Cart] Validate Cart Screen [Subscription cancelled with active benefits]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName            |
      | Gatorade Cool Blue 28oz |
    Then  user select the delivery address "39216"
    Then user subcribes and cancels GP subscription for "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    Then user adds products to the cart more than 15 dollar
    Then user validates the gold pass saving banner
    Then the user validates able for free item banner
    Then the user add free item "Small Slurpee Cherry 12oz" and validate it

    Examples:
      | mobileNumber |
    | 5550006061    |
#      | 5550001073 |

  @OrderPlacement_7E  @OrderPlacement_7N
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
    And click on back button from SRP (ios only)
    And the user scroll down till "Gold Pass Exclusive Deals" reached
    And the user adds any 1 products in the cart from HOME > "Gold Pass Exclusive Deals"
    And the user taps on view cart button
    And the user scroll down
    Then user verifies the increase in item subtotal and tax
    And user click on close cart screen button
    Then User verifies Seven-Eleven landing screen is displayed.
    And the user click on view cart button
    Then verify user is on cart page

    Examples:
      | mobileNumber |
      | 5550001063 |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2007
  Scenario Outline: DIGIX-T2007_[US][Pickup][Order Placement/Cart] Validate cart screen for [Student GP Account]
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    Then  user select the pickup store "39216"
    And the user navigates to Seven-Eleven screen
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user validate details for Cart screen
    Then user validates GP banner is displayed for student
    Then user click on add item
    And the user waits for "5" seconds
    And user validates screen after adding free item for student gp account
    Then user click on the bin icon of the free item

    Examples:
      | mobileNumber |
      | 5550001361 |

  @OrderPlacement_7N
  @DIGIX-T1896
  Scenario Outline: DIGIX-T1896_[US][Delivery][Order Placement/Active Carts] Active Cart screen to validate empty state when no items are in the Active cart
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    When the user navigates to Active Cart
    Then the user validates the Active Carts page is Empty
    And the user taps on 'Shop Now' button from Active Carts page
    And the user navigates to Seven-Eleven screen
    And User search for "Pizza" by using search type "Keyword"
    And the user the add 1 product from PLP
    And click on back button from SRP
    When the user navigates to Active Cart
    Then the user validates the Active Carts page is Not Empty
    And the user taps on delete button from Active Carts page
    Then the user validates the Active Carts page is Empty

    Examples:
      | mobileNumber |
      | 5550001024   |

  @OrderPlacement_7N
  @DIGIX-T1897 @re17i
  Scenario Outline: DIGIX-T1897_[US][Delivery][Order Placement/Active Carts] Validate Active Cart Screen [when Only 7-Eleven Items are present in the cart]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38720"
    And the user navigates to Seven-Eleven screen
    And User search for "Monster Mango Loco 16oz" by using search type "Keyword"
    And the user the add 1 product from PLP
    And click on back button from SRP
    And the user navigates to Active Cart
    And the user taps on View Cart button from Active Carts page
    And user click on close cart screen button
    Then the user validates the Active Carts page is Not Empty
    When the user taps on Add Items button from Active Carts page
    And the user taps on Back button from 7-Eleven landing page
    Then the user validates the Active Carts page is Not Empty
    And user click on home page

    Examples:
      | mobileNumber |
      | 5550001057   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2006
  Scenario Outline: DIGIX-T2006_[CA][Pickup][Order Placement/Cart] Cart Limit Validation for 7-Eleven Orders [Total Cost]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName           |
      | Enlightened Caramel Fudge |
      | 10 Buffalo Wings - Crispy Classic Chicken |
    Then user select the pickup store "32107"
    And the user navigates to cart page
    And user increase the product quantity for "Enlightened Caramel Fudge" by 4 by using product name
    And user increase the product quantity for "10 Buffalo Wings - Crispy Classic Chicken" by 8 by using product name
    Then user verify text "Order limit reached!" is displayed.
    Then user verify text "Got It" button is displayed
    Then the user click on got it
    Then user verify text "Order limit reached!" is not displayed
    And user increase the product quantity for "Enlightened Caramel Fudge" by 5 by using product name
#    And user click on close cart screen button
#    And the user navigates to cart screen
#    And the user taps on add items on cart page
#    And the user taps on category "Best Sellers"
#    And the user the add 1 product from PLP
    Then user verify text "Order limit reached!" is displayed.
    Then user verify text "Got It" button is displayed
    Then the user click on got it
    Then user verify text "Order limit reached!" is not displayed

    Examples:
      | mobileNumber |
      | 5550001554   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2001
  Scenario Outline: DIGIX-T2001_[CA][Delivery][Order Placement/Cart] Validate Substitutions Screen [Manage Substitutions]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName                    |
      | Monster Energy Ultra Fiesta    |
      | Dairyland 1% Chocolate Milk 1L |
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user validates manage substitutions page
    When the user check the Don't substitute any items checkbox in Substitutions page
    And the user validates substitutions page for don't substitute checkbox checked
    When the user taps on Save button in substitutions page
    And the user waits for "3" seconds
    When the user taps on manage substitutions link in cart page
    And the user validates manage substitutions page
    When the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    And the user validates substitutions page for out of stock dropdown is not disabled
    When the user taps on Save button in substitutions page
    And verify user is on the cart page
    When user click on close cart screen button


    Examples:
      | mobileNumber |
      | 5550001316   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1911 @re17
  Scenario Outline: DIGIX-T1911_[US][Delivery][Order Placement/Cart] Validate Substitutions Screen [Remove from order]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user add 1 "7-Select Dill Pickle Bites 3.5oz" products from product list page
    And the user add 1 "7-Select Hot Pickle Bites 3.5oz" products from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    When the user taps on manage substitutions link in cart page
    And the user validates manage substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user taps on Remove from order dropdown and validates close button
    When the user taps on Save button in substitutions page
    And verify user is on the cart page
    When the user taps on manage substitutions link in cart page
    When the user taps on Replace with a similar item dropdown and selects Remove from order option
    And the user validates substitutions page for out of stock dropdown is not disabled
    And the user validates substitutions page for Replace with a similar item dropdown option is not displayed
    When the user taps on Save button in substitutions page
    When the user taps on manage substitutions link in cart page
    And the user validates substitutions page for Replace with a similar item dropdown option is not displayed
    When the user taps on Close button in substitutions page
    And verify user is on the cart page
    When user click on close cart screen button
    And click on back button from category "Gold Pass Exclusive Deals"


    Examples:
      | mobileNumber |
      | 5550001066   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1924
  Scenario Outline: DIGIX-T1924_[US][Delivery][Order Placement/Cart] Validate the functionality of [Valid Referral Code]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "39216"
    And verify user is on the home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Best Sellers"
    And the user waits for "5" seconds
    And the user the add 3 product from PLP
    And the user waits for "5" seconds
    Then the user taps on view cart button
    Then user update the product quantity to 3
    And the user scroll down
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And the user enter valid referral code "<referralCode>"
    And the user clicks on apply button
    Then verify user is on the cart page
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message
    And Validate Order Discount section with -10.00 value

    Examples:
      | mobileNumber | email                | firstName | lastName | country   | zipCode  | referralCode |
      | 5550004630   | 4630@tcstestmail.com | Lucy      | Brekke   | US        | 33619    | pxziax       |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1930
  Scenario Outline: DIGIX-T1930_[US][Delivery][Order Placement/Cart] Validate 'Referral Code' visibility [User removes a referral code]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "39216"
    And verify user is on the home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Best Sellers"
    And the user waits for "5" seconds
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And the user enter valid referral code "<referralCode>"
    And the user remove the added referral code "<referralCode>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country   | zipCode   | referralCode |
      | 5550004141   | 5550004141@tcstestmail.com | Delaine   | Kunde    | US        | 33619     | pxziax       |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1929
  Scenario Outline: DIGIX-T1929_[US][Delivery][Order Placement/Cart] Validate 'Referral Code' visibility [User with previous order]
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user waits for "5" seconds
    Then the user clicks on view cart button
    Then user update the product quantity to 6
    And verify Referral code section is not visible
    Examples:
      | mobileNumber |
      | 5550001081   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1901
  Scenario Outline:DIGIX-T1901_[US][Delivery][Order Placement/Cart] 'Cart' Screen validation When Only 7-Eleven Items Are in the Cart [Non Member -free trial eligible]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Gatorade Cool Blue 28oz|
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    Then user click on "Subscribe Now"
    Then the user waits for "5" seconds
    Then the user validates "7-Eleven Gold Pass™" text is present on the screen
#    Then the user validates "Save up to $30/month* with 7-Eleven Gold Pass™" text is present on the screen
    Then user click on back button on seven eleven Gold Pass screen
    Then user adds products to the cart more than 15 dollar
    And the user waits for "5" seconds
    And user validate details for Cart screen

    Examples:
      | mobileNumber   |
      | 5550001061     |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1902
  Scenario Outline:DIGIX-T1902_[US][Delivery][Order Placement/Cart] Validate Cart Screen [After item quantity update]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Cheetos Jumbo Puffs 3oz|
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user update the product quantity to 2
    Then user verifies quantity is increased by 1
    And user decrease the product quantity by 1
    Then user verifies quantity is decreased by 1
    Examples:
      | mobileNumber   |
      | 5550001204     |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2021
  Scenario Outline:DIGIX-T2021_[US][Pickup][Order Placement/Cart] Validate Cart Screen [Non Member -free trial eligible]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName     |
      | Red Bull 12oz   |
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    Examples:
      | mobileNumber   |
      | 5550001641     |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2024
  Scenario Outline:DIGIX-T2024_[US][Pickup][Order Placement/Cart] Validate cart screen for [Student Subscription cancelled with active benefits]
    Given the user logs in with "<mobileNumber>"
    And user select the pickup store "39216"
    And user navigates to 7-Eleven tab
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user taps on view cart button
    Then the user validates able for free item banner for student
    Then the user add free item "Extra Large Coffee - 7 Reserve Colombian 24oz" and validate it
    And the user delete item "Extra Large Coffee - 7 Reserve Colombian 24oz"

    Examples:
      | mobileNumber |
      | 5550001228   |

  @OrderPlacement_7N
  @DIGIX-T2111
  Scenario Outline:DIGIX-T2111_[US][Delivery][Order Placement/Cart] Validate Active Cart invisibility[Non-unified address]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    Then user verify text "Restaurants" is not displayed
    And user verifies text "Carts" is also not displayed
    Then user click on element "Home"
    Then user select the delivery address "38463"
    Then user verify text "Restaurants" is not displayed
    And user verifies text "Carts" is also not displayed

    Examples:
      |mobileNumber|
      | 5550001306 |


  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2000
  Scenario Outline: DIGIX-T2000_[CA][Pickup][Order Placement/Cart] Validate PDP navigation from Cart [Click on item in cart]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName      |
      | Large Pepperoni Ultimate Pizza 14" |
    Then verify user is on the home page
    Then user select the pickup store "32107"
    And the user navigates to cart screen
    And user clicks on product title
    And user closes pdp page
#    And user click on product image in cart page

    Examples:
      | mobileNumber |
      | 5550001317   |


  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2002
  Scenario Outline: DIGIX-T2002_[US] [Pickup] [Order Placement/Cart] Validate Cart Screen for [GP Member]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                 |
      | Monster 16oz |
    And verify user is on the home page
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    Then user validates gold pass free item banner
    Then the user add free item "Small Slurpee Cherry 12oz" and validate it
    And the user waits for '2' seconds
    And the user delete item "Small Slurpee Cherry 12oz"
    Then user validates gold pass free item banner

    Examples:
      | mobileNumber |
      | 5550006060   |
#      | 5550001607     |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1934
  Scenario Outline: DIGIX-T1934_[US][Delivery][Order Placement/Cart] Validate cart screen for [Student GP Account]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38720"
    When the user taps on category "Best Sellers"
    And the user add 1 "Dr Pepper 20oz" products from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate cart screen for GP Member
#    Then the user add free item "Cold Brew 30oz" and validate it
    Then the user add free item "Small Slurpee Cherry 12oz" and validate it
    And the user waits for "5" seconds
    And user validate yellow Gold Pass Free Item is displayed

    Examples:
      |mobileNumber|
      | 5550001227  |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1935
  Scenario Outline:DIGIX-T1935 [US][Delivery][Order Placement/Cart] Validate cart screen for [Expired Student GP membership]
    Given the user logs in with "<mobileNumber>"
    And user closes the seven-Eleven Gold Pass Benefits on Hold pop-up
    And verify user is on the home page
    And the user adds any 1 products in the cart from > "Best Sellers"
    And the user waits for "5" seconds
    Then the user clicks on view cart button
    Then user validate cart Screen Details for Expired GP
    Then user click on manage account
    And user taps on back button from gold pass page


    Examples:
      |mobileNumber|
      | 5550001612 |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1936
  Scenario Outline: DIGIX-T1936_[US][Delivery][Order Placement/Cart] Validate cart screen for Student [Non-Member, Free Trial Eligible]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                   |
      | Ice Breakers Ice Cubes Spearmint 3.24oz |
    Then verify user is on the home page
    Then user select the delivery address "39216"
    And user navigates to 7-Eleven tab
    And the user navigates to cart screen
    And the user validate product price should less than 15.00
    And user validate details for Cart screen
    And user update the product quantity to 4
    And the user waits for "20" seconds
    And the user validate product price should more than 15.00
    And user validate details for Cart screen

    Examples:
      |mobileNumber|
      | 5550001088  |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2044
  Scenario Outline:DIGIX-T2044 [US][Pickup][Order Placement/Cart] Validate Cart screen for [Expired Student GP membership]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And user closes the seven-Eleven Gold Pass Benefits on Hold pop-up
    Then the user navigates to Seven-Eleven screen

    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user waits for "5" seconds
    And the user taps on view cart button
    Then user click on manage account
    And user taps on back button from gold pass page
    And the user scroll to text "Continue to Checkout"
    And user validate cart Screen Details for Expired GP pickup

    Examples:
      |mobileNumber|
      | 5550001607 |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2045
  Scenario Outline: DIGIX-T2045_[US][Pickup][Order Placement/Cart] Validate cart screen for Student [Non-Member, Free Trial Eligible]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user navigates to Seven-Eleven screen
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    Then the user click on view cart button
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001296   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2004
  Scenario Outline: DIGIX-T2004_[CA][Pickup][Order Placement/Cart] Validate Cart Limit of [Unique Items]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName                             |
      | Smarties 45g                            |
      | 8 Piece Strips - Crispy Classic Chicken |
      | Monterrey Jack Taquito                  |
      | Cheese Pizza - 2 SLICES                 |
      | Sunchips Harvest Cheddar 204g           |
      | Ruffles Sour Cream & Bacon 200g         |
      | Enlightened Caramel Fudge               |
      | Body Armor Blueberry Pomegranate Lyte 473ml |
      | Jalapeno & Cream Cheese Taquito         |
      | Egg Sausage & Cheddar Muffin            |
      | Ferrero Rocher                          |
      | Aero Milk 42g                           |
      | Huer Strawberry Frosty                  |
      | Reese's Big Cup King Size               |
      | Twix King Size                          |
      | Hershey Almond Regular                  |
      | Huer Sour Peach 75g                     |
      | Skittles 170g                           |
      | Huer Cola 75g                           |
      | Christie Oreo Original 270g             |
      | Eggo Waffles                            |
    Then user select the pickup store "32107"
    And user taps on 7Eleven from home if 7Now otherwise taps on Order
    And the user navigates to cart screen
    And the user taps on add items on cart page
    And user searches for "Ruffles All Dressed 66g"
    And the user waits for '5' seconds
    And User add product from product list page
    Then the user click on got it
    And the user navigates to cart screen
    And the user taps on add items on cart page
    And user searches for "Red Bull Energy Drink - 473ml"
    And User add product from product list page
    Then the user click on got it

    Examples:
      | mobileNumber |
      | 5550001313   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1937
  Scenario Outline: DIGIX-T1937_[US][Delivery][Order Placement/Cart] Validate Cart screen [Address Changed]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And User search for "Chips" by using search type "Keyword"
    And the user the add 1 product from PLP
    And click on back button from PLP category "Chips"
    And User search for "Tea" by using search type "Keyword"
    And the user the add 3 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user click on close cart screen button
    And click on back button from PLP category "Tea"
      And user click on home page
    #And the user verifies that 4 product added on View Cart button
    Then user update the delivery address "38720"
    Then the user clicks on 7-Eleven icon in footer navigation bar
      And the user taps on view cart button
    And user validates the basket popup screen
#    And user verify display of a popup and click on Got it button
#    And user click on close cart screen button
#    And the user verifies that 3 product added on View Cart button
#    And the user logs out from the app

    Examples:
      |mobileNumber|
      |5550001090|

  @OrderPlacement_7N
  @DIGIX-T1900 @re17i
  Scenario Outline: DIGIX-T1900_[US][Pickup][Order Placement/Active Carts] Validate Active cart screen ["Delete Cart" button functionality]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user navigates to Seven-Eleven screen
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And click on back button from category "Best Sellers"
    And the user navigates to Active Cart
    Then the user verifies the Active cart page
    And user click on delete icon
    And the user verify delete cart slide opened
    And the user click on Cancel button
    Then the user verifies the Active cart page
    And user click on delete icon
    And user click on cross button on Delete cart slide
    Then the user verifies the Active cart page
    And user click on delete icon
    And user swipe down delete Cart slide
    Then the user verifies the Active cart page
    And user click on delete icon
    And user click outside the delete cart slide
    Then the user verifies the Active cart page
    And user click on delete icon
    And user taps on Delete Cart button
    Then verify the user is on empty cart page

    Examples:
      |mobileNumber|
      |5550001060  |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2022
  Scenario Outline: DIGIX-2022_[US][Pickup][Order Placement/Cart] Validate Cart Screen [Subscription cancelled with active benefits]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Large Pizza - Ultimate Pepperoni|
    Then user select the pickup store "39216"
    Then user subcribes and cancels GP subscription for "39216"
    Then the user click on view cart button
    Then user validate details for Cart screen details
    Then user click on add item
    Then user validate free item
    Then user click on the bin icon of the free item

    Examples:
      |mobileNumber|
      |5550001299  |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2005
  Scenario Outline:DIGIX-2005-[CA][Pickup][Order Placement/Cart] Validate Cart Limit of [Total Items]
#    Given validate cart limit sending api request
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName           |
      | Red Bull Energy Drink - 473ml          |
      | Aero White 42G        |
      | Cadbury Mini Eggs 38g |
    Then user select the pickup store "32107"
    And user taps on 7Eleven from home if 7Now otherwise taps on Order
    And the user navigates to cart screen

    And user increase the product quantity for "Red Bull Energy Drink - 473ml" by 14 by using product name
    And user increase the product quantity for "Aero White 42G" by 10 by using product name
    And user increase the product quantity for "Cadbury Mini Eggs 38g" by 16 by using product name

    And the user waits for '5' seconds
    And user click on close cart screen button
    And the user navigates to cart screen
    And the user taps on add items on cart page
    Then user clicks on "convenience" Category
    When the user taps on category "Best Sellers"
#    Then user select "Meals & Bites" subcategory
#    When the user taps on category "Pizza"
#    Then the user validates "Pizza" text is present on the screen
    And the user the add 1 product from PLP
    And the user validate Cart capacity reached
    And the user click on got it
    And the user navigates to cart screen

    Then the user try to add one more product
    Then the user validate Cart capacity reached
    And the user click on got it
#    And the user taps on add items on cart page
#    Then user clicks on "convenience" Category
#    Then user select "Meals & Bites" subcategory
#    When the user taps on category "Pizza"
#    Then the user validates "Pizza" text is present on the screen
#    And the user the add 1 product from PLP
#    And the user validate Cart capacity reached
#    And the user click on got it

    Examples:
      |mobileNumber|
      |5550001312  |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1915 @re17
  Scenario Outline: DIGIX-T1915_[US][Delivery][Order Placement/Cart] Validate Cart Screen [Expired GP membership]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And the user click on Not Now button for 7-Eleven Gold Pass Benefits On Hold popup
    Then verify user is on the home page
    Then user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user verifies details on cart screen for expired GP Membership
    And user click on Manage Account
    Then the user waits for "5" seconds
    Then user click on back button on seven eleven Gold Pass screen

    Examples:
      | mobileNumber |
      | 5550001610   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1916
  Scenario Outline: DIGIX-T1916_[US][Delivery][Order Placement/Cart] Validate Substitutions Screen [when 'Replace with a similar item' radio button is selected]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38720"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user waits for '10' seconds
    And the user add 1 "Monster Mango Loco 16oz" products from product list page
#    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And the user waits for '5' seconds
    When the user taps on manage substitutions link in cart page
    And the user validates manage substitutions page
    And the user click on replace with a similar item button
    And the user click on plus button to replace the item
    Then the user click on save button
    When the user taps on manage substitutions link in cart page
    And the user click on replace with a similar item button


    Examples:
      | mobileNumber |
      | 5550001206   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1917
  Scenario Outline: DIGIX-T1917_[US][Delivery][Order Placement/Cart] 'Apply Promo' functionality when only 7-Eleven items are in the Cart
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38720"
    And the user navigates to Seven-Eleven screen
    And User search for "Monster Mango Loco 16oz" by using search type "Keyword"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user enter Promo Code "FREEDELIV"
    Then the user validates invalid "FREEDELIV" is applied
    And the user waits for "4" seconds
    And user enter Promo Code "EXPIRY"
    Then the user validates "Invalid promo code." text is displayed
    Then user click on back button
    And the user waits for "4" seconds
    And user enter Promo Code "FREEDELIVERY10"
    Then the user validates "Invalid promo code" text is displayed
    Then user click on back button
    And the user waits for "4" seconds
    Then the user validate product price should less than 10
    And user update the product quantity to 4
    And user enter Promo Code "FREEDELIVERY10"
    And the user waits for "4" seconds
    Then the user validate product price should more than 10
    And user click on Promo Code Applied!
    And the user waits for "3" seconds
    Then user click on remove button
    And the user waits for "4" seconds
    And user enter Promo Code "FREEDELIVERY10"
    And user taps on continue to checkout button

    Examples:
      | mobileNumber |
      | 5550001075   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2023
  Scenario Outline: DIGIX-T2023_[US] [Pickup] [Order Placement/Cart] Validate Cart Screen [Expired GP membership]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Large Pizza - Ultimate Pepperoni|
      |7-Select Glazed Honey Bun 5oz   |
    Then user select the pickup store "39216"
    Then the user navigates to cart screen
    And user verifies details on cart screen for expired GP Membership
    And user click on Manage Account
    Then the user waits for "5" seconds
    Then user click on back button on seven eleven Gold Pass screen

    Examples:
      | mobileNumber |
      | 5550001240   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1925
  Scenario Outline:DIGIX-T1925_[US][Delivery][Order Placement/Cart] Referral code functionality validation when user enter incorrect referral code in Cart screen(7NOW)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user accepts updated terms and conditions and privacy policy if exists
    Then user select the delivery address "38720" for referral code
    #Then user adds different delivery address for "38720"
    And verify user is on the home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then user select "Drinks" subcategory
    Then the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And user enter Referral Code "<referralCode>"
    And the user waits for "2" seconds
    And the user validates invalid Referral Code "rial20"
    And the user go back to cart screen

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode | referralCode |
      | 5550004142   | 4142@testmail.com | Joe       | Conroy   | US      | 33619   | rial20       |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1931
  Scenario Outline:DIGIX-T1931-[US][Delivery][Order Placement/Cart] 'Referral code' functionality validation when user enter correct referral code in Cart screen and navigate to checkout screen
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "39216"
    And the user waits for "5" seconds
    And verify user is on the home page
    Then user clicks on "convenience" Category
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Best Sellers"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the product quantity to 5
    And the user waits for "3" seconds
    And verify the cart subtotal should be greater than 15
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And the user enter valid referral code "<referralCode>"
    And the user waits for "2" seconds
    And the user clicks on apply button
    And the user waits for "2" seconds
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And the user waits for "6" seconds
    And Validate Order Discount section with '-$10.00' value on checkout screen

    Examples:
      | mobileNumber | email             | firstName  | lastName | country | zipCode | referralCode |
      | 5550004143   | 4143@testmail.com | Christoper | Brekke   | US      | 33619  | pxziax       |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1912
  Scenario Outline:DIGIX-T1912_[US][Delivery][Order Placement/Cart] Validate Substitutions Screen [Cancel Entire Order]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38720"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    Then the user taps on manage substitutions link in cart page
    And the user click on replace with a similar item button or remove from order item button
    And the user select on Cancel entire order button
    Then the user click on save button
    Then the user taps on manage substitutions link in cart page
    When the user taps on Close button in substitutions page
    And the user closes the cart

    Examples:
      | mobileNumber |
      | 5550001068   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1933
  Scenario Outline: DIGIX-T1933_[US][Delivery][Order Placement/Cart] Validate Cart screen for [Student Subscription cancelled with active benefits]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38720"
    And user navigates to 7-Eleven tab
    Then user select "Drinks" subcategory
    Then the user taps on category "Tea"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    Then user validate cart screen for GP Member
#    Then the user add free item "Cold Brew 30oz" and validate it
    Then the user add free item "Small Slurpee Cherry 12oz" and validate it

    Examples:
      | mobileNumber |
      | 5550001230   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1905 @re17i
  Scenario Outline: DIGIX_T1905_[US][Pickup][Order Placement/Cart] PDP View Navigation from Cart with 7-Eleven Only Items [Tap on item in Cart > Navigate to PDP correctly]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    Then user validate the Add Free Utensils option
    And user validates product description page navigation from cart

    Examples:
      | mobileNumber |
      | 5550001064   |

  @OrderPlacement_7E  @OrderPlacement_7N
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

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2008
  Scenario Outline: DIGIX-T2008_[CA][Delivery][Order Placement/Cart] Validate cart screen [Address Changed]
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address for "<deliveryAddress>"
    And user taps on 7Eleven from home if 7Now otherwise taps on Order
    Then user clicks on "convenience" Category
    Then user select "Meals & Bites" subcategory
    When the user taps on category "Pizza"
    Then the user validates "Pizza" text is present on the screen
    And the user the add 2 product from PLP
    And the user navigates to cart screen
    And verify user is on the cart page
    And user validate details for Cart screen
    And the user closes the cart
    And the user taps on back button
    Then user update the delivery address for "<differentDeliveryAddress>"
    And the user navigates to cart screen
    And the user closes the cart
    And verify user is on the home page

    Examples:
      | mobileNumber | deliveryAddress           | differentDeliveryAddress |
      | 5550001309   | 1260 Middleton Way Vernon | 14111 127 STREET Edmonton, Alberta, CA    |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1908
  Scenario Outline: DIGIX-T1908_[US][Delivery][Order Placement/Cart] Validate Cart Screen for [GP Member]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And the user waits for '10' seconds
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate cart screen for GP Member
    Then the user add free item "Small Slurpee Cherry 12oz" and validate it
    Then user validate free item price is updated with "$0.00"
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001235   |

  @OrderPlacement_7N
  @DIGIX-T2019
  Scenario Outline: DIGIX-T2019_[US][Delivery][Order Placement/Cart] Validate restaurants visibility[Non-unified address]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user verify text "Restaurants" is not displayed
    Then user click on element "Home"
    Then user select the delivery address "41940"
    Then user verify text "Restaurants" is not displayed

    Examples:
      |mobileNumber|
      | 5550001407|

  @OrderPlacement_7N
  @DIGIX-T2020
  Scenario Outline: DIGIX-T2020_[US][Delivery][Order Placement/Cart] Validate Active Cart visibility [Unified address]
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address for "<deliveryAddress1>"
    And the user waits for "5" seconds
    And the user validates cart icon in the footer
    And the user taps on "Carts" icon in footer navigation bar
    Then user click on element "Home"
    Then user update the delivery address for "<deliveryAddress2>"
    And the user waits for "5" seconds
    And the user validates cart icon in the footer

    Examples:
      | mobileNumber | deliveryAddress1        | deliveryAddress2                     |
      | 5550001310   | 15300 Preston Rd Frisco | 6300 INDEPENDENCE AVE Kansas City MO |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1926
  Scenario Outline: DIGIX-T1926_[US][Pickup][Order Placement/Cart] Cart Limit Validation for 7-Eleven Order[Unique Items]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Pepsi 2L|
    And the user navigates to cart screen
    Then user click on add items

    And the user search on 7 eleven for "Candy"
    And the user the add 4 product from PLP
    And the user taps on view cart button
    Then user click on add items


    And the user search on 7 eleven for "Tea"
    And the user the add 4 product from PLP
    And the user taps on view cart button
    Then user click on add items


    And the user search on 7 eleven for "Soda"
    And the user the add 4 product from PLP
    And the user taps on view cart button
    Then user click on add items


    And the user search on 7 eleven for "Energy"
    And the user the add 4 product from PLP
    Then user verify text "Cart capacity reached!" is displayed
    Then user verify text "Got It" is displayed
    Then the user click on got it
    Then user verify text "Cart capacity reached!" is not displayed
    Then user verify text "Got It" is not displayed
    And the user taps on view cart button
    Then user click on add items
    And the user search on 7 eleven for "Ice Cream"
    And the user the add 1 product from PLP
    Then user verify text "Cart capacity reached!" is displayed
    Then user verify text "Got It" is displayed
    Then the user click on got it
    Then user verify text "Cart capacity reached!" is not displayed
    Then user verify text "Got It" is not displayed

    Examples:
      |mobileNumber|
      | 5550001023 |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1927
  Scenario Outline: DIGIX-T1927_[US][Pickup][Order Placement/Cart] Validate Cart Limit of [Total Items]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                          |
      | Moon Pie Double Decker Banana 2.75oz |
    And the user navigates to cart screen
    Then user update the product quantity to 51
    And the user validate Cart capacity reached for US
    And the user click on got it
    Then the user taps on add items
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user validate Cart capacity reached for US
    And the user click on got it
    And user click on close cart screen button
    Examples:
      |mobileNumber|
      | 5550001049 |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T1928
  Scenario Outline: DIGIX-T1928_[US][Pickup][Order Placement/Cart] Validate cart limit of [Total basket value]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName       |
      | Coke 12 Pack 12oz |
    Then user select the pickup store "39216"
    And the user taps on view cart button
    Then user update the product quantity to 15
    And the user waits for "3" seconds
    And the user validates "Order limit reached!" text is present on the screen
    Then user verify text "Got It" button is displayed
    Then the user click on got it
    And the user taps on add items on cart page
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user validates "Order limit reached!" text is present on the screen
    And the user validates "Got It" text is present on the screen
    Then the user click on got it
    And user click on close cart screen button

    Examples:
      |mobileNumber|
      | 5550001050 |

  @OrderPlacement_7N
  @DIGIX-T1898 @re17
  Scenario Outline: DIGIX-T1898_[US][Delivery][Order Placement/Active Carts] Validate Active Cart Screen with [more than three items]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    When the user taps on category "Best Sellers"
    And the user the add 4 product from PLP
    Then click on back button from category "Best Sellers"
    And the user taps on cart tab
    And delete one item from active cart page
    And user click on close cart screen button
    Then validate items in active cart page

    Examples:
      | mobileNumber |
      | 5550001030   |

  @OrderPlacement_7N
  @DIGIX-T1899
  Scenario Outline: DIGIX-T1899_[US][Pickup][Order Placement/Active Carts] Validate Active Cart Screen when user clicks on [+Add Items]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Best Sellers"
    And the user the add 2 product from PLP
    Then click on back button from category "Best Sellers"
    And the user navigates to Active Cart
    Then verify active carts page after adding products
    And user click on add items in active cart page
    Then sevenEleven landing screen is opened and validate the screen
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on cart tab
    And user will increase the qty 1 of existing added product from cart
    And user clicks on continue to checkout button
    And verify Last chance before checkout screen
    And the user taps on Cart Summary
    And the user close cart summary

    Examples:
      | mobileNumber |
      | 5550001059   |

  @OrderPlacement_7E  @OrderPlacement_7N
  @DIGIX-T2003
  Scenario Outline: DIGIX-T2003_[CA][Delivery][Order Placement/Cart] Validate the functionality of [Promo Codes]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName                        |
      | 10 Buffalo Wings - Crispy Classic Chicken |
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    And the user waits for "4" seconds
    And user enter Promo Code "FREEDELIV"
    Then the user validates invalid "Invalid Promo Code" is applied
    And the user waits for "4" seconds
    And user enter Promo Code "EXPIRY"
    #Then the user validates "This promo code cannot be applied" text is displayed
    Then the user validates invalid "Invalid promo code" is applied
    And the user waits for "4" seconds
    #Then user click on back button
    And the user waits for "4" seconds
    And user enter Promo Code "Invalid"
    Then the user validates invalid "Invalid Promo Code" is applied
    And the user waits for "4" seconds
    And user update the product quantity to 5
    And the user waits for "4" seconds
    Then the user validate product price should more than 40
    And user enter Promo Code "BASKETOFFCA"
    Then the user validates "Promo Code Applied" is applied
    And the user waits for "4" seconds
    And user click on Promo Code Applied!
    And the user waits for "3" seconds
    Then user click on remove button
#    And the user waits for "4" seconds
#    And user enter Promo Code "BASKETOFFCA"
#    Then the user validates "Promo Code Applied" is applied

    Examples:
      | mobileNumber |  |
      | 5550001314   |  |