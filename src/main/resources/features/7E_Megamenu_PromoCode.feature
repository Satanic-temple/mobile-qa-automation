@MegamenuPromoCode

Feature: 7EMegamenuPromoCode

  @DIGIX-XXXX @MAX-T6981 @MegamenuPromoCode
  Scenario Outline: [MAX-T6981]_[7E][PromoCode] - Verify user can navigate from Home screen to Promo Code screen via Megamenu
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And user click on home page
    When the user clicks on User profile
    And verify user is on Mega menu screen
    Then Menu option Promo Codes are displayed
    And Tap on Promo Codes
    Then User is navigated to the Promo Code screen
    And Verify that the Promo Code entry field is visible
    Then The screen displays an input field labeled Enter Promo Code and a disabled Apply button
    And Tap the back arrow top-left
    Then User returns to the Mega Menu without app crash or data loss
    And Close the Mega Menu by tapping outside the menu or pressing back
    Then Mega Menu closes and returns to Home screen

    Examples:
      | mobileNumber |
      | 5550003057   |

  @DIGIX-XXXX @MAX-T6982 @MegamenuPromoCode
  Scenario Outline: [MAX-T6982]_[7E][PromoCode] - Validate promo code input field and validation states
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And user click on home page
    When the user clicks on User profile
    And verify user is on Mega menu screen
    Then Menu option Promo Codes are displayed
    And Tap on Promo Codes
    And Enter invalid code "<invalidCode>"
    Then Error "<invalidCodeError>" is displayed
    And Enter already used code "<alreadyUsedCode>"
    Then Error "<alreadyUsedError>" is displayed
    And Enter code in lowercase "<lowercaseCode>"
    Then Error "<lowercaseCodeError>" is displayed
    And Enter a valid promo code "<validCode>"
    Then Relevant popup is displayed

    Examples:
      | mobileNumber | invalidCode | invalidCodeError          | validCode | alreadyUsedCode | alreadyUsedError                  | lowercaseCode | lowercaseCodeError        |
      | 5550003066   | XYZ1234      | Promo code Does not exist | 123       | INSTORE         | You have already used this code   | instore       | Promo code Does not exist |


  @MAX-T6985 @MegamenuPromoCode
  Scenario Outline: MAX-T6985_Validate error handling and reliability during promo flow
    Given The app is launched
    And the user taps on SignInOrRegister
    And the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen and click Promo Code
    When invalid Promo Code "<promocode>" is entered
    And click on Promo Code Apply button
    And Promo code does not exist is displayed

    Examples:
      | mobileNumber |	promocode	|
      | 4704704701   |	TESTING123	|

  @MAX-T6986 @MegamenuPromoCode
  Scenario Outline: MAX-T6986_Validate order-related promo code modal
    Given The app is launched
    And the user taps on SignInOrRegister
    And the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen and click Promo Code
    When invalid Promo Code "<promocode>" is entered
    And click on Promo Code Apply button
    And Almost there! Add items to cart text is displayed
    And click on Order Now button
    And validate Orders tab is navigated at the bottom

    Examples:
      | mobileNumber |	promocode	|
      | 5550003055   |	123         |

    @DIGIX-XXXX @MAX-T6984 @MegamenuPromoCode
    Scenario Outline: [MAX-T6982]_[7E][PromoCode] - Validate promo code input field and validation states
      Given The app is launched
      When the user taps on SignInOrRegister
      Then the user logs in the app using "<mobileNumber>"
      And verify user is on the home page
      And user click on home page
      When the user clicks on User profile
      And verify user is on Mega menu screen
      Then Menu option Promo Codes are displayed
      And Tap on Promo Codes
      And Enter valid promo "<promoCode>" and tap Apply
      Then Error "<alreadyUsedError>" is displayed
      Examples:
        | mobileNumber | promoCode |  alreadyUsedError |
        | 5550001868   | ATTR1     | PromoCode already Redeemed |




  @MAX-T6987 @MegamenuPromoCode
  Scenario Outline: MAX-T6987_Validate in-store coupon promo code redemption
    Given The app is launched
    And the user taps on SignInOrRegister
    And the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen and click Promo Code
    And Apply button is disabled
    When INSTORE Promo Code "<promocode>" is entered
    Then Apply button is enabled
    And click on Promo Code Apply button
    And You scored a FREE large drink! text is displayed
    And clicked on Redeem button
    And validate My Rewards tab is navigated
    And the user deletes the existing account for "<mobileNumber>"


    Examples:
      | mobileNumber |	promocode			|
      | 4704704702   |	INSTORE			    |

  @MAX-T6988 @MegamenuPromoCode
  Scenario Outline: MAX-T6988_Validate referral promo code application and redirection to Order screen
    Given The app is launched
    And the user taps on SignInOrRegister
    And the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen and click Promo Code
    When Refer a friend Promo Code "<promocode>" is entered
    Then Apply button is enabled
    And click on Promo Code Apply button
    And Promo code does not exist is displayed
    And the user deletes the existing account for "<mobileNumber>"

    Examples:
      | mobileNumber |	promocode	|
      | 4704704701   |	RAF10	    |

  @DIGIX-XXXX @MAX-T6983 @MegamenuPromoCode
  Scenario Outline: Validate promo code process and transition to Gold Pass Hub

    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>" with email "<email>"
    When the user taps on "SignInOrRegister"
    And the user deletes the existing account for "<mobileNumber>"
    Then the user registers a new user with:
      | Mobile Number | <mobileNumber> |
      | Email         | <email>        |
      | First Name    | <firstName>    |
      | Last Name     | <lastName>     |
      | Country       | <country>      |
      | Zip Code      | <zipCode>      |

    And the user taps on "Don’t Locate Me"
    And the user taps on "No Thanks, Start Shopping"
    Then the user should be on the Home page
    And the user clicks on the Home page
    When the user navigates to the User Profile from the Home page
    Then the user should be on the Mega Menu screen
    And the "Promo Codes" menu option should be displayed
    When the user taps on "Promo Codes"
    Then the user should be navigated to the Promo Code screen
    And the Promo Code entry field should be visible
    When the user enters valid promo code "<promoCode>" and taps on "Apply"
    Then a success modal should be displayed with the "Go to Subscription Hub" button
    When the user taps on "Go to Subscription Hub"
    Then the message "<SuccessMessage>" should be displayed

    Examples:
      | mobileNumber | email                  | firstName | lastName | zipCode | country | promoCode | SuccessMessage        |
      | 4704704704   | coreauto1004@gmail.com | San       | pen      | 75234   | US      | ATTR1     | Promo Code Applied!   |
