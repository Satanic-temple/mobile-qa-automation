@7ElevenHomescreen
@homescreen_fullsuite
Feature: 7E Homescreen

  @DIGIX-T3330
  Scenario: DIGIX-3330_[7E][Homescreen]-Validate Header for Homescreen in Guest mode Bottom Nav bar icons
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    And verify header along with store locator and account menu
    And the user scroll down
    And user verify the bottom navbar icons
    And user navigates to order tab
    And user verifies the bottom navbar icons for guest user
    And the user clicks on the back button
    Then user clicks on Deals & Rewards tab
    And user verifies the bottom navbar icons for guest user
    And the user clicks on the back button
    And user taps on fuel icon in footer
    And user click on home page
    And user clicks on Scan, Pay, Go tab
    And user verifies Mobile Checkout page
    And user clicks on Dismiss button
    And user is on the home page validation


  @DIGIX-T3324-uslocation @USAlocation
  Scenario Outline: DIGIX-3324_[7E][Homescreen] -Validate Header for Homescreen Headers Registration Location OFF US
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user clicks on continue button
    Then select "Don't allow" for location popup
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    And user is on the home page validation
    And verify header along with store locator and account menu
    And verify yellow subscription banner on header with CTA button
    And user click on get new 7eleven gold pass banner
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And users clicks on store locator icon
    And user verify search-bar and location unavailable text with Enable Location CTA
    And then the user clicks on the close button in the map for location off
    And user verify the Location off message under the Home page Headers


    Examples:
      | firstName | lastName | zipCode  | country |
      | Ikea      | Towner   | 30297    | US      |


  @DIGIX-T3323-canadalocation @CANlocation
  Scenario Outline: DIGIX-3323_[7E][Homescreen] -Validate Header for Homescreen Headers Registration Location OFF Canada1
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user clicks on continue button
    Then select "Don't allow" for location popup
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    And user is on the home page validation
    And verify header along with store locator and account menu
    And users clicks on store locator icon
    And user verify search-bar and location unavailable text with Enable Location CTA
    And then the user clicks on the close button in the map for location off
    And user verify the Location off message under the Home page Headers



    Examples:
      | firstName | lastName | zipCode  | country |
      | Ikea      | Towner   | V1B2V9   | Canada  |


#    some steps are commented because of defect 1716 please read comment section as due to configuration bottombar is diabled
  @DIGIX-T3315-canadalocation @CANlocation
  Scenario Outline: DIGIX-3315_[7E][Homescreen] -Validate Header for Homescreen Headers Login Mode
    Given The app is launched
    When the user taps on SignInOrRegister
    When the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And verify header along with store locator and account menu
    And verify yellow subscription banner on header with CTA button
    And user click on get new 7eleven gold pass banner
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And users clicks on store locator icon
    And user taps on mobile fuel pay in store location page
    Then the user waits for "5" seconds
    Then the user click on the first address
    And the user verify store location details
    Then the user waits for "5" seconds
    And the user scroll up
    And then the user clicks on the close button in the map
