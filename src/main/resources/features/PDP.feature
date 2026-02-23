###  @7NowPDP tag is used to run in 7Now app and @7ElevenPDP is used to run in 7Eleven app
Feature: ProductDetailPage
  ### Applicable for 7Now only
  @DIGIX-T3565 @7NowPDP
  Scenario: DIGIX-T3565_Validate if Guest user can view Age restricted items
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    And the user taps on dont locate me
    Then the guest user select delivery address for "15300 Preston rd Frisco"
    And user taps on "7-Eleven" tab from home for "7Now" app
    Then user select "Beer & Seltzer" subcategory
    Then User should be able to see the list of age restricted items under the menu

  @DIGIX-T3566 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3566-[Restaurant] PDP_Editing multiple existing items in cart
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Laredo Taco Company"
    And user waits explicitly 8 seconds max for element "Search" to appear
    And user add product "Fresh-made Guacamole" with "Small 4-oz" modifiers for restaurant
    And user waits explicitly 8 seconds max for element "Search" to appear
    And user add product "Fresh-made Guacamole" with "Large 6-oz" modifiers for restaurant
    And user waits explicitly 8 seconds max for element "Search" to appear
    And the user taps on specific product by name "Fresh-made Guacamole"
    And the user validates "Fresh-made guacamole includes avocado and our fresh-made pico de gallo" text or content is present on the screen
    And user waits explicitly 5 seconds max for element "2 x Fresh-made Guacamole in cart" to appear
    And user click on "2 x Fresh-made Guacamole in cart"
    And the user validates "Select Order to Edit" text or content is present on the screen
    And user validates "Fresh-made Guacamole" is present in "Select Order to Edit" screen
    And user validates "Small 4-oz" is present in "Select Order to Edit" screen
    And user validates "Large 6-oz" is present in "Select Order to Edit" screen
    And user taps on "Large 6-oz" item present in "Select Order to Edit" screen
    And user waits explicitly 5 seconds max for element "Update Item" to appear
    And the user validates "Required" text or content is present on the screen
    And user clicks on "Small 4-oz"
    And user click on "Update Item"
    And user waits explicitly 8 seconds max for element "View Cart" to appear
    And the user taps on specific product by name "Fresh-made Guacamole"
    And user click on "2 x Fresh-made Guacamole in cart"
    And the user validates "Select Order to Edit" text or content is present on the screen
    And user validates "Fresh-made Guacamole" is present in "Select Order to Edit" screen
    And user validates "Small 4-oz" is present in "Select Order to Edit" screen
    And user validates "Large 6-oz" is present in "Select Order to Edit" screen

#    Examples:
#      | mobileNumber |
#      | 5550003770   |
#      | 5550003771   |
#      | 5550003772   |
#      | 5550003773   |

  @DIGIX-T3567 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3567-[Restaurant] PDP_Navigation to PDP Summary & page view
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Pei Wei"
    And user waits explicitly 8 seconds max for element "Search" to appear
    And the user taps on specific product by name "Yuzu Berry Lemonade"
    And user add item to cart
    And user waits explicitly 10 seconds max for element "Search" to appear
    And the user taps on specific product by name "NEW! Firecracker Shrimp"
    And user waits explicitly 5 seconds max for element "Add to Cart" to appear
    And the user validates "Crispy shrimp, tossed in our sweet and spicy Firecracker sauce and topped with scallions" text or content is present on the screen
    And user clicks on "Shrimp"
    And user click on "Substitute Protein"
    And user validates "Chicken" is present in "Substitute Protein" screen
    And user click on "Chicken"
    And user click on "Save Selections"
    And user waits explicitly 5 seconds max for element "Add to Cart" to appear
    And the user scroll to visible text "Additional Options."
    And user clicks on "White Rice"
    And user clicks on "Extra Protein Options"
    And user waits explicitly 5 seconds max for element "Save Selections" to appear
    And user validates "Extra Shrimp" is present in "Extra Protein Options" screen
    And user click on "Extra Shrimp"
    And user click on "Save Selections"
    And user waits explicitly 5 seconds max for element "Add to Cart" to appear
    And the user add product to cart
    And the user taps on view cart button
    And verify user is on cart page
    And the user validates "Pei Wei" text or content is present on the screen
    And the user validates "NEW! Firecracker Shrimp" text is present on the screen
    And the user validates "Substitute Protein, Chicken, White Rice, Extra Protein Options, Extra Shrimp" text is present on the screen
    And the user validates "Yuzu Berry Lemonade" text is present on the screen

