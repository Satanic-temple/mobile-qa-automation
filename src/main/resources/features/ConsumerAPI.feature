Feature: ConsumerAPI
  @API
# Scenario: Verify user profile details
#    Given the user have a valid bearer token
#    When the user send request to generate OTP for mobile number "3852968265"
#    Then user authenticate using the mobile OTP
#   Then user send request to generate email OTP for "arti@yopmail.com"
#  Then user authenticate using the email OTP
#    When the user hits getProfile API
#   Then the response status should be 200
#   And the response body should contain the expected profile attributes

@deletecart
Scenario Outline: Verify cart deletion
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then the user logs in the app using "<mobileNumber>"
#    And verify user is on the home page
#    And the user verifies view cart button is not visible
#    Then user clicks on "convenience" Category
#    Then user select "Fresh Food" subcategory
#    When the user taps on category "Pizza"
#    And the user the add 1 product from PLP
#    And the user navigates to cart screen
#    And the user verifies cart is not empty
    And the user deletes the existing cart for "<mobileNumber>"
  Examples:
    |mobileNumber|
    | 5550005705 |

  @deleteaccount
  Scenario Outline: Verify account deletion
    And the user deletes the existing account for "<mobileNumber>"
    Examples:
      |mobileNumber|
      | 4196982034 |