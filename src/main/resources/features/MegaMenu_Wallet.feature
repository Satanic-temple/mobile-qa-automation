@OctoberDevelopment @Megamenu_Wallet

# Total test cases in wallet - 40
# 28 - Applicable to both Android and IOS of 7E/7N
# 7 - 7E of Android and IOS
# 5- 7E IOS

Feature: Mega Menu_Wallet

#   Precondition: Wallet must be there with toggle OFF
  @DIGIX-T2965 @RerunWalletDec29 @RerunWalletDec30
  Scenario Outline: DIGIX-T2965_Verify user able to make wallet as default payment
    Given the user logs in with "<mobileNumber>"
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And user set Wallet as default pay in Manage Wallet details page
#    Then verify green toast message "Default payment updated"
    And user click on back button in manage wallet screen
    And click on Payment Methods
    And verify the default payment method for "Wallet"

#     Changing the flag again inorder to execute the test case each time
    And user click on the non-default card arrow
    And user click on the default toggle button
    And the user click on back button

    Examples:
      | mobileNumber |
      | 5550001699   |

#    Precondition- Credit/Debit card should have been set as 'Default'
  @DIGIX-T2970
  Scenario Outline: DIGIX-T2970_Verify user able to turn off default toggle for Wallet and choose another payment as default from bottom sheet
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And click on Payment Methods
    And user click on the default card arrow
    And verify user is on edit card details screen and default payment method toggle is on
    And user click on the default toggle button
    And select any other payment wallet
    Then click on Apply button
    Then the user waits for '5' seconds
#    Then verify green toast message "Default payment updated"
    And the user click on back button
    And user verifies default is showing on "7-Eleven Wallet"
    And user click on the non-default card arrow
    And user click on the default toggle button
    And the user click on back button

    Examples:
      | mobileNumber |
      | 5550001656   |


  @DIGIX-T2954
  Scenario Outline: DIGIX-T2954_Verify the tool tip messages on Auto Reload screen for Minimum Balance and Reload Amount
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And user is navigated to Manage Wallet details
    And user click on the arrow next to auto-reload
    Then verify tool tip messages for minimum balance and reload amount

    Examples:
      | mobileNumber |
      | 5550001657   |


  @DIGIX-T2872 @RerunWalletDec29
  Scenario Outline: DIGIX-T2872_Verify user able to set up Wallet with credit/debit cards added from payment widget bottom sheet
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    Then the user clicks on User profile
    And user clicked Manage Wallet
    Then click on cross on screen of 7 eleven wallet
    Then user click on load with payment method
    Then user select the add payment method
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<cardZipCode>" "<cardHolderName>"
    And user load amount "$35" to the wallet and verify green toast message ""
    And verify auto-reload is off
    And user click on back button in manage wallet screen
    And click on Payment Methods
    Then verify 7-Eleven Wallet is displayed

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode | cardNumber       | expiryDate | cvc | cardZipCode | cardHolderName |
      | 5550006475   | 5550006475@tcstestmail.com | Stefan    | White    | US      | 61424   | 4242424242424242 | 03/30      | 123 | 39216       | Stefan         |


  @DIGIX-T2885 @RerunWalletDec29
  Scenario Outline: DIGIX-T2885_Verify the display of '$35 loaded to Wallet and you earned 3000 Points!' message on green toast upon doing first $35 Wallet load
    Given The app is launched
    When the user taps on SignInOrRegister
    And the user deletes the existing account for "<mobileNumber>"
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"

#    Then the user logs in the app using "<mobileNumber>"

    Then verify user is on the home page
    Then the user clicks on User profile
    And user clicked Manage Wallet
    Then click on cross on screen of 7 eleven wallet
    Then user click on load with payment method
    Then user select the add payment method
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<cardZipCode>" "<cardHolderName>"
    And user load amount "$35" to the wallet and verify green toast message "$35 loaded to Wallet and you earned 3000"

    Examples:
      | mobileNumber | email             | firstName | lastName   |country| zipCode | cardNumber      | expiryDate | cvc | cardZipCode | cardHolderName |
      | 5550004816  | 5550004816@tcstestmail.com | Maureen   | Altenwerth | US    | 61424   |4242424242424242 | 03/30      | 123 | 39216       | Maureen         |


  @DIGIX-T2969
  Scenario Outline: DIGIX-T2969_Verify user able to see Learn more bottom sheet when click on 'Learn more' hyperlink
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And user clicked Manage Wallet
    Then validate learn more hyperlink in manage wallet

    Examples:
      | mobileNumber |
      | 5550001670   |