#    Examples:
#      | mobileNumber |
#      | 5550003821   |
#      | 5550003822   |
#      | 5550003823   |
#      | 5550003824   |

  @DIGIX-T3568 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3568-[Restaurant] PDP_Editing item from Summary Page
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Pei Wei"
    And user waits explicitly 8 seconds max for element "Search" to appear
    And the user taps on specific product by name "NEW! Firecracker Shrimp"
    And user waits explicitly 5 seconds max for element "Add to Cart" to appear
    And the user validates "Crispy shrimp, tossed in our sweet and spicy Firecracker sauce and topped with scallions" text or content is present on the screen
    And user click on "Substitute Protein"
    And user validates "Protein Substitutions" is present in "Substitute Protein" screen
    And user click on "NEW! Crispy Tofu"
    And user click on "Save Selections"
    And user waits explicitly 5 seconds max for element "Add to Cart" to appear
    And user clicks on "Edit"
    And user validates "Protein Substitutions" is present in "Substitute Protein" screen
    And user click on "Steak"
    And user click on "Save Selections"
    And user waits explicitly 5 seconds max for element "Add to Cart" to appear
    And the user add product to cart
    And the user taps on view cart button
    And verify user is on cart page
    And the user validates "Pei Wei" text or content is present on the screen
    And the user validates "NEW! Firecracker Shrimp" text is present on the screen
    And the user validates "Substitute Protein, Steak, White Rice" text is present on the screen

#    Examples:
#      | mobileNumber |
#      | 5550003857    |
#      | 5550003844   |
#      | 5550003845   |
#      | 5550003846   |

  @DIGIX-T3569 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3569-[Restaurant] PDP_Error message if required option is not selected
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Pei Wei"
    And user waits explicitly 8 seconds max for element "Search" to appear
    And the user taps on specific product by name "Feast For 6-7"
    And user waits explicitly 5 seconds max for element "Add to Cart" to appear
    And the user validates "Required" content is present on the screen
    And the user add product to cart
    And the user validates "Warning|This is required field. Select from one of the available options." text or content is present on the page

#    Examples:
#      | mobileNumber |
#      | 5550003853   |
#      | 5550003854   |
#      | 5550003855   |
#      | 5550003856   |

  @DIGIX-T3571 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3571_[Restaurant] PDP_Add an item from PDP of a closed restaurant
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Pei Wei"
    And user waits explicitly 8 seconds max for element "Search" to appear
    And verify banner message for closed restaurant in restaurant page
    And the user taps on specific product by name "Yuzu Berry Lemonade"
    And user add item to cart
    And user waits explicitly 8 seconds max for element "Dragon Fruit Lemonade" to appear
    And the user taps on view cart button
    And verify user is on cart page
    And the user validates "Pei Wei" text or content is present on the screen
    And the user validates "Yuzu Berry Lemonade" text or content is present on the screen

#    Examples:
#      | mobileNumber |
#      | 5550003977   |
#      | 5550003978   |
#      | 5550003979   |
#      | 5550003980   |

  @DIGIX-T3572 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3572_[Restaurants] Delete items from PDP
    Given the user logs in the app
    Then user select the delivery address "39216"
    And the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user update the product quantity to 2
    And user clicks on product title
    And user decrease the product quantity by 1 from PDP
    And the user navigates to cart screen
    And user clicks on product title
    Then user validates qty details in selected product pdp page

#    Examples:
#      | mobileNumber |
#      | 5550003991   |
#      | 5550003993   |
#      | 5550003992   |
#      | 5550003986   |

  @DIGIX-T3573 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3573_[Convenience] PLP_Update the quantity of already added item from PLP
    Given the user logs in the app
    Then user select the delivery address "39216"
    And the user navigates to Seven-Eleven screen
    When the user taps on category "Best Sellers"
    And the user add 2 "Steak & Cheese Taquito" products from product list page
    And the user navigates to cart screen
    And user validate details for Cart screen
    And user clicks on product title
    And user decrease the product quantity by 1 from PDP
    And user validate details for Cart screen

#    Examples:
#      | mobileNumber   |
#      | 5550004035    |
#      | 5550004036    |
#      | 5550004037    |
#      | 5550004038    |

  @DIGIX-T3582 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3582-Validate PDP for Promo (Item promo, Marketing desc, short desc, Long desc) (cloned)
    Given the user gets the product promo details from DB and verifies in app for store "39216"
    Then the user logs in the app
    Then user select the delivery address "39216"
    Then verify user is on the home page
    And the user verifies promo details on PLP and PDP

#    Examples:
#      | mobileNumber |
#      | 5550004322   |
#      | 5550004323   |
#      | 5550004324   |
#      | 5550004325   |

  @DIGIX-T3583 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3583_Validate PDP for restricted sale hours
    Given the user logs in the app
    Then user select the pickup store "35550"
    Then user clicks on "convenience" Category
    Then user select "Beer & Seltzer" subcategory
    And the user validates "Limited Sale Hours" text or content is present on the screen
    And the user validates product list page for a label "Limited Sale Hours"
    And the user validates product detail page for a label "Limited Sale Hours" "Alcohol Sale Hours"

#    Examples:
#      | mobileNumber |
#      | 5550004377   |
#      | 5550004378   |
#      | 5550004379   |
#      | 5550004380   |

  @DIGIX-T3588 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3588_PDP with nested modifiers - Verify image is displaying in bottom sheet from Restaurant page search screen
    Given the user logs in the app
    Then user select the delivery address "33126"
    And user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Laredo Taco Company"
    And user waits explicitly 8 seconds max for element "Search" to appear
    And the user taps on specific product by name "Fresh-made Guacamole"
    And user clicks on "Small 4-oz"
    Then user verifies name, image, description and modifiers for product "Fresh-made Guacamole" and for modifier "Small 4-oz"

