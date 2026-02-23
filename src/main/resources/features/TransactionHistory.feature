@transactionHistory

Feature: TransactionHistory

  @DIGIX-T3078 @711transac @iostransac @androidtransac
  Scenario Outline:DIGIX-T3078_[7E][Transaction History]-Transaction History Details Screen- Deals Applied
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a transaction where rewards and savings involved
    Then user taps on i button of applied deals of selected transaction
    And user click on close button in bottom sheet to "Deals Applied" page for seven eleven
    Then user taps on i button of "Deals" of selected transaction for seven eleven
    And user taps outside of bottom sheet to close "Deals Applied" for seven eleven
    Then user taps on i button of "Deals" of selected transaction for seven eleven
    And user taps back button of transaction history page to close "Deals Applied" page for seven eleven
    Examples:
      | mobileNumber |
      | 5550003055   |
#      | mobileNumber |
#      | 5550003014   |

  @DIGIX-T3079 @OctoberDevelopment @runagain711 @androidtransac
  Scenario Outline:DIGIX-T3079_[7E][Transaction History] - Transaction History Detail Screen- Points Applied
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a transaction where rewards and savings involved
    Then user taps on i button of earned points of selected transaction
    And user click on close button in bottom sheet to "Points earned" page for seven eleven
    Then user taps on i button of "Points earned" of selected transaction for seven eleven
    And user taps outside of bottom sheet to close "Points earned" for seven eleven
    Then user taps on i button of "Points earned" of selected transaction for seven eleven
    And user taps back button of transaction history page to close "Points earned" page for seven eleven

    Examples:
#      | mobileNumber |
#      | 5550003052   |
      | mobileNumber |
      | 5550003055   |


  @DIGIX-T3080 @pending711tran @OctoberDevelopment @runagain @androidtransac
  Scenario Outline:DIGIX-Txx3080_[7E][Transaction History] - Transaction History Details Screen - Savings Applied
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a transaction where rewards and savings involved
    Then user taps on i button of saved of selected transaction
    And user click on close button in bottom sheet to "Savings" page for seven eleven
    Then user taps on i button of saved of selected transaction
    And user taps outside of bottom sheet to close "Savings" for seven eleven
    Then user taps on i button of saved of selected transaction
    And user taps back button of transaction history page to close "Savings" page for seven eleven
    Examples:
      | mobileNumber |
      | 5550003057   |
#      | mobileNumber |
#      | 5550001234   |


  @DIGIX-T3076 @711transachistory @711transac
  Scenario Outline: DIGIX-T3076_[7E][Transaction History] - No Transaction History list screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Fuel Instant Wins" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies no transactions yet screen for no transaction user for seven eleven

    Examples:
    | mobileNumber |
     | 7778889990   |
#    | mobileNumber |
#    | 5550003057   |


  @DIGIX-T3190 @OctoberDevelopment @runagain
  Scenario Outline:DIGIX-T3190_[7E][Transaction History] - Account Drawer - Transaction History Mobile CheckOut
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Mobile Checkout" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Mobile Checkout" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Mobile Checkout" transaction
    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen
    Examples:
      | mobileNumber |
      | 5550003066   |
#      | mobileNumber |
#      |  6660000972   |


  @DIGIX-T3150 @pending711tran
  Scenario Outline: DIGIX-Tx3150_[7E][Transaction History] - Feedback Form - From Transaction History - Help center
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a seven eleven transaction in transaction history
    And user taps on Help icon in Transaction Details screen
    And user scroll down to give feedback in help center page of transaction history
    And user click on don't need to be contacted option
    And user click on need to be contacted option for help
    And user select option "by email"
    And user select option "by phone"
    And user send feedback after entering required fields

    Examples:
      | mobileNumber |
      | 5550003062   |
#      | mobileNumber |
#      | 5550003016   |


  @DIGIX-T3194 @711transachistory @OctoberDevelopment @runagain @run @runagain711 @addedfunc
  Scenario Outline:DIGIX-T3194_[7E][Transaction History] - Transaction History Filter By Instore
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "In Store" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "In Store" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "In Store" transaction
    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen
    Examples:
      | mobileNumber |
      | 5550003013    |
