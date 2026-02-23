@helpCenterFAQ

Feature: Help Center

  @DIGIX-T3232 @helpCenterFAQ7E7N
  Scenario Outline: DIGIX-T3232-[7E7N][Help Center] [US] [ZEN-T2289] Verify there is a "Payment Methods" CTA button available for the Question: How do I edit my stored payment methods?
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user click on help center from user profile
    And user adds text "How do I edit my stored payment methods? " to search FAQ question
    #And user click on element "How do I edit my stored payment methods?"
    And user click on chevron of "How do I edit my stored payment methods?"
    And user verify CTA button "Payment Methods"

    Examples:
      | mobileNumber |
      | 5550003030   |

  @DIGIX-T3233 @helpCenterFAQ7E7N
  Scenario Outline: DIGIX-T3233-[7E7N][Help Center] [ZEN-T2290] Verify user directed to Payment Methods Form when tap on "Payment Methods" CTA Button
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user click on help center from user profile
    And user adds text "How do I edit my stored payment methods? " to search FAQ question
    #And user click on element "How do I edit my stored payment methods?"
    And user click on chevron of "How do I edit my stored payment methods?"
    And user verify CTA button "Payment Methods"
    And user clicks "Payment Methods" on CTA button
    And verify "Payment Methods" screen after clicking on CTA button

    Examples:
      | mobileNumber |
      | 5550003031   |

  @DIGIX-T3234 @helpCenterFAQ7E7N
  Scenario Outline: DIGIX-T3234-[7E7N][Help Center][ZEN-T2313] - Verify there is a "Update Account" CTA button available for the Question:Can I update my account information? In Help center.
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user click on help center from user profile
    And user adds text "Can I update my account information? " to search FAQ question
    #And user click on element "Can I update my account information?"
    And user click on chevron of "Can I update my account information?"
    And user verify CTA button "Update Account"

    Examples:
      | mobileNumber |
      | 5550003032   |

  @DIGIX-T3235 @helpCenterFAQ7E7N
  Scenario Outline: DIGIX-T3235-[7E7N][Help Center] [ZEN-T2314] Verify user directed to Update Account Form when tap on "Update Account" CTA Button
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user click on help center from user profile
    And user adds text "Can I update my account information? " to search FAQ question
    #And user click on element "Can I update my account information?"
    And user click on chevron of "Can I update my account information?"
    And user verify CTA button "Update Account"
    And user clicks "Update Account" on CTA button
    And verify "Account Details" screen after clicking on CTA button

    Examples:
      | mobileNumber |
      | 5550003033   |

  @DIGIX-T3236 @helpCenterFAQ7E7N 
  Scenario Outline: DIGIX-T3236-[7E7N][Help Center][US] [ZEN-T2315] Verify there is a "Payment Methods" CTA button available for the Question: How can I remove credit cards from saved payment methods?
    Given the user logs in with "<mobileNumber>"
    When the user clicks on User profile
    And user click on help center from user profile
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user scroll to "Wallet & Payment Methods"
    And user click on chevron of "Wallet & Payment Methods"
    And user click on chevron of "Help with Other Payment Methods"
    #And user click on chevron of "How can I remove credit cards from saved payment methods? "
    And user click on chevron of "How can I remove credit cards from saved payment methods?  "
    And user verify CTA button "Payment Methods"

    Examples:
      | mobileNumber |
      | 5550003034   |

  @DIGIX-T3237 @helpCenterFAQ7E7N
  Scenario Outline: DIGIX-T3237-[7E7N] [Help Center] [Canada][ZEN-T2317] - Verify there is a "Payment Methods" CTA button available for the Question: How can I remove credit cards from saved payment methods?
    Given the user logs in with "<mobileNumber>"
    When the user clicks on User profile
    And user click on help center from user profile
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
#    And user click on element "How can I remove credit cards from saved payment methods?"
    And user scroll to "Payment Methods"
    And user click on chevron of "Payment Methods"
    And user click on chevron of "How can I remove credit cards from saved payment methods? "
    And user verify CTA button "Payment Methods"

    Examples:
      | mobileNumber |
      | 5550003035   |

  @DIGIX-T3238 @helpCenterFAQ7E7N 
  Scenario Outline: DIGIX-T3238-[7E7N][Help Center][US][ZEN-T2319] - To verify there is a "Payment Methods" CTA button available for the Question: How do I add a payment method?
    Given the user logs in with "<mobileNumber>"
    When the user clicks on User profile
    And user click on help center from user profile
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user scroll to "Wallet & Payment Methods"
#    And user click on element "How do I add a payment method?"
    And user click on chevron of "Wallet & Payment Methods"
    And user click on chevron of "Help with Other Payment Methods"
    And user click on chevron of "How do I add a payment method?"
    And user verify CTA button "Payment Methods"

    Examples:
      | mobileNumber |
      | 5550003036   |


  @DIGIX-T3252 @helpCenterFAQ7E
  Scenario: DIGIX-T3252 [7E][Help Center] [ZEN-T2293][Backup]Verify there is a "View Rewards" CTA button available for the Question: Where can I view my available rewards? In Help center.
    Given the user logs in the app
    And user is navigated to user profile screen
    And the user scroll to text "Help Center"
    And user click on element "Help Center"
    And user scroll to "Deals & Rewards"
    And user click on chevron of "Deals & Rewards"
    And user scroll to "Where can I view my available rewards?"
    And user click on chevron of "Where can I view my available rewards?"
    And user verify CTA button "View Rewards"
    And user click on element "View Rewards"
    And the user validates "My Rewards" text is displayed

