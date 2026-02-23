@CommunityDiscount @OctoberDevelopment
#Need to run this module sequentially with 1 thread
Feature: Community Discounts

  @DIGIX-T2936
  Scenario Outline:DIGIX-T2936_Enter Community Discounts Flow Student
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    Then the user taps on Continue button
    Then the user click on Return To app button
    Then verify Verified label is display for 'Students: Extra 5¢/gal' text
    Then verify 'Students' radio button is not display
    Then the user click on close button
    And the user clicks on back button
#    Then the user clicks on User profile for android
#    And the user click on Sign Out button

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | userName | password |
      | 5550005114   | 5114@testmail.com | Rex    | Rempel    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |


  @DIGIX-T3004
  Scenario Outline:DIGIX-T3004_Enter Community Discounts Flow Check What is ID.Me
    Given the user logs in with "<mobileNumber>"
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user click on What is id me text
    And the user validate What is id me screen
    And the user clicks on back button
    Then the user validate community discount screen

    Examples:
      |mobileNumber|
      | 5550001785 |

  @DIGIX-T3016
  Scenario Outline:DIGIX-T3016_Enter Community Discounts Flow Check Terms and Conditions
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    And the user click on Terms and Conditions on Community Discounts page
    And the user validate Terms and Condition screen
    And the user tap on back button

    Examples:
      |mobileNumber|
      | 5550001784 |

  @DIGIX-T2932
  Scenario:DIGIX-T2932_Verify whether Community Discount option is not visible in mega menu to guest user.
    Given The app is launched
    Then user close location popup
    When the user taps on ContinueAsGuest
    Then the user clicks on User profile
    Then verify Community Discounts section is not display

  @DIGIX-T2933
  Scenario Outline:DIGIX-T2933_To verify whether Community Discount option is not visible in mega menu to Canada user.
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    Then verify Community Discounts section is not display

    Examples:
      |mobileNumber|
      | 5550001804 |

  @DIGIX-T3003
  Scenario Outline:DIGIX-T3003_Enter Community Discounts Flow Community Discounts Screen with 6 Options
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    And the user validate id.me screen

    Examples:
      |mobileNumber| email   | firstName | lastName | zipCode | country | userName | password |
      | 5550005115 | 5115@testmail.com | Mike    | Rempel    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |

  @DIGIX-T2934
  Scenario Outline:DIGIX-T2934_To verify whether 40% student discount is applied in GP Hub screen when user verifies successfully as Student.
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    Then the user taps on Continue button
    Then the user click on Return To app button
    And the user clicks on back button
    Then the user clicks on User profile for android
    And the user click on Sign Out button
    Then the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and clicks on Continue button
    Then the user enters mobile OTP "<mobileNumber>"
    Then verify user is on the home page
    And user click on home page

    Then the user clicks on User profile
    And the user taps on subscribe button
    Then verify user navigates to gold pass subscription screen
    And verify 'Student Discount Applied' 40 off message display on screen
    And the user deletes the existing account for "<mobileNumber>"

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | userName | password |
      | 5550005113   | 5113@testmail.com | Catrina    | Catrina    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |


  @DIGIX-T2935
  Scenario Outline:DIGIX-T2935_Enter Community Discounts Flow Teacher
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    And the user select 'Teacher' radio button option
    Then the user taps on Continue button
    Then the user click on Return To app button
    Then verify Verified label is display for 'Teachers: Extra 5¢/gal' text
    Then verify 'Teacher' radio button is not display
    Then the user click on close button
    And the user clicks on back button
#    Then the user clicks on User profile for android
#    And the user click on Sign Out button

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | userName | password |
      | 5550005116   | 5116@testmail.com | Peggy    | Emmerich    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |



  @DIGIX-T2999
  Scenario Outline:DIGIX-T2999_Enter Community Discounts Flow Nurse
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    And the user select 'Nurse' radio button option
    Then the user taps on Continue button
    Then the user click on Return To app button
    Then verify Verified label is display for 'Nurse: Extra 5¢/gal' text
    Then verify 'Nurse' radio button is not display
    Then the user click on close button
    And the user clicks on back button
#    Then the user clicks on User profile for android
#    And the user click on Sign Out button

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | userName | password |
      | 5550005117   | 5117@testmail.com | Joanne    | Fisher    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |

  @DIGIX-T3000
  Scenario Outline:DIGIX-T3000_Enter Community Discounts Flow Military
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    And the user select 'Military' radio button option
    Then the user taps on Continue button
    Then the user click on Return To app button
    Then verify Verified label is display for 'Military & Veterans: Extra 5¢/gal' text
    Then verify 'Military' radio button is not display
    Then the user click on close button
    And the user clicks on back button
#    Then the user clicks on User profile for android
#    And the user click on Sign Out button

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | userName | password |
      | 5550005118   | 5118@testmail.com | Rene    | Hermann    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |

  @DIGIX-T3001
  Scenario Outline:DIGIX-T3001_Enter Community Discounts Flow First responder
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    And the user select 'First Responder' radio button option
    Then the user taps on Continue button
    Then the user click on Return To app button
    Then verify Verified label is display for 'First Responders: Extra 5¢/gal' text
    Then verify 'First Responder' radio button is not display
    Then the user click on close button
    And the user clicks on back button
#    Then the user clicks on User profile for android
#    And the user click on Sign Out button

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | userName | password |
      | 5550005119   | 5119@testmail.com | Wallace    | Stroman    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |

  @DIGIX-T3002
  Scenario Outline:DIGIX-T3002_Enter Community Discounts Flow Medical
    Given The app is launched
    Then user close the location access popup
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>", "<changeEmail>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user select the delivery address "39216"
    And verify user is on the home page
    And user click on home page
    Then the user clicks on User profile
    Then the user taps on Community Discounts
    Then the user taps on verifyWithIdMe
    Then the user enter email address and password "<userName>", "<password>"
    And the user select 'Medical Provider' radio button option
    Then the user taps on Continue button
    Then the user click on Return To app button
    Then verify Verified label is display for 'Medical: Extra 5¢/gal' text
    Then verify 'Medical Provider' radio button is not display
    Then the user click on close button
    And the user clicks on back button
#    Then the user clicks on User profile for android
#    And the user click on Sign Out button

    Examples:
      | mobileNumber | email             | firstName | lastName | zipCode | country | userName | password |
      | 5550005120   | 5120@testmail.com | Jay    | Fadel    | 39216   | US      | partner+7-eleven-test-mil-240502-7d0872@id.me | GGmAb6wwy7g! |