#    And user verify yellow banner at the bottom of the Home page
#    And user clicks on the yellow bottom banner
#    And verify CTA button try Free for 30days or get started
#    And user clicks on back button of the Seven Eleven Gold pass page

    Examples:
    |mobileNumber|
    |5550004098  |



  @DIGIX-T3325-canadalocation @CANlocation
  Scenario Outline: DIGIX-T3325_Validate Header for Homescreen Headers Registration Location ON Canada
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on home page
    And user is on the home page validation
    And verify header along with store locator and account menu
    And users clicks on store locator icon
    And user taps on mobile fuel pay in store location page
    Then the user waits for "5" seconds
    Then the user click on the first address
    Then the user waits for "5" seconds
    And the user verify store location details
    Then the user waits for "5" seconds
    And the user scroll up
    And then the user clicks on the close button in the map

    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | V1B2V9  | Canada  |


  @DIGIX-T3409
  Scenario: DIGIX-T3409_[7E][Homescreen]- Validate Header for Homescreen in Login mode Rewards widget with Wallet Component
    Given the user logs in the app for homescreen
    And user verify points in seven rewards widget ,equal to "3,800"
    And user verify redeem now button is displayed
    And user click on redeem now in widget
    And verify user is on Redeem tab on Deals & Rewards page
    And user click on home page
    And user verify 7-eleven wallet label with for already loaded wallet amount
    And user click on 7-Eleven wallet on homepage
    And verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user is on the home page validation
    And user verify 7-eleven wallet label with for already loaded wallet amount


  @DIGIX-T3412-uslocation @USAlocation
  Scenario Outline: DIGIX-3412_[7E][Homescreen]- Validate Header for Homescreen in Registration mode US Rewards widget with Wallet Components
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And user verify points in seven rewards widget ,equal to "800"
    And user verify redeem now button is displayed
    And user click on redeem now in widget
    And verify user is on Redeem tab on Deals & Rewards page
    And user redeems to take points below 500
    And the user click on Cancel button on redeem page
    And user redeems to take points below 500
    And user confirms redeem of product
    And user click on home page
    And user verify view deals button is displayed
    And user verify points in seven rewards widget ,equal to "300"
    And user click on view deals button
    And verify user is on Deals tab on Deals & Rewards page
    And user click on home page
    And user verify 7-eleven wallet label
    And user verify get 3000 points from widget
    And user click on get 3000 points from widget
    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    Then user click on 7Eleven wallet and close the pop up
    Then verifies user is on manage wallet screen
    Then user click on load with payment method
    Then user select the add payment method
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<cardZipCode>" "<cardHolderName>"
    And user load amount "$35" to the wallet and verify green toast message "$35 loaded to Wallet and you earned 3000"
    Then verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user verify 7-eleven wallet label with "$35" for already loaded wallet


    Examples:
      | firstName | lastName | zipCode | country | cardNumber       | expiryDate | cvc | cardZipCode | cardHolderName |
      | Ikea      | Towner   | 30297   | US      | 4242424242424242 | 03/30      | 123 | 26369       | Stefan         |


  @DIGIX-T3411
  Scenario Outline: DIGIX-3411_[7E][Homescreen]- Validate Header for Homescreen in Registration mode Canada Rewards widget with Wallet Components
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And user verify points in seven rewards widget ,equal to "2,000"
    And user verify redeem now button is displayed
    And user click on redeem now in widget
    And verify user is on Redeem tab on Deals & Rewards page
    And user redeems to take points below 1000
    And the user click on Cancel button on redeem page
    And user redeems to take points below 1000
    And user confirms redeem of product for CA
    And user redeems second product to take points below 1000
    And user confirms redeem of product for CA
    And user click on home page
    And user verify view deals button is displayed
    And user verify points in seven rewards widget ,equal to "0"
    And user click on view deals button
    And verify user is on Deals tab on Deals & Rewards page
    And user click on home page
    And user verify 7-eleven wallet label
    And user verify get 2000 points from widget
    And user click on get 2000 points from widget
    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    Then user click on 7Eleven wallet and close the pop up
    Then verifies user is on manage wallet screen
    Then user click on load with payment method
    Then user select the add payment method
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<cardZipCode>" "<cardHolderName>"
    And user load amount "$35" to the wallet and verify green toast message "$35 loaded to Wallet and you earned 2000"
    Then verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user verify 7-eleven wallet label with "$35" for already loaded wallet


    Examples:
      | firstName | lastName | zipCode | country | cardNumber       | expiryDate | cvc | cardZipCode | cardHolderName |
      | Ikea      | Towner   | V1B2V9  | Canada  | 4242424242424242 | 03/30      | 123 | V1B2V9      | Stefan         |





  @DIGIX-T3417-canadalocation @CANlocation
  Scenario Outline: DIGIX-3417_[7E][Homescreen] -Validate Header for Homescreen Headers Registration Location ON Canada1
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And verify header along with store locator and account menu
    And users clicks on store locator icon
    And user taps on mobile fuel pay in store location page
#    Then the user click on the first address
    And clicks on first address
    And the user verify store location details
    Then the user waits for "5" seconds
    And the user scroll up
    And then the user clicks on the close button in the map
    And user verify points in seven rewards widget ,equal to "2,000"
    And user verify redeem now button is displayed
    And user click on redeem now in widget
    And verify user is on Redeem tab on Deals & Rewards page
    And user redeems to take points below 1000
    And user confirms redeem of product for CA
    And user redeems second product to take points below 1000
    And user confirms redeem of product for CA
    And user click on home page
    And user verify view deals button is displayed
    And user verify points in seven rewards widget ,equal to "0"
    And the user waits for "5" seconds
#    And the user click on Deals And Rewards
    And user click on view deals button
    And verify user is on Deals tab on Deals & Rewards page
    And user click on home page
    And user verify 7-eleven wallet label
    And user verify get 2000 points from widget
    And user click on get 2000 points from widget
    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    Then user click on 7Eleven wallet and close the pop up
    Then verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user is on the home page validation


    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | V1B2V9  | Canada  |