#    Examples:
#      |mobileNumber|
#      | 5550003162 |

  @DIGIX-T3253 @helpCenterFAQ7E
  Scenario: DIGIX-T3253 [7E][Help Center] [ZEN-T2294] [Backup] Verify user directed to View Rewards Form when tap on "View Rewards" CTA Button
    Given the user logs in the app
    And user is navigated to user profile screen
    And the user scroll to text "Help Center"
    And user click on element "Help Center"
    And user scroll to "Deals & Rewards"
    And user click on chevron of "Deals & Rewards"
    And user scroll to "Where can I view my available rewards?"
    And user click on chevron of "Where can I view my available rewards?"
    And user verify CTA button "View Rewards"
    And user click on element "View Rewards"
    And the user validates "My Rewards" text is displayed

  @DIGIX-T3257 @helpCenterFAQ7E 
  Scenario: DIGIX-T3257 [7E][Help Center][ZEN-T2298][Backup]Verify user directed to Mobile Checkout Form when tap on "Mobile Checkout" CTA Button
    Given the user logs in the app
    And user is navigated to user profile screen
    And user click on help center from user profile
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user scroll to "Mobile Checkout"
    And user verify text "Mobile Checkout" is displayed.
    And user click on chevron of "Mobile Checkout"
    And user verify text "What is Mobile Checkout and how do I use it? " is displayed.
    And user click on chevron of "What is Mobile Checkout and how do I use it?"
    And user click on element "Mobile Checkout"
    And user verify text "Mobile Checkout" is displayed.

