@Fuel
Feature: Fuel

  @DIGIX-T3965 @DIGIX-T3953 @view_more_fuel_savings_headers_in_fuel_hub @Fuel
  Scenario Outline:DIGIX-T3041_[7E]-Fuel & Car Wash and view_more_fuel_savings headers in Fuel hub screen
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
	And the user get the more fuel savings response
	Then user verify more fuel saving feed title "Stack savings with Price Lock" and sub title "Lock in your area's best fuel price" and cta button "Lock Price"
	Then user verify more fuel saving feed title "Get 7-Eleven Gold Pass" and sub title "Save an additional 5¢/gal" and cta button "Learn More"
	Then user verify more fuel saving feed title "Community Discounts" and sub title "Verify your status with ID.me" and cta button "Learn More"
	Then user verify more fuel saving feed title "Special In-store deals" and sub title "Shop offers with extra fuel savings" and cta button "View Details"
	Then user verify more fuel saving feed title "Employee Discount" and sub title "Employees get extra fuel savings" and cta button "Verify"
	Then user verify more fuel saving feed title "Redeem your points" and sub title "Get extra fuel discounts" and cta button "Redeem"
	And user tap on close CTA action sheet


    Examples:
      | mobileNumber |latitude |longitude |
      | 5550000510   |27.925954|-82.452757|


  @MAX-T7479  @711fuel
  Scenario Outline:MAX-T7479 _[7E][Fuel]-7-Eleven Mobile Fuel Canceled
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
    And user select pump number "13" based on list fuel pumps return from stores api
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
      | 5550003069 | 27.925954 | -82.452757 |


  @MAX-T7738 @711fuel
  Scenario Outline:MAX-T7738_[7E][Fuel]-7-Eleven Dispenser Canceled
    Given The app is launched
    And the user waits for "10" seconds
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
    And user select pump number "13" based on list fuel pumps return from stores api
    And user choose "$40" and clicks on continue button
    Then user clicks on pay button on checkout page
    And the user get dex authentication bearer token
    And the user waits for "20" seconds
    And user change pump status to "Pump Reserved"
    And the user waits for "15" seconds
    And user change pump status to "Dispenser Canceled"
    And the user waits for "10" seconds
    Then user lands on fuel and car wash main screen


    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550003069 | 27.925954 | -82.452757 |