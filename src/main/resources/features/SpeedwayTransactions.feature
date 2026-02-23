@SpeedwayTransactions

Feature: SpeedwayTransactions

  @DIGIX-T2943 @speedwayrun @OctoberDevelopment @transacspeedway @speedwaytr
  Scenario Outline:DIGIX-T2943_[Speedway] [Transaction History ] [MAX-T1684] - Details Screen- Deals Applied
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
#    And user selects a transaction where deals applied
    And user taps on filter icon in transaction history page of speed way
    And user checks "Fuel" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies "Fuel" related transactions are visible for speed way

    Then user taps on i button of applied deals of selected transaction
    And user click on close button in bottom sheet to close "Deals Applied" page
    Then user taps on i button of applied deals of selected transaction
    And user taps outside of bottom sheet to close "Deals Applied" page
    Then user taps on i button of applied deals of selected transaction
    And user taps back button of transaction history page to close "Deals Applied" page for SpeedWay

    Examples:
#      | mobileNumber |
#      | 5550004023   |
#    | mobileNumber |
#    | 5550003090   |
      | mobileNumber |
      | 4693712671   |

  @DIGIX-T2930 @speedwayrun @OctoberDevelopment @speedwaytran @transacspeedway
  Scenario Outline:DIGIX-T2930_ [Speedway] [Transaction History] [MAX-T311] - No Transaction History list screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
    And user checks "Car Wash" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies no transactions yet screen for no transaction user
    Examples:
#      | mobileNumber |
#      | 4693712671    |
#      | mobileNumber |
#      | 5550003088   |
      | mobileNumber |
      | 4693712671    |


  @DIGIX-T2944 @OctoberDevelopment @transacspeedway
  Scenario Outline:DIGIX-T2944_ [Speedway] [Transaction History] [MAX-T1686] - Detail Screen - Points Applied
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    #    And user selects a transaction where deals applied
    And user taps on filter icon in transaction history page of speed way
    And user checks "Fuel" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies "Fuel" related transactions are visible for speed way
    Then user taps on i button of earned points of selected transaction
    And user click on close button in bottom sheet to close "points earned" page
    Then user taps on i button of earned points of selected transaction
    And user taps outside of bottom sheet to close "points earned" page
    Then user taps on i button of earned points of selected transaction
    And user taps back button of transaction history page to close "Points Earned" page for SpeedWay

    Examples:
#      | mobileNumber |
#      | 5550003091   |
      | mobileNumber |
      | 4693712671   |

  @DIGIX-T2945 @OctoberDevelopment @transacspeedway
  Scenario Outline:DIGIX-T2945_ [Speedway] [Transaction History] [MAX-T1689] - Details Screen - Savings Applied
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
    And user checks "Fuel" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies "Fuel" related transactions are visible for speed way
    Then user taps on i button of saved of selected transaction
    And user click on close button in bottom sheet to close "Savings" page
    Then user taps on i button of saved of selected transaction
    And user taps outside of bottom sheet to close "Savings" page
    Then user taps on i button of saved of selected transaction
    And user taps back button of transaction history page to close "Savings" page for SpeedWay

    Examples:
#      | mobileNumber |
#      | 5550003078   |
#      | mobileNumber |
#      | 5550003092   |
      | mobileNumber |
      | 4693712671   |

  @DIGIX-T2931 @speedwaytran
  Scenario Outline:DIGIX-T2931_[Transaction History] - Transaction History list screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user should see downloaded data in transaction history for speed way
    And user should see purchase transaction history table for speed way
    And user should see plus icon on reward earned transaction for speed way

    Examples:
#      | mobileNumber |
#      | 5550004022   |
#      | mobileNumber |
#      | 5550003089  |
      | mobileNumber |
      | 4693712671   |

  @DIGIX-T3221 @SpeedwayTransactions @speedwaytran  @runagainspeed @speedwaytransacfix @transacspeedway
  Scenario Outline:DIGIX-T3221_[Speedway][Transaction History] - Transaction History Filter By Fuel
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
    And user checks "Fuel" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies "Fuel" related transactions are visible for speed way
    And verifies purchase receipt visible in transaction history of filtered "Fuel" transaction for speedway
    And user taps on Help icon in Transaction Details screen for speedway
    And user click on back button of help screen of transaction history for speedway
    And user click on back button of transaction detail screen for speedway
    And user click on back button of transaction history screen for speedway


    Examples:
#      | mobileNumber |
#      | 4693712671  |
#      | mobileNumber |
#      | 5550003099 |
      | mobileNumber |
      | 4693712671  |

  @DIGIX-T3220  @speedwaytran
  Scenario Outline:DIGIX-T3220_[Speedway][Transaction History] - Transaction History Filter By CarWash
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
    And user checks "Car Wash" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies no transactions yet screen for no transaction user



    Examples:
      | mobileNumber |
      | 4693712671   |

  @DIGIX-T3007 @speedwaytran
  Scenario Outline:DIGIX-T3007_[Speedway][Transaction History] - Validate Help on the transaction details screen navigates user to the Help Center screen.
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user should see downloaded data in transaction history for speed way
    And user selects a transaction in transaction history for speedway
    And user taps on Help icon in Transaction Details screen for speedway
    And user navigates to help center page for speedway

    Examples:
#      | mobileNumber |
#      | 5550003083 |
#      | mobileNumber |
#      | 5550003097 |
      | mobileNumber |
      | 4693712671   |

  @DIGIX-T3223  @speedwaytran @runagainspeed @speedwaytransacfix @speedwaytr
  Scenario Outline:DIGIX-T3223_[Speedway][Transaction History] - Transaction History Filter By In Store
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
    And user checks "In Store" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies "In Store" related transactions are visible for speed way
    And verifies purchase receipt visible in transaction history of filtered "In Store" transaction for speedway
    And user taps on Help icon in Transaction Details screen for speedway
    And user click on back button of help screen of transaction history for speedway
    And user click on back button of transaction detail screen for speedway
    And user click on back button of transaction history screen for speedway


    Examples:
      | mobileNumber |
      | 5550003087   |

  @DIGIX-T3222 @SpeedwayTransactions @speedwaytran @speedwaytransacfix @transacspeedway
  Scenario Outline:DIGIX-T3222_[Speedway][Transaction History] - Transaction History Filter By Rewards
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
    And user checks "Rewards" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies "Rewards" related transactions are visible for speed way
    And verifies purchase receipt visible in transaction history of filtered "Rewards" transaction for speedway
    And user taps on Help icon in Transaction Details screen for speedway
    And user click on back button of help screen of transaction history for speedway
    And user click on back button of transaction detail screen for speedway
    And user click on back button of transaction history screen for speedway


    Examples:
      | mobileNumber |
      | 5550003086 |
#      | mobileNumber |
#      | 5550003005 |
#      | mobileNumber |
#      | 4693712671   |

  @DIGIX-T2949 @speedwayrun @funlalds
  Scenario Outline:DIGIX-T2949_ [Speedway] [Transaction History] [MAX-T4737] - Feedback Entry - From Transaction History
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user selects a transaction in transaction history for speedway
    And user taps On SendFeedback Button By clicking Rate your Experience

    Examples:
#      | mobileNumber |
#      | 5550003082   |
#      | mobileNumber |
#      | 5550003096    |
      | mobileNumber |
      | 4693712671   |


  @DIGIX-T2946 @speedwayrun @speedwaytran  @runagainspeed
  Scenario Outline:DIGIX-T2946_[Speedway] [Transaction History] [MAX-T6406] - Validate Transaction history filter options
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
  #  And user verifies "In Store" related transactions are visible
    And user checks "Rewards" checkbox to select related transaction of speed way
#    And user verifies "Car Wash" related transactions are visible
    And user checks "Fuel" checkbox to select related transaction of speed way
 #   And user verifies "Fuel" related transactions are visible
    And user validates View Filter and Clear Filter Options after Multiselect checkbox
    Examples:
#      | mobileNumber |
#      | 5550003079   |
#      | mobileNumber |
#      | 5550003093   |
      | mobileNumber |
      | 4693712671   |


  @DIGIX-T3250 @speedwayrun
  Scenario Outline:DIGIX-T3250_ [Speedway] [Transaction History] [MAX-T4737] - Feedback Entry - Navigation from Cancel button Transaction History
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    And verify user is on the home page without navigating to orders tab
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user selects a transaction in transaction history for speedway
    And user taps On Cancel Button After Clicking On Rate Your Experience Without Submitting SendFeedBack

    Examples:
#      | mobileNumber |
#      | 5550003091   |
      | mobileNumber |
      | 4693712671   |

   # use 39.17535136680418,-76.64784584492185 coordinates
  @DIGIX-T3864 @StoreLocator
  Scenario Outline:DIGIX-T3864_[Speedway][Transaction History] Transaction History Filter By Rewards
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    And the user waits for "10" seconds
    Then the user click on Deals And Rewards
    Then user click on home page
    Then verify user is on the home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    Then the user click on address displaying below Viewing Deals at text
    And verify change store popup
    And the user click on 'Select Another Store' button
    Then user enter store locator "22314" in the search bar and search
    Then the user click on the first address from suggestion
    Then the user select the store from the list
    And the user click on Redeem
    And user redeems to take points below 1000
    And user confirms redeem
    And user click on home page
    And user taps on account menu of speedway
    Then the user clicks on transaction History for speedway
    And user taps on filter icon in transaction history page of speed way
    And user checks "Rewards" checkbox to select related transaction of speed way
    And user click on view results for filtered transaction type through checkbox for speed way
    And user verifies "Rewards" related transactions are visible for speed way
    And verifies purchase receipt visible in transaction history of filtered "Rewards" transaction for speedway
    And user taps on Help icon in Transaction Details screen for speedway
    And user click on back button of help screen of transaction history for speedway
    And user click on back button of transaction detail screen for speedway
    And user click on back button of transaction history screen for speedway

    Examples:
      | mobileNumber |
      | 4693712671   |

