@HelpCenter_Backlog
Feature:HelpCenterBacklog

  @DIGIX-T3121N
  Scenario Outline: ZEN-T3121 [7E][7N]-Verify that Update Help screen page "Contact Support" Button to "Something else" and icon to 'Question Mark' for any order
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And the user waits for "10" seconds
    And the user taps on pay button
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    And the user waits for "30" seconds
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
#    And user is navigated to user profile screen
    And the user navigate to user profile from home page
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on recent order in help center
    #    And the user validates "Help" text is displayed
    And the user validates "Help" text or content is present on the page
    And user validate the Question Icon for Something else
    Then user verify text "Something else" is displayed.

    Examples:
      | mobileNumber  |
      | 5550006010    |

  @DIGIX-T2117N
  Scenario: ZEN-T2117 [7E][7N]-Verify Guest user can View FAQ's (US Only) in Help Center
    Given The app is launched
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "15300 Preston Rd Frisco"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user see's FAQ articles

  @DIGIX-T4059N
  Scenario Outline: ZEN-T4059 [7E][7N]-Verify there is a "Check Balance" link available for the Question:How do I check my 7-Eleven Wallet balance? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "How do I check my 7-Eleven Wallet balance?"
    And user click on chevron of "How do I check my 7-Eleven Wallet balance?"
    And user verify CTA button "Check Balance"
    And user click on element "Check Balance"
#    And the user validates "7-Eleven Wallet" text is displayed
    And the user validates "7-Eleven Wallet" text or content is present on the page

    Examples:
      | mobileNumber  |
      | 5550006015    |

  @DIGIX-T4055N
  Scenario Outline: ZEN-T4055 [7E][7N]-Verify there is a "Give Feedback" link available for the Question: How can I suggest different substitution options? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "How can I suggest different substitution options?"
    And user click on chevron of "How can I suggest different substitution options?"
    And user verify CTA button "Give feedback" for SevenEleven
    And user verify CTA button "Give Feedback" for SevenNow
    And user click on element "Give feedback" for SevenEleven
    And user click on element "Give Feedback" for SevenNow
#    And the user validates "Feedback" text is displayed
    And the user validates "Feedback" text or content is present on the page
    #feedback f caps in 7now , and f small in 7 eleven for give feedback

    Examples:
      | mobileNumber  |
      | 5550006016    |

  @DIGIX-T4045N
  Scenario Outline: ZEN-T4045 [7E][7N]-Verify there is a "Manage Wallet" link is available for the Question:How do I add money to my 7-Eleven Wallet? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user scroll to "Wallet & Payment Methods"
    And user click on chevron of "Wallet & Payment Methods"
    And user click on chevron of "Help with 7-Eleven Wallet"
    And user click on chevron of "How do I add money to my 7-Eleven Wallet?"
    And user verify CTA button "Manage Wallet"
    And user click on element "Manage Wallet"
#    And the user validates "7-Eleven Wallet" text is displayed
    And the user validates "7-Eleven Wallet" text or content is present on the page

    Examples:
      | mobileNumber  |
      | 5550006017    |

  @DIGIX-T4052N
  Scenario Outline: ZEN-T4052 [7N]-Verify there is a "Order History" link available for the Question:Where can I find my order history? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "Where can I find my order history?"
    And user click on chevron of "Where can I find my order history?"
    And user verify CTA button "Order History"
    And user click on element "Order History"
    And the user validates "Order History" text is displayed

    Examples:
      | mobileNumber  |
      | 5550006018    |

  @DIGIX-T4050N
  Scenario Outline: ZEN-T4050 [7E][7N]-Verify there is a "Payment Methods" link available for the Question: How do I add a payment method? under "Help with Other Payment Methods" section of "Wallets & Payment Methods" FAQ article for US account In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user scroll to "Wallet & Payment Methods"
    And user click on chevron of "Wallet & Payment Methods"
    And user click on chevron of "Help with Other Payment Methods"
    And user click on chevron of "How do I add a payment method?"
    And user verify CTA button "Payment Methods"
    And user click on element "Payment Methods"
    And the user validates "Payment Methods" text is displayed

    Examples:
      | mobileNumber  |
      | 5550006019    |

  @DIGIX-T4056N
  Scenario Outline: ZEN-T4056 [7E][7N]-Verify there is a "Payment Methods" link available for the Question: How do I edit my stored payment methods? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
