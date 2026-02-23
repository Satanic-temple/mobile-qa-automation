@SplitTender_Validations

Feature:  Split TEnder Validations

  @DIGIX-T2389 @DIGIX-T2889 @SplitTender_7E @SplitTender_7N
  Scenario Outline: DIGIX-T2389_7 11 Conv Verify if the cashback amount is deducted from the CASHBACK balance when the full transaction is paid using cashback toggle ON.
    Given the user loads full cashBack for "<mobileNumber>" to place 7-11 Order
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName    |
      | Small Slurpee Coke 12oz  |
    Then verify user is on the home page
    Then user update the delivery address "39216"
 #   And user validates CashBack Banner with Amount on Order Page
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
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001933   |

  @DIGIX-T2754 @DIGIX-T2390 @SplitTender_7E @SplitTender_7N
  Scenario Outline: DIGIX-T2754: 7-11 Conv - Verify full cashback amount (cashback balance is lower than total amount) is deducted when cashback toggled ON and the rest of the total balance is going towards the Card
    Given the user loads Partial cashBack balance given "<mobileNumber>"
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName             |
      |Small Slurpee Cherry 12oz|
    Then verify user is on the home page
    Then user update the delivery address "39216"
 #   And user validates CashBack Banner with Amount on Order Page
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    When the user validates cashBack and Wallet Amount "CashBackAndCard"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBackAndCard"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      |mobileNumber|
      |5550001932|

  @DIGIX-T2753 @SplitTender_7E @SplitTender_7N
  Scenario Outline: DIGIX-T2753:7-11 Conv - Verify user is able to pay full balance using the Wallet.
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName             |
      |Red Bull 12oz  |
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And user set Wallet as default pay in Manage Wallet details page
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu
    Then verify user is on the home page
    Then user update the delivery address "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    When the user validates cashBack and Wallet Amount "Wallet"
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "Wallet"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001934   |

  @DIGIX-T2755 @DIGIX-T2397 @SplitTender_7E @SplitTender_7N
  Scenario Outline: DIGIX-T2755:7-11 Conv - Verify Partial Wallet balance is used and the remaining balance is going toward the Primary Card
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName             |
      |Small Slurpee Pina Colada 12oz|
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu
    Then verify user is on the home page
    Then user update the delivery address "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "WalletAndCard"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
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
      | 5550001668    |

  @DIGIX-T2391 @SplitTender_7E
  Scenario Outline: DIGIX-T2391_7-11 Conv - Verify cashback is applied toward taxes, fees, tips and NOT ineligible items
    Given the user loads full cashBack for "<mobileNumber>" to place 7-11 Ineligible Order
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                   |
      | Corona Extra Beer 24oz Can |
    Then verify user is on the home page
    Then user update the delivery address "39216"
    And user validates CashBack Banner with Amount on Order Page
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    When the user validates cashBack and Wallet Amount "CashBackAndCard"
    Then the user validates cashBack On InEligible Items
