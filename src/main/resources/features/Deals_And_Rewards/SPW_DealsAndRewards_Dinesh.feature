@DealsAndRewardsSpeedWay
Feature: Speedway Deals And Rewards

  @DIGIX-MAX-T7632 @DealsAndRewards @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7632_Sweepstakes Entry Points
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    And user click on Sweep stake Hero tile from homescreen
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweep stake Hero tile from Deals Screen
    And user open mobile browser and verify deeplink "<deeplink>"

    Examples:
      | mobileNumber |deeplink |  address |
      | 5550003617  | spw://dl/sweepstakes/sweepstakes-screen-4x/fifa_2026_p1  | 1395 Highway 411 Cartersville, GA, 30121|


  @DIGIX-MAX-T7633 @DealsAndRewards @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7633_Error Scenario - Not enough Points
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Purchase Sweepstake Tile
    And user increases 11 points by clicking on + icon to verify Not Enough Points
    And user select Purchase Sweepstake Tile
    And user enters number of "11" points by using keyboard to verify Not Enough Points
    And user verify after click on decrease icon from Sweepstakes details screen

    Examples:
      | mobileNumber |  address |
      | 5550003619   | 1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T7631 @DealsAndRewards @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7631_Error Scenario - Daily Limit Reached
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Purchase Sweepstake Tile
    And user increases 36 points by clicking on + icon to verify Daily Limit Reached
    And user select Purchase Sweepstake Tile
    And user enters number of "36" points by using keyboard to verify Daily Limit Reached
    And user verify after click on decrease icon from Sweepstakes details screen to verify Daily Limit Reached

    Examples:
      | mobileNumber |  address |
      | 5550003618   | 1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T7630 @DealsAndRewards @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7630_Verify the deeplink for Sweepstakes
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user open mobile browser and verify deeplink "<deeplink 1>"
    And user open mobile browser and verify deeplink "<deeplink 2>"

    Examples:
      | mobileNumber | deeplink 1 | deeplink 2  |  address |
      | 5550003620   | spw://dl/sweepstakes/sweepstakes-screen-4x/fifa_2026_p1_spw  |  spw://dl/sweepstakes/sweepstakes-screen-4x/monster_lowrider_spw | 1395 Highway 411 Cartersville, GA, 30121|


  @DIGIX-MAX-T7629 @DealsAndRewards @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7629_Verify the detail screen UI and functional elements (Purchase Only)
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Points Sweepstake Tile
    And user validate the purchase details on Speedway Sweepstakes details screen "<mobileNumber>"

    Examples:
      | mobileNumber | address |
      | 5550003621   | 1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T7628 @DealsAndRewards @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7628_Verify the detail screen UI and functional elements (Points Only)
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And user click on Sweepstake Hero tile
    And user select Purchase Sweepstake Tile
    And user validate the details on Speedway Sweepstakes details screen "<mobileNumber>"

    Examples:
      | mobileNumber | address |
      | 5550003622   | 1395 Highway 411 Cartersville, GA, 30121|

        ### Redeem Feature ###

  @DIGIX-MAX-T7636 @DealsAndRewards @RedeemTest @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7636_Active and Locked tiles in Reward Tiers
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And the user click on Redeem
    And user scroll down and verify Active and Locked tiles in Reward Tiers

    Examples:
      | mobileNumber |  address |
      | 5550003623   |  1395 Highway 411 Cartersville, GA, 30121|

  @DIGIX-MAX-T7634 @DealsAndRewards @RedeemTest @SweepstakesFeatureSpeedway
  Scenario Outline:DIGIX-MAX-T7634_Redeem Tab View When User Has More Points Than Highest Point Value
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    And user changed the location
    Then the user click on locate me button
    And user clicks on while using the app
    Then the user click on Deals And Rewards
    And user select the store "<address>" if not selected earlier
    And the user click on Redeem
    And user verify More Points Than Highest Point Value

    Examples:
      | mobileNumber |  address |
      | 5550003634   |  1395 Highway 411 Cartersville, GA, 30121|