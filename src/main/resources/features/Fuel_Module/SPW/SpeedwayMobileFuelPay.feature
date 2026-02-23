@FuelSpeedWay
Feature: Fuel_SpeedWay

  @MAX-T6417  @FuelGraphQL @E2ESpeedwayFuelTransactionFlowWithCard
  Scenario Outline:MAX-T6417_[SPW]-E2ESpeedWayFuelTransactionFlowWithCard
    Given The app is launched
    And the user waits for "20" seconds
    When user turn "ON" device location for fuel
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way allowing location
    Then verify user is on the home page
    Then the user app login stage account "<mobileNumber>"
    Then the user get store limit from v5 app config response
    Then the user set location "<latitude>" and "<longitude>"
    Then the user clicks on fuel icon
    And the user waits for "10" seconds
    And the user get the current "<latitude>" and "<longitude>" in store and the closest store id from the user service api response
    And the user get the feed response
    Then the verify title "Fuel & Car Wash" of fuel hub page
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump number "13" based on list fuel pumps return from stores api
    And user choose amount "$40" and clicks on continue button
    And the user waits for "30" seconds
#    And User should be able to add a new payment method or select an existing "Card" to complete the transaction

#    Then user clicks on pay button on checkout page
#    And the user get dex authentication bearer token
#    And the user waits for "10" seconds
#    And user change pump status to "Pump Reserved"
#    And the user waits for "15" seconds
#    And user change pump status to "Begin Fueling"
#    And the user waits for "10" seconds
#    And user change pump status to "In Progress"
#    And the user waits for "10" seconds
#    And user change pump status to "Fueling Complete"

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003606   | 28.545021 | -81.286552 |


  @MAX-T7657  @FuelGraphQL @VerifyPumpErrorScreen
  Scenario Outline:MAX-T7657_[SPW]-VerifyPumpErrorScreen
    Given The app is launched
    And the user waits for "20" seconds
    When user turn "ON" device location for fuel
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way allowing location
    Then verify user is on the home page
    Then the user app login stage account "<mobileNumber>"
    Then the user get store limit from v5 app config response
    Then the user set location "<latitude>" and "<longitude>"
    Then the user clicks on fuel icon
    And the user waits for "10" seconds
    And the user get the current "<latitude>" and "<longitude>" in store and the closest store id from the user service api response
    And the user get the feed response
    Then the verify title "Fuel & Car Wash" of fuel hub page
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump number "13" based on list fuel pumps return from stores api
    And user choose amount "$40" and clicks on continue button



    Examples:
      | mobileNumber | latitude  | longitude |
      | 5550003606   | 28.6793155|-81.336524|