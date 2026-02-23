@FuelApi
Feature: Fuel

  @DIGIX-T3950 @FeedResponseApiFail @FuelGraphQL
  Scenario Outline:DIGIX-T3950 [7E]-Fuel Feed Response API Fails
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
    Then the verify title "Fuel & Car Wash" of fuel hub page
    And user taps on "More Fuel Savings" cta in fuel hub screen

    Examples:
      | mobileNumber |latitude |longitude |
      | 5550000510   |27.925954|-82.452757|