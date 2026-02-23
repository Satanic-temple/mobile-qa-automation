@StoreLocator

Feature:  Store Locator

  #  as of now only applicable for android
#  block on ios due to bug /DIGIX-1252
  @DIGIX-T2464
  Scenario Outline: DIGIX-T2464_[7E] [Store Locator] Validate Manual Store Search Functionality
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    When user click on home page
    And the user waits for "20" seconds
    When users clicks on store locator icon
    And user is on search locator screen
    Then user enter store locator "Irving" in the search bar
    Then user verify address suggestions will appeared
    Then user enter store locator "Texas" in the search bar
    Then user verify address suggestions will appeared
    Then user enter store locator "75063" in the search bar
    Then user verify address suggestions will appeared
    Then user enter store locator "3200 hackberry" in the search bar
    Then user verify address suggestions will appeared
    Then user enter store locator "3200 hackberry" in the search bar
    And user taps on Address suggestions
    And user verify store list appeared
    And user clicks on clear search
    Then user enter store locator "mumbai" in the search bar
    And user taps on Address suggestions
    And user verify store list appeared

    Examples:
      |mobileNumber|
      | 5550001918 |

  @DIGIX-T2904
  Scenario Outline: DIGIX-T2904_[7E] [Store Locator] Store locator from the hero tile - SNAP/EBT
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    When user click on home page
    And user click on SnapEBTtile option
    And user navigate to storeLocator screen
    Then user verify store list appeared

    Examples:
      |mobileNumber|
      |  5550001919|

  @DIGIX-T2461
 Scenario Outline: DIGIX-T2461_[7E][Store Locator] Validate Add Filters UI to Store Locator
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    When user click on home page
    When users clicks on store locator icon
    And the user waits for "30" seconds
#    Then all expected filters should be visible after swiping through the filter list    (filter buttons does not have attributes)
    And tap on filters
    And taps on clear filters

    Examples:
      | mobileNumber |
      | 5550001925   |


    #  as of now only applicable for android
#  block on ios due to bug /DIGIX-1252
  @DIGIX-T2773
  Scenario Outline: DIGIX-T2773_[7E][Store Locator] - Validate get directions & Call Stores
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    When user click on home page
    When users clicks on store locator icon
    And user is on search locator screen
    And taps on Use My Location Option
    Then the user click on the first address
    And the user Validate the address details screen
    Then User click on Get Directions
    Then User click on Call Store


    Examples:
      | mobileNumber |
      | 5550001922   |

  @DIGIX-T2463
  Scenario Outline: DIGIX-T2463_[7E] [Store Locator] - Validate Store Locator - Bottom Sheet View
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
    And user click on home page
    And users clicks on store locator icon
    And verify "Default" size of bottom sheet on store locator screen of store list view
    And user scroll to "FILTER BY" and bring it to top
    And verify "Expanded" size of bottom sheet on store locator screen of store list view
    And the user scroll up
    And verify "Collapsed" size of bottom sheet on store locator screen of store list view
    And then the user clicks on the close button in the map
    And users clicks on store locator icon
    And user scroll to "FILTER BY" and bring it to top

    And user taps on mobile fuel pay in store location page
    Then the user waits for "5" seconds
    Then the user click on the first address
    And the user verify store location details
    Then the user waits for "5" seconds
    And the user scroll up
    And then the user clicks on the back button in the store location details
    And user verify store list appeared


    Examples:
      |mobileNumber|
      | 5550004264 |


  @DIGIX-T2774
  Scenario Outline: DIGIX-T2774_[7E] [Store Locator] [MAX-T1030] - Validate location disabled flow
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
    And user click on home page
    When user turn "OFF" device location
    And users clicks on store locator icon
    And verify location unavailable message on store locator screen
    And click on enable location on store locator and close
    And user is on search locator screen
    And taps on use my location options and close
    And the user waits for "5" seconds
    When user turn "ON" device location
    And user kills app
    And user relaunches the same app
    And users clicks on store locator icon
    And user taps on mobile fuel pay in store location page


    Examples:
      |mobileNumber|
      | 5550004262 |

  @DIGIX-T2462
  Scenario Outline: DIGIX-T2462_[7E] [Store Locator] Validate Store Details View - Store Amenities
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    When user click on home page
    When users clicks on store locator icon
    And user is on search locator screen
    Then user enter store locator "8375 N Belt Line Road" in the search bar
    And user taps on Address suggestions
    Then the user click on the first address
    And the user waits for "10" seconds
    And user scroll store details into expanded mode for iOS
    And the user verify store location details
    And user scroll to "AMENITIES" and bring it to top
    And the user waits for "5" seconds
    And user validates the AMENITIES section for "<mobileNumber>" and "35378"
    And the user scroll up
    And then the user clicks on the back button in the store location details
    And the user waits for "5" seconds
    And user scroll down to expand botton sheet
    And the user click on "Clear Search"
    Then user enter store locator "1101 W Airport Frwy" in the search bar
    And user taps on Address suggestions
    Then the user click on the first address
    And the user waits for "10" seconds
    And user scroll store details into expanded mode for iOS
    And the user verify store location details
    And user scroll to "AMENITIES" and bring it to top
    And user validates the AMENITIES section for "<mobileNumber>" and "34236"

    Examples:
      | mobileNumber |
      | 5550005196   |


  @DIGIX-T2506
  Scenario Outline: DIGIX-T2506_[7E] [Store Locator] Validate Store Locator - Store Details - Fuel Price List
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    When user click on home page
    When users clicks on store locator icon
    And user is on search locator screen
    Then user enter store locator "8375 N Belt Line Road" in the search bar
    And user taps on Address suggestions
    Then the user click on the first address
    And the user waits for "10" seconds
    And user scroll store details into expanded mode for iOS
    And the user verify store location details
    And the user bring "Fuel Prices" element to top
    And the user waits for "5" seconds
    And user validates the FUEL PRICE section for "<mobileNumber>" and "35378"
    And the user scroll up
    And then the user clicks on the back button in the store location details
    And the user waits for "5" seconds
    And user scroll down to expand botton sheet
    And the user click on "Clear Search"
    Then user enter store locator "1101 W Airport Frwy" in the search bar
    And user taps on Address suggestions
    Then the user click on the first address
    And the user waits for "10" seconds
    And user scroll store details into expanded mode for iOS
    And the user verify store location details
    And the user bring "Fuel Prices" element to top
    And the user validates "Car Wash" text is not present on the screen
    And user validates the FUEL PRICE section for "<mobileNumber>" and "34236"

    Examples:
      | mobileNumber |
      | 5550005197   |


  @DIGIX-T2505
  Scenario Outline: DIGIX-T2505_[7E] [Store Locator] Validate Store Locator - Store Details - Car Wash Price List
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    When user click on home page
    When users clicks on store locator icon
    And user is on search locator screen
    Then user enter store locator "8375 N Belt Line Road" in the search bar
    And user taps on Address suggestions
    Then the user click on the first address
    And the user waits for "10" seconds
    And user scroll store details into expanded mode for iOS
    And user scroll to "Fuel Prices" and bring it to top
    And the user click on "Car Wash"
    And user scroll down to "Basic Wash" be visible
    And user waits explicitly 8 seconds max for element "CAR WASH" to appear
    And the user waits for "5" seconds
    And user validates the CAR WASH section for "<mobileNumber>" and "35378"

    Examples:
      | mobileNumber |
      | 5550005198   |