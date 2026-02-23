@checkout  @OrderPlacement_7E  @OrderPlacement_7N
Feature: Checkout

  @DIGIX-T1938
  Scenario Outline: DIGIX-T1938_[US][Delivery][Order Placement/Checkout] Verify the [Elements in the Checkout page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates checkout screen for "<mobileNumber>","delivery","<storeId>"
    Then user click on back arrow
    And the user closes the cart
    Then the user taps on back button for category "Best Sellers" in PLP page if exists

    Examples:
      | mobileNumber | storeId |
      | 5550001322   | 39216   |


  @DIGIX-T1942
  Scenario Outline: DIGIX-T1942_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Driver Instructions element]
  Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
    | productName                        |
    | Snickers King Size 3.29oz test |
  Then user select the delivery address "39216"
  And user navigates to 7-Eleven tab
  And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates checkout screen for "<mobileNumber>","delivery","<storeId>"
    Then user validates driver instructions in checkout screen for "Leave at door" and message ""
    Then user validates update of driver instructions in checkout screen for "Hand it to me" and message "Leave the food at door. Leave the food at door. Leave the food at door. Leave the food at door. Leave the food at door. Leave the food at door. Leave the food at door. Leave the food at door. Leave the food at door. Leave the food at door. Leave the"
    And instruction message upto 250 characters long
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And user validates order details screen for delivery instruction "Hand it to me"

    Examples:
      | mobileNumber | storeId |
      | 5550001326   | 39216   |

  @DIGIX-T2025
  Scenario Outline: DIGIX-T2025_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Your Contact Number element]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Small Slurpee Cherry 12oz |
    Then user select the pickup store "<storeId>"
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates checkout screen for "<mobileNumber>","pickup","<storeId>"
    Then user validates checkout screen for contact number "<mobileNumber>"
    And user scrolls up and enters new mobile number "<mobileNumber>" "<updateNumber>" on checkout page
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user waits for "5" seconds
    And user click on "Order Details"
    Then user validates order details screen for contact number "<updateNumber>"
    And the user go back from Order Details
    Then click on close order status
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | updateNumber |
      | 5550001348   | 39216   | 5550008045   |

  @DIGIX-T2034
  Scenario Outline: DIGIX-T2034_[US][Delivery][Order Placement/Checkout] Verify the Checkout page and Order Details page after [updating Driver Instructions element]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName   |
      | Big Gulp Mt Dew 30oz|
    Then user select the delivery address "<storeId>"
    And user taps on 7Eleven from home if 7Now otherwise taps on Order
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates default selected driver instruction Leave at door
    And user updates driver instructions to "Hand it to me"
    And user verifies able to exit from Driver instructions
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user verifies updated driver instructions in order details

    Examples:
      | mobileNumber | storeId |
      | 5550001370   | 39216   |


  @DIGIX-T1932
  Scenario Outline:DIGIX-T1932_[US][Delivery][Order Placement/Checkout] Verify the persistence of [Free Utensils]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName               |
      | Small Slurpee Cherry 12oz |
    Then user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    Then user verifies Add free utensils checkbox is unchecked
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
#    And verifies the "utensils_required" attribute is shown correctly as "false" in "consumer_orders" collection in DB for "OrderID"
    And user close order status screen
    When the user taps on category "Best Sellers"
    And the user add 1 "Slurpee Cherry 30oz" products from product list page
    And the user taps on view cart button
    And user checks the checkbox for Add free utensils
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
#    And verifies the "utensils_required" attribute is shown correctly as "true" in "consumer_orders" collection in DB for "OrderID"

    Examples:
      | mobileNumber |
      | 5550001226   |


  @DIGIX-T1945
  Scenario Outline:DIGIX-T1945_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Price summary]
    Given the user logs in with "<mobileNumber>" and add product when order type is "Delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Lays Classic 8oz|
    Then verify user is on the home page
    Then user select the delivery address "39216"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user verifies checkout page when OrderType is "delivery", store is "39216"
    And user validates Price summary on checkout screen

    Examples:
      | mobileNumber |
      | 5550001339   |

  @DIGIX-T2068
  Scenario Outline:DIGIX-T2068_[US][Pickup][Order Placement/Checkout] Verify the persistence of [Free Utensils]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                |
      | Small Hot Chocolate 12oz |
    Then user select the pickup store "39216"
    Then the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    Then user verifies Add free utensils checkbox is unchecked
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
#    And verifies the "utensils_required" attribute is shown correctly as "false" in "consumer_orders" collection in DB for "OrderID"
    And user close order status screen
    And the user navigates to Seven-Eleven screen
    When the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user navigates to cart screen
    And user checks the checkbox for Add free utensils
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user waits for "10" seconds
#    And verifies the "utensils_required" attribute is shown correctly as "true" in "consumer_orders" collection in DB for "OrderID"

    Examples:
      | mobileNumber |
      | 5550001382   |

  @DIGIX-T2110
  Scenario Outline:DIGIX-T2110_[CA][Pickup][Order Placement/Checkout] Verify the Checkout page for [Price summary]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Pepsi 2L|
    Then user select the pickup store "32107"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies checkout page when OrderType is "pickup", store is "32107"
    And user validates price Summary on checkout screen with applicable discount when products added are 1 for "pickup" and country "CA"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"

    Examples:
      | mobileNumber |
      | 5550001392   |

  @DIGIX-T2037 @reexe
  Scenario Outline: DIGIX-T2037_[US][Delivery][Order Placement/Checkout] Verify the Checkout page when Age restricted items are added. [Driver Instructions]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