#      | mobileNumber |
#      | 5550004567   |


  @DIGIX-T3205 @pending711tran @OctoberDevelopment @all711 @addedfunc  @failtransac
  Scenario Outline: DIGIX-T3205_[7E][Transaction History] - Transaction History Filter By Pickup
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Pickup" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Pickup" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Pickup" transaction
    And user click on back button on Order History or transaction detail screen
    And user click on back button of transaction history screen

    Examples:
      | mobileNumber |
      | 5550003056   |
#      | mobileNumber |
#      | 5550003069   |


  @DIGIX-T3185 @pending711tran @OctoberDevelopment @all711 @addedfunc
  Scenario Outline: DIGIX-T3185_[7E][Transaction History] - Account Drawer - Transaction History Rewards
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Rewards" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Rewards" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Rewards" transaction
    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

    Examples:
      | mobileNumber |
      | 5550003059   |
#      | mobileNumber |
#      | 5550003011    |


  @DIGIX-T3187 @pending711tran @OctoberDevelopment @all711 @addedfunc
  Scenario Outline: DIGIX-T3187_[7E][Transaction History] - Account Drawer - Transaction History Carwash
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Car Wash" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Car Wash" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Car Wash" transaction
    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

    Examples:
      | mobileNumber |
      | 4855104722   |
#      | mobileNumber |
#      | 4855104722   |

  @DIGIX-T3077 @711transac @7EOrderDetails
  Scenario Outline:DIGIX-T3077_[7E][Transaction History] - Transaction History list screen
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user should see downloaded data in transaction history
    And user should see purchase transaction history table
    And user should see plus icon on reward earned transaction

    Examples:
      | mobileNumber |
      | 5550003054   |
#      | mobileNumber |
#      | 5550003012    |

  @DIGIX-T3203 @pending711tran @OctoberDevelopment @all711 @fail711 @addedfunc @androidtransac
  Scenario Outline: DIGIX-T3203_[7E][Transaction History] - Transaction History Filter By Instant Wins
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Instant Wins" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Instant Wins" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Instant Wins" transaction
    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

    Examples:
#      | mobileNumber |
#      | 5550003474   |
      | mobileNumber |
      | 5550003018   |


  @DIGIX-T3195 @pending711tran @OctoberDevelopment @all711
  Scenario Outline: DIGIX-T3195_[7E][Transaction History] - Transaction History Filter By 7GO
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "7GO" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies no transactions yet screen for no transaction user for seven eleven

    Examples:
      | mobileNumber |
      | 5550003070   |
#      | mobileNumber |
#      | 5550003009    |


  @DIGIX-T3201 @pending711tran @OctoberDevelopment @all711
  Scenario Outline: DIGIX-T3201_[7E][Transaction History] - Transaction History Filter By Fuel Instant Wins
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Fuel Instant Wins" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies no transactions yet screen for no transaction user for seven eleven

    Examples:
      | mobileNumber |
      | 5550003020    |
#      | mobileNumber |
#      | 5550003063    |


  @DIGIX-T3191 @pending711tran @OctoberDevelopment @all711 @addedfunc @failtransac
  Scenario Outline: DIGIX-T3191_[7E][Transaction History] - Account Drawer - Transaction History Delivery
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Delivery" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Delivery" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Delivery" transaction
    And user click on back button on Order History or transaction detail screen
    And user click on back button of transaction history screen

    Examples:
      | mobileNumber |
      | 5550003067   |
#      | mobileNumber |
#      | 5550003075   |


  @DIGIX-T3183 @pending711tran @OctoberDevelopment @all711 @addedfunc
  Scenario Outline: DIGIX-T3183_[7E][Transaction History] - Account Drawer - Transaction History Wallet
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Wallet" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Wallet" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Wallet" transaction
    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

    Examples:
      | mobileNumber |
      | 5550003061   |
