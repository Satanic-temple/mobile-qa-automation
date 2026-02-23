@Fuel
Feature: Fuel

  @DIGIX-T4068 @dragons93711
  Scenario Outline:MAX-T7477_[Mobile Fuel Pay ]7-Eleven Pump Busy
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
      | 5550006122   | 27.925954 | -82.452757 |


  @DIGIX-T4067 @dragons93711
  Scenario Outline:MAX-T7476_[Mobile Fuel Pay ] 7-Eleven Pump Offline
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
      | 5550006123   | 27.925954 | -82.452757 |
#      | 5550006123    |



  @DIGIX-T4069 @dragons93711
  Scenario Outline:MAX-T7478_[Mobile Fuel Pay ]7-Eleven Fueling Time Expired!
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
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$10" and clicks on continue button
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
    And user choose "$40" and clicks on continue button selecting wallet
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
      | 5550006124   | 27.925954 | -82.452757 |


  @MAX-T7472
  Scenario Outline:MAX-T7472_[Mobile Fuel Pay Wallet] SEI-3¢ CPG Discount for Digital Wallet Transactions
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
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$10" and clicks on continue button
    And user verifies "Save extra 3¢/gal by paying with 7-Eleven Wallet" below fuel price
    And  user validates "Save Extra 3¢/gal" below Wallet if wallet is not selected
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "30" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"


    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550006121   | 27.925954 | -82.452757 |


  @MAX-T7473
  Scenario Outline:MAX-T7473_7Eleven: [Mobile Fuel In Progress]- Explore App Fueling in Progress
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
    And user verifies start fueling screen with timer
    And user click on "Back to homepage" in fueling in progress page
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"
    And user validates "View Receipt" popup appeared

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550006125   | 27.925954 | -82.452757 |


  @MAX-T1692 @dragons93711
  Scenario Outline:MAX-T1692_7Eleven: [Post Fuel Transaction Feedback] SEI - Post Transaction Customer Feedback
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
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button selecting wallet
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
      | 5550006126   | 27.925954 | -82.452757 |


  @MAX-T7480 @711fuel
  Scenario Outline:MAX-T7480_[7E][Fuel]-[Mobile Fuel Pay ] 7-Eleven Pump Authorization Failed screens (Pump_Error)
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
    And user choose on "PayForFuel" button
    And user select pump "9" for fueling by scrolling through the available pump options
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user change pump status to "Error"
    And user clicks on try again button on error has occurred popup
    And the user waits for "5" seconds
    And user change pump status to "Error"
    And the user waits for "5" seconds
    And user clicks on select another pump on pump is unauthorized
    And user click on "Continue" after landing in pump select screen
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "5" seconds
    And user change pump status to "Error"
    And the user waits for "5" seconds
    And verify unable to authorize pump after multiple attempts after all failed attempts


    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550005738  | 27.925954 | -82.452757 |