#      | productName    |
#      | VUSE Alto Rich Tabacco Pod 1.8%|
      | productName     |
      | Newport Box 100 |
    Then  user select the delivery address "38463"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user validates checkout screen "<mobileNumber>","delivery","<storeId>"
    Then the user clicks on i button of Hand it to me
    And verify Delivery of Restricted Items popup
    And the user taps on Close button
    Then the user clicks on Hand it to me field arrow
    And verify Driver Instructions popup message and Add a note for the driver fields
    And the user taps on Done button

    Examples:
      | mobileNumber | storeId |
      | 5550001344   | 38463   |


  @DIGIX-T2050
  Scenario Outline: DIGIX-T2050_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Convenience Fee -Subscribed User]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Chupa Chups Assorted Lollipops 0.4oz|

    Then user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    And verify the cart subtotal should be less than 1
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user is navigated to checkout screen
    Then the user taps on i button in the Taxes & Fees
    And verify the convenience fee should be 0.99
    And the user close taxes and fees popup
    And user click on back button on checkout page
    Then verify user is on the cart page

    And user click on close cart screen button
    And the user navigates to Seven-Eleven screen

    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP

    And the user navigates to cart screen
    And verify the cart subtotal should be less than 10
    And user taps on continue to checkout button

    And verify Last chance before checkout screen
    Then user is navigated to checkout screen
    Then verify the convenience fee should be 14.7% of cart subtotal
    And the user close taxes and fees popup
    And user click on back button on checkout page
    Then verify user is on the cart page

    And user click on close cart screen button
    And the user go back to previous page
    And the user navigates to Seven-Eleven screen

    And the user taps on category "Only At 7-Eleven"
    Then the user the add 3 product from PLP

    And the user navigates to cart screen
    And verify the cart subtotal should be greater than 3
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user is navigated to checkout screen
    Then verify the convenience fee should be 14.7% of cart subtotal
    And the user close taxes and fees popup
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"
    Then user click on "Order Details"

    Then verify the convenience fee should be 14.7% of cart subtotal in order details page

    Examples:
      | mobileNumber |
      | 5550001374   |


  @DIGIX-T2051
  Scenario Outline: DIGIX-T2051_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Convenience Fee - Subscribed User]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user taps on category "Breakfast All Day"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user is navigated to checkout screen
    Then the user taps on i button in the Taxes & Fees
    And verify the convenience fee should be 0.50
    And the user close taxes and fees popup
    And user click on back button on checkout page
    Then verify user is on the cart page
    And user update the product quantity to 2
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user is navigated to checkout screen
    Then the user taps on i button in the Taxes & Fees
    And verify the convenience fee should be 0.50
    And the user close taxes and fees popup
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details


    Examples:
      | mobileNumber |
      | 5550001375   |

  @DIGIX-T1975 @reexe
  Scenario Outline: DIGIX-T1975_[US][Delivery][Order Placement/Checkout] Verify the [Order Confirmation & Status Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user navigates to 7-Eleven tab
    When the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then user validates checkout screen "<mobileNumber>","delivery","39216"
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"
    Then user click on "Order Details"
    And verify user is on the Order Details Page and user validates order details


    Examples:
      | mobileNumber |
      | 5550001341   |

  @DIGIX-T1996 @reexe1
  Scenario Outline: DIGIX-T1996_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Pickup Store element]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    And user navigates to 7-Eleven tab
    When the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user validates checkout screen "<mobileNumber>","pickup","38463"
    And user navigates to home screen from checkout page
    And verify user is on the home page
    Then user select the pickup store "39216"
    And the user taps on view cart button
    And user taps on continue to checkout button
    When User makes payment with "Default" card
    And user clicks on order details to verify updated address

    Examples:
      | mobileNumber | storeId |
      | 5550001346   | 39216   |


  @DIGIX-T1939 @reexe1
  Scenario Outline: DIGIX-T1939_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Delivery Time]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user navigates to 7-Eleven tab
    When the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates checkout screen "<mobileNumber>","delivery","39216"
    Then user verifies that the delivery time is between 23 and 33 minutes
    When user click on delivery time i button
    Then user verify delivery time i button information
    Then user verifies delivery time i button close buttons

    Examples:
      | mobileNumber |
      | 5550001323   |

  @iOS
  @DIGIX-T1995
  Scenario Outline: DIGIX-T1995_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Pickup Time element]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates checkout screen "<mobileNumber>","pickup","39216"
    And user verify pickup time should be "min"
    Examples:
      | mobileNumber |
      | 5550001345   |

  @DIGIX-T2046
  Scenario Outline: DIGIX-T2046_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Small Basket Fee - Non Subscribed User]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    Then the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on taxes and fee icon for delivery
    And verify taxes and fees popup appeared with details
    Then verify small basket fee is "1.99"
    And user close taxes and fees details
    And user click on back arrow
    Then user click on close cart screen button
    And user click on back button on best seller screen
    Then user click on home page
    And the user navigates to Seven-Eleven screen
    Then the user taps on category "Deals"
    Then the user the add 6 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on taxes and fee icon for delivery
    And verify taxes and fees popup appeared with details
    Then verify small basket fee is "0.00"



    Examples:
      | mobileNumber |
      | 5550001359   |

  @DIGIX-T2047
  Scenario Outline: DIGIX-T2047_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Convenience Fee - Non Subscribed User]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Chupa Chups Assorted Lollipops 0.4oz|

    And user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on taxes and fee icon for delivery
    And verify taxes and fees popup appeared with details
    Then verify the Convenience fee
    And user close taxes and fees details
    And user click on back arrow
    And user click on add items
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on taxes and fee icon for delivery
    And verify taxes and fees popup appeared with details
    Then verify the Convenience fee
    And user close taxes and fees details
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    And verify the convenience fee on order detail page
    And the user go back from Order Details
    Then click on close order status
    Then the user taps on back button for category "Best Sellers" in PLP page if exists
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001371   |

  @DIGIX-T1943
  Scenario Outline: DIGIX-T1943_[CA][Delivery][Order Placement/Checkout] Verify the Checkout page for [Cart Summary element]
    Given the user logs in with "<mobileNumber>"
    Then  user select the delivery address "33660"
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then verify user is on the checkout screen
    And verify no of items in the cart summary
    And the user taps on Cart Summary
    Then verify cart summary details when added products are 1
    And the user close cart summary
    And verify no of items in the cart summary
    And the user taps on Cart Summary
    And user close cart summary by scrolling the page
    Then verify user is on the checkout screen

    Examples:
      | mobileNumber |
      | 5550001337   |

  @DIGIX-T2109
  Scenario Outline:DIGIX-T2109_[CA][Delivery][Order Placement/Checkout] Verify the Checkout page for [Price summary]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName          |
      | Enlightened Caramel Fudge |
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies checkout page when OrderType is "delivery", store is "32107"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"

    Examples:
      | mobileNumber |
      | 5550001393   |

  @DIGIX-T2076
  Scenario Outline: DIGIX-T2076_[CA][Pickup][Order Placement/Checkout] Verify the behaviour of [Upsell screen during change in the cart]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "25878"
    And the user navigates to Seven-Eleven screen
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify user is on Last Chance Before Checkout page
    And user click on back btn from the Upsell page
    Then verify user is on cart page
    Then user clicks on continue to checkout button
    And verify user is on Checkout page
    Then user click on back button from Checkout page
    And the user scroll up
    And the user taps on add items
    Then the user waits for "5" seconds
    Then the user click back button on SubCategory for ios only
    And the user taps on category "Deals"
    Then the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify user is on Last Chance Before Checkout page
    And user click on back btn from the Upsell page

    Examples:
      | mobileNumber |
      | 5550001388   |

  @DIGIX-T2102
  Scenario Outline: DIGIX-T2102_[CA][Delivery][Order Placement/Checkout] Verify the Checkout page for [Bag Fee]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "<storeId>"
    And the user taps on category "Recently Bought Items"
    And the user go to product "Monster Energy 710ml"
    And the user add product to cart
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then the user taps on i button in the Taxes & Fees
    And verify the bag fee should be 0.10
    Then user click on x icon
    Then user click on back button from Checkout page
    Then verify user is on cart page
