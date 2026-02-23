###  @7NowSearch tag is used to run in 7Now app and @7ElevenSearch is used to run in 7Eleven app
Feature: Search Module
  ###7Now
  @DIGIX-T2646 @7NowSearch
  Scenario Outline: DIGIX-T2646N_Verify Search bar in various pages in Unified Experience
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "<deliveryAddress>"
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "water" by using search type "Keyword"
    And user waits explicitly 5 seconds max for element "7-Eleven" to appear
    And the user validates "7-Eleven" text is present on the page
    And the user validates "Sparkling|7-Select Water|Mineral Water|Vitamin Water|aqua|Pure" text is present on the page
    And the user validates "BOTTLED WATER|Bottled Water|Dasani Water|Vitamin Water" text is present on the page
    And user scroll to "The Juicy Burgers & Wings"
    And the user validates "The Juicy Burgers & Wings|Red Robin|Little Curry House|Firebirds Wood Fried Grill" text is present on the page
    And user close search view
    And User search for "Chips" by using search type "Popular"
    And the user validates "7-Eleven" text is present on the page
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Pita Chips|Fries|Pringles|Chip" text is present on the page
    And user scroll to "California Pizza Kitchen"
    And the user validates "California Pizza Kitchen|The Juicy Burgers & Wings|Red Robin|Little Curry House|Firebirds Wood Fried Grill" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    Then the user taps on "Restaurants" icon in footer navigation bar
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "burger" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Hennesy Burger|Diablo Burger|Hangover Burger|Kaboom Burger|Chicken Burger|Hamburger|Bacon Cheeseburger|Smokehouse Burger|Durango Burger" text is present on the page
    And user scroll to "The Juicy Burgers & Wings"
    And the user validates "California Pizza Kitchen|The Juicy Burgers & Wings|Red Robin|Little Curry House|Firebirds Wood Fried Grill" text is present on the page
    And user close search view
    And User search for "Chicken" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Chicken Sandwich|BBQ Sandwich|Fried Chicken|Spicy Chicken|Chicken | Chicken" text is present on the page
    And user scroll to "The Juicy Burgers & Wings"
    And the user validates "California Pizza Kitchen|The Juicy Burgers & Wings|Red Robin|Little Curry HouseFirebirds Wood Fried Grill" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "Buca di Beppo" by using search type "Keyword"
    And the user taps on restaurant name "Buca di Beppo"
    And user taps on "View Store" item present in "Buca di Beppo" screen if exists
    When user taps on search bar within Restaurant
    Then user validates popular search is not visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "chicken" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Spicy chicken|Chicken Limone|Chicken | chicken" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is not visible
    And user validates recent search is not visible
    And user verifies "burger" is not present in the recent search list
    And user close search view
    And click on back arrow from restaurant page
    And user close search view
    And user close search view if present
    Then the user taps on "7-Eleven" icon in footer navigation bar
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "water" by using search type "Keyword"
    And the user validates "Sparkling|7-Select Water|7-Select Skyra|Mineral Water|Bottled Water|Vitamin Water|aqua|Pure" text is present on the page
    And user close search view
    And User search for "Chips" by using search type "Popular"
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip|Sun Chips" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And user click on home page
    Then the user taps on User profile
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is visible
    And user verifies "water" is present in the recent search list
    And user close search view
    And User search for "Chips" by using search type "Popular"
    And the user validates "7-Eleven" text is present on the screen
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip|Sun Chips|Pita Chips" text is present on the page
    And user scroll to "California Pizza Kitchen"
    And the user validates "California Pizza Kitchen|The Juicy Burgers & Wings|Red Robin|Little Curry House|Firebirds Wood Fried Grill" text is present on the page
    And user close search view
    And User search for "coffee" by using search type "Keyword"
    And the user validates "7-Eleven" text is present on the screen
    And the user validates "Frappuccino|Starbucks|coffee|Cappuccino|Large Coffee|Small Coffee|Medium Coffee|Blend|Reserve Colombian|Ice Coffee|Iced Coffee|Brew Coffee|Brewed Coffee" text is present on the page
    And user scroll to "California Pizza Kitchen"
    And the user validates "California Pizza Kitchen|The Juicy Burgers & Wings|Red Robin|Little Curry House|Firebirds Wood Fried Grill" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is visible
    And user verifies "water" is present in the recent search list
    And user verifies "coffee" is present in the recent search list
    And user close search view
    Then the user taps on "Restaurants" icon in footer navigation bar
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "coffee" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Frappuccino|Starbucks|coffee|Cappuccino|Large Coffee|Small Coffee|Medium Coffee|Blend|Reserve Colombian|Ice Coffee|Iced Coffee|Brew Coffee|Brewed Coffee" text is present on the page
    And user scroll to "Caramelo Bake House"
    And the user validates "Caramelo Bake House" text is present on the screen
    And user close search view
    And User search for "Chicken" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Chicken Sandwich|BBQ Sandwich|Fried Chicken|Spicy Chicken|Chicken Zinger|Chicken | Chicken" text is present on the page
    And user scroll to "The Juicy Burgers & Wings"
    And the user validates "California Pizza Kitchen|The Juicy Burgers & Wings|Red Robin|Little Curry House|Firebirds Wood Fried Grill" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is not visible
    And user verifies "water" is not present in the recent search list
    And user verifies "coffee" is not present in the recent search list
    And user close search view
    And User search for "California Pizza Kitchen" by using search type "Keyword"
    And the user taps on restaurant name "California Pizza Kitchen"
    And user taps on "View Store" item present in "California Pizza Kitchen" screen if exists
    When user taps on search bar within Restaurant
    Then user validates popular search is not visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "pasta" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates " Pasta|Pasta " text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is not visible
    And user validates recent search is not visible
    And user verifies "water" is not present in the recent search list
    And user verifies "coffee" is not present in the recent search list
    And user verifies "pasta" is not present in the recent search list
    And user close search view
    And click on back arrow from restaurant page
    And user close search view
    And user close search view if present
    Then the user taps on "7-Eleven" icon in footer navigation bar
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is visible
    And user verifies "water" is present in the recent search list
    And user verifies "coffee" is not present in the recent search list
    And user close search view
    And User search for "Ice Cream" by using search type "Popular"
    And the user validates "Haagen Dazs| Ice cream|Ice cream |Oreo|Ben & Jerry|SNICKERS|Sandwich|Vanilla" text is present on the page
    And user close search view
    And User search for "coffee" by using search type "Keyword"
    And the user validates "Frappuccino|Starbucks|coffee|Cappuccino|Large Coffee|Small Coffee|Medium Coffee|Blend|Reserve Colombian|Ice Coffee|Iced Coffee|Brew Coffee|Brewed Coffee" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is visible
    And user verifies "water" is present in the recent search list
    And user verifies "coffee" is present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                   |
      | 5550001716   | 21744   | 15 W Crystal Lake St, Orlando, FL |

  ###7Eleven
  @DIGIX-T2646 @7ElevenSearch
  Scenario Outline: DIGIX-T2646E_Verify Search bar in various pages in Unified Experience
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is not visible
    And user close search view
    And User search for "soda" by using search type "Keyword"
    And the user validates "7-Eleven" text is present on the screen
    And the user validates "Dew|Coca Cola|Soft Drink|Fanta| soda|Pepsi|Ginger Ale" text is present on the page
    And the user validates "Toast Test store for QA Automation" text is present on the screen
    And user close search view
    And User search for "Chips" by using search type "Popular"
    And the user validates "7-Eleven" text is present on the page
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Pita Chips|Fries|Pringles|Chip" text is present on the page
    And the user validates "Mr Beast Burger" text is present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is visible
    And user verifies "soda" is present in the recent search list
    And user close search view
    And User search for "Toast Test store for QA Automation" by using search type "Keyword"
    And the user taps on restaurant name "Toast Test store for QA Automation"
    And user taps on "View Store" item present in "Toast Test store for QA Automation" screen if exists
    When user taps on search bar within Restaurant
    Then user validates popular search is not visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "soda" by using search type "Keyword"
    And the user validates "|Ginger Ale soda|soda |Pepsi|coke|Fanta|sprite" text is present on the page
    And the user validates "7-Eleven" text is not present in the PLP view
    When user taps on search bar within Restaurant
    And user validates popular search is not visible
    And user validates recent search is not visible
    And user verifies "soda" is not present in the recent search list
    And user close search view
    And click on back arrow from restaurant page
    And user close search view
    And user close search view if present
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                   |
      | 5550001716   | 21744   | 15 W Crystal Lake St, Orlando, FL |

  ###7Now only
  @DIGIX-T2647 @7NowSearch
  Scenario Outline: DIGIX-T2647N_Verify Search bar in various pages in MP only experience
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "<deliveryAddress>"
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "limone" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Buca di Beppo" text is present on the page
    And the user validates "Chicken Limone" text is present on the page
    And user close search view
    And User search for "Chicken" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Grilled Chicken|Spicy Chicken|BBQ Sandwich|Chicken Limone| Chicken|Chicken " text is present on the page
    And the user validates "Buca di Beppo" text is present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    Then the user taps on "Restaurants" icon in footer navigation bar
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "limone" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Buca di Beppo" text is present on the page
    And the user validates "Chicken Limone" text is present on the page
    And user close search view
    And User search for "Chicken" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Grilled Chicken|Spicy Chicken|BBQ Sandwich|Chicken Limone| Chicken|Chicken " text is present on the page
    And the user validates "Buca di Beppo" text is present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "Buca di Beppo" by using search type "Keyword"
    And the user taps on restaurant name "Buca di Beppo"
    And user taps on "View Store" item present in "Buca di Beppo" screen if exists
    When user taps on search bar within Restaurant
    Then user validates popular search is not visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "bread" by using search type "Keyword"
    And the user validates "Garlic Bread" text is present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is not visible
    And user validates recent search is not visible
    And user verifies "bread" is not present in the recent search list
    And user close search view
    And click on back arrow from restaurant page
    And user close search view
    And user close search view if present
    And user click on home page
    Then the user taps on User profile
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is not visible
    And user verifies "limone" is not present in the recent search list
    And user close search view
    And User search for "limone" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Buca di Beppo" text is present on the page
    And the user validates "Chicken Limone" text is present on the page
    And user close search view
    And User search for "Chicken" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Grilled Chicken|Spicy Chicken|BBQ Sandwich|Chicken Limone| Chicken|Chicken " text is present on the page
    And the user validates "Buca di Beppo" text is present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is not visible
    And user verifies "limone" is not present in the recent search list
    And user verifies "bread" is not present in the recent search list
    And user close search view
    Then the user taps on "Restaurants" icon in footer navigation bar
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "limone" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Buca di Beppo" text is present on the page
    And the user validates "Chicken Limone" text is present on the page
    And user close search view
    And User search for "Chicken" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Grilled Chicken|Spicy Chicken|BBQ Sandwich|Chicken Limone| Chicken|Chicken " text is present on the page
    And the user validates "Buca di Beppo" text is present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is not visible
    And user verifies "limone" is not present in the recent search list
    And user verifies "bread" is not present in the recent search list
    And user close search view
    And User search for "Buca di Beppo" by using search type "Keyword"
    And the user taps on restaurant name "Buca di Beppo"
    And user taps on "View Store" item present in "Buca di Beppo" screen if exists
    When user taps on search bar within Restaurant
    Then user validates popular search is not visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "limone" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Chicken Limone" text is present on the page
    And user close search view
    When user taps on search bar
    And user validates popular search is not visible
    And user validates recent search is not visible
    And user verifies "limone" is not present in the recent search list
    And user verifies "bread" is not present in the recent search list
    And user close search view
    And click on back arrow from restaurant page
    And user close search view
    And user close search view if present
    And the user logs out from the app

    Examples:
      | mobileNumber | deliveryAddress           | storeId |
      | 5550001717   | 5100 N 9th Ave, Pensacola | 32504   |

  ###7Now
  @DIGIX-T2648 @7NowSearch
  Scenario Outline: DIGIX-T2648N_Verify Search Bar in various pages in Conv only experience
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "<deliveryAddress>"
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "water" by using search type "Keyword"
    And the user validates "Sparkling|7-Select Water|Mineral Water|Vitamin Water|aqua|Pure" text is present on the page
    And the user validates "7-Eleven" text is not present on the screen
    And user close search view
    And User search for "Chips" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip" text is present on the page
    And the user validates "Just Fried" text is not present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    Then the user taps on User profile
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    When user taps on search bar
    And user validates popular search is visible
