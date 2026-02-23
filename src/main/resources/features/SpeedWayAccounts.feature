@SpeedWayAccountDetails
Feature: Account Details SpeedWay Functionality

  @DIGIX-T3415
  Scenario Outline: DIGIX-T3415_Verify the time duration in which the user received the OTP-generated code sent by email
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    When user enters correct "<email>"
    And the user taps on Didn't Get a code
    Then User should be able to get a popup option saying Email the Code
    Then user check the time running on request again

    Examples:
      | mobileNumber | email                |
      | 5550002020   | 2020@tcstestmail.com |

  @DIGIX-T3418
  Scenario Outline: DIGIX-T3418_verify the time duration in which the user received the OTP-generated code sent on mobile
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    And the user taps on Didn't Get a code
    Then verify the popup saying Text Code or Call with Code fields
    Then the user taps on Text Code
    Then user check the time running on request again

    Examples:
      | mobileNumber |
      | 5550002021   |

  @DIGIX-T3419
  Scenario Outline: DIGIX-T3419_Verify valid error message displays for invalid email
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters "<email>" emailID
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber | email                     |
      | 5550002022   | 6346557523.mailinator@com |


  @DIGIX-T3347
  Scenario Outline: DIGIX-T3347_[Speedway]Log User Out After Updating New Phone Number
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
#    Then select "Don't Allow" for location popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user navigate to mobile number page from account details section
    Then the user click back button
    Then verify user is on account details page
    Then user navigate to mobile number page from account details section
    Then user entered "<invalidMobileNumber>" on change mobile number screen
    Then user verify continue button is not displayed
    Then user entered "<changeExistingMobileNumber>" on change mobile number screen
    And user validate the change mobile number screen
    Then the user click back button
    Then verify user is on account details page
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    And verify sign in or register button is visible
    When the user taps on SignInOrRegister
    Then the user enters "<changeExistingMobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<changeExistingMobileNumber>"
    And the user taps on Do not locate me
    And verify user is on the home page

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | invalidMobileNumber |
      | 5550003538   | 5550003538@tcstestmail.com | Renata    | Metz     | US      | 5550003539                 | 0001234567          |

  @DIGIX-T3512
  Scenario Outline: DIGIX-T3512_[Speedway]Log User Out After Updating New Phone Number when user clicks on don't get a code
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
#    Then select "Don't Allow" for location popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user navigate to mobile number page from account details section
    Then the user click back button
    Then verify user is on account details page
    Then user navigate to mobile number page from account details section
    Then user entered "<invalidMobileNumber>" on change mobile number screen
    Then user verify continue button is not displayed
    Then user entered "<changeExistingMobileNumber>" on change mobile number screen
    And user validate the change mobile number screen
    Then the user click back button
    Then verify user is on account details page
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And verify user is on mobile OTP screen for "<changeExistingMobileNumber>"
    And user clicks on didn't get a code
    Then the user taps on Text Code
    Then the user click back button
    Then the user click back button
    Then verify user is on account details page
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user clicks on didn't get a code
    Then the user taps on Text Code
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    And verify sign in or register button is visible
    When the user taps on SignInOrRegister
    Then the user enters "<changeExistingMobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<changeExistingMobileNumber>"
    And the user taps on Do not locate me
    And verify user is on the home page

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | invalidMobileNumber |
      | 5550003540   | 5550003540@tcstestmail.com | Renata    | Metz     | US      | 5550003541                 | 0001234567          |

  @DIGIX-T3462
  Scenario Outline: DIGIX-T3462_Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Phone Number"
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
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
    Then user enters mobile otp for speedway merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user close user profile
    Then user verify "<rewardPoints>" "3,000 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidMobileNumber |
      | 5550003542   | 5550003542@tcstestmail.com | Renata    | Metz     | US      | 5550003543                 | 5550003543@tcstestmail.com | 0001234567          |


  @DIGIX-T3463
  Scenario Outline: DIGIX-T3463_Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Email"
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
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
    Then user enters mobile otp for speedway merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user close user profile
    Then user verify "<rewardPoints>" "3,000 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidEmailId            | rewardPoints |
      | 5550003544   | 5550003544@tcstestmail.com | Renata    | Metz     | US      | 5550003545                 | 5550003545@tcstestmail.com | 6346557523.mailinator@com | 3000 points  |

  @DIGIX-T3536
  Scenario Outline: DIGIX-T3536_Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Phone Number" Maybe Later" link
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by phone number from merge accounts and points
    And user enter "<changeExistingMobileNumber>" on search by phone number screen
    And the user clicks on continue button

    And user verify didn't get a code option is present on the screen
    And the user enters incorrect OTP "123456" and click on verify
    And user verify the toast message of something went wrong
    And user clicks on didn't get a code
    Then user clicks on try email again button

    Then user enters mobile otp for speedway merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on may be later
    Then user redirect to account details page or mega menu screen
    And user close user profile
    Then user verify "<rewardPoints>" "3,000 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidMobileNumber |
      | 5550003546   | 5550003546@tcstestmail.com | Renata    | Metz     | US      | 5550003547                 | 5550003547@tcstestmail.com | 0001234567          |


  @DIGIX-T3537
  Scenario Outline: DIGIX-T3537_Verify Account Details flow with Existing number and with email associated with it and with NO wallet and merge account Using " Email" Maybe Later" link
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by email from merge accounts and points
    And user enter "<email1>" on search by email screen
    And the user clicks on continue button
    And user verify didn't get a code option is present on the screen

    And the user enters incorrect OTP "123456" and click on verify
    And user verify the toast message of something went wrong
    And user clicks on didn't get a code
    Then user clicks on try email again button

    Then user enters mobile otp for speedway merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on may be later
    Then user redirect to account details page or mega menu screen
    And user close user profile
    Then user verify "<rewardPoints>" "3,000 pts" added to the account

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidEmailId            | rewardPoints |
      | 5550003548   | 5550003548@tcstestmail.com | Renata    | Metz     | US      | 5550003549                 | 5550003549@tcstestmail.com | 6346557523.mailinator@com | 3000 points  |

  @DIGIX-T3535
  Scenario Outline: DIGIX-T3535_[Speedway]- Verify Account Details flow with Existing number and with No email associated with it
    Given The app is launched
    And the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