#      | mobileNumber |
#      | 5550003008    |


  @DIGIX-T3186 @pending711tran @OctoberDevelopment @all711 @fail711 @finalfailios @addedfunc
  Scenario Outline: DIGIX-T3186_[7E][Transaction History] - Account Drawer - Transaction History Fuel
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Fuel" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Fuel" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Fuel" transaction
    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen
    Examples:
      | mobileNumber |
      | 5550001644  |
#      | mobileNumber |
#      | 4855104722   |


  @DIGIX-T3196 @pending711tran @OctoberDevelopment @all711
  Scenario Outline: DIGIX-T3196_[7E][Transaction History] - Transaction History Filter By MarketPlace
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "Marketplace" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies no transactions yet screen for no transaction user for seven eleven


    Examples:
      | mobileNumber |
#      | 5550003476   |
#      | mobileNumber |
      | 5550003017   |


  @DIGIX-T3193 @pending711tran @OctoberDevelopment @all711 @fail711 @addedfunc  @failtransac
  Scenario Outline: DIGIX-T3193_[7E][Transaction History] - Transaction History Filter By 7-Eleven cash
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "7-Eleven Cash" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "7-Eleven Cash" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "7-Eleven Cash" transaction
    And user click on back button on Order History or transaction detail screen
    And user click on back button of transaction history screen

    Examples:
      | mobileNumber |
#      | 5550001234   |
#      | mobileNumber |
      | 5550003074    |

  @DIGIX-T3251 @711transachistory @fail711
  Scenario Outline:DIGIX-T3251_[7E][Transaction History] - Feedback Entry - From Transaction History - Cancel
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Deals"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And click on close order status
    Then user close feedback screen
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a seven eleven transaction in transaction history
    And user taps Feedback Entry Form Without Click On SendFeedBack Button
    Examples:
      | mobileNumber |
      | 5550003068   |
#  | mobileNumber |
#      | 5550003055  |

  @DIGIX-T3149 @711transachistory @fail711 @transacfail @androidfix @final7EFix @androidtransac
  Scenario Outline:DIGIX-Tx3149_[7E][Transaction History] - Feedback Entry - From Transaction History
    Given the user logs in with "<mobileNumber>"
    Then user clicks on "convenience" Category
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Deals"
    And user taps on back arrow button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    Then user close feedback screen
    And click on close order status
    Then user close feedback screen
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user selects a seven eleven transaction in transaction history
    And user submits Feedback Entry Form
    Examples:
      | mobileNumber |
      | 5550003058   |
#      | mobileNumber |
#      | 5550003019    |



  @DIGIX-T3181 @711transachistory @fail711 @transacfail @androidtransac
  Scenario Outline:DIGIX-T3181_[7E][Transaction History] - To Validate Transaction history filter options
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    And verify user is on the home page without navigating to orders tab
    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user checks "In Store" checkbox to select related transaction
    And user checks "Car Wash" checkbox to select related transaction
    And user checks "Delivery" checkbox to select related transaction
    And user validates View Filter and Clear Filter Options after Multiselect checkbox
    And user taps on close icon in filter screen to close filter screen

    Examples:
        | mobileNumber |
      | 5550003060   |
#      | mobileNumber |
#      | 5550003010    |

