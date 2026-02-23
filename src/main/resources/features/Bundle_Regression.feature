@Bundle_Regression
Feature:  Bundle Scenarios
#Dinesh - 9
  @DIGIX-T2347 @BundleRegression11Nov
  Scenario Outline: DIGIX-T2347_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Price summary]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<Restaurant>"
    And verify the Checkout page for "Price summary"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details
    And the user scroll down
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page


    Examples:
      | mobileNumber  | Restaurant                      |DeliveryAddress|
      | 5550001744    | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|

  @DIGIX-T2298 @BundleRegression11Nov
  Scenario Outline: DIGIX-T2298_[US][Delivery][Bundle][Order Status & Order Details] Validate the order status page[Order Placed]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
#    And user gets "BundleOrderID" from order status screen
#    And user verifies order status bar for both restaurant and store cart

    And user click on help icon in order status screen of bundle order
#    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup
    And user click on help icon in order status screen of bundle order
#    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And user click on back button on help screen in order details
    And user clicks on View Status from homepage
    And user taps on screen to close popup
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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status
    And user clicks on View Status from homepage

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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status

    Examples:
      | mobileNumber  | restaurant           |DeliveryAddress|
      | 5550001701    | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|

  @DIGIX-T2421 @Retest02Dec
  Scenario Outline: DIGIX-T2421_[US][Delivery][Bundle][Order Status & Order Details][Checkmate+Conv]Validate the order status page [Out for delivery-> Customer-Cancelled, Refundable and Non Refundable]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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
    Then the user fulfills the delivery order till out for delivery using "OrderID" and response code should be 200
    Then the user fulfills the delivery order till out for delivery using "BundleOrderID" and response code should be 200

    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user taps on screen to close popup
    And user close Order Status Screen


    And the user clicks on User profile
    And user validate order history page for 1st Canceled order for status "Canceled" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Canceled order for status "Canceled" "US"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "BundleOrderID"

    And verifies the "carts_type" attribute is shown correctly as "BUNDLE" in "consumer_orders" collection in DB for "OrderID"
    And verifies the "carts_type" attribute is shown correctly as "BUNDLE" in "consumer_orders" collection in DB for "BundleOrderID"

    Examples:
      | mobileNumber  | restaurant                      |DeliveryAddress|
      | 5550001891    | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|



  @DIGIX-T2422 @BundleRegression16Oct @finalbundle @7NOrderDetails
  Scenario Outline: DIGIX-T2422_[US][Delivery][Bundle][Order Status & Order Details][Otter+Conv]Validate the  order status page [Out for delivery-> Customer-Cancelled, Refundable and Non Refundable]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Drinks" subcategory
    And user add product "Chocolate Milk" with "Small" modifiers for restaurant
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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

#    And user validates details on view order status page for "Otter test store for automation"

#    And user verifies order status bar for both restaurant and store cart
    Then the user fulfills the delivery order till out for delivery using "OrderID" and response code should be 200
    Then the user fulfills the delivery order till out for delivery using "BundleOrderID" and response code should be 200


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user taps on screen to close popup
    And user close Order Status Screen
    And user click on home page

    And the user clicks on User profile
    And user validate order history page for 1st Canceled order for status "Canceled" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Canceled order for status "Canceled" "US"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "BundleOrderID"


    Examples:
      | mobileNumber  | restaurant |DeliveryAddress|
      | 5550001892    | Otter test store for automation |1004 Bahama Dr, orlando|

  @DIGIX-T2410 @Bundle02Dec1
  Scenario Outline: DIGIX-T2410_[US][Delivery][Bundle][Order Status & Order Details][Checkmate+Conv]Validate the  order status page [In Progress-> Customer-Cancelled, Refundable and Non Refundable]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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

#    And user validates details on view order status page for "Kitchen Sink Houston"

#    And user verifies order status bar for both restaurant and store cart
    Then the user fulfills the delivery order till in progress using "OrderID" and response code should be 200
    Then the user fulfills the delivery order till in progress using "BundleOrderID" and response code should be 200



    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user taps on screen to close popup
    And user close Order Status Screen


    And the user clicks on User profile
    And user validate order history page for 1st Canceled order for status "Canceled" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Canceled order for status "Canceled" "US"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "BundleOrderID"


    Examples:
      | mobileNumber  | restaurant                      |DeliveryAddress|
      | 5550001889    | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|


  @DIGIX-T2411 @BundleRegression16Oct @finalbundle
  Scenario Outline: DIGIX-T2411_[US][Delivery][Bundle][Order Status & Order Details][Otter+Conv]Validate the  order status page [In Progress-> Customer-Cancelled, Refundable and Non Refundable]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Otter test store for automation"
    Then user select restaurant "Drinks" subcategory
    And user add product "Chocolate Milk" with "Small" modifiers for restaurant
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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

#    And user validates details on view order status page for "Otter test store for automation"