#    @DIGIX-T3313
#    Scenario: DIGIX-T3313_[7E][Homescreen]- Validate Header for Homescreen in Login mode Rewards widget with Wallet Component
#      Given The app is launched
#      And the user deletes the existing account
#      When the user taps on SignInOrRegister
#      Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
#      Then the user taps on dont locate me and No thanks start shopping for homescreen
#      And user verify loader is visible
#
#      Examples:
#        | firstName | lastName | zipCode  | country |
#        | Ikea      | Towner   | 30297    | US      |

#  Harsh

  @DIGIX-T3329
  Scenario Outline: DIGIX-T3329_Validate Header for Homescreen in Guest mode Account Menu
    Given The app is launched
    Then user clicks on Continue as guest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    Then the user clicks on User profile
    And user clicks on account details
    And the user click on back button
    And the Guest user taps on SignInOrRegister
    And the user click on back button
    And the user waits for "4" seconds
    And user clicks on close button in user profile

    Examples:
      | mobileNumber |
      | 5550004082 |

  @DIGIX-T3328-uslocation @USAlocation
  Scenario Outline: DIGIX-T3328_Validate Header for Homescreen in Guest mode
    Given The app is launched
#    Then select "Allow Once" for location popup
    Then user clicks on Continue as guest
    And verify header along with store locator and account menu
    And users clicks on store locator icon
    Then select "Allow Once" for location popup
#    And user enables location
#    And user clicks on while using the app
#    And select any store from store locator list
    And the user waits for "3" seconds
    And user taps on mobile fuel pay in store location page
    And the user waits for "3" seconds
    Then the user click on the first address
    And the user verify store location details
    And the user scroll up
    And then the user clicks on the close button in the map
    And the user waits for "5" seconds
    Then user taps on guest user profile
    And user clicks on close button in user profile


    Examples:
      | mobileNumber |
      | 5550004083 |


  @DIGIX-T3424-uslocation @USAlocation
  Scenario Outline: DIGIX-T3424_[7E][Homescreen] -Validate Header for Homescreen Headers Registration Location ON US
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on home page
    And verify header along with store locator and account menu
    And verify yellow subscription banner on header with CTA button
    And user click on get new 7eleven gold pass banner
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And users clicks on store locator icon
#    And user enables location
    And the user waits for "3" seconds
    Then the user click on the second address
    And the user verify store location details
    And the user scroll up
    And then the user clicks on the close button in the map
    And the user scroll to text "Gold Pass™ Perks"
    And the user waits for "3" seconds
#    And user validates extra fuel Savings
#    And the user scroll up
#    When user click on fuel savings and free drinks with 7eleven gold pass banner at bottom
#    Then verify user navigates to gold pass subscription screen
#    And user clicks on back button of the Seven Eleven Gold pass page
    And user verify points in seven rewards widget ,equal to 800
    And user verify redeem now button is displayed
    And user click on redeem now in widget
    And user redeems to take points below 500
    And user confirms redeem of product
    And user click on home page
    And user verify view deals button is displayed
    And user click on view deals button
    And user click on home page
    And user verify 7-eleven wallet label
    And user verify get 3000 points from widget
    And user click on get 3000 points from widget
    And user click on close in wallet


    Examples:
      | firstName | lastName | zipCode  | country |
      | Ikea      | Towner   | 30297    | US      |


  @DIGIX-T3410-canadalocation @CANlocation
  Scenario Outline: DIGIX-T3410_[7E][Homescreen]- Validate Header for Homescreen in Login mode Rewards widget with Wallet Component Canada
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And user verify points in seven rewards widget ,equal to 2000
    And user verify redeem now button is displayed
    And user click on redeem now in widget
    And verify user is on Redeem tab on Deals & Rewards page
    And user redeems to take points below 500
    And user confirms redeem of product
    And user click on home page
    And user verify 7-eleven wallet label
    And user verify get 2000 points from widget
    And user click on get 2000 points from widget
    And user click on close in wallet

    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Tow   | V1B2V9  | Canada  |

  @DIGIX-T3331
  Scenario Outline: DIGIX-T3331_Validate Header for Homescreen in Guest mode
    Given The app is launched
    Then user clicks on Continue as guest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    And user verifies homepage rewards widget
    And user clicks on homepage rewards widget
    And the user click on back button
    And user verifies homepage rewards widget
    And user clicks on homepage rewards widget
    And the user click on back button
    And user verifies Get FREE stuff widget
    And user click on  Get FREE stuff widget
    And the user click on back button

    Examples:
      | mobileNumber |
      | 5550004084 |

  @DIGIX-T3334
  Scenario Outline: DIGIX-T3334_Validate Header for Homescreen in Guest mode Feed items/Card2
    Given The app is launched
    Then user clicks on Continue as guest
    And user verifies homepage rewards widget
    And user clicks on homepage rewards widget
    And the user click on back button
    And user verify 7-eleven wallet label
    And user verify get 3000 points from widget
    And user click on get 3000 points from widget in guest
    And the user click on back button
    And user verifies Get FREE stuff widget
    And user click on  Get FREE stuff widget
    And the user click on back button
    And the user scroll down
    And user verify 1dollar coffee all sizes widget
    And user click 1dollar coffee all sizes widget
    And the user click on back button

    Examples:
      | mobileNumber |
      | 5550004112 |

