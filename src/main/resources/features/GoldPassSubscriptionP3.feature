@subscription_P3

Feature: Gold Pass Subscription

  @DIGIX-T2328
  Scenario Outline: DIGIX-T2328_[USA][Delivery][GoldPass Subscription]Validate GP subscription on Hold Red banner in the cart

#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Given the user logs in with "<mobileNumber>"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
#    And user click on home page
    And user navigates to order tab
    And user scroll down to "Deals" be visible
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigate to Cart Page from view cart and active cart
    And verify user is on the cart page
    And verify red banner 7-Eleven Gold Pass membership on hold on top of the hub screen
    And user click on Manage Account
    Then verify user navigates to gold pass subscription screen
    And verify red banner 7-Eleven Gold Pass membership on hold on top of the hub screen on GP subscription screen
    And verify "On Hold" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!) |
      | Subscription Status | On Hold           |
      | Payment Amount      |                   |
      | Next Payment Due    |                   |


    Examples:
      | mobileNumber |
      | 5550005036   |
#    5550004073


  @DIGIX-T2247
  Scenario Outline: DIGIX-T2247_[USA][Delivery]?[GoldPass Subscription]Validate Student Monthly subscription in the Transaction history & Transaction Details
#    Given The app is launched
#    Then the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    And user navigates to order tab
    And user scroll down to "Deals" be visible
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigate to Cart Page from view cart and active cart
    And verify user is on the cart page
    And the user waits for "20" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And click on close order status
    Then user close feedback screen
    And user is navigated to user profile screen
    Then user close feedback screen
    And user clicks on transaction or order history in user profile
#    And user scroll to "$6.44"
    Then verify gold pass subscription details and amount in transaction or order history
    When user click on right arrow for subscription details transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete                        |
      | Type               | Gold Pass Subscription          |
      | Date               |                                 |
      |Transaction #       |                                 |
      | Subscription Type  | Daily Student (internal) Fee    |
      | Subscription Price | $5.95                           |
      | Taxes              | $0.49                           |
      | Total              | $6.44                           |

    Examples:
      | mobileNumber |
      | 5550004074   |

  @DIGIX-T2251
  Scenario Outline: DIGIX-T2251_[USA][Delivery]?[GoldPass Subscription]Validate Student yearly subscription in the Payment history [Existing]
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user handles subscription if required with "Yearly" plan
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And the user scroll down
    And user scroll to "Payment History"
    And click on payment history in gold pass page
    And verify Yearly student Fee on Payment History page

    Examples:
      | mobileNumber |
      | 5550004049   |

  @DIGIX-T2256
  Scenario Outline: DIGIX-T2256_[USA][Delivery]?[GoldPass Subscription]Validate Student Monthly subscription in the Payment history [Existing]
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user handles subscription if required with "Monthly" plan
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And the user scroll down
    And user scroll to "Payment History"
    And click on payment history in gold pass page
    And verify Monthly student Fee on Payment History page

    Examples:
      | mobileNumber |
      | 5550004075  |
#    5550004075

  @DIGIX-T3877
  Scenario Outline: DIGIX-T3877[Cancel Monthly Student Subscription]
# Cancel steps
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user handles subscription if required with "Monthly" plan
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!)     |
      | Subscription Status | Active             |
      | Payment Amount      | $5.95(plus tax)   |
      | Next Payment Due    |                    |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!)  |
      | Subscription Status | Canceled        |
      | Payment Amount      |                 |
      | Next Payment Due    |                 |
    When user click on back button in "Gold Pass Benefits" screen
    Then verify gold pass button status as "Reactivate"

    #  Reactivate steps - Backup to revert back the cancelled status
    And the user taps on reactivate button in user profile
    Then verify user navigates to gold pass subscription screen
    And the user taps on reactivate button in benefits screen
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!)   |
      | Subscription Status | Active           |
      | Payment Amount      | $5.95(plus tax)  |
      | Next Payment Due    |                  |

    Examples:
      | mobileNumber |
      | 5550004145   |

  @DIGIX-T3876
  Scenario Outline: DIGIX-T3876_[Place an order with Partial Credit Free drink in Delivery.]