# Android - Defect DIGIX-1402 - not able to click the link through automation
  @DIGIX-T2957 @RerunWalletDec23
  Scenario Outline: DIGIX-T2957_Verify that the Auto Reload Terms & Conditions hyperlink is working on Auto reload page
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And user clicked Manage Wallet
    And user click on the arrow next to auto-reload
    Then validate 7-eleven wallet terms & conditions hyperlink in auto reload page

    Examples:
      | mobileNumber |
      | 5550001863   |


  @DIGIX-T2963
  Scenario Outline: DIGIX-T2963_Verify the banner and Wallet state in global payments screen when user Wallet is disabled
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And verify wallet is disabled in profile
    And click on Payment Methods
    Then verify wallet is disabled banner
    And verify 7-eleven wallet payment state is grayed out

    Examples:
      | mobileNumber |
      | 5550001682   |

  @DIGIX-T2960
  Scenario Outline: DIGIX-T2960_Verify In-line error messaging in Manage Wallet / Auto Reload screen for Card about to expire
#    Updating card expiry date to get the error message all times
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    And user click on the default card arrow
    And user modify expiry of card to current month & year
    And verify modified expiry is displayed below the payment method
    And the user click on back button
    And the user waits for "3" seconds
    And user clicked Manage Wallet
    And verify auto-reload is On
    Then verify in-line error message for card about to expire
    And user click on the arrow next to auto-reload
    Then verify in-line error message for card about to expire

    Examples:
      | mobileNumber |
      | 5550001865   |

  @DIGIX-T2959
  Scenario Outline: DIGIX-T2959_Verify Auto Reload state in Manage Wallet screen, when Auto Reload happened with expired card
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And user clicked Manage Wallet
    And verify auto-reload is On Hold
    Then verify in-line error message for expired card
    And user click on the arrow next to auto-reload
    Then verify in-line error message for expired card

    Examples:
      | mobileNumber |
      | 6102442759   |


# Saranyaa
  @DIGIX-T2955 @RerunWalletDec29 @RerunWalletDec30
  Scenario Outline: DIGIX-T2955_Verify user able to update Auto Reload settings.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    And user clicked Manage Wallet
    Then user click on 7Eleven wallet and close the pop up
    And user click on the arrow next to auto-reload
    Then user change the card from payment methods and validate in auto reload screen
    Then user clicks on save button from auto reload page
    And user validates the toast message as auto reload settings updated

    Examples:
      | mobileNumber |
      | 5550001660   |

  @DIGIX-T2886 @RerunWalletDec29
  Scenario Outline: DIGIX-T2886_Verify that the user is able to load the wallet with a custom amount.
#   Precondition to set up the account with active wallet
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "39216"
    Then verify user is on the home page
    Then the user clicks on User profile

#    Then click on Payment Methods
#    And user click on credit or debit card
#    Then user add credit card details from auto reload screen
#    And the user click on back button

    And user clicked Manage Wallet
    Then user click on 7Eleven wallet and close the pop up
    Then user click on load with payment method
    Then user select the add payment method
    And user click on credit or debit card
    And user add the card by entering debit card details "<cardNumber>" "<expiryDate>" "<cvc>" "<cardZipCode>" "<cardHolderName>"
    And user load amount "$35" to the wallet and verify green toast message "$35 loaded to Wallet and you earned 3000"

#    And user load the wallet and verifies toast message for "$35 loaded to Wallet and you earned 3000 points!"

    And user close the set auto reload popup
    Then verifies user is on manage wallet screen
    And user click on the arrow next to Auto Reload
    And user turn on Auto Reload toggle
    And user click on save btn on Auto Reload page
    Then user navigate to Manage Wallet screen
    Then verifies user is on manage wallet screen

#   Actual scenario starts here
    Then user click on load with payment method
    And user clicks on custom amount in load with payment method
    And verify user is on custom amount screen
    Then user validates custom amount screen
    Then user validates custom amount screen for less than $1.00
    Then user validates custom amount screen for more than $100.00
    Then user enter custom amount between $1.00 and $100.00 as "$35.05"
    And user load the wallet and verifies toast message for "$35.05"
    And user close the set auto reload popup
    Then verifies user is on manage wallet screen

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | zipCode | cardNumber       | expiryDate | cvc | cardZipCode | cardHolderName |
      | 5550004817   | 5550004817@tcstestmail.com | Adriene   | Kerluke  | US      | 75035   | 4242424242424242 | 03/30      | 145 | 75035       | Test User      |


  @DIGIX-T2878 @RerunWalletDec29
  Scenario Outline: DIGIX-T2878_Verify new/existing user able to see Auto Reload bottom sheet only for first three times on successful wallet load.
