@PLPItemTypeAvail
Feature:PLPItemTypeAvailability

  @DIGIX-T3660
  Scenario: DIGIX-T3660 Set the address to alcohol restricted area with alcohol items already in cart
    Given the user logs in the app
    Then user change country to "1008 Bahama Dr, Orlando" "32806"
    And User search for "Wine" by using search type "Keyword"
    And User add product from product list page
    And user click on back button on convenience category screen
    And click on back button from PLP category "Wine"
    And the user adds any 2 products in the cart from HOME > "Best Sellers"
    And user update the delivery address for "1850 W Glendale, Phoenix, AZ"
    And the user navigate to Cart Page from view cart and active cart
    And user validates the basket popup screen

  @DIGIX-T3659-allowOnce @PLPLocation
  Scenario: DIGIX-T3659 Add alcohol items to cart in non restricted hours and go to cart during restricted hours
    Given the user logs in the app
    Then user change country to "1008 Bahama Dr, Orlando" "32806"
    #timezone change after 9am CST
    And change the time to non restricted hours
    And user kills app for PLP on IOS
    And user relaunches the same app for PLP on IOS
    Then select "Allow Once" for location popup for PLP on relaunch
    And verify user is on the home page
    And the user waits for "10" seconds
    And User search for "Wine" by using search type "Keyword"
    And the user waits for "5" seconds
    And User add product from product list page
    And user click on back button on convenience category screen
    And click on back button from PLP category "Wine"
    #timezone change before 9am CST
    And change the time to restricted hours
    And user kills app for PLP on IOS
    And user relaunches the same app for PLP on IOS
    Then select "Allow Once" for location popup for PLP on relaunch
    And verify user is on the home page
    And the user waits for "10" seconds
#    And the user taps on view cart button
    And the user navigate to Cart Page from view cart and active cart
    And the user waits for "10" seconds
    And user validates the basket popup screen

  @DIGIX-T3655
  Scenario Outline: DIGIX-T3655 Item added to cart already becomes unavailable when user is already on cart and then checkout
    Given The app is launched
    Given the user logs in with "<mobileNumber1>"
    Then user update the delivery address "39216"
    And User search for "Trident Original 14 Count" by using search type "Keyword"
    And the user the add 1 product from PLP
    Then the user taps on view cart button
#    Then user will increase the qty 7 of existing added product from cart
    And the user waits for "2" seconds
    Then user click on close button in cart screen
    And user click on back button on convenience category screen
    And click on back button from PLP category "Trident Original 14 Count"
    Then user click on home page
    And user is navigated to user profile screen
    Then the user scroll to text "Sign Out"
    Then the user click on Sign Out button
    Given the user logs in with "<mobileNumber2>"
    And the user waits for "10" seconds
    Then user update the delivery address "39216"
    And User search for "Trident Original 14 Count" by using search type "Keyword"
    And the user the add 1 product from PLP
    Then the user taps on view cart button
