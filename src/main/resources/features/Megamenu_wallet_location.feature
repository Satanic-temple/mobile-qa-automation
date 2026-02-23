@OctoberDevelopment  @Walletlocation

# Don't alter the tag "Walletlocation' as its needed to run location specific cases
@Walletlocation

Feature: MegaMenu_Wallet_location


  @DIGIX-T2967--allowWhileUsingApp
  Scenario Outline: DIGIX-T2967_Verify Load Cash out of store bottom sheet if the user's location not in wallet supported region.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    And verify user is on the home page
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user click on Load cash
    Then user validate load cash screen

    Examples:
      | mobileNumber |
      | 5550001665   |

  #Below Test Case is applicable for 7Eleven IOS only
  @DIGIX-T2966-allowWhileUsingApp   @Megamenu_Wallet7ElevenIOS
  Scenario Outline: DIGIX-T2966_Verify Load Cash bottom sheet if the user's location is in wallet supported region.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    And verify user is on the home page
    Then the user clicks on User profile
    And the user click on Present Location Test link
    Then user enter Cash Back StoreId"<CashbackStoreId>"
    And the user click on back button on profile page
    And the user waits for "2" seconds
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user click on Load cash
    Then user validate load cash screen with supported region

    Examples:
      | mobileNumber | CashbackStoreId |
      | 5550001666   | 35334           |


  #Below Test Case is applicable for 7Eleven IOS only
  @DIGIX-T2968-allowWhileUsingApp @Megamenu_Wallet7ElevenIOS
  Scenario Outline: DIGIX-T2968_Verify display of Wallet not supported banner in payments screen, if active Wallet user not in wallet supported region
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow while using app" for location popup
    And verify user is on the home page
    And the user clicks on User profile
    And the user click on Present Location Test link
    Then user enter Cash Back StoreId"<CashbackStoreId>"
    And the user click on back button on profile page
#    And the user clicks on User profile
#    And click on Payment Methods
#    Then verify wallet not supported banner
    And user kills app
    And user relaunch app
#    Then user login to app if login screen appeared
    And the user clicks on User profile
    And click on Payment Methods
    Then verify wallet not supported banner


    Examples:
      | mobileNumber | CashbackStoreId |
      | 5550001661   | 36819           |