#    Then select "Don't Allow" for location popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user navigate to mobile number page from account details section
    Then the user click back button
    Then verify user is on account details page
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    And user verifies the popup of mobile number linked with another account

    Examples:
      | mobileNumber | changeExistingMobileNumber |
      | 5550003511   | 5550003512                 |

  @DIGIX-T3413
  Scenario Outline: DIGIX-T3413_Verify that the user is able to proceed with a blank email id or not.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on account details
    Then user click on Email on account details page
    And user clears the email id field
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber |
      | 5550002017  |

  @DIGIX-T3349
  Scenario Outline: DIGIX-T3349_Update Additional Fields in Account Details & Account Details in Name Flow
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values of speedway are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>"
    Then user click on Name tab on account details page
    And user update first Name "John" and verify save button is display
    Then the user click back button
    Then user click on Name tab on account details page
    And user enter "John", "Brian" on account details page and click on save for SpeedWay
    And the user clicks on back button on account details page

    Examples:
      | mobileNumber | email                | firstName | lastName | country |
      | 5550003550   | 5550003550@tcstestmail.com | Laita     | Renner   | US      |


  @DIGIX-T3460
  Scenario Outline: DIGIX-T3460_Verify Account Details flow with Existing number and with email associated with it and with NO wallet - cancel flow
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    Then user verifies the popup saying the number is already in use for speedway
    Then user clicks on cancel button on number is already in use popup
    And verify user is on account details page

    Examples:
      | mobileNumber | changeExistingMobileNumber | email                      | firstName | lastName | country |
      | 5550003551   | 5550002028                 | 5550003551@tcstestmail.com | Laita     | mulcure  | US      |

  @DIGIX-T3461
  Scenario Outline: DIGIX-T3461_Verify Account Details flow with Existing number and with email associated with it and with NO wallet - claim mobile number flow
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<changeExistingMobileNumber>"
    And the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen

    And the user taps on SignInOrRegister
    Then user register the new user for speed way login With Unique EmailID"<changeExistingMobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    And user is navigated to user profile screen
    And user is navigated to account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    Then user verifies the popup saying the number is already in use for speedway
    And user click on claim mobile number
    And the user waits for "3" seconds

#  user is logout from application login again and check the new number is updated or not
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<changeExistingMobileNumber>" for speed way
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values of speedway are equals to "<changeExistingMobileNumber>", "<email>", "<firstName>", "<lastName>"

    Examples:
      | mobileNumber | changeExistingMobileNumber | email                      | firstName | lastName | country | zipCode |
      | 5550003552   | 5550003555                 | 5550003552@tcstestmail.com | Buford    | Kerluke  | US      | 75035   |

  @DIGIX-T3513
  Scenario Outline: DIGIX-T3513_Verify The "Reward Passcode " for speedway app with Invalid passcode
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    And user is navigated to user profile screen
    And user is navigated to account details
    Then user click on Rewards Passcode
    And user enters the Invalid passcode and verify the error messages

    Examples:
      | mobileNumber |
      | 5550002033  |

  @DIGIX-T3514
  Scenario Outline: DIGIX-T3514_Verify The "Reward Passcode " for speedway app with valid passcode
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    And user is navigated to user profile screen
    And user is navigated to account details
    Then user click on Rewards Passcode
    And user enters the valid passcode on Rewards passcode screen
    Then the user enters mobile otp for passcode update in speedway using update "<mobileNumber>"
    And the user validate the profile page

    Examples:
      | mobileNumber |
      | 5550002034   |

  @DIGIX-T3376
  Scenario Outline: DIGIX-T3376_Update Email ID from Account details screen
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to account details
    Then user click on Email on account details page
    And user enters new email id on account details page for speedway
    And user clicks on didn't get a code
    And user verifies the Didn't get a code? Popup
    Then user click on Send new code or try email again
    And the user enters an incorrect email OTP and tap on Continue for Speedway
    And verify user is on Email OTP screen for "<email2>"
    Then user click on Send new code on email screen
    Then user click on Send new code or try email again
    And user enters email OTP for speedway in update existing email OTP field using "<mobileNumber>"
    And verify user is on account details page

    Examples:
      | mobileNumber | email2             | email                      | firstName | lastName | country |
      | 5550003554   | mac2025@tester.com | 5550003554@tcstestmail.com | Jiu       | lind     | US      |