#    And user validates recent search is visible
#    And user verifies "water" is present in the recent search list
    And user close search view
    And User search for "coffee" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Frappuccino|Starbucks|coffee|Cappuccino|Large Coffee|Small Coffee|Medium Coffee|Blend|Reserve Colombian" text is present on the page
    And the user validates "Caramelo Bake House" text is not present on the screen
    And user close search view
    And User search for "Chips" by using search type "Popular"
    And the user validates "7-Eleven" text is not present on the screen
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip" text is present on the page
    And the user validates "Just Fried" text is not present on the screen
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is visible
    And user verifies "water" is present in the recent search list
    And user verifies "coffee" is present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | deliveryAddress                          | storeId |
      | 5550001718   | 1401 N Shoreline blvd, Mountain view, CA | 33660   |

  ###7Eleven
  @DIGIX-T2648 @7ElevenSearch
  Scenario Outline: DIGIX-T2648E_Verify Search Bar in various pages in Conv only experience
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is not visible
    And user close search view
    And User search for "coffee" by using search type "Keyword"
    And the user validates "7-Eleven" text is not present in the PLP view
    And the user validates "Frappuccino" text is present on the screen
    And the user validates "Caramelo Bake House" text is not present in the PLP view
    And user close search view
    And User search for "Chips" by using search type "Popular"
    And the user validates "7-Eleven" text is not present in the PLP view
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip" text is present on the page
    And the user validates "Just Fried" text is not present in the PLP view
    And user close search view
    When user taps on search bar
    And user validates popular search is visible
    And user validates recent search is visible
    And user verifies "coffee" is present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | deliveryAddress                          | storeId |
      | 5550001718   | 1401 N Shoreline blvd, Mountain view, CA | 33660   |

  ###7Now
  @DIGIX-T2649 @7NowSearch
  Scenario Outline: DIGIX-T2649N_Verify Search Bar in Canada address
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "<address>"
    And user taps on search bar
    Then user validates recent search is not visible
    And user validates popular search is visible
    And User search for "coffee" by using search type "Keyword"
    And the user validates "Frappuccino|Starbucks|coffee|Cappuccino|Large Coffee|Small Coffee|Medium Coffee|Blend|Reserve Colombian" text is present on the page
    And the user validates "7-Eleven" text is not present on the screen
    And user close search view
    And user taps on search bar
    Then user validates recent search is not visible
    And user validates popular search is visible
    And user close search view
    Then the user taps on User profile
    Then the user taps on SignInOrRegister from guest user
    Then the user logs in the app using "<mobileNumber>"
    Then user select the pickup store "<storeId>"
    And User search for "Chips" by using search type "Popular"
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip|Ruffles|Lay" text is present on the page
    And the user validates "7-Eleven" text is not present on the screen
    And user close search view
    And user taps on search bar
    Then user verifies "water" is not present in the recent search list
    Then user verifies "coffee" is present in the recent search list
    And user close search view
    And User search for "water" by using search type "Keyword"
    And user close search view
    And user taps on search bar
    Then user verifies "water" is present in the recent search list
    Then user verifies "coffee" is present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | address                      |
      | 5550001755   | 32107   | 1250 Middleton way Vernon BC |

  ###7Eleven
  @DIGIX-T2649 @7ElevenSearch
  Scenario Outline: DIGIX-T2649E_Verify Search Bar in Canada address
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<storeId>"
    And User search for "Chips" by using search type "Popular"
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip|Ruffles|Lay" text is present on the page
    And the user validates "7-Eleven" text is not present in the PLP view
    And user close search view
    And user taps on search bar
    Then user verifies "water" is not present in the recent search list
    Then user verifies "coffee" is not present in the recent search list
    And user close search view
    And User search for "water" by using search type "Keyword"
    And user close search view
    And user taps on search bar
    Then user verifies "water" is present in the recent search list
    Then user verifies "coffee" is not present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | pickUpAddress                |
      | 5550001755   | 32107   | 1250 Middleton way Vernon BC |

  ###7Now
  @DIGIX-T2650 @7NowSearch
  Scenario Outline: DIGIX-T2650N_Verify Search Bar Value
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    Then user close location popup
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "<deliveryAddress>"
    And user taps on search bar
    Then user verifies "Chips" is present in the popular search list
    Then user verifies "Chips Test" is present in the popular search list
    Then user verifies "Ice Cream" is present in the popular search list
    Then user verifies "Chicken" is present in the popular search list
    Then user verifies "Water" is present in the popular search list
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    And User search for "water" by using search type "Keyword"
    And the user validates "Sparkling|7-Select Water|Mineral Water|Vitamin Water|aqua|Pure" text is present on the page
    And user close search view
    And user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is not visible
    And user close search view
    Then the user taps on User profile
    Then the user taps on SignInOrRegister from guest user
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And user taps on search bar
    And user validates popular search is visible