#    And the user scroll up
    And the user taps on add items
    And the user search on 7 eleven for "Coke Classic 2L"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then the user taps on i button in the Taxes and Fees
    And verify the bag fee should be 0.10
    Then user click on x icon
    And verify user is on Checkout page
    And the user click on pay button
    Then user click on "Order Details"
    And user scroll to "Total"
    Then the user taps on i button in the Taxes and Fees on Order Details page
    And verify the bag fee should be 0.10

    Examples:
      | mobileNumber | storeId |
      | 5550001265   | 32656   |

  @DIGIX-T2084
  Scenario Outline:DIGIX-T2084_[US][Pickup][Order Placement/Checkout] Verify the [Elements in the Checkout page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "<StoreID>"
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And verify pickup elements on checkout screen are visible for section "pickup time"
    And verify pickup elements on checkout screen are visible for section "pickup store" with "<StoreID>"
    And verify pickup elements on checkout screen are visible for section "your contact number" with "<mobileNumber>"
    And verify pickup elements on checkout screen are visible for section "update contact number" with "<updatedMobileNumber>"
    And verify pickup elements on checkout screen are visible for section "cart summary"
    And verify pickup elements on checkout screen are visible for section "item subtotal"
    And verify pickup elements on checkout screen are visible for section "taxes and fees"
    And verify pickup elements on checkout screen are visible for section "total"
    And verify pickup elements on checkout screen are visible for section "pay button"
    And verify delivery elements are not visible on checkout screen for pickup

    Examples:
      | mobileNumber | StoreID | updatedMobileNumber |
      | 5550001391   | 41940   | 5550001605          |

  @DIGIX-T2026 @reexe1
  Scenario Outline: DIGIX-T2026_[US][Pickup][Order Placement/Checkout] Verify the Checkout and order details page after [updating Your Contact Number]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Pepsi 2L    |
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user validates checkout screen for "<mobileNumber>","pickup","39216"
    And user verifies for pickup delivery details are not present in checkout
    And user scrolls up and enters new mobile number "<mobileNumber>" "<newMobileNumber>" on checkout page
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And user validates updated contact number "<newMobileNumber>" on order details page

    Examples:
      | mobileNumber | newMobileNumber |
      | 5550001349   | 5550001123      |


  @DIGIX-T2033
  Scenario Outline: DIGIX-T2033_[US][Delivery][Order Placement/Checkout] Verify the Checkout and order details page after [updating Your Contact Number]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Pepsi 2L    |
    And user select the delivery address "39216"
    Then the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates checkout screen for "<mobileNumber>","delivery"
    And user scrolls up and enters new mobile number "<mobileNumber>" "<newMobileNumber>" on checkout page
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And user validates updated contact number "<newMobileNumber>" on order details page

    Examples:
      | mobileNumber | newMobileNumber |
      | 5550001369   | 5550003122      |

  @DIGIX-T2056
  Scenario Outline: DIGIX-T2056_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Delivery Fee - Non Subscribed User]
    Given the user logs in with "<mobileNumber>"
    And user select the delivery address "38463"
    And the user navigates to Seven-Eleven screen
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then verify delivery fee
    Then the user go back to previous page from checkout page
    And the user taps on add items button on cart page
    Then the user click back button on SubCategory for ios only
    And the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user waits for "2" seconds
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then verify delivery fee
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details

    Examples:
      | mobileNumber |
      | 5550001376   |


  @DIGIX-T2057 @7NOrderDetails
  Scenario Outline: DIGIX-T2057_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Delivery Fee -Subscribed User]
    Given the user logs in with "<mobileNumber>"
    And user select the delivery address "38463"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Ices"
    Then the user validates "Ices" text is present on the screen
    And the user the add 1 product from PLP
    And the user taps on view cart button
    Then user update the product quantity to 10
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then verify delivery fee is zero
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details

    Examples:
      | mobileNumber |
      | 5550001377   |

  @DIGIX-T2039
  Scenario Outline: DIGIX-T2039_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Order Status Visibility Post-Payment and from Home Screen]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      | Coke Classic 2L |
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user clicks on close button
    Then user verifies order status in home page

    Examples:
      | mobileNumber |
      | 5550001355   |

  @DIGIX-T2040
  Scenario Outline: DIGIX-T2040_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Order Status Visibility Post-Payment and from Home Screen]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Red Bull 12oz|

    Then user select the pickup store "39216"
    And the user taps on view cart button
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user clicks on close button
    And the user waits for "10" seconds
    Then user verifies order status in home page

    Examples:
      | mobileNumber |
      | 5550001356   |


  @DIGIX-T2112
  Scenario Outline: DIGIX-T2112_[CA][Delivery][Order Placement/Checkout] Verify the  Checkout page for [Convenience Fee]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName          |
      | Chocolate Chunk Chip |
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    And user checks the item subtotal and tax
    And user taps on continue to checkout button
    And the user waits for "4" seconds
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on taxes and fee icon for delivery
    Then convenience fees should be displayed
      | Fee Name        | Expected Value |
      | Convenience Fee | lesser_than_1  |
    And user close taxes and fees details
    Then the user go back to previous page from checkout page
    And the user waits for "5" seconds
    And user validate details for Cart screen
    And user add following products to cart via API when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName                              |
      | Haagen Daz Chocolate Peanut Butter 450ml |
    And user click on close cart screen button
    And the user navigates to cart screen
    And user checks the item subtotal and tax
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    Then verify the convenience fee should be 0.11 of cart subtotal
    And user close taxes and fees details
    Then the user go back to previous page from checkout page
    And the user waits for "5" seconds
    And user validate details for Cart screen
    And user add following products to cart via API when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName                               |
      | Large Meat lovers Pizza 14"               |
      | 10 Buffalo Wings - Crispy Classic Chicken |
    And user click on close cart screen button
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user verifies item subtotal on checkout
    Then user click on taxes and fee icon for delivery
    And verify the convenience fee should be 3.00
    And the user close taxes and fees popup
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"
    Then the user navigates to Order Details
    Then the user scroll down till "Total" reached
    Then the user taps on i button in the Taxes and Fees on Order Details page
    Then convenience fees should be displayed
      | Fee Name        | Expected Value |
      | Convenience Fee | greater_than_2 |

    Examples:
      | mobileNumber |
      | 5550001397   |

  @DIGIX-T2113
  Scenario Outline: DIGIX-T2113_[CA][Pickup][Order Placement/Checkout] Verify the  Checkout page for [Convenience Fee]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName          |
      | Chocolate Chunk Chip |
    Then user select the pickup store "32107"
    And the user navigates to cart screen
    And user checks the item subtotal and tax
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on taxes and fee icon for delivery
    Then convenience fees should be displayed
      | Fee Name        | Expected Value |
      | Convenience Fee | lesser_than_1  |
    And user close taxes and fees details
    And the user waits for "3" seconds
    And user click on back arrow
    And the user waits for "5" seconds
    And user validate details for Cart screen
    And user add following products to cart via API when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName      |
      | Coke Classic 2L |
    And user click on close cart screen button
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user verifies item subtotal on checkout
    Then user click on taxes and fee icon for delivery
    Then verify the convenience fee should be 0.00
    And user close taxes and fees details
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"
    Then the user navigates to Order Details


    Examples:
      | mobileNumber |
      | 5550001398   |


  @DIGIX-T1941
  Scenario Outline:DIGIX-1941-[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Your Contact Number element]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Small Hot Chocolate 12oz|
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
  Then user select the delivery address "39216"
    And the user navigates to cart screen
    Then user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then the user updates incorrect contact number "5550010000" and cancels
    Then the user updates correct contact number "<mobileNumber>" and done
    Then user validates checkout screen "<mobileNumber>","delivery","39216"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And user validates updated contact number "<mobileNumber>" on order details page

    Examples:
      | mobileNumber | storeNo |
      | 5550001324   | 39216   |

  @DIGIX-T2038
  Scenario Outline: DIGIX-T2038_[US][Pickup][Order Placement/Checkout] Verify the Checkout page when Age restricted items are added [Instructions]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    And user add following products to cart via API when order type is "pickup", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName         |
      | Marlboro Gold Box King |
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the pickup store "38463"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And verify the ID Verification Required message for pickup

    Examples:
      | mobileNumber |
      | 5550001354   |


  @DIGIX-T2036 @24july
  Scenario Outline: DIGIX-T2036_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for Driver Tip population based on Item Total [Maximum Tip]
    Given the user logs in with "<mobileNumber>" and add product when order type is "Delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Diet Pepsi 20oz|
    Then  user select the delivery address "<storeId>"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user click on driver tip arrow
    Then the default tip selected should be "$3.00"
    And the available tip options should be "$2.00" and "$4.00"
    Then user click on back button of DriverTip
    Then user click on back arrow
    And user increase the product quantity for "Diet Pepsi 20oz" by 6 by using product name
    And the user validate product price should more than 16
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    Then user click on driver tip arrow
    Then the default tip selected should be "$4.00"
    And the available tip options should be "$3.00" and "$5.00"
    Then user click on back button of DriverTip
    Then user click on back arrow

    And user increase the product quantity for "Diet Pepsi 20oz" by 6 by using product name
    And the user validate product price should more than 26

    And user taps on continue to checkout button
    And the user waits for "2" seconds
    Then user click on driver tip arrow
    Then the default tip selected should be "$5.00"
    And the available tip options should be "$4.00" and "$6.00"
    Then user click on back button of DriverTip
    Then user click on back arrow

    And user increase the product quantity for "Diet Pepsi 20oz" by 4 by using product name
    And the user validate product price should more than 31
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    Then user click on driver tip arrow
    Then the default tip selected should be "$6.00"
    And the available tip options should be "$5.00" and "$8.00"
    Then user click on back button of DriverTip
    Then user click on back arrow

    And user click on close cart screen button
    And the user navigates to cart screen
    And user add following products to cart via API when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName    |
      | Chicken |
    And the user taps on add items on cart page
    And user increase the product quantity for "Diet Pepsi 20oz" by 5 by using product name
    And the user validate product price should more than 41
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    Then user click on driver tip arrow
    Then the default tip selected should be "$7.00"
    And the available tip options should be "$6.00" and "$9.00"
    Then user click on back button of DriverTip
    Then user click on back arrow

    And user increase the product quantity for "Diet Pepsi 20oz" by 5 by using product name
    And the user validate product price should more than 51
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    Then user click on driver tip arrow
    Then the default tip selected should be "$9.00"
    And the available tip options should be "$7.00" and "$12.00"
    Then user click on back button of DriverTip
    Then user click on back arrow

    And user increase the product quantity for "Diet Pepsi 20oz" by 5 by using product name
    And the user validate product price should more than 61
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    Then user click on driver tip arrow
    Then the default tip selected should be "$10.00"
    And the available tip options should be "$8.00" and "$15.00"
    Then user click on back button of DriverTip

    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    Then user validate the driver tip on order details page

    Examples:
      | mobileNumber |  | storeId |
      | 5550001343   |  | 39216   |

  @DIGIX-T2072
  Scenario Outline:DIGIX-T2072_[CA][Delivery][Order Placement/Checkout] Verify the behaviour of [Upsell screen during no change in the cart]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName |
      | Pepsi 2L    |
    Then user select the delivery address "32107"
    And the user waits for "1" seconds
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify user is on the upsell page
    And user click on back btn from the Upsell page
    And verify user is on the cart page
    And the user waits for "1" seconds
    And user taps on continue to checkout button
    And the user waits for "1" seconds
    And user click on back arrow
    And the user waits for "1" seconds
    Then user update the product quantity to 2
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And the user waits for "2" seconds

    Examples:
      | mobileNumber |
      | 5550001385   |

  @DIGIX-T2073
  Scenario Outline:DIGIX-T2073_[US][Delivery][Order Placement/Checkout] Verify the behaviour of [Upsell screen during change in the cart]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Small Hot Chocolate 12oz|
    Then user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify user is on the upsell page
    And user click on back btn from the Upsell page
    And verify user is on the cart page
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    And user click on back arrow
    And the user waits for "3" seconds
    And verify user is on the cart page
    And the user scroll up
    And the user taps on add items button on cart page
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user waits for "2" seconds
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify user is on the upsell page
    And verify Last chance before checkout screen
    And the user waits for "2" seconds

    Examples:
      | mobileNumber |
      | 5550001386   |

  @DIGIX-T2075
  Scenario Outline:DIGIX-T2075_[US][Pickup][Order Placement/Checkout] Verify the behaviour of [Upsell screen during no change in the cart]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "39216"
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify user is on the upsell page
    And user click on back btn from the Upsell page
    And verify user is on the cart page
    And the user waits for "2" seconds
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    And user click on back arrow
    And the user waits for "3" seconds
    Then user update the product quantity to 2
    And user taps on continue to checkout button
    And the user waits for "2" seconds
    Then verify user is on the checkout screen

    Examples:
      | mobileNumber |
      | 5550001387   |

  @DIGIX-T1974 @reexe1
  Scenario Outline: DIGIX-T1974_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Payment method when no Payment is saved]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "39216"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then verify order details on checkout for delivery "<mobileNumber>"
    And user Select the payment method charvon
    Then user verify the payment methods
    Then user click on credit or debit card
    And user validate the Add credit or debit Card screen
    Then user click on credit or debit card
    Then user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<zipCode>" "<firstName>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then user validate card details under payment methods in order details page

    Examples:
      | mobileNumber | cardNumber       | expiryDate | cvc | zipCode | firstName | lastName | country | email             |
      | 5550004135   | 4242424242424242 | 12/26      | 123 | 39216   | Charity   | Reilly   | US      | 1340@testmail.com |


  @DIGIX-T2031
  Scenario Outline: DIGIX-T2031_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Payment method when no Payment is saved]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the pickup address for new user "38463"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validates details on pickup checkout page for "38463" "<mobileNumber>"
    And user Select the payment method charvon
    Then user verify the payment methods
    Then user click on credit or debit card
    And user validate the Add credit or debit Card screen
    Then user click on credit or debit card
    Then user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<zipCode>" "<firstName>"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then user validate card details under payment methods in order details page

    Examples:
      | mobileNumber | cardNumber       | expiryDate | cvc | zipCode | firstName | lastName | country | email             |
      | 5550004136   | 4242424242424242 | 12/26      | 123 | 38463   | Charity   | Reilly   | US      | 1352@testmail.com |



  @DIGIX-T2032 @Jan19Op
  Scenario Outline: DIGIX-T2032_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Payment method when Payment is saved]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
