@SpeedwayHelpCenter
Feature:SpeedwayHelpCenter

  @DIGIX-T3339
  Scenario Outline: DIGIX-T3339_[Speedway] [Help Center] [ZEN-T3776] - Verify whether user is able to see FAQ's sections on Help Center landing screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    And the user taps on User profile
    And user click on "Help Center"
    And the user waits for "30" seconds
    And the user validates "FAQ Articles" text is present on the screen
    And the user validates "General" text is present on the screen
    And the user validates "Fuel" text is present on the screen
    And the user validates "Speedy Rewards®" text is present on the screen
    And user scroll to "Instant Wins"
    And the user validates "Mobile Apps" text is present on the screen
    And the user validates "Speedy Cash Gift Cards" text is present on the screen
    And the user validates "Speedy Rewards® Mastercard®" text is present on the screen
    And the user validates "Speedy Rewards® Alternate ID" text is present on the screen
    And the user validates "Two-Factor Authentification" text is present on the screen
    And the user validates "Instant Wins" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550003363   |

  @DIGIX-T3342
  Scenario Outline: DIGIX-T3342_[Speedway] [Help Center] [ZEN-T3784] - Verify whether user is navigated to Contact us screen when we click on contact Support option present in Speedy Rewards section
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    And the user taps on User profile
    And user click on "Help Center"
    And the user waits for "30" seconds
    And the user validates "FAQ Articles" text is present on the screen
    And user scroll to "Speedy Rewards®"
    And the user validates "Speedy Rewards®" text is present on the screen
    And user click on "Speedy Rewards®"
    And the user validates "Speedy Rewards®" text is present on the screen
    And user scroll to "Need help with something else"
    And the user validates "Need help with something else" text is present on the screen
    And the user validates "Contact Support" text is present on the screen
    And user click on element "Contact Support"

    Examples:
      | mobileNumber |
      | 5550003366   |

  @DIGIX-T3343
  Scenario Outline: DIGIX-T3343_[Speedway] [Help Center] [ZEN-T3809] - Verify whether user is navigated to contact support screen by selecting any FAQ article from    Instant Wins section and clicking on question mark symbol
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    And the user taps on User profile
    And user click on "Help Center"
    And the user waits for "30" seconds
    And the user validates "FAQ Articles" text is present on the screen
    And user scroll to "Instant Wins"
    And the user validates "Instant Wins" text is present on the screen
    And user click on "Instant Wins"
    And the user validates "Instant Wins" text is present on the screen
    And the user validates "Need help with something else" text is present on the screen
    And the user validates "Contact Support" text is present on the screen
    And user click on element "Contact Support"

    Examples:
      | mobileNumber |
      | 5550003367   |

  @DIGIX-T3337
  Scenario Outline: DIGIX-T3337_[Speedway] [Help Center] [ZEN-T3774] - Verify whether user is seeing Help center option in Account section
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And the user validates "Help Center" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550003361   |

  @DIGIX-T3340
  Scenario Outline: DIGIX-T3340_[Speedway] [Help Center] [ZEN-T3779] - Verify whether user is navigated to Contact us screen when we click on contact Support option present in General section
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And user click on element "Help Center"
    And the user waits for "30" seconds
    And user click on element "General"
    And user click on element "Contact Support"
    And user verify text "Contact Support" is not displayed

    Examples:
      | mobileNumber |
      | 5550003364   |

  @DIGIX-T3338
  Scenario Outline: DIGIX-T3338_[Speedway] [Help Center] [ZEN-T3775] - Verify whether user is able to go to Help Center screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And user verify text "Help Center" is displayed.
    And user click on element "Help Center"
    And the user waits for "30" seconds
    And user verify text "Help Center" is displayed.

    Examples:
      |mobileNumber|
      | 5550003362 |

  @DIGIX-T3341
  Scenario Outline: DIGIX-T3341_[Speedway] [Help Center] [ZEN-T3780] - Verify whether user is able to search for any article from search option present on Helpcenter screen or not
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And user verify text "Help Center" is displayed.
    And user click on element "Help Center"
    And the user waits for "30" seconds
    And user verify text "Help Center" is displayed.
    And user clicks on search and types "speed"
    And user should see articles related to "speed"

    Examples:
      | mobileNumber |
      | 5550003365   |