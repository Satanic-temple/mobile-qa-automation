@Login @FullTestSuiteRun
Feature: Login 7Now Functionality

  @DIGIX-T1595 @Login7Eleven
  Scenario Outline: DIGIX-T1595_(Login) 7-Eleven Registered User Login via New Device
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550005705   |

  @DIGIX-T1596 @Login7Now
  Scenario Outline: DIGIX-T1596_(Login) 7 NOW Registered User Login via New Device
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Examples:
      | mobileNumber |
      | 5550001529 |

  @DIGIX-T1737 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1737_Verify the User is able to request a Resend OTP via SMS by clicking "Didn't Get a Code"
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then verify user is on OTP page
    And the user taps on Didn't Get a code
    Then verify the popup saying Text Code or Call with Code fields
    Then the user taps on Text Code
    Then verify the text "Request Again in 29 secs"
    Then the user enters the new OTP "<mobileNumber>"
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001146   |

  @DIGIX-T1738 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1738_Verify the User is able to request a Resend OTP via Email by clicking "Didn't Get a Code"
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then taps on Didn't get a code
    Then Click on Email new code
    Then the user enters the email OTP for "<mobileNumber>"
    And verify user is on the home page
    Examples:
      | mobileNumber |
      | 5550006190   |

  @DIGIX-T1735 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1735_[CA][Login] Validate that the user is able to Sign In to the consumer app using [CA MobileNumber]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Examples:
      | mobileNumber |
      | 5550001094   |

  @DIGIX-T1834 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1834_[US][Login] Validate the back button functionality from the [Email OTP Screen]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then the user enters mobile OTP "<mobileNumber>"
    Then verify user email address screen
    And the user click on back button
    Then verify enter mobile number screen is display
    Examples:
      | mobileNumber |
      | 5550001159   |

  @DIGIX-T1748 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1748_Verify the User is able to request a Resend OTP via SMS by clicking "Didn't Get a Code"
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then verify user is on OTP page
    And the user taps on Didn't Get a code
    Then verify the popup saying Text Code or Call with Code fields
    Then the user taps on call with Code
    Then verify the text "Request Again in 29 secs"
    Then the user enters the new OTP "<mobileNumber>"
    And verify user is on the home page
    Examples:
      |mobileNumber|
      | 5550001155 |

  @DIGIX-T1749 @Login7Now @Login7Eleven
  Scenario Outline:  DIGIX-T1749_Users account locked due to multiple wrong OTP's
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using Mobile number "<mobileNumber>"
    When the user taps on Continue
    When the user enters an incorrect OTP and tap on Continue "<incorrectOTP>"
    Then user get a popup option saying Login Failed. Contact Support

    Examples:
      | mobileNumber | incorrectOTP |
      | 5550001013   | 123456       |

  @DIGIX-T1814 @Login7Now
  Scenario Outline: DIGIX-T1814_[Registration] Verify the New User Registration on 7Now Consumer App With New Phone Number and With Referral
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
    Then user select the delivery address after deleting existing account details "39216"
    And verify user is on the home page

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | referralCode | country |
      | 5550005337   | 5550005337@testmail.com | Ikea      | Towner   | 30297   | 2v88dm             | US      |

  @DIGIX-T1884 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1884_[US][Login] Validate the Verify Email screen when the [user enters invalid email OTP while sign In on New Device]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then Enter mobile number screen should be displayed
    When user enter "<mobileNumber>" and click on continue
    Then App should be navigates to Verify Account phone number OTP screen for "<mobileNumber>"
