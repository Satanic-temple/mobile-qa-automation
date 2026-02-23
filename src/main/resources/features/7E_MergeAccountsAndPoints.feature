@MergeAccountsAndPoints
Feature:  MergeAccountsAndPoints

  @DIGIX-T3404
  Scenario Outline: DIGIX-T3404_Verify Merge account flow with "Phone Number " of the Existing Account with doesn’t have email associated with it - USA Accounts
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup
    And user capture reward points
    And user is navigated to user profile screen
    And user deletes email id of account using "<mobileNumber>"
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<invalidMobileNumber>" on search by phone number screen
    Then user verify continue button is not displayed
    Then the user click back button
    Then user select search by phone number from merge accounts and points
    And user enter "<changeExistingMobileNumber>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidMobileNumber | zipCode | rewardPoints |
      | 5550004530   | 5550004530@tcstestmail.com | Renata    | Metz     | US      | 5550004532                 | 5550004532@tcstestmail.com | 0001234567          | 75035   | 1600 points  |

  @DIGIX-T3446
  Scenario Outline: DIGIX-T3446_Verify Merge account flow with "Phone Number " of the Existing Account with doesn’t have email associated with it - CA Accounts
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup
    And user capture reward points
    And user is navigated to user profile screen
    And user deletes email id of account using "<mobileNumber>"
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<invalidMobileNumber>" on search by phone number screen
    Then user verify continue button is not displayed
    Then the user click back button
    Then user select search by phone number from merge accounts and points
    And user enter "<changeExistingMobileNumber>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen

    Then user clicked on may be later
    And verify user is on Mega menu screen
    And the user waits for "2" seconds
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidMobileNumber | zipCode | rewardPoints |
      | 5550004533   | 5550004533@tcstestmail.com | Renata    | Metz     | Canada  | 5550004534                 | 5550004534@tcstestmail.com | 0001234567          | V1B2V9  | 2000 points  |

  @DIGIX-T3402
  Scenario Outline: DIGIX-T3402_Verify Merge account flow with "Email " of the Existing Account - USA Accounts
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup
    And user capture reward points
    And user is navigated to user profile screen
    And user deletes email id of account using "<mobileNumber>"
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<invalidEmailId>" on search by email screen
    Then user verify continue button is not displayed
    Then the user click back button
    Then user select search by email from merge accounts and points
    And user enter "<email1>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen

    Then user clicked on may be later
    And verify user is on Mega menu screen
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidEmailId            | rewardPoints | zipCode |
      | 5550004535   | 5550004535@tcstestmail.com | Renata    | Metz     | US      | 5550004536                 | 5550004536@tcstestmail.com | 6346557523.mailinator@com | 1600 points  | 75035   |

  @DIGIX-T3438
  Scenario Outline: DIGIX-T3438_Verify Merge account flow with "Email " of the Existing Account - CANADA Accounts
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup
    And user capture reward points
    And user is navigated to user profile screen
    And user deletes email id of account using "<mobileNumber>"
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<invalidEmailId>" on search by email screen
    Then user verify continue button is not displayed
    Then the user click back button
    Then user select search by email from merge accounts and points
    And user enter "<email1>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And the user waits for "2" seconds
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | invalidEmailId            | rewardPoints | zipCode |
      | 5550004537   | 5550004537@tcstestmail.com | Renata    | Metz     | Canada  | 5550004538                 | 5550004538@tcstestmail.com | 6346557523.mailinator@com | 2000 points  | V1B2V9  |

  @DIGIX-T3445
  Scenario Outline: DIGIX-T3445_Verify Merge account flow with "Phone Number " of the Existing Account with has email associated with it - CA Accounts
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup
    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by phone number from merge accounts and points
    And user enter "<changeExistingMobileNumber>" on search by phone number screen
    And the user clicks on continue button
    And user verify didn't get a code option is present on the screen

    And the user enters incorrect OTP "123456" and click on verify
    Then user clicks on send new code option on merge account
    Then user click on try email again or email new code button

    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And the user waits for "2" seconds
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | zipCode | rewardPoints |
      | 5550004539   | 5550004539@tcstestmail.com | Renata    | Metz     | Canada  | 5550004565                 | 5550004565@tcstestmail.com | V1B2V9  | 2000 points  |

  @DIGIX-T3562
  Scenario Outline: DIGIX-T3562_Verify Merge account flow with "Phone Number " of the Existing Account with has email associated with it and Options as "May be later" flow- CA Accounts
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    And the user deletes the existing account for "<changeExistingMobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<changeExistingMobileNumber>", "<email1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen
    And the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup
    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on account details
    Then user "<changeExistingMobileNumber>" in user profile under account section
    And user enters "<mobileNumber>" OTP in update existing mobile number OTP field
    Then user verifies the popup saying the number is already in use for speedway
    And user clicks on merge accounts
    Then user select search by phone number from merge accounts and points
    And user enter "<changeExistingMobileNumber>" on search by phone number screen
    And the user clicks on continue button
    And user verify didn't get a code option is present on the screen

    And the user enters incorrect OTP "123456" and click on verify
    Then user clicks on send new code option on merge account
    Then user click on try email again or email new code button

    Then user enters mobile otp for merge accounts using "<mobileNumber>"
    And user verify accounts merged screen

    Then user clicked on may be later
    Then user redirect to account details page or mega menu screen
    And the user waits for "2" seconds
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    Examples:
      | mobileNumber | email                      | firstName | lastName | country | changeExistingMobileNumber | email1                     | zipCode | rewardPoints |
      | 5550004566   | 5550004566@tcstestmail.com | Renata    | Metz     | Canada  | 5550004567                 | 5550004567@tcstestmail.com | V1B2V9  | 2000 points  |

    #Rutuja

  @DIGIX-T3401
  Scenario: DIGIX-T3401_Verify "Merge Accounts & points " Page - USA
    Given the user logs in the app
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then the user click back button
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen

  @DIGIX-T3437
  Scenario: DIGIX-T3437_Verify "Merge Accounts & points " Page
    Given the user logs in the app
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then the user click back button
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user click on Search by Email
    Then Verify Search by Email Screen
    Then the user click back button
    And user click on Search by Phone
    Then Verify Search by Phone Screen

  @DIGIX-T3497
  Scenario Outline: DIGIX-T3497_Verify Merge account flow with "Phone number " of the Existing Account which has Wallet - USA
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then the user handles popup
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user click on Search by Phone
    And user enter "<invalidMobileNumber>" on search by phone number screen For 7Eleven
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Phone
    And user enter "<changeExistingMobileNumber>" on search by phone number screen For 7Eleven
    And the user clicks on continue button
    Then user verifies another account found popup
    Then user clicks on contact support button
    Then user click on contact support phone number

    Examples:
      | changeExistingMobileNumber | invalidMobileNumber | mobileNumber |
      | 5550004116                 | 458904              | 5550004115   |


  @DIGIX-T3498
  Scenario Outline: DIGIX-T3498_Verify Merge account flow with "Phone number " of the Existing Account which has Wallet -CA
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then the user handles popup
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user click on Search by Phone
    And user enter "<invalidMobileNumber>" on search by phone number screen For 7Eleven
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Phone
    And user enter "<changeExistingMobileNumber>" on search by phone number screen For 7Eleven
    And the user clicks on continue button
    Then user verifies another account found popup
    Then user clicks on contact support button
    Then user click on contact support phone number

    Examples:
      | changeExistingMobileNumber | invalidMobileNumber | mobileNumber |
      | 5550004118                 | 458904              | 5550004117   |

  @DIGIX-T3499
  Scenario Outline: DIGIX-T3499_Verify Merge account flow with "Phone Number " flow using non Existing Account - USA
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then the user handles popup
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user click on Search by Phone
    And user enter "<invalidMobileNumber>" on search by phone number screen For 7Eleven
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Phone
    And user enter "<changeExistingMobileNumber>" on search by phone number screen For 7Eleven
    And the user clicks on continue button
    Then user verifies no account found popup
    Then click on Try different number
    And the user clicks on continue button
    Then user verifies no account found popup
    And user clicks on do it later button
    Then verify user is on Mega menu screen

    Examples:
      | mobileNumber | changeExistingMobileNumber | invalidMobileNumber |
      | 5550004113   | 5550004119                 | 458905              |

  @DIGIX-T3500
  Scenario Outline: DIGIX-T3500_Verify Merge account flow with "Phone Number " flow using non Existing Account - CA
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then the user handles popup
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user click on Search by Phone
    And user enter "<invalidMobileNumber>" on search by phone number screen For 7Eleven
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Phone
    And user enter "<changeExistingMobileNumber>" on search by phone number screen For 7Eleven
    And the user clicks on continue button
    Then user verifies no account found popup
    Then click on Try different number
    And the user clicks on continue button
    Then user verifies no account found popup
    And user clicks on do it later button
    Then verify user is on Mega menu screen

    Examples:
      | mobileNumber | changeExistingMobileNumber | invalidMobileNumber |
      | 5550004120   | 5550004121                 | 4589089             |


  @DIGIX-T3501
  Scenario Outline: DIGIX-T3501_Verify Merge account flow with "Phone Number " flow where we reach the limit of lookup attempts.- USA
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    And user is on the home page validation
    And the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And the user click on back button
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user validates subtitle of the page after clicking on merge accounts
    And user validates 2 options are there in the merge accounts page
    And user click on Search by Phone
    Then Verify Search by Phone Screen
    And user enter "<invalidMobileNumber>" on search by phone number screen
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Phone
    And user enter "<changeExistingMobileNumber>" ten times on search by phone number screen
    Then user validate limit exceeded popup for merge account for lookup attempts
    And user taps on Got It button
    Then verify user is on Mega menu screen

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | invalidMobileNumber | changeExistingMobileNumber |
      | 5550004569   | 5550004569@tcstestmail.com | Adriene   | Lind     | 75035   | US      | 0001234567          | 8457612863                 |

  @DIGIX-T3502
  Scenario Outline: DIGIX-T3502_Verify Merge account flow with "Phone Number " flow where we reach the limit of lookup attempts.- CA
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    And user is on the home page validation
    And the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And the user click on back button
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user validates subtitle of the page after clicking on merge accounts
    And user validates 2 options are there in the merge accounts page
    And user click on Search by Phone
    Then Verify Search by Phone Screen
    And user enter "<invalidMobileNumber>" on search by phone number screen
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Phone
    And user enter "<changeExistingMobileNumber>" ten times on search by phone number screen
    Then user validate limit exceeded popup for merge account for lookup attempts
    And user taps on Got It button
    Then verify user is on Mega menu screen

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | invalidMobileNumber | changeExistingMobileNumber |
      | 5550004571   | 5550004571@tcstestmail.com | Adriene   | Lind     | V1B2V9  | Canada  | 0001234567          | 8457612863                 |

  @DIGIX-T3495
  Scenario Outline: DIGIX-T3495_Verify Merge account flow with "Email " flow were we reach the limit of lookup attempts - US
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    And user is on the home page validation
    And the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And the user click on back button
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user validates subtitle of the page after clicking on merge accounts
    And user validates 2 options are there in the merge accounts page
    And user click on Search by Email
    Then Verify Search by Email Screen
    And user enter "<invalidEmailId>" on search by email screen
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Email
    And user enter "<changeExistingEmail>" ten times on search by email screen
    Then user validate limit exceeded popup for merge account for lookup attempts
    And user taps on Got It button
    Then verify user is on Mega menu screen

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | invalidEmailId           | changeExistingEmail |
      | 5550004572   | 5550004572@tcstestmail.com | Adriene   | Lind     | 75035   | US      | 6346557523.mailinatorcom | 763746@test.com     |

  @DIGIX-T3496
  Scenario Outline: DIGIX-T3496_Verify Merge account flow with "Email " flow were we reach the limit of lookup attempts - CANADA
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    And user is on the home page validation
    And the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And the user click on back button
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user validates subtitle of the page after clicking on merge accounts
    And user validates 2 options are there in the merge accounts page
    And user click on Search by Email
    Then Verify Search by Email Screen
    And user enter "<invalidEmailId>" on search by email screen
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Email
    And user enter "<changeExistingEmail>" ten times on search by email screen
    Then user validate limit exceeded popup for merge account for lookup attempts
    And user taps on Got It button
    Then verify user is on Mega menu screen

    Examples:
      | mobileNumber | email                      | firstName | lastName | zipCode | country | invalidEmailId           | changeExistingEmail |
      | 5550004573   | 5550004573@tcstestmail.com | Adriene   | Lind     | V1B2V9  | Canada  | 6346557523.mailinatorcom | 763746@test.com     |

  @DIGIX-T3439
  Scenario Outline: DIGIX-T3439_Verify Merge account flow with "Email " of the Existing Account which has Wallet - US
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then the user handles popup
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user click on Search by Email
    And user enters invalid email "<invalidEmailId>"
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Email
    And user enters valid email "<valid_email>"
