@Promotions @FullTestSuiteRun
Feature: Promotions

  ##Test data sheet needs to be updated frequently(on interval of 3-4 days) to ensure items added in cart through api is in sync with DB.
  #For that, we have to make FetchExcelData=true in data.properties and keep DIGIX-T1001 as tag in RunnerTest to ensure TestData sheet populates correctly, then start execution.

 ###Akshay
  @DIGIX-T1741   @11AugRun1  @arati
  Scenario: DIGIX-T1741_[US][Delivery][Promotions] Verify the promotion is applied correctly for [BuyX, GetY Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | Buy X Get Y   | checkout | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity |   OrderStatus  |
      | Buy X Get Y   | order details  | 1        |  Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity |   OrderStatus      |
      | Buy X Get Y   | order details |  1        |  Delivered |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1742  @11AugRun1  @arati
  Scenario: DIGIX-T1742_[US][Delivery][Promotions] Verify the promotion is applied correctly for [BOGO promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    And the user verifies promotion is not applied when quantity is 1
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|
      |BOGO|cart|2|
    And user update the product quantity to 3
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|
      |BOGO|cart|4|
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|
      |BOGO|checkout|4|
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|OrderStatus|
      |BOGO|order details|4|Order Placed|
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|OrderStatus|
      |BOGO|order details|4|Delivered|
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1745  @11AugRun1  @arati @CA
  Scenario: DIGIX-T1745_[CA][Delivery][Promotions] Verify the promotion is applied correctly for [BOGO Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    And the user verifies promotion is not applied when quantity is 1
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | BOGO          | cart | 2        |
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | BOGO          | cart | 3        |
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | BOGO          | cart | 4        |
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | BOGO          | cart | 5        |
    And user decrease the product quantity by 1 quantities
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | BOGO          | cart | 4        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|
      |BOGO|checkout|4|
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|OrderStatus|
      |BOGO|order details|4|Order Placed|
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      |PromotionType|Page|Quantity|OrderStatus|
      |BOGO|order details|4|Delivered|
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1728   @11AugRun1 @arati
  Scenario: DIGIX-T1728_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Product Discounts_$Off - All Items]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType  | Page |
      | $off_all items | cart |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType  | Page     |
      | $off_all items | checkout |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType  | Page          |  OrderStatus  |
      | $off_all items | order details |  order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType  | Page          |  OrderStatus      |
      | $off_all items | order details | Delivered |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1727     @11AugRun1   @arati
  Scenario: DIGIX-T1727_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Basket Discounts with min Basket value_$Off Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    #And user increase the product quantity for "Large Pizza - Supreme" by 3 by using product name
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page |Quantity  |
      | basket discounts_$off | cart | 3        |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page     | Quantity  |OrderType|
      | basket discounts_$off | checkout | 3         |delivery |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page           | Quantity  | OrderStatus  |OrderType|
      | basket discounts_$off | order details  | 3         | Order Placed |delivery |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page          | Quantity |  OrderStatus      |OrderType|
      | basket discounts_$off | order details |  3       | Delivered |delivery   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1759   @11AugRun1  @arati
  Scenario: DIGIX-T1759_[US][Delivery][Promotions] Verify the promotion is applied correctly for [State-Level Promotions]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user update the delivery address "39216"
    #Then user select the "Texas" delivery address "39216"
    And the user navigates to Seven-Eleven screen
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType   | Page  |
      | Buy X Get Y     | cart |
    And user click on close cart screen button
    And user click on home page
    And user select order tab as needed
    Then user update the delivery address "41940"
    #Then user select the "NonTexas" delivery address "41940"
    And the user waits for "5" seconds
    Then the user navigates to cart screen
    #And user verifies "David Ranch Sunflower Seeds 5.25oz" "Buy David Get RnchSnflwr" is not applied in cart
    Then user validate "Buy David Get RnchSnflwr" should not be applied for "David Ranch Sunflower Seeds 5.25oz,David Sunflower Seeds 5.25oz" on "cart" screen
    #And user verify text "Buy David Get RnchSnflwr" is not displayed
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    #Then user validate "Buy DNacho Get DRanch" should not be applied for "Doritos Nacho 2.75 oz,Doritos Cool Ranch 2.75 oz" on "checkout" screen
    And the user taps on Cart Summary
    And user verify text "Buy David Get RnchSnflwr" is not displayed
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    #Then user validate "Buy DNacho Get DRanch" should not be applied for "Doritos Nacho 2.75 oz,Doritos Cool Ranch 2.75 oz" on "order details" screen
    And user verify text "Buy David Get RnchSnflwr" is not displayed
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    #Then user validate "Buy DNacho Get DRanch" should not be applied for "Doritos Nacho 2.75 oz,Doritos Cool Ranch 2.75 oz" on "order details" screen
    And user verify text "Buy David Get RnchSnflwr" is not displayed
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1761  @11AugRun1  @arati
  Scenario: DIGIX-T1761_[US][Pickup][Promotions] Verify the promotion is applied correctly for [Store-Level Promotions]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    And user update the delivery address "39216"
    And user change the pickup address new flow to "39216"
    #Then user select the delivery address for store "39216" for store level promotion validation
    Then the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType   | Page  |
      | Buy X Get Y      | cart |
    And user click on close cart screen button
    And user click on home page
    And user update the delivery address "29066"
    And user change the pickup address new flow to "29066"
    #Then user select the delivery address for store "29066" for store level promotion validation
    Then the user navigates to cart screen
    #And user verify text "Buy David Get RnchSnflwr" is not displayed
    And user verifies "David Ranch Sunflower Seeds 5.25oz" "Buy David Get RnchSnflwr" is not applied in cart
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    And user verify text "Buy David Get RnchSnflwr" is not displayed
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    And user verify text "Buy David Get RnchSnflwr" is not displayed
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    And user verify text "Buy David Get RnchSnflwr" is not displayed
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

    ###Dinesh
  @DIGIX-T1770 @11AugRun1   @arati @CA
  Scenario: DIGIX-T1770_[CA][Delivery][Promotions] Verify the promotion is applied correctly for [Basket Discounts with min basket value_$Off Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page    |
      | basket discounts_$off     | cart    |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page      |OrderType|
      | basket discounts_$off      | checkout  |delivery |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page            | OrderStatus  |OrderType|
      | basket discounts_$off      | order details   | Order Placed |delivery |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page          | OrderStatus |OrderType|
      | basket discounts_$off      | order details  | Delivered |delivery  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1769 @11AugRun1 @amruta
  Scenario: DIGIX-T1769_Verify the Canada user is able to get the FREE DELIVERY when the user spend $X Amount while ordering items with a valid SPEND $X AMOUNT, GET FREE DELIVERY Promotion
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    And user update the product quantity to 3
    Then the following promotions should be validated using data from excel
      | PromotionType                            | Page |
      | free delivery on $10 cart CA            | cart |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType                               | Page     |  DeliveryFee |
      | free delivery on $10 cart CA                | checkout |     0.00        |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                               | Page          | OrderStatus  | DeliveryFee |
      | free delivery on $10 cart CA                | order details | Order Placed |  0.00          |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                               | Page          | OrderStatus  | DeliveryFee |
      | free delivery on $10 cart CA                | order details | Delivered |  0.00        |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1779 @11AugRun1 @amruta
  Scenario: DIGIX-T1779_Verify the user is able to get Free Delivery while ordering with the valid promo code.
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page | PromoCode      | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount |
      | promo code free delivery on $10 cart | cart | FREEDELIVERY10 | 2.99             |  |       | 1        | 10                  |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page     | PromoCode      | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | DeliveryFee |
      | promo code free delivery on $10 cart | checkout | FREEDELIVERY10 | 2.99             |  |       | 1        | 10                  | 0.00        |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page          | PromoCode      | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus  | DeliveryFee |
      | promo code free delivery on $10 cart | order details | FREEDELIVERY10 | 2.99             |  |       | 1        | 10                  | Order Placed | 0.00        |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page          | PromoCode      | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus |
      | promo code free delivery on $10 cart | order details | FREEDELIVERY10 | 2.99             |  |       | 1        | 10                  | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1755  @11AugRun1  @arati
  Scenario: DIGIX-T1755_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Item level & Basket level promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US",store is "39216" from Excel sheet category "promo_itemDiscount%Off-EachItem_US"
    Then user select the delivery address "39216"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      |PromotionType         |Page|
      |productdiscount_x%_off|cart|
    And verify user is on the cart page

    Then user add "1" products with quantity 4 to cart via API when order type is "delivery" and country is "US",store is "39216" from Excel sheet category "promo_basketDiscount$Off_US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared

    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page |Quantity  |
      | get the item level first then the basket level | cart | 3        |

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

    Then the following promotions should be validated using data from excel
      | PromotionType         | Page | OrderType |
      | get the item level first then the basket level | checkout | Delivery|

    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"

    Then the following promotions should be validated using data from excel
      | PromotionType         | Page            | OrderStatus  |OrderType |
      | get the item level first then the basket level |  order details  | Order Placed |delivery|
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"

    Then the following promotions should be validated using data from excel
      | PromotionType         | Page          | OrderStatus |OrderType |
      | get the item level first then the basket level | order details | Delivered   |delivery|
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

##rutuja

  @DIGIX-T1731  @11AugRun1   @arati
  Scenario: DIGIX-T1731_Verify the user is able to get the FREE DELIVERY when the user spend $X Amount while ordering items with a valid SPEND $X AMOUNT, GET FREE DELIVERY Promotion
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                | Page | DeliveryFee |
      | free delivery on $20 cart US | cart | 0.00        |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

    Then the following promotions should be validated using data from excel
      | PromotionType                | Page     | DeliveryFee |
      | free delivery on $20 cart US | checkout | 0.00        |

    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                | Page           | OrderStatus  | DeliveryFee |
      | free delivery on $20 cart US | order details  | Order Placed | 0.00        |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                | Page          | OrderStatus|DeliveryFee |
      | free delivery on $20 cart US | order details | Delivered |0.00        |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

    ###Sanjika

  @DIGIX-T1721   @11AugRun2  @arati @7NOrderDetails
  Scenario: DIGIX-T1721_[US][Delivery][Promotions] Verify the promotion is applied correctly for [Basket Discounts_% off Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page  | Quantity  |
      | basket level %off discount | cart  | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page  | Quantity  |
      | basket level %off discount | checkout  | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page          | Quantity  | OrderStatus  |
      | basket level %off discount | order details |  1         | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType              | Page          | Quantity | OrderStatus |
      | basket level %off discount | order details | 1        | Delivered   |
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1793  @11AugRun2 @mayank
  Scenario Outline: DIGIX-T1793_Verify the user is able get Invalid Promo Error while ordering items and apply Invalid promo Code
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName                  |
      | Small Slurpee Coke 12oz     |
    Then user select the delivery address "38463"
    And the user navigates to cart screen
    And user enter Promo Code "FREEDELIV"
    Then the user validates invalid "FREEDELIV" is applied
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    Then the following promotions should be validated
      | PromotionType | Page          | PromoCode | ExpectedDiscount | ProductName          | Label | Quantity | OrderStatus  |
      | Invalid Promo | order details | FREEDELIV |                  | Small Slurpee Coke 12oz |       | 1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    Then user verifies transaction details in DB for "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated
      | PromotionType | Page          | PromoCode | ExpectedDiscount | ProductName             | Label | Quantity | OrderStatus |
      | Invalid Promo | order details | FREEDELIV |                  | Small Slurpee Coke 12oz |       | 1        | Delivered   |
    And the user go back from Order Details
    And user close feedback popup
    And the user logs out from the app
    Examples:
      | mobileNumber |
      | 5550001139   |

  @DIGIX-T1794  @11AugRun2 @mayank @CA
  Scenario: DIGIX-T1794_[CA][Delivery][Promotions] Verify the User should not be able to apply [Invalid Promo Code]
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    And user enter Promo Code "FREEDELIV"
    Then the user validates invalid "FREEDELIV" is applied
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | PromoCode | Quantity | OrderStatus  |
      | Invalid Promo | order details | FREEDELIV | 1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | PromoCode | Quantity | OrderStatus |
      | Invalid Promo | order details | FREEDELIV | 1        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1772   @11AugRun2 @mayank
  Scenario: DIGIX-T1772_[US][Delivery][Promotions] Verify the User should not be able to apply [Expired Promo Code]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    And user update the product quantity to 6
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page | PromoCode | Quantity |
      | Expiry Promocode | cart | EXPIRY    | 6        |
    And user enter Promo Code "EXPIRY"
    Then the user validates invalid "EXPIRY" is applied
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page | PromoCode | Quantity |
      | Expiry Promocode | cart | EXPIRY    | 6        |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page     | PromoCode | Quantity |
      | Expiry Promocode | checkout | EXPIRY    | 6        |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page          | PromoCode | Quantity | OrderStatus  |
      | Expiry Promocode | order details | EXPIRY    | 6        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType    | Page          | PromoCode | Quantity | OrderStatus |
      | Expiry Promocode | order details | EXPIRY    | 6        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


####manasa
  @DIGIX-T1756  @11AugRun2 @mayank
  Scenario:DIGIX-T1756_[US][Delivery][Promotions] Verify the promotion is applied correctly for [BASKET Discounts_% OFF Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      |PromotionType                        |Page|
      |spend$x_amount_getbasketdiscount_%off|cart|
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType                         | Page     |
      | spend$x_amount_getbasketdiscount_%off | checkout |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      |PromotionType                        |Page         |OrderStatus |
      |spend$x_amount_getbasketdiscount_%off|order details|order Placed|
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                         | Page          | OrderStatus |
      | spend$x_amount_getbasketdiscount_%off | order details | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1758  @11AugRun2 @mayank @CA
  Scenario: DIGIX-T1758_[CA][Delivery][Promotions] Verify the promotion is applied correctly for [Product Discounts_ $ Off - Each Item promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    #And user increase the product quantity for "Powerade 946ml -ION4 Mixd Berry" by 2 by using product name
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
      | PromotionType | Page          | OrderStatus  |
      | $Off_Each     | order details | order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | OrderStatus |
      | $Off_Each     | order details | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1780  @11AugRun2 @mayank @CA
  Scenario: DIGIX-T1780_[CA][Delivery][Promotions] Verify the promotion is applied correctly for [Basket Discounts_% off Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address
    And the user navigates to cart screen
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      | PromotionType            | Page | Quantity |
      | basket_discounts_percent | cart | 2        |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType            | Page     | Quantity |
      | basket_discounts_percent | checkout | 2        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType            | Page          | Quantity | OrderStatus  |
      | basket_discounts_percent | order details | 2        | order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType            | Page          | Quantity | OrderStatus |
      | basket_discounts_percent | order details | 2        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1765  @11AugRun @mayank
  Scenario: DIGIX-T1765_[US][Delivery][Promotions] Verify the Promotion is applied correctly for [Only Item level Promotion]
    Given the user logs in and add "1" products when order type is "delivery", country is "US"
    Then user select the delivery address
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType          | Page | Quantity |
      | productdiscount_x%_off | cart | 1        |
    And  the user closes the cart
    #And the user taps on add items on cart page
    And User search for "Red Bull 20oz" by using search type "Keyword"
    And the user go to product "Red Bull 20oz"
    And the user adds 4 product to cart
    And the user add product to cart
    And the user taps on view cart button
    Then the following promotions should be validated using data from excel
      | PromotionType          | Page | Quantity |
      | productdiscount_x%_off | cart | 1        |
    Then the following promotions should be validated
      | PromotionType | Page | CartThresholdAmount | DiscountField  | ExpectedDiscount |
      | DiscountField | cart | 25                  | Order Discount | 4.5              |
    And user decrease the product quantity for "Red Bull 20oz" by 4 by using product name
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType          | Page     | Quantity |
      | productdiscount_x%_off | checkout | 1        |
    And the user close cart summary
    Then user verify text "Order Discount" is not displayed
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType          | Page          | Quantity | OrderStatus  |
      | productdiscount_x%_off | order details | 1        | Order Placed |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType          | Page          | Quantity | OrderStatus |
      | productdiscount_x%_off | order details | 1        | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1790  @11AugRun2
  Scenario Outline:DIGIX-T1790_[US][Delivery][Promotions] Verify the promo code is applied correctly for [Store-level promo code]
    Given the user logs in with "<mobileNumber>" and add product when order type is "delivery", store is "38463", country is "US" and mobileNumber is "<mobileNumber>"
      | productName             |
      | Crispy Chicken Sandwich |
    Then user select the delivery address "38463"
    Then the user navigates to cart screen
    Then user update the product quantity to 3
    Then user click on promo codes
    Then the user search for promo "PROMOSTORE"
    Then the following promotions should be validated
      | PromotionType          | Page | Promotion | ProductName             | Label                  | Quantity | ExpectedDiscount |
      | productdiscount_x%_off | cart | 10        | Crispy Chicken Sandwich | Buy3 10% offPROMOSTORE | 1        | 10               |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType          | Page     | Promotion | ProductName             | Label                  | Quantity | ExpectedDiscount |
      | productdiscount_x%_off | checkout | 10        | Crispy Chicken Sandwich | Buy3 10% offPROMOSTORE | 1        | 10               |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType          | Page          | Promotion | ProductName             | Label                  | Quantity | ExpectedDiscount | Order Status |
      | productdiscount_x%_off | order details | 10        | Crispy Chicken Sandwich | Buy3 10% offPROMOSTORE | 1        | 10               | Order Placed |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app
    Examples:
      |mobileNumber|
      |5550001117  |

#arati new tcs
  @DIGIX-T1853  @11AugRun2 @amruta
  Scenario:DIGIX-T1853_[US][Pickup][Promotions] User is able to get the BASKET level $OFF Discount while ordering items with Cart Total amount $X AMOUNT with a valid [Basket Discounts_$OFF Promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "US"
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page | Quantity |
      | basket discounts_$off | cart | 1        |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page     | OrderType |
      | basket discounts_$off | checkout | pickup    |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page          | OrderType | OrderStatus  |
      | basket discounts_$off | order details | pickup    | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType         | Page          | OrderType | OrderStatus      |
      | basket discounts_$off | order details | pickup    | Ready for Pickup |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1872  @11AugRun2 @amruta @CA
  Scenario: DIGIX-T1872_[CA][Delivery][Promotions] Verify the DMA level promotion is applied when it offers the highest discount compared to Nation-Wide promotions
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user update the delivery address "32656"
    And the user navigates to cart screen
    Then the following promotions should be validated
      | PromotionType         | Page | PromoCode | ExpectedDiscount |  | CartThresholdAmount |
      | basket discounts_$off | cart |           | 2.00             |  | 15                  |
    And the user closes the cart
    And the user navigates to Seven-Eleven screen
    Then user update the delivery address "32107"
    Then the user navigates to cart screen
    Then the following promotions should be validated
      | PromotionType         | Page | PromoCode | ExpectedDiscount |  | CartThresholdAmount |
      | basket discounts_$off | cart |           | 4.00             |  | 25                  |
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType         | Page     | PromoCode | ExpectedDiscount | OrderType | CartThresholdAmount |
      | basket discounts_$off | checkout |           | 4.00             | delivery          | 25                  |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | Order Status | ExpectedDiscount | Quantity | CartThresholdAmount | OrderType |
      | basket discounts_$off | order details | Order Placed | 4.00             | 5        | 25                  | delivery  |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | Order Status | ExpectedDiscount | Quantity | CartThresholdAmount | OrderType |
      | basket discounts_$off | order details | Delivered    | 4.00             | 5        | 25                  | delivery  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1846   @11AugRun2 @mayank @CA
 Scenario:DIGIX-T1846_[CA][Pickup][Promotions] Buy a product and get free product while ordering an Item with a valid [BuyX, GetY Promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "CA"
    Then user select the pickup store "32107"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | Buy X Get Y   | checkout | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | Buy X Get Y   | order details | 1        | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus      |
      | Buy X Get Y   | order details | 1        | Ready for Pickup |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

#Akshay new test cases

  @DIGIX-T1850   @11AugRun2 @mayank @OptimisationTest
  Scenario: DIGIX-T1850_[US][Pickup][Promotions] User is able to get the second quantity of the Item free while ordering an Item with a valid [BOGO promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "US"
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    And the user verifies promotion is not applied when quantity is 1
    And user update the product quantity to 2
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | BOGO          | cart | 2        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | BOGO          | checkout | 2        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | BOGO          | order details | 2        | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus      |
      | BOGO          | order details | 2        | Ready for Pickup |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1854  @11AugRun2 @amruta @7NOrderDetails
  Scenario: DIGIX_T1854_[US][Pickup][Promotions] User is able to buy a product and get free product while ordering an Item with a valid [BuyX, GetY Promotion]
    Given the user logs in and add "1" products when order type is "pickup", country is "US"
    Then user select the pickup store "39216"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType | Page | Quantity |
      | Buy X Get Y   | cart | 1        |
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on Cart Summary
    Then the following promotions should be validated using data from excel
      | PromotionType | Page     | Quantity |
      | Buy X Get Y   | checkout | 1        |
    And the user close cart summary
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus  |
      | Buy X Get Y   | order details | 1        | Order Placed |
    And the user go back from Order Details
    When the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    And  the user navigates to Order Details
    Then the following promotions should be validated using data from excel
      | PromotionType | Page          | Quantity | OrderStatus      |
      | Buy X Get Y   | order details | 1        | Ready for Pickup |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app


  @DIGIX-T1788 @mayank
  Scenario: DIGIX-T1788_[CA][Delivery][Promotion] Verify the promo code is applied correctly for [Free Delivery Promo Code]
    Given the user logs in and add "1" products when order type is "delivery", country is "CA"
    Then user select the delivery address "32107"
    And the user navigates to cart screen
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page | PromoCode      | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount |
      | promo code free delivery on $10 cart | cart | STOREPROMOCA | 2.99             |  |       | 1        | 15                  |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page     | PromoCode     | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | DeliveryFee |
      | promo code free delivery on $10 cart | checkout | STOREPROMOCA | 2.99             |  |       | 1        | 15                  | 0.00        |
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page          | PromoCode     | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus  | DeliveryFee |
      | promo code free delivery on $10 cart | order details | STOREPROMOCA | 2.99             |  |       | 1        | 15                  | Order Placed | 0.00        |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated using data from excel
      | PromotionType                        | Page          | PromoCode     | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus |
      | promo code free delivery on $10 cart | order details | STOREPROMOCA | 2.99             |  |       | 1        | 15                  | Delivered   |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

  @DIGIX-T1777 @mayank
  Scenario Outline: DIGIX-T1777_[US][Delivery][Promotions] Verify the promo code is applied correctly for [711 treat promo code]
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address after deleting existing account details "38463"
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigates to cart screen
    And user enter Promo Code "TREATPROMO"
    Then the user validates "TREATPROMO" is applied
    Then the following promotions should be validated
      | PromotionType         | Page | PromoCode  | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount |
      | basket discounts_$off | cart | TREATPROMO | 7.00             |  |       |          | 10                  |
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Then the following promotions should be validated
      | PromotionType         | Page     | PromoCode  | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderType |
      | basket discounts_$off | checkout | TREATPROMO | 7.00             |  |       |          | 10                  | delivery  |
    And user select the add payment method
    Then user add new Credit or Debit card for account
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | PromoCode  | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus  | OrderType |
      | basket discounts_$off | order details | TREATPROMO | 7.00             |  |       |          | 10                  | Order Placed | delivery  |
    And the user go back from Order Details
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And user click on "Order Details"
    Then the following promotions should be validated
      | PromotionType         | Page          | PromoCode  | ExpectedDiscount |  | Label | Quantity | CartThresholdAmount | OrderStatus | OrderType |
      | basket discounts_$off | order details | TREATPROMO | 7.00             |  |       |          | 10                  | Delivered   | delivery  |
    And the user go back from Order Details
    Then user verifies transaction details in DB for "OrderID"
    And user close feedback popup
    And the user logs out from the app

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country |  |
      | 5550005188   | 5550005188@tcstestmail.com | Adam      | Tyle     | 75035   | US      |  |