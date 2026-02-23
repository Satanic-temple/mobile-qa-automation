@GPSubscription_TopFunnel_P2
Feature: Gold Pass Subscription
#RUN ON GOOGLE PIXEL ONLY
#  This feature file has 3 Testcase only applicable for 7Eleven

#  4 tc are to cancel and reactivate it again (1)

#Gauri
  @DIGIX-T2277 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T2277_[US][Delivery][GoldPass Subscription]Validate Billed Standard user GP subscription [Cancel Subscription][Monthly]

    #   Registration - Backup steps to have the GP registered user(Student-Monthly) with active status
    Given the user logs in with "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    Then user select the delivery address "39216"

    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account

    Then verify user navigates to gold pass subscription screen
    When user click on I agree checkbox
    And user taps on get started
    Then user verify "Success!" message is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Active             |
      | Payment Amount      | $9.95(plus tax)    |
      | Next Payment Due    |                    |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And user validate "Your Exclusive Benefits" in Gold pass subscription screen
    And user validate "*Convenience fees apply. Small basket fees may apply." in Gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)     |
      | Subscription Status | Canceled   |
      | Payment Amount      |            |
      | Next Payment Due    |            |
    When user click on back button in "Gold Pass Benefits" screen

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550003777   | 5550003777@tcstestmail.com | Ashely    | Flatley  | 44122   | US      |  5550001685               |

#  5550003777


#    Given The app is launched
#    Given the user logs in the app
#    Then user adds the delivery address if prompted for "39216"
#    And user click on home page
#    When the user navigate to user profile from home page
#    And the user taps on subscribed button
#    Then verify user navigates to gold pass subscription screen
#    When the user taps on cancel subscription button
#    Then validate we're sorry to see you go page
#    Then verify user navigates to gold pass subscription screen
#    And user validate "Your Exclusive Benefits" in Gold pass subscription screen
#    And user validate "*Convenience fees apply. Small basket fees may apply." in Gold pass subscription screen
#    And verify "Canceled" gold pass plan with the following details:
#      | Subscription Type   | Daily (INTERNAL!)     |
#      | Subscription Status | Canceled   |
#      | Payment Amount      |            |
#      | Next Payment Due    |            |
#    When user click on back button in "Gold Pass Benefits" screen
#    #    Reactivate steps
#    And the user taps on reactivate button in user profile
#    Then verify user navigates to gold pass subscription screen
#    And the user taps on reactivate button in benefits screen
#    Then user verify text "Success!" is displayed
#    Then user verify text and click on get started
#    Then verify user navigates to gold pass subscription screen
#    And verify "Active" gold pass plan with the following details:
#      | Subscription Type   | Daily (INTERNAL!)  |
#      | Subscription Status | Active             |
#      | Payment Amount      | $9.95(plus tax)    |
#      | Next Payment Due    |                    |


    #This Testcase is Out of scope because of new changes
#  @DIGIX-T3549 @7E_GPSubscription_TopFunnel_P2  @7N_GPSubscription_TopFunnel_P2
#  Scenario: DIGIX-T3549_[USA][Delivery][GoldPass Subscription]Verify Prepaid cards not supported alert while subscription.
#    Given The app is launched
#    Given the user logs in the app
#    Then user adds the delivery address if prompted for "39216"
#    Then verify user is on the home page
#    And user click on home page
#    When the user navigate to user profile from home page
#    And the user taps on subscribe button
#    Then verify user navigates to gold pass subscription screen
#    And verify monthly or yearly toggle set as "Monthly"
#    Then user select the add payment method
#    And user add new Credit or Debit card with "5105105105105100" for account
#    And user verify prepaid cards are not verified pop up
#    And user click on back button from Add Credit or Debit card page
#    And user close the payment method screen
#    And the user waits for "10" seconds
#    When user click on back button in "Gold Pass Benefits" screen
#    And user close user profile
#    And user is on the home page validation



  @DIGIX-T3548 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario: DIGIX-T3548_[USA][Delivery][GoldPass Subscription]Verify Declined alert while subscription[Payment related error messages]
    Given The app is launched
    Given the user logs in the app
    Then user adds the delivery address if prompted for "39216"
    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card with "4000000000000002" for account
    And the user waits for "10" seconds
    And user verify Payment can't be proceed pop up
    And user click on back button from Add Credit or Debit card page
    And user close the payment method screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen
#    And user click on back button on seven eleven Gold Pass screen
    And user close user profile
    And user is on the home page validation


  @DIGIX-T3629 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2 @GPSubP2
  Scenario: DIGIX-T3629_[Verify, if user is able to receive 10% cash back for Subscribers. ]
    Given The app is launched
    Given the user logs in the app
    And user click on home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigate to Cart Page from view cart and active cart
    And the user navigates to cart screen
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
    And verify 7-Eleven cash is 10 percent of the subtotal


  @DIGIX-T2282 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T2282_[US][Delivery][GoldPass Subscription]Validate Student user GP subscription Switch[Monthly to Yearly Subscription]  [Existing]

    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"
    And the user waits for "10" seconds
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    And verify "40%" offer for students message
    When user click on verify with id me
    And check your connection is not private shows up in browser
    Then verify user navigates to sign in to id me page
    And close cookie consent banner if displayed
    And the user sign in to id me using "<IdMeEmail>" "<IdMePassword>"
    And check your connection is not private shows up in browser
    And user select continue and deny non essential cookies
    And the user waits for "20" seconds
    And verify id me verification complete header success screen
    And the user waits for "10" seconds
    And the user clicks on back button
    And the user waits for "10" seconds
    When the user navigate to user profile from home page for GP in Android
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify student discount applied "40%" off banner for "Monthly"
    When user click on I agree checkbox
    And user taps on get started
    Then user verify "Success!" message is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!)  |
      | Subscription Status | Active                    |
      | Payment Amount      | $5.95(plus tax)            |
      | Next Payment Due    |                            |

    #     Switch steps - Switch plan from monthly to yearly