#    Examples:
#      |mobileNumber|
#      | 5550003162 |

  @DIGIX-T3259 @helpCenterFAQ7E
  Scenario: DIGIX-T3259 [7E][Help Center][ZEN-T2300][Backup] Verify user directed to Check Balance Form when tap on "Check Balance" CTA Button
    Given the user logs in the app
    And user is navigated to user profile screen
    And user click on element "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user scroll to "Wallet & Payment Methods"
    And user verify text "Wallet & Payment Methods" is displayed.
    And user click on chevron of "Wallet & Payment Methods"
    And user verify text "Help with 7-Eleven Wallet" is displayed.
    And user click on chevron of "Help with 7-Eleven Wallet"
    And user verify text "How do I check my 7-Eleven Wallet balance?" is displayed.
    And user click on chevron of "How do I check my 7-Eleven Wallet balance?"
    And user verify text "How do I check my 7-Eleven Wallet balance?" is displayed.
    And user click on element "Check Balance"
    And verify 7-Eleven Wallet is displayed


  @DIGIX-T3261 @helpCenterFAQ7E
  Scenario Outline: DIGIX-T3261-[[7E][Help Center][ZEN-T2311] Verify there is a "Manage Wallet" CTA button available for the Question:How do I add money to my 7-Eleven Wallet? In Help center
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And user scroll down to "FAQ Articles" be visible
    And user adds text "How do I add money to my 7-" to search FAQ question
    And user click on chevron of "How do I add money to my 7-Eleven Wallet?"
    And user scroll to "Manage Wallet"
    And user clicks "Manage Wallet" on CTA button
    And verify "7-Eleven Wallet" screen after clicking on CTA button

    Examples:
      | mobileNumber |
      | 5550003186   |
#      | 5550003187   |

#
#
#
  @DIGIX-T3258 @helpCenterFAQ7E 
  Scenario Outline: DIGIX-T3258-[7E][Help Center][ZEN-T2299][Backup]Verify there is a "Check Balance" CTA button available for the Question:How do I check my 7-Eleven Wallet balance? In Help center.
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 15 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user scroll to "Wallet & Payment Methods"
    And user verify text "Wallet & Payment Methods" is displayed.
    And user click on element "Wallet & Payment Methods"
    And user verify text "Help with 7-Eleven Wallet" is displayed.
    And user click on element "Help with 7-Eleven Wallet"
    And user verify text "How do I check my 7-Eleven Wallet balance?" is displayed.
    And user click on element "How do I check my 7-Eleven Wallet balance?"
    And user verify text "How do I check my 7-Eleven Wallet balance?" is displayed.
    And user click on element "Check Balance"
    And verify 7-Eleven Wallet is displayed

    Examples:
      | mobileNumber |
      | 5550003181   |

#      | 5550003189   |
#      | 5550003190   |
#      | 5550003191   |
#      | 5550003192   |

  @DIGIX-T3262 @helpCenterFAQ7E
  Scenario Outline: DIGIX-T3262-[7E][Help Center][ZEN-T2311] Verify user directed to Manage Wallet Form when tap on "Manage Wallet" CTA Button
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And the user scroll to text "Help Center"
    And user click on element "Help Center"
    And user adds text "How do I add money to my 7-Eleven Wallet?" to search FAQ question
    And user click on element "How do I add money to my 7-Eleven Wallet?"
    And user verify CTA button "Manage Wallet"
    And user clicks "Manage Wallet" on CTA button
    And verify "7-Eleven Wallet" screen after clicking on CTA button

    Examples:
      | mobileNumber |
      | 5550003151   |
#
  @DIGIX-T3254 @helpCenterFAQ7E
  Scenario Outline: DIGIX-T3254-7E][Help Center] [ZEN-T2295] [Backup] Verify there is a "Redeem Rewards" CTA button available for the Question: Can I redeem rewards using Mobile Checkout? In Help center.
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user click on help center from user profile
    And user adds text "Can I redeem rewards using Mobile Checkout?" to search FAQ question
    And user click on element "Can I redeem rewards using Mobile Checkout?"
    And user verify CTA button "Redeem rewards"
    And user clicks "Redeem rewards" on CTA button

    Examples:
      | mobileNumber |
      | 5550003156 |

  @DIGIX-T3249 @helpCenterFAQ
  Scenario: [7E][Help Center][ZEN-T2291]Verify there is a "Redeem Points" CTA button available for the Question: How do I redeem points for my rewards? In Help center
    Given the user logs in the app
    And user is navigated to user profile screen
    And the user scroll to text "Help Center"
    And user click on element "Help Center"
    And user click on chevron of "Deals & Rewards"
    And the user scroll down
    And user scroll to "How do I redeem points for my rewards?"
    And user click on chevron of "How do I redeem points for my rewards?"
    And the user scroll down
    And user scroll to "Redeem Points"
    And user verify CTA button "Redeem Points"
    And user clicks "Redeem Points" on CTA button
    And verify "Redeem" screen after clicking on CTA button

  @DIGIX-T3255 @HelpCenterRun
  Scenario: [7E][Help Center] [ZEN-T2296] [Backup] Verify user directed to Redeem Rewards Form when tap on "Redeem Rewards" CTA Button
    Given the user logs in the app
    And user is navigated to user profile screen
    And user click on help center from user profile
    And user adds text "Can I redeem rewards using Mobile Checkout?" to search FAQ question
    And user click on chevron of "Can I redeem rewards using Mobile Checkout?"
    And user verify CTA button "Redeem rewards"
    And user clicks "Redeem rewards" on CTA button
    And verify "My Rewards" screen after clicking on CTA button

  @DIGIX-T3239 @helpCenterFAQ7E7N
  Scenario: DIGIX-T3239_[7E7N][Help Center][Canada][ZEN-T2321] - Verify there is a "Payment Methods" CTA button available for the Question: How do I add a payment method?
    Given the user logs in the app
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And user click on help topics in bottom on help center page
    And user hide keyboard if opened
    And the user scroll down
    Then user click on "Payment Methods"
    And user click on "How do I add a payment method?"
    And user verify CTA button "Payment Methods"