#    When User makes payment with "Default" card
#    And click on view order status and get "OrderID"
#    Then the user fulfills the delivery order using "OrderID" and response code should be 200
#    And user close feedback screen
#    And the user navigates to Order Details
#    Then validate order status is out for delivery
#    And user scroll to "PURCHASED ITEMS" and bring it to top
#    Then user verify Payment methods for order placed "CashBackAndCard"
#    And the user go back from Order Details
#    And user close feedback popup
#    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001950   |

  @DIGIX-T2400 @SplitTender_7E @SplitTender_7N
  Scenario Outline: DIGIX-T2400_7-11 Conv - Verify Use is unable to place order in Canada store with split payments
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName          |
      | Monster Energy 710ml |
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then the user validates split Payment types On Canada Order
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBackAndCard"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001393   |

  @DIGIX-T2406 @SplitTender_7E @SplitTender_7N
  Scenario Outline: DIGIX-T2406:7-11 - Verify checkout page when tip is increased after selecting custom amount and turn ON cashback.
    Given User loads full cashback balance for "<mobileNumber>" to pay a 7-11 driver tip
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName             |
      |Twix Caramel King Size 3.02oz|
    Then verify user is on the home page
    Then user update the delivery address "39216"
    And user validates CashBack Banner with Amount on Order Page
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then user verify text "100% of tip goes to your driver(s)" is displayed
    Then user click on driver tip arrow
    Then user click on back button of DriverTip
    Then user click on driver tip arrow
    Then clicks on option Other
    Then user input the value "25.00" as a driver tip
    Then user click on element "Add Tip"
    Then user verify text "$25.00" is displayed
    Then user click on element "Add Tip"
    Then the user validates Whether cashBack is applied after increasing Driver tip
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
   # And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user validate the driver tip on order details page


    Examples:
      | mobileNumber |
      | 5550001948   |

  @DIGIX-T2395 @SplitTender_7E @SplitTender_7N
  Scenario Outline: DIGIX-T2395:7-11 Conv_Verify full CASHBACK amount and full Wallet Balance are used and remaining goes toward the Primary Card
    Given User loads partial cashback for "<mobileNumber>" to make combined 7_11 payments
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName           |
      |Kit Kat King Size 3oz|
    Then verify user is on the home page
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu
 #   And user validates CashBack Banner with Amount on Order Page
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
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack_WalletAndCard"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber|
      | 5550003733  |

  @DIGIX-T2431 @SplitTender_7N
  Scenario Outline: DIGIX-T2431_QSR - Verify if the cashback amount is deducted from the wallet when the full transaction is paid using cashback.
    Given the user loads full cashBack balance for QSR accounts "<mobileNumber>"
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    When the user validates cashBack and Wallet Amount "CashBack"
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | DeliveryAddress         |
      | 5550001951   | 1004 Bahama Dr, orlando |


  @DIGIX-T2445 @SplitTender_7N
  Scenario Outline: DIGIX-T2445 :7-11_QSR- Verify checkout page when tip is increased after selecting custom amount and turn ON cashback.
    Given User loads full cashback balance for "<mobileNumber>" to pay a QSR driver tip.
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "38077"
    Then verify user is on the home page
    And user validates CashBack Banner with Amount on Order Page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then user verify text "100% of tip goes to your driver(s)" is displayed
    Then user click on driver tip arrow
    Then user click on back button of DriverTip
    Then user click on driver tip arrow
    Then clicks on option Other
    Then user input the value "25.00" as a driver tip
    Then user click on element "Add Tip"
    Then user verify text "$25.00" is displayed
    Then user click on element "Add Tip"
    Then the user validates Whether cashBack is applied after increasing Driver tip
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user validate the driver tip on order details page

    Examples:
      | mobileNumber |DeliveryAddress            |
      | 5550001234   | 1004 Bahama Dr, orlando |

  @DIGIX-T2449 @SplitTender_7N
  Scenario Outline: DIGIX-T2449: QSR - Verify full CASHBACK amount and full Wallet Balance are used and remaining goes toward the Primary Card
    Given User loads partial cashback for "<mobileNumber>" to make combined QSR payments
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
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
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
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack_WalletAndCard"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | DeliveryAddress         |
      | 5550003732   |1004 Bahama Dr, orlando |

  @DIGIX-T2432 @SplitTender_7N
  Scenario Outline: DIGIX-T2432_Bundle-Verify if the cashback amount is deducted from the wallet when the full transaction is paid using cashback.
    Given the user loads full cashBack balance for Bundle accounts "<mobileNumber>"
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    Then user update the delivery address "38077"
    And user validates CashBack Banner with Amount on Order Page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page

    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
  #  And the user go back to previous page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then user select "Fresh Food" subcategory
 #   When the user taps on category "Fruits & Veggies"
    When the user taps on category "Fresh Bakery"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user validate details for Cart screen
 #   And user update the product quantity to 3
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
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user verify Payment methods for order placed "CashBack"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber |DeliveryAddress         |
   #   | 5550001948   |
      | 5550003731   |1004 Bahama Dr, orlando |

  @DIGIX-T2436 @SplitTender_7N
  Scenario Outline: DIGIX-T2436: Bundle - Verify cashback is applied toward taxes, fees, tips and NOT ineligible items
 #   Given User loads full cashback balance for "<mobileNumber>" to pay tax on Ineligible items.
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    Then user update the delivery address "38077"
    And user validates CashBack Banner with Amount on Order Page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
  #  And the user go back to previous page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Four Loko USA 23.5oz Can"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then the user validates cashBack On InEligible Items
    And the user click on pay button
  #  And click on view order status and get "OrderID"

    Examples:
      | mobileNumber |DeliveryAddress         |
      |5550001949|1004 Bahama Dr, orlando |

  @DIGIX-T2446 @SplitTender_7N
  Scenario Outline: DIGIX-T2446 :Bundle - Verify checkout page when tip is increased after selecting custom amount and turn ON cashback.
    Given User loads full cashback balance for "<mobileNumber>" to pay a bundle driver tip.
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "38077"
    And user validates CashBack Banner with Amount on Order Page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
  #  And the user go back to previous page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fresh Bakery"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And capture the total cart price
    And the user Click On CashBack Toggle Button in Cart
    Then user verify text "100% of tip goes to your driver(s)" is displayed
    Then user click on driver tip arrow
    Then user click on back button of DriverTip
    Then user click on driver tip arrow
    Then clicks on option Other
    Then user input the value "25.00" as a driver tip
    Then user click on element "Add Tip"
    Then user verify text "$25.00" is displayed
    Then user click on element "Add Tip"
    Then the user validates Whether cashBack is applied after increasing Driver tip
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
    Then user validate the driver tip on order details page

    Examples:
      | mobileNumber |DeliveryAddress         |
      | 5550003340   |1004 Bahama Dr, orlando |

  @DIGIX-T2450 @SplitTender_7N
  Scenario Outline: DIGIX-T2450:Bundle - Verify full CASHBACK amount and full Wallet Balance are used and remaining goes toward the Primary Card
    Given User loads partial cashback for "<mobileNumber>" to make combined Bundle payments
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
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
  #  And the user go back to previous page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fresh Bakery"
    And the user the add 1 product from PLP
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
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery
    And user scroll to "PURCHASED ITEMS" and bring it to top
 #   And user verifies price in order details page
    Then user verify Payment methods for order placed "CashBack_WalletAndCard"
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber |DeliveryAddress         |
      | 5550003730   |1004 Bahama Dr, orlando |

  @DIGIX-T2888
  Scenario Outline: DIGIX-T2888:7-11 Con - Verify place order with basket discounts and split payments
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName    |
      | Dr Pepper 20oz |
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu
    Then verify user is on the home page
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user increase the product quantity for "Dr Pepper 20oz" by 5 by using product name
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user waits for "15" seconds
    And capture the total cart price
    And Validate Order Discount section with '-$1.54' value on checkout screen
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "WalletAndCard"
#    And the user click on pay button
    When User makes payment with "Default" card
    And the user waits for "15" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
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
      | 5550004270  |

  @DIGIX-T2887
  Scenario Outline: DIGIX-T2887_7-11 Conv - Verify place order with GP free item for Standard user and split payments.
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "41940", country is "US" and mobileNumber is "<mobileNumber>"
      | productName      |
      | Lays Classic 8oz |
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And Click on Load with Payment method
    Then user add some amount to the wallet and click on Load Wallet
    Then user clicks on  close button on profile Mega Menu
    Then verify user is on the home page
    Then user select the delivery address "41940"
    And the user navigates to cart screen

    And verify user is on the cart page
    And user validate cart screen for GP Member
    Then the user add free item "Slurpee Cherry 30oz" and validate it
    Then user validate free item price is updated with "$0.00"
    And user validate details for Cart screen

    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user waits for "15" seconds
    And capture the total cart price
    Then  user selects an additional payment method along with the existing one
    When the user validates cashBack and Wallet Amount "WalletAndCard"
#    And the user click on pay button
    When User makes payment with "Default" card
    And the user waits for "15" seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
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
      | 5550004241   |