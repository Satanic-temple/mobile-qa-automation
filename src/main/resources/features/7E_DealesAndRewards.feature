@DealesAndRewardsSevenEleven
Feature: Deals And Rewards

  @DIGIX-T3361
  Scenario:DIGIX-T3361_[7E][Deals&Rewards][MAX-T2033] -  Verify bottom tab bar navigates to Deals & Rewards Hub
    Given the user logs in the app
    And user click on home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page

     #use 53.6037048,-113.5422232 as gpsLocation coordinates
  @DIGIX-T3355
  Scenario Outline:DIGIX-T3355_[7E][Deals&Rewards][CA][MAX-T6672] - Deals Screen - Select a Manual Store from Search with Postal Code
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then user enter store locator "T5X5X8" in the search bar and search
    Then the user click on the first address from suggestion
    Then the user select the store from the list
    And verify the Store address updated green toast message

    Examples:
      | mobileNumber |
      | 5550003379   |

    #use 40.7358601,-74.0566564 as gpsLocation coordinates
  @DIGIX-T3356
  Scenario Outline:DIGIX-T3356_[7E][Deals&Rewards][MAX-T6639] - Deals Screen - Select nearest store
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then the user select the store from the list
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Nearest Store' button
    And verify the Store address updated green toast message

    Examples:
      | mobileNumber |
      | 5550003488   |

    #use 39.17535136680418,-76.64784584492185 as gpsLocation coordinates
  @DIGIX-T3365
  Scenario Outline:DIGIX-T3365_[7E][Deals&Rewards][US][MAX-T6641] - Deals Screen - Select a Manual Store from Search with Zip
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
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
      | 5550003380   |

  @DIGIX-T3371
  Scenario Outline:DIGIX-T3371_[7E][Deals&Rewards][MAX-T6543] - Verify View Deals CTA on Points Bar navigates to Deals & Rewards Hub
    Given the user logs in with "<mobileNumber>"
    And user click on home page
    And user verify view deals button is displayed
    And user click on view deal in widget
    And verify the user is on Deals hub page
    Examples:
      | mobileNumber |
      | 5550003470   |

  @DIGIX-T3363
  Scenario Outline:DIGIX-T3363_[7E][Deals&Rewards][MAX-T6544] -Verify Redeem Now CTA on Points Bar navigates to Deals & Rewards Hub
    Given the user logs in with "<mobileNumber>"
    And user click on home page
    And user verify redeem now button is displayed
    And user click on redeem now button
    And verify the user is on Deals hub page

    Examples:
      | mobileNumber |
      | 5550003398   |

  @MAX-T7669
  Scenario Outline:MAX-T7669_[7E][Deals&Rewards] - Return Reward - Empty Flow
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    When the user clicks on User profile
    And verify user is on Mega menu screen
    And user scroll down to "Return Reward" be visible
    And user click on "Return Reward"
    And verify return reward error screen elements are displayed
    And user close the return reward screen

    Examples:
      | mobileNumber |
      | 5550005354   |

  @MAX-T6642 @StoreLocator
  Scenario Outline:MAX-T6642_[7E][Deals&Rewards] - Deals Screen - Select a Manual Store from Search with City Name
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then user enter store locator "<cityName>" in the search bar and search
    Then the user click on the first address from suggestion
    Then the user select the store from the list
    And verify the Store address updated green toast message

    Examples:
      | mobileNumber | cityName |
      | 5550005355   | Las Vegas, NV |

  @MAX-T6643 @StoreLocator
  Scenario Outline:MAX-T6643_[7E][Deals&Rewards] - Deals Screen - Select a Manual Store from Search with Location(Address)
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then user enter store locator "<address>" in the search bar and search
    Then the user click on the first address from suggestion
    Then the user select the store from the list
    And verify the Store address updated green toast message

    Examples:
      | mobileNumber | address |
      | 5550005356   | 3939 Stone Way N Seattle |