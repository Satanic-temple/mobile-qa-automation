@HelpCenter_Backlog
Feature:HelpCenterBacklog

  @DIGIX-T4038N
  Scenario Outline: ZEN-T4038_CTA buttons should be displayed as green colour link in Search page
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user waits for "5" seconds
    And user adds text "Can I update my account information" to search FAQ question
    And user click on chevron of "Can I update my account information"
    And user click on element "Update Account"
    And the user validates "Account Details" text is present on the screen

    Examples:
      | mobileNumber  |
      | 5550006030    |

  @DIGIX-T4037N
  Scenario Outline: ZEN-T4037_CTA buttons should be displayed as green colour link in Article page
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user waits for "5" seconds
    And user click on chevron of "Account"
    And user click on chevron of "Can I update my account information?"
    And user click on element "Update Account"
    And the user validates "Account Details" text is present on the screen

    Examples:
      | mobileNumber  |
      | 5550006031    |

  @DIGIX-T4035N
  Scenario Outline: ZEN-T4035_FAQ questions are displayed as collapsible accordion headers in Article page
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user waits for "5" seconds
    And user click on chevron of "Account"
    And user verify text "Was this article helpful?" is not displayed
    And user click on chevron of "Can I update my account information?"
    And the user validates "Was this article helpful?" text is present on the screen

    Examples:
      | mobileNumber  |
      | 5550006036    |

  @DIGIX-T4036N
  Scenario Outline: ZEN-T4036_FAQ questions are displayed as collapsible accordion headers in Search page
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user waits for "5" seconds
    And user adds text "Can I update my account information" to search FAQ question
    And user verify text "Was this article helpful?" is not displayed
    And user click on chevron of "Can I update my account information"
    And the user waits for "5" seconds
    And the user validates "Was this article helpful?" text is present on the screen

    Examples:
      | mobileNumber  |
      | 5550006037    |

  @DIGIX-T2112N
  Scenario Outline: ZEN-T2112_Verify Customer able to cancel order by selecting "Other" Cancel Reason option
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    And user close order status screen
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then user click on active order banner
    Then user click on "I want to cancel my order"
    And the user waits for "5" seconds
    And user select Other from cancel order options
    And user enters "other reason entered" on Other option in Cancel Order in Help Center
    And user select the option from popup "Cancel Order"
    Then the user validates "Canceled" text is present on the screen

    Examples:
      | mobileNumber  |
      | 5550006033    |

  @DIGIX-T2590N
  Scenario Outline: ZEN-T2590_Verify CTA button to ‘View Recent Transactions’ available and should be clickable on the Help Center landing page.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    Then the user validates "Recent Transactions" or "Recent Orders" text is present on the screen
    Then the user validates "View all" text is present on the screen
    And user click on "View all"
    Then the user validates "Transaction History" or "Order History" text is present on the screen

    Examples:
      | mobileNumber  |
      | 5550006039    |