#    And user verifies order status bar for both restaurant and store cart
    Then the user fulfills the delivery order till in progress using "OrderID" and response code should be 200
    Then the user fulfills the delivery order till in progress using "BundleOrderID" and response code should be 200


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user taps on screen to close popup
    And user close Order Status Screen


    And the user clicks on User profile
    And user validate order history page for 1st Canceled order for status "Canceled" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Canceled order for status "Canceled" "US"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "BundleOrderID"


    Examples:
      | mobileNumber  | restaurant |DeliveryAddress|
      | 5550001890    | Otter test store for automation |1004 Bahama Dr, orlando|

  @DIGIX-T2424 @Retest02Dec
  Scenario Outline: DIGIX-T2424_[US][Delivery][Bundle][Order Status & Order Details][Checkmate+Conv]Validate the  order status page [Order Placed-> Customer-Cancelled, Refundable and Non Refundable]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user taps on screen to close popup
    And user close Order Status Screen


    And the user clicks on User profile
    And user validate order history page for 1st Canceled order for status "Canceled" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Canceled order for status "Canceled" "US"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "BundleOrderID"

    Examples:
      | mobileNumber  | restaurant                      |DeliveryAddress|
      | 5550001893    | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|


  @DIGIX-T2425 @BundleRegression16Oct @7NOrderDetails
  Scenario Outline: DIGIX-T2425_[US][Delivery][Bundle][Order Status & Order Details][Otter+Conv]Validate the  order status page [Order Placed-> Customer-Cancelled, Refundable and Non Refundable]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Otter test store for automation"
    Then user select restaurant "Drinks" subcategory
    And user add product "Chocolate Milk" with "Small" modifiers for restaurant
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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

    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page

    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user clicks on View Status from homepage
    And user taps on screen to close popup


    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "I made a mistake" option and click on continue
    And user select the option from popup "Cancel Order"
    And user verifies order status "Canceled" in order details
    And the user close the order details page using cross button
    And user click on back button on help screen
    And user taps on screen to close popup
    And user close Order Status Screen


    And the user clicks on User profile
    And user validate order history page for 1st Canceled order for status "Canceled" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Canceled order for status "Canceled" "US"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "OrderID"
    And verifies the "order_status" attribute is shown correctly as "CANCELED" in "consumer_orders" collection in DB for "BundleOrderID"

    Examples:
      | mobileNumber  | restaurant |DeliveryAddress|
      | 5550001894    | Otter test store for automation |1004 Bahama Dr, orlando|

  @DIGIX-T2349 @Retest02Dec
  Scenario Outline: DIGIX-T2349_[US][Delivery][Bundle/Checkout]  Verify the Checkout page for [Payment method when Payment is saved - Credit/Debit card]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on order details of seven eleven section for bundle order
    Then user validate card details under payment methods in order details page
    And user click on back button on order details screen
    And user click on order details of "<restaurant>" section for bundle order
    Then user validate card details under payment methods in order details page


    Examples:
      | mobileNumber | restaurant       |
      | 5550001746   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2360 @finalbundle @bundlefinaldix
  Scenario Outline: DIGIX-T2360_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Payment method when Payment is saved - 7E Wallet]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    And user click on order details of seven eleven section for bundle order
    Then user validate payment method in order details page
    And user click on back button on order details screen
    And user click on order details of "<restaurant>" section for bundle order
    Then user validate payment method in order details page


    Examples:
      | mobileNumber | restaurant       |DeliveryAddress|
      | 5550001747   | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|

    #Netra - 7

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

  @DIGIX-T2269
  Scenario Outline: DIGIX-T2269_[US][Delivery][Bundle] Place a Bundle order from QSR cart by [Bundling already added Store products][7NOW only]
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user go back to previous page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    And the user click on carts tab
    And the user taps on view cart button
    And the user waits for "5" seconds
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    Examples:
      | mobileNumber |    |  Restaurant  |
      | 5550001702  |     | Chicken Tendis ToGo (7 Eleven) |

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
    And the user waits for "5" seconds
    And user clicks on i icon of subtotal
    And verify the subtotal 2 restaurant and store carts
    And user click on cross button on subtotal slide
    And user clicks on i icon of order details
    And verify the order discount for 2 restaurant and store carts
    And user click on cross button on order discount slide

    Examples:
      | mobileNumber |    |  Restaurant  |                     |    DeliveryAddress           |
      | 5550001743  |     | Chicken Tendis ToGo (7 Eleven) |  | 1008 Bahama Dr, Orlando   |


  @DIGIX-T2344 @bundlefinaldix
  Scenario Outline: DIGIX-T2344_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Driver Tip element]
    Given the user logs in with "<mobileNumber>"
