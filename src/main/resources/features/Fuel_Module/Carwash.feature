@Fuel
Feature: Fuel

  @DIGIX-T3980 @DIGIX-T3981 @DIGIX-T3979 @CarWash @E2ECarwashFlow
  Scenario Outline:DIGIX-T3980_[7E]-CarWash Flow Either its Sparkle Pass or Buy Car Wash or Free CarWash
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "BuyCarWash" button
    And the user waits for "10" seconds
    And user choose on "BuyCarWash" button
    Then the user verify car wash package data




    Examples:
      | mobileNumber |latitude |longitude |
      | 5550000510   |27.925954|-82.452757|