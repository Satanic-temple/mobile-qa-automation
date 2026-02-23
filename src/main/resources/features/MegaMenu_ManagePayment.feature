#Run these module on the iPhone 15 series for iOS

@OctoberDevelopment
@MegaMenu_ManagePayments_oct
Feature: Mega Menu Manage Payment Functionality

  @DIGIX-T2982
  Scenario Outline: DIGIX-T2982_Verify the only payment method selected as default payment, when user deletes default card payment.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required and default toggle should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And verify user is on edit card details screen and default payment method toggle is on
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on OK


    Examples:
      | mobileNumber |
      | 5550001843   |



  @DIGIX-T2974 @MMgotfailed
  Scenario Outline: DIGIX-T2974_Verify user able to delete default credit/debit card payment method and set suggested payment as default.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required and default toggle should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And verify user is on edit card details screen and default payment method toggle is on
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then the user click on got it

    Examples:
      | mobileNumber |
      | 5550001844   |


  @DIGIX-T2997 @12febfail
  Scenario Outline: DIGIX-T2997_Verify Canada user able to delete non default credit/debit card payment method.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    And user add the visa card if the precondition required and default toggle should be off for "Canada"
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the non-default card arrow
    And verify user is on edit card details screen and default payment method toggle is off
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button

    Examples:
      | mobileNumber |
      | 5550001845   |


  @DIGIX-T2988 @12febfail
  Scenario Outline: DIGIX-T2988_Verify user able to delete default & auto reload card & set suggested card for default & auto reload when other cards on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user click on home page
    When the user navigate to user profile from home page
#    And user add the visa card if the precondition required and default toggle should be on and auto reload should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And verify user is on edit card details screen and default payment method toggle is on
    And verify user should be able to see Used for wallet Auto Reload is enabled
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on OK

    Examples:
      | mobileNumber |
      | 5550001846   |


  @DIGIX-T2989 @MMgotfailed
  Scenario Outline: DIGIX-T2989_Verify user able to delete default & auto reload card and add new card for default & auto reload when no other cards on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required for only one card and default toggle should be on and auto reload should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And verify user is on edit card details screen and default payment method toggle is on
    And verify user should be able to see Used for wallet Auto Reload is enabled
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on OK

    Examples:
      | mobileNumber |
      | 5550001847   |


  @DIGIX-T2990
  Scenario Outline: DIGIX-T2990_Verify user able to delete default & auto reload card when no other cards on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required for only one card and default toggle should be on and auto reload should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And verify user is on edit card details screen and default payment method toggle is on
    And verify user should be able to see Used for wallet Auto Reload is enabled
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on NOT NOW button

    Examples:
      | mobileNumber |
      | 5550001841   |


  @DIGIX-T2814 @MMgotfailed
  Scenario Outline: DIGIX-T2814_Verify that user able to add SNAP EBT card when other payment methods on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user deletes the EBT card if the precondition required and default toggle should be off