#    And the user clicks on continue button
    Then user verifies another account found popup for Email
    Then user clicks on contact support button
    Then user click on contact support phone number

    Examples:
      | invalidEmailId        | valid_email                | mobileNumber |
      | 555000tcstestmail.com | 5550003744@tcstestmail.com | 5550003745   |

  @DIGIX-T3440
  Scenario Outline: DIGIX-T3440_Verify Merge account flow with "Email " of the Existing Account which has Wallet - CA
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then the user handles popup
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And user click on Search by Email
    And user enters invalid email "<invalidEmailId>"
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Email
    And user enters valid email "<valid_email>"
#    And the user clicks on continue button
    Then user verifies another account found popup for Email
    Then user clicks on contact support button
    Then user click on contact support phone number

    Examples:
      | invalidEmailId             | valid_email               | mobileNumber |
      | 5550003394tcstestmail.com  | 5550003394@tcstestmail.com| 5550003395    |

#    harsh

  @DIGIX-T3403
  Scenario Outline: DIGIX-T3403_Verify Merge account flow with "Email " flow using non Existing Account - USA
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And the user click back button
    And user clicks on merge accounts and points
    And user click on Search by Email
    And user enters invalid email "<invalidEmailId>"
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Email
    And user enters valid email "<valid_email>"
    And user click on try different email button
    And the user clicks on continue button
    And user clicks on do it later button

    Examples:
      | mobileNumber | firstName | lastName | country | zipCode | invalidEmailId            | valid_email          | email                |
      | 5550004574   | test      | smith    | US      | 75035   | 6346557523!mailinator@com | alex@tcstestmail.com | 5550004574@gmail.com |


  @DIGIX-T3494
  Scenario Outline: DIGIX-T3494_Verify Merge account flow with "Email " flow using non Existing Account - CA
    Given The app is launched
    And the user deletes the existing account for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user register the new user "<mobileNumber>", "<email>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user taps on dont locate me and No thanks start shopping for homescreen
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then validate the merge accounts and Points screen
    And the user click back button
    And user clicks on merge accounts and points
    And user click on Search by Email
    And user enters invalid email "<invalidEmailId>"
    Then user verify continue button is not displayed
    Then the user click back button
    And user click on Search by Email
    And user enters valid email "<valid_email>"
    And user click on try different email button
    And the user clicks on continue button
    And user clicks on do it later button

    Examples:
      | mobileNumber | firstName | lastName | country | zipCode | invalidEmailId            | valid_email          | email                |
      | 5550004575   | test      | smith    | Canada  | V1B 2V9 | 6346557523!mailinator@com | alex@tcstestmail.com | 5550004575@gmail.com |


  @DIGIX-T3558
  Scenario Outline: DIGIX-T3558_Verify Merge account flow with "Phone Number " flow were we reach the limit to merge accounts - USA
    Given The app is launched
    And the user deletes the existing account for "<survivorAccount>"
    And the user deletes the existing account for "<victimAccount1>"
    And the user deletes the existing account for "<victimAccount2>"
    And the user deletes the existing account for "<victimAccount3>"

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount1>", "<victimAccountEmail1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount2>", "<victimAccountEmail2>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount3>", "<victimAccountEmail3>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    And the user taps on SignInOrRegister
    Then the user register the new user "<survivorAccount>", "<survivorAccountEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<victimAccount1>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<victimAccount2>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<victimAccount3>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<invalidMobileNumber>" on search by phone number screen
    Then user verify continue button is not displayed
    And user enter "<victimAccount4>" on search by phone number screen
    And the user clicks on continue button
    Then user validate limit exceeded popup for merge account
    And verify user is on Mega menu screen

    Examples:
      | survivorAccount | survivorAccountEmail       | firstName | lastName | country | victimAccount4 | victimAccountEmail4        | invalidMobileNumber | zipCode | victimAccount1 | victimAccount2 | victimAccount3 | victimAccountEmail1        | victimAccountEmail2        | victimAccountEmail3        |
      | 5550004576      | 5550004576@tcstestmail.com | Renata    | Metz     | US      | 5550004556     | 5550004556@tcstestmail.com | 0001234567          | 75035   | 5550004577     | 5550004578     | 5550004579     | 5550004577@tcstestmail.com | 5550004578@tcstestmail.com | 5550004579@tcstestmail.com |

  @DIGIX-T3451
  Scenario Outline: DIGIX-T3451_Verify Merge account flow with "Phone Number " flow were we reach the limit to merge accounts - CA
    Given The app is launched
    And the user deletes the existing account for "<survivorAccount>"
    And the user deletes the existing account for "<victimAccount1>"
    And the user deletes the existing account for "<victimAccount2>"
    And the user deletes the existing account for "<victimAccount3>"

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount1>", "<victimAccountEmail1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount2>", "<victimAccountEmail2>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount3>", "<victimAccountEmail3>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    And the user taps on SignInOrRegister
    Then the user register the new user "<survivorAccount>", "<survivorAccountEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<victimAccount1>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<victimAccount2>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<victimAccount3>" on search by phone number screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by phone number from merge accounts and points
    Then user verifies merge accounts enter phone number screen
    And user enter "<invalidMobileNumber>" on search by phone number screen
    Then user verify continue button is not displayed
    And user enter "<victimAccount4>" on search by phone number screen
    And the user clicks on continue button
    Then user validate limit exceeded popup for merge account
    And verify user is on Mega menu screen

    Examples:
      | survivorAccount | survivorAccountEmail       | firstName | lastName | country | victimAccount4 | victimAccountEmail4        | invalidMobileNumber | zipCode | victimAccount1 | victimAccount2 | victimAccount3 | victimAccountEmail1        | victimAccountEmail2        | victimAccountEmail3        |
      | 5550004580      | 5550004580@tcstestmail.com | Renata    | Metz     | US      | 5550003723     | 5550003723@tcstestmail.com | 0001234567          | 75035   | 5550004581     | 5550004582     | 5550004583     | 5550004581@tcstestmail.com | 5550004582@tcstestmail.com | 5550004583@tcstestmail.com |


  @DIGIX-T3408
  Scenario Outline: DIGIX-T3408_Verify Merge account flow with "Email " flow were we reach the limit to merge accounts - USA
    Given The app is launched
    And the user deletes the existing account for "<survivorAccount>"
    And the user deletes the existing account for "<victimAccount1>"
    And the user deletes the existing account for "<victimAccount2>"
    And the user deletes the existing account for "<victimAccount3>"

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount1>", "<victimAccountEmail1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount2>", "<victimAccountEmail2>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount3>", "<victimAccountEmail3>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    And the user taps on SignInOrRegister
    Then the user register the new user "<survivorAccount>", "<survivorAccountEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<victimAccountEmail1>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<victimAccountEmail2>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<victimAccountEmail3>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<invalidEmailId>" on search by email screen
    Then user verify continue button is not displayed
    And user enter "<victimAccountEmail4>" on search by email screen
    And the user clicks on continue button
    Then user validate limit exceeded popup for merge account
    And verify user is on Mega menu screen

    Examples:
      | survivorAccount | survivorAccountEmail       | firstName | lastName | country | victimAccount4 | victimAccountEmail4        | invalidEmailId            | zipCode | victimAccount1 | victimAccount2 | victimAccount3 | victimAccountEmail1        | victimAccountEmail2        | victimAccountEmail3        |
      | 5550004591      | 5550004591@tcstestmail.com | Renata    | Metz     | Canada  | 5550003728     | 5550003728@tcstestmail.com | 6346557523.mailinator@com | V1B 2V9 | 5550004592     | 5550004593     | 5550004594     | 5550004592@tcstestmail.com | 5550004593@tcstestmail.com | 5550004594@tcstestmail.com |

  @DIGIX-T3444
  Scenario Outline: DIGIX-T3444_Verify Merge account flow with "Email " flow were we reach the limit of Merge attempts - CA
    Given The app is launched
    And the user deletes the existing account for "<survivorAccount>"
    And the user deletes the existing account for "<victimAccount1>"
    And the user deletes the existing account for "<victimAccount2>"
    And the user deletes the existing account for "<victimAccount3>"

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount1>", "<victimAccountEmail1>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount2>", "<victimAccountEmail2>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    When the user taps on SignInOrRegister
    Then the user register the new user "<victimAccount3>", "<victimAccountEmail3>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    Then the user handles popup
    And user is navigated to user profile screen
    And user logs out from profile screen

    And the user taps on SignInOrRegister
    Then the user register the new user "<survivorAccount>", "<survivorAccountEmail>", "<firstName>", "<lastName>", "<country>", "<zipCode>"
    And the user waits for "20" seconds
    Then the user handles popup

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<victimAccountEmail1>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<victimAccountEmail2>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    And user is navigated to user profile screen
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<victimAccountEmail3>" on search by email screen
    And the user clicks on continue button
    Then user enters mobile otp for merge accounts using "<survivorAccount>"
    And user verify accounts merged screen
    Then user clicked on update account details
    And verify user is on account details page
    Then the user click back button
    And user clicks on close button in user profile
    And user capture reward points after merged the accounts for "<country>"

    And user capture reward points
    Then the user clicks on User profile
    And user clicks on merge accounts and points
    Then user select search by email from merge accounts and points
    Then user verifies merge accounts enter email screen
    And user enter "<invalidEmailId>" on search by email screen
    Then user verify continue button is not displayed
    And user enter "<victimAccountEmail4>" on search by email screen
    And the user clicks on continue button
    Then user validate limit exceeded popup for merge account
    And verify user is on Mega menu screen

    Examples:
      | survivorAccount | survivorAccountEmail       | firstName | lastName | country | victimAccount4 | victimAccountEmail4        | invalidEmailId            | zipCode | victimAccount1 | victimAccount2 | victimAccount3 | victimAccountEmail1        | victimAccountEmail2        | victimAccountEmail3        |
      | 5550004595      | 5550004595@tcstestmail.com | Renata    | Metz     | Canada  | 5550004564     | 5550004564@tcstestmail.com | 6346557523.mailinator@com | V1B 2V9 | 5550004596     | 5550004597     | 5550004598     | 5550004596@tcstestmail.com | 5550004597@tcstestmail.com | 5550004598@tcstestmail.com |


