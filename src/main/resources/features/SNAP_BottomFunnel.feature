@Snap_Bottom
Feature: SNAP_BottomFunnel

  @CANOWV2-T12016
  Scenario Outline: CANOWV2-T12016_Verify user is able to add EBT card successfully from checkout page.
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName       |
      | Big Gulp Pepsi 30oz |
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user scroll down
    And user select the add payment method
    And user click on ebt card
    And Add EBT card number "<cardNumber>"
    And user verify "Success!" message is displayed
    And click on GotIt
    And user checks for added EBT card if not then add
    And user navigates to home screen from checkout page
    And user is navigated to user profile screen
    And click on Payment Methods in user profile
    And user click on added ebt card in payment methods in user profile
    Then user click on delete card icon
    And user click on delete button

    Examples:
      | mobileNumber | cardNumber          |
      | 5550005930   | 9999878675676767879 |


  @CANOWV2-T12018
  Scenario Outline: CANOWV2-T12018_Verify both SNAP label and item promo labels are displayed in cart for when EBT items are added to cart.
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Big Gulp Pepsi 30oz            |
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And verify snap tag
    And verify promotion label is visible before SNAP in cart

    Examples:
      | mobileNumber |
      | 5550005931   |

  @CANOWV2-T12020
  Scenario Outline: CANOWV2-T12020_Verify that checkout page first displays SNAP EBT bottom sheet for new user whose EBT card is not added already and cart has EBT items.
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "38463"
    And the user navigates to Seven-Eleven screen
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user validates EBT Bottom sheet is visible
    And user verify text and click on get started
    And Add EBT card number "<cardNumber>"
    And user verify "Success!" message is displayed
    And click on GotIt
    And user checks for added EBT card if not then add

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | cardNumber          |
      | 5550005932   | 5550005932@tcstestmail.com | Renata    | Mills    | 32806   | US      | 9999878675676767879 |

  @CANOWV2-T12025 @CANOWV2-T12055
  Scenario Outline: CANOWV2-T12025_Verify that user is not able to make payment with EBT card alone where as EBT card doesn't cover fees, tax and tip. (EBT can only be used on food items which are SNAP eligible)
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName       |
      | Big Gulp Pepsi 30oz |
      | Beef Mini Tacos 10pc |
    Then user select the delivery address "38077"
    And user is navigated to user profile screen
    And click on Payment Methods in user profile
    And And user click on added credit card in payment methods in user profile
    And The user close the load with payment method screen
    And user close user profile
    And the user navigates to cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And user checks for added EBT card if not then add
    And snap item subtotal should match with eligible amount in ebt
    And user verify text "Additional payment method required to cover non-eligible SNAP EBT items" is displayed
    And user checks pay btn "disabled" in checkout
    And the user scroll down
    And user select the add payment method
    And user add new Credit or Debit card for account
    And user verify text "Additional payment method required to cover non-eligible SNAP EBT items" is not displayed
    And user checks pay btn "enabled" in checkout
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"


    Examples:
      | mobileNumber | ebtPin |
      | 5550005933   | 1234   |


  @CANOWV2-T12137 @CANOWV2-T12047 @CANOWV2-T12059
  Scenario Outline: CANOWV2-T12137_Verify that user gets cashback for the subtotal paid with EBT card
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName       |
      | Big Gulp Pepsi 30oz |
    Then user select the delivery address "38463"
    Then the user clicks on User profile
    And click on Payment Methods
    And user click on added ebt card in payment methods in user profile
    Then user click on the Check Balance
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    Then the user should see the available balance, date, and time correctly
    And the user click on back button in nav
    And the user click on back button in nav
    And user close user profile
    And the user navigates to cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And user stores item subtotal
    And snap item subtotal should match with eligible amount in ebt
    And user clicks on chevron of EBT card in checkout
    Then user click on the Check Balance
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    Then the user should see the available balance, date, and time correctly
    And matches EBT balance from profile payment method with checkout
    And user enters dollar "1.00" in EBT custom amount
    And user close EBT Bottom sheet in checkout
    And user scroll to "Pay"
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback popup
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    And user verify text "Order History" is displayed
    And user validate 7-Eleven cashback is 5-percent of subtotal
    And user selects recent order from order history or transaction history
    And user verify full or partial text "7-Eleven Gold Pass™ Free" is displayed


    Examples:
      | mobileNumber | ebtPin |
      | 5550005934   |  1234|

  @CANOWV2-T12108
  Scenario Outline: CANOWV2-T12108_Verify End to End for Conv Pickup order with EBT+7-Eleven Wallet
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName         |
      | Big Gulp Pepsi 30oz   |
      | Beef Mini Tacos 10pc |
    Then user select the pickup store "38463"
    And the user navigates to cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And snap item subtotal should match with eligible amount in ebt
    And verify 7-Eleven Wallet is displayed
    And user checks for added EBT card if not then add
    Then user captures used payment methods on checkout page
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"
    And user validates order status screen when orderType is "Pickup" and order status "Order Placed"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Then user validates payment methods in order details page


    Examples:
      | mobileNumber | ebtPin |
      | 5550005935   | 1234   |

  @CANOWV2-T12104
  Scenario Outline: CANOWV2-T12104_Verify End to End for Conv delivery order with EBT+7-Eleven Cash
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName         |
      | Big Gulp Pepsi 30oz |
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And snap item subtotal should match with eligible amount in ebt
    And user verifies display of cashback component
    And 7-Eleven cashback toggle is off by default
    And the user Click On CashBack Toggle Button in Cart
    And user checks for added EBT card if not then add
    Then user captures used payment methods on checkout page
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"
    And user validates order status screen when orderType is "Delivery" and order status "Order Placed"
    Then the user fulfills the pickup order using "OrderID" and the response status code should be 200
    Then user close feedback screen
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Then user validates payment methods in order details page


    Examples:
      | mobileNumber | ebtPin |
      | 5550005936   | 1234   |

  @CANOWV2-T12112 @inProgress
  Scenario Outline: CANOWV2-T12112_Verify End to End for Bundle order with EBT+Card (Cancel one order)
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And the user clicks on 7-Eleven icon in footer navigation bar
    And the user scroll down
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Otter test store for automation"
#    Then user select restaurant "Drinks" subcategory if banner not available
    And the user scroll down
    Then user select restaurant "Drinks" subcategory
    And user add product "Chocolate Milk" with "Small" modifiers for restaurant
    And the user taps on view cart button
    And user validates details in cart screen for bundle order for selected "<Restaurant>"
    And user clicks on bundle button in cart screen
    And user validate details for Cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And snap item subtotal should match with eligible amount in ebt
    And 7-Eleven cashback toggle is off by default
    And user verify text "7-Eleven Wallet" is not displayed
    And user checks for added EBT card if not then add
    And verify the added "card" details in checkout page
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"
    And user validates order status screen when orderType is "Delivery" and order status "Order Placed"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    And click on help icon on order details screen
    And the user want to perform following action on help page "I want to cancel my order"
    And the user select "Taking too long" option and click on continue
    And the user validates "The store has received your order and is in the process of putting it together." text or content is present on the screen
    And user click on element "Cancel Order"
    And the user validates "Canceled" text or content is present on the screen
    #And refund


    Examples:
      | mobileNumber | ebtPin | Restaurant |
      | 5550005937   | 1234   | Hooters    |

  @CANOWV2-T12120
  Scenario Outline: CANOWV2-T12120_Verify End to End for Conv pickup order with EBT+Wallet+7-Eleven Cash
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName         |
      | Big Gulp Pepsi 30oz   |
      | Beef Mini Tacos 10pc |
    Then user select the pickup store "38463"
    And the user navigates to cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And snap item subtotal should match with eligible amount in ebt
    And user verifies display of cashback component
    And 7-Eleven cashback toggle is off by default
    And the user Click On CashBack Toggle Button in Cart
    And verify 7-Eleven Wallet is displayed
    And user checks for added EBT card if not then add
    Then user captures used payment methods on checkout page
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"
    And user validates order status screen when orderType is "Pickup" and order status "Order Placed"
    Then the user fulfills the pickup order using "OrderID" and the response status code should be 200
    Then user close feedback screen
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Then user validates payment methods in order details page


    Examples:
      | mobileNumber | ebtPin |
      | 5550005938   | 1234   |

  @CANOWV2-T12116
  Scenario Outline: CANOWV2-T12116_Verify End to End for Conv delivery order with EBT+Card+7-Eleven cash
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName          |
      | Big Gulp Pepsi 30oz                     |
      | Beef Mini Tacos 10pc |
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And snap item subtotal should match with eligible amount in ebt
    And user verifies display of cashback component
    And 7-Eleven cashback toggle is off by default
    And the user Click On CashBack Toggle Button in Cart
    And verify the added "card" details in checkout page
    And user checks for added EBT card if not then add
    Then user captures used payment methods on checkout page
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"
    And user validates order status screen when orderType is "Delivery" and order status "Order Placed"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Then user validates payment methods in order details page


    Examples:
      | mobileNumber | ebtPin |
      | 5550005939   | 1234   |

  @CANOWV2-T12122
  Scenario Outline: CANOWV2-T12122_Verify End to End for Conv delivery order with EBT+Card+Wallet+7Eleven Cash
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName          |
      | Kit Kat 1.5oz  |
      | Beef Mini Tacos 10pc |
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And verify snap tag
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then user stores snap item prices in checkout
    And the user close cart summary
    And user scroll to "Pay"
    And snap item subtotal should match with eligible amount in ebt
    And user verifies display of cashback component
    And 7-Eleven cashback toggle is off by default
    And the user Click On CashBack Toggle Button in Cart
    And user checks for added EBT card if not then add
    And user selects an additional payment method along with the existing one
    #And user select the add payment method