#    Then user change the "<DeliveryAddress>" "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user go back to previous page
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user verifies driver tip
    Then user clicks on i button
    Then  user clicks on X
    Then user clicks on arrow beside Driver tip
    Then user selecting third tip option for first cart
    Then user selecting third tip option for second cart
    Then user click on element "Add Tip"
    Then user clicks on arrow beside Driver tip
    Then user click on element Other for first cart in Driver Tip
    Then user input the value "40.00" as a driver tip
    Then user verify driver tip text "Maximum tip is $30" is displayed
    Then  user clicks on X
    Then user click on element Other for second cart in Driver Tip
    Then user input the value "40.00" as a driver tip
    Then user verify driver tip text "Maximum tip is $30" is displayed
    Then  user clicks on X
    Then user click on back button of DriverTip
    Then user clicks on arrow beside Driver tip
    Then user click on element Other for first cart in Driver Tip
    Then user input the value "20.00" as a driver tip
    Then user click on element "Add Tip"
    Then user click on element Other for second cart in Driver Tip
    Then user input the value "20.00" as a driver tip
    Then user click on element "Add Tip"
    Then user click on element "Add Tip"

    Examples:
      | mobileNumber |  |  Restaurant  |                      |    DeliveryAddress           |
      | 5550001715  |   | Chicken Tendis ToGo (7 Eleven) |   | 1008 Bahama Dr, Orlando   |

  @DIGIX-T2367
  Scenario Outline: DIGIX-T2367_[US][Delivery][Bundle/Checkout] Verify the Checkout page when Age restricted items are added [Driver Instructions]
    Given the user logs in with "<mobileNumber>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And User search for "Tobacco" by using search type "Keyword"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify Hand it to me option is selected by default
    And verify Leave at door option is not available
    And verify the ID Verification Required message
    Then the user clicks on i button of Hand it to me
    And verify Delivery of Restricted Items popup
    And the user taps on Close button
    Then the user clicks on Hand it to me field arrow
    And verify Driver Instructions popup message and Add a note for the driver fields
    And the user adds the text "ID Verification Required You must be 19 years of age or older and be present to receive your delivery. You will be asked to verify your ID on the next screen." in Add a note field
    And the user taps on Done button


    Examples:
      | mobileNumber |  |  Restaurant  |
      | 5550001884  |   | Chicken Tendis ToGo (7 Eleven) |


  @DIGIX-T2316 @BundleRegression16Oct @rerunbundle @bundlefinaldix
  Scenario Outline: DIGIX-T2316_[US][Delivery][Bundle][Order Status & Order Details] Validate the  order status page[Out for Delivery]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card

    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    Then the user fulfills the delivery order till out for delivery using "OrderID" and response code should be 200
    Then the user fulfills the delivery order till out for delivery using "BundleOrderID" and response code should be 200

    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page
    And user click on back button on help screen
    And user taps on screen to close popup
    And user clicks on View Status from homepage
    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And user click on back button on help screen in order details
    And user taps on screen to close popup
    And user clicks on View Status from homepage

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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status
    And user clicks on View Status from homepage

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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status


    Examples:
      | mobileNumber |  restaurant |
      | 5550001745  | Chicken Tendis ToGo (7 Eleven) |


  @DIGIX-T2318 @Bundle02Dec @7NOrderDetails
  Scenario Outline: DIGIX-T2318_[US][Delivery][Bundle][Order Status & Order Details] Validate the  order status page[Delivered]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card

    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And the user waits for "100" seconds
    And user close feedback screen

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
    And user click on back button on order details screen from order status
    And user close feedback screen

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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status


    Examples:
      | mobileNumber |  restaurant |
      | 5550001715   |  Chicken Tendis ToGo (7 Eleven) |

    #Hari - 9
  @DIGIX-T2317
  Scenario Outline: DIGIX-T2317_[US][Delivery][Bundle/Cart] Validate Cart Screen [After item quantity update]
    Given the user logs in with "<mobileNumber>"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Sandwiches & Fries" subcategory
    And the user add 1 "Cheese Fries" products from restaurant product detail page
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 2 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user click on plus button on 1 positioned "<restaurant>" item in cart page for bundle order
    And user click on plus button on 1 positioned seven eleven item in cart page for bundle order
    And user click on minus button on 1 positioned "<restaurant>" item in cart page for bundle order
    And user click on minus button on 1 positioned seven eleven item in cart page for bundle order
    When verify once "Apple Crisp" is deleted the item below it shifts one place up maintaining the order of "<restaurant>" items when total items are 2

    Examples:
      | mobileNumber | restaurant                      |
      | 5550001440   | Chicken Tendis ToGo (7 Eleven) |


  @DIGIX-T2342 @BundleRegression16Oct @bundlefinaldix
  Scenario Outline: DIGIX-T2342_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Driver Instructions element]
    Given the user logs in with "<mobileNumber>"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates default selected driver instruction Leave at door
    And user updates driver instructions to "Hand it to me"
    And user verifies able to exit from Driver instructions
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on order details of seven eleven section for bundle order
    And user verifies updated driver instructions in order details for "seven eleven"
    And the user go back from Order Details
    And user click on order details of "<restaurant>" section for bundle order
    And user verifies updated driver instructions in order details for "restaurant"

    Examples:
      | mobileNumber | restaurant                      |  |
      | 5550001713   | Chicken Tendis ToGo (7 Eleven) |  |

  @DIGIX-T2340 @BundleRegression16Oct  @bundlefix @finalbundle @bundlefinaldix
  Scenario Outline: DIGIX-T2340_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Delivery Time]
    Given the user logs in with "<mobileNumber>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    And user click on back btn from the Upsell page
    And user taps on continue to checkout button
    And user is navigated to checkout screen
    And user click on back btn from the Checkout page
    And verify user is on the cart page
    And user update the product quantity to 2
    And user taps on continue to checkout button
    And user click on back btn from the Checkout page
    And verify user is on the cart page
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on delivery time i button
    And user verify delivery time i button information
    And user close delivery time i button in checkout

    Examples:
      | mobileNumber |
      | 5550001711   |

  @DIGIX-T2346 @bundlefinaldix
  Scenario Outline: DIGIX-T2346_[US][Delivery][Bundle/Checkout] Verify the Checkout page for Driver Tip population based on Item Total [Maximum Tip]
    Given the user logs in with "<mobileNumber>"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on driver tip arrow
    Then user verifies under driver tip of item subtotal for "<restaurant>" items for bundle order
    Then user verifies under driver tip of item subtotal for convenience items for bundle order
    Then user driver verifies maximum tip for bundle when max tip for convenience order 30.00 and restaurant order 30.00
    And user close the driver tip popup
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on order details of seven eleven section for bundle order
    And user validate the driver tip on order details page of "seven eleven" items for bundle order
    And the user go back from Order Details
    And user click on order details of "<restaurant>" section for bundle order
    And user validate the driver tip on order details page of "restaurant" items for bundle order


    Examples:
      | mobileNumber | restaurant                      |
      | 5550001743   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2368
  Scenario Outline: DIGIX-T2368_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Delivery Fee - Subscribed User]
    Given the user logs in with "<mobileNumber>"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then verify delivery fee is zero
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on order details of seven eleven section for bundle order
    Then verify delivery fee is "0.00" for subscribed user
    And the user go back from Order Details
    And user click on order details of "<restaurant>" section for bundle order
    Then verify delivery fee is "0.00" for subscribed user of restaurant items bundle order

    Examples:
      | mobileNumber | restaurant                      |
      | 5550001885   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2362
  Scenario Outline: DIGIX-T2362_[US][Delivery][Bundle/Checkout] Verify the  Checkout page for [Delivery Fee - Non Subscribed User]
    Given the user logs in with "<mobileNumber>"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then verify delivery fee is "3.99" for selected address "<deliveryAddress>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on order details of seven eleven section for bundle order
    Then verify delivery fee is "3.99"
    And the user go back from Order Details
    And user click on order details of "<restaurant>" section for bundle order
    Then verify delivery fee is "0.00"
    Examples:
      | mobileNumber | restaurant                      | deliveryAddress         |
      | 5550001876   |Chicken Tendis ToGo (7 Eleven)  | 1004 Bahama Dr, orlando |

  @DIGIX-T2310 @BundleRegression16Oct
  Scenario Outline: DIGIX-T2310_[US][Delivery][Bundle] Verify the promo code is applied correctly for [Free Delivery Promo Code]
    Given the user logs in with "<mobileNumber>"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And verify user is on the cart page
    Then the following promotions should be validated
      | PromotionType                        | Page | PromoCode      | ExpectedDiscount | ProductName | Label               | Quantity | CartThresholdAmount |
      | promo code free delivery on $10 cart | cart | FREEDELIVERY10 | 2.99             | Apple Crisp | Promo Code Applied! | 2        | 10                  |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"


    Examples:
      | mobileNumber | restaurant                      |  |
      | 5550001705   | Chicken Tendis ToGo (7 Eleven) |  |


  @DIGIX-T2313
  Scenario Outline: DIGIX-T2313_[US][Delivery][Bundle]  Verify the promotion is applied correctly for [Basket Discounts_$Amount Off Promotion]
    Given the user logs in with "<mobileNumber>"
    When the user taps on category "Restaurants"
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And user searches for "Ready To Heat Chicken Wings - Spicy (5 Piece)"
    And user validate "<promolabel>" in product list page for "Ready To Heat Chicken Wings" is visible
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    Then the following promotions should be validated
      | PromotionType                | Page | PromoCode | ExpectedDiscount | ProductName                 | Quantity |
      | basket discounts_$off bundle | cart |           | 3                | Ready To Heat Chicken Wings - Spicy| 1        |
    And the user scroll down
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on order details of seven eleven section for bundle order
    And the user go back from Order Details
    And user gets "BundleOrderID" from order status screen
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200

    Examples:
      | mobileNumber | restaurant                      | promolabel       |
      | 5550001708   | Chicken Tendis ToGo (7 Eleven) | Buy 1 Get $3 Off |


  @DIGIX-T2302 @BundleRegression16Oct
  Scenario Outline: DIGIX-T2302_[US][Delivery][Bundle] [US][Delivery][Bundle] Place a Bundle order from with [Convenience and Restaurant Promotions]
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And user searches for "Mtn Dew 20oz"
    And the user the add 1 product from PLP
    And click on back button from SRP
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    And the user click on carts tab
    And the user taps on view cart button
    Then the following promotions should be validated
      | PromotionType           | Page | PromoCode | ExpectedDiscount | ProductName | Quantity | CartThresholdAmount |
      | spend$x_amount get $Off | cart |           | 15               | Apple Crisp | 7        | 40                  |
    And user clicks on bundle button in cart screen
    Then the following promotions should be validated
      | PromotionType     | Page | PromoCode | ExpectedDiscount | ProductName  | Label     | Quantity | expectedTotalAmount |
      | fixed$_off_bundle | cart |           | 1.5              | Mtn Dew 20oz | $1.50 off | 1        | 1.69                |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on order details of seven eleven section for bundle order
    And the user go back from Order Details
    And user gets "BundleOrderID" from order status screen
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200

    Examples:
      | mobileNumber | restaurant                      |
      | 5550001705   | Chicken Tendis ToGo (7 Eleven) |

  #Gauri -


  @DIGIX-T2261  @Bundle02Dec
  Scenario Outline: DIGIX-T2261_[US][Delivery][Bundle/Active Carts] Bundle order by [adding convenience store items to a cart]

    Given the user logs in with "<mobileNumber>"
    Then user taps on Restaurants icon in footer navigation bar for placing restaurant order
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on cart page
    And the user waits for "5" seconds
    And user clicks on bundle button in cart screen

    Examples:
      | mobileNumber |
      | 5550001740 |


  @DIGIX-T2270 @bundlefinaldix
  Scenario Outline: DIGIX-T2270_[US][Delivery][Bundle] Place a Bundle order from Store cart by [Bundling already added QSR products][7NOW only]
    Given the user logs in with "<mobileNumber>"
    Then user taps on Restaurants icon in footer navigation bar for placing restaurant order
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on cart page
#    And the user waits for "5" seconds
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates default selected driver instruction Leave at door
    And verify Leave at door field is selected by default
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"


    Examples:
      | mobileNumber |
      | 5550001703 |


  @DIGIX-T2343 @rerunbundle @bundlefinaldix
  Scenario Outline: DIGIX-T2343_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Cart Summary element]
    Given the user logs in with "<mobileNumber>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify subtotal of sevenEleven from Cart Summary of 1 items
    And user click on > icon of "<Restaurant>" from Cart Summary
    And verify subtotal of restaurant from Cart Summary of 1 items
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    And user click on order details of seven eleven section for bundle order
    And the user go back from Order Details
    And user click on order details of "<Restaurant>" section for bundle order

    Examples:
      | mobileNumber | |Restaurant|
      | 5550001714 |   |Chicken Tendis ToGo (7 Eleven)|


  @DIGIX-T2361 @Retest02Dec
  Scenario Outline: DIGIX-T2361_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Convenience Fee]
    Given the user logs in with "<mobileNumber>"
      #Then user change the "<DeliveryAddress>" "10033"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user taps on specific product by name "Red Bull 12oz"
    And the user add product to cart
    And the user go back to previous page
    And the user taps on view cart button
    And user validate details for restaurant in Cart screen "<Restaurant>"
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then click on i button of Taxes & Fees and verify the screen
    Then verify the convenience fee should be 14.75 of the item subtotal
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    And the user waits for "5" seconds
    And user click on order details of seven eleven section for bundle order
    And the user waits for "5" seconds
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page
    And the user go back from Order Details
    And user click on order details of "<Restaurant>" section for bundle order
    And the user waits for "5" seconds
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And user closes taxes & Fees in Order Details Page


    Examples:
      | mobileNumber | |Restaurant|
      | 5550001875 |   |Chicken Tendis ToGo (7 Eleven)|


  @DIGIX-T2366 @BundleRegression11Nov @bundlefinaldix
  Scenario Outline: DIGIX-T2366_[US][Delivery][Bundle][Order Status & Order Details]Place and fulfill an order through a restaurant associated with[Checkmate & Store]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And the user waits for "50" seconds
    And user close feedback screen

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
    And user click on back button on order details screen from order status
    And user close feedback screen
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
    And user clicks on help icon order details from order status
    And user close feedback screen
    And user click on back button on help screen in order details from order status
    And user close feedback screen
    And user click on home page
    And the user clicks on User profile
    And user validate order history page for 1st Complete order for status "Complete" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Complete order for status "Complete" "US"

    Examples:
      | mobileNumber | |restaurant|
      | 5550001883 |   |Chicken Tendis ToGo (7 Eleven)|


  @DIGIX-T2363 @Retest02Dec
  Scenario Outline: DIGIX-T2363_[US][Delivery][Bundle][Order Status & Order Details]Place and fulfill an order through a restaurant associated with[Otter & Store]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Drinks" subcategory
    And user add product "Chocolate Milk" with "Small" modifiers for restaurant
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And the user waits for "50" seconds
    And user close feedback screen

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
    And the user waits for "10" seconds
    And user close feedback screen
    And user click on back button on order details screen
    And user close feedback screen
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

    And user clicks on help icon order details from order status
    And user close feedback screen
    And user click on back button on help screen in order details from order status
    And user close feedback screen
    And user click on home page
    And the user clicks on User profile
    And user validate order history page for 1st Complete order for status "Complete" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Complete order for status "Complete" "US"


    Examples:
      | mobileNumber | |restaurant|
      | 5550001879 |   |Otter test store for automation|

    #Poonkodi

  @DIGIX-T2259  @bundlefinaldix
  Scenario Outline: DIGIX-T2259_[US][Delivery][Bundle] Place a Bundle order by [adding the convenience store Items to a cart containing Restaurant Items]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then user select "Fresh Food" subcategory
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    Examples:
      | mobileNumber | Restaurant      | DeliveryAddress                      |
      | 5550001700  | Chicken Tendis ToGo (7 Eleven) | 1004 Bahama Dr, orlando |


  @DIGIX-T2271
  Scenario Outline: DIGIX-T2271_[US][Delivery][Bundle] Place a Bundle order by [Bundling Store Products from the Restaurant Landing Page]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "10033"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And user scroll to "Drinks"
    And user add any 1 convenience items in selected restaurant page navigating to end of category page
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    Examples:
      | mobileNumber |  Restaurant  |DeliveryAddress|
      | 5550001704  |Chicken Tendis ToGo (7 Eleven) | 1004 Bahama Dr, orlando|


  @DIGIX-T2262 @BundleRegression16Oct
  Scenario Outline: DIGIX-T2262_[US][Delivery][Bundle/Active Carts] Bundle order by [adding restaurant items to a cart]
    Given the user logs in with "<mobileNumber>"
   #Then user change the "<DeliveryAddress>" "10033"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    Then the user go back to previous page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And user taps on back arrow button
    And the user click on carts tab
    And the user taps on view cart button
    And verify user is on the cart page
    And verify that user validates message on bundle cart
    And user clicks on got it button
    And user clicks on bundle button in cart screen

    Examples:
      | mobileNumber | Restaurant     |   DeliveryAddress                  |
      | 5550001742  |Chicken Tendis ToGo (7 Eleven) | 1004 Bahama Dr, orlando|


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
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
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



  @DIGIX-T2341 @Bundle02Dec
  Scenario Outline: DIGIX-T2341_[US][Delivery][Bundle/Checkout] Verify the Checkout page for [Your Contact Number element]
    Given the user logs in with "<mobileNumber>"
   #Then user change the "<DeliveryAddress>" "10033"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for restaurant in Cart screen "<Restaurant>"
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify order details on checkout for delivery "<mobileNumber>" for "<Restaurant>"
    And user click on mobile number checkout
    And user scrolls up and enters new mobile number "<mobileNumber>" "<newMobileNumber>" on checkout page
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    And the user navigates to Order Details
    And user validates updated contact number "<newMobileNumber>" on order details page

    Examples:
      | mobileNumber | newMobileNumber | Restaurant                      |DeliveryAddress|
      | 5550001748   | 5550001895      | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|


  @DIGIX-T2348
  Scenario Outline: DIGIX-T2348_[US][Delivery][Bundle/Checkout] Verify the  Checkout page for [Small Basket Fee]
    Given the user logs in with "<mobileNumber>"
      #Then user change the "<DeliveryAddress>" "10033"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for restaurant in Cart screen "<Restaurant>"
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    And Click on i in the Taxes & Fees and verify popup screen
    Then verify small basket fee is "1.99"
    And user close taxes and fees details
    And user click on back btn from the Checkout page
    And user update the product quantity to 10
    And user taps on continue to checkout button
    And user click on taxes and fee icon
    Then verify small basket fee is "0.00"
    And user close taxes and fees details
    Then the user click on pay button
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    Then user click on "Order Details"
    And the user scroll down
    Then verify small basket fee in order details Page

    Examples:
      | mobileNumber | Restaurant                      |DeliveryAddress|
      | 5550001745   | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|

  @DIGIX-T2309 @BundleRegression11Nov @7NOrderDetails
  Scenario Outline: DIGIX-T2309_[US][Delivery][Bundle][Order Status & Order Details] Validate the  order status page[In Progress]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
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

    Then the user fulfills the delivery order till in progress using "OrderID" and response code should be 200
    Then the user fulfills the delivery order till in progress using "BundleOrderID" and response code should be 200

    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of "<restaurant>" section for bundle order in Get Help page
    And user click on back button on help screen
    And user taps on screen to close popup
    And user clicks on View Status from homepage
    And user click on help icon in order status screen of bundle order
    And user validates Get Help screen for bundle order
    And user select help of Seven-Eleven store section for bundle order in Get Help page
    And user click on back button on help screen in order details
    And user taps on screen to close popup
    And user clicks on View Status from homepage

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
#    And user clicks on help icon order details
#    And user click on back button on help screen in order details
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status
    And user clicks on View Status from homepage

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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status

    Examples:
      | mobileNumber | restaurant |DeliveryAddress|
      | 5550001744  | Chicken Tendis ToGo (7 Eleven) |1004 Bahama Dr, orlando|

  @DIGIX-T2364 @Retest02Dec
  Scenario Outline: DIGIX-T2364_[US][Delivery][Bundle][Order Status & Order Details]Place and fulfill an order through a restaurant associated with[Stream & Store]
    Given the user logs in with "<mobileNumber>"
  #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Drinks" subcategory
    And user add product "Soft Drink" with "Large Soft Drink" modifiers for restaurant
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
#    Then user select "Fresh Food" subcategory
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card

    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And the user waits for "50" seconds
    And user close feedback screen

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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status
    And the user waits for "5" seconds
    And user close feedback screen
    And user click on home page
    And the user clicks on User profile
    And user validate order history page for 1st Complete order for status "Complete" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Complete order for status "Complete" "US"

    Examples:
      | mobileNumber | restaurant |DeliveryAddress|
      | 5550001881  | Stream test store for automation |1004 Bahama Dr, orlando|

  @DIGIX-T2385
  Scenario Outline: DIGIX-T2385_[US][Delivery][Bundle][Order Status & Order Details]Place and fulfill an bundle order with[Single Driver]
    Given the user logs in with "<mobileNumber>"
      #Then user change the "<DeliveryAddress>" "10033"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    Then the user fulfills the delivery order till out for delivery using "OrderID" and response code should be 200
    Then the user fulfills the delivery order till out for delivery using "BundleOrderID" and response code should be 200
    And verify driver is on the way

    And user click on order details of seven eleven section for bundle order
    And user verifies updated default driver instructions in order details for "restaurant"
    And the user go back from Order Details
    And user click on order details of "<Restaurant>" section for bundle order
    And user verifies updated default driver instructions in order details for "seven eleven"

    Examples:
      | mobileNumber |DeliveryAddress|Restaurant|
      | 5550001887  |1004 Bahama Dr, orlando|Chicken Tendis ToGo (7 Eleven) |


  @DIGIX-T2409
  Scenario Outline: DIGIX-T2409_[US][Delivery][Bundle][Order Status & Order Details]Place and fulfill an bundle order with[Two Drivers]
    Given the user logs in with "<mobileNumber>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order till in progress using "OrderID" and response code should be 200
    Then the user fulfills the skipkart using "OrderID" and and response code should be 200

    And user gets "BundleOrderID" from order status screen
    Then the user fulfills the delivery order till in progress using "BundleOrderID" and response code should be 200
    When the user fulfills the skipkart for bundle using "BundleOrderID" and and response code should be 200

    Then user verifies transaction details in DB for "OrderID"
    And user click on order details of seven eleven section for bundle order
    And user verifies updated default driver instructions in order details for "restaurant"
    And the user go back from Order Details
    And user click on order details of "<Restaurant>" section for bundle order
    And user verifies updated default driver instructions in order details for "seven eleven"

    Examples:
      | mobileNumber |DeliveryAddress|Restaurant|
      | 5550001888  |1004 Bahama Dr, orlando|Chicken Tendis ToGo (7 Eleven) |



    #P3 test cases - automated
