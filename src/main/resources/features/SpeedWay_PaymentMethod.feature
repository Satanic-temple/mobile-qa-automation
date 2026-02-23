@SpeedwayMegaMenuPaymentMethod
Feature:SpeedwayPaymentMethod

  @DIGIX-T3011 @done
  Scenario Outline: DIGIX-T3011_Verify user able to select Credit/Debit as default payment method.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user add credit card if the precondition required and credit card should not be default for speedway
#    And user taps on account menu of speedway
    And click on Payment Methods
    And user click on the non-default card arrow
#    And the user validates "Edit Card Details" text is present on the screen
    And verify user is on edit card details screen and default payment method toggle is off
    And user click on the default toggle button
    And the user click on back button
    And verify the default payment method for "Credit or Debit Card"

    Examples:
      | mobileNumber |
      | 5550004024  |

  @DIGIX-T2942 @done
  Scenario Outline: DIGIX-T2942_Verify user able to turn off default toggle for Credit/Debit card and choose another payment as default from bottom sheet.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And user click on the default toggle button
    Then select any other payment method
    Then click on Apply button
    Then the user waits for '5' seconds
    And the user click on back button
    Examples:
      | mobileNumber   |
      | 5550003526     |

  @DIGIX-T3247 @done
  Scenario Outline: DIGIX-T3247_Verify the only payment method selected as default payment, when user deletes default card payment.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user add the visa card if the precondition required and default toggle should be on for speedway
#    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on GotIt

    Examples:
      | mobileNumber |
      | 5550003584   |


  @DIGIX-T3244   @run11 @done
  Scenario Outline: DIGIX-T3244_Verify newly added card saved as default, no payments on file.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user deletes credit card if the precondition required for speedway
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<zipCode>" "<firstName>"
    And verify the default payment method for "Credit or Debit Card"

    Examples:
      | mobileNumber |  cardNumber       | expiryDate | cvc | zipCode | firstName |
      | 5550003529   |  4242424242424242 | 12/26      | 123 | 26369   | Charity   |


  @DIGIX-T2941  @run11 @done
  Scenario Outline: DIGIX-T2941_Verify user able to delete non default credit/debit card payment method.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user add the visa card if the precondition required and default toggle should be off for "US" speedway
#    And click on Payment Methods
    And user click on the non-default card diners
    And the user validates "Edit Card Details" text is present on the screen
    And verify user is on edit card details screen and default payment method toggle is off
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    Examples:
      | mobileNumber |
      | 5550003632   |

  @DIGIX-T2940 @done
  Scenario Outline: DIGIX-T2940_Verify user able to delete default credit/debit card payment method, when no other payments on file
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user add the visa card if the precondition required and default toggle should be off for "US" speedway
#    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button

    Examples:
      | mobileNumber  |
      | 5550004005    |

  @DIGIX-T2938 @done
  Scenario Outline: DIGIX-T2938_Verify user able to delete default credit/debit card payment method and choose any other payment from bottom sheet as default
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user add the visa card if the precondition required and default toggle should be on for speedway for 3 cards
#    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And verify user is on edit card details screen and default payment method toggle is on
    Then user click on delete card icon
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    Then user click on change button
    Then select any other payment
    Then the user waits for '10' seconds
    Then click on Apply button

    Examples:
      | mobileNumber  |
      | 5550003581    |

  @DIGIX-T2937 @done
  Scenario Outline: DIGIX-T2937_Verify user able to delete default credit/debit card payment method and set suggested payment as default.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user add the visa card if the precondition required and default toggle should be on for speedway