#    Then user validates recent search is visible
    And user close search view
    And User search for "water" by using search type "Keyword"
    And the user validates "Sparkling|7-Select Water|Mineral Water|Vitamin Water|aqua|Pure" text is present on the page
    And user close search view
    And user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is visible
    And user verifies "water" is present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                   | email                      | firstName | lastName | zipCode | country |
      | 5550004445   | 35747   | 15 W Crystal Lake St, Orlando, FL | 5550004445@tcstestmail.com | Adriene   | Lind     | 06516   | US      |

  ###7Eleven
  @DIGIX-T2650 @7ElevenSearch
  Scenario Outline: DIGIX-T2650E_Verify Search Bar Value
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And user taps on search bar
    Then user validates recent search is not visible
    And user validates popular search is visible
    And user close search view
    And User search for "water" by using search type "Keyword"
    And the user validates "Sparkling|7-Select Water|Mineral Water|Vitamin Water|aqua|Pure" text is present on the page
    And user close search view
    And user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is visible
    And user verifies "water" is present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                   | email                      | firstName | lastName | zipCode | country |
      | 5550004445   | 35747   | 15 W Crystal Lake St, Orlando, FL | 5550004445@tcstestmail.com | Adriene   | Lind     | 06516   | US      |

  @DIGIX-T2667 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2667_Popular searches on Unified Home Landing page for signed in (already searched and new user)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