#  @DIGIX-T2263 @P3Bundle7Now
#  Scenario Outline: DIGIX-T2263_[US][Delivery][Bundle] Attempt to Bundle order with only Store items in the cart with [No Bundle option is displayed]
#    Given the user logs in with "<mobileNumber>"
#    #    #Then user change the "<DeliveryAddress>" "10033"
#    Then user clicks on "convenience" Category
#    Then user select "Fresh Food" subcategory
#    When the user taps on category "Fruits & Veggies"
#    And the user the add 1 product from PLP
#    And the user taps on view cart button
#    And verify user is on the cart page
#    And Verify that user is not seeing any Any Items Now option to Bundle
#    And user taps on continue to checkout button
#    Then verify Last chance before checkout screen
#    And user is navigated to checkout screen
#    When User makes payment with "Default" card
#    And click on view order status and get "OrderID"
#
#    Examples:
#      | mobileNumber |DeliveryAddress|
#      | 5550001701  |1956 Lake Fountain Dr, Orlando, FL|


  @DIGIX-T2327 @Retest02Dec
  Scenario Outline: DIGIX-T2327_[US][Delivery][Bundle][Order Status & Order Details]Place and fulfill an order through a restaurant associated with[OLO & Store]
    Given the user logs in with "<mobileNumber>"
  #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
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

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And the user waits for "50" seconds
    And user close feedback screen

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
    And user click on back button on order details screen from order status
    And user close feedback screen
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
    And user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status

    And the user clicks on User profile
    And user validate order history page for 1st Complete order for status "Complete" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Complete order for status "Complete" "US"


    Examples:
      | mobileNumber  |restaurant|
      | 5550001709   |Kitchen Sink Houston |

  @DIGIX-T2365 @BundleRegression11Nov @finalbundle
  Scenario Outline: DIGIX-T2365_[US][Delivery][Bundle][Order Status & Order Details]Place and fulfill an order through a restaurant associated with[Toast & Store]
    Given the user logs in with "<mobileNumber>"
  #Then user select the delivery address "46677"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Soda" subcategory
    And the user add 1 "Pepsi" products from restaurant product list page
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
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

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200
    And the user waits for "50" seconds
    And user close feedback screen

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
    And user click on back button on order details screen from order status
    And user close feedback screen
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
    And  user clicks on help icon order details from order status
    And user click on back button on help screen in order details from order status

    And the user clicks on User profile
    And user validate order history page for 1st Complete order for status "Complete" "US"
    And user click on back button on Order History
    And user click on back button on Order History
    And user validate order history page for 2nd Complete order for status "Complete" "US"

    Examples:
      | mobileNumber |    |  restaurant  |
      | 5550001882  |     | Toast Test store for QA Automation |



  @DIGIX-T2374 @Retest02Dec
  Scenario Outline: DIGIX-T2374_[US][Delivery][Bundle]Validate the order status and details reflects the cancellation when[Store removes the only item in the order & merchant cancelled OLO order]
    Given the user logs in with "<mobileNumber>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Sides & Drinks" subcategory
    And the user add 1 "Baked Beans" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on Add Items Now to bundle the order
    Then user select "Drinks" subcategory
    When the user taps on category "Soda"
    And the user the add 1 product from PLP of seven eleven after restaurant for bundle
    And the user taps on view cart button
    And user click on bundle button when available
    And the user waits for "5" seconds
    And user clicks on Manage Substitutions link
    And user selects the don't substitute any items option
    When the user taps on Save button in substitutions page
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    When Get OrderLookUp api is requested with order id "BundleOrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    When User cancel the order with OLO merchant API details "BundleOrderID" 200
    Then the response status should be 200
    And user click on "Order Details"
    And user verifies order status "Canceled" in order details
    And user click on TaxAndFee on OrderDetails page
    And user closes taxes & Fees in Order Details Page
    And user go back from Order Details
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Order_Cancel_Status api is updated with order id for single item
    Then the response status should be 200

    Then the user validates "Kitchen Sink Houston has canceled your order. A refund has been issued." text is present on the screen
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user is navigated to user profile screen
    And user select currently placed seven-Eleven order in order history page
    And verify user is on the Order Details Page and user validates order details


    Examples:
      | mobileNumber |  | Restaurant           | product                                         |
      | 5550001886     |  | Kitchen Sink Houston | Red Bull Iced Vanilla Berry Winter Edition 12oz |


    ########## P2 New Development  #######

  @DIGIX-T2275
  Scenario Outline: DIGIX-T2275_[US][Delivery][Bundle/Active Carts] Validate Active Cart Screen [After item quantity update]
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Tiramisu" products from restaurant product detail page
    Then user select restaurant "Burgers" subcategory
    And the user add 1 "House Burger" products from restaurant product list page

    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
    Then the user clicks on 7-Eleven icon in footer navigation bar

    When the user taps on category "Deals"
    And the user taps on specific product by name "Banana"
    And the user add product to cart
    And the user taps on specific product by name "Red Bull 12oz"
    And the user add product to cart
    And click on back button from category "Deals"
    And the user navigates to Active Cart
    Then the user verifies the Active cart page

    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen

    And user update the product quantity of mentioned product "Banana"
    And the user scroll down
    And user update the product quantity of mentioned product "Tiramisu"
    And the user closes the cart

    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen

    And user decrease the product quantity of mentioned product "Banana"
    And the user scroll down
    And user decrease the product quantity of mentioned product "Tiramisu"
    And the user closes the cart

    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen

    And user remove the product mentioned product "Banana"
    And the user scroll down
    And user remove the product mentioned product "Tiramisu"
    And the user closes the cart

    And validate active cart page for "7-Eleven" with the following products:
      | 1 x Red Bull 12oz         |
    Then validate active cart page for "<restaurant>" with the following products:
      | 1 x House Burger          |


    Examples:
      | mobileNumber | restaurant |
      | 5550001440  | Rails Test Vendor |

  @DIGIX-T2295 @BundleP2
  Scenario Outline: DIGIX-T2295_[US][Delivery][Bundle/Cart] Validate Cart Screen when user clicks on [+Add Items from Restaurant Section]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on Add Items for bundle the order
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user click on bundle button when available
    And user click on Add Items for cart type "Restaurant"
    Then user select restaurant "Sandwiches & Fries" subcategory
    And the user add 1 "French Fries" products from restaurant product detail page
    And the user taps on view cart button
    And verify user is on the cart page

    Examples:
      | mobileNumber | restaurant |
      | 5550001441  | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2297 @Retest02Dec @BundleRegression_Rerun
  Scenario Outline: DIGIX-T2297_[US][Delivery][Bundle/Cart] Validate Cart Screen when user clicks on [+Add Items from 7-Eleven]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on Add Items for bundle the order
    When the user taps on category "Deals"
    And the user the add 1 product from PLP of seven eleven after restaurant for bundle
    And the user taps on view cart button
    And verify user is on the cart page
    And user click on bundle button when available
    And user click on Add Items for cart type "Convenience"
    And User search for "Mtn Dew 20oz" by using search type "Keyword"
    And the user the add 1 product from PLP
    And click on back button from SRP
    And the user taps on view cart button
    And the user waits for "5" seconds
    And verify user is on the cart page

    Examples:
      | mobileNumber | restaurant |
      | 5550003808  | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2296 @BundleRegression_Rerun
  Scenario Outline: DIGIX-T2296_[US][Delivery][Bundle] Create a Bundle Cart with [QSR and Age restricted Items]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "32806"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And User search for "Tobacco" by using search type "Keyword"
    And the user the add 1 product from PLP
    And click on back button from SRP
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user go back to previous page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "<Restaurant>"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And verify Hand it to me option is selected by default
    And verify the ID Verification Required message

    Examples:
      | mobileNumber |  |  Restaurant  |
      | 5550001884  |   | Chicken Tendis ToGo (7 Eleven) |

  @DIGIX-T2319
  Scenario Outline: DIGIX-T2319_[US][Delivery][Bundle/Cart] Bundle Cart Option is Disabled When Restaurant is [Closed]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user search and taps on closed restaurant "<restaurant>"
    Then user select restaurant "Rice" subcategory
    And user add product "Veg Palao" with "Hot" modifiers for restaurant
    Then click on back arrow from restaurant page
    And user click on cancel button from restaurant search bar

    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user verify bundle validation

    Examples:
      | mobileNumber |   restaurant  |
      | 5550003804  |   Telangana House |

  @DIGIX-T2320 @BundleP2 @bundlerreun @BundleRegression_Rerun
  Scenario Outline: DIGIX-T2320_[US][Delivery][Bundle/Cart] Bundle Cart Option is Disabled When Restaurant is [not accepting orders]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user search and taps on closed restaurant "<restaurant>"
    Then user select restaurant "Chips" subcategory

    And the user add 1 "Chips" products from restaurant product list page
    Then click on back arrow from restaurant page
    And user click on cancel button from restaurant search bar

    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user verify bundle validation

    Examples:
      | mobileNumber |   restaurant  |
      | 5550003805  |   Doghouse |

  @DIGIX-T2321 @BundleP2
  Scenario Outline: DIGIX-T2321_[US][Delivery][Bundle/Cart] Bundle Cart Option is Disabled When Restaurant is [Out of Delivery Range]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "32806"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user search and taps on closed restaurant "<restaurant>"
    Then user select restaurant "Rice" subcategory
    And user add product "Veg Palao" with "Hot" modifiers for restaurant
    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
    And user click on cancel button from restaurant search bar

    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user add 1 "Gatorade Cool Blue 28oz" products from product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user verify bundle validation

    Examples:
      | mobileNumber |   restaurant  |
      | 5550003806  |   Telangana House |

  @DIGIX-T2311 @BundleP2 @finalbundle
  Scenario Outline: DIGIX-T2311_[US][Delivery][Bundle] Verify the Free Delivery promo code for Bundle is not applicable for [Convenience Delivery]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 6
    And user enter Promo Code "FREEDELIVERY12"
    Then the user validates promo code "This promo code cannot be applied." is not applied for bundle
    And the user click on back arrow from promo screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    Examples:
      | mobileNumber |
      | 5550003800   |

  @DIGIX-T2312 @BundleP2
  Scenario Outline: DIGIX-T2312_[US][Delivery][Bundle] Verify the Free Delivery promo code for Bundle is not applicable for [QSR Delivery]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 4
    And user enter Promo Code "FREEDELIVERY12"
    Then the user validates promo code "This promo code cannot be applied." is not applied for bundle
    And the user click on back arrow from promo screen

    Examples:
      | mobileNumber |
      | 5550003801   |

  @DIGIX-T2314 @BundleP2
  Scenario Outline: DIGIX-T2314_[US][Delivery][Bundle] Verify the Bundle promotion is not applicable  for [Individual Convenience Cart]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 4

    Examples:
      | mobileNumber |
      | 5550003802   |

  @DIGIX-T2315 @BundleP2 @finalbundle
  Scenario Outline: DIGIX-T2315_[US][Delivery][Bundle] Verify the Bundle promotion is not applicable  for [Individual QSR Cart]
    Given the user logs in with "<mobileNumber>"
