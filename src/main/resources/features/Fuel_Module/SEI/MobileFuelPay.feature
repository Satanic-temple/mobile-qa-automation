@Fuel
Feature: Fuel

  @MAX-T6411  @FuelGraphQL @E2E7ElevenFuelTransactionFlowWithWalletFullTank_ExistingUser
  Scenario Outline:MAX-T6411_[7E]-E2E7ElevenFuelTransactionFlowWithWallet_FullTank_ExistingUser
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
    And user select pump number "1" based on list fuel pumps return from stores api
    And user choose amount "Full" and clicks on continue button
    And the user waits for "30" seconds
    And user should be able to add a new payment method or select an existing "Wallet" and "Master" to complete the transaction
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user set transaction id and transaction type
    And user change pump status to "Pump Reserved"
    Then user verify fuel price changed alert appears or not
    And the user waits for "60" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550005976  | 27.925954 | -82.452757  |

  @MAX-T7772  @FuelGraphQL @E2E7ElevenFuelTransactionFlowWithWalletPresetAmount_ExistingUser
  Scenario Outline:MAX-T64_[7E]-E2E7ElevenFuelTransactionFlowWithWallet_PresetAmount_NewUser_ExistingUser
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
    And user select pump number "1" based on list fuel pumps return from stores api
    And user choose amount "Full" and clicks on continue button
    And the user waits for "30" seconds
    And user should be able to add a new payment method or select an existing "Wallet" and "Master" to complete the transaction
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user set transaction id and transaction type
    And user change pump status to "Pump Reserved"
    Then user verify fuel price changed alert appears or not
    And the user waits for "60" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550005976  | 27.925954 | -82.452757  |


  @MAX-T6215  @FuelGraphQL @E2E7ElevenFuelTransactionFlowWithCardFullTank
  Scenario Outline:MAX-T6215_[7E]-E2E7ElevenFuelTransactionFlowWithCard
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
    And user choose amount "Full" and clicks on continue button
    And the user waits for "30" seconds
    And user should be able to add a new payment method or select an existing "Card" and "Visa" to complete the transaction
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user set transaction id and transaction type
    And user change pump status to "Pump Reserved"
    Then user verify fuel price changed alert appears or not
    And the user waits for "45" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550005976  | 27.925954 | -82.452757  |


  @MAX-T6212  @FuelGraphQL @FuelPriceChangedAlert
  Scenario Outline:MAX-T6215_[7E]-E2E7ElevenFuelTransactionFlowWithCard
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
    And user select pump number "1" based on list fuel pumps return from stores api
    And user choose amount "Full" and clicks on continue button
    And the user waits for "30" seconds
    And user should be able to add a new payment method or select an existing "Card" and "Visa" to complete the transaction
    And the user get dex authentication bearer token
    And the user waits for "10" seconds
    And user set transaction id and transaction type
    And user change pump status to "No GroupId"
    And the user waits for "10" seconds
    Then user verify fuel price changed alert appears or not
    And the user waits for "45" seconds
    And user change pump status to "Begin Fueling"
    And the user waits for "10" seconds
    And user change pump status to "In Progress"
    And the user waits for "10" seconds
    And user change pump status to "Fueling Complete"

    Examples:
      | mobileNumber | latitude  | longitude  |
      | 5550005976  | 27.925954 | -82.452757  |