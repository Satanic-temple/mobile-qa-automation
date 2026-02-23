@Login7Now7Eleven @FullTestSuiteRun
Feature: Login 7Now & 7Eleven Functionality

  @DIGIX-T1566 @Login7ElevenSwitch7Now
  Scenario Outline: DIGIX-T1566_[US][Login] Validate that user cart is persisted for [7E App User > Sign In to 7N App First Time]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And the user verifies cart is not empty
    And user validate details for Cart screen
    And the user closes the cart
    And the user go back to previous page
    And verify user is on the home page
    And the user logs out from the user profile

    When user launches sevenNow app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    Examples:
      | mobileNumber |
      | 5550000510   |

  @DIGIX-T1565 @Login7NowSwitch7Eleven
  Scenario Outline: DIGIX-T1565_[US][Login] Validate that user cart is persisted for [7N App User > Sign In to 7E App First Time]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Snacks" subcategory
    When the user taps on category "Dips"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And the user verifies cart is not empty
    And user validate details for Cart screen
    And the user closes the cart
    And the user go back to previous page
    And verify user is on the home page
    And the user logs out from the user profile

    And user launches sevenEleven app
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And verify user is on the home page
    And user navigates to order tab
#    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    Examples:
      | mobileNumber |
      | 5550000510   |

  @DIGIX-T1750 @Login7ElevenSwitch7Now
  Scenario Outline: DIGIX-T1750_[US][Login] Verify that User is not prompted to add Delivery/pickup address while signing in for this case [7E app user > Has not been to Order Tab before > Using 7N app first time]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And Verify that the app prompts the user to add the address before proceeding to the home page
    Then user adds the delivery address for "39216"
    And user gets the delivery address
    And the user deletes the existing cart for "<mobileNumber>"
    And the user logs out from the app
    When user launches sevenNow app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user should see the added address
    And User search for "Pizza" by using search type "Keyword"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page

    Examples:
      | mobileNumber | email                      | firstName | lastName  | zipCode | country |
      | 5550004247   | 5550004247@tcstestmail.com | Josephine | Daugherty | 30297   | US      |

  @DIGIX-T1753  @Login7NowSwitch7Eleven
  Scenario Outline: DIGIX-T1753_[US][Login] Verify that User is not prompted to add Delivery/pickup address while signing in for this case [7N app user > Has not been to Order Tab before > Using 7E app first time]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    And Verify that the app prompts the user to add the address before proceeding to the home page
#    Then user adds the delivery address for "39216"
    Then user update the delivery address "39216"
    And user gets the delivery address
    And the user deletes the existing cart for "<mobileNumber>"
    And the user logs out from the app
    And user launches sevenEleven app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
#    Then user should see the added address
#    And user adds one product to cart

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country |
      | 5550005341   | 5341@testmail.com | Kirk      | Scot     | 30297   | US      |

  @DIGIX-T1594 @Login7ElevenSwitch7Now
  Scenario Outline: DIGIX-T1594_Verify a 7-Eleven registered User is prompted to add Delivery/pickup while login to 7 NOW for the 1st time.
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    Then verify home page
    And Application will prompt to add the address
    When user launches sevenNow app
    And the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And Verify that the app prompts the user to add the address before proceeding to the home page
    Then user adds the delivery address for "39216"
    Then verify user is on the home page

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country |
      | 5550004246   | 5550004246@tcstestmail.com | Scotty    | Henry    | 30297   | US      |




