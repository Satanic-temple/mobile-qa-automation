Feature: 7N HomePage
# works on iphone 16 series
  @DIGIX-T3624 @7NHomepage @7EHomepage
  Scenario Outline: DIGIX-3624_[7N][HomePage]-FE: Verify pickup when address is changed from Canada to USA
#    Given the user logs in the app
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping

    And user update the delivery address for "1093 Homer st, Vancouver"
    And user click on home page
    And verify convenience only page is displayed
    And user navigates to order tab
    Then user change country to "15 W Crystal Lake St Orlando" "35747"
#    And user click on home page
#    And user update the delivery address for change country "35747" "USA"
    And user verifies the address is unified address
    And user navigates to order tab
    Then user update the delivery address "21744"
    And user change the pickup address new flow to "21744"
    And user click on home page
    And user verifies the address is unified address
    Examples:
    | firstName  | lastName | zipCode  | country |
    | Ikea    | Towner   | V6B 2X5   | Canada  |

  @DIGIX-T3627 @7NHomepage
  Scenario Outline: DIGIX-3627_[7N][HomePage]-FE :Verify the Restaurant Landing Page Sorting order
#    Given the user logs in the app
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping

    And user update the delivery address for "1932 Lake Fountain Dr, Orlando "
    And user verifies the home page elements

    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user navigate to Restaurants page
    Then verify Ranking-Sorting order of restaurants

    And user click on home page
    And user update the delivery address for "2506 Taylor Ave, Orlando, FL"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user navigate to Restaurants page
    Then verify Ranking-Sorting order of restaurants

    Examples:
      | firstName  | lastName | zipCode  | country |
      | Ikea       | Towner   | 32806    | US      |

  @DIGIX-T3633 @7NHomepage
  Scenario Outline: DIGIX-T3633_FE :Verify "Fastest Near you" vertically scrollable component
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address for "3733 W Northwest Hwy, Dallas, "
    And user verifies the address is unified address
    And user verifies the home page elements
    And user scroll to 'Fastest near you' section on homepage
    And user verify restaurants logo,name,ETA,distance and offers in the Fastest near you section

    And user swipe horizontally in fastest near you section
    And user verify restaurants logo,name,ETA,distance and offers in the Fastest near you section
    And user update the delivery address for "5100 N 9th Ave, Pensacola"
    And user verifies the MP homepage
    And user scroll to 'Fastest near you' section on homepage
    And user verify restaurants logo,name,ETA,distance and offers in the Fastest near you section

    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 35220   | US      |

  @DIGIX-T3622 @7NHomepage @7EHomepage
  Scenario Outline: DIGIX-T3622_FE : Verify address retained for delivery during pick up
#    Given the user logs in the app
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address for "1932 Lake Fountain Dr, Orlando "
    And user verifies the address is unified address
    And user click on home page
    And user verifies the home page elements
#    And user change the pickup address to "21744"
    And user navigates to order tab
    And user change the pickup address new flow to "21744"
    And user adds different delivery address for "33660"
    And user update the delivery address for "1380 Pear Avenue, Mountain View, CA"
    And user click on home page
    And verify convenience only page is displayed


    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 32806   | US      |


  @DIGIX-T3621 @7NHomepage
  Scenario Outline: DIGIX-T3621_FE: Verify pick up in MP only experience with US address
#    Given the user logs in the app
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "32504"
    And user update the delivery address for "5100 N 9th Ave, Pensacola"
    And user verifies the MP homepage
#    And user change the pickup address to "24579"
    And user change the pickup address new flow to "24579"
    And user verifies the address is unified address
    And the user navigate to Restaurants page
    And verify text on the screen "Oops! Restaurants are not available for pickup. Please choose Delivery to see restaurants near you"

    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 35220   | US      |

  @DIGIX-T3639 @7NHomepage
  Scenario Outline: DIGIX-T3639_FE :Verify Navigation from Home Page to Restaurant Vertical/Merchant Landing Page
#    Given the user logs in the app
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address for "1932 Lake Fountain Dr, Orlando "

    And user verifies the address is unified address
    And user verifies the home page elements

    And user update the delivery address for "2506 Taylor Ave, Orlando, FL"
    And user verifies the address is unified address
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user navigate to Restaurants page
    Then verify Ranking-Sorting order of restaurants

    And user click on home page
    And user scroll to "Try something new"
#    And user waits explicitly 5 seconds max for element "Try something new" to appear
    And user click on try something new
    And the user verifies restaurant logo is visible
    And back arrow is clicked

    And user update the delivery address for "5100 N 9th Ave, Pensacola"
    And user verifies the MP homepage

    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 32806   | US      |


  @DIGIX-T3623 @7NHomepage @7EHomepage
  Scenario Outline: DIGIX-T3623_FE: Verify pickup when address is changed from USA to Canada
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address "35747"
    And user verifies the address is unified address
    And user validates restaurant and convenience is displayed
    Then user change country to "1093 Homer st, Vancouver" "33417"
