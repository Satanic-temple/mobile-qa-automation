#  For MegaMenu Legal use the tag as @LegalMegaMenu
@LegalMegaMenu
Feature:  MegaMenuLegal

  @DIGIX-T2914
  Scenario Outline: DIGIX-T2914_[7N][7E][Legal]-Legal tab under Account for CA address
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "32656"
    Then the user clicks on User profile
    Then the user taps on legal
    Then the user click on Terms and Conditions
    And the user validate the Terms And Conditions Web Page
    Then the user click back button
    And the user click on Privacy Policy Tab
    And the user validate the Privacy Policy Web Page
    Then the user click back button

    Examples:
      | mobileNumber |
      | 5550001773  |

  @DIGIX-T2915
  Scenario Outline: DIGIX-T2915_[7N][7E][Legal]-Legal tab under Account for US address
    Given The app is launched
#    And the user deletes the existing account for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    Then the user taps on dont locate me and No thanks start shopping
#    Then user select the delivery address "39216"
#    And the user clicks on User profile
#    And user logs out from profile screen
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    Then the user taps on legal
    Then the user click on Terms and Conditions
    And the user validate the Terms And Conditions Web Page
    Then the user click back button
    And the user click on Privacy Policy Tab
    And the user validate the Privacy Policy Web Page
    Then the user click back button
    And the user click on California Consumer Privacy Tab
    And the user validate California Consumer Privacy Page
    Then the user click back button
    And the user click on Cleaning Product Act Menu Item Tab
    And the user validate the Cleaning Product Act Menu Item Page
    Then the user click back button
#    And the user click on do not share info Tab
#    And the user validate the do not share info Page
#    And user click on submit button by selecting a state
#    And user validate popup message on do not share info page
#    Then the user click back button
    And the user click on do not share info Tab
    Then user verifies do not sell page after selecting state

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country |
      | 5550001779   | 1779@testmail.com | Renata    | Henx     | 75035   | US      |

  @DIGIX-T2917
  Scenario: DIGIX-T2917_[7N][7E][Legal] - Validate the legal links (Privacy and T&C) on bottom of login screen
    Given The app is launched
    Then user close location popup
    And verify sign in or register button is visible
    And user clicks on privacy policy link
    And validates privacy policy section for US and CA
    And user clicks on back button on privacy policy and terms of use screen
    And the user clicks on terms of use link
    And validates terms and conditions links for US and CA
    And user clicks on back button on privacy policy and terms of use screen

  @DIGIX-T2916
  Scenario Outline: DIGIX-T2916_[7N][7E][Legal]-CA_Validate that legal links from T&C Overlay and T&C pop-up open
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    Then user navigate to order type on homepage and cancel it
    And user go to account details section
    Then the user click on Zip Code
    Then the user enter new Zip Code  "Canada", "T6V1l7"
    And the user validate the Terms and Policy Pop up is displayed
    Then the user click on Terms and Conditions CA text
    And the user validate the Terms And Conditions Page after changing country
    Then the user click back button on terms and conditions
    Then the user click on Privacy Policy CA text
    And the user validate the Consumer Privacy Policy Page after changing country
    Then the user click back button on terms and conditions
    And the user click the checkbox on popup
    Then user select the delivery address "32656"
    And user clicks on account details for 7Now IOS
    Then user verifies the zip Code is updated

    Examples:
      | mobileNumber | email                   | firstName | lastName | zipCode | country |
      | 5550004448   | 5550004448@testmail.com | Royal     | McClure  | 75035   | US      |

  @DIGIX-T3100
  Scenario Outline: DIGIX-T3100_[7N][7E][Legal]-US_Validate that legal links from T&C Overlay and T&C pop-up open
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
#    Then user select the delivery address "32656"
    Then the user handles popup
    Then user navigate to order type on homepage and cancel it
    And user go to account details section
    Then the user click on Zip Code
    Then the user enter new Zip Code  "US", "75035"
    And the user validate the Terms and Policy Pop up is displayed
    Then the user click on Terms and Conditions US text
    And the user validate the Terms And Conditions Web Page
    Then the user click back button on terms and conditions
    Then the user click on Privacy Policy US text
    And the user validate the Privacy Policy Web Page
    Then the user click back button on terms and conditions
    And the user click the checkbox on popup
    Then user select the delivery address "39216"
    And user clicks on account details for 7Now IOS
    Then user verifies the zip Code is updated

    Examples:
      | mobileNumber | email                   | firstName | lastName | zipCode | country |
      | 5550004449   | 5550004449@testmail.com | Dante     | Farrell  | T6V1l7  | Canada  |

  @DIGIX-T3214
  Scenario Outline: DIGIX-T3214_[7N][7E][Legal]-Verify all the options are listed under Legal Mega menu as Guest User
    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    Then Order Type or Homepage Page should displayed to set the address for delivery or Pickup
    When user goes to user profile without setting address
    Then the user taps on legal
    Then the user click on Terms and Conditions
    And the user validate the Terms And Conditions Web Page for guest user
    Then the user click back button
    And the user click on Privacy Policy Tab
    And the user validate the Privacy Policy Web Page for guest user
    Then the user click back button
#   Guest user of 7Now only will have the California Consumer Privacy and Cleaning Product Act Menu Item Tab
    Then user validate California Consumer Privacy and Cleaning Product Act Menu Item Tab for 7Now guest user
    And the user click on do not share info Tab
    And the user validate the do not share info Page
    And user click on submit button by selecting a state for guest user
    And user validate popup message on do not share info page
    Then the user click back button
    Then the user click back button
    And verify user is on Mega menu screen

    Examples:
      | mobileNumber |
      |              |