#    Precondition to set up the account with active wallet
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    Then user select the delivery address "39216"
    Then user adds the delivery address if prompted for "39216"
    And verify user is on the home page
    Then the user clicks on User profile
    Then click on Payment Methods
    And user click on credit or debit card
    Then user add credit card details from auto reload screen
    And the user click on back button
    And user clicked Manage Wallet
    Then user click on 7Eleven wallet and close the pop up
    Then user click on load with payment method
    And user load the wallet and verifies toast message for "$35 loaded to Wallet and you earned 3000 points!"
    And user close the set auto reload popup
    Then verifies user is on manage wallet screen
    Then the user click back button
    And user logs out from profile screen

#   Actual scenario starts here
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    And user clicked Manage Wallet
    And verify auto-reload is off
    Then user click on load with payment method
    And user verify load wallet default amount is set as "$10.00"
    And user load the wallet and verifies toast message for "$10 loaded to Wallet"
    Then user validates the display to set up Auto Reload
    And user close the set auto reload popup
    Then verifies user is on manage wallet screen
    Then user click on load with payment method
    And user verify load wallet default amount is set as "$10.00"
#    And user load the wallet and verifies toast message for "$35 loaded to Wallet and you earned 3 points!"
    And user load the wallet and verifies toast message for "$10 loaded to Wallet"
    Then user validates the display to set up Auto Reload
    And user close the set auto reload popup
    Then verifies user is on manage wallet screen
    Then user click on load with payment method
    And user verify load wallet default amount is set as "$10.00"
    And user load the wallet and verifies toast message for "$10 loaded to Wallet"
    Then user validates the display to set up Auto Reload
    And user close the set auto reload popup
    Then verifies user is on manage wallet screen
    Then user click on load with payment method
    And user verify load wallet default amount is set as "$10.00"
#    And user load the wallet and verifies toast message for "$10 loaded to Wallet and you earned 3 points!"
    And user load the wallet and verifies toast message for "$10 loaded to Wallet"
    And user verifies the set auto reload popup is not displayed

    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode |
      | 5550004819   | 5550004819@tcstestmail.com | Adriene   | Kerluke  | US      | 75035   |

#     Precondition - Card should have been added under Payment Method in 'Payment Methods' screen to proceed with deleting it
  @DIGIX-T2950 @RerunWalletDec29
  Scenario Outline: DIGIX-T2950_Verify user able to set up AutoReload, when no payments on file.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    Then click on Payment Methods
    Then user click on card added in payment methods
    Then user click on delete card icon
    And user click on delete button
    Then user click on not now button to add card in payment method to link with auto reload
    And the user click on back button
    And user clicked Manage Wallet
    Then user click on 7Eleven wallet and close the pop up
    And user click on the arrow next to auto-reload
    And user turn on auto-reload toggle
    And user validate auto reload screen without payments on file
    Then user click on add button to add payment from auto reload screen

    And select credit or debit card option from payment methods bottom sheet In Auto Reload Screen

    Then user add credit card details from auto reload screen
    And user click on save btn on Auto Reload page
#    And user verify toast for auto load setting on
    Then verify green toast message "Auto Reload On"
    Then verifies user is on manage wallet screen

    Examples:
      | mobileNumber |
      | 5550001666   |

  @DIGIX-T2961
  Scenario Outline: DIGIX-T2961_Verify the 'Unsaved Changes' alert workflow when turning on/off or updating Auto Reload settings.
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then the user clicks on User profile
    And user clicked Manage Wallet
#    Then user click on 7Eleven wallet and close the pop up
    And user click on the arrow next to auto-reload
    Then user change the card from payment methods and validate in auto reload screen
#    And the user click on back button
    Then user validates unsaved changes tab
    Then user clicks on discard button
    Then verifies user is on manage wallet screen
    And user click on the arrow next to auto-reload
    Then user change the card from payment methods and validate in auto reload screen
#    And the user click on back button
    Then user validates unsaved changes tab
    Then user clicks on save button from unsave changes popup
    And user validates the toast message as auto reload settings updated

    Examples:
      | mobileNumber |
      | 5550001672  |