#    Then user update the delivery address "33417"
    And user update the delivery address for "1093 Homer st, Vancouver"
    And user change the pickup address new flow to "33417"
    And user validates updated address on home page "<updatedAddress>"


    Examples:
      | firstName | lastName | zipCode | country |updatedAddress|
      | Ikea      | Towner   | 32806   | US      |1093 HOMER ST   |

#  For 7Now Only
  @DIGIX-T3626 @7NHomepage
  Scenario Outline: DIGIX-T3626N_FE :Verify the Navigation from Restaurant landing Page
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address "38077"
    And user verifies the home page elements
    Then the user navigate to Restaurants page
    Then user verifies swipe functionality for restaurant categories
    And the user taps on restaurant "Rails Test Vendor"
    And click on back arrow from restaurant page
    And user verify scroll function for restaurants on restaurant landing page
    And user verifies restaurant is currently closed and also verifies the opening time
    And user verifies the address is unified address


    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 32806   | US      |

  @DIGIX-T3626 @7EHomepage
  Scenario Outline: DIGIX-T3626E_FE :Verify the Navigation from Restaurant landing Page
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address "38077"
    And user click on home page
    And user verifies the home page elements
    And user navigates to order tab
    Then the user navigate to New to Delivery page
    And the user taps on restaurant "Toast Test store for QA Automation"
    And click on back arrow from restaurant page
    And user verify scroll function for restaurants on restaurant landing page
    And user verifies restaurant is currently closed and also verifies the opening time
    And user click on back button of new to delivery
    And user verifies the address is unified address


    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 32806   | US      |


  @DIGIX-T3668 @7NHomepage @7EHomepage
  Scenario Outline: DIGIX-T3668_FE: Verify 7 Eleven store products for different address when 7 eleven store is not available
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address "35747"
    And user verifies the address is unified address
    And user validates restaurant and convenience is displayed
    And user verifies categories are scrollable in convenience section
    And user verifies seven-eleven store details on the homepage
    And the user navigates to Seven-Eleven screen
    And user validates seven-eleven store details


    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 32806   | US      |


  @DIGIX-T3636 @7NHomepage
  Scenario Outline: DIGIX-T3636_FE : Verify Home page for different address
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address "35747"
    And user verifies the address is unified address
    And user verifies the home page elements
    And user update the delivery address "32504"
    And user verifies the MP homepage
    And user update the delivery address "41940"
    And user verify convenience only page
    And user kills app
    And user relaunch app
    And user validates updated address on home page "<updatedAddress>"


    Examples:
      | firstName | lastName | zipCode | country |updatedAddress    |
      | Ikea      | Towner   | 32806   | US      |515 Saw Mill Road|

  @DIGIX-T3634 @7NHomepage
  Scenario Outline: DIGIX-T3634_FE:Verify Navigation from HomePage to Merchant Landing Page
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    And user update the delivery address "35747"
    And user update the delivery address for "15 W Crystal Lake St Orlando"
    And user verifies the address is unified address
    And user verifies the home page elements
    And user scroll to 'Fastest near you' section on homepage
    When the user taps on category "Fastest near you"
    Then verify sorting order of restaurants
    And click on back button from SRP
    And user click on restaurant from the Fastest near you section
    And verify details on restaurant menu listing screen



    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 32806   | US      |

#  5550003882 5550003883

  @DIGIX-T3638 @7NHomepage
  Scenario Outline: DIGIX-T3638_FE:Verify New Restaurants in 7NOW section for merchants horizontal component ( Happy path) in Unified Home Page
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address "38077"
    And user verifies the address is unified address
    And user verifies the home page elements
    And user verify Restaurant carousel on the homepage
    And user verify Restaurants are having distance and delivery ETA on the homepage
    And user update the delivery address "32504"
    And user verifies the MP homepage
    And user update the delivery address "41940"
    And user verify convenience only page


    Examples:
      | firstName | lastName | zipCode | country |
      | Ikea      | Towner   | 32806   | US      |