#    And Select "7-Eleven Wallet" payment method from bottom sheet
    And verify 7-Eleven Wallet is displayed
    And the user scroll up
    Then user clicks on arrow beside Driver tip
    Then user click on element Other for first cart in Driver Tip
    Then user input the value "10.00" as a driver tip
    Then user click on element "Add Tip"
    Then user click on element "Add Tip"
    And user scroll to "Pay"
    And verify the added "card" details in checkout page
    Then user captures used payment methods on checkout page
    And the user click on pay button
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    And click on view order status and get "OrderID"
    And user validates order status screen when orderType is "Delivery" and order status "Order Placed"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Then user validates payment methods in order details page


    Examples:
      | mobileNumber | ebtPin |
      | 5550005960   | 1234   |

  @CANOWV2-T12095
  Scenario: CANOWV2-T12095_Verify that EBT option is not supported for Canada
    Given the user logs in and add "1" products when order type is "delivery", country is "CA",store is "32107" from Excel sheet category "availableProductsSNAP_32107"
    Then user select the delivery address "32107"
    And user is navigated to user profile screen
    And click on Payment Methods in user profile
    And And user click on added credit card in payment methods in user profile
    And The user close the load with payment method screen
    And user close user profile
    And the user navigates to cart screen
    And verify snap tag is not there
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    And verify snap tag is not there
    And the user close cart summary
    And user scroll to "Pay"
    And user verify text "Additional payment method required to cover non-eligible SNAP EBT items" is not displayed
    And user verify text "We now accept EBT!" is not displayed
    And user select the add payment method
    And ebt card is not present as a payment method in checkout
    And user add new Credit or Debit card for account
    And user checks pay btn "enabled" in checkout