#    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 4

    Examples:
      | mobileNumber |
      | 5550003804   |

  @DIGIX-T2273 @BundleP2 @BundleRegression_Rerun
  Scenario Outline: DIGIX-T2273_[US][Delivery][Bundle/Active Carts] Verify Only available Restaurants are shown in Bundle View
    Given the user logs in with "<mobileNumber>"
#    #Then user select the delivery address "38077"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    Then the user go back to previous page

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user search and taps on closed restaurant "<restaurant1>"
    Then user select restaurant "Rice" subcategory
    And user add product "Veg Palao" with "Hot" modifiers for restaurant
    Then click on back arrow from restaurant page
    And user click on cancel button from restaurant search bar

    And the user navigates to Active Cart
    Then the user verifies the Active cart page

    And the user taps on view cart button
    And verify user is on the cart page
    And user verify bundle validation

    And the user closes the cart

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user search and taps on closed restaurant "<restaurant2>"
    Then user select restaurant "Chips" subcategory
    And the user add 1 "Chips" products from restaurant product list page
    And the user taps on view cart button
    And the user closes the cart
    Then click on back arrow from restaurant page
    And user click on cancel button from restaurant search bar

    And the user navigates to Active Cart
    Then the user verifies the Active cart page

    And the user taps on view cart button
    And verify user is on the cart page
    And user verify bundle validation


    Examples:
      | mobileNumber | restaurant1 | restaurant2 |
      | 5550003807  | Telangana House | Doghouse |
