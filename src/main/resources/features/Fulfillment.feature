@Fulfillment @FullTestSuiteRun
Feature: Order Fulfillment

   ###Arati
  @DIGIX-T2043 @FF_US @26369_Store_check
  Scenario Outline: DIGIX-T2043_[US][Delivery][Fulfillment]Validate the order details reflects the substitution when[Store replaces the original item with the system default substitution choice]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And user gets product quantity and price for 1 products "<product>"
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a replacement product
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "Delivery" and order status "Order Placed"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "5" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When item is replaced with substituted item and order is bulk fulfilled using fulfil api
    And the user waits for "2" seconds
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And user validates name "SubstitutedProduct1" status "Substitution" quantity "ProductQuantity1" price "ProductPrice1" original and substituted item details in order details page
    And user validates name "ProductName1" status "Out Of Stock" quantity "ProductQuantity1" original and substituted item details in order details page
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                   |
      | 5550001231   | 26369   | Small Slurpee Cherry 12oz |

  @DIGIX-T2077 @FF_CA @7NOrderDetails
  Scenario Outline: DIGIX-T2077_[CA][Delivery][Fulfillment]Validate the order details reflects the cancellation when[customer choice is 'Cancel entire order' and Store removes the only item in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user uncheck the Don't substitute any items checkbox in Substitutions page
    When the user selects "Cancel entire order" dropdown option for product "<product>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "Delivery" and order status "Order Placed"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | CANCEL    |
      | order_status                | submitted |

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | CANCEL      |
      | order_status                | in_progress |

    When order is cancelled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | canceled |
      | items[0].status             | canceled |
      | items[0].product_oos_option | CANCEL   |

    Then the user validates "7-Eleven has canceled your order. A refund has been issued." text is present on the screen
    And user click on "Order Details"
    Then the user waits for "3" seconds
    And user verifies order status "Canceled" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                       |
      | 5550001455   | 32107   | Red Bull Energy Drink - 473ml |

   ###Aldrin
  @DIGIX-T2097 @FF_US
  Scenario Outline: DIGIX-T2097_[US][Delivery][Fulfillment]Validate the order details reflects the partial substitution when[Store replaces all the item with sub1]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And user gets product quantity and price for 2 products "<product1>" "<product2>"
    And verify user is on the cart page
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    When the user selects "Replace with a similar item" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Replace with a similar item" dropdown option for product "<product2>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[1].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | items[1].status                | pending   |
      | items[1].substitution_eligible | true      |
      | items[1].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "5" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[1].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | items[1].status                | pending     |
      | items[1].substitution_eligible | true        |
      | items[1].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    And the user waits for "5" seconds
    When Order_Multiple_Substitution_Fulfil_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete    |
      | items[1].quantity_status[0] | substituted |
      | items[0].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | items[2].quantity_status[0] | complete    |
      | items[3].quantity_status[0] | substituted |
      | items[3].status             | complete    |
      | items[3].product_oos_option | REPLACE     |
      | order_status                | ready       |

    When the order is processed using Skipkart and response code should be 200
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And user validates name "SubstitutedProduct1" status "Substitution" quantity "ProductQuantity2" price "ProductPrice2" original and substituted item details in order details page
    And user validates name "ProductName1" status "Out Of Stock" quantity "ProductQuantity2" original and substituted item details in order details page
    And user validates name "SubstitutedProduct2" status "Substitution" quantity "ProductQuantity1" price "ProductPrice1" original and substituted item details in order details page
    And user validates name "ProductName2" status "Out Of Stock" quantity "ProductQuantity1" original and substituted item details in order details page
    And the user validates 2 product is "Out of Stock"
    And the user validates 2 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1      | product2                       |
      | 5550001238   | 39216   | Red Bull 12oz | Small Slurpee Pina Colada 12oz |

  @DIGIX-T2144 @FF_CA
  Scenario Outline: DIGIX-T2144_[CA][Delivery][Fulfillment]Validate the order details reflects the Partial fulfilment when[Store fulfills few quantities with original item and sub1 but still falling short to fulfill all quantities in the order]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "CA"
      | productName | quantity |
      | <product>   |     3    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And user gets product quantity and price for 1 products "<product>"
    And verify user is on the cart page
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    When the user selects Replace with a similar item option for all items
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity              | 3         |
      | items[0].quantity_status[0]    | pending   |
      | items[0].quantity_status[1]    | pending   |
      | items[0].quantity_status[2]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "5" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity              | 3           |
      | items[0].quantity_status[0]    | pending     |
      | items[0].quantity_status[1]    | pending     |
      | items[0].quantity_status[2]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When Order_Partial_Substitution_Fulfil_Status api is updated as 1 substituted and 2 cancelled
    And the user waits for "2" seconds
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    And the user waits for "2" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | substituted |
      | items[0].quantity_status[1]    | canceled    |
      | items[0].quantity_status[2]    | canceled    |
      | items[1].quantity_status[0]    | complete    |
      | items[0].status                | complete    |
      | items[1].status                | complete    |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user waits for "1" seconds
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user validates name "SubstitutedProduct1" status "Substitution" quantity "SubstitutedQuantity1" price "ProductPrice1" original and substituted item details in order details page
    And user validates name "ProductName1" status "Out Of Stock" quantity "ProductQuantity1" original and substituted item details in order details page
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                      |
      | 5550001464   | 32107   | Monster Java Loca Moca 444ml |

  ###product1 should be less than $1
  @DIGIX-T3557 @FF_US
  Scenario Outline: DIGIX-T3557_[US][Delivery][Fulfillment]Validate the Convenience fee details reflects the Partial fulfillment when[customer chose 'Remove from order'-one item fulfil and second removal][Subtotal is < $1]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    And user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user verifies the price of 1th product should be lesser than $1
    And user gets product quantity and price for 2 products "<product1>" "<product2>"
    And the user scroll up
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user check the Don't substitute any items checkbox in Substitutions page
    And the user taps on Save button in substitutions page
    And the user bring "<product2>" element to top
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    Then click on i button of Taxes & Fees and verify the screen
    Then verify the convenience fee should be 14.75 of the item subtotal
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | pending   |
      | items[1].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | items[1].product_oos_option | REMOVE    |
      | order_status                | submitted |
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | pending     |
      | items[1].status             | pending     |
      | items[0].product_oos_option | REMOVE     |
      | items[1].product_oos_option | REMOVE     |
      | order_status                | in_progress |
    When store fulfills one item and removes another item in the order
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | complete |
      | items[1].status             | canceled |
      | items[0].product_oos_option | REMOVE  |
      | items[1].product_oos_option | REMOVE  |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200
    And the user waits for "5" seconds
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user validates name "ProductName1" status "" quantity "ProductQuantity1" price "ProductPrice1" original and substituted item details in order details page
    And user validates name "ProductName2" status "Out Of Stock" quantity "ProductQuantity2" original and substituted item details in order details page
    And user verifies price in order details page
    Then verify the convenience fee should be 14.75% of cart subtotal in order details page
    And user closes taxes & Fees in Order Details Page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                                   | product2                        |
      | 5550003496   | 39216   | 7-Select Original Recipe Meat Stick 0.28oz | 7-Select Spicy Meat Stick 0.28oz |

    ###products should be greater than $1
  @DIGIX-T3560 @FF_US
  Scenario Outline: DIGIX-T3560_[US][Delivery][Fulfillment]Validate the Convenience fee details reflects the Partial fulfillment when[customer chose 'Remove from order'-one item fulfil and second removal][Subtotal is > $1]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    And user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user verifies the price of 1th product should be greater than $1
    And the user verifies the price of 2th product should be greater than $1
    And user gets product quantity and price for 2 products "<product1>" "<product2>"
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user check the Don't substitute any items checkbox in Substitutions page
    And the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    Then click on i button of Taxes & Fees and verify the screen
    Then verify the convenience fee should be 14.75 of the item subtotal
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | pending   |
      | items[1].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | items[1].product_oos_option | REMOVE    |
      | order_status                | submitted |
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | pending     |
      | items[1].status             | pending     |
      | items[0].product_oos_option | REMOVE     |
      | items[1].product_oos_option | REMOVE     |
      | order_status                | in_progress |
    When store fulfills one item and removes another item in the order
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | complete |
      | items[1].status             | canceled |
      | items[0].product_oos_option | REMOVE  |
      | items[1].product_oos_option | REMOVE  |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200
    And the user waits for "5" seconds
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user validates name "ProductName1" status "" quantity "ProductQuantity1" price "ProductPrice1" original and substituted item details in order details page
    And user validates name "ProductName2" status "Out Of Stock" quantity "ProductQuantity2" original and substituted item details in order details page
    And user verifies price in order details page
    Then verify the convenience fee should be 14.75% of cart subtotal in order details page
    And user closes taxes & Fees in Order Details Page
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                      | product2               |
      | 5550003497   | 39216   | 7-Select Iced Lemon Mini Cake | Steak & Cheese Taquito |

   ###kalpana
  @DIGIX-T2151 @FF_US
  Scenario Outline: DIGIX-T2151_[US][Delivery][Fulfillment]Validate final order total and items price are not changed when[substituting some quantities with sub1 + remaining quantities with sub2]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "US"
      | productName | quantity |
      | <product>   |     4    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user waits for "2" seconds
    And the user waits for "2" seconds
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    And the user click on replace with a similar item button
    Then verify user is on item is out of stock verification page
    And verify no of items displayed under Replace with similar items option
    And verify first similar item is selected by default
    And the user close out of stock page
    And verify selected similar item is displayed in the substitutions page
    And verify added original item name in substitutions page
    Then the user click on save button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "5" seconds

    When Order_Multiple_Substitution_Items_Fulfil_Status api is updated with order id
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200
    And the user waits for "8" seconds
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 2 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                |
      | 5550001236   | 38463   | Steak & Cheese Taquito |

    ###promotion case
  @DIGIX-T2136 @FF_CA @7NOrderDetails
  Scenario Outline: DIGIX-T2136_[CA][Delivery][Fulfillment]Validate final order total and product discounted price when[substituting original promo item with sub1 (non promotion item)]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "CA"
      | productName | quantity   |
      | <product>   | <quantity> |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And verify original and discounted price for 1 product in cart page

    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    And the user click on replace with a similar item button
    Then verify user is on item is out of stock verification page
    And verify no of items displayed under Replace with similar items option
    And verify first similar item is selected by default
    And the user close out of stock page
    And verify selected similar item is displayed in the substitutions page
    And verify added original item name in substitutions page
    When the user taps on Save button in substitutions page
    And verify user is on the cart page
    And verify original and discounted price for 1 product in cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "5" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    And the user waits for "5" seconds
    When Order_Substitution_Fulfil_Status api is updated with single item "<quantity>" quantity
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete |
      | items[0].status             | complete |
      | items[0].product_oos_option | REPLACE  |
      | overall_substituted_count   | 5        |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                         | quantity |
      | 5550001501   | 32107   | Powerade 946ml -ION4 Mixd Berry | 5        |

   ###Mahesh
  @DIGIX-T2086 @FF_US
  Scenario Outline: DIGIX-T2086 [US][Delivery][Fulfillment]Validate final order total and item price are not changed when[substituting with a same priced item]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user click on manage substitutions link
    And the user click on replace with a similar item button or remove from order item button
    Then user validate if this item is out of stock with default replace with similar item selected
    And verify no of items displayed under Replace with similar items option
    And user selects same priced item
    And the user waits for "2" seconds
    Then user verifies selected sub item
    Then the user click on save button
    And user clicks on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "Delivery" and order status "Order Placed"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
      | items[0].substitutions_choice   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When item is replaced with substituted item and order is bulk fulfilled using fulfil api
    And the user waits for "2" seconds
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | substituted |
      | items[0].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | substituted_count           | 1           |
      | order_status                | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                           |
      | 5550001406   | 38463   | Skittles Gummies Wild Berry 5.8oz |

    ##promotion case - save on second item
  @DIGIX-T2103 @FF_US @26369_Store_check @7NOrderDetails
  Scenario Outline: DIGIX-T2103 [US][Delivery][Fulfillment]Validate final order total and product discounted price are not changed on second item when[substituting original trigger discount item with sub1(non promotional item)]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    And user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user click on manage substitutions link
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user selects "Replace with a similar item" dropdown option for product "<product2>" in Choose your substitutions page
    Then the user click on save button
    And the user waits for "5" seconds
    And user scroll to "Item Subtotal" and bring it to top
    And user clicks on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "Delivery" and order status "Order Placed"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
      | items[0].substitutions_choice   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |
    When second item is replaced with substituted item and order is partially fulfilled using api
    And the user waits for "5" seconds
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete    |
      | items[1].quantity_status[0] | complete    |
      | items[2].quantity_status[0] | substituted |
      | items[0].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | overall_substituted_count   | 1           |
      | order_status                | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                          | product2                       |
      | 5550001444   | 26369   | 24/7 Life USB Type C Wall Charger | 24/7 Life USB Type C Cable 3ft |
#      | 5550001444   | 26369   | Hot Honey Boneless Chicken Wings | DiGiorno Supreme Pizza 31.5oz |

   ###Mayank
  @DIGIX-T2141 @FF_CA @7NOrderDetails
  Scenario Outline: DIGIX-T2141_[CA][Delivery][Fulfillment]Validate the order details reflects the Partial fulfillment when[customer chose 'Remove from order'-one item fulfil and second removal]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "CA"
      | productName | quantity   |
      | <product1>  |     1      |
      | <product2>  |     2      |
    And user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user selects "Remove from order" dropdown option for product "<product2>" in Choose your substitutions page
    And the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    And capture the total cart price
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[1].quantity_status[0] | pending   |
      | items[1].quantity_status[1] | pending   |
      | items[1].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | order_status                | submitted |
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[1].quantity_status[0] | pending     |
      | items[1].quantity_status[1] | pending     |
      | items[1].status             | pending     |
      | items[0].product_oos_option | REMOVE      |
      | order_status                | in_progress |
    When Order_Partial_Cancel api is updated with order id for multiple item
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete |
      | items[0].status             | complete |
      | items[1].quantity_status[0] | complete |
      | items[1].quantity_status[1] | canceled |
      | items[1].status             | complete |
      | items[0].product_oos_option | REMOVE   |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                                        | product2                       |
      | 5550001253   | 32107   | 7-Select Italian Sparking Water Blood Orange 1L |  7-Select French Vanilla 473ml |

    ##promotion case - basket discount order discount buy 2 get 10% off
  @DIGIX-T2158 @FF_US
  Scenario Outline: DIGIX-T2158_[US][Delivery][Fulfillment]Validate the order details reflects the Partial fulfillment and Basket discounted price are not changed when[store removes the original promo item in the order]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "US"
      | productName | quantity   |
      | <product>   |     2      |
    And user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user waits for "2" seconds
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    Then the user validates manage substitutions page
    When the user selects "Remove from order" dropdown option for product "<product>" in Choose your substitutions page
    And the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    And capture the order discount
    And capture the total cart price
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].quantity_status[1] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | order_status                | submitted |
    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].quantity_status[1] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | REMOVE      |
      | order_status                | in_progress |
    When Promotion_PartialFulfilment api is updated with orderid for single item
    And the user waits for "2" seconds
    Then the response status should be 200
    And the user waits for "2" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete |
      | items[0].quantity_status[1] | canceled |
      | items[0].status             | complete |
      | items[0].product_oos_option | REMOVE   |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200
    And the user waits for "1" seconds
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page
    And user validates order discount before and after fulfilment

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product              |
#      | 5550001272   | 38463   | Personal Breakfast Pizza |
      | 5550001272   | 38463   | Large Pizza - Cheese |

   ###Poonkodi
  @DIGIX-T2071 @FF_US
  Scenario Outline: DIGIX-T2071_[US][Delivery][Fulfillment]Validate the order details reflects the cancellation when[customer choice is 'Remove from order' and Store removes the only item in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |
    And user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user click on manage substitutions link
    When the user selects "Remove from order" dropdown option for product "<product>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | order_status                | submitted |

    And the user waits for "8" seconds
    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | REMOVE      |
      | order_status                | in_progress |

    When Order_Cancel_Status api is updated with order id for single item
    Then the response status should be 200
    And the user waits for "10" seconds
    Then the user validates "7-Eleven has canceled your order. A refund has been issued." text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "Canceled" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                           |
      | 5550001232   | 38463   | Skittles Gummies Wild Berry 5.8oz |

    #Cheetos Crunchy Flamin Hot - Not working
  @DIGIX-T2099 @FF_US
  Scenario Outline: DIGIX-T2099_[US][Delivery][Fulfillment]Validate the order details reflects the cancellation when[customer choice is 'Remove from order' and Store removes the only items in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user click on manage substitutions link
    And the user uncheck the Don't substitute any items checkbox in Substitutions page
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Remove from order" dropdown option for product "<product2>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | items[1].quantity_status[0] | pending   |
      | items[1].status             | pending   |
      | items[1].product_oos_option | REMOVE    |
      | order_status                | submitted |

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | REMOVE      |
      | items[1].quantity_status[0] | pending     |
      | items[1].status             | pending     |
      | items[1].product_oos_option | REMOVE      |
      | order_status                | in_progress |

    When Order_Cancel_Status api is updated with order id for multiple item
    Then the response status should be 200
    And the user waits for "10" seconds
    And the user validates "7-Eleven has canceled your order. A refund has been issued." text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "Canceled" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 2 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                                   | product2              |
      | 5550001239   | 41669   | Twix Cookies and Creme Ice Cream Bar 2.9oz | Lays Original 2.65 oz |

    ##promotion case - buy for $15 and get $5 discount
  @DIGIX-T2157 @FF_US @26369_Store_check
  Scenario Outline: DIGIX-T2157_[US][Delivery][Fulfillment]Validate the order details reflects the Partial fulfilment with discounted price when[the subtotal falls below the basket discount-Store removes multiple items in the order]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "US"
      | productName | quantity   |
      | <product>   |     4      |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a replacement product
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    And the response body should contain the expected OrderLookUp attributes
    Then the response status should be 200

    When Order_PartialCancelSubtitute_Status api is updated with order id for multiple item
    When Skipkart_Confirmed accept post request is sent for orderID
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                     |
      | 5550001451   | 26369   | Peanut Butter Cookie 6 Pack |
#      | 5550001451   | 26369   | Frito Dip Jalapeno Cheddar 9oz |

   ###Sanjika
  @DIGIX-T2121 @FF_US
  Scenario Outline: DIGIX-T2121_[US][Delivery][Fulfillment]Validate the order details reflects the partial substitution when[Store replaces all the item with sub1]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    And the user validates substitutions page for Replace with a similar item dropdown option is displayed
    When the user selects Replace with a similar item option for all items
    When the user taps on Save button in substitutions page
    And verify user is on the cart page

    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | items[1].quantity_status[0]    | pending   |
      | items[1].status                | pending   |
      | items[1].substitution_eligible | true      |
      | items[1].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    And the user waits for "2" seconds

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | items[1].quantity_status[0]    | pending     |
      | items[1].status                | pending     |
      | items[1].substitution_eligible | true        |
      | items[1].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |
    When Order_Multiple_Substitution_Fulfil_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    ### Based on test data the quantity_status index changes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | complete    |
      | items[1].quantity_status[0]    | substituted |
      | items[2].quantity_status[0]    | complete    |
      | items[3].quantity_status[0]    | substituted |
      | items[0].status                | complete    |
      | items[1].status                | complete    |
      | items[2].status                | complete    |
      | items[3].status                | complete    |
      | items[0].product_oos_option    | REPLACE     |
      | items[1].product_oos_option    | REPLACE     |
      | order_status                   | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 2 product is "Out of Stock"
    And the user validates 2 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber | storeId | product1      | product2                             |
      | 5550001271   | 38463   | Red Bull 12oz | Planters Honey Roasted Peanuts 2.5oz |

   ###Hitesh
  @DIGIX-T2074 @FF_US
  Scenario Outline: DIGIX-T2074_[US][Delivery][Fulfillment]Validate the order details reflects the cancellation when[Store removes the only item in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |

    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user taps on manage substitutions link in cart page
    When the user check the Don't substitute any items checkbox in Substitutions page
    And the user validates substitutions page for don't substitute checkbox checked
    When the user taps on Save button in substitutions page
    And the user waits for "5" seconds
    And the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox checked
    And the user validate substitutions page for remove from order is disabled
    When the user taps on Save button in substitutions page

    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When  Order_In_Progress_Status api is updated with order id
    And the user waits for "2" seconds
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When Order_Cancel_Status api is updated with order id for single item
    Then the response status should be 200
    And the user waits for "5" seconds
    Then the user validates "7-Eleven has canceled your order. A refund has been issued." text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "Canceled" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product              |
      | 5550001233   | 38463   | Beef Mini Tacos 10pc |

  @DIGIX-T2145 @FF_CA
  Scenario Outline: DIGIX-T2145_[CA][Delivery][Fulfillment]Validate the order details reflects the Partial fulfilment when[Store fulfills few quantities with original item sub1 and sub2 but still falling short to fulfill all quantities in the order]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "CA"
      | productName | quantity   |
      | <product>   |     4      |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user selects "Replace with a similar item" dropdown option for product "<product>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user waits for "5" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].quantity_status[1]    | pending   |
      | items[0].quantity_status[2]    | pending   |
      | items[0].quantity_status[3]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    And the user waits for "3" seconds
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].quantity_status[1]    | pending     |
      | items[0].quantity_status[2]    | pending     |
      | items[0].quantity_status[3]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When Store fulfills few quantities with original item sub1 and sub2 but still falling short to fulfill all quantities in the order
    And the user waits for "5" seconds
    Then the response status should be 200

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete |
      | items[1].quantity_status[0] | substituted |
      | items[1].quantity_status[1] | substituted |
      | items[1].quantity_status[2] | canceled    |
      | items[1].quantity_status[3] | canceled    |
      | items[0].status             | complete    |
      | items[1].status             | complete    |
      | items[2].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | items[1].product_oos_option | REPLACE     |
      | items[2].product_oos_option | REPLACE     |
      | order_status                | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 2 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                                  |
      | 5550001257   | 32107   | Rockstar Pure Zero Mandarin Orange 473ml |

  @DIGIX-T2150 @FF_CA
  Scenario Outline: DIGIX-T2150_[CA][Delivery][Fulfillment]Validate the order details reflects the partial substitution and removal when[Store do partial fulfil-some Removal-some substitution]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "CA"
      | productName | quantity |
      | <product1>  |     2    |
      | <product2>  |     1    |
      | <product3>  |     1    |
      | <product4>  |     2    |
      | <product5>  |     1    |
      | <product6>  |     1    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And user waits explicitly 10 seconds max for element "Manage substitutions" to appear
    And the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Remove from order" dropdown option for product "<product2>" in Choose your substitutions page
    And the user scroll to visible text "<product3>"
    And the user click on replace with a similar item button and select sub2 for "<product3>"
    And the user scroll to visible text "<product4>"
    And the user click on replace with a similar item button and select sub2 for "<product4>"
    And the user scroll to visible text "<product5>"
    When the user selects "Replace with a similar item" dropdown option for product "<product5>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And the user scroll down
    And the user scroll down
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].quantity_status[1] | pending   |
      | items[1].quantity_status[0] | pending   |
      | items[2].quantity_status[0] | pending   |
      | items[2].quantity_status[1] | pending   |
      | items[3].quantity_status[0] | pending   |
      | items[4].quantity_status[0] | pending   |
      | items[5].quantity_status[0] | pending   |
      | order_status                | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].quantity_status[1] | pending   |
      | items[1].quantity_status[0] | pending   |
      | items[2].quantity_status[0] | pending   |
      | items[2].quantity_status[1] | pending   |
      | items[3].quantity_status[0] | pending   |
      | items[4].quantity_status[0] | pending   |
      | items[5].quantity_status[0] | pending   |
      | order_status | in_progress |

    When store do partial fulfil-some Removal-some substitution
    Then the response status should be 200

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status | complete |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1      | product2                        | product3      | product4                       | product5                   | product6            |
      | 5550001466   | 32107   | Aero Milk 63g | Powerade 946ml -ION4 Mixd Berry | Diet Pepsi 2L | Dairyland 1% Chocolate Milk 1L | Coca-Cola Slurpee - Medium | Milk2Go - Chocolate |