#    And User search for "Pizza" by using search type "Keyword"
#    And the user waits for "5" seconds
#    And the user the add 1 product from PLP

#    And user searches for "7-Select Iced Cappuccino Vanilla 13.7oz"
#    And the user add product after viewing
    Then user clicks on "convenience" Category
    And user select "Fresh Food" subcategory
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    #And verify order details on pickup checkout page
    And user validates checkout screen for "<mobileNumber>","delivery","33126"

    ##############
#    Then user select the add payment method
#    Then user verify the payment methods
#    Then user click on credit or debit card
#    Then user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<zipCode>" "<firstName>"
#    And verify the added "Card" details in checkout page
#    And user click on added payment method
#    Then user click on 7Eleven wallet and close the pop up
#    Then user click on load with payment method
#    Then user add some amount to the wallet and click on Load Wallet
#    And the user waits for "5" seconds

    And user select the add payment method
    And user add new Credit or Debit card for account

    And user Select the payment method charvon
    Then The User click on the Payment method  and select 7-Eleven Wallet
    Then click on cross on screen of 7 eleven wallet
    And Click on Load with Payment method
    And the user select payment method as credit card to load wallet
    Then the user  add the any amount and click on load wallet
    Then The user close the load with payment method screen
#    And the user click on pay button


#    Adding screen refresh steps to get wallet details reflected
    Then user click on back arrow
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    And verify the added "Wallet" details in checkout page
    When User makes payment with "7Eleven Wallet" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
