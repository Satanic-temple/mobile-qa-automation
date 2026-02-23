@subscription

Feature: Gold Pass Subscription

# This feature file has 3 test cases which are applicable only to 7Eleven (Android/IOS)

# Applicable only to 7 Eleven
  @DIGIX-T2233 @EntryPonits
  Scenario Outline: DIGIX-T2233_[USA][Delivery][GoldPass Subscription]Validate Entry point from top banner on the home page[Never Subscribed]
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page
    When user click on get new 7eleven gold pass banner
    Then verify user navigates to gold pass subscription screen

    Examples:
      | mobileNumber |
      | 5550001855   |


  @DIGIX-T2229 @EntryPonits @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2229_[USA][Delivery]?[GoldPass Subscription]Validate Static Entry point from Profile [Never Subscribed]
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen

    Examples:
      | mobileNumber |
      | 5550001856   |

 # As per Rebekah comment in DIGIX-1646 (Yellow top drawer (banner) on home screen only, no bottom drawer on home screen) this test case is not applicable to both 7E & 7N
#  @DIGIX-T2257 @EntryPonits
#  Scenario Outline: DIGIX-T2257_[USA][Delivery][GoldPass Subscription]Validate Entry point from Bottom footer banner[Never Subscribed]
#    Given the user logs in with "<mobileNumber>"
#    Then verify user is on the home page
#    And user click on home page
#    When user click on fuel savings and free drinks with 7eleven gold pass banner at bottom
#    Then verify user navigates to gold pass subscription screen
#
#    Examples:
#      | mobileNumber |
#      | 5550001857   |


  @DIGIX-T2255 @AppSwitchTest2 @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2255_[USA][Delivery][GoldPass Subscription]Validate Standard Monthly subscription in the Gold pass hub
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page
    When user click on G logo in home screen or click on "Subscribed" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify exclusive benefits details for "Standard"
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!) |
      | Subscription Status | Active            |
      | Payment Amount      | $9.95(plus tax)   |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber |
      | 5550001683   |


  @DIGIX-T2239  @AppSwitchTest @GPReruniOS @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2239_[USA][Delivery][GoldPass Subscription]Validate standard user GP subscription from Fuel Tab [New Standard Monthly Subscription]
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup

    Then verify user is on the home page
    And user update the delivery address "39216"
    When user taps on fuel icon in footer or taps on "Subscribe" button in user profile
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
    And verify gold pass "Standard" "Monthly" subscription details in payment history
    When user click on back button in "Payment History" screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen

#    Below steps not applicable for 7N app, as we can see the gold pass transactions in transaction history screen not in order history
    And user navigates to transaction or order history based on app switch for entry point "Fuel"
    Then verify gold pass subscription details in transaction or order history
    When user click on right arrow beside zero in transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete               |
      | Type               | Gold Pass Subscription |
      | Date               |                        |
      |Transaction #       |                        |
      | Subscription Type  | Daily (internal) Trial |
      | Subscription Price | $0.00                  |
      | Taxes              | $0.00                  |
      | Total              | $0.00                  |

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country |
      | 5550005057   | 5550005057@tcstestmail.com | Megan     | Wolf     | 94133   | US      |


  @DIGIX-T2459  @AppSwitchTest @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2459_[USA][Delivery][GoldPass Subscription]Validate standard user GP subscription from Fuel Tab [New Standard Monthly Subscription with out trial]
    Given the user logs in with "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    When user taps on fuel icon in footer or taps on "Subscribe" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!) |
      | Subscription Status | Active            |
      | Payment Amount      | $9.95(plus tax)   |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550005058   | 5550005058@tcstestmail.com | Roselee   | Gleason  | 94133   | US      | 5550004327               |


  @DIGIX-T2243 @AppSwitchTest2 @GPRerunAndroid @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2243_[USA][Delivery]?[GoldPass Subscription]Validate Standard yearly subscription in the Gold pass hub [Existing]
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page
    When user click on G logo in home screen or click on "Subscribed" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify exclusive benefits details for "Standard"
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly           |
      | Subscription Status | Active           |
      | Payment Amount      | $95.00(plus tax) |
      | Next Payment Due    |                  |

    Examples:
      | mobileNumber |
      | 5550001688   |


  @DIGIX-T2458 @TestRun2458 @7N_GPSubscription_TopFunnel @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2458_[USA][Delivery][GoldPass Subscription]Validate standard user GP subscription from Profile Menu [New Standard Yearly Subscription with out trial pass]
    Given the user logs in with "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly            |
      | Subscription Status | Active            |
      | Payment Amount      | $95.00(plus tax)  |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550005059   | 5550005059@tcstestmail.com | Norman    | Murazik  | 07306   | US      | 5550004328               |


  @DIGIX-T2238 @TestRun2238 @GPRerunAndroid @GPReruniOS @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2238_[USA][Delivery]?[GoldPass Subscription]Validate Student GP subscription from Cart Menu [New Student Monthly Subscription]
    Given The app is launched