#    When user enters otp for "<mobileNumber>" and click on continue
    And the user enters mobile OTP "<mobileNumber>"
    Then Successfully Verified the Mobile number and the app should prompt the What's your email ? screen.
    When user enters correct "<email>"
    And the user enters an incorrect email OTP and tap on Continue
    Then verify error message for wrongotp for email "<email>"
    And the user click on back button
    And the user clicks on continue button
    And the user enters the email OTP for "<mobileNumber>"
    Then App validates the email address OTP and app navigates to what's your name screen.

    Examples:
      | mobileNumber | email             |
      | 5550003021   | 3021@testmail.com |


  @DIGIX-T1736 @Login7Now @Login7Eleven #NA for android
  Scenario Outline: DIGIX-T1736_[US][Login] Validate that the User is shown an [Error Message for Incorrect Mobile & Email OTP's]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" to enter wrong otp
    Then verify error message for "<mobileNumber>"
    And the user enters mobile OTP "<mobileNumber>"
    And the user enters an incorrect email OTP and tap on Continue
    Then verify error message for wrong email OTP for "<email>"
    Examples:
      | mobileNumber | email             |
      | 5550001142   | 1142@testmail.com |

  @DIGIX-T1840 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1840_[US][Login]Validate that the user is able to receive a new email OTP via [Send new code > Email new code]
    Given The app is launched
    And the user waits for "4" seconds
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then User enter wrong OTP
    Then verify error message in OTP Screen
    And Tap on send new code link
    Then Click on Email new code
    Then App should navigate to email OTP code screen

    Examples:
      | mobileNumber |
      | 5550001448   |

  @DIGIX-T1816 @Login7Now
  Scenario Outline: DIGIX-T1816_[US][Registration] Verify that a new user not able to register on the 7N App using [Blocked Email]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then enter invalid emailId "<email>" and Click On continue
    Then taps on Didn't get a code
    Then User should be able to get a popup option saying Email the Code
    And Never received OTP message  in the email

    Examples:
      | mobileNumber | email                     |
      | 5550005887   | 6346557523@mailinator.com |

  @DIGIX-T1881 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1881_[US][Login]Validate that the 'Continue' button is disabled when the [user enters less than 10 digits on Enter mobile number screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>"
    Then the user validates "We'll text you a verification code. Message and data rates may apply." text is present on the screen
    Then user verifies Continue button is "not displayed"
    Examples:
      | mobileNumber   |
      | 55500010     |

  @DIGIX-T1880 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1880_[US][Login]Validate the Text and Button when the [user entered Valid mobile number on Enter mobile number Screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>"
    Then the user validates "We'll text you a verification code. Message and data rates may apply." text is present on the screen
    Then user verifies Continue button is "displayed"
    Examples:
      | mobileNumber   |
      | 5550001052     |

  @DIGIX-T1883 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1883_[US][Login]Validate the Email OTP Validation for New Email [with Existing Phone Number and Unverified Email with No Wallet]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then the user validates "What’s your email?" text is present on the screen
    Then user enters random email id
    And user click on "Continue"
    Then the user validates "Verify email" text is present on the screen
    Then the user validates "Enter the one time code we sent to" text is present on the screen

    Examples:
      | mobileNumber   |
      | 3061111122    |

  @DIGIX-T1888 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1888_[US][Login]Validate that a user cannot sign in [using a blocked email with an existing VoIP phone]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then the user enters "<email>" emailID
    And user click on "Continue"
    Then the user enters the email OTP for "<mobileNumber>"
    Then the user validates "already in use" text is present on the screen
    Then the user validates "Email ye0001923@asge.com is in use on another account." text is present on the screen
    And user click on "Change Email"
    Then user enters reenter new email id
#    And user click on "Continue"
#    Then the user validates "Verify email" text is present on the screen
#    Then the user enters the email OTP for "<mobileNumber>"
#    Then the user validates "your name?" text is present on the screen
#    Then the user validates "Personalize your experience" text is present on the screen
    Examples:
      | mobileNumber   | email           |
      | 3061111117    |ye0001923@asge.com|

  @DIGIX-T1886 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1886_[US][Login]Validate that the user is able to Sign-In via VOC [When the user is Not Received Mobile OTP]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then User unlock account "<mobileNumber>"
    Then the user enters "<mobileNumber>"
    And user click on "Continue"
    And the user taps on Didn't Get a code
    Then the user validates "Verify with email, then change the number associated with your account" text is present on the screen
    And user click on "Email Code"
    Then the user validates "Verify Account" text is present on the screen
    Then the user enters mobile OTP "<mobileNumber>"
#    Then the user validates "Contact Support" text is present on the screen
#    Then the user validates "Unable to complete request" text is present on the screen
    Examples:
      | mobileNumber   |
      | 5550005328     |
#      | 3062222202    |

  @DIGIX-T1887 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1887_[US][Registration] Validate Registration flow Using Existing Email [Linked to Another Account Without Wallet and New Mobile Number]one number , no wallet [ New Mobile Number ]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then the user enters "<email>" emailID
    And user click on "Continue"
    Then the user enters the email OTP for "<mobileNumber>"
    Then the user validates "already in use" text is present on the screen
    And user click on "Update mobile number"
    Then the user validates "Verify Account" text is present on the screen
    Then the user enters mobile OTP "5550007176"
    Then the user validates "Update mobile number" text is present on the screen
    Examples:
      | mobileNumber   |email               |
      | 3062222204     |7176@testmail.com   |

  @DIGIX-T1873 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1873_[US][Login]Validate the 'Continue' button is not displayed when the [user enters a partial OTP on Email OTP screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then verify user email address screen
    And user enter partial OTP
    And user verifies Continue button is "not displayed"

    Examples:
      | mobileNumber |
      | 5550001159   |

  @DIGIX-T1874 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1874_[US][Login]Validate the Fields and Buttons UI validations [when user is on Email OTP Screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then verify user email address screen
    Then the user validates "1***a@testmail.com" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550001160   |

  @DIGIX-T1875 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1875_[US][Login] Validate the back button functionality from the [Verify Account Screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid"<mobileNumber>" and go to Verify Account screen
    And user validates the back button of "Verify Account" screen

    Examples:
      | mobileNumber |
      | 5550001162  |

  @DIGIX-T1877 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1877_[US][Login]Validate the 'Continue' button is not displayed when the [user enters a partial OTP on Verify Account Screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid"<mobileNumber>" and go to Verify Account screen
    And user enter partial OTP
    And the user verifies the "Verify Account" screen for "<mobileNumber>"
    Then the user validates "(555) 000-1192" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550001192|

  @DIGIX-T1858 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1858_[US][Login]Verify that the user is able to update a new landline number for an existing account with a registered email and No wallet by [Didn't get a code? > Email code]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user login in the app using "<mobileNumber>"
    Then taps on Didn't get a code
    And the user click on Email Code
    And the user enters mobile OTP "<mobileNumber>"
#    When user enters otp for "<mobileNumber>" and click on continue
    Then the User enter "<landlineNumber>" to Login new landline number and click On continue

    Examples:
      | landlineNumber |  | mobileNumber |
      | 4252528954     |  | 5550001175   |

  @DIGIX-T1833 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-T1833-[US][Login] Validate the Email OTP screen behavior when the user entered [Invalid Email OTP]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then the user enters mobile OTP "<mobileNumber>"
    Then verify user email address screen
    When the user enters an incorrect Email OTP and tap on Continue "<incorrectOTP>"
    And the user click on back button
    And user should be landed on the welcome screen
    Examples:
      | mobileNumber | incorrectOTP |
      | 5550001173   | 123456       |

  @DIGIX-T1904 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-T1904-[US][Login] Validate that email OTP prompt is not shown for [Previously used device > Sign in again]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user land in email page using "<mobileNumber>"
    And verify user is on new device detected screen
#    Then user verify text "New device detectedScreen" is displayed
    Then the user land in home page using "<mobileNumber>"
    And verify user is on the home page
    And the user logs out from the app
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then user verify text "New device detected" is not displayed
    And verify user is on the home page
    And the user logs out from the app

    Examples:
      |mobileNumber|
      | 5550001138 |

  @DIGIX-T1895 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-T1895-[US][Login] Validate the What's your email? Screen [Validation]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user land in email page using "<mobileNumber>"
    Then Successfully Verified the Mobile number and the app should prompt the What's your email ? screen.
    Then user verify continue button is not displayed
    Then the user enters "<email>" emailID
    Then the user verify continue button is displayed

    Examples:
      | mobileNumber | email             |
      | 7032539901   | 9901@testmail.com |

  @DIGIX-T1691 @Login7Now
  Scenario Outline: DIGIX-T1691_(Login) User continuing as a Guest to navigate to order/transaction history and login in as a Registered User (7 NOW/7-Eleven)
    Given The app is launched
    Then user close location popup
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    When User clicks on User profile to check the transaction or Order History.
    #Then Consumer app will ask user to sign in
    When the user taps on SignInOrRegister from guest user
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "39216"
#    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    And verify user is on the home page

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country |
      | 5550005338   | 5550005338@testmail.com | Scotty    | Henry    | 30297   | US      |

  @DIGIX-T1695 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1695_[US][Login] Sign in after using the app as a guest from [Mega menu >Account Details]
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    And user go to account details section
    When the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001106   |

  @DIGIX-T1813 @Login7Now
  Scenario Outline: DIGIX-T1813_[Registration] Verify the New User Registration on 7Now Consumer App With New Phone Number and Without Referral
    Given The app is launched
    Then user close the location access popup
    And the user deletes the existing account for "<mobileNumber>"
#    Then user verifies landing page displayed
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    Then user adds different delivery address for "39216"
    Then user update the delivery address "39216"
    And verify user is on the home page
    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country |
      | 5550005334   | 55500053334@testmail.com | Randy     | Strosin  | 30297   | US      |

  @DIGIX-T1692 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1692_(Login) User continuing as a Guest to navigate to payment methods and login in as a Registered User (7 NOW/7-Eleven)
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    When user goes to user profile without setting address
    Then click on Payment Methods
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001110   |


  @DIGIX-T1694 @Login7Now
  Scenario Outline: DIGIX-T1694_User continuing as a Guest to place an order and login in as a Registered 7 NOW user
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    When user goes to user profile without setting address
    Then click on Payment Methods
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "38463"
#    And the user verifies view cart button is not visible
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    Examples:
      | mobileNumber |
      | 5550001113   |

  @DIGIX-T1885 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1885_[US][Login] Change your email Modal - Brand New Ph #, No email on file and enter blocked email, Access to email entered [Validation]
  #    Precondition: user should have a blocked(already in use) email address for email and a fresh email should be provided in changeEmail
    Given The app is launched
    Then user close location popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page

    Examples:
      | mobileNumber | email                     | firstName | lastName | country | zipCode | changeEmail       |
      | 5550005330   | 5550005330@mailinator.com | Tyson     | Robel    | US      | 07306   | 1189@testmail.com |

  @DIGIX-T1889 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1889_[US][Login] Validate the VoIP user is able to Sign-In via VOC [When user Using Existing Email > Linked to Another Account With Wallet]
  #    Precondition: user should have 1193@testmail.com registered with active wallet balance
    Given The app is launched
    Then user close location popup
    Then the user waits for "5" seconds
    And user clicks on privacy policy link
    And validates privacy policy section for US and CA
    And user clicks on back button on privacy policy and terms of use screen
    And the user clicks on terms of use link
    And validates terms and conditions links for US and CA
    And user clicks on back button on privacy policy and terms of use screen
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"

    Examples:
      | mobileNumber | email             |firstName | lastName | country | zipCode |
      | 5550005347   | 5550005347@testmail.com |Tyson     | Robel    | US      |07306    |

  @DIGIX-T1890 @Login7Now
  Scenario Outline: DIGIX-T1890_[CA][Registration] Verify that a new [user can register on the 7N App using New Valid Phone Number
    Given The app is launched
    Then user close location popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then user close location popup
    Then user select the delivery address "32107"
    And the user clicks on User profile
    And user clicks on account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<zipCode>"
    And the user clicks on back button on account details page
    And user logs out from profile screen

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode |
      | 5550005331   | 5550005331@testmail.com | Tyson     | Robel    | Canada  | V1B 2V9 |

  @DIGIX-T1603 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1603_[US][Registration]Validate that registration is successful with [claiming the new phone number for Phone number is already registered]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And user close location popup
#    Then the user handles popup
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
#    Then user goes to user profile without setting address
    And the user clicks on User profile
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    And the user logs in the app using "<mobileNumber>" to enter wrong otp
    Then verify error message for "<mobileNumber>"
    And the user enters mobile OTP "<mobileNumber>"
    And the user taps on dont locate me
#    Then verify user is on the home page
    And the user clicks on User profile
    And user is navigated to account details
    And Verify Account details "<mobileNumber>" "<email>", "<firstName>", "<lastName>", "<zipCode>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country |
      | 5550005332   | 5550005332@tcstestmail.com | Scotty    | Henry    | 30297   | US      |

  @DIGIX-T1562 @Login7Now
  Scenario Outline: DIGIX-T1562_[US][Login] Validate that user cart is persisted for [7N App User > Sign In to 7N App Again]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "38463"
    And the user verifies view cart button is not visible
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And the user verifies cart is not empty
    And the user closes the cart
    And the user go back to previous page
    And the user logs out from the app
    Then user kills app
    Then user launches sevenNow app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And the user navigates to cart screen
    And the user verifies cart is not empty
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    Examples:
      |mobileNumber|
      | 5550003353 |

  @DIGIX-T1843 @Login7Eleven
  Scenario Outline: DIGIX-T1843_[US][Login] Validate Email Otp Screen with SendNewCode link kill and launch of the app [Validation]
    Given The app is launched
#    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then the user enters mobile OTP "<mobileNumber>"
    And the user enters incorrect email OTP "123456"
    Then user taps on send new code from email OTP page
    And verify user is on send new code option page
    And user kills app
    Then user launches sevenEleven app
    When the user taps on SignInOrRegister

    Examples:
      | mobileNumber |
      | 5550003129   |

  @DIGIX-T2010Actual @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T2010_[US][Registration] Registration flow after using the app as a guest from [Mega menu >Account Details]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    Then user close location popup
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    And user go to account details section
    When the user taps on SignInOrRegister from guest user
#    When the Guest user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    Then user adds different delivery address for "39216"
#    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<zipCode>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode |
      | 5550005339   | 5550005339@tcstestmail.com | Amberly   | Abshire  | US      | 30297   |


  @DIGIX-T2011Actual @Login7Now @Login7Eleven
  Scenario Outline:  DIGIX-T2011_[CA][Registration] Registration flow after using the app as a guest from [Mega menu >Account Details]
    Given The app is launched
    Then user close location popup
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    And user go to account details section
    When the user taps on SignInOrRegister from guest user
#    When the Guest user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "32107"
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<zipCode>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode |
      | 5550005336   | 5550005336@tcstestmail.com | Amberly   | Abshire  | Canada  | V1B 2V9 |

#  @DIGIX-T1572 @Login7Now
#  Scenario Outline: DIGIX-T1572_Web Registered User Placing a Convenience pickup order by adding the single product from convenience Category - Fresh Food
#    Given The app is launched
#    And the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app using "<mobileNumber>"
#    And verify user is on the home page
#    Then user select the pickup store "38463"
#    Then user clicks on "convenience" Category
#    Then user select "Fresh Food" subcategory
#    Then user adds 1 products from the subcategory
#    And the user taps on view cart button
#    And verify user is on the cart page
#    And user taps on continue to checkout button
#    And verify Last chance before checkout screen
#    And user is navigated to checkout screen
#
#    Examples:
#      |mobileNumber|
#      | 5550001002 |

  @DIGIX-T1598 @Login7Eleven
  Scenario Outline: DIGIX-T1598_(Login) User continuing as a Guest to navigate to the fuel banner in home page and login in as a Registered User (7-Eleven)
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    Then verify user is on the home page
    Then User clicks on "Fuel" banner
    Then the user taps on SignInOrRegister from guest user
    Then the user successfully log in to the app using "<mobileNumber>"
    And verify user is on the home page
    Examples:
      | mobileNumber |
      | 5550005705   |

  @DIGIX-T1648 @Login7Eleven
  Scenario Outline: DIGIX-T1648 [US][Login] Validate merging of accounts is not successful and VOC flow is initiated for the case of [Merge Account > Non-zero wallet balance for victim account]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And  user is on the home page validation
    And user is navigated to user profile screen and click Merge Account
    Then user selects preferred search method
    Then the user enters other Account "<phoneNumber>"
    Then verify Contact support is Displayed

    Examples:
      |mobileNumber| phoneNumber |
      | 5550001203 | 5550001202 |

  @DIGIX-T1986 @Login7Eleven
  Scenario Outline: DIGIX-T1986_[US][Login] Sign in after using the app as a guest from [Mega menu > Transaction history][7E app only]
    Given The app is launched
    Then the user taps on ContinueAsGuest
    When the user clicks on User profile
    When the user clicks on transaction History
    Then Consumer app will ask user to sign in
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550003952   |

  @DIGIX-T1894 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1894_[Validation] Validate the Verify Account Screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid"<mobileNumber>" and wait for continue button in otp screen
    And Verify account screen

    Examples:
      | mobileNumber |
      | 5550001190   |

  @DIGIX-T1882 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1882_[Registered User] [Validation] Validate Send new code link from Verify Account Phone Number OTP screen using Email code option then kill the app and launch
    Given The app is launched
    When the user taps on SignInOrRegister
    Then User unlock account "<mobileNumber>"
    Then the user enters "<mobileNumber>" and clicks on Continue button
    When the user enters an incorrect OTP "123456" and tap on Continue
    And user click on "Send new code"
#    Then the user validates "Verify with email, then change the number associated with your account" text is present on the screen
    And user click on "Email Code"
    Then the user validates "Verify Account" text is present on the screen
    Then the user validates "Enter the one time code we sent to" text is present on the screen
    Then the user validates "1***2@testmail.com" text is present on the screen
    Then user kills app
#    Then user relaunch app
    Then user relaunch app alone
    Then user verifies landing page displayed

    Examples:
      | mobileNumber   |
      | 5550001052     |

  @DIGIX-T1563 @Login7Eleven
  Scenario Outline:DIGIX-T1563_[US][Login] Validate that user cart is persisted for [7E App User > Sign In to 7E App Again]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "33006"
    And the user verifies view cart button is not visible
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fresh Bakery"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And the user verifies cart is not empty
    And the user closes the cart
    And the user go back to previous page
    And the user logs out from the app

    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "33006"
    And the user navigates to cart screen
    And the user verifies cart is not empty
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    Examples:
      |mobileNumber|
      | 5550009003 |

  @DIGIX-T1809Actual @Login7Eleven
  Scenario Outline:DIGIX-T1809- [Registration]  Verify the New User Registration on 7Eleven Consumer App  With New Phone Number
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And user clicks on privacy policy link
    And validates privacy policy section for US and CA
    And validates terms and conditions links for US and CA
    And user clicks on back button on privacy policy and terms of use screen
    When the user taps on SignInOrRegister
    Then the user register the new user with invalid zipcode "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<invalidzipCode>"
    And user verifies Continue button is "not displayed"
    And user enters valid zipCode "<validzipcode>"
    And the user clicks on continue button
#    And the user taps on Do not locate me
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "39216"
#    Then user change the "<deliveryAddress1>" "38463"
    And user is navigated to user profile screen
    And user clicks on account details
    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<validzipcode>"
    And the user clicks on back button on account details page
    And user logs out from profile screen

    Examples:
      | mobileNumber | email             | firstName | lastName  | invalidzipCode |validzipcode|
      | 4196982034   | 2034@testmail.com | Randy     | Strosin   | 3029           |     75035  |

  @DIGIX-T1693 @Login7Eleven @Login7Now
  Scenario Outline: DIGIX-T1693_[US][Login] Sign in after using the app as a guest from [Mega menu >7 NOW Gold Pass]
    Given The app is launched
    When the user taps on ContinueAsGuest
#    Then the user selects delivery option and enter address
#    Then user select the delivery address after deleting existing account details "38463"
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    Then user goes to user profile without setting address
    When the Guest user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Examples:
      |mobileNumber|
      | 5550001149 |

  @DIGIX-T1878  @Login7Now  @Login7Eleven
  Scenario: DIGIX-T1878_[US][Login] Validate the back button functionality from the [Enter mobile number screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    And user validates back button of "Enter mobile number" screen

  @DIGIX-T1879  @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-1879_[Validation] Verify the Verify Account Screen using Invalid mobile number OTP code then kill and launch the app
    Given The app is launched
    When the user taps on SignInOrRegister
    Then User unlock account "<mobileNumber>"
    Then the user enters "<mobileNumber>" and clicks on Continue button
    When the user enters an incorrect OTP "123456" and tap on Continue
    Then user kills app
    Then user relaunch app
    Then user verifies landing page displayed
    Examples:
      | mobileNumber   |
      | 5550001052     |

  @DIGIX-T1733 @Login7Now  @Login7Eleven
  Scenario Outline: DIGIX-T1733_Verify that the User is not able to login to the consumer app with a Landline Number
    Given The app is launched
    And the user taps on SignInOrRegister
    Then user enters a "<landlineNumber>" to Login
    Then user verify continue button is not displayed

    Examples:
      | landlineNumber |
      | 1111111111     |


  @DIGIX-T1841 @Login7Now
  Scenario Outline: DIGIX-T1841_[US][Login] Validate Email Otp Screen with SendNewCode link using Create New Account [Validation]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then the user enters mobile OTP "<mobileNumber>"
    And the user enters incorrect email OTP "123456"
    Then user taps on send new code from email OTP page
    And user kills app
    Then user launches sevenNow app
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user with unique email "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode |
      | 5550001612   | 1612@testmail.com | Allena    | Grady    | US      | 30297   |


  @DIGIX-T1857 @MAX-T1701 @Login7Now @Login7Eleven
  Scenario Outline: MAX-T1701_VOC-Brand new ph #,Existing email verified,Access to email entered, Wallet exists
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and clicks on Continue button
    And the user enters mobile OTP "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters the email OTP for "<mobileNumber>"
    And user verifies email already in use message is displayed
    Then user verifies contact support button is visible
    And user verifies sign in with existing number button is visible
    And user verifies cancel button is visible in VOC dialog

    Examples:
      | mobileNumber | email             |
      | 6662221115   | auto1135@core.com |

  @DIGIX-T1826 @Login7Now @Login7Eleven
  Scenario Outline:DIGIX-T1826-[Validation] Existing User - No Access to Old Phone Edge Case
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<newMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "39216"
    And the user clicks on User profile
    And user logs out from profile screen
    When the user taps on SignInOrRegister
    Then the user login in the app using "<mobileNumber>"
    Then taps on Didn't get a code
    And the user click on Email Code
    And the user enters mobile OTP "<mobileNumber>"
    And the user enters "<newMobileNumber>" and clicks on Continue button in update mobile number screen
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    And the user enters mobile OTP "<newMobileNumber>"
    Then the user taps on dont locate me and No thanks start shopping
    And verify user is on the home page

    Examples:
      | mobileNumber | newMobileNumber | email                      | firstName | lastName | country | zipCode |
      | 5550005340   | 5550005898      | 5550005340@tcstestmail.com | Olen      | Koch     | US      | 30297   |

  @DIGIX-T1734 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1734_Verify that the User is not able to login with a Non-prepaid or Invalid Number.
    Given The app is launched
    And the user taps on SignInOrRegister
    Then user enters a "<mobileNumber>" to Login
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber |
      | 000-123-4567 |

  @DIGIX-T1815 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1815_[US][Registration] Verify that a new user not able to register on the 7N App using [Invalid Phone Number]
    Given The app is launched
    And the user taps on SignInOrRegister
    Then user enters a "<mobileNumber>" to Login
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber |
      | 000-123-4567 |

  @DIGIX-T1893 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1893_[US][Login] Validate Input Fields and Button functionality check from [Enter mobile number screen functionality]
    Given The app is launched
    And the user taps on SignInOrRegister
    Then Enter mobile number screen should be displayed
    Then the user validates "We'll text you a verification code. Message and data rates may apply." text is present on the screen
    Then user enters a "5556782" to Login
    Then user verify continue button is not displayed
    Then user enters a "<mobileNumber>" to Login
    Then the user verify continue button is displayed
    And user enters "55500120000341" more than 10 digit
    Then the user verify continue button is displayed
    And User clicked on navigate back button
    And the user taps on SignInOrRegister
    Then Enter mobile number screen should be displayed
    Then user enters a "000-123-4567" to Login
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber |
      | 5550012000   |

#  @DIGIX-T1568[Extra]
#  Scenario Outline: DIGIX-T1568_CFD Registered User Placing a Convenience pickup order by  adding Single product(s) from Dynamic Category Best Sellers
#    Given The app is launched
#    And user deletes the first name of account using "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app using "<mobileNumber>"
#    And verify user is on what's your name screen
#    And user enter "<firstName>", "<lastName>" and click on continue
#    Then the user handles popup
#    Then user verify "<rewardPoints>" "800 pts" added to the account
#    user deletes the first name of account using
#    Examples:
#      | mobileNumber | firstName | lastName |
#      | 5550004095   | Kim       | Joy      |

  @DIGIX-T1568 @Login7Now @Login7Eleven
  Scenario Outline: DIGIX-T1568_CFD Registered User Placing a Convenience pickup order by  adding Single product(s) from Dynamic Category Best Sellers
    Given The app is launched
    And user deletes the first name of account using "<mobileNumber>"
    And user deletes email id of account using "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then the user enters mobile OTP "<mobileNumber>"
    When user enters correct "<email>"
    Then the user enters the email OTP for "<mobileNumber>"
    And verify user is on what's your name screen
    And user enter "<firstName>", "<lastName>" and click on continue
    Then the user handles popup
    And the user clicks on User profile
#    Then user verify "<rewardPoints>" "800 pts" added to the account

    Examples:
      | mobileNumber | email             | firstName | lastName |
      | 5550007773   | 7773@testmail.com | Kim       | Joy      |

  @MAX-T2187 @Login7Eleven
  Scenario Outline: MAX-T2187_Validate only last name is entered in the what's your name screen
    Given The app is launched
    And the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and clicks on Continue button
    And the user enters mobile OTP "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters the email OTP for "<mobileNumber>"
    And verify user is on what's your name screen
    When user enters only lastname "<lastName>"
    Then validate Continue button should not be displayed

    Examples:
      | mobileNumber | email             | lastName |
      | 5550007773   | 7773@testmail.com | Joy      |

  @MAX-T2192 @Login7Eleven
  Scenario Outline: MAX-T2192_Validate partial zipcode in the country screen
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user with invalid zipcode "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<invalidzipCode>"
    And user verifies Continue button is "not displayed"

    Examples:
      | mobileNumber | email             | firstName | lastName | invalidzipCode |
      | 5550007773   | 7773@testmail.com | Kim       | Joy      | 302            |

  @MAX-T1718 @Login7Eleven
  Scenario Outline: MAX-T1718_Validate blocked email validation in Change your email modal for unverified phone and no email on file

    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and clicks on Continue button
    And the user enters mobile OTP "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters the email OTP for "<mobileNumber>"
    Then user verify that email is already in use and click on change email button
    Then The app should prompt the What's your email ? screen.
    Examples:
      | mobileNumber | email             |
      | 9331111111   | tespos1@gmail.com |


  @MAX-T2188 @Login7Eleven
  Scenario Outline: MAX-T2188_Validate When Only First Name With Invalid Last Name Entered
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and clicks on Continue button
    And the user enters mobile OTP "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters the email OTP for "<mobileNumber>"
    Then verify user is on what's your name screen
    And user provides name inputs "<firstName>" and "<lastName>"
    Then validate Continue button should not be displayed

    Examples:
      | mobileNumber | email                 | firstName | lastName |
      | 3061111122   | core1122@testmail.com | Justin    | 123@#$%& |

  @MAX-T2189 @Login7Eleven
  Scenario Outline: MAX-T2189_Validate When Only First Name With Invalid Last Name Entered
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and clicks on Continue button
    And the user enters mobile OTP "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters the email OTP for "<mobileNumber>"
    Then verify user is on what's your name screen
    And user provides name inputs "<firstName>" and "<lastName>"
    Then validate Continue button should not be displayed

    Examples:
      | mobileNumber | email                 | firstName | lastName |
      | 3061111122   | core1122@testmail.com | 123@#$%&  | Meg      |


  @MAX-T2190 @Login7Eleven
  Scenario Outline: MAX-T2190_Validate kill and relaunch of the app in name screen
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and clicks on Continue button
    And the user enters mobile OTP "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters the email OTP for "<mobileNumber>"
    Then verify user is on what's your name screen
    And user provides name inputs "<firstName>" and "<lastName>"
    Then the user verify continue button is displayed
    Then user kills app
    Then user relaunch app alone
    Then user verifies landing page displayed

    Examples:
      | mobileNumber | email           | firstName | lastName |
      | 9997771235   | test5@bcore.com | samyu    | testing |


  @MAX-T2186 @Login7Eleven
  Scenario Outline: MAX-T2186_Validate only first name is entered in the what's your name screen
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and clicks on Continue button
    And the user enters mobile OTP "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters the email OTP for "<mobileNumber>"
    Then verify user is on what's your name screen
    When user enters only firstname "<firstName>"
    Then validate Continue button should not be displayed

    Examples:
      | mobileNumber | email             | firstName |
      | 9997771234   | test4@bcore.com   | sam      |