#    And user is navigated to user profile screen
    And the user navigate to user profile from home page
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "How do I edit my stored payment methods?"
    And user click on chevron of "How do I edit my stored payment methods?"
    And user verify CTA button "Payment Methods"
    And user click on element "Payment Methods"
    And the user validates "Payment Methods" text is displayed

    Examples:
      | mobileNumber  |
      | 5550006020    |

  @DIGIX-T4061N @DIGIX-T2309N
  Scenario Outline: ZEN-T4061_ZEN-T2309 [7E]-Verify there is a "Transaction History"link available for the Question: Where can I find my transaction history? Under "Account" FAQ article In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
#    And user is navigated to user profile screen
    And the user navigate to user profile from home page
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "Where can I find my transaction history?"
    And user click on chevron of "Where can I find my transaction history?"
    And user verify CTA button "Transaction History"
    And user click on element "Transaction History"
    And the user validates "Transaction History" text is displayed

    Examples:
      | mobileNumber  |
      | 5550006021    |

  @DIGIX-T2307N
  Scenario Outline: ZEN-T2307 [7E]-Verify there is a "Transaction History" CTA button available for the Question: Will a receipt be provided for my fuel transaction via Mobile Pay Option? Under "Account" FAQ article In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
#    And user is navigated to user profile screen
    And the user navigate to user profile from home page
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "Will a receipt be provided for my fuel transaction via Mobile Pay Option?"
    And user click on chevron of "Will a receipt be provided for my fuel transaction via Mobile Pay Option?"
    And user verify CTA button "Transaction History"
    And user click on element "Transaction History"
    And the user validates "Transaction History" text is displayed

    Examples:
      | mobileNumber  |
      | 5550006022    |

  @DIGIX-T4049N @DIGIX-T4047N
  Scenario Outline: ZEN-T4049_ZEN-T4047 [7E][7N]-Verify user directed to Help with Order Form when tap on "Help with Order" link
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And the user waits for "10" seconds
    And the user taps on pay button
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    And the user waits for "30" seconds
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
#    And user is navigated to user profile screen
    And the user navigate to user profile from home page
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "Can I return items if I am not satisfied with the order?"
    And user click on chevron of "Can I return items if I am not satisfied with the order?"
    And user verify CTA button "Help with Order"
    And user click on element "Help with Order"
#    And the user validates "Transaction History" text is displayed
    And the user validates "Transaction History" text is displayed for SevenEleven
    And the user validates "Order History" text is displayed for SevenNow
    And user click on first order from order history or transaction history
    Then user clicks on help icon order details
#    And the user validates "Help" text is displayed
    And the user validates "Help" text or content is present on the page
    Examples:
      | mobileNumber  |
      | 5550006023    |

  @DIGIX-T4060N
  Scenario Outline: ZEN-T4060 [7E][7N]-Verify user directed to Help with Order Form when tap on "Help with Order" link
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And the user waits for "10" seconds
    And the user taps on pay button
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    And the user waits for "30" seconds
    And user close feedback screen
    And user close order status screen
    And user close feedback screen
#    And user is navigated to user profile screen
    And the user navigate to user profile from home page
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "What should I do if my order is filled incorrectly?"
    And user click on chevron of "What should I do if my order is filled incorrectly?"
    And user verify CTA button "Help with Order"
    And user click on element "Help with Order"
    #    And the user validates "Transaction History" text is displayed
    And the user validates "Transaction History" text is displayed for SevenEleven
    And the user validates "Order History" text is displayed for SevenNow
    And user click on first order from order history or transaction history
    Then user clicks on help icon order details
