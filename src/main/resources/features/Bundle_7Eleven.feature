
 @Bundle7Eleven
Feature:  Bundle Scenarios
 
  @DIGIX-T2299 @qsrbundle711  @29Sep7Eleven #7Eleven Only
  Scenario Outline: DIGIX-T2299_[US][Delivery][Bundle] Place a Bundle order from QSR cart by [Bundling already added Store products][7-Eleven only]
    Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user go back to previous page
    And the user scroll up
    And the user scroll up
    And the user taps on restaurant "New to Delivery"
    And the user taps on category "Toast Test store for QA Automation"
    Then user select restaurant "Soda" subcategory
    And the user add 1 "Pepsi" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    And the user waits for "5" seconds
    And user clicks on bundle button in cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200

    Examples:
      | mobileNumber ||address|
      | 5550001706 | | 8701 Cypress Waters Blvd, Irving TX|

      
        @DIGIX-T2300  @qsrbundle711 @29Sep7Eleven #7Eleven Only
  Scenario Outline: DIGIX-T2300_[US][Delivery][Bundle] Place a Bundle order from Store cart by [Bundling already added QSR products][7-Eleven only]
          Given the user logs in with "<mobileNumber>"
    #Then user change the "<DeliveryAddress>" "46677"
    And the user taps on restaurant "New to Delivery"
          And the user taps on category "Toast Test store for QA Automation"
          Then user select restaurant "Soda" subcategory
          And the user add 1 "Pepsi" products from restaurant product list page
          And the user taps on view cart button
          And the user closes the cart
          Then click on back arrow from restaurant page
          And user click on back button of new to delivery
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

    Examples:
      | mobileNumber | DeliveryAddress|
      | 5550001707  | 1004 Bahama Dr, orlando|