#    And User search for "Chips" by using search type "Popular"
#    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip" text is present on the page
#    And user close search view
    When user taps on search bar
    And the user gets the "loyalty_id" from Cart API response for "<mobileNumber>"
    When user verifies Popular Search with API "<mobileNumber>", "loyalty_id", "<lat>", "<lon>", "<storeCategory>", "<verticalId>", "<storeId>", "<state>", "<city>", "<country>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress              | email                      | firstName | lastName | zipCode | country | userToken           | lat        | lon         | storeCategory | verticalId                           | state | city    |
      | 5550004446   | 21744   | 2506 Taylor Ave, Orlando, FL | 5550004446@tcstestmail.com | Ezequiel  | Renner   | 75035   | US      | 1758773300377990321 | 28.5144145 | -81.3776219 | 7now          | b82ca696-484c-3af6-a114-9a2755a5ea23 | FL    | Orlando |

  ###7Now
  @DIGIX-T2668 @7NowSearch
  Scenario Outline: DIGIX-T2668N_Popular Searches on Restaurant Landing page for signed in(already searched and new user)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
#    Then user select the delivery address "<storeId>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And User search for "Red Robin" by using search type "Keyword"
    And the user taps on restaurant name "Red Robin"
    When user taps on search bar within Restaurant
    And user validates popular search is not visible
    And user close search view
    And the user waits for "3" seconds
    Then click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress           | email                      | firstName | lastName | zipCode | country | userToken | contextId                                                      |
      | 5550004461   | 32504   | 5100 N 9th Ave, Pensacola | 5550004461@tcstestmail.com | Pat       | O'Conner | 94133   | US      |           | uat%3Asearch_7NOW_android_09fca575-6778-369f-8730-0f4e366186ca |

  ###7Eleven
  @DIGIX-T2668 @7ElevenSearch
  Scenario Outline: DIGIX-T2668E_Popular Searches on Restaurant Landing page for signed in(already searched and new user)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And User search for "Mr Beast Burger" by using search type "Keyword"
    And the user taps on restaurant name "Mr Beast Burger"
    When user taps on search bar within Restaurant
    And user validates popular search is not visible
    And user close search view
    Then click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                | email                      | firstName | lastName | zipCode | country | userToken | contextId                                                      |
      | 5550004461   | 38077   | 1932 Lake Fountain Dr, Orlando | 5550004461@tcstestmail.com | Pat       | O'Conner | 94133   | US      |           | uat%3Asearch_7NOW_android_09fca575-6778-369f-8730-0f4e366186ca |

  @DIGIX-T2669 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2669_Popular Searches on Convenience Landing Page for signed in(already searched and new user)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And user taps on search bar
    And user validates popular search is visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                          | email                      | firstName | lastName | zipCode | country |
      | 5550004465   | 33660   | 1401 N Shoreline blvd, Mountain view, CA | 5550004465@tcstestmail.com | Alvin     | Adams    | 44122   | US      |

  @DIGIX-T2670 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2670_Popular Searches on Merchant Landing Page for signed in (already searched and new user)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And user taps on search bar
    And user validates popular search is visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                    | email                      | firstName | lastName | zipCode | country |
      | 5550004466   | 38077   | 1932 lake fountain dr, orlando, FL | 5550004466@tcstestmail.com | Esther    | MacGyver | 06516   | US      |

  @DIGIX-T2672 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2672_Recent Searches on Unified Home page for Signed in Already searched user
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    And user taps on search bar
    Then user validates recent search is not visible
    And user validates popular search is visible
    And user close search view
    And User search for "water" by using search type "Keyword"
    And user close search view
    And User search for "coffee" by using search type "Keyword"
    And user close search view
    And User search for "tea" by using search type "Keyword"
    And user close search view
    And User search for "drinks" by using search type "Keyword"
    And user close search view
    And User search for "chocolate" by using search type "Keyword"
    And user close search view
    And User search for "cream" by using search type "Keyword"
    And user close search view
    And user taps on search bar
    Then user validates recent search is visible
    And user validates popular search is visible
