@7Now_cart_checkout

  Feature: 7N Cart Checkout

    @DIGIX-T3645 @7N_cart_checkout
    Scenario: DIGIX-T3645_[7N][Cart]-Individual Cart Restaurant: View of Cart screen when 711 store near by
      Given the user logs in the app
      Then the user taps on "Restaurants" icon in footer navigation bar
      And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
      Then user select restaurant "Desserts" subcategory
      And the user add 1 "Apple Crisp" products from restaurant product list page
      And the user taps on view cart button
      And verify user is on the cart page
      And user verifies details on the cart screen for qsr added product 1
      And the user validates "Referral Code" text or content is present on the screen


#    Examples:
#      | mobileNumber |
#      | 5550003786   |
#      | 5550003787   |


    @DIGIX-T3646 @7N_cart_checkout
    Scenario: DIGIX-T3646_[7N][Cart] - Individual Cart Restaurant: View of Cart screen with no 711 store near by
      Given the user logs in the app
#    Given the user logs in with "<mobileNumber>"
      Then user select the delivery address "38077"
      Then the user taps on "Restaurants" icon in footer navigation bar
      And the user taps on restaurant "Chicken Tendis ToGo (7 Eleven)"
      Then user select restaurant "Desserts" subcategory
      And the user add 1 "Apple Crisp" products from restaurant product list page
      And the user taps on view cart button
      And verify user is on the cart page
      And the user validates "Bundle your 7-Eleven favorites." text is not present on the screen
      And the user validates "No extra delivery fee." text is not present on the screen

#    Examples:
#      | mobileNumber |
#      | 5550003785   |
#      | 5550003788   |

    @DIGIX-T3642 @7N_cart_checkout
    Scenario:DIGIX-T3642_[7N][Cart]-Individual Cart 7- Eleven: Verify the back navigation from '7-Eleven landing' screen
      Given the user logs in and add "1" products when order type is "delivery", country is "US",store is "39216" from Excel sheet category "availableProducts_39216"
      Then user select the delivery address "39216"
      And the user navigates to cart screen
      And user validate details for Cart screen
      And the user taps on add items button on cart page
      And the user validates "View Cart" text or content is present on the screen
      And the user taps on Back button from 7-Eleven landing page
      And verify user is on cart page


      # Examples:
#        | mobileNumber |
#        | 5550003819   |
#        | 5550003820   |

    @DIGIX-T3644 @7N_cart_checkout
    Scenario:DIGIX-T3644_[7N][Cart]-Restaurant_Check the ability to apply a promo code when the basket limit is not met
      Given the user logs in the app
      Then user select the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And user taps on back arrow button
      And the user taps on view cart button
      And user validate details for Cart screen
      And user enter Promo Code "BASKETOFF"
      Then the user validates "This Promo code cannot be applied." text is displayed
      Then user verify full or partial text "This promo code applies only to baskets over" is displayed
      Then user click on back button
      And verify user is on cart page

#      Examples:
#        | mobileNumber |
#        | 5550003792   |
#        | 5550003793   |


    @DIGIX-T3647 @7N_cart_checkout @7E_cart_checkout
    Scenario:DIGIX-T3647_7-11 Standard GP Monthly- Verify GP subscriber sees Free Item section with 'Add Item' regardless of cart subtotal
      Given the user logs in and add "1" products when order type is "delivery", country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
      Then the user clicks on 7-Eleven icon in footer navigation bar
      And the user navigates to cart screen
      And user validates gold pass free item banner
      And the user closes the cart
      Then user click on home page
      And verify user is on the home page
      And user update the delivery address "39216"
      And user change the pickup address new flow to "39216"
      Then user add "1" products with quantity 1 to cart via API when order type is "pickup" and country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
      And the user navigates to cart screen
      And user validates gold pass free item banner
      And the user closes the cart

#      Examples:
#        | mobileNumber |
#        | 5550003794   |
#        | 5550003796   |
#        | 5550004355   |
#        | 5550004356   |

    @DIGIX-T3650 @7N_cart_checkout @7E_cart_checkout
    Scenario: DIGIX-T3650_[7N][Place Order] - Check the place order- error message for insufficient wallet
      Given the user logs in the app
      Then the user clicks on 7-Eleven icon in footer navigation bar
#      Then user select the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And user taps on back arrow button
      And the user taps on view cart button
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user scroll down
      Then the user validates "Insufficient funds. Add additional payment method or Load Wallet" text or content is present on the screen

#      Examples:
#        | mobileNumber |
#        | 5550003778   |
#        | 5550003779   |
#        | 5550004361   |
  #      | 5550004362   |

    @DIGIX-T3707 @7N_cart_checkout @7E_cart_checkout
    Scenario:DIGIX-T3707_7-11 Standard GP Yearly - Verify GP subscriber sees Free Item section with 'Add Item' regardless of cart subtotal
      Given the user logs in and add "1" products when order type is "delivery", country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
      Then the user clicks on 7-Eleven icon in footer navigation bar
      And the user navigates to cart screen
      And user validates gold pass free item banner
      And the user closes the cart
      Then user click on home page
      And verify user is on the home page
      And user update the delivery address "39216"
      And user change the pickup address new flow to "39216"
      Then user add "1" products with quantity 1 to cart via API when order type is "pickup" and country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
      And the user navigates to cart screen
      And user validates gold pass free item banner
      And the user closes the cart

