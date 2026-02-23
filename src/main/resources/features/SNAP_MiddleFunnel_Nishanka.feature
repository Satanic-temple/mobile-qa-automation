@SNAP_MiddleFunnel
Feature: SNAP Middle Funnel Module

  @CANOWV2-T11990
  Scenario Outline: CANOWV2-T11990_TC_03_Verify that SNAP tag is appeared for CONV products in Dynamic Categories
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user navigates to Seven-Eleven screen
    And the user scroll to "Best Sellers" category
    And the user taps on category "Best Sellers"
    And verify snap tag

    Examples:
      | mobileNumber |
      | 5550005925   |

  @CANOWV2-T11985
  Scenario Outline: CANOWV2-T11985_TC_07 Verify the rearranging of Promo Details, Nutrition Info , Ingredients are displaying in order
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user navigates to Seven-Eleven screen
    And the user scroll to "Deals" category
    And the user taps on category "Deals"
    And the user taps on specific product by name "Tostitos Con Queso Dip 15oz test"
    And the user verifies promo details on PDP
    And user verify nutrition information and Ingredients on pdp page
    And user clicks on the nutrition information chevron and details displayed
    And user clicks on the ingredients chevron and details displayed
    And user closes pdp page


    Examples:
      | mobileNumber |
      | 5550005926   |


  @CANOWV2-T11994
  Scenario Outline: CANOWV2-T11994_TC_07_Verify that SNAP tag is appeared for products in Cart Page
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user navigates to Seven-Eleven screen
    And the user scroll to "Deals" category
    And the user taps on category "Deals"
    And the user taps on specific product by name "Tostitos Con Queso Dip 15oz test"
    And verify snap tag
    And the user taps on add to cart on PDP
    And the user navigates to cart page
    And verify user is on the cart page
    And verify snap tag

    Examples:
      | mobileNumber |
      | 5550005927   |

  @CANOWV2-T11986
  Scenario Outline: CANOWV2-T11986_TC_08 Verify the PDP page from cart
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user navigates to Seven-Eleven screen
    And the user taps on category "Deals"
    And the user add 1 "Slurpee Coke 30oz" products from product list page
    And the user navigates to cart page
    And verify user is on the cart page
    And user click on product image in cart page
    And user validates update item buttons and quantity is displayed on the pdp page
    And user closes pdp page


    Examples:
      | mobileNumber |
      | 5550005928   |

  @CANOWV2-T11995
  Scenario Outline: CANOWV2-T11995_TC_08_Verify that SNAP tag is appeared for products when user search for the products that are snap eligible in home screen
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    And User search for "Slurpee Coke 30oz" by using search type "Keyword"
    And verify snap tag
    And the user taps on specific product by name "Slurpee Coke 30oz"
    And verify snap tag
    And the user taps on add to cart on PDP
    And the user navigates to cart page
    And verify user is on the cart page
    And verify snap tag


    Examples:
      | mobileNumber |
      | 5550005929   |


  @CANOWV2-T12000
  Scenario Outline: CANOWV2-T12000_TC_12_Verify that SNAP tag is not appeared for QSR items
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
    Then user select restaurant "Desserts" subcategory
    And the user add 1 "Apple Crisp" products from restaurant product list page
    And the user taps on view cart button
    And verify user is on the cart page
    Then verify snap tag is not there


    Examples:
      | mobileNumber |
      | 5550005950   |


  @CANOWV2-T12002
  Scenario Outline: CANOWV2-T12002_TC_13_Verify that SNAP tag is not appeared for Canada Stores
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    And user is on the home page validation
    And the user taps on category "Deals"
    And the user taps on specific product by name "Coke Classic 2L"
    Then verify snap tag is not there


    Examples:
      | mobileNumber |
      | 5550005951   |


#  For 7-11 Only
  @CANOWV2-T12003
  Scenario Outline: CANOWV2-T12003_TC_14_Verify that SNAP tag is appeared in Home Screen for the Eligible CONV Products in 7-11 App
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user navigates to Seven-Eleven screen
    Then user clicks on "Convenience" category for 7Eleven app
    And the user taps on category "Gold Pass Exclusive Deals"
    And verify snap tag
    And click on back button from category "Gold Pass Exclusive Deals"
    And the user scroll up
    And the user taps on category "Best Sellers"
    And verify snap tag
    And click on back button from category "Best Sellers"


    Examples:
      | mobileNumber |
      | 5550005952   |


  @CANOWV2-T11996
  Scenario Outline: CANOWV2-T11996_TC_09_Verify that SNAP tag is appeared for products when user search for the products that are snap eligible in CLP
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user navigates to Seven-Eleven screen
    And User search for "Slurpee Coke 30oz" by using search type "Keyword"
    And verify snap tag
    And the user taps on specific product by name "Slurpee Coke 30oz"
    And verify snap tag
    And the user taps on add to cart on PDP
    And the user navigates to cart page
    And verify user is on the cart page
    And verify snap tag


    Examples:
      | mobileNumber |
      | 5550005953   |


  @CANOWV2-T11982
  Scenario Outline: CANOWV2-T11982_TC_04 Verify promo tags are displayed
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35747"
    And user is on the home page validation
    Then the user navigates to Seven-Eleven screen
    Then the user taps on category "Deals"
    And user verifies promo details of "Slurpee Coke 30oz"
    And verify the length of the promo of "Slurpee Coke 30oz"
    And the user taps on specific product by name "Slurpee Coke 30oz"
    And the user verifies promo details on PDP


    Examples:
      | mobileNumber |
      | 5550005954   |


  @CANOWV2-T11997
  Scenario Outline: CANOWV2-T11997_TC_10_Verify that SNAP tag is appeared in Home Screen for the Eligible CONV Products in PDI Store
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "40950"
    And user is on the home page validation
    Then the user taps on category "Best Sellers"
    Then verify snap tag is not there


    Examples:
      | mobileNumber |
      | 5550005955   |


  @CANOWV2-T11987
  Scenario Outline: CANOWV2-T11987_TC_09 Verify the items with the tags
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "34557"
    And user is on the home page validation
    Then the user taps on category "Best Sellers"
    Then verify snap tag is not there
    And the user taps on specific product by name "Coke 12 Pack 12oz"
    And the user verifies promo details on PDP
    Then verify snap tag is not there
    And user closes pdp page
    And click on back button from category "Best Sellers"
    Then the user navigates to Seven-Eleven screen
    Then user select "Beer & Seltzer" subcategory
    And user verifies limited sale tag on beer and seltzer section
    And user closes pdp page
    And User search for "Red Velvet Cookie 2 Pack" by using search type "Keyword"
    And the user taps on specific product by name "Red Velvet Cookie 2 Pack"
    And user verify PDP of the out of stock item
    And user closes pdp page


    Examples:
      | mobileNumber |
      | 5550005956   |