#    Then user validate card details under payment methods in order details page
    Then user validate payment method in order details page

    Examples:
      | mobileNumber | cardNumber       | expiryDate | cvc | zipCode | firstName | lastName | country | email             |
      | 5550005248   | 4242424242424242 | 12/26      | 123 | 26369   | Charity   | Reilly   | US      | 4137@testmail.com |


  @DIGIX-T1940
  Scenario Outline:DIGIX-T1940_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Delivery To element]
  Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "33006", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Red Bull 12oz|
    Then user select the delivery address "33006"
    And the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validate partial text "3201 Independence Ave" is displayed
    Then user verify text "Pickup Time" is not displayed
    Then user verify text "Pickup Store" is not displayed
    Then user click on back arrow
    Then user click on cross button on cart page
    And user click on home page
    Then user select the delivery address "39216"
  And the user navigates to Seven-Eleven screen
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validate partial text "15185 Preston Rd" is displayed
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then user validate partial text "15185 Preston Rd" is displayed

    Examples:
      | mobileNumber |
      | 5550001368   |

  @DIGIX-T2029 @reexe1
  Scenario Outline:DIGIX-T2029_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Cart Summary element]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      | Lays Classic 8oz |
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates checkout screen for "<mobileNumber>","pickup","39216"
    Then the user taps on Cart Summary
    Then user calculate cart summary of 1 items in checkout page
    Then the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details


    Examples:
      | mobileNumber |
      | 5550001350   |

  @DIGIX-T2030 @demo1
  Scenario Outline:DIGIX-T2030_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Price summary]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Pepsi 2L    |
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates checkout screen for "<mobileNumber>","pickup","39216"
    Then user validates Price summary on checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Examples:
      | mobileNumber |
      | 5550001351   |

  @DIGIX-T2035
  Scenario Outline:DIGIX-T2035_[CA][Delivery][Order Placement/Checkout] Verify the Checkout page for [Maximum Driver Tip]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Diet Pepsi 2L|
    Then user select the delivery address "32107"
    Then the user navigates to cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then verify order details on checkout for delivery "<mobileNumber>"
    Then user verify text "100% of tip goes to your driver(s)" is displayed
    Then user click on driver tip arrow
    Then user click on back button of DriverTip
    Then user click on driver tip arrow
    Then clicks on option Other
    Then user input the value "30.00" as a driver tip
    Then user verify text "Maximum tip is $30.00" is not displayed
    Then user input the value "30.05" as a driver tip
    Then user verify text "Maximum tip is $30.00" is displayed
    Then user input the value "25.00" as a driver tip
    Then user click on element "Add Tip"
    Then user verify text "$25.00" is displayed
    Then user click on element "Add Tip"
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    Then user validate the driver tip on order details page


    Examples:
      | mobileNumber |
      | 5550001342   |

  @DIGIX-T2048
  Scenario Outline: DIGIX-T2048_[US][Pickup][Order Placement/Checkout] Verify the Checkout page for [Convenience Fee - Non Subscribed User]
    Given the user logs in with "<mobileNumber>" and add product when order type is "Pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Dr Pepper 20oz|
    Then user select the pickup store "39216"

    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then the user waits for "10" seconds
    And verify Last chance before checkout screen
    Then the user taps on i button in the Taxes & Fees
    And verify taxes and fees popup appeared with details
    And verify the convenience fee should be 0.50
    And the user close taxes and fees popup
    When User makes payment with "Default" card
    And the user navigates to Order Details


    Examples:
      | mobileNumber |
      | 5550001372   |


  @DIGIX-T2049
  Scenario Outline: DIGIX-T2049_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Small Basket Fee -Subscribed User]
    Given the user logs in with "<mobileNumber>" and add product when order type is "Delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Big Gulp Mt Dew 30oz|
    Then user select the delivery address "39216"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    And Click on i in the Taxes & Fees and verify popup screen
    Then verify small basket fee is "0.00"
    And user close taxes and fees details
    And user click on back arrow
    And user update the product quantity to 6
    And the user taps on add items button on cart page
    Then the user taps on category "Best Sellers"
    And the user the add 4 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user click on taxes and fee icon
    Then verify small basket fee is "0.00"
    And user close taxes and fees details
    Then the user click on pay button
    And click on view order status and get "OrderID"
    Then the user navigates to Order Details
    Then verify small basket fee in order details Page

    Examples:
      | mobileNumber |
      | 5550001373   |

  @DIGIX-T2101
  Scenario Outline: DIGIX-T2101_[CA][Delivery][Order Placement/Checkout] Verify the Checkout page for [Small Basket Fee]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Large Meat lovers Pizza 14"|
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user click on taxes and fee icon
    And Click on i in the Taxes & Fees and verify popup screen
    Then verify small basket fee is "2.00"
    And user close taxes and fees details
    And user click on back arrow
    And user update the product quantity to 2 in Cart
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user click on taxes and fee icon
    Then verify small basket fee is "0.00"
    And user close taxes and fees details
    Then the user click on pay button
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    Then verify small basket fee in order details Page


    Examples:
      | mobileNumber |
      | 5550001403   |

  @DIGIX-T1944
  Scenario Outline: DIGIX-T1944_[CA][Delivery][Order Placement/Checkout] Verify the Checkout page for [Driver Tip element]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    And user add following products to cart via API when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Enlightened Caramel Fudge|
    Then the user logs in the app using "<mobileNumber>"
    Then the user waits for "5" seconds
    Then user close feedback popup
    And verify user is on the home page
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    Then user verifies driver tip
    Then user clicks on i button
    And user close the driver tip popup
    Then user clicks on arrow beside Driver tip
    Then user selecting $4
    Then clicks on Add Tip
    Then user clicks on the arrow button again
    Then clicks on option Other
    Then user will update tip accordingly $20
    Then user clicks on Add Tip again