#    Given The app is launched
#    Then the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user navigates to order tab
    And user scroll down to "Deals" be visible
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigate to Cart Page from view cart and active cart
    And verify user is on the cart page
    And user validate cart screen for GP Member
    Then the user add free item "Small Slurpee Coke 12oz" and validate it
    Then user validate free item price is updated with "$0.00"
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    Examples:
      | mobileNumber |
      |  5550004633  |

  @DIGIX-T2303
  Scenario Outline: DIGIX-T2303_[US][Delivery][GoldPass Subscription]Validate Billed Student user GP subscription -[cancelled state][Reactivation][Monthly]
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
#     Cancel steps - Backup to have the 'Reactive' status for each run of current reactivation test case
    When the user navigate to user profile from home page
    And the user handles subscription if required with "Monthly" plan
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Monthly Student   |
      | Subscription Status | Active           |
      | Payment Amount      | $5.95(plus tax) |
      | Next Payment Due    |                  |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Monthly Student   |
      | Subscription Status | Canceled  |
      | Payment Amount      |           |
      | Next Payment Due    |           |

#    Reactivate steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on reactivate button in user profile
    Then verify user navigates to gold pass subscription screen
    And the user taps on reactivate button in benefits screen
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started or got it
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Monthly Student        |
      | Subscription Status | Active           |
      | Payment Amount      | $5.95(plus tax) |
      | Next Payment Due    |                  |
    When user click on back button in "Gold Pass Benefits" screen
    Then verify gold pass button status as "Subscribed"

    Examples:
      | mobileNumber |
      | 5550004636   |


  @DIGIX-T2281
  Scenario Outline: DIGIX-T2281_[US][Delivery][GoldPass Subscription]Validate billed Student user GP subscription [Cancel Subscription][Yearly]
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
#     Cancel steps - Backup to have the 'Reactive' status for each run of current reactivation test case
    When the user navigate to user profile from home page
    And the user handles subscription if required with "Yearly" plan
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student   |
      | Subscription Status | Active           |
      | Payment Amount      | $55.00(plus tax)  |
      | Next Payment Due    |                  |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Yearly Student   |
      | Subscription Status | Canceled  |
      | Payment Amount      |           |
      | Next Payment Due    |           |

#    Reactivate steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on reactivate button in user profile
    Then verify user navigates to gold pass subscription screen
    And the user taps on reactivate button in benefits screen
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started or got it
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student   |
      | Subscription Status | Active           |
      | Payment Amount      | $55.00(plus tax) |
      | Next Payment Due    |                  |
    When user click on back button in "Gold Pass Benefits" screen
    Then verify gold pass button status as "Subscribed"

    Examples:
      | mobileNumber |
      | 5550004634   |


    #Akash

  @DIGIX-T3881
  Scenario Outline: DIGIX-T3881_Transaction History for Delivery with Cashback
#    Given The app is launched
#    Then the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    And verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And user scroll down to "Deals" be visible
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigate to Cart Page from view cart and active cart
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close Order Status Screen
    And user click on home page
    And the user clicks on User profile
    And user clicks on transaction or order history in user profile
    And user selects recent order from order history or transaction history
    And user validate partial text "7-Eleven Cash on this order" is displayed
    And verifies purchase receipt visible in transaction history of filtered "Delivery" transaction


    Examples:
      | mobileNumber |
      | 5550005999  |

#    Netra
  @DIGIX-T2254  #Automated
  Scenario Outline: DIGIX-T2254_[USA][Delivery]?[GoldPass Subscription]Validate Student Yearly subscription in the Transaction history & Transaction Details
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    And verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
#    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    And user is navigated to user profile screen
    And user clicks on transaction or order history in user profile
    Then verify gold pass subscription details and amount in transaction or order history
    When user click on right arrow for subscription details transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete                        |
      | Type               | Gold Pass Subscription          |
      | Date               |                                 |
      |Transaction #       |                                 |
      | Subscription Type  | Yearly Student Fee              |
      | Subscription Price | $55.00                          |
      | Taxes              | $4.54                           |
      | Total              | $59.54                          |

    Examples:
      | mobileNumber |
      | 5550004068   |

  @DIGIX-T3875
  Scenario Outline: DIGIX-T3875_Yearly Subscription Detail in Payment History After Switch from Monthly
    #   Registration - Backup steps to have the GP registered user with active status
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then user select the delivery address "39216"
#    And user update the delivery address "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Trial             |
      | Payment Amount      | $9.95(plus tax)    |
      | Next Payment Due    |                    |

