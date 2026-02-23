@SmokeSuiteSpeedway

Feature: Smoke Suite for Speedway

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
    Then user verify reward points "1,500 pts" added to the account
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to account details
    And validates account details field values of speedway are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>"

    Examples:
      | mobileNumber | email                | firstName | lastName |
      | 5550001975   | 1975@tcstestmail.com | Harley    | Mosciski |