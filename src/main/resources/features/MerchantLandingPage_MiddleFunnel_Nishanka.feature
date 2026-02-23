@MerchantLandingPage_MiddleFunnel
Feature: MLP Middle Funnel Module

#  Merged CANOWV2-T13495, CANOWV2-T13494 and CANOWV2-T13497 into one
  @CANOWV2-T13495 @CANOWV2-T13494 @CANOWV2-T13497
  Scenario Outline: CANOWV2-T13495_CANOWV2-T13494_CANOWV2-T13497_Verify that all New restaurants are appeared in results when user applies the New Filter
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user clicks on New Filter on the MLP page
    And user verifies New results are appeared with clear filter option
    And user clicks on New Filter on the MLP page
    Then user is on the home page validation
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user clicks on Deals Filter on the MLP page
    And user verifies New results are appeared with clear filter option
    And user verify promo details displayed when it is on deals filter on the MLP
    Then user clicks on Deals Filter on the MLP page
    And verify that deals filter is unselected
    Then user is on the home page validation
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user clicks on Price Filter on the MLP page
    Then Filter By Price bottomsheet will open with clear filter and apply option
    Then user verifies price options and also validate user can multi-select those options
    And user verifies New results are appeared with clear filter option


    Examples:
      | mobileNumber |
      | 5550005957   |



  @CANOWV2-T10173 @CANOWV2-T10172
  Scenario Outline: CANOWV2-T10173_Verify the New Icon for the Restaurant and new section added down for each Restaurant- MP Address only
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then user update the delivery address for "<deliveryAddress1>"
    And user verifies the MP homepage
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user swipe and go to cuisine "American" from carousel
    And user verifies New results are appeared with clear filter option
    And user swipe and go to cuisine "Dessert" from carousel
    And user verifies New results are appeared with clear filter option
    And user swipe and go to cuisine "Dessert" from carousel
    And user is on the home page validation
    Then user update the delivery address for "<deliveryAddress2>"
    And user verifies the address is unified address
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user swipe and go to cuisine "American" from carousel
    And user verifies New results are appeared with clear filter option
    And user swipe and go to cuisine "Asian" from carousel
    And user verifies New results are appeared with clear filter option
    And user swipe and go to cuisine "Indian" from carousel
    And user verifies New results are appeared with clear filter option



    Examples:
      | mobileNumber |    deliveryAddress1      |    deliveryAddress2               |
      | 5550005958   |5100 N 9th Ave, Pensacola | 15 W Crystal Lake St, Orlando, FL |