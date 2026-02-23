@HelpCenter_Backlog_Netra
Feature:HelpCenterBacklog

  @DIGIX-T2976N
  Scenario Outline: ZEN-T2976 Canada- Verify 'Check Order Status' deeplink should redirect user to the Help screen for active deliver orders
    Given the user logs in the app
    Then user select the delivery address "39216"
    When the user taps on category "Deals"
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
    And the user waits for "10" seconds
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user click on Order Changes and Issues in Help Center
    And user click on chevron of "How do I check the status of my order?"
    And user scroll to "Check Order Status"
    And user click on "Check Order Status"
    And verify "Order Status" screen after clicking on CTA button

    Examples:
      | mobileNumber |
      | 5550004271   |

  @DIGIX-T2966N
  Scenario Outline: ZEN-T2966 Canadian- Verify 'Cancel My Order' deeplink button should be available for active delivery orders
    Given the user logs in the app
    Then user select the delivery address "32107"
    When the user taps on category "Deals"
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
    And the user waits for "10" seconds
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user click on Order Changes and Issues in Help Center
    And user click on chevron of "Can I cancel an order that was already placed?"
    And user scroll to "Cancel My Order"
    And the user validates "Cancel My Order" text or content is present on the screen

    Examples:
      | mobileNumber |
      | 5550004272   |


  @DIGIX-T2953N
  Scenario Outline: ZEN-T2953 Canadian- Verify 'Help with Order' deeplink button should be available for active delivery orders
    Given the user logs in the app
    Then user select the delivery address "32107"
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And the user waits for "10" seconds
    And user is navigated to checkout screen
    And the user taps on pay button
    And the user waits for "30" seconds
    And click on view order status and get "OrderID"

    And user close order status screen
    And user click on home page
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user waits for "10" seconds
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user click on Order Changes and Issues in Help Center
    And user click on chevron of "order once it is placed?"
    And user scroll to "Help with Order"
    And the user validates "Help with Order" text or content is present on the screen

    Examples:
      | mobileNumber |
      | 5550004273   |

  @DIGIX-T2952N
  Scenario Outline: ZEN-T2952 Verify that change order deep link should be hidden If the user does not have an active order -US user
    Given the user logs in the app
    And user click on home page
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user waits for "10" seconds
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user click on Order Changes and Issues in Help Center
    And user click on chevron of "order once it is placed?"
    And the user validates "Help with Order" text is not present on the screen

    Examples:
      | mobileNumber |
      | 5550004273   |