#    Gauri

#  @DIGIX-T3327 @location @Homescreen_gauri
#  Scenario Outline: DIGIX-T3327_[7E] [Homescreen] - Validate Homescreen Headers2 Login Mode Canada
#
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    And user click on home page
#    And verify header along with store locator and account menu
#    And users clicks on store locator icon
#    And the user select any location from from list of store locations
#    And the user verify store location details
#    And the user close map page
#    And the user clicks on User profile
#    And the user verify account menu page
#    And user close user profile
#
#    Examples:
#      | mobileNumber |
#      | 5550003351   |
#    5550003352


  @DIGIX-T3348
  Scenario Outline: DIGIX-T3348_[7E][Homescreen]-Validate Header for Homescreen in Login mode Barcode
    Given the user logs in with "<mobileNumber>"
#    Given the user logs in the app for homescreen
    And user is on the home page validation
    And user verify points in seven rewards widget ,equal to 800
    And user click on redeem now CTA in widget
    And verify user is on redeem tab on deals and rewards page
    And user is on the home page validation
    And user verify 7-eleven wallet label
    And user verify get 3000 points from widget
    And user click on get 3000 points from widget
    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    Then user click on 7Eleven wallet and close the pop up
    Then verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user is on the home page validation
    And the user click on Start Free Trail
    And verify "7-Eleven Gold Pass™" screen after clicking on CTA button
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And user verify bentobox feed items
    And user click on element "Gold Pass™ Perks"
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And the user click on Delivery Deals
    And the user click back button from Deals
    And user is on the home page validation
    And the user click any item from Delivery Deals
#    And user clicks on close button
    And user closes pdp page
    And user is on the home page validation
    And user click on Show Barcode
    And the user verify Barcode screen
    And user click on close button in Barcode screen
    Examples:
      | mobileNumber |
      | 5550003371 |
#  5550003381


  @DIGIX-T3350-canadalocation @CANlocation
  Scenario Outline: DIGIX-T3350_[7E][Homescreen]-Validate Header for Homescreen in Login mode Barcode Canada
    Given the user logs in with "<mobileNumber>"
    And user is on the home page validation
    And user verify points in seven rewards widget ,greater than 500
    And user click on redeem now CTA in widget
    And verify user is on redeem tab on deals and rewards page
    And user is on the home page validation
    And user verify 7-eleven wallet label
    And user verify get 2000 points from widget
    And user click on get 2000 points from widget
    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    Then user click on 7Eleven wallet and close the pop up
    Then verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user is on the home page validation
    And user click on Show Barcode
    And the user verify Barcode screen
    And user click on close button in Barcode screen

    Examples:
      | mobileNumber |
      | 5550003374  |
#    5550003382

#  @DIGIX-T3354 @Homescreen_gauri
#  Scenario Outline: DIGIX-T3354_[7E][Homescreen]-Validate Header for Homescreen in Login mode Feed items/Cards Canada
##
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
#    And the user click on locate me button
#    Then select "Allow Once" for location popup
#    And user click on home page
#    And user verify points in seven rewards widget ,greater than 500
#    And user click on redeem now CTA in widget
#    And verify user is on redeem tab on deals and rewards page
#    And user is on the home page validation
#    And user verify 7-eleven wallet label
#    And user verify get 2000 points from widget
#    And user click on get 2000 points from widget
#    Then verifies user is on manage wallet screen
#    And user click on back button in manage wallet screen
#    And user is on the home page validation
#    And the user scroll up till last feed card on home screen
#    And the user scroll down till top on home screen
#    And the user click on start scanning tile
#    And user clicks on Dismiss button
#    And the user verify Mobile Checkout page
#    And user is on the home page validation
#    And user click on first collection Tile for CA
#    And verify user is on Deals tab on Deals & Rewards page
#    And user is on the home page validation
#    And user click on second collection Tile for CA
#    And verify user is on Deals tab on Deals & Rewards page
#    And user is on the home page validation
#
#    Examples:
#      | mobileNumber |
#      | 5550003378  |


  @DIGIX-T3354 @Homescreen_gauri
  Scenario Outline: DIGIX-T3354_[7E][Homescreen]-Validate Header for Homescreen in Login mode Feed items/Cards Canada