#      Examples:
#        | mobileNumber |
#        | 5550003840   |
#        | 5550003841   |
#        | 5550004363   |
#        | 5550004364   |

    @DIGIX-T3648 @7N_cart_checkout @7E_cart_checkout
    Scenario:DIGIX-T3648_[7N][Cart]-7-11 Student GP Monthly - Verify GP subscriber can place an order with only a free item in the cart (no other items)-Pickup cart
      Given the user logs in the app
      And the user clicks on 7-Eleven icon in footer navigation bar
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And the user taps on view cart button
      Then user verify full or partial text "7-Eleven Gold Pass™ Free" is displayed
      Then user click on add item
      And user remove regular item from cart
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And click on view order status and get "OrderID"
      And user close order status screen
      And user update the delivery address "39216"
      And user change the pickup address new flow to "39216"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And user taps on back arrow button
      And the user taps on view cart button
      Then user verify full or partial text "7-Eleven Gold Pass™ Free" is displayed
      Then user click on add item
      And user remove regular item from cart
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And click on view order status and get "OrderID"
      And user close order status screen
      And user update the delivery address "39216"


#      Examples:
#        | mobileNumber |
#        | 5550003890   |
#        | 5550003891   |
#        | 5550004357   |
#        | 5550004358   |


    @DIGIX-T3708 @7N_cart_checkout @7E_cart_checkout
    Scenario:DIGIX-T3708_[7N][Cart]-7-11 Student GP Yearly - Verify GP subscriber can place an order with only a free item in the cart (no other items)-Pickup cart
      Given the user logs in the app
      And the user clicks on 7-Eleven icon in footer navigation bar
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And the user taps on view cart button
      Then user verify full or partial text "7-Eleven Gold Pass™ Free" is displayed
      Then user click on add item
      And user remove regular item from cart
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And click on view order status and get "OrderID"
      And user close order status screen
      And user update the delivery address "39216"
      And user change the pickup address new flow to "39216"
      And the user adds any 1 products in the cart from HOME > "Best Sellers"
      And user taps on back arrow button
      And the user taps on view cart button
      Then user verify full or partial text "7-Eleven Gold Pass™ Free" is displayed
#      Then user verify text "Add Item" button is displayed
      Then user click on add item
#      And user validates screen after adding free item for student gp account
      And user remove regular item from cart
      And user taps on continue to checkout button
      Then verify Last chance before checkout screen
      And user is navigated to checkout screen
      And the user taps on pay button
      And click on view order status and get "OrderID"
      And user close order status screen
      And user update the delivery address "39216"

#     Examples:
#        | mobileNumber |
#        | 5550003910   |
#        | 5550003911   |
#        | 5550004365   |
#        | 5550004366   |


    @DIGIX-T3649 @7N_cart_checkout @7E_cart_checkout
    Scenario: DIGIX-T3649_[7N][Cart] - Verify Cart page for 7E Standard Monthly GP user whose GP is On Hold with expired card and retry payment on Cart Page
      Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
      Then the user clicks on 7-Eleven icon in footer navigation bar
#      Then user select the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Deals"
      And user taps on back arrow button
      And the user taps on view cart button
      And the user validates "7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account" text or content is present on the screen
      And user click on element "Manage Account"
      And the user validates "7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account" text or content is present on the screen

#      Examples:
#        | mobileNumber |
#        | 5550004371   |
#        | 5550004372   |
#        | 5550004373   |
#        | 5550004374   |


    @DIGIX-T3709 @7N_cart_checkout @7E_cart_checkout
    Scenario: DIGIX-T3709_[7N][Cart] - Verify Cart page for 7E Standard Yearly GP user whose GP is On Hold with expired card and retry payment on Cart Page
      Given the user logs in the app
    #Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
      Then the user clicks on 7-Eleven icon in footer navigation bar
#      Then user select the delivery address "39216"
      And the user adds any 1 products in the cart from HOME > "Deals"
      And user taps on back arrow button
      And the user taps on view cart button
      And the user validates "7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account" text or content is present on the screen
      And user click on element "Manage Account"
      And the user validates "7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account" text or content is present on the screen

#      Examples:
#        | mobileNumber |
#        | 5550003894   |
#        | 5550003895   |
#        | 5550004367   |
#        | 5550004368   |


    @DIGIX-T3643 @7N_cart_checkout
    Scenario: DIGIX-T3643_[7N][Cart] - Individual Cart Restaurant only: Verify the ability to add and delete promo items
      Given the user logs in the app
      Then the user taps on "Restaurants" icon in footer navigation bar
      And the user taps on restaurant "Kitchen Sink Houston"
      Then user select restaurant "Burgers" subcategory
      And the user add 1 "Hamburger" products from restaurant product detail page
      And the user taps on view cart button
      And verify user is on the cart page
      And user verify full or partial text "with 7-Eleven Gold Pass™." is displayed
      And user verify full or partial text "Item Subtotal" is displayed
      And user verify full or partial text "Total before tax" is displayed
      Then user will increase the qty 2 of existing added product from cart
      And user verify full or partial text "with 7-Eleven Gold Pass™." is displayed
      And user verify full or partial text "Order Discount" is displayed
      And user decrease the product quantity by 1
      And user verify text "Order Discount" is not displayed

#      Examples:
#        | mobileNumber |
#        | 5550004375   |
#        | 5550004376   |