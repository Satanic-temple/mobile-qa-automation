@FuelSpeedWay
Feature: Fuel_SpeedWay

#  @DIGIX-SPWT3023 @FuelGraphQL
#  Scenario Outline:DIGIX-T3041_[SPW]-Fuel payment did not process
#    Given The app is launched
#    And the user waits for "20" seconds
#    When user turn "ON" device location for fuel
#    When the user taps on SignInOrRegister
#    Then the user logs in the app using "<mobileNumber>" for speed way allowing location
#    Then verify user is on the home page
#    Then the user app login stage account "<mobileNumber>"
#    Then the user get store limit from v5 app config response
#    Then the user set location "<latitude>" and "<longitude>"
#    Then the user clicks on fuel icon
#    And the user waits for "10" seconds
#    And the user clicks on PayForFuel button
#
#
#
#
#	Examples:
#      | mobileNumber | latitude  | longitude  |
#      | 55500000510  | 28.545000 | -81.286499 |


  @MAX-T6078 @FuelGraphQL
  Scenario Outline:MAX-T6078_SPW: [Mobile Fuel Pay ] Pump Busy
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Pump Busy"
    And the user waits for "5" seconds
    And user clicks on select another pump on pump is busy
    Then user verifies pump is unavailable message on select pump screen

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003605   | 28.545000 | -81.286499 |


  @MAX-T7581 @FuelGraphQL
  Scenario Outline:MAX-T7581_SPW: [Mobile Fuel Pay ] Pump Offline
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Pump Offline"
    And user clicks on select another pump on pump is offline
    Then user verifies pump is unavailable message on select pump screen



    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003606   | 28.545000 | -81.286499 |


  @MAX-T7583 @FuelGraphQL
  Scenario Outline:MAX-T7583_SPW: [Mobile Fuel Pay ]Fueling Time Expired!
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "5" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "5" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "5" seconds
    And user change pump status to "Timed Out"
    And user validates Fuel time expired page is displayed
    And user click on try again in fuel time expired page
    And user validated it lands in "Select Pump" screen
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "5" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "5" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "5" seconds
    And user change pump status to "Timed Out"
    And user validates Fuel time expired page is displayed
    When user click on cancel button in Fuel time Expired page
    Then verifies user navigated back to fuel page


    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003607   | 28.545000 | -81.286499 |



  @MAX-T6704
  Scenario Outline:MAX-T6704_SPW: [Post Fuel Transaction Feedback] SEI - Post Transaction Customer Feedback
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "15" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"
    And user clicks on close button of transaction detail page of fuel
    And user verifies "Rate mobile fuel pay" screen is displayed
    And user select "1 star" as rating for fuel transaction
    And user select "2 stars" as rating for fuel transaction
    And user select "3 stars" as rating for fuel transaction
    And user select "4 stars" as rating for fuel transaction
    And user select "5 stars" as rating for fuel transaction
    And user click on "Send feedback" and verify user navigated to Fuel page

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003608   | 28.545000 | -81.286499 |


  @MAX-T7584 @FuelGraphQL
  Scenario Outline: MAX-T7584_[SPW]-Mobile Fuel Canceled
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "20" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "30" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    Then user clicks on cancel button on start fueling screen
    And user clicks on dont cancel button on cancellation alert screen
    Then user clicks on cancel button on start fueling screen
    And user clicks on cancel fueling button on cancellation alert screen
    Then user verify "Canceling" screen
    And user change pump status to "Mobile Canceled"
    And the user waits for "10" seconds
    Then user lands on fuel and car wash main screen

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003605   | 28.545000 | -81.286499 |


  @MAX-T7737 @FuelGraphQL
  Scenario Outline: MAX-T7737_[SPW]-Dispenser  Canceled
    Given The app is launched
    And the user waits for "10" seconds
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "20" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "20" seconds
    And user change pump status to "Dispenser Canceled"
    And the user waits for "10" seconds
    Then user lands on fuel and car wash main screen

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003605   | 28.545000 | -81.286499 |



  @MAX-T7585
  Scenario Outline:MAX-T7585_SPW: [Mobile Fuel Pay ] Pump Authorization Failed screens (Pump_Error)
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    When User makes payment with "Default" card
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Error"
    And user clicks on try again button on error has occurred popup
    And the user waits for "5" seconds
    And user change pump status to "Error"
    And the user waits for "5" seconds
    And user clicks on select another pump on pump is unauthorized
    And user validated it lands in "Select Pump" screen
    And user click on "Continue" after landing in pump select screen
    And user choose "$40" and clicks on continue button selecting wallet
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "5" seconds
    And user change pump status to "Error"
    And the user waits for "5" seconds
    And verify unable to authorize pump after multiple attempts after all failed attempts

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003659    | 28.545000 | -81.286499 |


  @MAX-T7580
  Scenario Outline:MAX-T7580_SPW: [Mobile Fuel In Progress]- Explore App Fueling in Progress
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    When User makes payment with "Default" card
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "15" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"
    And user verifies start fueling screen with timer
    And user validates Fuel time expired page is displayed
    When user click on cancel button in Fuel time Expired page
    Then verifies user navigated back to fuel page
    And user click on "Back to homepage" in fueling in progress page
    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003660    | 28.545000 | -81.286499 |


  @MAX-T7589
  Scenario Outline:MAX-T7589_SPW: [Mobile Fuel Pay ] SPW Fuel Price Changed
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    When User makes payment with "Default" card
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "15" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"
    And user clicks on close button of transaction detail page of fuel
    And user verifies "Rate mobile fuel pay" screen is displayed
    And user select "1 star" as rating for fuel transaction
    And user select "2 stars" as rating for fuel transaction
    And user select "3 stars" as rating for fuel transaction
    And user select "4 stars" as rating for fuel transaction
    And user select "5 stars" as rating for fuel transaction
    And user click on "Send feedback" and verify user navigated to Fuel page

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003661    | 28.545000 | -81.286499 |



  @MAX-T7584 @FuelGraphQL
  Scenario Outline: MAX-T7584_[SPW]-Mobile Fuel Canceled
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "20" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "30" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    Then user clicks on cancel button on start fueling screen
    And user clicks on dont cancel button on cancellation alert screen
    Then user clicks on cancel button on start fueling screen
    And user clicks on cancel fueling button on cancellation alert screen
    Then user verify "Canceling" screen
    And user change pump status to "Mobile Canceled"
    And the user waits for "10" seconds
    Then user lands on fuel and car wash main screen

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003605   | 28.545000 | -81.286499 |


  @MAX-T7737 @FuelGraphQL
  Scenario Outline: MAX-T7737_[SPW]-Dispenser Canceled
    Given The app is launched
    And the user waits for "10" seconds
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
    And the user get fuel hub api response
    And the user get the preferences api response
    And the user get the stores api response with service name ""
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "20" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "20" seconds
    And user change pump status to "Dispenser Canceled"
    And the user waits for "10" seconds
    Then user lands on fuel and car wash main screen

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003605   | 28.545000 | -81.286499 |