#    Then user verifies "coffee" is present in the recent search list
#    Then user verifies "tea" is present in the recent search list
    Then user verifies "drinks" is present in the recent search list
    Then user verifies "chocolate" is present in the recent search list
    Then user verifies "cream" is present in the recent search list
    Then user verifies "water" is not present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                   |
      | 5550001722   | 35747   | 15 W Crystal Lake St, Orlando, FL |

  ###7Now
  @DIGIX-T2673 @7NowSearch
  Scenario Outline: DIGIX-T2673N_Recent Searches on Restuarant Landing page for Signed in Already searched user
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And User search for "Mr Beast Burger" by using search type "Keyword"
    And the user taps on restaurant name "Mr Beast Burger"
    And user click on search bar in restaurant page
    Then user validates recent search is not visible
    And user close search view
    And click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                |
      | 5550001723   | 38077   | 1932 Lake Fountain Dr, Orlando |

  ###7Eleven
  @DIGIX-T2673 @7ElevenSearch
  Scenario Outline: DIGIX-T2673E_Recent Searches on Restuarant Landing page for Signed in Already searched user
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    And User search for "Mr Beast Burger" by using search type "Keyword"
    And the user taps on restaurant name "Mr Beast Burger"
    When user taps on search bar within Restaurant
    Then user validates recent search is not visible
    And user close search view
    Then click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                |
      | 5550001723   | 38077   | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2674 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2674_Recent Searches on Convenience Landing Page for Signed in Already searched User
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    And user taps on search bar
    And User search for "water" by using search type "Keyword"
    And user close search view
    And User search for "coffee" by using search type "Keyword"
    And user close search view
    And User search for "tea" by using search type "Keyword"
    And user close search view
    And User search for "drinks" by using search type "Keyword"
    And user close search view
    And User search for "chocolate" by using search type "Keyword"
    And user close search view
    And User search for "cream" by using search type "Keyword"
    And user close search view
    And user taps on search bar
