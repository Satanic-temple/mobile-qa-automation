@AddressTopFunnel
Feature: Address UI Enhancement


  @DIGIX-T13517 #done
  Scenario Outline: @CANOWV2-T13517 Verify Add address - add a new delivery address by entering details manually from search field
    Given the user logs in with "<mobileNumber>"
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And validate user is on Address Details screen
    And verify user is on the home page
    Then user tap address chevron and selects "delivery" option
    And user validate current address for "delivery" from address suggestions
    Examples:
      | mobileNumber |
      | 5550005920  |

  @DIGIX-T13518 #done
  Scenario Outline: @CANOWV2-T13518 Verify Add address - add a new delivery address by using 'Use My Location' link

    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    Then user tap address chevron and selects "delivery" option
    And taps on Use My Location Option
    And click on first address from Search from an address page
    And validate user is on Address Details screen
    And verify user is on the home page
    Then user tap address chevron and selects "delivery" option
    And user validate current address for "delivery" from address suggestions
    Examples:
      | mobileNumber |
      | 5550005942  |

  @DIGIX-T13520 #done
  Scenario Outline: @CANOWV2-T13520 Verify Save address - save a address with a label and should see in saved addresses list
    Given the user logs in with "<mobileNumber>"
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And user select "Home" label from Address Details page
    And user click on save address
    And verify "Home" label address in home screen
    Then user tap address chevron and selects "delivery" option
    And user validate current address for "delivery" from address suggestions
#    Backup step
    And user click on edit icon from "current" address
    And user select "Home" label from Address Details page
    And user click on save address

    Examples:
      | mobileNumber |
      | 5550005940  |

  @DIGIX-T13521 #done
  Scenario Outline: @CANOWV2-T13521 Verify Delete address - delete a address from saved addresses list
    Given the user logs in with "<mobileNumber>"
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And user select "Home" label from Address Details page
    And user click on save address
    Then user tap address chevron and selects "delivery" option
    And user validate current address for "delivery" from address suggestions
    And user click on edit icon from "current" address
    And user click on delete icon from address details page

    Examples:
      | mobileNumber |
      | 5550005941  |

  @DIGIX-T13523 #done
  Scenario Outline: @CANOWV2-T13523 Verify Edit address - edit the saved address from the addresses list(current/recent address)
    Given the user logs in with "<mobileNumber>"
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And user select "Home" label from Address Details page
    And user click on save address
    Then user tap address chevron and selects "delivery" option
    And user click on edit icon from "recent" address
    And user select "Work" label from Address Details page
    And user click on save address
    Then user tap address chevron and selects "delivery" option

    Examples:
      | mobileNumber |
      | 5550005944  |


  @DIGIX-T13527 @addressUI #done
  Scenario Outline: @CANOWV2-T13527 Verify Country change for delivery - add a new delivery address by switching the country
    Given the user logs in with "<mobileNumber>"
    Then user change country to "1260 Middleton Way Vernon" "32107"
    And verify user is on the home page
    Then user tap address chevron and selects "delivery" option
    And user validate current address for "delivery" from address suggestions
    Then user change country to "15300 Preston Rd Frisco" "39216"
    And verify user is on the home page
    Then user tap address chevron and selects "delivery" option
    And user validate current address for "delivery" from address suggestions

    Examples:
      | mobileNumber |
      | 5550005946|

  @DIGIX-T13522 #done
  Scenario Outline: @CANOWV2-T13522 Verify unique/duplicate address labels - save a address with a unique label /duplicate label

    Given the user logs in with "<mobileNumber>"
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And user select "Home" label from Address Details page
    And user click on save address
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And user select "Home" label from Address Details page
    And user click on save address
#    Back up step
    Then user tap address chevron and selects "delivery" option
    And user click on edit icon from "current" address
    And user click on delete icon from address details page

    Examples:
      | mobileNumber |
      | 5550005947 |


  @DIGIX-T13528 @addressUI  #blocked in ios
  Scenario Outline: @CANOWV2-T13528 Verify Country change for pickup - select a pick up store by switching the country
    Given the user logs in with "<mobileNumber>"
    And the user tap address chevron for pickup address
    And user click on find a store
    Then user change country to "1260 Middleton Way Vernon" "32107" for pickup
    And verify user is on the home page
    And user validate current address for "pickup" from address suggestions
    And user click on find a store
    Then user change country to "15185 Preston Rd Frisco" "39216" for pickup
    And verify user is on the home page
    And user validate current address for "pickup" from address suggestions

    Examples:
      | mobileNumber |
      | 5550005948 |

  @DIGIX-T13526 @addressUI #done
  Scenario Outline: @CANOWV2-T13526 Verify Store Pick Up - select a store by 'Use My Location' link
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    And user taps on use my location for pickup address
    And user validate current address for "pickup" from address suggestions

    Examples:
      | mobileNumber |
      | 5550005943 |

  @DIGIX-T13524 @addressUI #done
  Scenario Outline: @CANOWV2-T13524 Verify Store Pick Up - select a store by entering details manually from search field
    Given the user logs in with "<mobileNumber>"
    And the user tap address chevron for pickup address
    And user validate pickup screen
    And user click on find a store
    And user search for pickup store "39216" address
    And user validate current address for "pickup" from address suggestions

    Examples:
      | mobileNumber |
      | 5550005945  |

  @DIGIX-T13529
  Scenario: @CANOWV2-T13529 Verify Guest user flow-User should be able to select the delivery/pickup address with new address flows

    Given The app is launched
    Then user close the location access popup
    When the user taps on ContinueAsGuest
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And the user waits for "20" seconds
    And verify user is on the home page
    And user validate current address for "pickup" from address suggestions
    And user click on find a store
    Then user change country to "15185 Preston Rd Frisco" "39216" for pickup
#    And user search for pickup store "39216" address

  @DIGIX-T13519 # Blocked due Defect.  This TC is not fully completed. Validation part is pending
  Scenario Outline: @CANOWV2-T13519 Verify Address fields - validate optional/mandatory fields and error messages in address details screen

#    Given the user logs in the app using "<mobileNumber>"
    Given the user logs in with "<mobileNumber>"
    Then user tap address chevron and selects "delivery" option
    And user search for "39216" delivery address in Order option page
    And the user waits for "30" seconds
    And user select "House" label from Address Details page
    And user validate save address button

    And user enter value "The Harper" in building type for "House"

    And user select "Apartment" label from Address Details page
    And user enter value "The Harper" in building type for "Apartment"
    And user select "Office" label from Address Details page
    And user enter value "The Harper" in building type for "Office"
    And user select "Home" label from Address Details page
    And user select "Work" label from Address Details page
    And user enter value "The Harper" in building type for "Custom"

    Examples:
      | mobileNumber |
      | 5550005970 |