#    Examples:
#      | mobileNumber |
#      | 5550003401   |


  @DIGIX-T3248 @helpCenterFAQ7E7N
  Scenario: DIGIX-T3248_[7E7N][Help Center][ZEN-T2323]Verify there is a "Give Feedback" CTA button available for the Question:How do I report issues with the app? In Help center.
    Given the user logs in the app
    And user is navigated to user profile screen
    And user scroll down to "Help Center" be visible
    And user click on element "Help Center"
    And the user waits for "5" seconds
    And user adds text "How do I report issues with the app? " to search FAQ question
#    And the user adds the text "How do I report issues with the app? " in help center search bar
    And user click on chevron of "How do I report issues with the app?"
    And user clicks "Give Feedback" on CTA button
    And user verify text "Feedback" is displayed.

#    Examples:
#      | mobileNumber |
#      | 5550003405   |


  @DIGIX-T3256 @helpCenterFAQ 
  Scenario Outline: DIGIX-T3256-[7E][Help Center][ZEN-T2297][Backup]Verify there is a "Mobile Checkout" CTA button available for the Question:What is Mobile Checkout and how do I use it? In Help center.
    Given the user logs in the app
    Then user select the delivery address "<storeId>"
    Then the user taps on User profile
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And the user scroll down
    And user click on help topics in bottom on help center page
    And user waits explicitly 10 seconds max for element "Help Topics" to appear
    And user hide keyboard if opened
    And the user scroll down
    And user click on "Mobile Checkout"
    And user click on chevron of "What is Mobile Checkout and how do I use it?"
    And user verify CTA button "Mobile Checkout"

    Examples:
      | storeId |
      | 39216   |

  @DIGIX-T3263 @helpCenterFAQ
  Scenario Outline: DIGIX-T3263-[7E][Help Center][ZEN-T2306][Backup] Verify "Merge Accounts & Points" screen opens on clicking "Merge Accounts" CTA button at the bottom of FAQ article page
    Given the user logs in the app
    Then user select the delivery address "<storeId>"
    Then the user taps on User profile
    And user scroll down to "Help Center" be visible
    And user click on "Help Center"
    And user click on "Account"
    And user click on "Can I merge multiple 7REWARDS accounts?"
    And user click on "Merge Accounts"
    Then validate the merge accounts and Points screen

    Examples:
      | storeId |
      | 39216 |