#      | 5550001466   | 32107   | Aero Milk 42g | Powerade 946ml -ION4 Mixd Berry | Diet Pepsi 2L | Doritos Cool Ranch 235g | Milk2Go - Chocolate | Coca-Cola Slurpee - Medium |

   ###Jayachandra
  @DIGIX-T2090 @FF_US @7NOrderDetails
  Scenario Outline: DIGIX-T2090_[US][Delivery][Fulfillment]Validate the order details reflects the partial substitution when[Store Fulfil first item with removed second item]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user taps on manage substitutions link in cart page
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Replace with a similar item" dropdown option for product "<product2>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And the user scroll down
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[1].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[1].status                | pending   |
      | items[0].product_oos_option    | REMOVE    |
      | items[1].product_oos_option    | REPLACE   |
      | items[1].substitution_eligible | true      |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[1].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[1].status                | pending     |
      | items[0].product_oos_option    | REMOVE      |
      | items[1].product_oos_option    | REPLACE     |
      | items[1].substitution_eligible | true        |
      | order_status                   | in_progress |
    And the user waits for "10" seconds
    When Order_Partial_Substitution_Fulfil_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "5" seconds

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete    |
      | items[1].quantity_status[0] | canceled    |
      | items[2].quantity_status[0] | substituted |
      | items[0].status             | complete    |
      | items[1].status             | canceled    |
      | items[2].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | items[1].product_oos_option | REMOVE      |
      | order_status                | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 2 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                     | product2                        |
      | 5550001237   | 38463   | Celsius Sparkling Grape 12oz | Celsius Blue Razz Lemonade 12oz |

   ###Saranyaa
  @DIGIX-T2080 @FF_US  @26369_Store_check
  Scenario Outline: DIGIX-T2080_[US][Delivery][Fulfillment]Validate the order details reflects the substitution when[Store replaces the original item with the user choice sub1]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      |  <product>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    Then the user click on replace with a similar item button
    Then user select the item to be replaced and verify the selected product
    Then user get product id and upc for added product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted|
    Then user validate substitutions_choice

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress|

    When item is replaced with substituted item and order is bulk fulfilled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete    |
      | items[1].quantity_status[0] | substituted |
      | items[0].status             | complete    |
      | items[1].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | overall_substituted_count   | 1           |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product   |
      | 5550001266   | 26369   | Coke 16oz |

    ##promotion case
  @DIGIX-T2156 @FF_US
  Scenario Outline: DIGIX-T2156_[US][Delivery][Fulfillment]Validate final order total and with Basket discounted price are not changed when[substituting original promo item with Sub1]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "US"
      | productName | quantity |
      | <product>   |     2    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    Then the user click on replace with a similar item button
    Then user select the item to be replaced and verify the selected product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity              | 2         |
      | items[0].quantity_status[0]    | pending   |
      | items[0].quantity_status[1]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity              | 2           |
      | items[0].quantity_status[0]    | pending     |
      | items[0].quantity_status[1]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When Order_Substitution_Fulfil_Status api is updated with order id for multiple quantity
    Then the response status should be 200
    And the user waits for "10" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete    |
      | items[1].quantity_status[0] | complete    |
      | items[1].quantity_status[1] | substituted |
      | items[0].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | overall_substituted_count   | 1           |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                         |
      | 5550001452   | 38463   | Trolli Sour Brite Crawler 7.2oz |

   ###Nishanka
  @DIGIX-T2118 @FF_US @26369_Store_check
  Scenario Outline: DIGIX-T2118_[US][Delivery][Fulfillment]Validate the order details reflects the partial substitution when[Store Fulfil some quantities with original item and rest with sub1]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "US"
      | productName | quantity |
      | <product>   |     3    |

    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user waits for "2" seconds
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a replacement product
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].quantity_status[1]    | pending   |
      | items[0].quantity_status[2]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].quantity_status[1]    | pending     |
      | items[0].quantity_status[2]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When one item is replaced with substituted item and order is bulk fulfilled using fulfil api
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete    |
      | items[0].quantity_status[1] | complete    |
      | items[0].quantity_status[2] | substituted |
      | items[1].quantity_status[0] | complete    |
      | items[0].status             | complete    |
      | items[0].product_oos_option | REPLACE     |
      | order_status                | ready       |

    When the order is processed using Skipkart and response code should be 200
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                       |
      | 5550008045   | 26369   | Twix Caramel King Size 3.02oz |

   ###Amruta
   ##promotion case
  @DIGIX-T2155 @FF_CA
  Scenario Outline: DIGIX-T2155_[CA][Delivery][Fulfillment]Validate the order details reflects the partial fulfilment with product level discounted price when[Store removes the only item in the order]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "US"
      | productName | quantity |
      | <product>   |     5    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And the user waits for "3" seconds
    Then user clicks on Manage Substitutions link
    And the user waits for "3" seconds
    When the user selects "Remove from order" dropdown option for product "<product>" in Choose your substitutions page
    Then user get product id and upc for added product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And the user waits for "5" seconds
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    And the user waits for "3" seconds
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | order_status                   | submitted |
    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "3" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | order_status                   | in_progress |
    When Order_Multiple_Quantity_Fulfil_And_Single_Quantity_Cancel_Status api is updated with order id
    And the user waits for "2" seconds
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | complete |
      | items[0].status                | complete |
      | items[0].quantity              | 4        |
      | items[0].substitution_eligible | true     |
      | order_status                   | ready    |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product               |
      | 5550001500   | 32107   | Dairyland 2% Milk Jug |

  @DIGIX-T2100 @FF_US @7NOrderDetails
  Scenario Outline: DIGIX-T2100_[US][Delivery][Fulfillment]Validate the order details reflects the cancellation when[Store removes all items in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then user clicks on Manage Substitutions link
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Remove from order" dropdown option for product "<product2>" in Choose your substitutions page
    And user selects the don't substitute any items option
    When the user taps on Save button in substitutions page
    And the user bring "<product1>" element to top
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "Delivery" and order status "Order Placed"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | order_status                | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | REMOVE      |
      | order_status                | in_progress |

    When Order_Cancel_Status api is updated with order id for multiple item
    Then the response status should be 200
    And the user waits for "10" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | canceled |
      | items[0].product_oos_option | REMOVE   |
      | order_status                | canceled |

    When the order is processed using Skipkart and response code should be 200

    When Skipkart_Delivered post request is sent for orderID
    Then the response status should be 200

    Then the user validates "7-Eleven has canceled your order. A refund has been issued." text is present on the screen
    And the user waits for "2" seconds
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "Canceled" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 2 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                       | product2                                       |
      | 5550001268   | 38463   | 7-Select Purified Water Gallon | 7-Select Macaron Chocolate and Pistachio 1.6oz |

  @DIGIX-T2143 @FF_CA
  Scenario Outline: DIGIX-T2143_[CA][Delivery][Fulfillment]Validate the order details reflects the partial substitution when[Store Fulfil some quantities with original item and rest with sub1+sub2]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "CA"
      | productName | quantity |
      | <product>   |     3    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then user clicks on Manage Substitutions link
    And the user waits for "3" seconds
    When the user selects "Replace with a similar item" dropdown option for product "<product>" in Choose your substitutions page
    Then user get product id and upc for added product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "Delivery" and order status "Order Placed"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    And the user waits for "3" seconds
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
      | items[0].substitutions_choice   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "3" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When Order_Multiple_Quantity_Substitution_Fulfil_Status api is updated with order id
    Then the response status should be 200
    And the user waits for "2" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | complete |
      | items[0].status                | complete |
      | items[0].substitution_eligible | true     |
      | items[0].product_oos_option    | REPLACE  |
      | order_status                   | ready    |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 2 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                |
      | 5550001255   | 32107   | Cadbury Dairy Milk 90g |

   ###HariPrasad
  @DIGIX-T2119 @FF_US @26369_Store_check
  Scenario Outline:DIGIX-T2119_[US][Delivery][Fulfillment]Validate final order total and item price are not changed when[substituting all quantities]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "US"
      | productName | quantity |
      | <product>   |     3    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    When the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a replacement product
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].quantity_status[1]    | pending   |
      | items[0].quantity_status[2]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].quantity_status[1]    | pending     |
      | items[0].quantity_status[2]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |
    When an item and all its selected quantities are replaced with substituted item with all quantities and order bulk fulfilled
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | complete    |
      | items[0].quantity_status[1]    | complete    |
      | items[0].quantity_status[2]    | complete    |
      | items[1].quantity_status[0]    | substituted |
      | items[1].quantity_status[1]    | substituted |
      | items[1].quantity_status[2]    | substituted |
      | items[0].status                | complete    |
      | items[1].status                | complete    |
      | items[0].product_oos_option    | REPLACE     |
      | overall_substituted_count      | 3           |
      | order_status                   | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                         |
      | 5550001244   | 26369   | Small French Vanilla Latte 12oz |

    ##promotion case
  @DIGIX-T2152 @FF_US @26369_Store_check @7NOrderDetails
  Scenario Outline:DIGIX-T2152_[US][Delivery][Fulfillment]Validate the order details reflects the Partial fulfilment with discounted price when[the subtotal falls below the basket threshold amount-Store removes the only items in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And user verifies item subtotal greater than or equal to 15 dollars to be eligible for promotion
    And user validates 5 dollars order discount as per promotional offer
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    When the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user taps on Replace with a similar item dropdown and selects Remove from order option
    Then user get product id and upc for added product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    And capture the total cart price
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].quantity_status[1]    | pending   |
      | items[0].quantity_status[2]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REMOVE         |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].quantity_status[1]    | pending     |
      | items[0].quantity_status[2]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REMOVE      |
      | order_status                   | in_progress |

    When Order_Cancel_Status api is updated with order id for only one out of all quantities
    Then the response status should be 200
    And the user waits for "2" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete |
      | items[0].quantity_status[1] | complete |
      | items[0].quantity_status[2] | canceled |
      | items[0].status             | complete |
      | items[0].product_oos_option | REMOVE   |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page
    And user validates 5 dollars order discount in order details page
    And user validates final and initial total price less than or equal to initial Price

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                     |
      | 5550001261   | 26369   | Doritos Nacho Cheese 9.25oz |

   ###Rutuja
  @DIGIX-T2120 @FF_US
  Scenario Outline:DIGIX-T2120_[US][Delivery][Fulfillment]Validate the order details reflects the substitution when[Store replaces the original item with the user choice sub2]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    When the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user waits for "2" seconds
    And the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user click on replace with a similar item button and select sub2 for "<product>"
    When the user taps on Save button in substitutions page

    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card

    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200

    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress |

    When item is replaced with substituted item and order is bulk fulfilled using fulfil api
    And the user waits for "2" seconds
    Then the response status should be 200

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].status             | complete |
      | items[0].product_oos_option | REPLACE  |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                                        |
      | 5550001245   | 38463   | 7 Select Sour Cream & Onion Potato Chips 2.5oz |

   ###shammim
  @DIGIX-T2140 @FF_US
  Scenario Outline:DIGIX-T2140-[US][Delivery][Fulfillment]Validate the order details reflects the Partial fulfillment when[Store removes one item from the order and fulfill the second item]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And user gets product quantity and price for 2 products "<product1>" "<product2>"
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Remove from order" dropdown option for product "<product2>" in Choose your substitutions page
    Then user get product id and upc for added product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200

    When order is bulk fulfilled using fulfil api for completed and canceled
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200
    And the user waits for "8" seconds
    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And user validates name "ProductName1" status "" quantity "ProductQuantity2" price "ProductPrice2" original and substituted item details in order details page
    And user validates name "ProductName2" status "Out Of Stock" quantity "ProductQuantity1" original and substituted item details in order details page
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                | product2                              |
      | 5550001405   | 38463   | Gatorade Cool Blue 28oz | 7 Select Fiery Hot Potato Chips 2.5oz |

   ###Ramanand
  @DIGIX-T2139 @FF_CA
  Scenario Outline: DIGIX-T2139_[CA][Delivery][Fulfillment]Validate the order details reflects the partial cancellation and customer is charged only for the fulfilled items when[Store removes few quantities in the order]
    Given the user logs in with "<mobileNumber>" and add product with quantity when order type is "delivery", store is "<storeId>" and country is "CA"
      | productName | quantity |
      | <product>   |     3    |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    And the user check the Don't substitute any items checkbox in Substitutions page
    And the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | REMOVE    |
      | order_status                | submitted |

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | REMOVE      |
      | order_status                | in_progress |

    When Order_Partial_Cancel api is updated with order id for multiple item1
    Then the response status should be 200
    And the user waits for "2" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | complete |
      | items[0].status             | complete |
      | items[0].product_oos_option | REMOVE   |
      | order_status                | ready    |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user waits for "1" seconds
    And the user validates 1 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product         |
      | 5550001251   | 32107   | Coke Classic 2L |

   ###Pravin
  @DIGIX-T2146 @FF_US
  Scenario Outline: DIGIX-T2146_[US][Delivery][Fulfillment]Validate the manage substitution page and substitutions details should not exist[when user chose 'remove from order' and 'cancel entire order']
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates manage substitutions page
    When the user uncheck the Don't substitute any items checkbox in Substitutions page
    And the user validates substitutions page for don't substitute checkbox not checked
    When the user selects "Remove from order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Cancel entire order" dropdown option for product "<product2>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | CANCEL    |
      | order_status                | submitted |

    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "Order Placed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                | product2                     |
      | 5550001274   | 40026   | Gushers Tropical 4.25oz | Gatorade Glacier Cherry 28oz |

  @DIGIX-T2122 @FF_CA @7NOrderDetails
  Scenario Outline: DIGIX-T2122_[CA][Delivery][Fulfillment]Validate final order total and item price are not changed when[substituting with a higher priced item]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    And user stores item subtotal
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a product with higher price
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product from Substitution Screen
    When the user click on save button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then user validates order status screen when orderType is "delivery" and order status "Order Placed"

    And the user navigates to Order Details
    Then user verifies the item subtotal
    And the user go back from Order Details

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response body should contain the expected OrderLookUp attributes

    When Order_In_Progress_Status api is updated with order id
    Then the response status should be 200

    When Order_Substitution_Fulfil_Status api is updated with order id
    And the user waits for "2" seconds
    Then the response status should be 200

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page
    Then user verifies the item subtotal

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product               |
      | 5550001457   | 32107   | Kit Kat Standard Size |

   ###sreekanth
  @DIGIX-T2142 @FF_CA
  Scenario Outline: DIGIX-T2142_[CA][Delivery][Fulfillment]Validate the order details reflects the cancellation when[customer choice is 'Cancel entire order' and Store removes the only items in the order]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product1>  |
      | <product2>  |
    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    Then the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    When the user selects "Cancel entire order" dropdown option for product "<product1>" in Choose your substitutions page
    When the user selects "Cancel entire order" dropdown option for product "<product2>" in Choose your substitutions page
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"

    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    And the response body should contain the expected OrderLookUp attributes
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending   |
      | items[0].status             | pending   |
      | items[0].product_oos_option | CANCEL    |
      | items[1].status             | pending   |
      | items[1].product_oos_option | CANCEL    |
      | order_status                | submitted |


    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    When Get OrderLookUp api is requested with order id "OrderID"

    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | pending     |
      | items[0].status             | pending     |
      | items[0].product_oos_option | CANCEL      |
      | items[1].status             | pending     |
      | items[1].product_oos_option | CANCEL      |
      | order_status                | in_progress|

    When Order_Cancel_Status api is updated with order id for multiple item
    Then the response status should be 200
    And the user waits for "10" seconds
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0] | canceled |
      | items[0].status             | canceled |
      | items[0].product_oos_option | CANCEL   |
      | order_status                | canceled |
    Then the user validates "7-Eleven has canceled your order. A refund has been issued." text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "Canceled" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 2 product is "Out of Stock"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product1                | product2                                |
      | 5550001462   | 32107   | Kit Kat King Size Minis | Red Bull Energy Drink Sugarfree - 473ml |

  @DIGIX-T2123 @FF_CA @7NOrderDetails
  Scenario Outline: DIGIX-T2123_[CA][Delivery][Fulfillment]Validate final order total and item price changed less when[substituting with a Low priced item]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "<storeId>", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName |
      | <product>   |

    Then user select the delivery address "<storeId>"
    And the user navigates to cart screen
    When the user taps on manage substitutions link in cart page
    And the user waits for "2" seconds
    And the user validates substitutions page for don't substitute checkbox not checked
    Then user select "Replace with a similar item" option from dropdown and select a replacement product
    Then user get product id and upc for added product
    Then user get product id and upc for substituted product
    When the user taps on Save button in substitutions page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And user verifies item subtotal on checkout
    When User makes payment with "Default" card
    And the user waits for "3" seconds
    And click on view order status and get "OrderID"
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then the response should contain the following attributes
      | order_id                        |
      | items[0].product_id             |
      | items[0].name                   |
      | items[0].availableQuantity      |
      | items[0].price                  |
      | items[0].upc                    |
      | items[0].substitutions_original |
      | items[0].substitutions_detail   |
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending   |
      | items[0].status                | pending   |
      | items[0].substitution_eligible | true      |
      | items[0].product_oos_option    | REPLACE   |
      | order_status                   | submitted |

    When  Order_In_Progress_Status api is updated with order id
    Then the response status should be 200
    And the response body should contain the expected Order_In_Progress_Status attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | pending     |
      | items[0].status                | pending     |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | order_status                   | in_progress|

    When item is replaced with substituted item and order is bulk fulfilled using fulfil api
    Then the response status should be 200
    And the response body should contain the expected fulfil attributes
    When Get OrderLookUp api is requested with order id "OrderID"
    Then the response status should be 200
    Then response should contain following attributes values
      | items[0].quantity_status[0]    | substituted |
      | items[0].status                | complete    |
      | items[0].substitution_eligible | true        |
      | items[0].product_oos_option    | REPLACE     |
      | substituted_count              | 1           |
      | order_status                   | ready       |

    When the order is processed using Skipkart and response code should be 200

    And user close feedback screen
    And the user validates "Your order is delivered" text is present on the screen
    And user click on "Order Details"
    And the user waits for "1" seconds
    And user verifies order status "delivered|complete|completed" in order details
    And user scroll to "PURCHASED ITEMS" and bring it to top
    And the user validates 1 product is "Out of Stock"
    And the user validates 1 product is "Substitution"
    And user verifies price in order details page

    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | storeId | product                 |
      | 5550001454   | 32107   | Kit Kat King Size Minis |