#    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup

    Then verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on back button in "Gold Pass Benefits" screen
    And user close user profile
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP for GP
    And the user taps on view cart button
    And verify user is on the cart page
    Then user validates the gold pass saving banner
    When user click on subscribe now button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
#    Then user select the add payment method
#    And user add new Credit or Debit card for account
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
    And user close user profile
    And user click on home page
    When the user navigate to user profile from home page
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
      | mobileNumber | email                      | firstName | lastName | zipCode | country | IdMeEmail                                     | IdMePassword | cardNumber       | expiryDate | cvc | zipCode1 | name      |  |
      | 5550005246   | 5550005246@tcstestmail.com | Teressa   | Ziemann  | 44122   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! | 4242424242424242 | 12/29      | 123 | 75035    | test user |  |


  @DIGIX-T2244 @AppSwitchTest2 @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2244_[USA][Delivery]?[GoldPass Subscription]Validate Student Monthly subscription in the Gold pass hub
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page
    When user click on G logo in home screen or click on "Subscribed" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify exclusive benefits details for "Student"
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!) |
      | Subscription Status | Active                    |
      | Payment Amount      | $5.95(plus tax)           |
      | Next Payment Due    |                           |

    Examples:
      | mobileNumber |
      | 5550001691   |


  @DIGIX-T2248 @AppSwitchTest2 @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2248_[USA][Delivery]?[GoldPass Subscription]Validate Student yearly subscription in the Gold pass hub[Existing]
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page
    When user click on G logo in home screen or click on "Subscribed" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify exclusive benefits details for "Student"
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student    |
      | Subscription Status | Active            |
      | Payment Amount      | $55.00(plus tax)  |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber |
      | 5550001692   |


  @DIGIX-T2460 @TestRun2460 @GPRerunAndroid @GPReruniOS @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2460_[USA][Delivery][GoldPass Subscription]Validate Student GP subscription from Cart Menu [New Student Yearly Subscription with out trial pass]
    Given the user logs in with "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on back button in "Gold Pass Benefits" screen
    And user close user profile
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP for GP
    And the user taps on view cart button
    And verify user is on the cart page
    Then user validates the gold pass saving banner
    When user click on subscribe now button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
#    Then user select the add payment method
#    And user add new Credit or Debit card for account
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
    And user close user profile
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    And verify student discount applied "40%" off banner for "Yearly"
    When user click on I agree checkbox
    And user taps on get started
    Then user verify "Success!" message is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly Student     |
      | Subscription Status | Active             |
      | Payment Amount      | $55.00(plus tax)   |
      | Next Payment Due    |                    |
    When user click on back button in "Gold Pass Benefits" screen

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | IdMeEmail                                     | IdMePassword | InitialLoginMobileNumber | cardNumber       | expiryDate | cvc | zipCode1 | name      |  |
      | 5550005061   | 5550005061@tcstestmail.com | Bev       | Price    | 94133   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! | 5550004329               | 4242424242424242 | 12/29      | 123 | 75035    | test user |  |


  @DIGIX-T2249  @TestRun2249 @GPRerunAndroid @GPReruniOS @7N_GPSubscription_TopFunnel @GP
  Scenario Outline: DIGIX-T2249_[USA][Delivery]?[GoldPass Subscription]Validate Student GP subscription from Cart Menu [New Student Yearly Subscription]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    And user update the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on back button in "Gold Pass Benefits" screen
    And user close user profile
    Then the user clicks on 7-Eleven icon in footer navigation bar
    When the user taps on category "Deals"
    And the user the add 1 product from PLP for GP
    And the user taps on view cart button
    And verify user is on the cart page
    Then user validates the gold pass saving banner
    When user click on subscribe now button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
