@StoreApp
Feature: Store App Api scenarios

  @DIGIX-T3124
  Scenario Outline: [iPad][Pickup]Verify that order out for delivery once user click on hand to customer in check out screen
    Given user Provided the OrderId Number <orderIdvar>
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When order is bulk fulfilled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    Then the user waits for "10" seconds

    When user is on Store App Registration Page with "33126"
    Then user validates the Store Details Page in iPad "33126"
    Then user validates the Order Details <orderIdvar> and OrderType "PickUp" On checkOut Page
    Then user validates the Order HandeOver Successful for OrderType "PickUp"

    Examples:
      | orderIdvar         |
      | "1760375069882753" |

  @DIGIX-T3005
  Scenario Outline: [iPad][Delivery]Verify that order out for delivery once user click on hand to driver in check out screen
    Given user Provided the OrderId Number <orderIdvar>
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When order is bulk fulfilled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    Then the user waits for "10" seconds

    When user is on Store App Registration Page with "41024"
    Then user validates the Store Details Page in iPad "41024"
    Then user validates the Order Details <orderIdvar> and OrderType "Delivery" On checkOut Page
    Then user validates the Order HandeOver Successful for OrderType "Delivery"

    When Skipkart_OutForDelivery post request is sent for orderID
    Then the response status should be 200

    When Skipkart_GeoFenceDropOff post request is sent for orderID
    Then the response status should be 200

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200

    Examples:
      | orderIdvar         |
      | "1760374474504115" |




