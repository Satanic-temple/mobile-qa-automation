@NewApproach

Feature: Order Placement

  @DIGIX-T1234
  Scenario Outline: Add an Hot items using keyword search by logging in as a new user, Update the qty and validate cart , pay the order amount by adding VISA card, place the order, and provide feedback
    #DIGIX-T1809
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
#    And user clicks on privacy policy link
#    And validates privacy policy section for US and CA
#    And validates terms and conditions links for US and CA
#    And user clicks on back button on privacy policy and terms of use screen
    When the user taps on SignInOrRegister
    Then the user register the new user with invalid zipcode "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<invalidzipCode>"
    And user verifies Continue button is "not displayed"
    And user enters valid zipCode "<validzipcode>"
    And the user clicks on continue button
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds different delivery address for "41940"
    And user is navigated to user profile screen
    And user clicks on account details
#    And validates account details field values are equals to "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<validzipcode>"
    And the user clicks on back button on account details page
    And user close user profile
    #1649
    And verify user is on the home page
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    And the user scroll to "Coffee" category
    Then user swipe and go to product "Starbucks Frappuccino Mocha 13.7oz" from "Coffee"
    And user selected a "<flavor1>" of user choice
    And the user add product to cart
    Then user swipe and go to product "Starbucks Doubleshot Energy Mocha 15oz" from "Coffee"
    And user selected a "<flavor2>" of user choice
    And the user add product to cart
    #2693
    And the user scroll up
    And User search for "Red Bull 12oz" by using search type "Keyword"
    And user validates search results with exact match will show first for "Red Bull 12oz"
    And user close search view
    And the user taps on view cart button
    #1902
    And user validate details for Cart screen
    And user update the product quantity to 2
    Then user verifies quantity is increased by 1
    And user decrease the product quantity by 1
    Then user verifies quantity is decreased by 1

    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"

    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user verifies transaction details in DB for "OrderID"
    Then user close feedback screen
    And the user waits for "5" seconds
    Then user validates order status screen when orderType is "Delivery" and order status "Delivered"
    And the user navigates to Order Details
    And verify user is on the Order Details Page and user validates order details
    Then user clicks on help icon order details
    Then user click on back button on help screen

    Examples:
      | mobileNumber | email             | firstName | lastName | invalidzipCode | validzipcode | flavor1         | flavor2        |
      | 4196982034   | 2034@testmail.com | Randy     | Strosin  | 3029           | 75035        | White Chocolate | Espresso Light |


    @DIGIX-T1235
    Scenario Outline: Add items from the Convenience subcategory's PDP page- Fresh Food->Pizza, Desserts, Breakfast, Fruits & Veggies, Fresh Bakery using navigation by logging in as a new user,Update the qty and validate cart,Validate checkout page with the below types of fee;Small  Basket Fee, Convenience Fee, Delivery Fee pay the order amount by adding VISA card, place the order and  cancelled by customer
      #1596
      Given the user logs in with "<mobileNumber>"
      #1494,1496,1498,1500,1502
      Then user select the pickup store "41940"
      And user adds 1 item from below mentioned "<category>"
        | category         |
        | Pizza            |
        | Desserts         |
        | Breakfast        |
        | Fruits & Veggies |
        | Fresh Bakery     |
      #2049, 2050, 2057

      And the user navigates to cart screen
      And user taps on continue to checkout button
      And verify Last chance before checkout screen
      And user is navigated to checkout screen
      Then verify delivery fee is zero
      And user click on taxes and fee icon
      Then verify small basket fee is "1.99"
      And verify the convenience fee should be 0.99
      And user close taxes and fees details
      And user click on back arrow

      #2116
      When User makes payment with "Default" card
      And click on view order status and get "StoreID" and "OrderID"
      Then user validates order status screen when orderType is "Pickup" and order status "Order Placed"
      Then user clicks on help icon
      Then the user validates "Help" text is present on the screen
      And the user waits for "10" seconds
      Then the user validates "I want to cancel my order" text is present on the screen
      And user click on "I want to cancel my Order" option
      Then the user validates "Cancel Order" text is present on the screen
      And user click on "I no longer want it" option on cancel order screen
      Then user click on continue button from Cancel Order
      And user click on Cancel order button


      Examples:
        | mobileNumber |
        |              |