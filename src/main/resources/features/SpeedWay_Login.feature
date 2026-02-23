@LoginSpeedWay
Feature: Login SpeedWay Functionality

  @DIGIX-T2456
  Scenario Outline: DIGIX-T2456_[US][Registration]Verify that a new user not able to register on the Speedway App using[Invalid Phone Number]
    Given The app is launched
    And the user taps on SignInOrRegister
    Then user enters a "<mobileNumber>" to Login
    Then user verify continue button is not displayed

    Examples:
      | mobileNumber |
      | 000-123-4567 |

  @DIGIX-T2468
  Scenario Outline: DIGIX-T2468_Validate that the User is shown an[Error Message for Incorrect Mobile & Email OTP's]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    And the user enter wrong mobile otp for "<mobileNumber>"
    Then verify error message for "<mobileNumber>"
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    And the user enters an incorrect email OTP and tap on Continue
    Then verify error message for wrong email OTP for "<email>"
    Examples:
      | mobileNumber | email                |
      | 5550001962   | 1962@tcstestmail.com |

  @DIGIX-T2466
  Scenario Outline: DIGIX-T2466_[US][Registration]Validate that registration is successful with [claiming the new phone number for Phone number is already registered]
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    And the user enter wrong mobile otp for "<mobileNumber>"
    Then verify error message for "<mobileNumber>"
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    And the user taps on Do not locate me
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values of speedway are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>"

    Examples:
      | mobileNumber | email                | firstName | lastName | country |
      | 5550001956   | 1956@tcstestmail.com | Adriene   | Renner   | US      |

  @DIGIX-T2465Actual
  # 1500 reward points are written only for Android
  # (As per defect DIGIX-1041 those steps are not visible in iOS - for iOS automation is not feasible )
  Scenario Outline: DIGIX-T2465_[US][Registration] Validate that registration is successful for [CFD Pre-Enrolled User with Rewards Points]
    Given The app is launched
    And user deletes the first name of speedway account using "<mobileNumber>"
    And user deletes email id of speedway account using "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    When user enters correct "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user enter "<firstName>", "<lastName>" and click on continue
    And the user taps on Do not locate me
    Then user verify "<rewardPoints>" "1,500 pts" added to the account
    Then verify user is on the home page

      Examples:
        | mobileNumber | email                | firstName | lastName | country | rewardPoints |
        | 5550001955   | 1955@tcstestmail.com | Adele     | Mosciski | US      | 1500 points  |

#  @DIGIX-T2465[Extra]
#  Scenario Outline: DIGIX-T2465_[US][Registration] Validate that registration is successful for [CFD Pre-Enrolled User with Rewards Points]
#    Given The app is launched
#    And user deletes the first name of speedway account using "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app using "<mobileNumber>" for speed way
#    And verify user is on what's your name screen
#    And user enter "<firstName>", "<lastName>" and click on continue
#    And the user taps on Do not locate me
#    Then user verify "<rewardPoints>" "1,500 pts" added to the account
#    Then verify user is on the home page
#
#    Examples:
#      | mobileNumber | firstName | lastName | rewardPoints |
#      | 5550002015   | Adele     | Mosciski | 1500 points  |

  @DIGIX-T2473
  Scenario Outline: DIGIX-T2473_[US][Registration] Registration flow after using the app as a guest from [Mega menu >Account Details]
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    And user go to account details section
    Then the user taps on SignInOrRegister from guest user
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values of speedway are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>"

    Examples:
      | mobileNumber | email                | firstName | lastName | country |
      | 5550001965   | 1965@tcstestmail.com | Zetta     | Lind     | US      |

  @DIGIX-T2469
  Scenario Outline: DIGIX-T2469_[US][Registration] Verify that a new user not able to register on the Speedway App using [Blocked Email]
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then enter invalid emailId "<email>" and Click On continue
    Then taps on Didn't get a code
    Then User should be able to get a popup option saying Email the Code
    And Never received OTP message  in the email

    Examples:
      | mobileNumber | email                     |
      | 5550001964   | 6346557523@mailinator.com |

  @DIGIX-T2471
  Scenario Outline: DIGIX-T2471_[US][Registration] Verify the registration flow with a blocked email [ensuring that sign-in is possible only after providing a new valid email]
    Given The app is launched
    Then user verify the welcome screen of speedway app
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user validates "What’s your email?" text is present on the screen
    Then enter invalid emailId "<blockedEmail>" and Click On continue
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user verify that "<blockedEmail>" is already in use and click on change mail
    When user enters correct "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    And verify user is on what's your name screen

    Examples:
      | mobileNumber | email                | blockedEmail              |
      | 5550001963   | 1963@tcstestmail.com | 9846867482@mailinator.com |

  @DIGIX-T2470 @loginspeedrerun
  Scenario Outline: DIGIX-T2470_[US][Login] Validate that the user is able to update New Phone Number Using Email OTP for Existing User with [No Access to Old Number]
    Given The app is launched
    Then user verify the welcome screen of speedway app
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user deletes the existing account for speedway with "<newMobileNumber>"
    When the user taps on SignInOrRegister
    Then user register the new user for speed way login "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>"
    Then user close reward points popup
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then taps on Didn't get a code
    And the user click on Email Code
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user validate update mobile number screen
    Then user enters "<newMobileNumber>" into update mobile number screen
    Then the user enters mobile otp for speedway using update "<mobileNumber>"
    Then the user enters mobile otp for speedway using "<newMobileNumber>"
    And the user taps on Do not locate me
    And verify user is on the home page

    Examples:
      | mobileNumber | email                | newMobileNumber | firstName | lastName | country |
      | 5550003083   | 2026@tcstestmail.com | 5550001966      | Harley    | Borer    | US      |

  @DIGIX-T2455Actual
  # 1500 reward points are written only for Android
  # (As per defect DIGIX-1041 those steps are not visible in iOS - for iOS automation is not feasible )
  Scenario Outline: DIGIX-T2455_[US][Registration]Verify that a new user can register on the Speedway App using[New Valid Phone Number]
    Given The app is launched
    Then user verify the welcome screen of speedway app
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    When user enters correct "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user enter "<firstName>", "<lastName>" and click on continue
    And user enters the passcode
    And the user taps on Do not locate me
    And user verify reward points to be awarded
    Then user close reward points popup
    Then user verify "<rewardPoints>" "1,500 pts" added to the account
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values of speedway are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | rewardPoints |
      | 5550003538   | 5550003538@tcstestmail.com | Harley    | Mosciski | 1500 points  |

  @DIGIX-T2485
  Scenario Outline: DIGIX-T2485_[US][Login] Sign in after using the app as a guest from [Mega menu >Account Details]
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    And user go to account details section
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    Then verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001967   |

  @DIGIX-T2483
  Scenario Outline: DIGIX-T2483_[US][Login] Sign in after using the app as a guest from [Mega menu >Payment Methods]
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    Then the user taps on User profile
    Then click on Payment Methods
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001959   |

  @DIGIX-T2482
  Scenario Outline: DIGIX-T2482_[US][Login] [US][Login] Sign in after using the app as a guest from [Mega menu > Transaction history]
    Given The app is launched
    Then user close the location access popup
    Then the user taps on ContinueAsGuest
    When the user clicks on User profile
    When the user clicks on transaction History
    Then Consumer app will ask user to sign in
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001960   |

  @DIGIX-T2481
  Scenario Outline: DIGIX-T2481_[US][Login]Sign in after using the app as a guest from [Fuel banner in home page]
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    Then verify user is on the home page
    Then User clicks on "Fuel" banner
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001961   |

  @DIGIX-T2479
  Scenario Outline: DIGIX-T2479_[US][Login] Validate that email OTP prompt is shown for [New device > Sign in]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And user close the location access popup
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001980   |

  @DIGIX-T2516
  Scenario Outline: DIGIX-T2516_[US][Login]Verify that the user is able to request a [resend of the OTP via Didn't Get a Code > Text Code]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then verify user is on OTP page
    And the user taps on Didn't Get a code
    Then verify the popup saying Text Code or Call with Code fields
    Then the user taps on Text Code
    Then verify the text "Request Again in 29 secs"
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    Then user close the location access popup
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001981   |

  @DIGIX-T2517
  Scenario Outline: DIGIX-T2517_[US][Login]Verify that the user is able to request a[resend of the OTP via Didn't Get a Code > Email Code]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then taps on Didn't get a code
    Then Click on Email new code
    Then the user enters email otp for speedway using "<mobileNumber>"
    Then user close the location access popup
    And verify user is on the home page
    Examples:
      | mobileNumber |
      | 5550001968   |

  @DIGIX-T2558
  Scenario Outline: DIGIX-T2558_[US][Login]Verify that the user is able to request a[resend of the OTP via Didn't Get a Code > Call with Code]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then verify user is on OTP page
    And the user taps on Didn't Get a code
    Then verify the popup saying Text Code or Call with Code fields
    Then the user taps on call with Code
    Then verify the text "Request Again in 29 secs"
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    Then user close the location access popup
    And verify user is on the home page

    Examples:
      | mobileNumber |
      | 5550001973   |

  @DIGIX-T2586
  Scenario Outline: DIGIX-T2586_[US][Login]Validate the 'Verify Account' screen when the[user enters an invalid mobile number OTP]
    Given The app is launched
    And the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    And the user enter wrong mobile otp for "<mobileNumber>"
    And user kills app for Speedway
    Then user relaunch app for Speedway
    Then user verify the welcome screen of speedway app

    Examples:
      | mobileNumber |
      | 5550001982   |

  @DIGIX-T2487
  Scenario Outline: DIGIX-T2487_[US][Login]Validate that the user is able to receive a new email OTP via [Send new code > Email new code]
    Given The app is launched
    And the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then User enter wrong OTP
    Then verify error message in OTP Screen
    And Tap on send new code link
    And the user click on Email Code
    Then App should navigate to email OTP code screen

    Examples:
      | mobileNumber |
      | 5550001982   |

  @DIGIX-T2587
  Scenario Outline:DIGIX-2587_[US][Login]Validate the Email Code Flow when the[user enter Invalid Mobile OTP from Verify Account screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    And the user enter wrong mobile otp for "<mobileNumber>"
    And Tap on send new code link
    Then the user validates "Verify with email, then change the number associated with your account" text is present on the screen
    And the user click on Email Code
    And the user waits for "2" seconds
    Then the user validates "Verify Account" text is present on the screen
    Then the user validates "Enter the one time code we sent to" text is present on the screen
    Then the user validates "1***6@tcstestmail.com" text is present on the screen
    And user kills app for Speedway
    Then user relaunch app for Speedway
    Then user verify the welcome screen of speedway app

    Examples:
      | mobileNumber |
      | 5550001986   |

  @DIGIX-T2489
  Scenario Outline: DIGIX-T2489_[US][Login] Validate that the user is able to receive a new email OTP via [Send new code > Kill and re-launch the app]
    Given The app is launched
    And the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    And the user enters incorrect email OTP "123456"
    Then user taps on send new code from email OTP page
    And verify user is on send new code option page
    And user kills app for Speedway
    Then user relaunch app for Speedway
    And verify sign in or register button is visible

    Examples:
      | mobileNumber |
      | 5550001971   |

  @DIGIX-T2559
  Scenario Outline: DIGIX-T2559_[US][Login]Verify that the user's account is locked[after multiple failed OTP attempts]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    When the user enters an incorrect OTP and tap on Continue "<incorrectOTP>"
    Then user get a popup option saying Login Failed. Contact Support

    Examples:
      | mobileNumber | incorrectOTP |
      | 5550001976   | 123456       |

  @DIGIX-T2486
  Scenario Outline: DIGIX-T2486_[US][Login] Validate the Email OTP screen behavior when the user entered  [Invalid Email OTP]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    And the user enters an incorrect email OTP and tap on Continue
    Then verify error message for wrong email OTP for "<email>"
    And the user click on back button
    And user should be landed on the welcome screen

    Examples:
      | mobileNumber | email                |
      | 5550001977   | 1977@tcstestmail.com |

  @DIGIX-T2491
  Scenario Outline: DIGIX-T2491_[US][Login] Validate the Verify Email  screen when the [user enters invalid email OTP while sign In on New Device]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    And the user enters an incorrect email OTP and tap on Continue
    Then verify error message for wrong email OTP for "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    Then user close the location access popup
    And verify user is on the home page

    Examples:
      | mobileNumber | email                |
      | 5550001978   | 1978@tcstestmail.com |

  @DIGIX-T2492
  Scenario Outline: DIGIX-T2492_[US][Login] Validate that email OTP prompt is not shown for [Previously used device > Sign in again]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    And verify user is on new device detected screen
    And the user enters an incorrect email OTP and tap on Continue
    Then verify error message for wrong email OTP for "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user close the location access popup
    And verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user verify text "New device detected" is not displayed
    And verify user is on the home page
    And user is navigated to user profile screen
    And user logs out from profile screen

    Examples:
      | mobileNumber | email                |
      | 5550001979   | 1979@tcstestmail.com |

  @DIGIX-T2490 @loginspeedrerun
  Scenario Outline: DIGIX-T2490_[US][Login]Validate  the 'Continue' button is not displayed when the [user enters a partial OTP on Email OTP screen]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    And verify user is on new device detected screen
    Then verify user email address screen
    And user enter partial OTP
    And user verifies Continue button is "not displayed"

    Examples:
      | mobileNumber |
      | 5550001984   |

  @MAX-T7677 @LoginSpeedWay
  Scenario Outline: MAX-T7677_[Speedway] Validate blocked email validation in Change your email modal for unverified phone and no email on file
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user validates "What's your email?" text is present on the screen
    Then enter invalid emailId "<blockedEmail>" and Click On continue
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user verify that email is already in use and click on change email button in speedway
    Then the user validates "What's your email?" text is present on the screen

    Examples:
      | mobileNumber |  | blockedEmail     |
      | 8331111135   |  | meg1113@test.com |

      #  @DIGIX-T5001 #Not available in zephyr
  #  Scenario Outline: DIGIX-T5001_[US][Login]Validate the email preferences for news and promotions
  #    Given The app is launched
  #    And the user deletes the existing account for speedway with "<mobileNumber>"
  #    When the user taps on SignInOrRegister
  #    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
  #    Then the user enters mobile otp for speedway using "<mobileNumber>"
  #    Then the user validates "s your email?" text is present on the screen
  ##    Then the user validates "I would like to receive news and promotions by email from Speedway" text is present on the screen
  #    And user "uncheck" the checkbox to receive news and promotions by email
  #    When user enters correct "<email>"
  #    Then the user enters email otp for speedway using "<mobileNumber>"
  #    And verify user is on what's your name screen
  #    And user enter "<firstName>", "<lastName>" and click on continue
  #    And user enters the passcode
  #    And the user taps on Do not locate me
  ###    And user verify reward points to be awarded
  ###    Then user close reward points popup
  #    Then verify user is on the home page
  #    And user is navigated to user profile screen
  #    And user is checking the email notifications set to "off" in In-App Notifications of Preferences page
  #
  #    Examples:
  #      | mobileNumber | email                | firstName | lastName | country |
  #      | 5550001985   | 1985@tcstestmail.com | Adele     | Durgan   | US      |
  @MAX-T7671 @LoginSpeedWay
  Scenario Outline: MAX-T7671_Validate only last name is entered in the what's your name screen
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    And the user enters mobile otp for speedway using "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters email otp for speedway using "<mobileNumber>"
    And verify user is on what's your name screen
    When user enters only lastname "<lastName>"
    Then validate Continue button should not be displayed

    Examples:
      | mobileNumber | email                | lastName |
      | 5550001962   | 1962@tcstestmail.com | Durgan   |



  @MAX-T7768 @LoginSpeedWay
  Scenario Outline: MAX-T7768_Validate When Only First Name With Invalid Last Name Entered
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    When user enters correct "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user provides name inputs "<firstName>" and "<lastName>"
    Then the user verify continue button is not displayed
    Examples:
      | mobileNumber | email             | firstName | lastName |
      | 6662221114   | auto1114@core.com | Justin    | 123@#$%& |


  @MAX-T7777 @LoginSpeedWay
  Scenario Outline: MAX-T7777_Validate When Only Last Name With Invalid First Name Entered
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    When user enters correct "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user provides name inputs "<firstName>" and "<lastName>"
    Then the user verify continue button is not displayed
    Examples:
      | mobileNumber | email             | firstName | lastName |
      | 6662221114   | auto1114@core.com | @123#$%&  | Justin   |

  @MAX-T2869 @LoginSpeedWay
  Scenario Outline: MAX-T2869_Validate kill and relaunch of the app in name screen
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    When user enters correct "<email>"
    Then the user enters email otp for speedway using "<mobileNumber>"
    And user provides name inputs "<firstName>" and "<lastName>"
    Then the user verify continue button is displayed
    And user kills app for Speedway
    Then user relaunch Speedway app alone
    Then user verifies welcome screen is displayed
    Examples:
      | mobileNumber | email             | firstName | lastName |
      | 9997771235   | test5@bcore.com | sam    | test |



  @MAX-T7784 @LoginSpeedWay
  Scenario Outline: @MAX-T7784_Validate only first name is entered in the what's your name screen
    Given The app is launched
    And the user deletes the existing account for speedway with "<mobileNumber>"
    And the user taps on SignInOrRegister
    And the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    And the user enters mobile otp for speedway using "<mobileNumber>"
    And user enters correct "<email>"
    And the user enters email otp for speedway using "<mobileNumber>"
    And verify user is on what's your name screen
    When user enters only firstname "<firstName>"
    Then validate Continue button should not be displayed

    Examples:
      | mobileNumber | email                | firstName |
      | 9997771234   | test4@bcore.com | Samyuktha   |