#    Mayank
  @DIGIX-T2952 @RerunWalletDec29
  Scenario Outline: DIGIX-T2952_Verify in-line error messaging on Manage Wallet screen, when user has reached a maximum number of Auto Reloads
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
#    And user adds the delivery address for "39216"
    Then user adds the delivery address if prompted for "39216"

    #loading wallet for new user
    And user is navigated to user profile screen
    And user clicked Manage Wallet
    And user clicks on close button in helper sheet
    Then user click on load with payment method
    And the user waits for "5" seconds
    Then user select the add payment method
    And user add new Credit or Debit card for account
    And user selects $20 to load wallet
    And the user  add the any amount and click on load wallet
    And user close the set auto reload popup
    And user click on the arrow next to auto-reload
    And user turn on auto-reload toggle
    Then user select the minimum balance $20 from auto reload screen
    And user click on save btn on Auto Reload page
    And the user waits for "5" seconds
    And user set Wallet as default pay in Manage Wallet details page

    #placing order 1st time
    Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And user select order tab as needed
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And click on close order status

    #placing order 2nd time
    Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And user select order tab as needed
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And click on close order status

    #placing order 3rd time
    Then user add "1" products with quantity 1 to cart via API when order type is "delivery" and country is "US",store is "39216" from Excel sheet category "storeProducts_$5-10_US"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And user select order tab as needed
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user click on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And click on close order status

    #validate error message in auto-reload screen
    Then user close feedback screen
    And user is navigated to user profile screen
    And user is navigated to Manage Wallet details
    And user verify text "Wallet has reached the maximum number of Auto Reloads. Please allow 24-72 hours for Wallet to reload." is displayed


    Examples:
      | mobileNumber | firstName | lastName | country | email                | zipCode | deliveryAddress         |
      | 5550004818   | Latia     | Renner   | US      | 5550004818@tcstestmail.com | 07306   | 15300 Preston Rd Frisco |

# Rutuja

  @DIGIX-T2951
  Scenario Outline: DIGIX-T2951_Verify user able to turn on Auto Reload
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    And user click on the arrow next to Auto Reload
    And user turn on Auto Reload toggle
    And user click on save btn on Auto Reload page
    Then user navigate to Manage Wallet screen
###    it will off the toggle so next time testcase will not fail
    And user click on the arrow next to Auto Reload
    And user turn off Auto Reload toggle
    And user click on save btn on Auto Reload page

    Examples:
      | mobileNumber |
      | 5550001655   |

  @DIGIX-T2956
  Scenario Outline: DIGIX-T2956_Verify user able to turn off Auto Reload
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    And user click on the arrow next to Auto Reload
    And user turn on Auto Reload toggle
    And user click on save btn on Auto Reload page
###   user able to turn off Auto Reload
    And user click on the arrow next to Auto Reload
    And user turn off Auto Reload toggle
    And user click on save btn on Auto Reload page
    Then user navigate to Manage Wallet screen


    Examples:
      | mobileNumber |
      | 5550001658   |


  @DIGIX-T2881 @RerunWalletDec29 @RerunWalletDec30
  Scenario Outline: DIGIX-T2881_Verify alert while loading Wallet with Gift Card has $0 Balance.
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And user validate the popup with No funds were added

    Examples:
      | mobileNumber | GiftCardNumber   |
      | 5550001661   | 7777331395103943 |


  @DIGIX-T2880 @RerunWalletDec29 @RerunWalletDec30
  Scenario Outline: DIGIX-T2880_Verify alert while loading Wallet with inactive Gift Card.
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And user validate the popup with with inactive Gift Card



    Examples:
      | mobileNumber | GiftCardNumber   |
      | 5550001668   | 7777331395103941 |

  @DIGIX-T2972
  Scenario Outline: DIGIX-T2972_Verify bullet points in manage wallet screen
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user Verify bullet points in manage wallet screen


    Examples:
      | mobileNumber |
      | 5550001671   |


  @DIGIX-T2875 @RerunWalletDec30
  Scenario Outline: DIGIX-T2875_Verify user able to load wallet with Gift Card manually
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button

    And user close the set auto reload popup

    And Verify user navigated to manage wallet screen

    Examples:
      | mobileNumber | GiftCardNumber   |
      | 5550001673   | 7777331395070276 |


  @DIGIX-T2958
  Scenario Outline: DIGIX-T2958_Verify Auto Reload state in Manage Wallet screen, when Auto Reload happened with declined card.
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user verify the wallet screen auto reload status should be hold and verify the in-line error message
    And user click on the arrow next to Auto Reload
    Then user verify the auto reload screen with in-line error message

    Examples:
      | mobileNumber |
      | 5550001674   |


