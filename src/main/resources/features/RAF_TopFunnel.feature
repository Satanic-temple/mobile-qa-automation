Feature: RAF_TopFunnel


  @CANOWV2-T15309 @CANOWV2-T153010 @CANOWV2-T15305
  Scenario Outline: CANOWV2-T15309_Register: RAF Register Toast message: Verify user able to enter Referral code and verify toast message
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code Page

#  And the user enter the referral code in Referral Page "referralcode"
    And the user enter the referral code "<invalidReferralCode>"
    And the user taps on apply button
    And the user waits for "30" seconds
    And the user validates "Invalid referral code" text is present on the screen

    And the user enter the referral code "<validReferralCode>"
    And the user taps on apply button
    And verify green toast message "You earned $10 in credits."
#  Then user select the delivery address "39216"
#  Then verify user is on the home page

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode | invalidReferralCode |validReferralCode | deliveryAddress       |
      | 5550005971   | 5550005971@tcstestmail.com | Joe       | Conroy   | US      | 33619   | yw9mwe     | pxziax           |15300 Preston road |

  @CANOWV2-T15306 @CANOWV2-T15307 @7NowMegaMenuRAF
  Scenario Outline: DIGIX-T2781 Basket: Verify "Referral code applied " text should not display on the basket page if new user does not apply referral code during registrtaion flow
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me
    Then verify user is on Referral code Page
    Then the user taps on dont locate me and No thanks start shopping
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
      | 5550005972   | 5550005972@tcstestmail.com | Garret    | Denesik  | US      | 33619   | pxziax       | 4250 S 78TH ST Tampa |


  @CANOWV2-T15287 @CANOWV2-T15286 #612 ios 526 android
  Scenario Outline: CANOWV2-T15287 or CANOWV2-T15286: RAF main screen: Verify "How it works" tab should appear and once user clicks in "How it works" tab then 'Refer A Friend' page should open
    Given the user logs in with "<mobileNumber>"
    Then the user taps on User profile
    And user select the Refer a Friend from User Profile
    And verify text on the screen "Refer a Friend"
    And user clicks on how it works
    And verify text on the screen "What is the Refer a Friend Program?"
#    @CANOWV2-T15286 start
    And the user click back button
    Then user copies referral code from Refer A Friend screen
    Examples:
      | mobileNumber |
      | 5550005920  |