#    Examples:
#      | mobileNumber |
#      | 5550003969   |
#      | 5550003970   |
#      | 5550003971   |
#      | 5550003972   |

  @DIGIX-T3589 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3589_PDP with nested modifiers - Verify image is displaying in bottom sheet when editing the item
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Laredo Taco Company"
    And user waits explicitly 8 seconds max for element "Search" to appear
    And user add product "Fresh-made Guacamole" with "Small 4-oz" modifiers for restaurant
    And user waits explicitly 8 seconds max for element "Queso" to appear
    And user scroll to "Queso"
    And the user taps on specific product by name "Fresh-made Guacamole"
    And user waits explicitly 5 seconds max for element "1 x Fresh-made Guacamole in cart" to appear
    And the user validates "Fresh-made guacamole includes avocado and our fresh-made pico de gallo" text or content is present on the screen
    And user click on "1 x Fresh-made Guacamole in cart"
    And user waits explicitly 5 seconds max for element "Update Item" to appear
    And the user validates "Fresh-made guacamole includes avocado and our fresh-made pico de gallo" text or content is present on the screen
    Then user verifies name, image, description and modifiers for product "Fresh-made Guacamole" and for modifier "Small 4-oz"

#    Examples:
#      | mobileNumber |
#      | 5550003973   |
#      | 5550003974   |
#      | 5550003975   |
#      | 5550003976   |

  @DIGIX-T3851 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3851_[Restaurant] PDP_Product limits for products without max quantity
    Given the user logs in the app
    Then user select the delivery address "33126"
    Then user taps on "Restaurants" tab from home for "7Now" app
    Then user clicks on "New to Delivery" category for 7Eleven app
    And the user taps on restaurant "Pei Wei"
    And user waits explicitly 8 seconds max for element "Search" to appear
    Then user select restaurant "SMALL SIDES" subcategory
    And the user add 1 "Side of Brown Rice" products from restaurant product list page
    And the user taps on view cart button
    And the user validates "Side of Brown Rice" text or content is present on the screen
    And user clicks on product title
    And user increase the product quantity by 98 from PDP

#    Examples:
#      | mobileNumber |
#      | 5550003978   |

  @DIGIX-T3580 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3580-Verify Product quantity increases when user add item from PDP of an item already in basket (cloned)
    Given the user logs in the app
    Then user select the delivery address "39216"
    When the user taps on category "Best Sellers"
    Then user select product from PDP page
    Then user update the item quantity to 3
    And the user taps on "Add to Cart"
    And the user taps on view cart button
    And verify user is on the cart page
    Then user verify the item quantity in cart page

  @DIGIX-T3581 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3581-Validate update item quantity from Basket page - Open PDP from Basket page - Increase/decrease item quantity (cloned)
    Given the user logs in the app
    Then user select the delivery address "39216"
    Then user taps on "7-Eleven" tab from home for "7Now" app
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    Then user taps on number of item quantity in cart page
    Then user update the item quantity to 3
    Then user taps on update cart in PDP page

  @DIGIX-T3584 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3584-Validate PDP for Alcohol restricted address
    Given the user logs in the app
    And user select the delivery address "26085"
    Then user clicks on "convenience" Category
    Then user select "Wine" subcategory
    When the user taps on category "White"
    Then user verify the alcohol restricted tag on product title
    And verify the alcohol restricted info from PDP page

  @DIGIX-T3585 @7NowPDP @7ElevenPDP
  Scenario Outline: DIGIX-T3585-Validate PDP for out of stock, limited quantity items
    Given the user logs in the app
    Then user update the delivery address for "<deliveryAddress>"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    Then the user taps on "Steak & Cheese Taquito"
    And user verify PDP of the out of stock items Page
    And the user validates "Steak & Cheese Taquito" text or content is present on the screen

    Examples:
    | deliveryAddress |
    | 1815 West Glendale Avenue Phoenix AZ |

  @DIGIX-T3586 @7NowPDP @7ElevenPDP
  Scenario: DIGIX-T3586-Validate PDP page for Canada
    Given the user logs in the app
    Then user select the delivery address "32107"
    When the user taps on category "Deals"
    Then the user taps on "Coke Classic 2L"
    And user verify PDP page for canada
    Then the user validates "Coke Classic 2L" text or content is present on the screen

  @DIGIX-T3587 @7NowPDP @7ElevenPDP
  Scenario Outline: DIGIX-T3587-Validate PDP page for PDI Stores
    Given the user logs in the app
    Then user update the delivery address for "<deliveryAddress>"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fruits & Veggies"
    Then user select product from PDP page
    And user verify the PDP page for PDI stores

    Examples:
      | deliveryAddress |
      | 1911 S. WASHINGTON ST, Beeville, US |