#    Then  clicks on Add Tip
#    Then user  will go inside the Driver's tip
#    Then  user clicks on X
    Then user clicks on pay button
    Then click on view order status and get "OrderID"
    Then user clicks on order details to see driver Tip Added

    Examples:
      | mobileNumber | storeId |
      | 5550001338   | 39216   |


  @DIGIX-T2069 @Jan19Op
  Scenario Outline: DIGIX-T2069_[CA][Delivery][Order Placement/Checkout] Verify the Checkout page when Age restricted items are added. [Driver Instructions visibility]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    And User search for "Coke Classic 2L" by using search type "Keyword"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user is navigated to checkout screen
    And user validates default selected driver instruction Leave at door
    And user click on back button on checkout page
    Then verify user is on the cart page
    Then the user closes the cart
    And the user taps on view cart button
    And the user taps on add items on cart page
    And the user search on 7 eleven for "Two Ocean's Sauvignon Blanc 750ml"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    Then user is navigated to checkout screen
    And verify Hand it to me option is selected by default
    And verify Leave at door option is not available
    And verify the ID Verification Required message
    Then the user clicks on i button of Hand it to me
    And verify Delivery of Restricted Items popup
    And the user taps on Close button
    Then the user clicks on Hand it to me field arrow
    And verify Driver Instructions popup message and Add a note for the driver fields
    And the user adds the text "ID Verification Required You must be 19 years of age or older and be present to receive your delivery. You will be asked to verify your ID on the next screen." in Add a note field
    And the user taps on Done button
    And verify added note display correct below Hand it to me section and inside Add Note section


    Examples:
      | mobileNumber |
      | 5550001383   |


  @DIGIX-T2018 @Jan19Op
  Scenario Outline: DIGIX-T2018_[US][Delivery][Order Placement/Checkout] Verify the Checkout page for [Payment method when Payment is saved]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "39216"
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And User search for "Pepsi" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button

    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user validates checkout page for "<mobileNumber>","delivery"