#  Barcode Test Case applicable for 7Eleven IOS And Android only
  @DIGIX-T3093 @Megamenu_Wallet7Eleven
  Scenario Outline: DIGIX-T3093_7E_Verify Barcode Screen when Auto Reload is on.
#    Given the user logs in the app
    Given the user logs in with "<mobileNumber>"
    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the barcode screen when Auto Reload is on
    And user click on wallet
    Then Validated user is on manage wallet screen

    Examples:
      | mobileNumber |
      | 5550004821   |


#  Barcode Test Case applicable for 7Eleven IOS And Android only
  @DIGIX-T3090 @Megamenu_Wallet7Eleven
  Scenario Outline: DIGIX-T3090_Verify Barcode Screen when Wallet is inactive
    Given the user logs in with "<mobileNumber>"
    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the Barcode Screen when Wallet is inactive
    And user click on wallet
    And user clicks on close button in helper sheet
    Then Validated user is on manage wallet screen

    Examples:
      | mobileNumber |
      | 5550001861   |

    #  Barcode Test Case applicable for 7Eleven IOS And Android only
  @DIGIX-T3099 @Megamenu_Wallet7Eleven
  Scenario Outline: DIGIX-T3099_Verify Barcode screen when auto reload status is On Hold
    Given the user logs in with "<mobileNumber>"
    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the Barcode Screen when Wallet is on hold

    Examples:
      | mobileNumber |
      | 5550001674   |

    #  Barcode Test Case applicable for 7Eleven IOS And Android only
  @DIGIX-T3095 @Megamenu_Wallet7Eleven
  Scenario Outline: DIGIX-T3095_Verify Barcode screen when wallet is disabled.
    Given the user logs in with "<mobileNumber>"
    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the Barcode Screen when wallet is disabled

    Examples:
      | mobileNumber |
      | 5550001862   |



#  Below Barcode Test Case applicable for 7Eleven IOS only
  @DIGIX-T3097 @Megamenu_Wallet7ElevenIOS @RerunWalletDec29
  Scenario Outline: DIGIX-T3097_ Verify user able to see learn more bottom sheet in the barcode screen
#    Given the user logs in with "<mobileNumber>"
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page

    Then the user clicks on User profile
    And the user click on Present Location Test link
    Then user enter Cash Back StoreId"<CashbackStoreId>", "<latDetails>", "<lonDetails>"

    And the user click on Sign Out button
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And verify user is on the home page
#    And the user click on back button on profile page
#    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the Cashback component under Scan & Pay tab
    And user clicks on i button on cashback banner and validate the info

    Examples:
      | mobileNumber | CashbackStoreId | latDetails | lonDetails |
      | 5550003153   | 35334           | 47.322208  | -122.177162 |

#  Below Barcode Test Case applicable for 7Eleven IOS only
  @DIGIX-T3098 @Megamenu_Wallet7ElevenIOS
  Scenario Outline: DIGIX-T3098_ verify cashback component should not display in the barcode screen when cashback balance is $0.0
    Given the user logs in with "<mobileNumber>"
    And user click on Show Barcode
    Then user validate the barcode screen when cashback balance is zero

    Examples:
      | mobileNumber |
      | 5550003155   |


  @DIGIX-T2877 @Rerun2877 @RerunWalletDec30
  Scenario Outline: DIGIX-T2877_Verify user able to set up Wallet with Gift Card.
    Given the user logs in the app
    Then the user clicks on User profile
    And  user is navigated to Manage Wallet details
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button

    And user close the set auto reload popup

    And Verify user navigated to manage wallet screen
    Then user click on back button on manage wallet screen

    And click on Payment Methods
    And the user validates "Payment Methods" text is present on the screen
    Then user verify the Seven Eleven Wallet payment added as default

    Examples:
      | GiftCardNumber   |
      | 7777219015026585 |

