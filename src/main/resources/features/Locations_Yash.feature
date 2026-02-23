# Mandatory to use @location tag to run locationFlow testcases
# Don't change any tag extended to "@DIGIX-TXXXX-Message". Its used to locate testcase scenario before launching the test

@location
Feature: Location

    #automated for all
  @DIGIX-T2494-allowOnce @7N @1  @monday
  Scenario Outline: DIGIX-T2494_Validate User current location is auto detected after Login when Location permissions is Allowed
    Given The app is launched
#    Then the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
#    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
#    And the user clicks on continue button
    Then select "Allow Once" for location popup
#    Then user closes welcome screen
    Then verify user is on the home page
    Then user tap address chevron and selects "delivery" option
    Then user validates delivery address selected automatically

    Examples:
      | mobileNumber   | email              | firstName|lastName   | country|zipCode|
      | 5550004950     |4950@tcstestmail.com| Zita     |Mosciski   | US     |94133  |

  @DIGIX-T2498-allowOnce @7N @monday @2498
  Scenario Outline: DIGIX-T2498_Validate app launch and home page load when location permission is "Allow Once" and existing user
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
    And user kills app
    And user relaunches the same app
    And verify user is on the home page
    And user navigates to order tab
    And user tap address chevron to open order options sheet and click on add address
    And taps on Use My Location Option
#    And user validates Enable Location
    And user verfies whether the current location is entered or not

      Examples:
      | mobileNumber   |
      | 5550001947     |

#automated
#  Possible only Android
  @DIGIX-T2499-allowOnce @monday
  Scenario Outline: DIGIX-T2499_Validate pickup option with location ON
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then verify user is on the home page
    Then user tap address chevron and selects "pickup" option
    Then user validates pickup address with location "Allow Once"

    Examples:
      | mobileNumber   |
      | 5550001938     |

    #7Now Android Defect Present defectID:1330 interface is changed completely
    #7Now IOS and android use my location is clicking on browserstack app automate but not taking me inside the flow
    #7eleven android automated
    #7eleven ios pending
  @DIGIX-T2502-dontallow @7N  @2502
  Scenario Outline: DIGIX-T2502_Validate app launch and home page load when location permission is "Don't Allow" and existing user
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Don't Allow" for location popup
    And verify user is on the home page
    And user navigates to order tab
    And user tap address chevron to open order options sheet and click on add address
    And taps on Use My Location Option
    And user validates Enable Location

    Examples:
      | mobileNumber   |
      | 5550004252     |

    #automated
  @DIGIX-T2503-allowWhileUsingApp @7N @monday
  Scenario Outline: DIGIX-T2503_Validate Home/Browse/Offers/Account page refresh-CountrySwitch - when the location is ON
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    And verify user is on the home page
#    Then user update the delivery address "39216"
    #canada remaining
    Then user change country to "1260 Middleton Way Vernon" "32107"
    And verify user is on the home page
    Then user change country to "15300 Preston Rd Frisco" "39216"

    Examples:
      | mobileNumber   |
      | 5550004253    |
#  Account locked: 5550001937 [@DIGIX-T2503-allowWhileUsingApp]

  #automated for all
  @DIGIX-T3175-allowWhileUsingApp @newtest1  @monday @3175
  Scenario Outline: DIGIX-T3175_Validate pickup option with location ON - Allow while using the app"
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    Then verify user is on the home page
    Then user tap address chevron and selects "pickup" option
    Then user validates pickup address with location "Allow while using app"
#    Then the user logs out from the app

    Examples:
      | mobileNumber   |
      | 5550004250     |

    #automated for all
  @DIGIX-T3176-dontallow   @newtest  @monday @3175
  Scenario Outline: DIGIX-T3176_Validate pickup option with location ON - Don't Allow
    Given The app is launched
    Then the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Don't allow" for location popup
    Then verify user is on the home page
    Then user tap address chevron and selects "pickup" option
    Then user validates pickup address with location "Don't allow"
#    Then the user logs out from the app

    Examples:
      | mobileNumber   |
      | 5550004251     |

