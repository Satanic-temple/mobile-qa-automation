###  @7NowMegaMenuRAF tag is used to run in 7Now app and @7ElevenMegaMenuRAF is used to run in 7Eleven app
Feature: Mega Menu - Refer A Friend

  @DIGIX-T2779 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2779_RAF: Verify if the referee used referal code and placed order and order is in completed status, then $x basket discount will credit to the referrers account
    Given The app is launched
    And the user deletes the existing account for "<referrerMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<referrerMobileNumber>", "<referrerEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen
    Then user navigates back from Refer A Friend screen
    And user logs out from profile screen
    And the user deletes the existing account for "<referreeMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<referreeMobileNumber>", "<referreeEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "RuntimeReferralCode"
    And the user taps on apply button
    Then Verify user is on Congratulations page
    And verify "You just got $10 off your first order of %15" is display
    Then the user click on Start Shopping
    Then user update the delivery address for "<deliveryAddress>"
    And the user taps on category "Best Sellers"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the product quantity to 5
    Then user update the 2th product quantity to 5
    And the user scroll down
    Then user update the 1th product quantity to 7
    And the user waits for "5" seconds
    And the user scroll down
    Then user scroll to "Order Discount"
    And verify the cart subtotal should be greater than 15
    And Validate Order Discount section with -10 value
    And Validate Referral Code Applied! and "RuntimeReferralCode" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And Validate Order Discount section with '-$10.00' value on checkout screen
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    And the user submit the rating
    And user close Order Status Screen
    And the user logs out from the app
    Given the user logs in with "<referrerMobileNumber>"
    Then user select the delivery address "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen
    Then user navigates back from Refer A Friend screen
    And user select the Refer a Friend from User Profile
    Then user validates the referral credit for "1" credit in Refer A Friend screen

    Examples:
      | referreeMobileNumber | referreeEmail              | referrerMobileNumber | referrerEmail              | firstName | lastName  | country | zipCode | storeId | deliveryAddress           | pickupAddress              |
      | 5550005791           | 5550005791@tcstestmail.com | 5550005792           | 5550005792@tcstestmail.com | Muoi      | Rosenbaum | US      | 07306   | 38463   | 104 Fleet St, Jersey City | 41 CENTRAL AVE Jersey City |

  @DIGIX-T2781 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2781 Basket: Verify "Referral code applied " text should not display on the basket page if new user does not apply referral code during registrtaion flow
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And usr clicks on no button
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    When the user taps on category "Deals"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the product quantity to 2
    And the user waits for "10" seconds
    And the user scroll down
    Then user checks Referral code applied is not displayed

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | referralCode | country | deliveryAddress           |
      | 5550005793   | 5550005793@tcstestmail.com | Emery     | Swift    | 75035   |              | US      | 104 Fleet St, Jersey City |

  @DIGIX-T2783 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2783_RAF: Basket: Validate Switching between delivery and Pickup, RaF discount should retain
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    Then user change the pickup address "<pickupAddress>" "<storeId>"
#    Then user select the pickup address for new user "<storeId>"
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And the user taps on category "Breakfast All Day"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the product quantity to 2
    Then user update the 2th product quantity to 3
    Then user update the 3th product quantity to 5
    And the user waits for "10" seconds
    Then the user scroll down
    And verify the cart subtotal should be greater than 15
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And the user enter valid referral code "<referralCode>"
    And the user waits for "2" seconds
    And the user clicks on apply button
    And the user waits for "5" seconds
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    ##And user verify checkout page for "Delivery" "<storeId>"
#    Then user validates checkout screen "<referreeMobileNumber>","Delivery","<storeId>"
    And Validate Order Discount section with '-$10.00' value on checkout screen
    And the user go back to previous page from checkout page
    And verify user is on the cart page
    Then user click on close button in cart screen
    Then the user go back to previous page
#    Then user select the pickup store "<storeId>"
    Then user change the pickup address "<pickupAddress>" "<storeId>"
