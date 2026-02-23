@UnMappedTestScript
Feature: UnMappedTestScript

  @DIGIX-T1722 @11AugRun2 @mayank
  Scenario: DIGIX-T1722_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Fixed $ - All items Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page |
      | Fixed$_All         | cart |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     |
      | Fixed$_All       | checkout |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | OrderStatus |
      |Fixed$_All     | order details  | Order Placed   |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | OrderStatus |
      | Fixed$_All       | order details  | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1723   @11AugRun2 @mayank
  Scenario: DIGIX-T1723_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Fixed $ -Each item Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page |
      | Fixed$        | cart |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     |
      | Fixed$        | checkout |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page           | OrderStatus  |
      | Fixed$        | order details  | order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | OrderStatus |
      | Fixed$        | order details | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1729  @11AugRun1   @arati
  Scenario: DIGIX-T1729_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Product Discounts_ $ Off - Each Item]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page |
      | $Off_Each     | cart |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     |
      | $Off_Each     | checkout |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          |OrderStatus  |
      | $Off_Each     | order details | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | OrderStatus      |
      | $Off_Each     | order details  | Delivered |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1732  @11AugRun1  @arati
  Scenario: DIGIX-T1732_Verify the user is able to get the FREE DELIVERY when the user Purchased Specific Products with a valid PURCHASE PRODUCTS, GET FREE DELIVERY Promotion
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page |
      | free delivery purchase products | cart |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType                  | Page     |
      | free delivery purchase products| checkout |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page         | OrderStatus  |
      | free delivery purchase products| order details  | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page          |  OrderStatus  |
      | free delivery purchase products | order details | Delivered|
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1739  @11AugRun2 @mayank
  Scenario:DIGIX-T1739_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Bundles % Off Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | bundles_%off  | cart | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | bundles_%off   | checkout | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | bundles_%off  | order details | 1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus |
      | bundles_%off  | order details | 1        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1740  @11AugRun2 @mayank
  Scenario:DIGIX-T1740_Verify the user is able to get the % off  discount per each item while ordering item  with a valid Product Discounts_% off Promotion
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      |PromotionType         |Page|
      |productdiscount_x%_off|cart|
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      |PromotionType         |Page|
      |productdiscount_x%_off|checkout|

    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      |PromotionType         |Page         |OrderStatus |
      |productdiscount_x%_off|order details|order Placed|
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      |PromotionType         |Page         |OrderStatus     |
      |productdiscount_x%_off|order details|  Complete  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1743  @11AugRun1  @arati
  Scenario: DIGIX-T1743_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Buy Item, Save $ on Second Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page |
      | Buy 1 and Save $ on second | cart |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page     |
      | Buy 1 and Save $ on second | checkout |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page     | OrderStatus  |
      | Buy 1 and Save $ on second | order details | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page          | OrderStatus |
      | Buy 1 and Save $ on second | order details | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1744  @11AugRun1 @arati
  Scenario: DIGIX-T1744_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Gold Pass Subscribers - Free Item]
    Given the user logs in and add "1" products when order type is "delivery", country is "US",store is "38463" from Excel sheet category "availableProducts_38463"
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType       | Page | PromoCode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount |
      | gold pass free item | cart |           |                  |  |       | 1        | 10                  |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType       | Page     | PromoCode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderType |
      | gold pass free item | checkout |           |                  |  |       | 1        | 10                  | delivery  |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType       | Page          | Promo ode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus  | OrderType |
      | gold pass free item | order details |           |                  |  |       | 1        | 10                  | Order Placed | delivery  |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType       | Page          | Promo ode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus | OrderType |
      | gold pass free item | order details |           |                  |  |       | 1        | 10                  | Delivered   | delivery  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1751  @11AugRun2 @mayank
  Scenario:DIGIX-T1751_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Bundles_$ Amount Off Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | bundle_$off   | cart | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | bundle_$off   | checkout | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | bundle_$off  | order details | 1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus |
      | bundle_$off  | order details | 1        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1752 @11AugRun2 @mayank
  Scenario:DIGIX-T1752_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Bundles_Fixed Price Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | bundle_fixed  | cart | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | bundle_fixed  | checkout | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | bundle_fixed  | order details | 1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus |
      | bundle_fixed  | order details | 1        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1754   @11AugRun1  @arati
  Scenario: DIGIX-T1754_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Basket Discounts_$Amount Off Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page |
      | basket discounts_$off_xproducts | cart |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType                  | Page     |
      | basket discounts_$off_xproducts| checkout |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page          |OrderStatus|
      | basket discounts_$off_xproducts | order details |Order Placed|
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page          | Quantity|OrderStatus|
      | basket discounts_$off_xproducts | order details |1        |Delivered  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1757  @11AugRun1  @arati @CA
  Scenario: DIGIX-T1757_[CA][Pickup][Promotions] Verify the promotion is applied correctly for [Fixed $ -Each item Promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType           | Page |
      | fixed$ off each item    | cart  |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType           | Page     |
      | fixed$ off each item    | checkout |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType          | Page          | OrderStatus  |OrderType|
      | fixed$ off each item   | order details | Order Placed |pickup|
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    Then the user waits for "5" seconds
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType          | Page          |  OrderStatus      |OrderType|
      | fixed$ off each item   | order details  |Complete          |pickup   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1763   @11AugRun1  @arati
  Scenario: DIGIX-T1763_[US][Delivery][Promotions] Verify discount is not applied after [Buy Item, Save on Second - limit] is reached
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page | Quantity |
      | Buy 1 and Save fixed $ on second | cart | 1        |

    Then user add "1" products with quantity 2 to cart via API when order type is "delivery" and country is "US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page | Quantity |
      | Buy 1 and Save fixed $ on second | cart | 2        |

    Then user add "1" products with quantity 3 to cart via API when order type is "delivery" and country is "US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to cart screen

    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page | Quantity |
      | Buy 1 and Save fixed $ on second | cart | 3        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page     | Quantity |
      | Buy 1 and Save fixed $ on second | checkout | 3        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page          | OrderStatus  |Quantity |
      | Buy 1 and Save fixed $ on second | order details | Order Placed |3        |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page          | Quantity |OrderStatus      |
      | Buy 1 and Save fixed $ on second | order details | 3        |Delivered |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1764   @11AugRun1  @arati
  Scenario:DIGIX-T1764_[US][Delivery][Promotions] Verify discount is not applied after [BuyX, GetY - limit] is reached
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity   |
      | Buy X Get Y   | cart |   1        |

    Then user add "1" products with quantity 2 to cart via API when order type is "delivery" and country is "US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page |   Label | Quantity |
      | Buy X Get Y   | cart |        | 2        |

    Then user add "1" products with quantity 3 to cart via API when order type is "delivery" and country is "US"
    And user kills app
    And user relaunch app
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 3        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | Buy X Get Y   | checkout |  3       |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | Buy X Get Y   | order details |  3       | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus      |
      | Buy X Get Y   | order details | 3        | Delivered |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1766  @11AugRun1  @arati @CA
  Scenario: DIGIX-T1766_[CA][Delivery][Promotions] Verify discount is not applied after [BuyX, GetY - limit] is reached
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 1        |

    Then user add "1" products with quantity 2 to cart via API when order type is "delivery" and country is "CA"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity  |
      | Buy X Get Y   | cart |  2        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity | LimitPerTransaction |
      | Buy X Get Y   | checkout | 2        | 1                   |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          |Quantity | LimitPerTransaction | OrderStatus  |
      | Buy X Get Y   | order details |2        | 1                   | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          |Quantity | LimitPerTransaction | OrderStatus      |
      | Buy X Get Y   | order details |2        | 1                   | Delivered |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1767  @11AugRun1   @arati
  Scenario: DIGIX-T1767_[US][Delivery][Promotions] Verify the promotion is applied correctly for [min and max range - $ Off - Each item Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page |Quantity|
      | product discount min &max range | cart |3       |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType                      | Page     |Quantity|
      | product discount min &max range    | checkout |3       |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page          | OrderStatus  |Quantity|
      | product discount min &max range | order details | Order Placed |3       |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                     | Page          | OrderStatus    |Quantity|
      | product discount min &max range   | order details |   Delivered    |3       |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1768  @11AugRun2 @mayank
  Scenario Outline: DIGIX-T1768_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Multiple Promotions]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    And user update the product quantity to 1
    Then the following promotions should be validated using data from excel
      | PromotionType | Page |
      | Fixed$_All    | cart |
    And the user closes the cart
    And user add following products to cart via API when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | Coke 355ml  |
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to cart screen
    Then the following promotions should be validated
      | PromotionType          | Page | Promotion | ProductName | Label   | Quantity | ExpectedDiscount |
      | productdiscount_x%_off | cart | 20        | Coke 355ml  | 20% off | 1        | 20               |
    And user increase the product quantity for "Coke 355ml" by 5 by using product name
    And the user scroll up
    And user decrease the product quantity by 1 quantities
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     |
      | Fixed$_All    | checkout |
    Then the following promotions should be validated
      | PromotionType              | Page     | CartThresholdAmount |  | ExpectedDiscount |
      | basket level %off discount | checkout | 15                  |  | 10               |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | OrderStatus  |
      | Fixed$_All    | order details | Order Placed |
    #To make it scroll till OrderStatus
    And the user scroll up
    And the user scroll up
    Then the following promotions should be validated
      | PromotionType              | Page          | CartThresholdAmount | DiscountField  | ExpectedDiscount | OrderStatus  |
      | basket level %off discount | order details | 15                  | Order Discount | 10                | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType              | Page          | CartThresholdAmount | DiscountField  | ExpectedDiscount | OrderStatus |
      | basket level %off discount | order details | 15                  | Order Discount | 10                | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001108   |

  @DIGIX-T1771  @11AugRun1  @arati @CA
  Scenario: DIGIX-T1771_[CA][Delivery][Promotions] Verify the promotion is applied correctly for [Buy Item, Save $ on Second Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page |
      | Buy 1 and Save fixed $ on second | cart |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page     |
      | Buy 1 and Save fixed $ on second | checkout |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page          | OrderStatus  |
      | Buy 1 and Save fixed $ on second | order details | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType                    | Page          | OrderStatus |
      | Buy 1 and Save fixed $ on second | order details | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1775 @11AugRun1 @amruta
  Scenario Outline: DIGIX-T1775_Verify the user is able to get the FREE SHIPPING while ordering an Item with a valid Free Shipping PROMO CODE
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Monster 16oz|
    Then user select the delivery address "39216"
    Then the user navigates to cart screen
    Then the following promotions should be validated
      | PromotionType                        | Page | PromoCode      | ExpectedDiscount | ProductName  | Label               | Quantity | CartThresholdAmount |
      | promo code free delivery on $10 cart | cart | FREEDELIVERY10 | 2.99             | Monster 16oz | Promo Code Applied! | 1        | 10                  |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType                        | Page     | PromoCode | ExpectedDiscount | ProductName  | Label | Quantity | CartThresholdAmount | DeliveryFee |
      | promo code free delivery on $10 cart | checkout |           | 2.99             | Monster 16oz |       | 1        | 10                  | 0.00        |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType                        | Page          | Promo ode | ExpectedDiscount | ProductName  | Label | Quantity | CartThresholdAmount | OrderStatus  | DeliveryFee |
      | promo code free delivery on $10 cart | order details |           | 2.99             | Monster 16oz |       | 1        | 10                  | Order Placed | 0.00        |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType                        | Page          | Promo ode | ExpectedDiscount | ProductName  | Label | Quantity | CartThresholdAmount | OrderStatus |
      | promo code free delivery on $10 cart | order details |           | 2.99             | Monster 16oz |       | 1        | 10                  | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001112   |

  @DIGIX-T1776  @11AugRun2 @mayank @CA
  Scenario:DIGIX-T1776_[CA][Pickup][Promotions] Verify the promotion is applied correctly for [Bundles_Fixed price Promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "CA"
    Then user select the pickup store
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | bundle_fixed  | cart | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | bundle_fixed  | checkout | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | bundle_fixed  | order details | 1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus |
      | bundle_fixed  | order details | 1        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1781   @11AugRun1 @amruta
  Scenario Outline: DIGIX-T1781_[US][Delivery][Promotions] Verify the promotion is applied correctly for [State and Nation-Wide Promotions]
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "38463"
    And user add following products to cart via API when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                  |
      | Ready to Bake Pizza - Cheese |
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to cart screen
    And user update the product quantity to 3
    Then user validate "state" level discount 4.50 off
    And the user closes the cart
    And the user deletes the existing cart for "<mobileNumber>"
    Then user update the delivery address "39216"
    Then user add "1" products with quantity 3 to cart via API when order type is "delivery" and country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
#    And user add following products to cart via API when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
#      | productName                  |
#      | Johnsonville Cheesy Chipotle Sausage|
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to cart screen
#    And user update the product quantity to 5
    Then user validate national level discount 10% off
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then user validate national level discount 10% off
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then user validate national level discount 10% off
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then user validate national level discount 10% off
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber |   deliveryAddress1        | deliveryAddress2                    |
      | 5550001132   |   104 Fleet St, Jersey City | 15300 Preston Rd Frisco |

  @DIGIX-T1783  @11AugRun2 @CA
  Scenario Outline: DIGIX-T1783_[CA][Delivery][Promotions] Verify the promo code is applied correctly for [Buy 3 Get 4th Free Promo code]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      | productName                   |  |
      | Gatorade Fruit Punch 828ml    |  |
      | Gatorade Glacier Freeze 828ml |  |
    Then user select the delivery address "32107"
    Then the user navigates to cart screen
    And user increase the product quantity for "Gatorade Fruit Punch 828ml" by 3 by using product name
    And user enter Promo Code "BUY3FREE4"
    Then the user validates "BUY3FREE4" is applied
    Then the following promotions should be validated
      | PromotionType | Page | ProductName                   | PromoCode | Quantity | LimitPerTransaction |
      | Buy X Get Y   | cart | Gatorade Glacier Freeze 828ml | BUY3FREE4 | 1        | 3                   |

    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated
      | PromotionType | Page     | ProductName                   | PromoCode | Quantity | LimitPerTransaction |
      | Buy X Get Y   | checkout | Gatorade Glacier Freeze 828ml | BUY3FREE4 | 1        | 3                   |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated
      | PromotionType | Page          | ProductName        | PromoCode | Quantity | LimitPerTransaction | OrderStatus  |
      | Buy X Get Y   | order details | Gatorade Glacier Freeze 828ml | BUY3FREE4 | 3        | 3                   | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated
      | PromotionType | Page          | ProductName        | PromoCode | Quantity | LimitPerTransaction | OrderStatus |
      | Buy X Get Y   | order details | Gatorade Glacier Freeze 828ml | BUY3FREE4 | 3        | 3                   | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001134   |

  @DIGIX-T1786   @11AugRun1 @amruta
  Scenario Outline: DIGIX-T1786_[US][Delivery][Promotions] Verify the promo code is applied correctly for [Buy 3 Get 4th Free Promo code]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Gatorade Fruit Punch 28oz|
      |Powerade Grape 28oz      |
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user increase the product quantity for "Gatorade Fruit Punch 28oz" by 3 by using product name
    And user enter Promo Code "B3G4PC"
    Then the user validates "B3G4PC" is applied
    Then the following promotions should be validated
      | PromotionType | Page | ProductName         | Quantity | LimitPerTransaction |
      | Buy X Get Y   | cart | Powerade Grape 28oz | 1        | 3                   |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated
      |PromotionType|Page|ProductName|Quantity|LimitPerTransaction|
      |Buy X Get Y|checkout|Powerade Grape 28oz|1|3|
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated
      |PromotionType|Page|ProductName|OrderStatus|Quantity|LimitPerTransaction|
      |Buy X Get Y|order details|Powerade Grape 28oz|Order Placed|1|3|
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated
      |PromotionType|Page         |ProductName        |OrderStatus     |Quantity|LimitPerTransaction|
      |Buy X Get Y  |order details|Powerade Grape 28oz|Delivered|  1     |        3          |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001135   |

  @DIGIX-T1787 @11AugRun1
  Scenario Outline: DIGIX-T1787_Verify the user is able to get the FIXED $ Amount for all promotional Items while ordering items with a valid FIXED$ - All item PROMO CODE
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName  |
      | Dr Pepper 2L |
    Then user select the delivery address "38463"
    Then the user navigates to cart screen
    Then the following promotions should be validated
      | PromotionType                          | Page | PromoCode  | ExpectedDiscount | ProductName  | Label               | Quantity | CartThresholdAmount |
      | get the fixed $ Amount with promo code | cart | FIXEDPROMO | 2.82             | Dr Pepper 2L | Promo Code Applied! | 1        |                     |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType                          | Page     | PromoCode  | ExpectedDiscount | ProductName  | Label | Quantity | CartThresholdAmount | DeliveryFee |
      | get the fixed $ Amount with promo code | checkout | FIXEDPROMO | 2.82             | Dr Pepper 2L |       | 1        | 10                  | 0.00        |

    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType                          | Page          | PromoCode  | ExpectedDiscount | ProductName  | Label | Quantity | CartThresholdAmount | OrderStatus  | DeliveryFee |
      | get the fixed $ Amount with promo code | order details | FIXEDPROMO | 2.82             | Dr Pepper 2L |       | 1        | 10                  | Order Placed | 0.00        |

    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType                          | Page          | Promo ode  | ExpectedDiscount | ProductName  | Label | Quantity | CartThresholdAmount | OrderStatus |
      | get the fixed $ Amount with promo code | order details | FIXEDPROMO | 2.82             | Dr Pepper 2L |       | 1        | 10                  | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      |mobileNumber|
      | 5550001137 |

  @DIGIX-T1789  @11AugRun2 @mayank
  Scenario Outline: DIGIX-T1789_[US][Delivery][Promotion] Verify the promo code is applied correctly for [Fixed $ -Each item Promo Code]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName   |
      | Smartwater 1L |
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    And user update the product quantity to 3
    And user enter Promo Code "STOREPROMO"
    Then the user validates "STOREPROMO" is applied
    Then the following promotions should be validated
      | PromotionType    | Page | PromoCode  | ExpectedDiscount | ProductName   | Quantity |
      | fixed $ per item | cart | STOREPROMO | 2.89             | Smartwater 1L | 3        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType    | Page     | PromoCode  | ExpectedDiscount | ProductName   | Quantity |
      | fixed $ per item | checkout | STOREPROMO | 2.89             | Smartwater 1L | 3        |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated
      | PromotionType    | Page          | PromoCode  | ExpectedDiscount | ProductName   | Quantity | OrderStatus  |
      | fixed $ per item | order details | STOREPROMO | 2.89             | Smartwater 1L | 3        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated
      | PromotionType    | Page          | PromoCode  | ExpectedDiscount | ProductName   | Quantity | OrderStatus |
      | fixed $ per item | order details | STOREPROMO | 2.89             | Smartwater 1L | 3        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      |mobileNumber|
      | 5550001106 |

  @DIGIX-T1791  @11AugRun1 @amruta
  Scenario: DIGIX-T1791_[US][Delivery][Promotions] Verify promo is applied correctly for [Gold Pass Subscribers - Free Delivery]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    And verify user is on the cart page
    And user update the product quantity to 3
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType                  | Page     |   Quantity |
      | gold pass free delivery        | checkout |    1        |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page           | Quantity | OrderStatus  |
      | gold pass free delivery         | order details  |  1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                   | Page          |   Quantity |  OrderStatus      |
      | gold pass free delivery         | order details |  1        |  Delivered |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1792 @11AugRun2
  Scenario:DIGIX-T1792_[US][Delivery][Promotions] Verify promo is applied correctly for [Gold Pass Subscriber - Free Product]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    And user update the product quantity to 3
    Then the following promotions should be validated using data from excel
      | PromotionType       | Page | Quantity |
      | gold pass free item | cart | 3        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType       | Page     | Quantity | OrderType |
      | gold pass free item | checkout | 3        | Delivery  |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType       | Page          | Quantity | Order Status | OrderType |
      | gold pass free item | order details | 3        | Order Placed | Delivery  |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType       | Page          | OrderType | OrderStatus |
      | gold pass free item | order details | Delivery  | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1851  @11AugRun2 @mayank @CA
  Scenario Outline: DIGIX-T1851_[CA][Delivery][Promotions] User is able to get the Basket level $Amount Off discount with a valid Promo Code
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "32107", country is "CA" and mobileNumber is "<mobileNumber>"
      |productName|
      |Enlightened Caramel Fudge|
    Then user select the delivery address "32107"
    Then the user navigates to cart screen
    And user enter Promo Code "BASKETOFFCA"
    And user validate partial text "Promo code" is displayed
    #Then the user validates "Invalid promo code" text is displayed
    Then user click on back button
    And user update the product quantity to 5
    And user enter Promo Code "BASKETOFFCA"
    Then the user validates "BASKETOFFCA" is applied
    Then the following promotions should be validated
      | PromotionType              | Page | PromoCode         | ExpectedDiscount | ProductName                  | Label   | Quantity | CartThresholdAmount |
      |basket discounts_$off        | cart | BASKETOFFCA         |  7.50          |Enlightened Caramel Fudge    |         |         |   40               |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType            | Page     | PromoCode | ExpectedDiscount | ProductName                         | Label | Quantity | CartThresholdAmount |OrderType|
      | basket discounts_$off     | checkout |  BASKETOFFCA   | 7.50          | Enlightened Caramel Fudge       |       |         | 40                  |delivery   |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType            | Page          | PromoCode | ExpectedDiscount | ProductName                           | Label | Quantity | CartThresholdAmount | OrderStatus  |OrderType|
      | basket discounts_$off     | order details | BASKETOFFCA  |  7.50         | Enlightened Caramel Fudge          |       |         |  40                 | Order Placed |delivery   |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | PromoCode   | ExpectedDiscount | ProductName                | Label | Quantity | CartThresholdAmount | OrderStatus | OrderType |
      | basket discounts_$off | order details | BASKETOFFCA | 7.50             | Enlightened Caramel Fudge |       |          | 40                  | Delivered           | delivery  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      |mobileNumber|
      | 5550001042 |

  @DIGIX-T1852  @11AugRun2 @amruta @7NOrderDetails
  Scenario Outline: DIGIX-T1852_[US][Pickup][Promotions] User is able to get the Basket level $Amount Off discount with a valid Promo Code
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "39216", country is "US" and mobileNumber is "<mobileNumber>"
      | productName |
      | 24/7 Life Foam Cooler 22Qt           |
    Then user select the pickup store "39216"
    Then the user navigates to cart screen
    And user enter Promo Code "BASKETOFF"
    Then the user validates "This Promo code cannot be applied." text is displayed
    Then user click on back button
    And user update the product quantity to 4
    And user enter Promo Code "BASKETOFF"
    Then the user validates "BASKETOFF" is applied
    Then the following promotions should be validated
      | PromotionType         | Page | PromoCode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount |
      | basket discounts_$off | cart | BASKETOFF | 7.50             |  |       |          | 40                  |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType         | Page     | PromoCode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderType |
      | basket discounts_$off | checkout | BASKETOFF | 7.50             |  |       |          | 40                  | pickup    |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | PromoCode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus  | OrderType |
      | basket discounts_$off | order details | BASKETOFF | 7.50             |  |       |          | 40                  | Order Placed | pickup    |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | PromoCode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus | OrderType |
      | basket discounts_$off | order details | BASKETOFF | 7.50             |  |       |          | 40                  | Complete    | pickup    |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      |mobileNumber|
      | 5550001035 |

  @DIGIX-T1855  @11AugRun2 @amruta
  Scenario:DIGIX-T1855_[US][Pickup][Promotions] User is able to get the $Off Amount per each item while ordering an Item with a valid [Product Discounts_ $ Off - Each Item]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the pickup store
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page |
      | $Off_Each     | cart |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | OrderType |
      | $Off_Each     | checkout | pickup    |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page           | OrderType | Order Status |
      | $Off_Each     | order details  | pickup    | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page      | OrderType | Order Status |
      | $Off_Each     | order details  | pickup    | Complete     |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1856  @11AugRun2 @amruta
  Scenario:DIGIX-T1856_[US][Pickup][Promotions] User is able to get the Fixed $ Amount per each item while ordering an Item with a valid [Fixed $ -Each item Promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "US"
    Then user select the pickup store
    And the user navigates to cart screen

    Then the following promotions should be validated using data from excel
      | PromotionType    | Page  |
      | fixed$_us_pickup | cart |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page     |
      | fixed$_us_pickup | checkout |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page           | Order Status |
      | fixed$_us_pickup | order details | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page           | Order Status |
      | fixed$_us_pickup | order details  | Complete     |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1863   @11AugRun2 @amruta
  Scenario: DIGIX-T1863_[US][Pickup][Promotions] User does not receive discount after reaching [BuyX, GetY PROMOTION LIMITATION]
    Given the user logs in and add "1" products when order type is "pickup", country is "US"
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 1        |
#    And user increase the product quantity for "Brisk Strawberry Melon 1L" by 3 by using product name
#    And user increase the product quantity for "Brisk Lemonade 1L" by 3 by using product name
    Then user add "1" products with quantity 2 to cart via API when order type is "pickup" and country is "US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And user navigates to 7-Eleven tab
    #And the user navigates to Seven-Eleven screen
    #And user select order tab as needed
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 2        |
    Then user add "1" products with quantity 3 to cart via API when order type is "pickup" and country is "US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 3        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | Buy X Get Y   | checkout | 3        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | Buy X Get Y   | order details | 3        | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus      |
      | Buy X Get Y   | order details | 3        | Ready For Pickup |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1864   @11AugRun2 @amruta @CA
  Scenario Outline: DIGIX-T1864_[CA][Delivery][Promotions] User gets the Highest applicable discount between State and Nation-Wide Promotions.
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user update the delivery address "32656"
    #Then user select the delivery address for store "32656" for store level promotion validation
    Then the user navigates to cart screen
    Then the following promotions should be validated
      | PromotionType         | Page | PromoCode | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount |
      | basket discounts_$off | cart |           | 2.00             |  |       | 1        | 15                  |
    And the user deletes the existing cart for "<mobileNumber>"
    Then user add "1" products with quantity 2 to cart via API when order type is "delivery" and country is "CA",store is "32107" from Excel sheet category "storeProducts_$5-10_CA"
    And the user closes the cart
    Then user update the delivery address "32107"
    #Then user select the delivery address for store "32107" for store level promotion validation
    Then the user navigates to cart screen
    Then the following promotions should be validated
      | PromotionType         | Page | PromoCode | ExpectedDiscount |  | CartThresholdAmount |
      | basket discounts_$off | cart |           | 4.00             |  | 25                  |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType         | Page     | PromoCode | ExpectedDiscount | CartThresholdAmount | OrderType |
      | basket discounts_$off | checkout |           | 4.00             | 25                  | delivery  |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | PromoCode | ExpectedDiscount | CartThresholdAmount | OrderStatus  | OrderType |
      | basket discounts_$off | order details |           | 4.00             | 25                  | Order Placed | delivery  |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | PromoCode | ExpectedDiscount | CartThresholdAmount | OrderStatus | OrderType |
      | basket discounts_$off | order details |           | 4.00             | 25                  | Delivered   | delivery  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | DeliveryAddress1                       | DeliveryAddress2           |
      | 5550001035   | 14111 127 STREET Edmonton, Alberta, CA | 1260 Middleton Way Vernon, |

  @DIGIX-T1871  @11AugRun2 @amruta
  Scenario Outline: DIGIX-T1871_[US][Pickup][Promotions] Verify the promotion is applied correctly for [Gold Pass Subscribers - Free Item]
    Given the user logs in with "<mobileNumber>" and add product when order type is "pickup", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      |productName|
      |Diet Pepsi 20oz|
    Then user select the pickup store "38463"
    And the user navigates to cart screen
    And user increase the product quantity for "Diet Pepsi 20oz" by 5 by using product name
    Then the following promotions should be validated
      | PromotionType       | Page | PromoCode | ExpectedDiscount | ProductName     | Label | Quantity | CartThresholdAmount |
      | gold pass free item | cart |           |                  | Diet Pepsi 20oz |       | 5        | 10                  |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType       | Page     | PromoCode | ExpectedDiscount | ProductName     | Label | Quantity | CartThresholdAmount | OrderType |
      | gold pass free item | checkout |           |                  | Diet Pepsi 20oz |       | 5        | 10                  | pickup    |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType       | Page          | Promo ode | ExpectedDiscount | ProductName     | Label | Quantity | CartThresholdAmount | OrderStatus  | OrderType |
      | gold pass free item | order details |           |                  | Diet Pepsi 20oz |       | 5        | 10                  | Order Placed | pickup    |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType       | Page          | Promo ode | ExpectedDiscount | ProductName     | Label | Quantity | CartThresholdAmount | OrderStatus | OrderType |
      | gold pass free item | order details |           |                  | Diet Pepsi 20oz |       | 5        | 10                  | Complete    | pickup    |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber |
      | 5550001044   |