#    And click on Payment Methods
    Then user validate EBT Payment along with New label is present
    And click on EBT card
    And verifies user is on Add EBT Card Page and About SNAP is displayed
    And Add EBT card number "<cardNumber>"



    Examples:
      | mobileNumber |  | cardNumber          |
      | 5550001840   |  | 9999878675676767879 |



  @DIGIX-T2998 @MMgotfailed @12febfail
  Scenario Outline: DIGIX-T2998_Verify Canada user able to edit default/non default card details.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    Then the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And if the current expiry date is not "12/26" then update it to "12/26"
    And the user click on back button
    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And user modify expiry of card to "<modifiedExpiry>"
    And verifies the modified expiry below the payment method is "<modifiedExpiry>"
    And the user click on back button
    And click on Payment Methods
    And user click on the default card arrow
    And user modify expiry of card to "<previousExp>"


    Examples:
      | mobileNumber | modifiedExpiry  |previousExp|
      | 5550005884   | 03/35           |12/26      |




  @DIGIX-T2978 @MMgotfailed @12febfail
  Scenario Outline: DIGIX-T2978_Verify user able to edit default/non default card details.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And if the current expiry date is not "12/26" then update it to "12/26"
    And the user click on back button
    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And user modify expiry of card to "<modifiedExpiry>"
    And verifies the modified expiry below the payment method is "<modifiedExpiry>"
    And the user click on back button
    And click on Payment Methods
    And user click on the default card arrow
    And user modify expiry of card to "<previousExp>"


    Examples:
      | mobileNumber | modifiedExpiry  |previousExp|
      | 5550001849   | 03/35           |12/26      |



  @DIGIX-T2986 @MMgotfailed
  Scenario Outline: DIGIX-T2986_Verify user able to delete non default auto reload card when no other cards on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required for only one card and non-default toggle should be on and auto reload should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the non-default card arrow
    And verify user is on edit card details screen and default payment method toggle is off
    And verify user should be able to see Used for wallet Auto Reload is enabled
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on NOT NOW button

    Examples:
      | mobileNumber |
      | 5550001839   |

  @DIGIX-T2985
  Scenario Outline: DIGIX-T2985_Verify user able to delete non default auto reload card and add new card for Auto Reload when no other cards on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required for only one card and non-default toggle should be on and auto reload should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the non-default card arrow
    And verify user is on edit card details screen and default payment method toggle is off
    And verify user should be able to see Used for wallet Auto Reload is enabled
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on OK


    Examples:
      | mobileNumber |
      | 5550001838   |

  @DIGIX-T2987 @MMgotfailed
  Scenario Outline: DIGIX-T2987_Verify user able to delete default & auto reload card & change card for default & auto reload when other cards on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required for only one card and default toggle should be on and auto reload should be on for card
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And verify user is on edit card details screen and default payment method toggle is on
    And verify user should be able to see Used for wallet Auto Reload is enabled
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    And user click on change button
    And select any other payment
    And click on Apply button


    Examples:
      | mobileNumber |
      | 5550001837   |



  @DIGIX-T2984 @12febfail
  Scenario Outline: DIGIX-T2984_Verify user able to delete non default auto reload card and change card for auto reload when other cards on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the non-visa card if the precondition required for only one card and non-default toggle should be on and auto reload should be on
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the non-default card diners
    And verify user is on edit card details screen and default payment method toggle is off
    And verify user should be able to see Used for wallet Auto Reload is enabled
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    And user click on change button
    And select any other payment
    And click on Apply button


    Examples:
      | mobileNumber |
      | 5550003025   |


  @DIGIX-T2820
  Scenario Outline: DIGIX-T2820_Verify the display of EBT label in Add Products screen when the store doesn't support EBT.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And click on EBT card
    And click on back button from EBT
    And the user click on back button
    And user clicks on  close button on profile Mega Menu
    And user navigates to order tab
    Then the user taps on category "Deals"
#    And the user taps on specific product by name "Slurpee Coke 30oz"
    And the user add product by name "Slurpee Coke 30oz"
    Then verify snap tag is not there


    Examples:
      | mobileNumber |
      | 5550003050   |