#    Then user update the delivery address for "<deliveryAddress>"
    Then the user taps on view cart button
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
#    And user verify checkout page for "Pickup" "<storeId>"
    Then user validates details on pickup checkout page for "<storeId>" "<mobileNumber>"
    And Validate Order Discount section with '-$10.00' value on checkout screen
    And the user go back to previous page from checkout page
    And verify user is on the cart page
    Then user click on close button in cart screen
    ##Then the user go back to previous page
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode | storeId | deliveryAddress           | pickupAddress              | referralCode |
      | 5550005794   | 5550005794@tcstestmail.com | Hobert    | Beier    | US      | 07306   | 38463   | 104 Fleet St, Jersey City | 41 CENTRAL AVE Jersey City | pxziax       |

  @DIGIX-T2791 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2791_Share Code: Verify Share code present on RAF infosheet
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user validates Refer A Friend screen

    Examples:
      | mobileNumber | storeId |
      | 5550001764   | 38463   |

  @DIGIX-T2794 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2794_Register: : Verify user able to enter Referral code into referal code textbox
    ###uses the referral code ffeutm of 5550001764
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "<referralCode>"
    And the user taps on apply button
    Then Verify user is on Congratulations page
    And verify "You just got $10 off your first order of %15" is display
    Then the user click on Start Shopping
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And the user verifies the Credits message displayed on home screen
    And the user taps on the View Credits button displayed on home screen
    And the user verifies the My Credits screen of Offers tab
    And the user verifies the My Credits screen of Offers tab for One Credit
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode | storeId | deliveryAddress           | pickupAddress              | referralCode |
      | 5550005795   | 5550005795@tcstestmail.com | Lorene    | Jacobson | US      | 07306   | 38463   | 104 Fleet St, Jersey City | 41 CENTRAL AVE Jersey City | ffeutm       |

  @DIGIX-T2799 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2799_RAF: Verify if user click on Referral credit tab the credit balance info sheet will dispaly
    ##### using referral code lptk5j in mobile numbers 5550001731 and 5550001732
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen
    Then user validates the referral credit in Refer A Friend screen
    ###Then user validates the referral credit for "2" credit in Refer A Friend screen

    Examples:
      | mobileNumber | storeId |
      | 5550001768   | 38463   |

  @DIGIX-T2802 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2802_RAF: Verify In RAF Info sheet unique code with copy option should be displayed in sheet and once user click on Copy button, it should converted into copied text
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen


    Examples:
      | mobileNumber | storeId | deliveryAddress           | pickupAddress              |
      | 5550001770   | 38463   | 104 Fleet St, Jersey City | 41 CENTRAL AVE Jersey City |

  @DIGIX-T2786 @7NowMegaMenuRAF
    ###uses the referral code ffeutm of 5550001764
  Scenario Outline: DIGIX-T2786_RCP: Validate promo discounts should take priority over referral code
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
#    ##Then user select the pickup store "<storeId>"
    And the user taps on category "Deals"
    And the user the add 4 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the product quantity to 10
    Then user update the 2th product quantity to 10
    And the user scroll down
    Then user update the 1th product quantity to 7
    And the user waits for "10" seconds
    Then the user scroll down
    And verify the cart subtotal should be greater than 40
    And user enter Promo Code "BASKETOFF"
    Then the user validates "BASKETOFF" is applied
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And the user enter valid referral code "<referralCode>"
    And the user waits for "2" seconds
    And the user clicks on apply button
    And the user waits for "5" seconds
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message
    Then user validates 10 dollars order discount as per promotional offer
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
#    Then user validates details on pickup checkout page for "<storeId>" "<mobileNumber>"
#    And user verify checkout page for "Delivery" "<storeId>"
#    Then user validates checkout screen "<mobileNumber>","Delivery","<storeId>"
    And Validate Order Discount section with '-$7.5' value on checkout screen
    And the user go back to previous page from checkout page
    And verify user is on the cart page
    Then user click on close button in cart screen
    Then the user go back to previous page
    Then user change the pickup address "<pickupAddress>" "<storeId>"
#    Then user update the delivery address for "<deliveryAddress>"
    Then the user taps on view cart button
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message
    And user enter Promo Code "BASKETOFF"
    Then the user validates "BASKETOFF" is applied
    Then user validates 10 dollars order discount as per promotional offer
    And user taps on continue to checkout button