#
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on home page
    And user verify points in seven rewards widget ,greater than 500
    And user click on redeem now CTA in widget
    And verify user is on redeem tab on deals and rewards page
    And user is on the home page validation
    And user verify 7-eleven wallet label
    And user verify get 2000 points from widget
    And user click on get 2000 points from widget

    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    Then user click on 7Eleven wallet and close the pop up

    Then verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user is on the home page validation
    And the user click on start scanning tile
    And user clicks on Dismiss button
#    And user verifies Mobile Checkout page
    And the user verify Mobile Checkout page
    And user click on first collection Tile for CA
#    And verify user is on Deals tab on Deals & Rewards page
    And user is on the home page validation

    And user click on second collection Tile for CA
#    And verify user is on Deals tab on Deals & Rewards page
    And user is on the home page validation
    And verify scrolling Functionality for Collection tiles
    And validate first hero Tile for CA
#    And user swipe back
#    And the user waits for "10" seconds
    And user is on the home page validation
    And validate second hero Tile for CA
    And user is on the home page validation
    And the user clicks on 7-Eleven icon in footer navigation bar
    And user is on the home page validation
    And the user click on Deals And Rewards
    And user is on the home page validation
    And user taps on fuel icon in footer
    And user is on the home page validation

    Examples:
      | mobileNumber |
      | 5550003378  |

#    Netra

  @DIGIX-T3335 @HomeScreen_Netra #Automated
  Scenario: @DIGIX-T3335_[7E][Homescreen] - Validate Header for Homescreen in Guest mode Rewards widget
    Given The app is launched
    And user clicks on Continue as guest
    And user is on the home page validation
    And verify header along with store locator and account menu
    And user verifies homepage rewards widget
    And user clicks on homepage rewards widget
    And verify enter mobile number screen is display
    And the user clicks on back button
    And user is on the home page validation
    And user clicks on homepage rewards widget
    And verify enter mobile number screen is display
    And the user clicks on back button
    And user is on the home page validation

  @DIGIX-T3321-canadalocation @CANlocation
  Scenario Outline: @DIGIX-T3321_[7E][Homescreen] -Validate Header for Homescreen Headers Login Mode Canada - No Location
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And user is on the home page validation
    And verify header along with store locator and account menu
    And users clicks on store locator icon
    And verify location unavailable message on store locator screen
    And then the user clicks on the close button in the map
    And verify location denied error message at the above 7-Rewards widget tile


    Examples:
      | mobileNumber |
      | 5550003342|

  @DIGIX-T3322-canadalocation @CANlocation
  Scenario Outline: @DIGIX-T3322_[7E][Homescreen] -Validate Header for Homescreen Headers Login Mode1 Canada
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
    And user is on the home page validation
    And verify header along with store locator and account menu
    And users clicks on store locator icon
    And the user select any location from from list of store locations
    And the user verify store location details
    And the user close map page

    Examples:
      | mobileNumber |
      | 5550003343|


  @DIGIX-T3317 @HomeScreen_Netra
  Scenario Outline: @DIGIX-T3317_[7E][Homescreen] -Validate Header for Homescreen Headers Login Mode - No Location
    Given The app is launched
    Given the user logs in with "<mobileNumber>"
    And user is on the home page validation
    And verify header along with store locator and account menu
    And verify yellow subscription banner on header with CTA button
    And user click on get new 7eleven gold pass banner
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And users clicks on store locator icon
    And verify location unavailable message on store locator screen
    And then the user clicks on the close button in the map
    When user click on 7eleven gold pass banner at bottom for US
    Then verify user navigates to gold pass subscription screen
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And verify location denied error message at the above 7-Rewards widget tile


    Examples:
      | mobileNumber |
      | 5550003344|

  @DIGIX-T3351 @HomeScreen_Netra
  Scenario Outline: DIGIX-T3351_[7E][Homescreen]-Validate Header for Homescreen in Login mode Feed items/Card1
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And user verify points in seven rewards widget ,greater than 500
    And user click on redeem now CTA in widget
    And verify user is on redeem tab on deals and rewards page
    And user is on the home page validation
    And verify 7-Eleven Wallet label with already loaded wallet amount
    And the user click on Start Free Trail
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And user verify bentobox feed items
    And user click on element "Gold Pass™ Perks"
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And the user click on Delivery Deals
    And the user click back button from Deals
    And user navigates to order tab
    And user click on home page
    And the user click any item from Delivery Deals
    And user closes pdp page for homescreen
