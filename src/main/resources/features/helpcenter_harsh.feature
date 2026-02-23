@HelpCenter_Backlog
Feature:HelpCenterBacklog

  @DIGIX-T3265N
  Scenario Outline: DIGIX-T3265N_[7N/7E][Help Center]-Verify that User should see Contact Us option only when an order is in Cancelled Status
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
    Then user verify order status for order placed
    And user cancels order
    And the user close the order details page using cross button
    And user verify text "Contact us" is displayed.

    Examples:
      | mobileNumber |
      | 5550006009   |

  @DIGIX-T2119N
  Scenario Outline: DIGIX-T2119N_[7N/7E][Help Center]-Verify Guest user can Contact Support Options (Call) in FAQ's Sub Categories
    Given The app is launched
    When the user taps on ContinueAsGuest
#    Then user update the delivery address "39216"
    And the user clicks on User profile
    And user click on help center from user profile
    And the user waits for "5" seconds
    And the user click on account in FAQ
    And the user waits for "5" seconds
    And the user scroll down
    And user clicks on contact support button
    And user verify call support option

    Examples:
      | mobileNumber |
      | 5550006011   |

  @DIGIX-T4046N
  Scenario Outline: DIGIX-T4046N_[7N/7E][Help Center]-Verify there is a "Update Account" link is available for the Question:Can I update my account information? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And verify user is on the home page
    And the user clicks on User profile
    And user click on help center from user profile
    And the user click on account in FAQ
    And the user waits for "5" seconds
    And user scroll to "Can I update my account information?"
    And user click on can I update my account information
    And user verifies link is available or not

    Examples:
      | mobileNumber |
      | 5550006012   |

#    only for 7 eleven
  @DIGIX-T4057N
  Scenario Outline: DIGIX-T4057N_[7N/7E][Help Center]-Verify there is a "Redeem Points"link available for the Question: How do I redeem points for my rewards? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
#    Then user update the delivery address "39216"
    And the user clicks on User profile
    And user click on help center from user profile
    And user adds text "How do I redeem points for my rewards?" to search FAQ question
    And the user waits for "10" seconds
    And user click on chevron of "How do I redeem points for my rewards?"
    And user scroll to "Was this article helpful?"
    And user verify link for Redeem points

    Examples:
      | mobileNumber |
      | 5550006013   |

  @DIGIX-T4048N
  Scenario Outline: DIGIX-T4048N_[7N/7E][Help Center]-Verify there is a "Merge Accounts" link available for the Question: Can I merge multiple 7REWARDS accounts? under "Deals & Rewards" FAQ article In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
#    Then user update the delivery address "39216"
    And the user clicks on User profile
    And user click on help center from user profile
    And user adds text " Can I merge multiple 7REWARDS accounts?" to search FAQ question
    And the user waits for "10" seconds
    And user click on chevron of "Can I merge multiple 7REWARDS accounts?"
    And user scroll to "Was this article helpful?"
    And user verify link for Merge Accounts

    Examples:
      | mobileNumber |
      | 5550006014   |

  @DIGIX-T2255N
  Scenario Outline: DIGIX-T2255N_[7N/7E][Help Center]-Verify selecting option "I need help, and would like to be contacted." opens a Native Medallia Contact support forms.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And the user clicks on User profile
    And user click on help center from user profile
    And the user scroll down
    And user click on element "Give Feedback"
    And user click on i need help , and would like to be contacted
    And user click on element "Continue"
#    And clicks on continue
#    And the user validates "Order History" text is displayed
    And the user validates "Customer Support" text is displayed


    Examples:
      | mobileNumber |
      | 5550006027   |

  @DIGIX-T2907N
  Scenario Outline: DIGIX-T2907N_[7N/7E][Help Center]-Verify “I want to Cancel my order”is coming up on Active Order Help Screen for Pick Up Order
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    And user clicks on View Status from homepage
    And the user validates "Order Status" text is displayed
    And user click on help icon on order status
    Then user verify text "I want to cancel my order" is displayed.


    Examples:
      | mobileNumber |
      | 5550006032   |


  @DIGIX-T3086N
  Scenario Outline: DIGIX-T3086N_[7E][Help Center]-Verify that Call Support option is showing up for all FAQ's non Delivery & Pickup categories
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
#    Then user update the delivery address "39216"
    And the user clicks on User profile
    And user click on help center from user profile
    And user click on element "Fuel & Car Wash"
    And the user scroll down
    And user click on element "Contact Support"
    Then user verify text "Call Support" is displayed.
    And user click on cross button in FAQ screen
    And the user clicks on back button on Help Screen

    And user click on element "7-Eleven Cash"
    And the user scroll down
    And user click on element "Contact Support"
    Then user verify text "Call Support" is displayed.
    And user click on cross button in FAQ screen
    And the user clicks on back button on Help Screen

    And the user click on account in FAQ
    And the user scroll down
    And user click on element "Contact Support"
    Then user verify text "Call Support" is displayed.
    And user click on cross button in FAQ screen
    And the user clicks on back button on Help Screen

    And user click on element "Deals & Rewards"
    And the user scroll down
    And user click on element "Contact Support"
    Then user verify text "Call Support" is displayed.
    And user click on cross button in FAQ screen

    Examples:
      | mobileNumber |
      | 5550006037  |