#    Gopal
  @DIGIX-T2964
  Scenario Outline: DIGIX-T2964_Verify new user able to see Wallet Onboarding helper sheet only for first three times in Manage Wallet screen.
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And user taps on manage wallet
    Then user verify the helper sheet
    And user clicks on close button in helper sheet
    And user click on back button on manage wallet screen
    When user taps on manage wallet
    Then user verify the helper sheet
    And user clicks on close button in helper sheet
    And user click on back button on manage wallet screen
    When user taps on manage wallet
    Then user verify the helper sheet
    And user clicks on close button in helper sheet
    And user click on back button on manage wallet screen
    When user taps on manage wallet
    Then user verify the helper sheet after three times
    And user click on back button on manage wallet screen


    Examples:
      | mobileNumber |
      | 5550001663   |


  @DIGIX-T2882 @RerunWalletDec29
  Scenario Outline: DIGIX-T2882_Verify Gift Card Limit Reached alert, while loading Wallet with Gift Card.
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping
    Then user adds the delivery address if prompted for "38720"
#    And user adds different delivery address for "38720"
#    Then the user taps on User profile
    And user is navigated to user profile screen
    And user taps on manage wallet
    And user clicks on close button in helper sheet
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And user taps on Got It button
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And user taps on Got It button
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And user taps on Got It button
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And user taps on Got It button
    Then user click on Redeem 7Eleven Gift Card
    Then user enter Gift Card Number"<GiftCardNumber>"
    Then user click on Apply button
    And user verify the Gift Card Limit Reached popup
    And user taps on Got It button


    Examples:
      | mobileNumber | email             | firstName | lastName | country | zipCode ||GiftCardNumber|
      | 5550004815   | 5550004815@tcstestmail.com | Adriene     | Kerluke  | US        | 33619    || 7777331395103941|


  @DIGIX-T2953 @RerunWalletDec29 @RerunWalletDec30
  Scenario Outline: DIGIX-T2953_Verify in-line error messaging on Auto Reload Screen when reload amount is lesser than the minimum balance.
    Given the user logs in with "<mobileNumber>"
    Then the user clicks on User profile
    And user taps on manage wallet
    And user click on the arrow next to Auto Reload
    Then verify the user is on Auto Reload screen
    And user turn on Auto Reload toggle
    Then user select the minimum balance from auto reload screen
    And user verify the error message under the Reload Amount

    Examples:
      | mobileNumber |
      | 5550001676   |

#  Barcode Test Case applicable for 7Eleven IOS And Android only
  @DIGIX-T3091 @Megamenu_Wallet7Eleven
  Scenario Outline: DIGIX-T3091_Verify Barcode Screen for wallet balance more than 10$ when auto reload is off.
    Given the user logs in with "<mobileNumber>"
    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the barcode screen
    And user click on wallet
    Then Validated user is on manage wallet screen


    Examples:
      | mobileNumber |
      | 5550001859   |

#  Barcode Test Case applicable for 7Eleven IOS And Android only
  @DIGIX-T3092 @Megamenu_Wallet7Eleven
  Scenario Outline: DIGIX-T3092_Verify Barcode Screen for wallet balance under 10$ when auto reload is off.
    Given the user logs in with "<mobileNumber>"
    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the barcode screen
#    Then user verify the card footer message in barcode screen
    And user click on wallet
    Then Validated user is on manage wallet screen


    Examples:
      | mobileNumber |
      | 5550003115   |

#  Barcode Test Case applicable for 7Eleven IOS And Android only
  @DIGIX-T3094 @Megamenu_Wallet7Eleven
  Scenario Outline: DIGIX-T3094_Verify Barcode screen out of wallet region.
    Given the user logs in with "<mobileNumber>"
    And the user waits for "2" seconds
    And user click on Show Barcode
    Then user validate the Barcode screen out of wallet region.

    Examples:
      | mobileNumber |
      | 5550003152   |

  #  Below Barcode Test Case applicable for 7Eleven IOS only
  @DIGIX-T3096 @Megamenu_Wallet7ElevenIOS @RerunWalletDec29
  Scenario Outline: DIGIX-T3096_User able to turn on the cashback toggle in the barcode screen
#    Given the user logs in the app
   #    Given the user logs in with "<mobileNumber>"
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page

    Then the user clicks on User profile
    And the user click on Present Location Test link
    Then user enter Cash Back StoreId"<CashbackStoreId>", "<latDetails>", "<lonDetails>"

    And the user click on Sign Out button
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And verify user is on the home page

    And user click on Show Barcode
    Then verify the Scan and Pay button
    And verify the Scan Only tab

    Examples:
      |mobileNumber  | CashbackStoreId | latDetails | lonDetails |
      | 5550003154   | 35334           | 47.322208  | -122.177162 |