#    Harsh

  @DIGIX-T2980 @MMgotfailed
  Scenario Outline: DIGIX-T2980_Verify user able to select Credit/Debit as default payment method.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add credit card if the precondition required and credit card should not be default
    And click on Payment Methods
    And user clicks on arrow beside the non default Credit or Debit card.
    And verify user is on edit card details screen and default payment method toggle is off
    And user click on the default toggle button
    And the user click on back button
    And verify the default payment method for "Credit or Debit Card"



    Examples:
      | mobileNumber |
      | 5550001791  |


  @DIGIX-T2981
  Scenario Outline: DIGIX-T2981_Verify newly added card saved as default, no payments on file.
    Given the user logs in with "<mobileNumber>"
    Then user update the delivery address "39216"
    And user deletes credit card if the precondition required
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<zipCode>" "<firstName>"
    And verify the default payment method for "Credit or Debit Card"


    Examples:
      | mobileNumber |  cardNumber       | expiryDate | cvc | zipCode | firstName |
      | 5550001789   |  4242424242424242 | 12/26      | 123 | 26369   | Charity   |


  @DIGIX-T2818
  Scenario Outline: DIGIX-T2818_Verify the display of SNAP EBT label in Add Products screen when user has EBT card added to the file.

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    Then the user taps on category "Deals"
#    And the user taps on specific product by name "Slurpee Coke 30oz"
    And the user add product by name "Slurpee Coke 30oz"
    Then verify snap tag

    Examples:
      | mobileNumber |
      | 5550001797  |

  @DIGIX-T2819
  Scenario Outline: DIGIX-T2819_Verify the display of EBT label in Add Products screen when user doesn't have EBT card added to the file.

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    Then the user taps on category "Deals"
#    And the user taps on specific product by name "Slurpee Coke 30oz"
    And the user add product by name "Slurpee Coke 30oz"
    Then verify snap tag

    Examples:
      | mobileNumber |
      | 5550001800   |

  @DIGIX-T2973 @MMgotfailed
  Scenario Outline: DIGIX-T2973_Verify the display of 5 cards limit reached alert in Payment Methods screen.

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    And the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
#    And the user scroll down
    And user click on credit or debit card
    And user verify text "We allow 5 cards per account" is displayed
    And user taps on Got It button

    Examples:
      | mobileNumber |
      | 5550001799   |

  @DIGIX-T2976 @MMgotfailed
  Scenario Outline: DIGIX-T2976_Verify user able to delete default credit/debit card payment method, when no other payments on file.

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    And user add the visa card if the precondition required and default toggle should be off for "US"
    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    Then user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button

    Examples:
      | mobileNumber   |
      | 5550001829     |


  @DIGIX-T2977
  Scenario Outline: DIGIX-T2977_Verify user able to delete non default credit/debit card payment method.

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    And user add the visa card if the precondition required and default toggle should be off for "US"
    And click on Payment Methods
    And user click on the non-default card arrow
    And user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button

    Examples:
      | mobileNumber  |
      | 5550001801    |

