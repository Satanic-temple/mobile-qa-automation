#  For MegaMenu Accounts use the tag as @accountsMegaMenu
@accountsMegaMenu
Feature:  MegaMenuAccountDetails

  @DIGIX-T2911 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T2911_[7N][7E][Account Details] - User is able to update First Name, Last Name Under Account Details
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "38463"
    And the user clicks on User profile
    And user logs out from profile screen
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then the user clicks on User profile
    And user clicks on account details
    Then user click on Name tab on account details page
    And user enter "John", "Brian" on account details page  and click on save
    Then the user click back button

    Examples:
      | mobileNumber | email                   | firstName | lastName | zipCode | country |
      | 5550004474   | 5550004474@testmail.com | Renata    | Metz     | 75035   | US      |

  @DIGIX-T2912 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T2912_[7N][7E][Account Details]-Verify User is able to update Mobile Number Under Account Details
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "38463"
    And the user clicks on User profile
    And user logs out from profile screen
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then the user clicks on User profile
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    And verify sign in or register button is visible
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<changeExistingMobileNumber>"
    And verify user is on the home page

    Examples:
      | mobileNumber | email                   | firstName | lastName | zipCode | country | changeExistingMobileNumber | deliveryAddress          |
      | 5550004475   | 5550004475@testmail.com | Renata    | Metz     | 75035   | US      | 5550004476                 | 3200 hackberry rd,irving |

  @DIGIX-T2913 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T2913_[7N][7E]Account Details]-Verify User is able to update email id Under Account Details
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "38463"
    Then the user clicks on User profile
    And user clicks on account details
    Then user click on Email on account details page
    And user enters new email id on account details page
    And user enters email OTP in update existing email OTP field using "<mobileNumber>"
    And the user waits for "2" seconds

    Examples:
      | mobileNumber | email                   | firstName | lastName | zipCode | country |
      | 5550004477   | 5550004477@testmail.com | Julian    | Koepp    | 75035   | US      |


  @DIGIX-T3147 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3147_[7N][7E][Account Details] - User enters invalid CA pin code under Account details
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32656"
    Then the user clicks on User profile
    And the user waits for "10" seconds
    And user clicks on account details
    Then the user click on Zip Code
    Then user enters invalid "YHD235" for "Canada"
    And user validate the error message for invalid "YHD235" for "Canada"

    Examples:
      | mobileNumber |
      | 5550001810   |

  @DIGIX-T3148 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3148_[7N][7E][Account Details] - User enters invalid US pin code under Account details
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
    Then the user clicks on User profile
    And user clicks on account details
    Then the user click on Zip Code
    Then user enters invalid "78637" for "US"
    And user validate the error message for invalid "78637" for "US"

    Examples:
      | mobileNumber |
      | 5550004134   |

  @DIGIX-T3211 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3211_[7N][7E][Account Details]-Verify valid error message displays for invalid email
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then the user enters "<email>" emailID
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber | email                     |
      | 5550001680   | 6346557523.mailinator@com |

  @DIGIX-T3212 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3212_[7N][7E][Account Details] - Verify that the user is able to proceed with a blank email id or not.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    Then Successfully Verified the Mobile number and the app should prompt the What's your email ? screen.
    Then the user enters "<email>" emailID
    And user clears the email id field
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber | email             |
      | 5550001679   | 1679@testmail.com |

  @DIGIX-T3213 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
#    For Android after clicking on contact support it will land on mobile number screen.
#    But in iOS it will show contact support phone number and cancel button to proceed further
  Scenario Outline: DIGIX-T3213_[7N][7E][Account Details]-Verify user cannot update phone number if a wallet is active
#    Precondition- Wallet is active for changeExistingMobileNumber
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38463"
    Then the user clicks on User profile
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    And user verifies the popup saying the number is already in use
    Then user clicks on cancel button of contact support screen
    And verify user is landing on entering mobile number screen
    When the user taps on Continue in update mobile number
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user clicks on contact support button
    And user verify contact support phone number and cancel button
    Then user click on call cancel button
    And verify user is landing on entering mobile number screen
    When the user taps on Continue in update mobile number
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user clicks on contact support button
    And user verify contact support phone number and cancel button
    Then user click on contact support phone number
    And verify user is on dail page

    Examples:
      | mobileNumber | changeExistingMobileNumber |
      | 5550001678   | 5550001677                 |

  @DIGIX-T3264 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3264_[7N][7E][Account Details] - Verify the time duration in which the user received the OTP-generated code sent on mobile
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    And the user taps on Didn't Get a code
    Then verify the popup saying Text Code or Call with Code fields
    Then the user taps on Text Code
    Then user check the time running on request again

    Examples:
      | mobileNumber |
      | 5550004133   |

  @DIGIX-T3265 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3265_[7N][7E][Account Details] - Verify the time duration in which the user received the OTP-generated code sent by email
    Given The app is launched
    When the user taps on SignInOrRegister
    Then login using a valid "<mobileNumber>" and Click On continue
    When user enters correct "<email>"
    And the user taps on Didn't Get a code
    Then User should be able to get a popup option saying Email the Code
    Then user check the time running on request again

    Examples:
      | mobileNumber | email                   |
      | 5550004131   | 5550004131@testmail.com |

  @DIGIX-T3466 @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3466_[7E][Account details] - Verify Account Details flow with Existing number and with email associated with it and with NO wallet - claim mobile number flow
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user with unique email "<changeExistingMobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    Then user navigate to order type on homepage and cancel it
    Then the user clicks on User profile
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And verify user is on the home page
    Then the user handles popup
    Then user navigate to order type on homepage and cancel it
    Then the user clicks on User profile
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    And user verifies the number is already in use popup
    And user click on claim mobile number

