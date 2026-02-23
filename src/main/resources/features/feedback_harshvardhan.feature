#Feature: 7N Order Feedback Backlog
#
#  @DIGIX-T3686
#  Scenario: DIGIX-T3686_[7N][Order Feedback Backlog] - Feedback : check all options on feedback screen can be selected
#    Given The app is launched
#    And the user logs in the app
#    And verify user is on the home page
#    And the user adds any 1 products in the cart from HOME > "Deals"
#    And user taps on back arrow button
#    And the user taps on view cart button
#    And user taps on continue to checkout button
#    Then verify Last chance before checkout screen
#    And user is navigated to checkout screen
#    And the user taps on pay button
#    And click on view order status and get "OrderID"
#    Then the user fulfills the delivery order using "OrderID" and response code should be 200
##    And user rates the order as 1 star
##    And user submits rating
#
#
#
#