#
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    When the user taps on switch to yearly button
    Then verify user navigates to checkout page
    And verify purchase summary details for Student "Yearly"
    When user click on I agree checkbox
    And the user taps on buy and start button
    Then user verify text "Success!" is displayed
    Then user verify text "You have successfully switched from monthly to yearly billing." is displayed
    Then user click on start saving or continue
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student   |
      | Subscription Status | Active            |
      | Payment Amount      | $55.00(plus tax) |
      | Next Payment Due    |                  |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | IdMeEmail                                      | IdMePassword  | InitialLoginMobileNumber |
      | 5550004853  | 5550004853@testmail.com | Ashely    | Flatley  | 44122   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me  |  GGmAb6wwy7g! | 5550001685               |

    #Monika
  @DIGIX-T2384 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2 @iostransac
  Scenario Outline: DIGIX-T2384_[USA][Delivery][GoldPass Subscription]Validate Gp subscription Standard Benefits - single free drink with no delivery charges

    Given the user logs in with "<mobileNumber>"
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
    And  the user navigates to Order Details
    Then verify delivery fee is "0.00" for subscribed user
    Examples:
      | mobileNumber |
      | 5550003767   |


    #Hari
  @DIGIX-T3550 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T3550_Verify the Landing page shows correct when the user is not subscribed and is not identified as student[Non Subscribed user]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And user scroll down to "Monthly" be visible
    And verify monthly or yearly toggle set as "Monthly"
    And verifies "$1.95/MO" is displayed for "Monthly" subscription
    And verifies "$7.92/MO" is displayed for "Yearly" subscription
    And verifies "$1.95 (plus tax)/mo" pricing is displayed after selecting toggle for "Monthly"
    And verifies "$95.00 (plus tax)/yr" pricing is displayed after selecting toggle for "Yearly"
    And verifies I agree checkbox is displayed for gold pass subscription
    And verifies 30Day free trail button is displayed
    Examples:
      | mobileNumber |
      | 5550001855   |

  @DIGIX-T2252   @7E_GPSubscription_TopFunnel_P2 #7-Eleven
  Scenario Outline: DIGIX-T2252_[USA][Delivery]?[GoldPass Subscription]Validate Standard Yearly subscription in the Transaction history & Transaction Details[Existing]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a seven eleven gold pass transaction  in transaction history
    And user validates "Yearly Fee" in transaction details of gold pass subscription transaction of amount 95.00
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen
    And user close user profile
    Examples:
      | mobileNumber |
      | 5550005063      |


  @DIGIX-T2253 @7E_GPSubscription_TopFunnel_P2  #7-Eleven @GPSubP2
  Scenario Outline: DIGIX-T2253_[USA][Delivery]?[GoldPass Subscription]Validate Standard Yearly subscription in the Transaction history & Transaction Details[Existing]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a seven eleven gold pass transaction  in transaction history
    And user validates "Daily (internal) Fee" in transaction details of gold pass subscription transaction of amount 9.95
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen
    And user close user profile
    Examples:
      | mobileNumber |
      | 5550003012   |

  @DIGIX-T2242 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T2242_[[USA][Delivery][GoldPass Subscription]Validate on no records shown for failed payments in transaction history[payment Failure][on Hold]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And close gold pass benefits on hold bottom sheet if shown in home page
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    And verifies "On Hold" label is displayed in user profile page
    Then user clicks on transaction or order history in user profile
    And user verifies no transaction for "Payment Failure" in transaction history page
    Examples:
      | mobileNumber |
#      | 5550003810   |
      | 5550005035  |


  @DIGIX-T3564 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2 @GPSubP2
  Scenario Outline: DIGIX-T3564_[US][Delivery][GoldPass Subscription]Validate standard user GP subscription Switch[Standard to Student Subscription] [Yearly]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping without orders tab
    And user is navigated to user profile screen
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on get started
    Then user verify "Success!" message is displayed
    Then user verify text and click on got it or get started
#    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And the user scroll to text "Promo Codes"
    When user click on verify with id me
    And check your connection is not private shows up in browser
    Then verify user navigates to sign in to id me page
    And close cookie consent banner if displayed
    And the user sign in to id me using "<IdMeEmail>" "<IdMePassword>"
    And check your connection is not private shows up in browser
    And user select continue and deny non essential cookies
    And user close Eligibility success screen
    And the user waits for "10" seconds
#    And user click on back button in community discounts screen if displayed
#    And the user clicks on back button
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
#    And verify "Active" gold pass plan with the following details:
#      | Subscription Type   | Yearly Student   |
#      | Subscription Status | Active           |
#      | Payment Amount      | $55.00(plus tax) |
#      | Next Payment Due    |                  |
    Examples:
      | mobileNumber | email              | IdMeEmail                                     | IdMePassword | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550006077   | 5550006077@testmail.com | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! | Teressa   | Ziemann  | 44122   | US      | 5550004328               |


  @DIGIX-T2412 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2 @GPSubP2
  Scenario Outline: DIGIX-T2412_[USA][Delivery]?[GoldPass Subscription]Validate Standard Yearly subscription in the Transaction history & Transaction Details [Refund]
    And the user deletes the existing account for "<mobileNumber>"
    And user authenticates zendesk app
    And user get gold pass subscription id for "<mobileNumber>" using get method
    And user cancels the gold pass subscription for "<mobileNumber>"
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile

    Examples:
      | mobileNumber |
      | 5550005069   |

  @DIGIX-T2413 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T2413_[USA][Delivery]?[GoldPass Subscription]Validate Standard yearly subscription in the Payment history[Refund]
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And the user taps on reactivate button in user profile
    Then verify user navigates to gold pass subscription screen
    And the user scroll down
#    And the user scroll to text "Payment History"
#    And user scroll to "Payment History"
    And click on payment history in gold pass page
    And User verifies yearly fee refund as the gold pass subscription is cancelled
    And user click on back button in "Payment History" screen
    Examples:
      | mobileNumber |
      | 5550005067   |

    #Kalpana
  @DIGIX-T2292 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T2292_[US][Delivery][GoldPass Subscription]Validate Billed Standard user GP subscription -[cancelling state][Reactivation][Yearly]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page

#     Cancel steps - Backup to have the 'Reactive' status for each run of current reactivation test case
    When the user navigate to user profile from home page
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly           |
      | Subscription Status | Active           |
      | Payment Amount      | $95.00(plus tax) |
      | Next Payment Due    |                  |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Yearly    |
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
      | Subscription Type   | Yearly           |
      | Subscription Status | Active           |
      | Payment Amount      | $95.00(plus tax) |
      | Next Payment Due    |                  |
    When user click on back button in "Gold Pass Benefits" screen


    Examples:
      | mobileNumber |
      | 5550001872   |

  @DIGIX-T3631 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2 @GPSubP2
  Scenario Outline: DIGIX-T3631_[US][Delivery][GoldPass Subscription]Validate billed Student user GP subscription [Cancel Subscription][Yearly]
# Cancel steps
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And the user waits for "10" seconds
#    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on reactivate button in user profile
    Then verify user navigates to gold pass subscription screen
    And the user taps on reactivate button in benefits screen
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student   |
      | Subscription Status | Active           |
      | Payment Amount      | $55.00(plus tax) |
      | Next Payment Due    |                  |
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student     |
      | Subscription Status | Active             |
      | Payment Amount      | $55.00(plus tax)   |
      | Next Payment Due    |                    |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
#    Then user verify text "Success!" is displayed
#    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Yearly Student  |
      | Subscription Status | Canceled        |
      | Payment Amount      |                 |
      | Next Payment Due    |                 |
    When user click on back button in "Gold Pass Benefits" screen
    Then verify gold pass button status as "Reactivate"

    #  Reactivate steps - Backup to revert back the cancelled status
#    And the user taps on reactivate button in user profile
#    Then verify user navigates to gold pass subscription screen
#    And the user taps on reactivate button in benefits screen
#    Then user verify text "Success!" is displayed
#    Then user verify text and click on get started
#    Then verify user navigates to gold pass subscription screen
#    And verify "Active" gold pass plan with the following details:
#      | Subscription Type   | Yearly Student   |
#      | Subscription Status | Active           |
#      | Payment Amount      | $55.00(plus tax) |
#      | Next Payment Due    |                  |

    Examples:
      | mobileNumber |
      | 5550001873   |

  @DIGIX-T2325 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T2325_[USA][Delivery][GoldPass Subscription]Validate Gp subscription on hold in the Gold pass hub[Existing]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And close gold pass benefits on hold bottom sheet if shown in home page
    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    Then verify gold pass button status as "On Hold"
    And the user taps on onhold button
    Then verify user navigates to gold pass subscription screen
    And verify red banner 7-Eleven Gold Pass membership on hold on top of the hub screen
    And verify "On Hold" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!) |
      | Subscription Status | On Hold           |
      | Payment Amount      |                   |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber |
      | 5550005035   |

