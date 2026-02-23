
Feature: Order_New


  @DIGIX-T2426
  Scenario Outline:DIGIX-T2426_[US][Delivery][Order Placement/Cart] Validate Cart Screen [Adding Items with Modifiers]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Slurpee"
#    And the user scroll to "Slurpee" category
#    Then user swipe and go to product "Small Slurpee Cherry 12oz" from "Slurpee"
    And the user taps on specific product by name "Slurpee Peach 30oz"
    And user selected a size "<size>" "<flavor>" flavor
    And the user add product to cart
    And the user taps on specific product by name "Slurpee Peach 30oz"
    And user selected a size "<size>" "<flavor>" flavor
    And the user add product to cart
    And the user taps on view cart button
    And verify user is on the cart page
    And the user taps on add items on cart page
    When the user taps on category "Slurpee"
#    And the user scroll to "Slurpee" category
#    Then user swipe and go to product "Small Slurpee Cherry 12oz" from "Slurpee"
    And the user taps on specific product by name "Slurpee Peach 30oz"
    And user selected a size "<size2>" "<flavor2>" flavor
    And the user add product to cart
    And the user taps on view cart button
    And user decrease the product quantity by 1
    And the user delete item "Small Slurpee Coke 12oz"


    Examples:
      | mobileNumber | size | flavor | size2 | flavor2 |
      | 5550004716   | 30oz | Peach  | 12oz  | Coke    |