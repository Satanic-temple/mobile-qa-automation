@HelpCenterAmruta
Feature: Login 7Now Functionality

  @DIGIX-T3139N @DIGIX-T3141
  Scenario:DIGIX-T3139_DIGIX-T3141_7Now-Verify active order banner with order selection pop up for bundle order with unified build
    Given the user logs in the app
    Then user select the delivery address "38077"

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Stream test store for automation"
    Then user select restaurant "Drinks" subcategory
    And user add product "Soft Drink" with "Large Soft Drink" modifiers for restaurant
    And click on back arrow from restaurant page

    Then the user clicks on 7-Eleven icon in footer navigation bar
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

    And user close order status screen
    And user click on home page
    And user is navigated to user profile screen

    And user scroll down to "Help Center" be visible
    And user click on "Help Center"

    Then user click on active order banner
    Then user validates Help screen for active screen

  @DIGIX-T2967N
  Scenario: DIGIX-T2967N-Canadian- Verify 'Cancel My Order' deeplink should redirect user to the Help screen for active deliver orders
    Given the user logs in the app
    And user select the delivery address "39216"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"

    And user close order status screen
    And user click on home page
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user click on Order Changes and Issues in Help Center

    And user click on chevron of "Can I cancel an order that was already placed?"
    And user scroll to "Cancel My Order"
    And user click on element "Cancel My Order"
    And user verify text "Help" is displayed.


  @DIGIX-T2103N
  Scenario: DIGIX-T2103N-Verify "Help Center" tab is located under the screen divider below "Preferences" in Account page of 7E/&N app.
    Given the user logs in the app
    And user select the delivery address "39216"
    And user click on home page
    And user is navigated to user profile screen
    And verify "Help Center" is display below preferences option

  @DIGIX-T4041N
  Scenario: DIGIX-T4041N-Verify "Payment Methods" screen opens on clicking "Payment Methods" link below the FAQ article page
    Given the user logs in the app
    And user select the delivery address "39216"
    And user click on home page
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user click on "Wallet & Payment Methods"
    And user click on "Help with Other Payment Methods"
    And user click on chevron of "How can I remove credit cards from saved payment methods?"
    And user click on Payment Methods
    And verify Payment Method screen

  @DIGIX-T2156N
  Scenario: DIGIX-T2156N-Verify active order banner is hidden in the Help center landing page when an Active order is not present.
    Given the user logs in the app
    And user select the delivery address "39216"
    And user click on home page
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then verify active banner is not display