#    Then user verifies "coffee" is present in the recent search list
#    Then user verifies "tea" is present in the recent search list
    Then user verifies "drinks" is present in the recent search list
    Then user verifies "chocolate" is present in the recent search list
    Then user verifies "cream" is present in the recent search list
    Then user verifies "water" is not present in the recent search list
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | deliveryAddress                          |
      | 5550001909   | 33660   | 1401 N Shoreline blvd, Mountain view, CA |

  ###7Now
  @DIGIX-T2675 @7NowSearch
  Scenario Outline: DIGIX-T2675N_Popular Searches on Merchant Landing Page for Signed in Already searched user
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And User search for "Mr Beast Burger" by using search type "Keyword"
    And the user taps on restaurant name "Mr Beast Burger"
    And user click on search bar in restaurant page
    Then user validates recent search is not visible
    And user close search view
    Then click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001724   |

  ###7Eleven
  @DIGIX-T2675 @7ElevenSearch
  Scenario Outline: DIGIX-T2675E_Popular Searches on Merchant Landing Page for Signed in Already searched user
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And User search for "Mr Beast Burger" by using search type "Keyword"
    And the user taps on restaurant name "Mr Beast Burger"
    And user click on search bar in restaurant page
    Then user validates recent search is not visible
    And user close search view
    Then click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001724   |

  @DIGIX-T2676 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2676_Recent Searches on Unified home landing page for signed in New User(not searched)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And user taps on search bar
    Then user validates recent search is not visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | deliveryAddress              |
      | 5550004455   | 5550004455@tcstestmail.com | Lyndon    | Fritsch  | 75220   | US      | 15 W Crystal Lake St Orlando |

  ###7Now only
  @DIGIX-T2677 @7NowSearch
  Scenario Outline: DIGIX-T2677_Recent Searches on Restuarant Landing page for Signed in New use(not searched)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user taps on search bar
    Then user validates recent search is not visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | deliveryAddress                |
      | 5550004456   | 5550004456@tcstestmail.com | Rea       | Rowe     | 06516   | US      | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2678 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2678_Recent Searches on Convenience Landing Page for Signed in New User(Not searched)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And user click on search bar on convenience page
    Then user validates recent search is not visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | storeId | deliveryAddress                          |
      | 5550004457   | 5550004457@tcstestmail.com | Sammie    | Labadie  | 44122   | US      | 33660   | 1401 N Shoreline blvd, Mountain view, CA |

  ###7Now
  @DIGIX-T2679 @7NowSearch
  Scenario Outline: DIGIX-T2679N_Recent Searches on Merchant Landing Page for Singed in New user(not searched)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    Then the user taps on "Restaurants" icon in footer navigation bar
    And User search for "Mr Beast Burger" by using search type "Keyword"
    And the user taps on restaurant name "Mr Beast Burger"
    And user click on search bar in restaurant page
    Then user validates recent search is not visible
    And user close search view
    Then click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | deliveryAddress                |
      | 5550004444   | 5550004444@tcstestmail.com | Verlie    | Hagenes  | 61424   | US      | 1932 Lake Fountain Dr, Orlando |

  ###7Eleven
  @DIGIX-T2679 @7ElevenSearch
  Scenario Outline: DIGIX-T2679E_Recent Searches on Merchant Landing Page for Singed in New user(not searched)
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    And User search for "Mr Beast Burger" by using search type "Keyword"
    And the user taps on restaurant name "Mr Beast Burger"
    And user click on search bar in restaurant page
    Then user validates recent search is not visible
    And user close search view
    Then click on back arrow from restaurant page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | deliveryAddress                |
      | 5550004444   | 5550004444@tcstestmail.com | Verlie    | Hagenes  | 61424   | US      | 1932 Lake Fountain Dr, Orlando |

  @DIGIX-T2680 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2680_Recent Searches should not saved without tapping enter button
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user taps on search bar
    Then user enter keyword "Taco" in the search bar
    And user close search view
    And user taps on search bar
    Then user validates recent search is not visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001729   |

  @DIGIX-T2681 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2681_Searching on Search bar on home page
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "33660"
    And User search for "<item>" by using search type "Keyword"
    And user validates products are searched with results for "<item>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |  | item  |
      | 5550001730   |  | Chips |

  @DIGIX-T2682 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2682_Validate Popular search list
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user taps on search bar
    And user validates popular search is visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001731   |

  @DIGIX-T2684 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2684_Validate relavent results for the searched product
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And User search for "<item>" by using search type "Keyword"
    And user validate most relevant results are displayed for "<item>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |  | item |
      | 5550001732   |  | Milk |

  @DIGIX-T2685 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2685_Validate auto suggest
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user taps on search bar
    Then user enter keyword "<item>" in the search bar
    And user validates auto suggestion for "<item>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | item |
      | 5550001733   | Cho  |

  @DIGIX-T2686 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2686_Validate Special Charcter Entry
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "33417"
    And user click on search bar on convenience page
    And User search for "#$%^&*" by using search type "Keyword"
    And the user validates "NO RESULTS FOUND" text is present on the screen
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001780   |

  @DIGIX-T2689 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2689_Validate irrelavent/ incorrect/ gibberish words
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "33417"
    And user click on search bar on convenience page
    And User search for "jdbsvgeoh" by using search type "Keyword"
    And the user validates "NO RESULTS FOUND" text is present on the screen
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001781   |

  @DIGIX-T2694 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2694_Validate search results on alcohol restricted area
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "32504"
    And User search for "<item>" by using search type "Keyword"
    Then user validate the age restricted products will be shown with tags Alcohol restricted area for "<item>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | deliveryAddress              | item |
      | 5550001910   | 1850 W Glendale, Phoenix, AZ | Beer |

  @DIGIX-T2687 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2687_Validate Misspelled word(1 character)
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "33660"
    And User search for "<item>" by using search type "Keyword"
    And user validates products are searched with results for "<item>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | item |
      | 5550001911   | Piza |

  @DIGIX-T2693 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2693_Validate search results that match the entered keyword.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "33660"
    And User search for "<item>" by using search type "Keyword"
    And user validates search results with exact match will show first for "<item>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | item          |
      | 5550001912   | Red Bull 12oz |

  @DIGIX-T2701 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2701_Algolia - Validate Rule based search results are showing first in the App over all other configuration in Algolia
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And User search for "slid" by using search type "Keyword"
    And user validates "Slider" results should display first in the Search results page
    And click on back button from SRP
    And User search for "slide" by using search type "Keyword"
    And user validates "Slider" results should display first in the Search results page
    And click on back button from SRP
    And User search for "slider" by using search type "Keyword"
    And user validates "Slider" results should display first in the Search results page
    And click on back button from SRP
    And User search for "Chick" by using search type "Keyword"
    And the user validates "Spicy Chicken|Chicken Sandwich|Chicken | Chicken" text is present on the page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001913   |

  @DIGIX-T2702 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2702_Algolia - Validate search results are based on Ranking
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<storeId>"
    And User search for "Chips" by using search type "Keyword"
    Then user verifies "7 Select Original Potato Chips 2.5oz" is present in the 3 index of the PLP search list
    Then user verifies "Cheetos Flamin Hot 2.875oz Test" is present above the "7 Select Fiery Hot Potato Chips 2.5oz" of the PLP search product results
    Then user verifies "7 Select Fiery Hot Potato Chips 2.5oz" is present above the "Cheetos Jumbo Puffs 3oz" of the PLP search product results
    Then user verifies "Cheetos Flamin Hot 2.875oz Test" is present above the "Cheetos Jumbo Puffs 3oz" of the PLP search product results
    ###Then user verifies "Doritos Nacho 2.75 oz" is present above the "Ruffles Cheddar & SourCream 2.5 oz" of the PLP search product results
    ###Then user verifies "Doritos Nacho 2.75 oz" is present above the "Chester's Hot Fries 3.625 oz" of the PLP search product results
    ###Then user verifies "Chester's Hot Fries 3.625 oz" is present above the "Ruffles Cheddar & SourCream 2.5 oz" of the PLP search product results
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId |
      | 5550001917   | 40003   |

  @DIGIX-T2703 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2703_Algolia - Validate the search results are based on Typo Tolerance settings
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "33660"
    And User search for "Piza" by using search type "Keyword"
    And the user validates "Pizza|Pizzeria" text is present on the page
    And click on back button from SRP
    And User search for "Ic Cram" by using search type "Keyword"
    And the user validates "Ice Cream Sundae|Ice Cream|Cream|Crunch" text is present on the page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001915   |

  @DIGIX-T2700 @7NowSearch @7ElevenSearch
  Scenario Outline: DIGIX-T2700_Algolia - Validate the Synonyms in search results
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    And User search for "Chips" by using search type "Keyword"
    And user validates products are searched with results for "Chips"