#    And user verify checkout page for "Delivery" "<storeId>"
    Then user validates details on pickup checkout page for "<storeId>" "<mobileNumber>"
    And Validate Order Discount section with '-$7.5' value on checkout screen
    And the user go back to previous page from checkout page
    And verify user is on the cart page
    Then user click on close button in cart screen
    ##Then the user go back to previous page
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | storeId | deliveryAddress           | pickupAddress              | referralCode | firstName | lastName | country | zipCode |
      | 5550005796   | 5550005796@tcstestmail.com | 38463   | 104 Fleet St, Jersey City | 41 CENTRAL AVE Jersey City | ffeutm       | Lorene    | Jacobson | US      | 07306   |

  @DIGIX-T2788N @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2788N_7-11 APP: Verify RAF line item should not appear in account tab for CANADA/PDI STORE of 7-11 app
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    Then the user taps on User profile
    And the user validates "Refer a Friend" text is not present on the screen

    Examples:
      | mobileNumber | email             | storeId | deliveryAddress           | pickupAddress             | referralCode |
      | 5550001817   | 1817@testmail.com | 32107   | 1260 MIDDLETON WAY Vernon | 1250 MIDDLETON WAY Vernon | pxziax       |

  @DIGIX-T2788E @7ElevenMegaMenuRAF
  Scenario Outline: DIGIX-T2788E_7-11 APP: Verify RAF line item should not appear in account tab for CANADA/PDI STORE of 7-11 app
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And the user validates "Refer a Friend" text is not present on the screen

    Examples:
      | mobileNumber | email             | storeId |
      | 5550003179   | 3179@testmail.com | 38463   |

  @DIGIX-T2795 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2795_Register: : Verify if user enter invalid code the error message should display to user "Invalid Referral Code" (cloned)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "<invalidReferralCode>"
    And the user taps on apply button
    And the user validates "Do you have a Referral Code" text is present on the screen

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode | invalidReferralCode | deliveryAddress           |
      | 5550005797   | 5550005797@tcstestmail.com | Joe       | Conroy   | US      | 33619   | yw9mwe              | 1260 MIDDLETON WAY Vernon |

  @DIGIX-T2780 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2780-[MegaMenu-RAF] Register-Verify once user is able to register successfully  then Referral code page should appear on the screen
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    Then user taps on No start shopping

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode |
      | 5550005798   | 5550005798@tcstestmail.com | Elfrieda  | Fadel    | US      | 33619   |

  @DIGIX-T2782 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2782-[MegaMenu-RAF]_Basket-Verify user able to apply Referral code from basket page
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress>"
    And the user waits for "5" seconds
    And verify user is on the home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Best Sellers"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the product quantity to 2
    Then user update the 2th product quantity to 3
    And the user scroll down
    Then user update the 1th product quantity to 2
    And the user waits for "6" seconds
    And user scroll to "Item Subtotal"
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And the user enter valid referral code "<referralCode>"
    And the user waits for "2" seconds
    And the user clicks on apply button
    And the user waits for "2" seconds
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode | referralCode | deliveryAddress      |
      | 5550005799   | 5550005799@tcstestmail.com | Garret    | Denesik  | US      | 33619   | pxziax       | 4250 S 78TH ST Tampa |

  @DIGIX-T2803 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2803_[MegaMenu-RAF]_RAF-Verify "How it works" tab should appear and once user clicks in "How it works" tab then Referral Program page should open
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then verify How It Works section in screen

    Examples:
      | mobileNumber | email                      | firstName | lastName  | country | zipCode | deliveryAddress      |
      | 5550005800   | 5550005800@tcstestmail.com | Stevie    | Armstrong | US      | 33619   | 4250 S 78TH ST Tampa |

  @DIGIX-T2793 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2793_[MegaMenu-RAF] Share code :(basket) Validate referrer using a referral code on basket and place the order successfully
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress>"
    And the user waits for "5" seconds
    And verify user is on the home page
    And the user taps on category "Breakfast All Day"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "15" seconds
    Then user update the 1th product quantity to 2
    Then user update the 2th product quantity to 2
    And the user scroll down
    Then user update the 1th product quantity to 3
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And the user enter valid referral code "<referralCode>"
    And the user waits for "2" seconds
    And the user clicks on apply button
    And the user waits for "2" seconds
    And Validate Referral Code Applied! and "<referralCode>" - Referral code successfully applied message
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user verify order status for order placed

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode | referralCode | deliveryAddress           |
      | 5550005801   | 5550005801@tcstestmail.com | Delinda   | Rohan    | US      | 38463   | pxziax       | 104 Fleet St, Jersey City |

  @DIGIX-T2800 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2800_[MegaMenu-RAF] RAF: Validate user will still see 1 credit until order becomes delivered only
    Given the user logs in with "<referrerMobileNumber>"
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen
    Then user navigates back from Refer A Friend screen
    And user logs out from profile screen
    And the user deletes the existing account for "<referreeMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<referreeMobileNumber>", "<referreeEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "RuntimeReferralCode"
    And the user taps on apply button
    And the user waits for "2" seconds
    Then Verify user is on Congratulations page
    And verify "You just got $10 off your first order of %15" is display
    Then the user click on Start Shopping
    Then user update the delivery address for "<deliveryAddress>"
    And the user taps on category "Best Sellers"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    Then user update the 1th product quantity to 1
    Then user update the 2th product quantity to 2
    And the user scroll down
    Then user update the 1th product quantity to 2
    And the user waits for "5" seconds
    And Validate Referral Code Applied! and "RuntimeReferralCode" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    And the user submit the rating
    And user close Order Status Screen
    And the user logs out from the app
    Given the user logs in with "<referrerMobileNumber>"
    Then the user taps on dont locate me
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user verify the credit tab in Refer a Friend screen

    Examples:
      | referreeMobileNumber | referrerMobileNumber | referreeEmail              | firstName | lastName | country | zipCode | storeId | deliveryAddress               | pickupAddress              |
      | 5550005802           | 5550001769           | 5550005802@tcstestmail.com | Osvaldo   | Feil     | US      | 07306   | 38463   | 104 Fleet St, Jersey City, NJ | 41 CENTRAL AVE Jersey City |

  @DIGIX-T2778 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2778_[MegaMenu-RAF] Account: Verify RAF line item should appear under Account tab for USA/MP/Guestuser
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress1>"
    ##Then user select the pickup store "<storeId1>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user navigates back from Refer A Friend screen
    And user close user profile
    And verify user is on the home page
    Then user update the delivery address for "<deliveryAddress2>"
    ##Then user select the pickup store "<storeId2>"
    Then the user taps on User profile
    Then user select the Refer a Friend from User Profile
    Then user navigates back from Refer A Friend screen
    Then user logs out from profile screen
    Then user clicks on Continue as guest
    And user add different address for "38720"
    Then the user taps on User profile
    Then user select Refer a Friend line for ContinueAsGuest
    And user verify the register page in Refer a Friend screen for continue as guest

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode | deliveryAddress1      | deliveryAddress2          | storeId1 | storeId2 |
      | 5550005803   | 5550005803@tcstestmail.com | Forrest   | Ferry    | US      | 33619   | 4250 S 78TH ST, Tampa | 5100 N 9th Ave, Pensacola | 38720    | 32504    |

  @DIGIX-T2789 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2789_[MegaMenu-RAF] Verify user can see  last 4 digits of their friend’s phone number in the referral history screen
    Given The app is launched
    And the user deletes the existing account for "<referrerMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<referrerMobileNumber>", "<referrerEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen
    Then user navigates back from Refer A Friend screen
    And user logs out from profile screen
    And the user deletes the existing account for "<referreeMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<referreeMobileNumber>", "<referreeEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "RuntimeReferralCode"
    And the user taps on apply button
    And the user waits for "2" seconds
    Then the user click on Start Shopping
    Then user update the delivery address for "<deliveryAddress>"
    And the user taps on category "Deals"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    Then user update the 1th product quantity to 2
    Then user update the 2th product quantity to 2
    And the user scroll down
    Then user update the 1th product quantity to 3
    And the user waits for "5" seconds
    And Validate Referral Code Applied! and "RuntimeReferralCode" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    And the user submit the rating
    And user close Order Status Screen
    And the user logs out from the app
    Given the user logs in with "<referrerMobileNumber>"
    Then user select the delivery address "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    And user verify the referral history screen

    Examples:
      | referreeMobileNumber | referreeEmail              | referrerMobileNumber | referrerEmail              | firstName | lastName | country | zipCode | storeId | deliveryAddress               | pickupAddress              |
      | 5550005804           | 5550005804@tcstestmail.com | 5550005805           | 5550005805@tcstestmail.com | Kenneth   | Purdy    | US      | 07306   | 38463   | 104 Fleet St, Jersey City, NJ | 41 CENTRAL AVE Jersey City |

  @DIGIX-T2798 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2798_[MegaMenu-RAF] RCP: Validate  Referral credit applies to both delivery and pickup
    Given the user logs in with "<referrerMobileNumber>"
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen
    Then user navigates back from Refer A Friend screen
    And user logs out from profile screen
    And the user deletes the existing account for "<referreeMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<referreeMobileNumber>", "<referreeEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "RuntimeReferralCode"
    And the user taps on apply button
    Then Verify user is on Congratulations page
    And verify "You just got $10 off your first order of %15" is display
    Then the user click on Start Shopping
    Then user update the delivery address for "<deliveryAddress>"
    And the user taps on category "Breakfast All Day"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the 1th product quantity to 2
    Then user update the 2th product quantity to 2
    And the user scroll down
    Then user update the 1th product quantity to 3
    And Validate Referral Code Applied! and "RuntimeReferralCode" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    And the user submit the rating
    And user close Order Status Screen
    And the user logs out from the app
    Given the user logs in with "<referrerMobileNumber>"
    Then the user taps on dont locate me
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user verify the credit tab in Refer a Friend screen
    Then user navigates back from Refer A Friend screen
    And user close user profile
    And verify user is on the home page
    Then user update the delivery address for "<deliveryAddress>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user verify the credit tab in Refer a Friend screen

    Examples:
      | referreeMobileNumber | referrerMobileNumber | referreeEmail              | firstName | lastName | country | zipCode | storeId | deliveryAddress               | pickupAddress              |
      | 5550005761           | 5550001767           | 5550005761@tcstestmail.com | Len       | Bayer    | US      | 07306   | 38463   | 104 Fleet St, Jersey City, NJ | 41 CENTRAL AVE Jersey City |

  @DIGIX-T2801 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2801_[MegaMenu-RAF] RAF: Verify if user clicks Back button of RAF info sheet and previous page no longer exist, It should navigates to Homepage
    Given the user logs in with "<referrerMobileNumber>"
    Then user select the pickup store "<storeId>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    Then user copies referral code from Refer A Friend screen
    Then user navigates back from Refer A Friend screen
    And user logs out from profile screen
    And the user deletes the existing account for "<referreeMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<referreeMobileNumber>", "<referreeEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code section
    And user click on Yes button
    Then Verify You’re All Set! page is display
    And the user enter the referral code "RuntimeReferralCode"
    And the user taps on apply button
    Then Verify user is on Congratulations page
    And verify "You just got $10 off your first order of %15" is display
    Then the user click on Start Shopping
    Then user update the delivery address for "<deliveryAddress>"
    And the user taps on category "Best Sellers"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the 1th product quantity to 1
    Then user update the 2th product quantity to 2
    And the user scroll down
    Then user update the 1th product quantity to 2
    And the user waits for "5" seconds
    And Validate Referral Code Applied! and "RuntimeReferralCode" - Referral code successfully applied message
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    And the user submit the rating
    And user close Order Status Screen
    Then verify user is on the home page

    Examples:
      | referreeMobileNumber | referrerMobileNumber | referreeEmail              | firstName | lastName | country | zipCode | storeId | deliveryAddress               | pickupAddress              |
      | 5550005762           | 5550001798           | 5550005762@tcstestmail.com | Jessie    | O'Conner | US      | 07306   | 38463   | 104 Fleet St, Jersey City, NJ | 41 CENTRAL AVE Jersey City |

  @DIGIX-T2787 @7NowMegaMenuRAF
  Scenario Outline:DIGIX-T2787-[MegaMenu-RAF]_RCP: Validate user should see an EMPTY input space for referral code on the basket if user User has not input a valid referral code upon account registration and AND User has created their account within the last [x] days and AND User DOES NOT have an ord
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address for "<deliveryAddress>"
    And the user waits for "5" seconds
    And verify user is on the home page
    Then user clicks on "convenience" Category
    And the user taps on category "Deals"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "2" seconds
    Then user update the product quantity to 2
    Then user update the 2th product quantity to 1
    And the user scroll down
    Then user update the 1th product quantity to 1
    And the user waits for "5" seconds
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details
    And user click on back button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then the user scroll down
    Then user taps on add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user clicks on help icon
    And the user waits for "10" seconds
    And user click on "I want to cancel my Order" option
    And user click on "I no longer want it" option on cancel order screen
    And user click on Cancel order button
    Then user go back from Order Details
    And the user clicks on back from help screen
    Then verify user is on the home page
    Then user clicks on "convenience" Category
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Deals"
    And the user the add 3 product from PLP
    Then the user taps on view cart button
    And the user waits for "5" seconds
    Then user update the product quantity to 1
    Then user update the 2th product quantity to 1
    Then user update the 3th product quantity to 1
    And verify user is on the cart page
    Then user click on close button in cart screen
    Then the user go back to previous page
    And the user waits for "10" seconds
    And verify user is on the home page
    And the user waits for "5" seconds
    Then the user taps on cart tab
    And the user waits for "10" seconds
    Then the user taps on view cart button
    Then the user scroll up
    And the user waits for "80" seconds
    Then user update the product quantity to 1
    And the user waits for "80" seconds
    Then the user scroll down
    And the user waits for "5" seconds
    Then user click on promo codes
    And the user waits for "10" seconds
    And user click on back button
    Then the user scroll up
    Then the user scroll down
    And the user waits for "5" seconds
    Then the user taps on Referral Code
    Then Validate Referral code page with all the details

    Examples:
      | mobileNumber | email                      | firstName | lastName  | country | zipCode | deliveryAddress         |
      | 5550005763   | 5550005763@tcstestmail.com | Shon      | Abernathy | US      | 75035   | 4250 S 78TH ST Tampa FL |
