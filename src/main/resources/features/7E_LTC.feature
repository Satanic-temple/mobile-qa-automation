@7Eleven_LTC
Feature: LTC

  @DIGIX-T3538
  Scenario:DIGIX-T3538_Verify that LTC is appearing as restaurant in 7-11 App under New to Deliver Section for MP Address
    Given the user logs in the app
    Then verify New Delivery section is displayed
    And the user taps on restaurant "Laredo Taco Company"

  @DIGIX-T3539
  Scenario:DIGIX-T3539_Verify that Laredo Taco Company is coming as restaurant when user search with "Laredo" keyword
    Given the user logs in the app
    Then the user search for 'Laredo'
    And verify 'Laredo Taco Company' restaurant is available in search result

  @DIGIX-T3542
  Scenario:DIGIX-T3542_Verify that user can Add the Active Carts button to the top right of the homepage this will always take the user to Active Carts page
    Given the user logs in the app
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And click on back button from category "Best Sellers"
    Then user taps on cart for both apps
    Then the user verifies the Active cart page

  @DIGIX-T3540
  Scenario:DIGIX-T3540_Verify that “restaurants” section on Order screen to “New! Order Your Way” and “Convenience” section to “Everyday Essentials” is changed in 7-11 App
    Given the user logs in the app
    Then user verify text 'Restaurants' is not displayed
    Then user verify text 'Convenience' is not displayed
    Then verify New Delivery section is displayed
    Then the user click on back button from New to delivery section
    Then verify Essentials Anytime, Anywhere section is displayed


  @DIGIX-T3543
  Scenario:DIGIX-T3543_Verify that 7-11 APP with more than 1 Restaurant (Other Restaurants including LTC)
    Given the user logs in the app
    Then verify New Delivery section is displayed
    Then the user click on all restaurant

  @DIGIX-T3545
  Scenario:DIGIX-T3545_Verify the Re order option should not be display for LTC Orders
    Given the user logs in the app
    Then verify New Delivery section is displayed
    And the user taps on restaurant "Rails Test Vendor"
    Then user select restaurant "Test Category - Category Name" subcategory
    And the user add 1 "Product Name" products from restaurant product detail page
    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When the user click on pay button
    And click on view order status and get "OrderID"

    Then the user fulfills the delivery order using "OrderID" and response code should be 200

    Then user close order status screen
    And user close feedback popup on order status page
    Then user close order status screen
    Then the user click on back button from New to delivery section
    And user click on home page
    And user is navigated to user profile screen

    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven

    And user checks "Delivery" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user selects the recent order

    And verify that Reorder option should not be display

  @DIGIX-T3544
  Scenario:DIGIX-T3544_Verify the Order history should show all transactions related to LTC and Bundle Orders
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then verify New Delivery section is displayed
    And the user taps on restaurant "Rails Test Vendor"
    Then user select restaurant "Test Category - Category Name" subcategory
    And the user add 1 "Product Name" products from restaurant product detail page
    And click on back arrow from restaurant page
    Then the user click on back button from New to delivery section
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page
    And user clicks on bundle button in cart screen

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When the user click on pay button

    And click on view order status and get "OrderID"
    And user gets "BundleOrderID" from order status screen

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then the user fulfills the delivery order using "BundleOrderID" and response code should be 200

    Then user close order status screen
    And user close feedback popup on order status page
    Then user close order status screen

    And user click on home page
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven

    And user checks "Delivery" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user selects the recent order