@3PL

Feature:  3PL

  @DIGIX-T2728
    Scenario Outline: DIGIX-T2728_[US][Delivery][3PL]Validate full delivery flow using[Postmates partner without manual webhook triggers]
      Given the user logs in with "<mobileNumber>"
      Then user select the delivery address "16545"
      When the user taps on category "Best Sellers"
      And the user the add 1 product from PLP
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
      And the user waits for "10" seconds
      Then response should contain following attributes values
        | shipping.quote.provider | postmates |
        | order_status            | submitted |
      When  Order_In_Progress_Status api is updated with order id
      Then the response status should be 200
      And the response body should contain the expected Order_In_Progress_Status attributes

      And the user waits for "240" seconds
      And the user scroll down
      And the user waits for "240" seconds
      And the user scroll down
      And the user waits for "240" seconds

      And user close feedback screen
      And the user navigates to Order Details
      Then validate order status is out for delivery

      Examples:
        | mobileNumber |  |
        | 3313330706   |  |

  @DIGIX-T2729
  Scenario Outline: DIGIX-T2729_[US][Delivery][3PL][ConV]Verify full delivery process of a ConV order using[Doordash partner]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35803"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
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

    When "dasher_confirmed" accept post request is sent for "OrderID" "35803"
    Then the response status should be 200

    When "dasher_enroute_to_pickup" accept post request is sent for "OrderID" "35803"
    Then the response status should be 200

    When "dasher_picked_up" accept post request is sent for "OrderID" "35803"
    Then the response status should be 200

    When "dasher_enroute_to_dropoff" accept post request is sent for "OrderID" "35803"
    Then the response status should be 200

    When "dasher_dropped_off" accept post request is sent for "OrderID" "35803"
    Then the response status should be 200

#    And the user navigates to Order Details
#    Then validate order status is out for delivery

    Examples:
      | mobileNumber |
      | 3313330707   |

  @DIGIX-T2730 @36604_Store_check
    Scenario Outline: DIGIX-T2730_[US][Delivery][3PL][ConV]Validate order reroute from SkipCart to DoorDash when[SkipCart cancels early]
      Given the user logs in with "<mobileNumber>"
      Then user select the delivery address "36604"
      When the user taps on category "Best Sellers"
      And the user the add 1 product from PLP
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
#      Then response should contain following attributes values
#      | shipping.quote.provider | skipcart |
    When  Order_In_Progress_Status api is updated with order id
      Then the response status should be 200
      And the response body should contain the expected Order_In_Progress_Status attributes
      When order is bulk fulfilled using fulfil api
      Then the response status should be 200
      And the response body should contain the expected fulfil attributes

#    And the user waits for "240" seconds
#    And the user scroll down
#    And the user waits for "240" seconds
#    And the user scroll down
#    And the user waits for "240" seconds
#    And the user scroll down

      When Send a POST request to  skipcart_cancelled by driver by using Skipcart API
      Then the response status should be 200

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
      Then response should contain following attributes values
        | shipping.quote.provider | doordash |

      When "dasher_confirmed" accept post request is sent for "OrderID" "36604"
      Then the response status should be 200

      When "dasher_enroute_to_pickup" accept post request is sent for "OrderID" "36604"
      Then the response status should be 200

      When "dasher_picked_up" accept post request is sent for "OrderID" "36604"
      Then the response status should be 200

      When "dasher_enroute_to_dropoff" accept post request is sent for "OrderID" "36604"
      Then the response status should be 200

      When "dasher_dropped_off" accept post request is sent for "OrderID" "36604"
      Then the response status should be 200

    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery

      Examples:
        | mobileNumber |
        | 5550001929   |

  @DIGIX-T2731
  Scenario Outline: DIGIX-T2731_[US][Delivery][3PL][ConV]Validate order reroute from DoorDash to SkipCart when[DoorDash cancels early]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "36999"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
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

    When "delivery_cancelled" accept post request is sent for "OrderID" "36999"
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200
    Then the response status should be 200

    And user close feedback screen
    And the user navigates to Order Details
    Then validate order status is out for delivery

    Examples:
            | mobileNumber |
            | 5550001930   |