#Ravi

  @DIGIX-T2975 @MMgotfailed
  Scenario Outline: DIGIX-T2975_Verify user able to delete default credit/debit card payment method and choose any other payment from bottom sheet as default
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add the visa card if the precondition required and default toggle should be on
    And click on Payment Methods
    And user click on the default card arrow
    And the user validates "Edit Card Details" text is present on the screen
    And verify user is on edit card details screen and default payment method toggle is on
    Then user click on delete card icon
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    Then user click on change button
    Then select any other payment from above
    Then click on Apply button


    Examples:
      | mobileNumber   |
      | 5550001790     |


  @DIGIX-T2996 @MMgotfailed
  Scenario Outline: DIGIX-T2996_Verify Canada user able to add Card payment to the profile
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    And user deletes credit card if the precondition required
    Then user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<zipCode>" "<firstName>"

    Examples:
      | mobileNumber   | cardNumber       | expiryDate | cvc | zipCode | firstName |
      | 5550005885     | 4242424242424242 | 12/29      | 123 | V1B2V9  | Charity   |


  @DIGIX-T2979
  Scenario Outline: DIGIX-T2979_Verify user able to turn off default toggle for Credit/Debit card and choose another payment as default from bottom sheet
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38463"
    And user click on home page
    And user add credit card if the precondition required and credit card should be default
    And click on Payment Methods
    And user click on the default card arrow
    And user click on the default toggle button
    And select any other payment wallet
    Then click on Apply button
    Then the user waits for '5' seconds
    And the user click on back button
    And user verifies default is showing on "7-Eleven Wallet"


    Examples:
      |mobileNumber|
      | 5550001782 |


  @DIGIX-T2813
  Scenario Outline: DIGIX-T2813_Verify that user able to delete SNAP EBT Card when other Payment Methods available on file
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add EBT card if the precondition required
    And click on Payment Methods
    And user click on the non-default card arrow
    Then user click on delete card icon
    And user click on delete button
    And user validate EBT Payment along with New label is present


    Examples:
      | mobileNumber |
      | 5550001796   |


  @DIGIX-T2812
  Scenario Outline: DIGIX-T2812_Verify that existing user able to check available balance of SNAP EBT card
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38720"
    Then the user clicks on User profile
    And click on Payment Methods
    Then user click on the non-default card arrow
    Then user click on the Check Balance
    Then Add EBT PIN number "<ebtPin>"
    Then user click on the Submit button
    Then the user should see the available balance, date, and time correctly

    Examples:
      | mobileNumber | ebtPin |
      | 5550001803   |  1234  |


  @DIGIX-T2983 @MMgotfailed
  Scenario Outline: DIGIX-T2983_Verify user able to delete non default auto reload card and set suggested card for Auto Reload when other cards on file
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user click on home page
    And user add the non-visa card if the precondition required for only one card and non-default toggle should be on and auto reload should be on
    And click on Payment Methods
    And user click on the non-default card diners
    Then verify user is on edit card details screen and default payment method toggle is off
    And verify user should be able to see Used for wallet Auto Reload is enabled
    And user click on delete card icon
    Then verify user got the alert Delete Payment Method
    And user click on delete button
    Then verify Payment Method Deleted alert displayed
    Then the user click on got it


    Examples:
      | mobileNumber |
      | 5550001806   |


