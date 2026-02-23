@SpeedwayPreferences

Feature: SpeedwayPreferences

  @DIGIX-T3088
  Scenario Outline: DIGIX-T3088_[Speedway (Mega Menu)][Preferences]- OptOutMarketing SMS Notifications
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    When the user clicks on Preferences
    And user taps on notifications sub menu
    Then verify user navigates to notifications screen
    And verify when user taps on SMS toggle button to "ON"
    And verify when user taps on SMS toggle button to "OFF"

    Examples:
      | mobileNumber |
      | 5550003680   |

  @DIGIX-T3087
  Scenario Outline: DIGIX-T3087_[Speedway (Mega Menu)][Preferences]-OPTIN Marketing SMS Notifications
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    When the user clicks on Preferences
    And user taps on notifications sub menu
    Then verify user navigates to notifications screen
    And verify when user taps on SMS toggle button to "ON"

#     Additional step to disable the toggle for next run
    And verify when user taps on SMS toggle button to "OFF"

    Examples:
      | mobileNumber |
      | 5550003681   |

  @DIGIX-T3083
  Scenario Outline: DIGIX-T3083_[Speedway (Mega Menu)][Preferences] -Passcode Flow From Lock Screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    When the user clicks on Preferences
    And user taps on security sub menu
    Then verify user navigates to security screen
    And verify enable passcode toggle is turned off by default
    And verify when user taps on enable passcode toggle button to "ON" using "<passcode>"
    And verify when user taps on enable passcode toggle button to "OFF" using "<passcode>"

    Examples:
      | mobileNumber | passcode |
      | 5550003682   | 1000     |

  @DIGIX-T3089
  Scenario Outline: DIGIX-T3089_[Speedway (Mega Menu)][Preferences]-Passcode flow - After user signed out and login again - Passcode should be disabled
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    When the user clicks on Preferences
    And user taps on security sub menu
    Then verify user navigates to security screen
    And verify enable passcode toggle is turned off by default
    And verify when user taps on enable passcode toggle button to "ON" using "<passcode>"
    When user click on back button in security screen
    And user click on back button in preferences page
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    When the user clicks on Preferences
    And user taps on security sub menu
    Then verify user navigates to security screen
    And verify enable passcode toggle is turned off by default

    Examples:
      | mobileNumber | passcode |
      | 5550003683   | 1000     |


  @DIGIX-T3085
  Scenario Outline: DIGIX-T3085_[Speedway (Mega Menu)][Preferences] -Preferences - OptIn & OptOut Marketing Email Notifications
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    When the user clicks on Preferences
    And user taps on notifications sub menu
    Then verify user navigates to notifications screen
    And validate notifications screen for "Speedway"
    And verify when user taps on Email toggle button to "ON"
    And verify when user taps on Email toggle button to "OFF"

    Examples:
      | mobileNumber |
      | 5550003684   |

# For below test case @DIGIX-T3082, the mentioned location settings needs to be followed
# **************************************************************************************
#  Store address can be any valid Speedway store address in which 'Pay for Fuel' option is exist
#  To get search results in the store location page, mock location with geo coordinates as '28.5450, -81.2856' and timezone as 'America/Chicago'

#   Use below lines in Drivers.java file-> createBSIOSDriver function (Seems android works without mocking location)
#  --------------------------------------
#  options.setCapability("browserstack.timezone", "Chicago");
#  options.setCapability("browserstack.gpsLocation", "28.5450, -81.2856");

#   Use below lines in browserstack.yml file
#  --------------------------------------
#  bstack:options:
#  timezone: "America/Chicago"

  @DIGIX-T3082
  Scenario Outline: DIGIX-T3082_[Speedway (Mega Menu)][Preferences] - Security- Passcode Flow from Preferences Center
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    When the user clicks on Preferences
    And user taps on security sub menu
    Then verify user navigates to security screen
    And verify enable passcode toggle is turned off by default
    And verify when user taps on enable passcode toggle button to "ON" using "<passcode>"
    And verify when user taps on change passcode using "<passcode>" "<newPasscode>"
    Then verify user navigates to security screen
    When user click on back button in security screen
    And user click on back button in preferences page
    And user close user profile for speedway
    And verify store locator page for "<storeAddress>" after passcode reset
    And verify user is on homepage before keeping the app in background
    And verify app asks to enter "<newPasscode>" when app kept in the background and bringing back again
    And verify user is on homepage after bringing back the app to foreground

    Examples:
      | mobileNumber | passcode | newPasscode | storeAddress  |
      | 5550003685   | 1000     | 2000        | 5981 Turkey Lake Rd, Orlando, FL 32819, USA |