#    And User add the credit or Debit card
#    Then the saved payment method be visible
#    And Click on Payment Method
#    Then The User click on the Payment method  and select 7-Eleven Wallet
#    Then click on cross on screen of 7 eleven wallet
#    And Click on Load with Payment method
#    And the user select payment method as credit card to load wallet
#    Then the user  add the any amount and click on load wallet
#    Then The user close the load with payment method screen
#    And the user click on pay button
#    And user select the add payment method
#    And user add new Credit or Debit card for account

    And user select the add payment method
    And user add new Credit or Debit card for account

    And user Select the payment method charvon
    Then The User click on the Payment method  and select 7-Eleven Wallet
    Then click on cross on screen of 7 eleven wallet
    And Click on Load with Payment method
    And the user select payment method as credit card to load wallet
    Then the user  add the any amount and click on load wallet
    Then The user close the load with payment method screen
#    And the user click on pay button


#    Adding screen refresh steps to get wallet details reflected
    Then user click on back arrow
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen

    And verify the added "Wallet" details in checkout page
    When User makes payment with "7Eleven Wallet" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
#    Then user validate card details under payment methods in order details page
    Then user validate payment method in order details page


    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode |  | country |
      | 5550005249   | 1347@testmail.com | Dierdre   | Osinski  | 32803   |  | US      |