#    And user scroll to ""
#    And the user validates "Crisps" text is present on the screen
#    And user scroll to "Doritos Nacho 2.75 oz"
#    And the user validates "Nacho" text is present on the screen
    And the user validates "Cheetos|Doritos|Nacho|Potato Chip|Fries|Pringles|Chip|Chocolate Chip|Nabisco Chip" text is present on the page
    And click on back button from SRP
    And User search for "Ice Cream" by using search type "Keyword"
    And user validates products are searched with results for "Ice Cream"
    And the user validates "Frozen|Crunch|Caramel|Truffle" text is present on the page
#    And user scroll to ""
#    And the user validates "Gelato" text is present on the screen
#    And user scroll to ""
#    And the user validates "Frozen Yogurt" text is present on the screen
    And click on back button from SRP
    And User search for "pizza" by using search type "Keyword"
    And user validates products are searched with results for "pizza"
     ###And user scroll to "7-Select Snack Pie Cherry 4oz"
#    ###And the user validates "Pie" text is present on the screen
    And the user scroll down
    And the user validates "Pie|Pizzeria" text is present on the page
#    And user scroll to ""
#    And the user validates "Flatbread" text is present on the screen
    And click on back button from SRP
    And User search for "Beer" by using search type "Keyword"
    And user validates products are searched with results for "Beer"
    ##And user scroll to "Canada Dry Ginger Ale 1L"
    ##And the user validates "Ale" text is present on the screen
    ##And user scroll to "Nitro Cold Brew 30oz"
    ##And the user validates "Brew" text is present on the screen
    And the user validates "Ale|Brew" text is present on the page
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001916   |

  ###7Now only
  @DIGIX-T2671 @7NowSearch @7NowSearchP2
  Scenario Outline: DIGIX-T2671_Recent searches on Unified Home landing Page for Guest User
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    And the guest user select delivery address for "<deliveryAddress>"
    When user taps on search bar
    And the user validates "Recent Searches" text is not present on the screen
    And user validates recent search is not visible
    Examples:
      | deliveryAddress                   |
      | 15 W crystal lake st, Orlando, FL |

  ###7Now only
  @DIGIX-T2666 @7NowSearch @7NowSearchP2
  Scenario Outline: DIGIX-T2666_Popular Searched for Guest user
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    Then the guest user select delivery address for "<deliveryAddress>"
    When user taps on search bar
    And user validates popular search is visible
    Examples:
      | deliveryAddress                   |
      | 15 W crystal lake st, Orlando, FL |

