@ActiveCart_Cart

Feature:  Sync functionality between apps (Cart and Active Cart)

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

    @DIGIX-T2009
Scenario Outline: DIGIX-T2009_[CA][Delivery][Order Placement/Cart] Validate cart sync functionality [Item update]

    Given user launches sevenNow app
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the delivery address "32107"
    And the user search for "Tea"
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
    And verify user is on the home page
    And the user search for "Chips"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for Cart screen
    And the user closes the cart
    And user click on cancel in search bar
    And verify user is on the home page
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
    And the user search for "Pringles BBQ 2.3oz"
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
    And verify user is on the home page
    And the user search for "Pizza"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user validate details for Cart screen
    And the user closes the cart
    And user click on cancel in search bar
    And verify user is on the home page
    And the user logs out from the app
    And user kills app

Examples:
    |mobileNumber|
    |5550001308|