@SpeedWayLegal
Feature: Legal SpeedWay Functionality

#  SpeedWay Legal

  @DIGIX-T3421
  Scenario Outline: DIGIX-T3421_Verify all the options are listed under Legal Mega menu as Guest User
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    And user is navigated to user profile screen
    Then the user taps on legal
    And the user validate all the options are displayed under legal page
    Then the user click back button
    And the user validate the profile page

    Examples:
      |  |
      |  |

  @DIGIX-T3420
  Scenario Outline: DIGIX-T3420_Verify all the options are listed under Legal Mega menu
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then user close the location access popup
    And verify user is on the home page
    Then the user clicks on User profile
    Then the user taps on legal
    And the user validate all the five options are displayed under legal page
    Then the user click back button
#    And the user validate the profile page

    Examples:
      | mobileNumber |
      | 5550002016   |

#  gopal

  @DIGIX-T3422
  Scenario Outline: DIGIX-T3422_Verify the landing web pages for all the legal options - Guest user
    Given The app is launched
    Then the user waits for "2" seconds
    Then user close the location access popup
    Then the user taps on ContinueAsGuest
    Then the user clicks on User profile
    Then the user taps on legal
    Then the user validate all the options are displayed under legal page
    Then the user click on Terms and Conditions
    And the user validate the Terms And Conditions for speedway guest user
    Then the user click back button
    And the user click on Privacy Policy Tab
    And the user validate the Privacy Policy for guest user
    Then the user click back button
    And the user click on do not share info Tab
    And the user validate the do not share info Page for guest user
    And user click on submit button by selecting a state for guest user
    And user validate popup message on do not share info page
    Then the user click back button
    Then the user click back button
    And verify user is on Mega menu screen
    Examples:
      |  |
      |  |

  @DIGIX-T3423
  Scenario Outline: DIGIX-T3423_Verify the landing web pages for all the legal options - US user.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    Then the user clicks on User profile
    Then the user taps on legal
    Then the user click on Terms and Conditions
    And the user validate the Terms And Conditions Web Page for US user
    Then the user click back button
    And the user click on Privacy Policy Tab
    And the user validate the Privacy Policy Web Page for US user
    Then the user click back button
    And the user click on California Consumer Privacy Tab
    And the user validate California Consumer Privacy Page
    Then the user click back button
    And the user click on Cleaning Product Act Menu Item Tab
    And the user validate the Cleaning Product Act Menu Item Page
    Then the user click back button
    And the user click on do not share info Tab
    Then user verifies do not sell page after selecting state

    Examples:
      | mobileNumber |
      | 5550002019   |