#####  Defect #issue with character - bug CANOWV4-35692 DIGIX-1514
#  @DIGIX-T2683 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
#  Scenario Outline: DIGIX-T2683_Validate Character limit
#    Given the user logs in with "<mobileNumber>"
#    And verify user is on the home page
#    And user update the delivery address "33660"
#    And user click on search bar on convenience page
#    And User search for "<item>" by using search type "Keyword"
#    Examples:
#      | mobileNumber | item          |
#      | 5550004078   | Pizza Sub 8in |

  @DIGIX-T2695 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2695_Validate search results on Limited sale hours
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<storeId>"
#    Then user select the delivery address "<storeId>"
    Then user clicks on "convenience" Category
    Then user select "Beer & Seltzer" subcategory
    And the user taps on category "Beer & Seltzer"
    And the user validates "Limited Sale Hours" text or content is present on the screen
    And User search for "<item>" by using search type "Keyword"
    And the user validates "Limited Sale Hours" text or content is present on the screen
    Then user validate the age restricted products will be shown with tags Limited sale hours for "<item>"
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | item      |
      | 5550004467   | 35550   | Bud Light |

  @DIGIX-T2688 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2688_Validate Misspelled word(more than 1 character)
    Given the user logs in with "<mobileNumber>"
    And user closes the seven-Eleven Gold Pass Benefits on Hold pop-up
    And User search for "<item>" by using search type "Keyword"
    And user validates products are searched with results auto correct
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | item    |
      | 5550003109   | pizzaa  |

  ###7Now only
  @DIGIX-T2663 @7NowSearch @7NowSearchP2
  Scenario Outline: DIGIX-T2663_Home page View for MP only address
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    Then user validate MP only home page have QSR Restaurants
    Then user validates that Bottom Navigation bar includes Home, Restaurant, Offers and Cart icons
    Then user taps on search bar
    Then user validates that Home page has a search bar with lens icon, placeholder "What're you craving?", a list of Popular Searches
    Then user validates recent search is not visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | deliveryAddress            | storeId |
      | 5550004742   | 5550004742@tcstestmail.com | Adriene   | Linda    | 32806   | US      | 5100 N 9th Ave, Pensacola  | 32504   |

  ###7Now only
  @DIGIX-T2662 @7NowSearch @7NowSearchP2
  Scenario Outline: DIGIX-T2662_Home page View for Unified address
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    And verify user is on the home page
    Then user validates QSR Restaurants and Seven eleven store
    Then user validates that Bottom Navigation bar includes Home, Seven eleven, Restaurant, Offers and Cart icons
    And user taps on search bar
    Then user validates that Home page has a search bar with lens icon, placeholder "What're you craving?", a list of Popular Searches
    Then user validates recent search is not visible
    And User search for "water" by using search type "Keyword"
    And user close search view
    And user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | deliveryAddress               | email                      | firstName | lastName | zipCode | country |
      | 5550004459   | 15 W Crystal Lake St, Orlando | 5550004459@tcstestmail.com | Adriene   | Lind     | 32806   | US      |

  @DIGIX-T2664 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2664_Home page View for Conv only address
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    Then user validates that Bottom Navigation bar includes Home seven eleven, Browse, Offers and Orders icons
    And user taps on search bar
    Then user validates that Home page has a search bar with lens icon, placeholder "What're you craving?", a list of Popular Searches
    Then user validates recent search is not visible
    And User search for "water" by using search type "Keyword"
    And user close search view
    And user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber |  deliveryAddress                          | email                      | firstName | lastName | zipCode | country |
      | 5550004460   |  1401 N ShoreLine Blvd, Mountain view, CA | 5550004460@tcstestmail.com | Adriene   | Lind     | 94043   | US      |

  @DIGIX-T2665 @7NowSearch @7ElevenSearch @7NowSearchP2 @7ElevenSearchP2
  Scenario Outline: DIGIX-T2665_Home page View for Canada address
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    #Then user taps on "Order" tab from home for "7Eleven" app
    Then user update the delivery address for "<deliveryAddress>"
    Then user validates that Bottom Navigation bar includes Home seven eleven, Browse, Offers and Orders icons
    And user taps on search bar
    Then user validates that Home page has a search bar with lens icon, placeholder "What're you craving?", a list of Popular Searches
    Then user validates recent search is not visible
    And User search for "water" by using search type "Keyword"
    And user close search view
    And user taps on search bar
    And user validates popular search is visible
    Then user validates recent search is visible
    And user close search view
    And the user logs out from the app

    Examples:
      | mobileNumber | deliveryAddress                     | email                      | firstName | lastName | zipCode | country |
      | 5550004458   | 1093 Homer St Vancouver, BC, Canada | 5550004458@tcstestmail.com | Adriene   | Lind     | V6B2X5  | Canada  |