#  5550003884 5550003885

  @DIGIX-T3625 @7NHomepage
  Scenario Outline: DIGIX-3625_[7N][Homescreen]-FE :Verify the Restaurant Landing Page and intersactions
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address "1900 lake fountain dr, Orlando FL  75035"

    Then user change country to "1900 lake fountain dr, Orlando FL " "38077"
    And user verifies the home page elements
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user navigate to Restaurants page
    And user verify category list on the top in restaurant tap
    And user verify restaurant card
    And user verify restaurant card details "Ez Eats" , "Ez Eats" , "Spend $40 Get $20 Off"
    And user scroll to "The Juicy Burgers & Wings"
    And user scroll till closed restraurant "The Juicy Burgers & Wings"
    And user verify time next day for restaurant "Opens Wednesday at 5:00am"
    And user verify restaurant card details "The Juicy Burgers & Wings" , "The Juicy Burgers & Wings" , "Spend $40 Get $20 Off"



    Examples:
      | mobileNumber | email                  | firstName   | lastName | zipCode   | country |
      | 5550005599   |5550005599@testmail.com | alone       | war      | 75035   | US  |

  @DIGIX-T3625 @7EHomepage @harsh7E
  Scenario Outline: DIGIX-3625_[7E][Homescreen]-FE :Verify the Restaurant Landing Page and intersactions
    Given The app is launched
#    And the user deletes the existing account
#    When the user taps on SignInOrRegister
#    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user logs in with "<mobileNumber>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address for "1900 lake fountain dr, Orlando FL"
#    Then user change country to "1900 lake fountain dr, Orlando FL " "38077"
    And user click on home page
    And user verifies the home page elements
    And user navigates to order tab
    Then the user taps on "Order" icon in footer navigation bar
    And user verify restaurant card details "Buddy V's Cake Slice" , "Buddy V's Cake Slice" , "Spend $40 Get $20 Off"

    Examples:
      | mobileNumber | email                  | firstName   | lastName | zipCode   | country |
      | 5550005678   |5550005599@testmail.com | alone       | war      | 75035   | US |


  @DIGIX-T3641 @7NHomepage  @harsh7N
  Scenario Outline: DIGIX-3641_[7N][Homescreen]-FE: FE :Verify the Restaurant Sorting order
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address for "1900 lake fountain dr, Orlando FL  75035"
    Then user change country to "1900 lake fountain dr, Orlando FL " "38077"
    And user verifies the home page elements
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user navigate to Restaurants page
    Then verify Ranking-Sorting order of restaurants
    And user click on home page
    And user update the delivery address for "15 w Crystal Lake St, Orlando , FL "
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user click on home page
    And user update the delivery address for "15100 North 9th Avenue, Pensacola, FL "
    And user click on home page
#    And user verifies the home page elements
    Then the user taps on "Restaurants" icon in footer navigation bar
    Then verify Ranking-Sorting order of restaurants


    Examples:
      | mobileNumber | email                  | firstName   | lastName      | zipCode        | country |
      | 5550005598   |5550005598@testmail.com | D           | notheart        | 75035        | US      |

  @DIGIX-T3632 @7NHomepage @harsh7N
  Scenario Outline: DIGIX-3632_[7N][Homescreen]-FE :Verify "Try something new" vertically scrollable component
    Given The app is launched
    And the user deletes the existing account
    When the user taps on SignInOrRegister
    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    And user update the delivery address for "1900 lake fountain dr, Orlando FL   "
    And user verifies the home page elements
    And user scroll to "Try something new"
    And user click on try something new
    And user verify restaurant card
    And user verify restaurant card details "El Flamboyan Chinese Restaurant" , "El Flamboyan Chinese Restaurant" , "Spend $40 Get $20 Off"
    And user taps on arrow beside restaurant name
    And back arrow is clicked
    And user click on home page
    And user update the delivery address for "5100 N 9th Ave, Pensacola "
#    And user verifies the home page elements
    And user scroll to "Try something new"
    And user click on try something new
#    And user verify restaurant card details "Chicken Tendis ToGo (7 Eleven)" , "Chicken Tendis ToGo (7 Eleven)" , "Spend $40 Get $20 Off"
    And user verify restaurant card details "Empanadas United (CEC-65 Pensacola) - 7350 Plantation Rd" , "Empanadas United (CEC-65 Pensacola) - 7350 Plantation Rd" , "Spend $40 Get $20 Off"

    Examples:
      | mobileNumber | email                  | firstName     | lastName   | zipCode   | country |
      | 5550005597   |5550005597@testmail.com | harsh         | heart      | 75035   | US  |


  @DIGIX-T3682 @7NHomepage @7EHomepage @harsh7N
  Scenario Outline: DIGIX-3682_[7N][Homescreen]-Validate promotion tags for items on Homepage
    Given The app is launched
#    And the user deletes the existing account
#    When the user taps on SignInOrRegister
#    Then the user register the new user "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user logs in with "<mobileNumber>"
    Then the user taps on dont locate me and No thanks start shopping
    And user checks for app
    And user scroll to "7-Select String Cheese Mozzarella 1oz"
    And user validate promotion tag "2 for $2.00"
    And user scroll to "7-Select String Cheese Mozzarella 1oz"
    And user validate promotion tag "2 for $2.00"



    Examples:
      | mobileNumber | email                  | firstName     | lastName   | zipCode   | country |
      | 5550005590   |5550005597@testmail.com | hand         | heart       | 75035   | US  |