#    Then user will increase the qty 7 of existing added product from cart
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And the user waits for "2" seconds
    Then user is navigated to user profile screen
    Then the user scroll to text "Sign Out"
    Then the user click on Sign Out button
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber1>"
    And verify user is on the home page
    And the user navigate to Cart Page from view cart and active cart
    And user validates the basket popup screen

    Examples:
      | mobileNumber1 | mobileNumber2  |
      | 5550004233    |   5550004234   |

  @DIGIX-T3653
  Scenario Outline: DIGIX-T3653 Limited Quantity/Order is in transit (Customer places entire available quantity)
    Given The app is launched
    Given the user logs in with "<mobileNumber1>"
    And User search for "Trident Original 14 Count" by using search type "Keyword"
    And the user the add 1 product from PLP
    Then the user taps on view cart button
    Then user will increase the qty 7 of existing added product from cart
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user close order status screen
    And the user waits for "2" seconds
    Then user click on home page
    And user is navigated to user profile screen
    Then the user scroll to text "Sign Out"
    Then the user click on Sign Out button
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber2>"
    And verify user is on the home page
    And User search for "Trident Original 14 Count" by using search type "Keyword"
    And the user the add 1 product from PLP
    And the user navigate to Cart Page from view cart and active cart
    And user validates the basket popup screen

    Examples:
      | mobileNumber1 | mobileNumber2  |
      | 5550004231   |   5550004423  |

    @DIGIX-T3661
    Scenario: DIGIX-T3661-Set the address to alcohol restricted area during limited sale hours
      Given the user logs in the app
      And user update the delivery address for "1850 W Glendale, Phoenix, AZ"
      Then verify user is on the home page
      Then user clicks on "convenience" Category
      Then user select "Beer & Seltzer" subcategory
      When the user taps on category "Singles"
      Then user verify the alcohol restricted tag on product title

    @DIGIX-T3658
    Scenario: DIGIX-T3658_Sale hours for alcohol items
      Given the user logs in the app
  #    Given The app is launched
  #    Then the user deletes the existing cart for "<mobileNumber>"
  #    Given the user logs in with "<mobileNumber>"
      And user change the device time for limited sale hour tag
      And user kills app
      And user relaunches the same app
      And verify user is on the home page

      And user update the delivery address for "7740 Bruton Smith Blvd, Concord"
      And the user waits for "5" seconds
  #    And User search for "Steel Reserve 211 High Gravity 24oz Can" by using search type "Keyword"
      Then user select "Beer & Seltzer" subcategory
      And user verifies limited sale tag on beer and seltzer section

  #    Examples:
  #      |mobileNumber|
  #      | 5550004389 |

    @DIGIX-T3662
    Scenario Outline: DIGIX-T3662_Out of stock products show at the end of the list
      Given The app is launched
      And the user logs in with "<mobileNumber>"
      Then the user taps on dont locate me and No thanks start shopping
      And user update the delivery address for "1850 W Glendale, Phoenix, AZ"
      And verify user is on the home page

      When the user taps on category "Deals"
      And user scroll to the bottom of page
      And the user validates "Out Of Stock" text is displayed

      Examples:
        | mobileNumber |
        | 5550004233    |

    @DIGIX-T3663
    Scenario Outline: DIGIX-T3663_Product available in 1 store and not available in another store
      Given The app is launched
      And the user deletes the existing cart for "<mobileNumber>"
      And the user logs in with "<mobileNumber>"
      Then the user taps on dont locate me and No thanks start shopping
      And user update the delivery address for "6300 INDEPENDENCE AVE Kansas City"
      Then the user taps on dont locate me and No thanks start shopping
      And verify user is on the home page

      When user taps on search bar
      And User search for "Pepsi" by using search type "Keyword"
      And user gets unavailable item name
      And click on back button from PLP category "Pepsi"

      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And the user taps on view cart button
      And user taps on continue to checkout button
      And verify user is on the upsell page
      And user validates unavailable item not displayed on upsell page

      Examples:
        | mobileNumber |
        | 5550004415   |

    @DIGIX-T3664
    Scenario Outline: DIGIX-T3664_Product available in 1 store and not available in another store
      Given The app is launched
      And the user deletes the existing cart for "<mobileNumber>"
      And the user logs in with "<mobileNumber>"
      Then the user taps on dont locate me and No thanks start shopping
      And user update the delivery address for "515 Saw Mill Rd West Haven"
      Then the user taps on dont locate me and No thanks start shopping
      And verify user is on the home page

      When user taps on search bar
      And User search for "BeeMax Dubai" by using search type "Keyword"
      And the user the add 1 product from PLP
      And the user taps on view cart button
      And verify user is on the cart page
      And user click on close button in cart screen
      And click on back button from PLP category "BeeMax Dubai"

      And user update the delivery address for "6300 INDEPENDENCE AVE Kansas City"
      And user navigate to Cart Page
      And user validates the basket update popup screen

      Examples:
        | mobileNumber |
        | 5550004415   |
