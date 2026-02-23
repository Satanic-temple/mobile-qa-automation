@DealesAndRewardsSpeedWay
Feature: Deals And Rewards

  @DIGIX-T3474
  Scenario Outline:DIGIX-T3474_[Speedway][Deals&Rewards][MAX-T2033] - Verify bottom tab bar navigates to Deals & Rewards Hub
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page

    Examples:
      | mobileNumber |
      | 5550003513  |

  #use 39.17535136680418,-76.64784584492185 cordinates to execute the script
  @DIGIX-T3470
  Scenario Outline:DIGIX-T3470_[Speedway][Deals&Rewards][MAX-T6639] - Deals Screen - Select nearest store
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then the user select the store from the list
    And verify the Store address updated green toast message
    And verify the user is on Deals hub page
    Then user click on home page
    Then verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And the user click on 'Nearest Store' button
    And verify the Store address updated green toast message

    Examples:
      | mobileNumber |
      | 5550003590   |

    #use 39.17535136680418,-76.64784584492185 cordinates to execute the script
  @DIGIX-T3477
  Scenario Outline:DIGIX-T3477_[Speedway][Deals&Rewards][US][MAX-T6641] - Deals Screen - Select a Manual Store from Search with Zip
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    Then the user click on Deals And Rewards
    Then user click on home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then user enter store locator "22314" in the search bar and search
    Then the user click on the first address from suggestion
    Then the user select the store from the list
    And verify the Store address updated green toast message

    Examples:
      | mobileNumber |
      | 5550003591   |

     #use 42.308231,-83.01641529999999 cordinates to execute the script
  @DIGIX-T3469
  Scenario Outline:DIGIX-T3469_[Speedway][Deals&Rewards][CA][MAX-T6672] - Deals Screen - Select a Manual Store from Search with Postal Code
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then user enter store locator "48662" in the search bar and search
    Then the user click on the first address from suggestion
    Then the user select the store from the list
    And verify the Store address updated green toast message

    Examples:
      | mobileNumber |
      | 5550003589   |


  @DIGIX-T3480
  Scenario Outline:DIGIX-T3480_[Speedway][Deals&Rewards][MAX-T6543] - Verify View Deals CTA on Points Bar navigates to Deals & Rewards Hub
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    And user click on home page
    And user verify view deals button is displayed
    And user click on view deal in widget
    And verify the user is on Deals hub page

    Examples:
      | mobileNumber |
      | 5550003588   |

  @DIGIX-T3475
  Scenario Outline:DIGIX-T3475_[Speedway][Deals&Rewards][MAX-T6544] - Verify Redeem Now CTA on Points Bar navigates to Deals & Rewards Hub
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    And user click on home page
    And verify user is on the home page
    And user verify redeem now button is displayed
    And user click on redeem now button
    And verify the user is on Deals hub page

    Examples:
      | mobileNumber |
      | 5550003592  |