#     Switch steps - Switch plan from monthly to yearly
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    When the user taps on switch to yearly button
    Then verify user navigates to checkout page
    And verify purchase summary details for "Yearly"
    When user click on I agree checkbox

    And the user taps on buy and start button
    Then user verify text "Success!" is displayed
    Then user verify text "You have successfully switched from monthly to yearly billing." is displayed
    Then user click on start saving or continue
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Yearly            |
      | Subscription Status | Trial            |
      | Payment Amount      | $95.00(plus tax)  |
      | Next Payment Due    |                   |
    And user scroll to "Payment History"
    And verify gold pass "Standard" "Yearly Active" subscription details in payment history
    And verify Daily internal Fee on Payment History page


    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550004071   | 4071@testmail.com | Ashely    | Flatley  | 75035   | US      | 5550001685               |



  @DIGIX-T2337
  Scenario Outline: DIGIX-T2337_[US][Delivery][GoldPass Subscription]Validate Gp subscription on hold bottom overlay - Don't show again CTA
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
    Given The app is launched
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
    And the user waits for "30" seconds
    Then verify 7-Eleven Gold Pass Benefits on Hold overlay
    And close gold pass benefits on hold bottom sheet if shown in home page
    And user navigates to order tab
    And user click on home page
    Then verify 7-Eleven Gold Pass Benefits on Hold overlay
    And close gold pass benefits on hold bottom sheet if shown in home page
    Then verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550004891   |

      #Yogesh
  @DIGIX-T3878
  Scenario Outline: DIGIX-T3878_Subscribed User Verifies as Student and Student Discount Applied
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then user adds the delivery address if prompted for "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"

    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!) |
      | Subscription Status | Trial             |
      | Payment Amount      | $9.95(plus tax)   |
      | Next Payment Due    |                   |
    When user click on back button in "Gold Pass Benefits" screen
    Then user verify button label changed to "Subscribed"
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen

    And verify "40%" offer for students message
    When user click on verify with id me
    And check your connection is not private shows up in browser
    Then verify user navigates to sign in to id me page
    And close cookie consent banner if displayed
    And the user sign in to id me using "<IdMeEmail>" "<IdMePassword>"
    And check your connection is not private shows up in browser
    And user select continue and deny non essential cookies
    And verify id me verification complete header success screen
    Then verify Verified label is display for 'Students: Extra 5¢/gal'
    And the user clicks on back button
    When the user navigate to user profile from home page for GP in Android
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | PLATFORM_SPECIFIC |
      | Subscription Status | Trial             |
      | Payment Amount      | PLATFORM_SPECIFIC |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country |IdMeEmail                                      | IdMePassword |
      | 5550004641   | 5550004641@tcstestmail.com | Bev       | Price    | 94133   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |

    #page latency issue on ios
    #for android we need $5.95(plus tax) and Daily Student (INTERNAL!)


  @DIGIX-T2329
  Scenario Outline: DIGIX-T2329- [USA][Delivery][GoldPass Subscription]Validate Gp subscription on Hold tried for check out -payment can't be processed error

#    Given The app is launched
#    Then the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#
#    And close gold pass benefits on hold bottom sheet if shown in home page
#    Then verify user is on the home page
#    And user update the delivery address "39216"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Given the user logs in the app using "<mobileNumber>"
    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page
    And user update the delivery address "39216"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP for GP
    And the user taps on view cart button
    And verify user is on the cart page
    And the user waits for "20" seconds
    And the user validates "7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account" text or content is present on the screen
    And user verify text "7-Eleven Gold Pass™ Free Drink" is not displayed
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user click on pay button
    And user verify Payment can't be proceed pop up
    Examples:
      | mobileNumber |
      | 5550004627  |