@Barcode
Feature:  BarCode

  @DIGIX-T3826 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3826_Validate Wallet Component When the wallet is disabled for the account.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user validates yellow banner as wallet is disabled for security purposes
    And user validates "Disabled" text inside the wallet as wallet is disabled

    Examples:
      | mobileNumber |
      | 5550005072   |

  @DIGIX-T3822 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3822_ Validate Scan & Pay Only tab in Barcode Screen After Clicking Show Barcode Icon from Home screen - Wallet Enabled
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user clicks on close button of barcode page
    And user click on Show Barcode
    And user validates landing on "Scan & Pay" tab by default when wallet is created for the account
    And user validate close button on top of barcode page
    And user clicks on close button of barcode page

    Examples:
      | mobileNumber |
      | 5550005073   |


  @DIGIX-T3824 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3824_ Validate Wallet Component When there is no wallet created for the account.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user validates presence of wallet below the points with "zero dollar" amount
    And user click on wallet and navigate to manage wallet screen

    Examples:
      | mobileNumber |
      | 5550004703   |

  @DIGIX-T3825 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3825_ Validate Wallet Component When there is wallet created for the account.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user clicks on close button of barcode page
    And user click on Show Barcode
    And user validates landing on "Scan & Pay" tab by default when wallet is created for the account
    And user validates presence of wallet below the points with "greater than one dollar" amount
    And user click on wallet and navigate to manage wallet screen
    And user click on auto reload in manage wallet screen

    Examples:
      | mobileNumber |
      | 5550004701   |


  @DIGIX-T3823 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3823_  Validate Scan Only tab in Barcode Screen After Clicking Show Barcode Icon from Home screen - No Wallet user
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user validates presence of wallet below the points with "zero dollar" amount
    And user try to click on "Scan & Pay" button and validate unable to navigate to "Scan & Pay" tab
    And user validate close button on top of barcode page
    And user clicks on close button of barcode page

    Examples:
      | mobileNumber |
      | 5550004702   |





  @DIGIX-T3817 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3817_ Validate Points Component in barcode screen.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user click on points card in Barcode screen

    Examples:
      | mobileNumber |
      |5550005291   |

  @DIGIX-T3505
  Scenario Outline: DIGIX-T3505_ Validate the alert message when user is in 7-Eleven Wallet not supported location.
    Given the user logs in with "<mobileNumber>"
    And user click on Show Barcode
    And user verifies yellow banner wallet not supported at this location
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user click on "Scan & Pay" button
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet

    Examples:
      | mobileNumber |
      | 5550004622   |


  @DIGIX-T3818 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3818_  Validate Scan Only tab in Barcode Screen After Clicking Show Barcode Icon from Home screen - Wallet Enabled
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user clicks on close button of barcode page
    And user click on Show Barcode
    And user validates landing on "Scan & Pay" tab by default when wallet is created for the account
    And user click on "Scan Only" button
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user validate close button on top of barcode page
    And user clicks on close button of barcode page

    Examples:
      | mobileNumber |
      | 5550005294   |





  @DIGIX-T3828 @BarcodeneedLoc
  Scenario Outline: DIGIX-T3828_ Validate all the barcode entry points..
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user clicks on close button of barcode page
    And user click on barcode floating screen in homescreen
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user clicks on close button of barcode page
    And user clicks on Deals & Rewards tab
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then user enter store locator "22314" in the search bar and search
    Then the user click on the first address from suggestion
    Then the user select the store from the list
    And user select any deals item in Deals & Rewards tab
    And user validates landing on "Scan Only" tab by default when wallet is disabled or not enabled yet
    And user clicks on close button of barcode page

    Examples:
      | mobileNumber |
      | 5550004752   |


  @DIGIX-T3829
  Scenario Outline: DIGIX-T3829_ Validate the barcode screen as Canada User but device location is US.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user clicks on close button of barcode page
    And user click on Show Barcode
   And user verifies welcome to us as a canada user
    And user click on "change country" CTA in welcome to Us as a Canada user page
    And user click on Show Barcode
    And user click on "cancel CTA" in welcome to us as a canada user page

    Examples:
      | mobileNumber |
      | 5550005275   |


  @DIGIX-T7597 @BarcodeCanada
  Scenario Outline: DIGIX-T7597_  Validate the barcode screen as US User but device location is Canada.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Show Barcode
    And user verifies welcome to canada  as a us user
    And user click on "change country" CTA in welcome to Canada as a user page
    And user click on Show Barcode
    And user click on "cancel CTA" in welcome to Canada as a user user page

    Examples:
      | mobileNumber |
      | 5550005274   |