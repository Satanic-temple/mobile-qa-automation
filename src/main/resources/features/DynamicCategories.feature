@DynamicCategories
Feature: Dynamic Categories Module

  @DIGIX-T3712
  Scenario Outline: DIGIX-T3712_Verify the carousel fastest near you is displaying
    Given The app is launched
    And the user taps on ContinueAsGuest
    Then the guest user select delivery address for "<deliveryAddress1>"
    And user scroll to 'Fastest near you' section on homepage
    And dynamic categories appear after Fastest near you in home page
    And the user taps on Restaurants tab visible
    And user verify text "Fastest near you" is not displayed
    And the user scroll down
    And user verify text "Fastest near you" is not displayed
    And the user scroll down
    And user verify text "Fastest near you" is not displayed
    Then the user clicks on User profile
    And the Guest user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And user scroll to 'Fastest near you' section on homepage
    And dynamic categories appear after Fastest near you in home page
    And the user taps on Restaurants tab visible
    And user verify text "Fastest near you" is not displayed
    And the user scroll down
    And user verify text "Fastest near you" is not displayed
    And the user scroll down
    And user verify text "Fastest near you" is not displayed

    Examples:
      | mobileNumber | deliveryAddress1         |
      | 5550004584   | 3200 HACKBERRY RD Irving |


  @DIGIX-T3714
  Scenario Outline: DIGIX-T3714_Verify display of New vertical Dynamic categories
    Given The app is launched
    And the user taps on ContinueAsGuest
    Then the guest user select delivery address for "<deliveryAddress1>"
    And user scroll to 'Fastest near you' section on homepage
    And the user scroll down
    And the user counts dynamic categories on home page for normal address
    Then the user clicks on User profile
    And the Guest user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then user update the delivery address "33126"
    And user scroll to 'Fastest near you' section on homepage
    And the user scroll down
    And the user counts dynamic categories on home page for normal address

    Examples:
      | mobileNumber | deliveryAddress1         | deliveryAddress2          |
      | 5550004585   | 3200 HACKBERRY RD Irving | 5100 N 9th Ave, Pensacola |

  @DIGIX-T3706
  Scenario Outline: DIGIX-T3706_Verify existing merchant tile is displaying in VLP
    Given the user logs in with "<mobileNumber>"
    And the user taps on Restaurants tab visible
    And the user scroll down
    And the user scroll down
    #And the user scroll down
    And user verify restaurants ETA,distance in the Restaurant page and clicks
    And verify user is on the restaurant menu listing page
    And click on back arrow from restaurant page
    And user click on home page
    And user verify restaurants ETA and distance in the Home page

    Examples:
      | mobileNumber |
      | 5550004588   |

  @DIGIX-T3713
  Scenario Outline: DIGIX-T3713_Verify display of Dynamic categories in Home and restaurant page
    Given The app is launched
    And the user taps on ContinueAsGuest
    Then the guest user select delivery address for "<deliveryAddress1>"
    And user scroll to 'Fastest near you' section on homepage
    And dynamic categories appear after Fastest near you in home page
    And user swipe horizontally in dynamic categories
    And user clicks on view all in Dynamic Category and views all restaurants
    And back arrow is clicked
    Then the user clicks on User profile
    And the Guest user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And user scroll to 'Fastest near you' section on homepage
    And dynamic categories appear after Fastest near you in home page
    And user swipe horizontally in dynamic categories
    And user clicks on view all in Dynamic Category and views all restaurants

    Examples:
      | mobileNumber | deliveryAddress1         |  |
      | 5550004587   | 3200 HACKBERRY RD Irving |  |

  @DIGIX-T3651
  Scenario Outline: DIGIX-T3651_Verify that Nudge rotation stops immediately If the user taps/clicks/starts typing in the search bar( Need to show)
    Given the user logs in with "<mobileNumber>"
    And user navigates to 7-Eleven tab
    And Search 7-Eleven is displayed in the search bar
    And user validate dynamic search suggestion on search bar
    And the user gets the "loyalty_id" from Cart API response for "<mobileNumber>"
    And user verifies dynamic search terms from API "<mobileNumber>", "loyalty_id", "<lat>", "<lon>", "<storeCategory>", "<verticalId>", "<storeId>", "<state>", "<city>", "<country>"
    And user taps on search bar
    And user validate dynamic search suggestion stopped on search bar

    Examples:
      | mobileNumber | storeId |  | country |  | lat        | lon         | storeCategory | verticalId                           | state | city    |
      | 5550004586   | 21744   |  | US      |  | 28.5144145 | -81.3776219 | 7now          | b82ca696-484c-3af6-a114-9a2755a5ea23 | FL    | Orlando |

  @DIGIX-T3704
  Scenario Outline: DIGIX-T3704_Verify that Nudg terms are Unique per session/view — no repetitions in one cycle. Shuffled or ordered by rank (optional)
    Given the user logs in with "<mobileNumber>"
    And user navigates to 7-Eleven tab
    And Search 7-Eleven is displayed in the search bar
    And user validate dynamic search suggestion on search bar
    And the user gets the "loyalty_id" from Cart API response for "<mobileNumber>"
    And user verifies dynamic search terms from API "<mobileNumber>", "loyalty_id", "<lat>", "<lon>", "<storeCategory>", "<verticalId>", "<storeId>", "<state>", "<city>", "<country>"
    And verify dynamic terms are not repeated in one cycle

    Examples:
      | mobileNumber | storeId |  | country |  | lat        | lon         | storeCategory | verticalId                           | state | city    |
      | 5550004589   | 21744   |  | US      |  | 28.5144145 | -81.3776219 | 7now          | b82ca696-484c-3af6-a114-9a2755a5ea23 | FL    | Orlando |