#      | 5550003010    |

  @DIGIX-T3852
  Scenario:DIGIX-T3852_[7E][Transaction History] [MAX-T6961]- Transaction History for Pickup [ End to End Flow]
    Given the user logs in the app
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And the user waits for '10' seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the pickup order using "OrderID" and the response status code should be 200
    And user close feedback screen
    Then user close order status screen

    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user taps on close icon in filter screen to close filter screen
    And user taps on filter icon in transaction history page of seven eleven

    And user checks "Pickup" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Pickup" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Pickup" transaction

    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

  @DIGIX-T3853
  Scenario:DIGIX-T3853_[7E] [Transaction History] [MAX-T6965] - Transaction History for Delivery [End to End flow]
    Given the user logs in the app
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And the user waits for '10' seconds
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user verify feedback popup is visible
    And user close feedback popup on order status page
    Then user close order status screen

    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user taps on close icon in filter screen to close filter screen
    And user taps on filter icon in transaction history page of seven eleven

    And user checks "Delivery" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Delivery" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Delivery" transaction

    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

  @DIGIX-T3856
  Scenario:DIGIX-T3856_[7E][Transaction History][MAX-T6969] - Transaction History for Wallet [End to End flow]
    Given the user logs in the app
    Then user select the delivery address "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And verify user is on the cart page

    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    And the user taps on pay button
    And click on view order status and get "OrderID"
    Then the user fulfills the delivery order using "OrderID" and response code should be 200
    And user verify feedback popup is visible
    And user close feedback popup on order status page
    Then user close order status screen

    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user taps on close icon in filter screen to close filter screen
    And user taps on filter icon in transaction history page of seven eleven

    And user checks "Wallet" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Wallet" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Wallet" transaction

    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

  @DIGIX-T3857
  Scenario: DIGIX-T3857_[7E][Transaction History][MAX-T6972] - Transaction History for 7-Eleven cash [ End to End flow]
    Given the user logs in the app
    Then user select the delivery address "39216"
    And user click on home page
    Then the user clicks on 7-Eleven icon in footer navigation bar
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user click on view cart button
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    When User makes payment with "Default" card
    And click on view order status and get "OrderID"
    And the user fulfills the delivery order using "OrderID" and response code should be 200

    And user verify feedback popup is visible
    And user close feedback popup on order status page
    Then user close order status screen

    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user taps on close icon in filter screen to close filter screen
    And user taps on filter icon in transaction history page of seven eleven


    And user checks "7-Eleven Cash" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "7-Eleven Cash" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "7-Eleven Cash" transaction

    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen


  @DIGIX-T3858 @DIGIX-T3874
  Scenario: DIGIX-T3858_DIGIX-T3874_[7E][Transaction History][MAX-T6973] - Transaction History Filter By Subscriptions [ End to End Flow]
    Given the user logs in the app
    Then user select the delivery address "39216"
    And user click on home page

    When the user navigate to user profile from home page
    And the user taps on subscribed button
    Then verify user navigates to gold pass subscription screen
    When the user taps on cancel subscription button
    Then validate we're sorry to see you go page
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen

    And the user taps on reactivate button in user profile
    Then verify user navigates to gold pass subscription screen
    And the user taps on reactivate button in benefits screen
    Then user verify text "Success!" is displayed
    Then user verify text and click on get started
    Then verify user navigates to gold pass subscription screen
    When user click on back button in "Gold Pass Benefits" screen

    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user taps on close icon in filter screen to close filter screen
    And user taps on filter icon in transaction history page of seven eleven


    And user checks "Subscriptions" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Subscriptions" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Subscriptions" transaction

    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

    #We need to load the Rewards points for the mobile number as we are redeem the points
  @DIGIX-T3855
  Scenario Outline: DIGIX-3855_[7E][Transaction History][MAX-T6968] - Transaction History Rewards [End to End flow]
    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And verify user is on the home page
    And user click on home page
    Then the user click on Deals And Rewards
    And verify the user is on Deals hub page
    And the user click on Redeem
    And user redeems to take points below 500
    And user confirms redeem of product on Deals and rewards
    And user click on home page

    And user is navigated to user profile screen
    Then user clicks on transaction history in user profile
    And user taps on filter icon in transaction history page of seven eleven
    And user taps on close icon in filter screen to close filter screen
    And user taps on filter icon in transaction history page of seven eleven

    And user checks "Rewards" checkbox to select related transaction
    And user click on view results for filtered transaction type through checkbox
    And user verifies "Rewards" related transactions are visible
    And verifies purchase receipt visible in transaction history of filtered "Rewards" transaction

    And user taps on Help icon in Transaction Details screen
    And user click on back button of help screen of transaction history
    And user click on back button of transaction detail screen
    And user click on back button of transaction history screen

    Examples:
      | mobileNumber |
      | 5550005190   |