#    Then user select the add payment method
#    And user add new Credit or Debit card for account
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
    And user close user profile
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    And verify student discount applied "40%" off banner for "Yearly"
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    And verify "Trial" gold pass plan with the following details:
      | Subscription Type   | Yearly Student    |
      | Subscription Status | Trial             |
      | Payment Amount      | $55.00(plus tax)  |
      | Next Payment Due    |                   |
    And verify gold pass "Student" "Yearly" subscription details in payment history
    When user click on back button in "Payment History" screen
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen
#    And user navigates to transaction or order history based on community discounts screen display

#    Below steps not applicable for 7N app, as we can see the gold pass transactions in transaction history screen not in order history
    Then user navigates to transaction history page
    Then verify gold pass subscription details in transaction or order history
    When user click on right arrow beside zero in transaction or order history
    Then verify transaction or order details for gold pass subscription with the following details:
      | Status             | Complete                        |
      | Type               | Gold Pass Subscription          |
      | Date               |                                 |
      |Transaction #       |                                 |
      | Subscription Type  | Daily Student (internal) Trial  |
      | Subscription Price | $0.00                           |
      | Taxes              | $0.00                           |
      | Total              | $0.00                           |


    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | IdMeEmail                                     | IdMePassword | cardNumber       | expiryDate | cvc | zipCode1 | name      |
      | 5550004935   | 5550004935@tcstestmail.com | Ingeborg  | Funk     | 07306   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! | 4242424242424242 | 12/29      | 123 | 75035    | test user |

  @DIGIX-T2278  @TestRun2278 @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2278_[US][Delivery][GoldPass Subscription]Validate Billed Standard user GP subscription [Cancel Subscription][Yearly]
   #Registration - Backup steps to have the GP registered user(Standard-Yearly) with active status
    Given the user logs in with "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Yearly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly            |
      | Subscription Status | Active            |
      | Payment Amount      | $95.00(plus tax)  |
      | Next Payment Due    |                   |
#Cancel steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Yearly     |
      | Subscription Status | Canceled   |
      | Payment Amount      |            |
      | Next Payment Due    |            |

    Examples:
      | mobileNumber | email                      | firstName | lastName  | zipCode | country | InitialLoginMobileNumber |
      | 5550005062   | 5550005062@tcstestmail.com | Milford   | Powlowski | 07306   | US      | 5550004331               |


  @DIGIX-T2280 @TestRun2280 @GPRerunAndroid @GPReruniOS @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2280_[US][Delivery][GoldPass Subscription]Validate Billed student GP subscription [Cancel Subscription][Monthly]
#   Registration - Backup steps to have the GP registered user(Student-Monthly) with active status
    Given the user logs in with "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    And user select the delivery address "39216"

    Then verify user is on the home page
    And user update the delivery address "39216"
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
    And verify id me verification complete header success screen
    Then verify Verified label is display for 'Students: Extra 5¢/gal'
    And the user clicks on back button
    And user close user profile
    And user click on home page
    When the user navigate to user profile from home page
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
      | Subscription Status | Active                     |
      | Payment Amount      | $5.95(plus tax)            |
      | Next Payment Due    |                            |