#  user is logout from application login again with the new number
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<changeExistingMobileNumber>"
    And verify user is on the home page

    Examples:
      | mobileNumber | changeExistingMobileNumber | email                      | firstName | lastName | country | zipCode |
      | 5550004478   | 5550004132                 | 5550004478@tcstestmail.com | Kuldip    | Torman   | US      | 75035   |


  @DIGIX-T3464 @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3464_[7E][Account Details]-Verify Account Details flow with Existing number and with email associated with it and with NO wallet - cancel flow
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "38463"
    Then the user clicks on User profile
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    And user verifies the number is already in use popup
    Then user clicks on cancel button on number is already in use popup
    Examples:
      | mobileNumber | changeExistingMobileNumber |
      | 5550003505   | 5550003506                 |

  @DIGIX-T3534 @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3534_[7E][Account Details] - Verify Account Details flow with Existing number and with No email associated with it
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then the user handles popup
    Then the user clicks on User profile
    And user clicks on account details
    Then user navigate to mobile number page from account details section
    Then the user click back button
    Then verify user is on account details page
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    And user verifies the popup of mobile number linked with another account

    Examples:
      | mobileNumber | changeExistingMobileNumber |
      | 5550003443   | 5550003442                 |

  @DIGIX-T3467 @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3467_[7E][Account details]  - Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Phone Number"
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<invalidMobileNumber>" on search by phone number screen
    Then user verify continue button is not displayed
    Then the user click back button
    Then user select search by phone number from merge accounts and points
    And user enter "<changeExistingMobileNumber>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    And the user waits for "20" seconds
    Then the user click back button
    And user clicks on close button in user profile
    Then user verify "<rewardPoints>" "1,600 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidMobileNumber | zipCode | rewardPoints |
      | 5550004481   | 5550004481@tcstestmail.com | Renata    | Metz     | US      | 5550004482                 | 5550004482@tcstestmail.com | 0001234567          | 75035   | 1600 points  |


  @DIGIX-T3468 @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3468_[7E][Account details] - Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Email"
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<invalidEmailId>" on search by email screen
    Then user verify continue button is not displayed
    Then the user click back button
    Then user select search by email from merge accounts and points
    And user enter "<email1>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    And the user waits for "20" seconds
    Then the user click back button
    And user clicks on close button in user profile
    Then user verify "<rewardPoints>" "1,600 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidEmailId            | rewardPoints | zipCode |
      | 5550004483   | 5550004483@tcstestmail.com | Renata    | Metz     | US      | 5550004484                 | 5550004484@tcstestmail.com | 6346557523.mailinator@com | 1600 points  | 75035   |

  @DIGIX-T3546 @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3546_[7E][Account details] Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Phone Number" Maybe Later" link
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by phone number from merge accounts and points
    And user enter "<changeExistingMobileNumber>" on search by phone number screen
    And the user clicks on continue button
    And user verify didn't get a code option is present on the screen

    And the user enters incorrect OTP "123456" and click on verify
    Then user clicks on send new code option on merge account
    Then user click on try email again or email new code button

    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on may be later
    Then user redirect to account details page or mega menu screen
    And the user waits for "20" seconds
    And user clicks on close button in user profile
    Then user verify "<rewardPoints>" "1,600 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | zipCode | rewardPoints |
      | 5550004485   | 5550004485@tcstestmail.com | Renata    | Metz     | US      | 5550004486                 | 5550004486@tcstestmail.com | 75035   | 1600 points  |


  @DIGIX-T3547 @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3547_[7E][Account details] Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Email" Maybe Later" link
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by email from merge accounts and points
    And user enter "<email1>" on search by email screen
    And the user clicks on continue button
    And user verify didn't get a code option is present on the screen

    And the user enters incorrect OTP "123456" and click on verify
    Then user clicks on send new code option on merge account
    Then user click on try email again or email new code button

    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on may be later
    Then user redirect to account details page or mega menu screen
    And the user waits for "20" seconds
    And user clicks on close button in user profile
    Then user verify "<rewardPoints>" "1,600 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | zipCode | rewardPoints |
      | 5550004487   | 5550004487@tcstestmail.com | Renata    | Metz     | US      | 5550004488                 | 5550004488@tcstestmail.com | 75035   | 1600 points  |

  @DIGIX-T3346 @7NowAccountsMegaMenu @7ElevenAccountsMegaMenu
  Scenario Outline: DIGIX-T3346_[7E][7N][Account Details]-Verify Country and Zip Code Update
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "32107"
    And the user waits for "10" seconds
    And user go to account details section
    Then the user click on Zip Code
    Then the user enter new Zip Code  "US", "75035"
    And the user validate the Terms and Policy Pop up is displayed
    And the user click the checkbox on popup
    And user clicks on account details for 7Now IOS
    Then user verifies the zip Code is updated
    Then user select the delivery address "41940"

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | deliveryAddress           |
      | 5550004529   | 5550004529@tcstestmail.com | Tester    | User     | T6V1l7  | Canada  | 1260 Middleton Way Vernon |