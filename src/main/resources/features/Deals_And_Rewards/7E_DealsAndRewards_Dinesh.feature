@DealsAndRewards17Feb
Feature: Deals And Rewards

  @DIGIX-MAX-T6699 @DealsAndRewards
  Scenario Outline:DIGIX-MAX-T6699_Sweepstakes Entry Points
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user click on Sweep stake Hero tile from homescreen
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweep stake Hero tile from Deals Screen
    And user open mobile browser and verify deeplink "<deeplink>"

    Examples:
      | mobileNumber | deeplink | address |
      | 5550005352   |  sei://dl/sweepstakes/sweepstakes-screen-4x/fifa_2026_p1  | 1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T6700 @DealsAndRewards
  Scenario Outline:DIGIX-MAX-T6700_Error Scenario - Not enough Points
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Purchase Sweepstake Tile
    And user increases 30 points by clicking on + icon to verify Not Enough Points
    And user select Purchase Sweepstake Tile
    And user enters number of "30" points by using keyboard to verify Not Enough Points
    And user verify after click on decrease icon from Sweepstakes details screen

    Examples:
      | mobileNumber | address |
      | 5550005349   |1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T2341 @DealsAndRewards
  Scenario Outline:DIGIX-MAX-T2341_Error Scenario - Daily Limit Reached
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Purchase Sweepstake Tile
    And user increases 36 points by clicking on + icon to verify Daily Limit Reached
    And user select Purchase Sweepstake Tile
    And user enters number of "36" points by using keyboard to verify Daily Limit Reached
    And user verify after click on decrease icon from Sweepstakes details screen to verify Daily Limit Reached

    Examples:
      | mobileNumber | address |
      | 5550005348   | 1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T2338 @DealsAndRewards
  Scenario Outline:DIGIX-MAX-T2338_Verify the deeplink for Sweepstakes
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user open mobile browser and verify deeplink "<deeplink 1>"
    And user open mobile browser and verify deeplink "<deeplink 2>"
    And user open mobile browser and verify deeplink "<deeplink 3>"

    Examples:
      | mobileNumber | deeplink 1 | deeplink 2 | deeplink 3 | address |
      | 5550001744   | sei://dl/sweepstakes/sweepstakes-screen-4x/fifa_2026_p1  |  sei://dl/sweepstakes/sweepstakes-screen-4x/monster_lowrider |  sei://dl/sweepstakes/sweepstakes-screen-4x/500_fuel_giftcard |1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T2337 @DealsAndRewards @apiUI
  Scenario Outline:DIGIX-MAX-T2337_Verify the detail screen UI and functional elements (Purchase Only)
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Points Sweepstake Tile
    And user validate the purchase details on Sweepstakes details screen "<mobileNumber>"

    Examples:
      | mobileNumber | address |
      | 5550005353   | 1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T2336 @DealsAndRewards @apiUI
  Scenario Outline:DIGIX-MAX-T2336_Verify the detail screen UI and functional elements (Points Only)
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Purchase Sweepstake Tile
    And user validate the details on Sweepstakes details screen "<mobileNumber>"

    Examples:
      | mobileNumber | address |
      | 5550005354   | 1395 Highway 411 Cartersville, GA, 30121|


    ### Redeem Feature ###

  @DIGIX-MAX-T6956 @DealsAndRewards
  Scenario Outline:DIGIX-MAX-T6956_Active and Locked tiles in Reward Tiers
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And the user click on Redeem
    And user scroll down and verify Active and Locked tiles in Reward Tiers

    Examples:
      | mobileNumber |  address |
      | 5550005355   |  1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T6954 @DealsAndRewards
  Scenario Outline:DIGIX-MAX-T6954_Redeem Tab View When User Has More Points Than Highest Point Value
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And user changed the location
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And the user click on Redeem
    And user verify More Points Than Highest Point Value

    Examples:
      | mobileNumber |  address |
      | 5550005357   |  1395 Highway 411 Cartersville, GA, 30121|