@FuelFinserv
Feature: Low Wallet banner fuel

  @DIGIX-T4265
  Scenario Outline: DIGIX-T4265_Verify low wallet banner when user selects Full Tank.
    Given The app is launched
    And the user waits for "20" seconds
    When user turn "ON" device location for fuel
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button for fuel
    Then select option "Allow while using app" for location popup
    Then the user app login stage account "<mobileNumber>"
    Then the user get store limit from v5 app config response
    Then the user set location "<latitude>" and "<longitude>"
    Then the user clicks on fuel icon
    And the user waits for "10" seconds
    And the user get the current "<latitude>" and "<longitude>" in store and the closest store id from the user service api response
    And the user get the feed response
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And the system ensures the "Wallet" balance is "19.98" for "<mobileNumber>"
    And user choose on "PayForFuel" button
    And user select pump number "1" based on list fuel pumps return from stores api
    And user choose amount "Full" and clicks on continue button
    And the user waits for "30" seconds
    And the user verifies low wallet yellow banner
      | message                                                                           |
      | Wallet Balance Low. Fueling will stop once your balance is depleted.  Load Wallet |

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550005784   | 27.925954 | -82.452757 |