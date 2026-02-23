Feature:  Banner

  @DIGIX-T2519
  Scenario Outline: DIGIX-T2519_Validate Banner deep linking to Product Category[Home Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "Home" screen banner
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2520
  Scenario Outline: DIGIX-T2520_Validate Banner deeplinking to Product PDP[Home Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "Home" screen banner
    And the user add product to cart
    Then the user taps on cart tab
    #need to add validation like if product is not available then view cart button is disabled

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2521
  Scenario Outline: DIGIX-T2521_Validate Banner deep linking to Subscription[7-Eleven]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "Home" screen banner
    Then user click on "Subscribe Now"
    Then the user validates "7-Eleven Gold Pass™" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550001504   |


  @DIGIX-T2522
  Scenario Outline: DIGIX-T2522_Validate Banner deep linking to Promo category RAF[Home Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "Home" screen banner
    Then user validates Refer A Friend screen

    Examples:
      | mobileNumber |
      | 5550001504   |


  @DIGIX-T2526
  Scenario Outline: DIGIX-T2526_Validat Banner deeplink to Promo category[Home Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "Home" screen banner

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2529
  Scenario Outline: DIGIX-T2529_Validate Banner deep linking to RAF[MLP]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendies ToGo (7 Eleven)"
    And user clicks on "MLP" screen banner
    Then user validates Refer A Friend screen

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2532
  Scenario Outline: DIGIX-T2532_Validate Banner deep linking to Subscription [RLP]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user clicks on "RLP" screen banner
    Then user click on "Subscribe Now"
    Then the user validates "7-Eleven Gold Pass™" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2534
  Scenario Outline: DIGIX-T2534_Validate Banner deep linking to Subscription [Home Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "Home" screen banner
    Then user click on "Subscribe Now"
    Then the user validates "7-Eleven Gold Pass™" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550001504   |


  @DIGIX-T2535
  Scenario Outline: DIGIX-T2535_Validate Banner deeplinking to Dynamic Category[Home Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "Home" screen banner
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2536
  Scenario Outline: DIGIX-T2536_Validate Banner deeplinking to Product PDP[7-Eleven]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "7-Eleven" screen banner
    And the user add product to cart
    Then the user taps on cart tab
    #need to add validation like if product is not available then view cart button is disabled

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2537
  Scenario Outline: DIGIX-T2537_Validate Banner deep linking to Product Category[7-Eleven]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "7-Eleven" screen banner
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2538
  Scenario Outline: DIGIX-T2538_Validate Banner deeplinking to Dynamic Category[7- Eleven]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "7-Eleven" screen banner
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001504   |


  @DIGIX-T2539
  Scenario Outline: DIGIX-T2539_Validate Banner deeplinking to Promo Category[7- Eleven]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "7-Eleven" screen banner
    And the user the add 1 product from PLP
    And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And user validate details for Cart screen

    Examples:
      | mobileNumber |
      | 5550001504   |

  @DIGIX-T2542
  Scenario Outline: DIGIX-T2542_Validate Banner deep linking to RAF [7-Eleven]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    And user clicks on "7-Eleven" screen banner
    Then user validates Refer A Friend screen

    Examples:
      | mobileNumber |
      | 5550001504   |


  @DIGIX-T2572
  Scenario Outline: DIGIX-T2572_Validate Banner deep linking to Subscription[MLP]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And the user taps on restaurant "Chicken Tendies ToGo (7 Eleven)"
    And user clicks on "MLP" screen banner
    Then user click on "Subscribe Now"
    Then the user validates "7-Eleven Gold Pass™" text is present on the screen

    Examples:
      | mobileNumber |
      | 5550001504   |


  @DIGIX-T2564
  Scenario Outline: DIGIX-T2564_Validate Banner deep linking to Promo category RAF [RLP]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38077"
    Then the user taps on "Restaurants" icon in footer navigation bar
    And user clicks on "RLP" screen banner
    Then user validates Refer A Friend screen

    Examples:
      | mobileNumber |
      | 5550001504   |