#    And the user validates "Help" text is displayed
    And the user validates "Help" text or content is present on the page

    Examples:
      | mobileNumber  |
      | 5550006025    |

  @DIGIX-T2170N
  Scenario Outline: ZEN-T2170 [7E][7N]-Verify Signed in User user can search Articles using "Search Box" in Help Center
    Given The app is launched
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "15300 Preston Rd Frisco"
    And user is navigated to user profile screen
    When the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And user clicks on search and types "Can"
    And user validates whether the text searched has min three characters
    And user see's FAQ articles

    Examples:
      | mobileNumber  |
      | 5550006035    |

  @DIGIX-T4053N
  Scenario Outline: ZEN-T4053 [7E][7N]-Verify the "Sign Up for 7-Eleven Gold Pass™" link  with "What is 7-Eleven Gold Pass™?"
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
#    And user is navigated to user profile screen
    And the user navigate to user profile from home page
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
#    And user clicks on search and types "What is 7-Eleven Gold Pass™?"
    And user clicks on search and types "What is 7-Eleven Gold Pass™?" for SevenEleven
    And user clicks on search and types "What is the new 7-Eleven Gold Pass™?" for SevenNow
#    And user click on chevron of "What is 7-Eleven Gold Pass™?"
    And user click on chevron of "What is 7-Eleven Gold Pass™?" for SevenEleven
    And user click on chevron of "What is the new 7-Eleven Gold Pass™?" for SevenNow
    And user verify CTA button "What is 7-Eleven Gold Pass" for SevenEleven
    And user verify CTA button "Sign Up for 7-Eleven Gold Pass" for SevenNow
#    And user verify CTA button "What is 7-Eleven Gold Pass"
#    And user verify CTA button "Sign Up for 7-Eleven Gold Pass"
    And click on CTA Btn SevenEleven Gold Pass
    And user click on element "Sign Up for 7-Eleven Gold Pass" for SevenNow
#    And the user validates "7-Eleven Gold Pass™" text is displayed
    And the user validates "7-Eleven Gold Pass™" text or content is present on the page

    Examples:
      | mobileNumber  |
      | 5550006034    |

  @DIGIX-T2173N
  Scenario Outline: ZEN-T2173 [7E][7N]-Verify Signed in User user can View FAQ's (US Only) in Help Center
    Given The app is launched
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "15300 Preston Rd Frisco"
    And user is navigated to user profile screen
    When the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "39216"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
#    And user clicks on search and types "Can"
#    And user validates whether the text searched has min three characters
    And user see's FAQ articles
    #as compared to 2170 , we only need to comment this lines for 2173

    Examples:
      | mobileNumber  |
      | 5550006045    |

  @DIGIX-T2174N
  Scenario Outline: ZEN-T2174 [7E][7N]-Verify Signed in User user can View FAQ's (Canada Only) in Help Center
    Given The app is launched
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "1260 Middleton Way Vernon"
    And user is navigated to user profile screen
    When the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user update the delivery address "32107"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
#    And user clicks on search and types "Can"
#    And user validates whether the text searched has min three characters
    And user see's FAQ articles
    #as compared to 2170 , we only need to comment this lines for 2174

    Examples:
      | mobileNumber  |
      | 5550006046    |

  @DIGIX-T4033N
  Scenario Outline: ZEN-T4033 [7E][7N]-The Order ID should be displayed on the Order Help screen for all order statuses.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
#    And user is navigated to user profile screen
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    Then user click on 1 order in the list
    Then user clicks on help icon order details
    And user verifies order status "canceled|complete|completed|received" and get the OrderID in help page
    And the user clicks on back button on Help Screen
    And user go back from Order Details
    Then user click on 2 order in the list
    Then user clicks on help icon order details
    And user verifies order status "canceled|complete|completed|received" and get the OrderID in help page
    And the user clicks on back button on Help Screen
    And user go back from Order Details
    And user click on back button on Order History
    And user taps on cross button in User Profile
    And verify user is on the home page
    And the user scroll to text "Deals"
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And the user waits for "10" seconds
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then user clicks on help icon
    And user verifies order status "canceled|complete|completed|received" and get the OrderID in help page

    Examples:
      | mobileNumber  |
      | 5550006047    |