#    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And verify user is on edit card details screen and default payment method toggle is on
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on GotIt

    Examples:
      | mobileNumber |
      | 5550003582   |

  @DIGIX-T3014 @done
  Scenario Outline: DIGIX-T3014_Verify User able to add SpeedWay Gift card when no other payment available
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user deletes the gift card if the precondition required
    And click on Payment Methods
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber>" "<addAccessCode>"
    And verify user got the alert gift card added on Payment Method
    Then click on GotIt

    Examples:
      | mobileNumber | cardNumber         | addAccessCode |
      | 5550003527   |7078859400000785249 |     4480      |

  @DIGIX-T3015  @run11 @done
  Scenario Outline: DIGIX-T3015_Verify that user able to delete speedway gift card
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber>" "<addAccessCode>"
    And verify user got the alert gift card added on Payment Method
    Then click on GotIt
    And click on saved payment method
    And verify saved payment method details
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method for Giftcard
    And the user taps on delete gift card button
    Then verify user should be able to see add payment method

    Examples:
      | mobileNumber |cardNumber         | addAccessCode |
      | 5550004012  |7078859400000785223 |     7361      |


  @DIGIX-T3179 @done
  Scenario Outline: DIGIX-T3179_Verify the alert message when the user tries to add a duplicate Speedway gift card
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber>" "<addAccessCode>"
    Then click on GotIt
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber1>" "<addAccessCode1>"
    And verify user got the alert gift card already saved on Payment Method

    Examples:
      | mobileNumber | cardNumber         | addAccessCode |cardNumber1         |      addAccessCode1|
      | 5550003098  |7078859400000785223  |     7361      |7078859400000785223 |  7361               |

  @DIGIX-T3242 @done
  Scenario Outline: DIGIX-T3242_Verify the display of 5 cards limit reached alert in Payment Methods screen.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And the user scroll down
    And user click on credit or debit card
    And the user validates "We allow 5 cards per account" text is present on the screen
    Then click on GotIt

    Examples:
      | mobileNumber |
      | 5550004019   |


  @DIGIX-T3243 @run11 @done
  Scenario Outline: DIGIX-T3243_Verify user able to edit default/non default card details.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And if the current expiry date is not "12/26" then update it to "12/26"
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And user modify expiry of card to "<modifiedExpiry>"
    And verifies the modified expiry below the payment method is "<modifiedExpiry>"
    And the user click on back button
    And click on Payment Methods
    And user click on the default card arrow
    And user modify expiry of card to "<previousExp>"

    Examples:
      | mobileNumber |  | modifiedExpiry  | previousExp |
      | 5550003523   |  | 03/35           |  12/26      |

  @DIGIX-T3188 @done
  Scenario Outline: DIGIX-T3188_Verify Gift card limit reached alert when user tries to add 6th gift card.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And the user scroll down
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber1>" "<addAccessCode1>"
    And the user click on got it
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber2>" "<addAccessCode2>"
    And the user click on got it
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber3>" "<addAccessCode3>"
    And the user click on got it
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber4>" "<addAccessCode4>"
    And the user click on got it
    And the user scroll down
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber5>" "<addAccessCode5>"
    And the user click on got it
    And the user scroll down
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber6>" "<addAccessCode6>"
    And verify user got the alert gift card limit reached on Payment Method
    And the user click on got it
    Examples:
      | mobileNumber | cardNumber1         | addAccessCode1 | cardNumber2         | addAccessCode2 |  cardNumber3         | addAccessCode3 |  cardNumber4         | addAccessCode4 |  cardNumber5         | addAccessCode5 |  cardNumber6         | addAccessCode6 |
      | 5550003580   |7078859400000785249  |     4480       | 7078859400000785223 | 7361           |  7078859400000785264 | 3045           |  7078859400000785231 | 4385           |  7078859400000785215 | 4700           |  7078859400000785272 | 1628           |

  @DIGIX-T3218 @done
  Scenario Outline: DIGIX-T3218_Verify the alert when user tries to add invalid gift card.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber>" "<addAccessCode>"
    And verify user got the alert gift card not found on payment method
    And the user click on got it
    Examples:
      | mobileNumber | cardNumber         | addAccessCode |
      | 5550004000   |7078859400000123456 |     7361      |

  @DIGIX-T3224 @run11
  Scenario Outline: DIGIX-T3224_Verify the alert when user tries too add speed way gift card with $0 balance
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber>" "<addAccessCode>"
    And verify user got the alert gift card added on Payment Method
    Then click on GotIt
    And verify user should be able to see saved payment method
    And user click on edit gift card details screen
    Then the user waits for "5" seconds
    And Verify balance as zero under gift card option
    And the user click on back button

    Examples:
      | mobileNumber | cardNumber          | addAccessCode |
      | 5550003631   | 7078859400000785249 |     4480      |

#    Examples:
#      | mobileNumber | cardNumber          | addAccessCode |
#      | 5550003631   | 7078850100000003044 |     1234      |

  @DIGIX-T3217 @done
  Scenario Outline: DIGIX-T3217_Verify that latest added gift card appearing first
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page
    And user click on home page
    And user taps on account menu of speedway
    And click on Payment Methods
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber1>" "<addAccessCode1>"
#    And the user click on got it in alert message
    And the user click on got it
    And user click on gift card option
    And user add the card by entering gift card details "<cardNumber2>" "<addAccessCode2>"
#    And the user click on got it in alert message
    And the user click on got it
    And user verify giftcard added top "<expectedGiftcard>"

    Examples:
      | mobileNumber |cardNumber1         | cardNumber2         |addAccessCode1 | addAccessCode2 | expectedGiftcard|
      |  5550003633  |7078859400000785223 | 7078859400000785272 |7361           |     1628       |  5272           |

