@LocationFlowAddress
Feature: LocationFlow (Address)
  #Completed
  @DIGIX-T2714
  Scenario Outline: DIGIX-T2714_Verify previous addresses from address suggestions when user location changes
    Given the user logs in with "<mobileNumber>"
    Then verify user is on the home page
    When user select the delivery address "41940"
    Then user tap address chevron and selects "delivery" option
    Then the user validates previous address from address suggestions
    Examples:
      |mobileNumber|
      | 5550005790 |

#Completed
  @DIGIX-T2715   @LocationFlow04
  Scenario Outline: DIGIX-T2715_Verify the address selector pop-up from the Home page when trying to change the country (USA Delivery to CA Delivery)
    Given the user logs in with "<mobileNumber>"
    When user select the delivery address "41940"
#    Then user tap address chevron and selects "delivery" option
    Then user validate CountryCodePopup "1250 MIDDLETON WAY Vernon " "32107"
    Examples:
      |mobileNumber|
      | 5550001908 |

#Completed
  @DIGIX-T2716 @LocationFlow03
  Scenario Outline: DIGIX-T2716_Home_Verify if the user is able to see the Update country pop-up when trying to switch the country from the USA Pickup to Canada Delivery
    Given the user logs in with "<mobileNumber>"
    And user change the pickup address new flow to "39216"
#    Then user tap address chevron and selects "delivery" option
    Then user validate CountryCodePopup "1250 MIDDLETON WAY Vernon " "32107"
    Examples:
      |mobileNumber|
      | 5550001907 |

 #Completed
  @DIGIX-T2717
  Scenario Outline: DIGIX-T2717_Verify if user is able to select a different address From Delivery to Delivery from Home page (USA)
    Given the user logs in with "<mobileNumber>"
    When user select the delivery address "41940"
#    And user tap address chevron and selects "delivery" option
    Then user adds different delivery address for "33006"
    Then user validates updated address on home page "<UpdatedAddress>"

    Examples:
      |mobileNumber|UpdatedAddress        |
      | 5550001906 |425 North Point Street|

 #Completed
  @DIGIX-T2718   @LocationFlow03
  Scenario Outline: DIGIX-T2718_ Verify if user is able to select a different address From Pickup to Pickup Home page (USA)
    Given the user logs in with "<mobileNumber>"
    And user change the pickup address new flow to "39216"
#    And user tap address chevron and selects "pickup" option
    And user change the pickup address "2650 Mason St San francisco" "33006"
    Then user validates updated address on home page "<UpdatedAddress>"

    Examples:
      |mobileNumber|UpdatedAddress|
      | 5550001905 |2650 MASON ST|
 #Completed
  @DIGIX-T2719
  Scenario Outline: DIGIX-T2719_Verify if user is able to change the address From Delivery to Pickup Home page (USA)
    Given the user logs in with "<mobileNumber>"
    When user select the delivery address "41940"
#    And user tap address chevron and selects "pickup" option
    Then user change the pickup address "15300 Preston Rd Frisco" "39216"
    Then user validates updated address on home page "<UpdatedAddress>"
    Examples:
      |mobileNumber|UpdatedAddress  |
      | 5550001904 |15185 PRESTON RD|

 #Completed
  @DIGIX-T2720 @LocationFlow04
  Scenario Outline: DIGIX-T2720_Verify if user is able to select a different address From Pickup to Delivery from Home page (USA)
    Given the user logs in with "<mobileNumber>"
    And user change the pickup address new flow to "33006"
#    And user tap address chevron and selects "delivery" option
    Then user adds different delivery address for "33006"
    Then user validates updated address on home page "<UpdatedAddress>"
    Examples:
      |mobileNumber|UpdatedAddress        |
      | 5550001903 |425 North Point Street|
#Completed #pending
  @DIGIX-T2721
  Scenario Outline: DIGIX-T2721_Validate ETA display on delivery mode
    Given the user logs in with "<mobileNumber>"
    When user select the delivery address "32504"
    Then user verify ETA option should not be visible
    Then user adds different delivery address for "41940"
    Then user verify ETA option should be visible
    And user update the delivery address "39216"
    Then user verify ETA option should not be visible
    Examples:
      |mobileNumber|
      | 5550001902 |
#Completed #not touched
  @DIGIX-T2722  @LocationFlow04
  Scenario Outline: DIGIX-T2722_Validate ETA display on pickup mode
    Given the user logs in with "<mobileNumber>"
    When user select the pickup store "32504"
    Then user verify ETA option should be visible
    And user change the pickup address "4511 NORTH 24TH ST" "85016"
    Then user verify ETA option should be visible
    And user change the pickup address "15300 Preston Rd Frisco" "39216"
    Then user verify ETA option should not be visible
    Examples:
      |mobileNumber|
      |  5550001901|

#Partial
  @DIGIX-T2723 @LocationFlow05
  Scenario Outline: DIGIX-T2723_Verify if user can switch from USA unified address to Canada delivery address
    Given the user logs in with "<mobileNumber>"
    When user select the delivery address "39216"
    Then user change country to "1260 Middleton Way Vernon" "32107"
    Then user validates updated address on home page "<UpdatedAddress>"
#    And user tap address chevron and selects "pickup" option
    And user change the pickup address new flow to "33417"
    Then user change country to "15300 Preston Rd Frisco" "39216"
    Examples:
      |mobileNumber|UpdatedAddress        |
      | 5550001900 |1260 Middleton Way    |

  @DIGIX-T2724 @LocationFlow05 #doubt
  Scenario Outline: DIGIX-T2724_Verify if user can switch from Canada delivery address to USA MP+Convenience address
    Given the user logs in with "<mobileNumber>"
    When user select the delivery address "32107"
    Then user change country to "15300 Preston Rd Frisco" "39216"
    And  user validate address suggestions "39216"
    Then user validates updated address on home page "<UpdatedAddress>"
    Examples:
      |mobileNumber|UpdatedAddress   |
      | 5550001899 | 15300 Preston Road   |
#Partial #applicable for 7Now only #not touched
  @DIGIX-T2725 @LocationFlow05
  Scenario Outline: DIGIX-T2725_Verify if user can switch from USA MP-only address to Canada address
    Given the user logs in with "<mobileNumber>"
    When user select the delivery address "32504"
    And user tap address chevron and selects "delivery" option
    And  user validate address suggestions "32107"
    Then user change country to "1260 Middleton Way Vernon" "32107"
    Then user validates updated address on home page "<UpdatedAddress>"
    And user tap address chevron and selects "pickup" option
    When user select the pickup store "32107"
    Then user change country to "5100 N 9th Ave, Pensacola" "32504"
    Then user validates updated address on home page "<UpdatedAddress2>"
    Examples:
      |mobileNumber|UpdatedAddress        |UpdatedAddress2|
      | 5550001954 | 1260 Middleton Way   |5100 North 9th Avenue|