# Cancel steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    And verify "Canceled" gold pass plan with the following details:
      | Subscription Type   | Daily Student (INTERNAL!)  |
      | Subscription Status | Canceled                   |
      | Payment Amount      |                            |
      | Next Payment Due    |                            |

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | IdMeEmail                                      | IdMePassword  | InitialLoginMobileNumber |
      | 5550004849   | 5550004849@tcstestmail.com | Ashely    | Flatley  | 44122   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me  |  GGmAb6wwy7g! | 5550001685               |


  @DIGIX-T2265 @TestRun2265 @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2265_[US][Delivery][GoldPass Subscription]Validate Standard user GP subscription Switch[Monthly to Yearly Subscription]  [Existing]
    #   Registration - Backup steps to have the GP registered user with active status
    Given the user logs in with "<InitialLoginMobileNumber>"
    Then verify user is on the home page
    And user click on home page
    And the user logs out from the user profile
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And user close location popup
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on get started
    Then user verify text "Success!" is displayed
    Then user verify text and click on got it or get started
    Then verify user navigates to gold pass subscription screen
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Daily (INTERNAL!)  |
      | Subscription Status | Active             |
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
    And verify "Active" gold pass plan with the following details:
      | Subscription Type   | Yearly            |
      | Subscription Status | Active            |
      | Payment Amount      | $95.00(plus tax)  |
      | Next Payment Due    |                   |

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | InitialLoginMobileNumber |
      | 5550004850   | 5550004850@tcstestmail.com | Tiara     | Schinner | 94133   | US      | 5550004330               |


  @DIGIX-T2291 @TestRun2291 @GPRerunAndroid @7N_GPSubscription_TopFunnel
  Scenario Outline: DIGIX-T2291_[US][Delivery][GoldPass Subscription]Validate Billed Standard user GP subscription -[cancelling state][Reactivation][Monthly]
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page

#     Cancel steps - Backup to have the 'Reactive' status for each run of current reactivation test case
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

#    Reactivate steps
    When user click on back button in "Gold Pass Benefits" screen
    And the user taps on reactivate button in user profile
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

    Examples:
      | mobileNumber |
      | 5550001698   |

  @MAX-T7263 @PromoCode @DIGIX-XXXX
  Scenario Outline: @MAX-T7263_[USA][Delivery][Validate the unsuccessful attempts to redeem invalid Promo code from subscription hub]
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page
    When user click on get new 7eleven gold pass banner
    Then verify user navigates to gold pass subscription screen
    Then user sees the Promo Code Tile
    When user clicks on Promo Code Tile user is navigated to the promo code screen with title "Promo Code"
    Then user enters the invalid promo code "<invalidPromoCode>" on Promo code text field by clicking apply button
    Then the user sees the error message "<expectedErrorMessage>"
    Then user clicks on back navigation button
    Then user is navigated to the Subscription hub
    And no promo discount banner is seen

    Examples:
      | mobileNumber | invalidPromoCode | expectedErrorMessage       |
      | 3313330710   | randomCode       | Promo code does not exist. |

  @MAX-T7262 @PromoCode @DIGIX-XXXXX
  Scenario Outline:@MAX-T7262_[USA][Delivery][Validate successful Promo code redemption from subscription hub]
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    Then verify user is on the home page
    And user click on home page
    When the user navigate to user profile from home page
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    Then user sees the Promo Code Tile
    When user clicks on Promo Code Tile user is navigated to the promo code screen with title "Promo Codes"
    Then user enters the valid promo code "<validPromoCode>" on Promo code text field by clicking apply button
    Then the user sees the success message in success modal "<successMessage>"
    Then user clicks on goToSubscriptionHubButton
    Then user is navigated to the Subscription hub
    And promo discount banner is seen with discounted price

    Examples:
      | mobileNumber | email                      | firstName | lastName  | zipCode | country | validPromoCode | successMessage                   |
      | 3313330710   | sujatatest987654321@app.com | Sujata   | Test | 07306   | US      | ATTR1         | Promo Code Successfully Redeemed |

  @MAX-T4809
  Scenario Outline: Verify the member since badge appears after subscription
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user for GP "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then verify user is on the home page
    When user  taps on "Subscribe" button in user profile
    Then verify user navigates to gold pass subscription screen
    And verify monthly or yearly toggle set as "Monthly"
    Then user select the add payment method
    And user add new Credit or Debit card for account
    When user click on I agree checkbox
    And user taps on 30Day free trial button
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    And the user goes back and closes mega menu
    Then the user is redirected to the home page
    And the member since badge is displayed under the name
    Examples:
      | mobileNumber | email                      | firstName | lastName  | zipCode | country |
      | 7112345670   | 7112345670@testmail.com    | Bruce   | Wayne       | 07306   | US      |