#    To Run these Paypal testcases, networkLogs should be false in the browserstack.yml file


  @DIGIX-T2829 @MMgotfailed @PaypalPayment @12febfail
  Scenario Outline: DIGIX-T2829_Verify user able to add PayPal payment method in Payment Methods screen, when no other payments on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user deletes the paypal if the precondition required
    And click on Payment Methods
    And user clicks on Paypal from Payment Method Screen
    And user login with paypal credentials into Paypal app "<email>" "<password>"
    And the user validates "Payment Methods" text is present on the screen
    And the user click on back button
    And click on Payment Methods
    And PayPal payment is added to the profile as default



    Examples:
      | mobileNumber |  email                                 | password  | email             |
      | 5550001848   |  sb-wnqix7338711@personal.example.com  | Test@1234 | 1848@testmail.com |


  @DIGIX-T2832 @MMgotfailed @PaypalPayment @12febfail
  Scenario Outline: DIGIX-T2832_Verify user able to delete default PayPal payment method and set suggested payment as default.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add paypal if the precondition required and paypal should be default
    And click on Payment Methods
    And user clicked on paypal in saved payment methods
    And user click on delete card icon
    And verify user got the alert Delete Payment Method
    And the user click on Cancel button
    Then user click on delete card icon
    And user click on delete button
    And verify Payment Method Deleted alert displayed
    Then click on OK



    Examples:
      | mobileNumber |
      | 5550003043   |

  @DIGIX-T2825 @MMgotfailed @PaypalPayment @12febfail
  Scenario Outline: DIGIX-T2825_Verify user able to delete default PayPal payment method, when no other payments on file
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add paypal if the precondition required and paypal should be default
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    Then user click on the default card arrow
    Then verify user should be able to see PayPal Details screen
    And user click on delete card icon
    Then verify user got the alert Delete Payment Method
    Then the user click on Cancel button
    Then verify user should be able to see PayPal Details screen
    Then user click on delete card icon
    Then user click on delete button
    And the user validates "Payment Methods" text is present on the screen


    Examples:
      |mobileNumber|
      | 5550006499 |

  @DIGIX-T2826 @MMgotfailed @PaypalPayment @12febfail
  Scenario Outline: DIGIX-T2826_Verify user able to delete non default PayPal payment method
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add paypal if the precondition required and paypal should be non-default
    And click on Payment Methods
    Then user click on the non-default card arrow
    Then verify user should be able to see PayPal Details screen
    And verify default payment method toggle is off
    And user click on delete card icon
    Then verify user got the alert Delete Payment Method
    Then the user click on Cancel button
    Then verify user should be able to see PayPal Details screen
    Then user click on delete card icon
    Then user click on delete button
    And the user validates "Payment Methods" text is present on the screen

    Examples:
      |mobileNumber|
      | 5550003110 |



  @DIGIX-T2827 @PaypalPayment
  Scenario Outline: DIGIX-T2827_Verify PayPal user email format in global payment methods screen.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    Then verify paypal user email format
    And user clicked on paypal in saved payment methods
    Then verify user should be able to see PayPal Details screen
    Then verify paypal user email format after clicking paypal payment

    Examples:
      |mobileNumber|
      | 5550003111 |


  @DIGIX-T2824 @PaypalPayment
  Scenario Outline: DIGIX-T2824_Verify 'Paypal accounts Limit Reached' alert, when user tries to add more than 2 PayPal account in Payment Methods screen.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user clicks on Paypal from Payment Method Screen
    And user verifies Paypal accounts Limit Reached alert
    And user taps on Got It button
    And the user validates "Payment Methods" text is present on the screen


    Examples:
      |mobileNumber|
      | 5550003147 |

  @DIGIX-T2830 @MMgotfailed @PaypalPayment
  Scenario Outline: DIGIX-T2830_Verify user able to select PayPal as default payment method in Payment Methods screen, when other payments available on file.

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    And user make the visa card default if the precondition required
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user clicked on paypal in saved payment methods
    And user click on the default toggle button
    And the user click back button
    And the user validates "Payment Methods" text is present on the screen
    And the user click on back button
    And click on Payment Methods
    And PayPal payment is added to the profile as default


    Examples:
      | mobileNumber |
      | 5550003041   |

  @DIGIX-T2831 @MMgotfailed @PaypalPayment
  Scenario Outline: DIGIX-T2831_Verify user able to turn off default toggle for PayPal and choose another payment as default from bottom sheet.

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    And user add paypal if the precondition required and paypal should be default
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And the user click on back button
    And click on Payment Methods
    And user clicked on paypal in saved payment methods
    And user click on the default toggle button
    And the user waits for "5" seconds
    And select any other payment
    And click on Apply button
    And the user click on back button
    And verify the default payment method for "Credit or Debit Card"


    Examples:
      | mobileNumber |
      | 5550003042   |

  @DIGIX-T2833 @PaypalPayment @12febfail
  Scenario Outline: DIGIX-T2833_Verify user able to delete default PayPal payment method and choose any other payment from bottom sheet as default.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    And user add paypal if the precondition required and paypal should be default
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user clicked on paypal in saved payment methods
    And user click on delete card icon
    And the user click on Cancel
    And user click on delete card icon
    And user click on delete button
    And user click on change button
    And select any other payment from above
    And click on Apply button


    Examples:
      | mobileNumber   |
      | 5550003044     |


  @DIGIX-T2836 @MMgotfailed @PaypalPayment
  Scenario Outline: DIGIX-T2836_Verify user able to add duplicate PayPal payment method in Payment Method screen..

    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "11464"
    And the user waits for "2" seconds
    And the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user clicks on Paypal from Payment Method Screen
    And the user waits for "4" seconds
    And user login with paypal credentials into Paypal app "<email>" "<password>"
    And the user waits for "2" seconds
    And user verify text "Duplicate payment method" is displayed
    And user taps on Got It button


    Examples:
      | mobileNumber |  email                                 | password  |
      | 5550003246   |  sb-wnqix7338711@personal.example.com  | Test@1234 |