#    And user clicks on close button
    And user navigates to order tab
    And user click on home page



    Examples:
      | mobileNumber |
      | 5550003346|

  @DIGIX-T3352-sparkleLocUS
  Scenario Outline: DIGIX-T3352_[7E][Homescreen]-Validate Header for Homescreen in Login mode Feed items/Card2
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And user verify points in seven rewards widget ,greater than 500
    And user click on redeem now CTA in widget
    And verify user is on redeem tab on deals and rewards page
    And user is on the home page validation
    And verify 7-Eleven Wallet label with already loaded wallet amount
    And user verify bentobox feed items
    And the user click on Start Free Trail
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And user validates horizontal swiping of Bentobox
    And user click on element "Gold Pass™ Perks"
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And the user click on Delivery Deals
    And the user click back button from Deals
    And user navigates to order tab
    And user click on home page
    And the user click any item from Delivery Deals
    And user closes pdp page for homescreen
    And user navigates to order tab
    And user click on home page
    And user verify Scroll functionality for homescreen
    And user clicks on sparkle pass
    And user verifies that user is on New Sparkle Pass page with Try Free for 30 days CTA
    And user click on back in sparkle tile
    And user clicks on Scan, Pay, Go tile
    And the user verify Mobile Checkout page
    And user is on the home page validation
    And user verifies collection tiles on the homescreen


    Examples:
      | mobileNumber |
      | 5550006070   |


  @DIGIX-T3353-sparkleLocUS
  Scenario Outline: DIGIX-T3353_[7E][Homescreen]-Validate Header for Homescreen in Login mode Feed items/Card3
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user for 7E homescreen "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user is on the home page validation
    And user verify points in seven rewards widget ,greater than 500
    And user click on redeem now CTA in widget
    And verify user is on redeem tab on deals and rewards page
    And user is on the home page validation
    And user verify 7-eleven wallet label
    And user verify get 3000 points from widget
    And user click on get 3000 points from widget
    And user verifies 7-Eleven Wallet bottom sheet with dismiss button and Get Started CTA
    Then user click on 7Eleven wallet and close the pop up
    Then verifies user is on manage wallet screen
    Then verifies user is on manage wallet screen
    Then user click on load with payment method
    Then user select the add payment method
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<cardZipCode>" "<cardHolderName>"
    And user load amount "$35" to the wallet and verify green toast message "$35 loaded to Wallet and you earned 3000"
    Then verifies user is on manage wallet screen
    And user click on back button in manage wallet screen
    And user verify 7-eleven wallet label with "$35" for already loaded wallet
    And user verify bentobox feed items
    And the user click on Start Free Trail
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And user validates horizontal swiping of Bentobox
    And user click on element "Gold Pass™ Perks"
    And verify CTA button try Free for 30days or get started
    And user clicks on back button of the Seven Eleven Gold pass page
    And user is on the home page validation
    And the user click on Delivery Deals
    And the user click back button from Deals
    And user navigates to order tab
    And user click on home page
    And the user click any item from Delivery Deals
    And user closes pdp page for homescreen
    And user navigates to order tab
    And user click on home page
    And user verify Scroll functionality for homescreen
    And user clicks on sparkle pass
    And user verifies that user is on New Sparkle Pass page with Try Free for 30 days CTA
    And user click on back in sparkle tile
    And user clicks on Scan, Pay, Go tile
    And the user verify Mobile Checkout page
    And user is on the home page validation
    And user verifies collection tiles on the homescreen
    Then user verifies scan,sip and score tile
    And user verifies all the CTA buttons


    Examples:
      | firstName | lastName | zipCode | country | cardNumber       | expiryDate | cvc | cardZipCode | cardHolderName |
      | Ikea      | Towner   | 30297   | US      | 4242424242424242 | 03/30      | 123 | 26369       | Stefan         |