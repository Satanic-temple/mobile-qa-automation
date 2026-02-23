@GatekeeperSuiteSpeedway

Feature: Gatekeeper Suite for Speedway

  ##Login
  @DIGIX-T2455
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
      | mobileNumber | email                | firstName | lastName | rewardPoints |
      | 5550001975   | 1975@tcstestmail.com | Harley    | Mosciski | 1500 points  |

  @DIGIX-T2465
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
    And user verify reward points to be awarded
    Then user close reward points popup
    Then user verify "<rewardPoints>" "1,500 pts" added to the account
    Then verify user is on the home page

    Examples:
      | mobileNumber | email                | firstName | lastName | country | rewardPoints |
      | 5550001955   | 1955@tcstestmail.com | Adele     | Mosciski | US      | 1500 points  |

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