#    This test case applicable only to 7Eleven-Android/IOS
  @DIGIX-T2377 @7E_GPSubscription_TopFunnel_P2
  Scenario Outline: DIGIX-T2377_[USA][Delivery][GoldPass Subscription]Validate in Rewards free Drink tile
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    And the user click on My Rewards
    And verify 7-Eleven Gold Pass free drink limit 1 per day tile is displayed
    And the user taps on 7-Eleven Gold Pass free drink limit 1 per day tile
    And verify user navigates to 7-Eleven Gold Pass free drink screen

    Examples:
      | mobileNumber |
      | 5550001858   |

  @DIGIX-T3630 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2 @GPSubP2
  Scenario Outline: DIGIX-T3630_[USA][Delivery]?[GoldPass Subscription]Validate Student GP subscription from account details screen profile [New Student Monthly Subscription]
    Given The app is launched
#    And the user deletes the existing cart for "<mobileNumber>"
#    Then the user logs in the app using "<mobileNumber>"
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping without orders tab
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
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
    And the user waits for "5" seconds
    When the user navigate to user profile from home page for GP in Android
#    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify student discount applied "40%" off banner for "Monthly"
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify "Success!" message is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!) |
      | Subscription Status | Trial                     |
      | Payment Amount      | $5.95(plus tax)           |
      | Next Payment Due    |                           |
    And verify gold pass "Student" "Monthly" subscription details in payment history
    When user click on back button in "Payment History" screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen
#    Then user verify button label changed to "Subscribed"
#    And user navigates to transaction or order history based on community discounts screen display
#    Below steps not applicable for 7N app, as we can see the gold pass transactions in transaction history screen not in order history
    Then user navigates to transaction history page
    Then verify gold pass subscription details in transaction or order history
    When user click on right arrow beside zero in transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete                       |
      | Type               | Gold Pass Subscription         |
      | Date               |                                |
      |Transaction #       |                                |
      | Subscription Type  | Daily Student (internal) Trial |
      | Subscription Price | $0.00                          |
      | Taxes              | $0.00                          |
      | Total              | $0.00                          |

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | IdMeEmail | IdMePassword |
      | 5550004850   | 5550004850@tcstestmail.com | Teressa   | Ziemann  | 44122   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |




    #Netra
  @DIGIX-T2246 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario: DIGIX-T2246_[USA][Delivery][GoldPass Subscription]Validate Standard Monthly subscription in the Payment history[existing]
    Given The app is launched
    And the user logs in the app
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And user scroll to "Payment History"
    And verify gold pass "Standard" "Monthly Active" subscription details in payment history
    And verify Daily internal Fee on Payment History page

  @DIGIX-T2241 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario: DIGIX-T2241_[USA][Delivery]?[GoldPass Subscription]Validate Standard yearly subscription in the Payment history[Existing]
    Given The app is launched
    And the user logs in the app
    Then user select the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly            |
      | Subscription Status | Active            |
      | Payment Amount      | $95.00(plus tax)  |
      | Next Payment Due    |                   |
    And click on payment history verify details on payment history for yearly subscription
    When user click on back button in "Payment History" screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen
    And user close user profile
    And user is on the home page validation


  @DIGIX-T3652 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2 @GPSubP2
  Scenario: DIGIX-T3652_[US][Delivery][GoldPass Subscription]Validate Billed Standard user GP subscription [Cancel Subscription][Monthly][Benifts not expired]
    Given The app is launched
    And the user logs in the app
    Then user select the delivery address "39216"
    And user click on home page

    #    Reactivate steps
    And user is navigated to user profile screen
    And the user taps on reactivate buttons in user profile
    Then verify user navigates to gold pass subscription screen
    And the user taps on reactivate button in benefits screen
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Active             |
      | Payment Amount      | $9.95(plus tax)    |
      | Next Payment Due    |                    |
    When user click on back button in "Gold Pass Benefits" screen
    And user close user profile
    And user is on the home page validation

    # Cancel steps
    When the user navigate to user profile from home page
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Active             |
      | Payment Amount      | $9.95(plus tax)    |
      | Next Payment Due    |                    |
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Canceled           |
      | Payment Amount      |                    |
      | Next Payment Due    |                    |

    #    Add Product
    When user click on back button in "Gold Pass Benefits" screen
    And user close user profile
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP for GP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validate details for Cart screen along with G banner for delivery fee
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    And user verify G banner for delivery fee


  @DIGIX-T3563 @7E_GPSubscription_TopFunnel_P2 @7N_GPSubscription_TopFunnel_P2
  Scenario: DIGIX-T3563_Verify, if user is able to receive 5% cash back for non Subscribers.
    Given The app is launched
    And the user logs in the app
    Then user select the delivery address "39216"
    And user click on home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And User search for "Chips" by using search type "Keyword"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And the user navigates to cart screen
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
    And verify 7-Eleven cash is 5 percent of the subtotal