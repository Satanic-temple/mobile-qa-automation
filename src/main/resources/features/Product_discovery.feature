@productDiscovery @FullTestSuiteRun

#   This feature file has new test cases created for Jan release at bottom with tag name '@ProductDiscoveryMissedScope'
#   Please use this tag if wants to run only Jan Release test cases

Feature: Product Discovery

  @DIGIX-T1803 @ParallelTesting @prodrereun
  Scenario Outline:DIGIX-T1803-[CA][Delivery][Product Discovery] Place a Convenience order by  adding Single product(s) from [Upsell page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Grocery" subcategory
    When the user taps on category "Pantry"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then user add 1 product on  upsell screen
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001004 |

  @DIGIX-T1804 @prodnewbuild
  Scenario Outline: DIGIX-T1804_[CA][Delivery][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Upsell page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "33036"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then user add 2 product on  upsell screen through PDP page
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550001005   |

  @DIGIX-T1806
  Scenario Outline:DIGIX-T1806_[CA][Delivery][Product Discovery] Place a Convenience order by adding the single product from [Core Category]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Grocery" subcategory
    When the user taps on category "Pantry"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001007 |

  @DIGIX-T1807
  Scenario Outline:DIGIX-T1807 [CA][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Core Sub category > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Grocery" subcategory
    When the user taps on category "Pantry"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001008 |

  @DIGIX-T1810
  Scenario Outline: DIGIX-T1810 [CA][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Core Sub Category > Product Details page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    Then user select "Grocery" subcategory
    When the user taps on category "Noodles & Soup"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550001009   |

#  This test case is applicable only for 7Now Application
  @DIGIX-T1811 @prodrereun @prodnewbuild
  Scenario Outline: DIGIX-T1811 [CA][Delivery][Product Discovery] Place a Convenience order by adding Single product from the [Global Footer > Offers Tab > Deals]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "38463"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the adds products 1 from PDP page
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550001010   |

  @DIGIX-T1812
  Scenario Outline: DIGIX-T1812_[CA][Delivery][Product Discovery] Place a Convenience order by adding Single product from the [Home page Merch Enabled Category - Best Sellers]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    Then user clicks on "convenience" Category
    When the user taps on category "Best Sellers"
    #When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550001011   |

  @DIGIX-T1821
  Scenario Outline:DIGIX-T1821_[CA][Pickup][Product Discovery] Place a Convenience order by adding the Single Product(s) from [Core sub Category > Product Details page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "32107"
    Then user clicks on "convenience" Category
    Then user select "Ice Creams" subcategory
    When the user taps on category "Single Serve"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001016 |

  @DIGIX-T1822
  Scenario Outline:DIGIX-T1822_[CA][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from the [Home page Merch Enabled Category - Gold Pass Exclusive Deals]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "32107"
    When the user taps on category "Deals"
    And the user the add 2 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550001017   |

  @DIGIX-T1823 @prodrereun @7NOrderDetails
  Scenario Outline: DIGIX-T1823 [CA][Delivery][Product Discovery]  Place a Convenience order by  adding  Single product(s) from the [Order History(Reorder)]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "32107"
    And user is navigated to user profile screen
    And user reorder products from order history
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550001018   |

  @DIGIX-T1507
  Scenario Outline: DIGIX-T1507_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Home page Merch Enabled Category - Best Sellers]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002795 |

  @DIGIX-T1508
  Scenario Outline: DIGIX-T1508_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from the [Home page Merch Enabled category - Best Sellers]
    Given the user logs in with "<mobileNumber>"
    And user select the pickup store "38463"
    And the user adds any 2 products in the cart from HOME > "Best Sellers"
    And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      |5550009624  |

  @DIGIX-T1509 @prodrereun
  Scenario Outline: DIGIX-T1509_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Home page Merch Enabled Category - Gold Pass Exclusive Deals]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    And the user adds any 1 products in the cart from HOME > "Gold Pass Exclusive Deals"
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002651 |

  @DIGIX-T1510
  Scenario Outline: DIGIX-T1510_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from the [Home page Merch Enabled Category - Gold Pass Exclusive Deals]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    And the user adds any 2 products in the cart from HOME > "Gold Pass Exclusive Deals"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006577 |

  @DIGIX-T1511
  Scenario Outline: DIGIX-T1511_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Dynamic Category - Recently Bought]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    And the user adds any 1 products in the cart from HOME > "Recently Bought Items"
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002080 |

  @DIGIX-T1512 @prodnewbuild
  Scenario Outline: DIGIX-T1512_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from the [Dynamic Category - Recently Bought]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "33006"
    And the user adds any 2 products in the cart from HOME > "Recently Bought Items"
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004955 |

  @DIGIX-T1520
  Scenario Outline: DIGIX-T1520_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from the [Product Details page of the Home page Merch Enabled Category - Best Sellers]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    When the user taps on category "Best Sellers"
    And the user the adds products 2 from PDP page
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550008137 |

  @DIGIX-T1521
  Scenario Outline: DIGIX-T1521_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Product Details page of the Home page Merch Enabled Category - Best Sellers]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    When the user taps on category "Best Sellers"
    And the user go to product 1
    And the user add product to cart
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006827 |

  @DIGIX-T1523
  Scenario Outline: DIGIX-T1523_[US][Pickup][Product Discovery] Place a Convenience pickup order by  adding Single product(s) from the Product Display page of  Dynamic Category Gold Pass Exclusive Deals
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "33006"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user go to product 1
    And the user add product to cart
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002718 |

  @DIGIX-T1524
  Scenario Outline: DIGIX-T1524_[US][Pickup][Product Discovery] Place a Convenience pickup order by  adding Multiple product(s) from the Product Display page of  Dynamic Category Gold Pass Exclusive Deals
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user the adds products 2 from PDP page
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006316 |

  @DIGIX-T1525 @prodnewbuild
  Scenario Outline: DIGIX-T1525_[US][Pickup][Product Discovery] Place a Convenience pickup order by  adding Single product(s) from the Product Display page of Dynamic Category Recently Bought Items
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    When the user taps on category "Only At 7-Eleven"
    And the user the adds products 1 from PDP page
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550007299 |

  @DIGIX-T1526
  Scenario Outline: DIGIX-T1526_[US][Pickup][Product Discovery] Place a Convenience pickup order by  adding multiple product(s) from the Product Display page of Dynamic Category Recently Bought Items
    Given the user logs in with "<mobileNumber>"
    And user select the pickup store "38463"
    When the user taps on category "Recently Bought Items"
    And the user the adds products 2 from PDP page
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006384 |

  @DIGIX-T1532
  Scenario Outline: DIGIX-T1532_Registered User Placing a Convenience pickup order by  adding Single product(s) from the Product list page of Dynamic Category Best Sellers
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "33006"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000510 |

  @DIGIX-T1533
  Scenario Outline: DIGIX-T1533_Registered User Placing a Convenience pickup order by adding Multiple product(s) from the Product list page of Dynamic Category Best Sellers
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    When the user taps on category "Best Sellers"
    And the user the add 2 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002142 |

  @DIGIX-T1534
  Scenario Outline: DIGIX-T1534_7ElevenRegistered User Placing a Convenience pickup order by  adding Single product(s) from the Product list page of  Dynamic Category Gold Pass Exclusive Deals
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006000 |

  @DIGIX-T1535
  Scenario Outline: DIGIX-T1535_7Eleven Registered User Placing a Convenience pickup order by  adding Multiple product(s) from the Product list page of Dynamic Category Gold Pass Exclusive Deals
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "39216"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user the add 2 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002401 |

  @DIGIX-T1536
  Scenario Outline: DIGIX-T1536_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from [Dynamic Category - Recently Bought > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Recently Bought Items"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009987 |

  @DIGIX-T1537 @prodnewbuild
  Scenario Outline: DIGIX-T1537_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from [Dynamic Category - Recently Bought > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Only At 7-Eleven"
    And the user the add 2 product from PLP
    And the user verifies that 2 product added on View Cart button
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001074 |

  @DIGIX-T1515
  Scenario Outline: DIGIX-T1515_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Home page Merch Enabled Category - Breakfast All Day]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user adds any 1 products in the cart from HOME > "Breakfast All Day"
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    And the user waits for "5" seconds
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006001 |

  @DIGIX-T1516
  Scenario Outline: DIGIX-T1516_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from the [Home page Merch Enabled Category - Breakfast All Day]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And the user adds any 2 products in the cart from HOME > "Breakfast All Day"
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      |5550001178  |

  @DIGIX-T1530 @prodnewbuild
  Scenario Outline: DIGIX-T1530_7NOW Registered User Placing a Convenience pickup order by adding the Multiple product(s) from the Product Display page of the Dynamic Category - Breakfast All Day
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Breakfast All Day"
    And the user the adds products 2 from PDP page
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550008907 |

  @DIGIX-T1529
  Scenario Outline: DIGIX-T1529_7-eleven Registered User Placing a Convenience pickup order by adding the Single product(s) from the Product Display page of the Dynamic Category - Breakfast All Day
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Breakfast All Day"
    And the user go to product 1
    And the user add product to cart
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550007470 |

  @DIGIX-T1540
  Scenario Outline: DIGIX-T1540_[US][Pickup][Product Discovery] Place a Convenience order by  adding the Single  product(s) from [Home page Merch Enabled  Category - Breakfast All Day > Product List page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Breakfast All Day"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006002 |

  @DIGIX-T1541 @prodrereun
  Scenario Outline: DIGIX-T1541_[US][Pickup][Product Discovery] Place a Convenience order by  adding the Multiple product(s) from [Home page Merch Enabled  Category - Breakfast All Day > Product List page]   Given The app is launched
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    When the user taps on category "Breakfast All Day"
    And the user the add 2 product from PLP
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550003464 |

  @DIGIX-T1513
  Scenario Outline: DIGIX-T1513_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from the [Home page Merch Enabled Category - Deals & Top Sellers]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    And the user waits for "5" seconds
    And the user adds any 1 products in the cart from HOME > "Deals"
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000323 |

  @DIGIX-T1514
  Scenario Outline: DIGIX-T1514_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from the [Home page Merch Enabled Category - Deals & Top Sellers]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    And the user waits for "5" seconds
    And the user adds any 2 products in the cart from HOME > "Deals"
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009721  |

  @DIGIX-T1528
  Scenario Outline: DIGIX-T1528_7-eleven Registered User Placing a Convenience pickup order by adding the Multiple product(s) from the Product Display page of the Dynamic Category - Deals & Top Sellers
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    When the user taps on category "Deals"
    And the user the adds products 2 from PDP page
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009739 |

  @DIGIX-T1527
  Scenario Outline: DIGIX-T1527_7-eleven Registered User Placing a Convenience pickup order by adding the Single product(s) from the Product Display page of the Dynamic Category - Deals & Top Sellers
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Deals"
    And the user go to product 1
    And the user add product to cart
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004800 |

  @DIGIX-T1538
  Scenario Outline: DIGIX-T1538_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home page Merch Enabled Category - Deals & Top Sellers > Product List page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004706 |

  @DIGIX-T1539
  Scenario Outline: DIGIX-T1539_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from [Home page Merch Enabled Category - Deals & Top Sellers > Product List page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    When the user taps on category "Deals"
    And the user the add 2 product from PLP
    And the user navigates to cart screen
    And the user waits for "5" seconds
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550003006   |

  @DIGIX-T1449 @ParallelTesting
  Scenario Outline: DIGIX-T1449_[US][Pickup][Product Discovery] Place a Convenience order by adding the single product from [Core Category - Fresh Food]
    Given the user logs in the app
#    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user adds any 1 products in the cart from HOME > "Desserts"
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550005790 |

  @DIGIX-T1455 @ParallelTesting
  Scenario Outline: DIGIX-T1455_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple product(s) from [Core Category - Fresh Food]
    Given the user logs in the app
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user adds any 2 products in the cart from HOME > "Desserts"
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000510 |

  @DIGIX-T1467 @ParallelTesting @final7nowIos
  Scenario Outline: DIGIX-T1467_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Core Category > Product Detail Page]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user add 1 product from PDP convenience category page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009664 |

  @DIGIX-T1469 @ParallelTesting
  Scenario Outline: DIGIX-T1469_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Core Category > Product Detail Page ]
    Given the user logs in with "<mobileNumber>"
    Then  user select the pickup store "38463"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    And the user add 2 product from PDP convenience category page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009648 |

  @DIGIX-T1480 @ParallelTesting
  Scenario Outline: DIGIX-T1480_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product from [Core sub Category_1 > Product List Page]
    Given the user logs in the app
    Then  user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000767 |

  @DIGIX-T1482 @ParallelTesting
  Scenario Outline: DIGIX-T1482_[US][Pickup][Product Discovery] Place a Convenience order by adding multiple product(s) from [Core sub Category_1 > Product List Page]
    Given the user logs in the app
    Then  user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user the add 3 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000228 |

  @DIGIX-T1483 @ParallelTesting
  Scenario Outline:DIGIX-T1483_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Core sub Category_2 > Product List Page]
    Given the user logs in the app
    Then  user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Desserts"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550005562  |

  @DIGIX-T1484 @ParallelTesting
  Scenario Outline: DIGIX-T1484_[US][Pickup][Product Discovery] Place a Convenience order by adding multiple product(s) from [Core sub Category_2 > Product List Page]
    Given the user logs in the app
    Then  user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Desserts"
    And the user the add 3 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004513 |

  @DIGIX-T1496 @ParallelTesting @prodnewbuild
  Scenario Outline: DIGIX-T1496_7-eleven Registered User Placing a Convenience pickup order by adding the Single Product(s) from the Product Display page of convenience sub Category - Fresh Food -> Desserts
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Desserts"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber|
      |  5550008081 |

  @DIGIX-T1497 @ParallelTesting @prodnewbuild
  Scenario Outline: DIGIX-T1497_7-eleven Registered User Placing a Convenience pickup order by adding the Multiple Product(s) from the Product Display page of convenience sub Category - Fresh Food -> Desserts
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Desserts"
    And the user the adds products 2 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550007279   |

  @DIGIX-T1494 @ParallelTesting @prodnewbuild
  Scenario Outline: DIGIX-T1494_7-eleven Registered User Placing a Convenience pickup order by adding the Single product(s) from the Product Display page of convenience sub Category - Fresh Food -> Pizza
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber|
      |  5550009447 |

  @DIGIX-T1495 @ParallelTesting @prodnewbuild
  Scenario Outline: DIGIX-T1495_7-eleven Registered User Placing a Convenience pickup order by adding the Multiple product(s) from the Product Display page of convenience sub Category - Fresh Food -> Pizza
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Pizza"
    And the user the adds products 2 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber|
      |  5550008978 |


    #Shamim test cases
    #################################################################################
  @DIGIX-T1485 @ParallelTesting @prodrereun @final7nowIos
  Scenario Outline:DIGIX-T1485_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Core sub Category_3 > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Breakfast"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006530 |

  @DIGIX-T1486 @ParallelTesting
  Scenario Outline:DIGIX-T1486_[US][Pickup][Product Discovery] Place a Convenience order by adding multiple product(s) from [Core sub Category_3 > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Breakfast"
    And the user the add 3 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001528 |

  @DIGIX-T1487 @ParallelTesting @prodnewbuild
  Scenario Outline:DIGIX-T1487_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Core sub Category_4 > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fruits & Veggies"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550005110 |

  @DIGIX-T1488 @ParallelTesting
  Scenario Outline:DIGIX-T1488_[US][Pickup][Product Discovery] Place a Convenience order by adding multiple product(s) from [Core sub Category_4 > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fruits & Veggies"
    And the user the add 2 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006003 |


  @DIGIX-T1489 @ParallelTesting @prodnewbuild
  Scenario Outline:DIGIX-T1489_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Core sub Category_5 > Product List Page]
    Given the user logs in the app
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fresh Bakery"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006065 |


  @DIGIX-T1490 @prodrereun
  Scenario Outline:DIGIX-T1490_[US][Pickup][Product Discovery] Place a Convenience order by adding multiple product(s) from [Core sub Category_5 > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fresh Bakery"
    And the user the add 2 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550003480 |

  @DIGIX-T1498 @ParallelTesting
  Scenario Outline:DIGIX-T1498_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single Product(s) from [Core sub Category_3 > Product Details Page]
    Given the user logs in the app
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Breakfast"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006024 |

  @DIGIX-T1499 @ParallelTesting @prodrereun @prodnewbuild
  Scenario Outline:DIGIX-T1499_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple Product(s) from [Core sub Category_3 > Product Details Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Breakfast"
    And the user the adds products 2 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001741 |

  @DIGIX-T1500 @ParallelTesting @prodnewbuild
  Scenario Outline:DIGIX-T1500_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single Product(s) from [Core sub Category_4 > Product Details Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550008557 |

  @DIGIX-T1501 @ParallelTesting @prodnewbuild
  Scenario Outline:DIGIX-T1501_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple Product(s) from [Core sub Category_4 > Product Details Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Desserts"
    And the user the adds products 3 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000696 |

  @DIGIX-T1502
  Scenario Outline:DIGIX-T1502_[US][Pickup][Product Discovery] Place a Convenience order by adding the Single Product(s) from [Core sub Category_5 > Product Details Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fresh Bakery"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000661 |

  @DIGIX-T1503 @ParallelTesting @prodrereun @final7nowIos
  Scenario Outline:DIGIX-T1503_[US][Pickup][Product Discovery] Place a Convenience order by adding the Multiple Product(s) from [Core sub Category_5 > Product Details Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fresh Bakery"
    And the user the adds products 2 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004661 |


  @DIGIX-T1543 @ParalleTesting @prodnewbuild
  Scenario Outline:DIGIX-T1543_[US][Pickup][Product Discovery] Place a Convenience order by  adding Single product(s) from [Upsell page]
    Given the user logs in with "<mobileNumber>"
#    And user change the pickup address to "39216"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then user add 1 product on  upsell screen
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006326 |

  @DIGIX-T1544 @ParallelTesting @prodnewbuild
  Scenario Outline:DIGIX-T1544_[US][Pickup][Product Discovery] Place a Convenience order by  adding Multiple product(s) from [Upsell page]
    Given the user logs in the app
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then user add 2 product on  upsell screen
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009156 |

  @DIGIX-T1545 @ParallelTesting @prodnewbuild
  Scenario Outline:DIGIX-T1545_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Upsell page > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    And user select the pickup store "39216"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then user add 1 product on  upsell screen through PDP page
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002026 |

  @DIGIX-T1546 @ParallelTesting @prodnewbuild
  Scenario Outline:DIGIX-T1546_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Upsell page > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then user add 2 product on  upsell screen through PDP page
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550008486 |


  @DIGIX-T1582 @prodnewbuild
  Scenario Outline: DIGIX-T1582_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Dynamic Category - Recently Bought > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then  user select the delivery address "41940"
    When the user taps on category "Only At 7-Eleven"
    And the user the adds products 1 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      |5550003185|

  @DIGIX-T1583 @prodnewbuild
  Scenario Outline: DIGIX-T1583_[US][Delivery][Product Discovery] Place a Convenience order by adding the Multiple product(s) from [Dynamic Category - Recently Bought > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then  user select the delivery address "41940"
    When the user taps on category "Recently Bought Items"
    And the user the adds products 2 from PDP page
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      |5550000485|

  @DIGIX-T1720 @prodrereun
  Scenario Outline: DIGIX-T1720_[US][Delivery][Product Discovery] Place a Convenience order to validate [Maximum Basket Subtotal]
    Given the user logs in with "<mobileNumber>"
    Then  user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    Then user swipe and add 1 "Large Pizza - Ultimate Pepperoni" product from "Pizza"
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 50
    Then the user validates Order limit reached
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006004 |


  @DIGIX-T1584 @prodnewbuild
  Scenario Outline: DIGIX-T1584_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Breakfast All Day > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    When the user taps on category "Breakfast All Day"
    And the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550008693 |


  @DIGIX-T1625
  Scenario Outline: DIGIX-T1625-[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Merch Enabled Category - Gold Pass Exclusive Deals > Product List Page
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550005923 |

  @DIGIX-T1705
  Scenario Outline: DIGIX-T1705_[US][Delivery][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Upsell page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then user add 2 product on  upsell screen
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009151 |


  @DIGIX-T1706
  Scenario Outline:DIGIX-T1706_[US][Delivery][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Upsell page > Product Details page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Drinks" subcategory
    When the user taps on category "Energy"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then user add 2 product on  upsell screen through PDP page
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550000565 |


  @DIGIX-T1718  @HomeCoreCategories_OrderPlacement @prodnewbuild @final7nowIos
  Scenario Outline:DIGIX-T1718_[US][Delivery][Product Discovery] Place a Convenience order to validate [Maximum Quantity Limit]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    And user swipe and add 1 'Steak & Cheese Taquito' product from 'Hot Bites'
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user update the product quantity to 51
    Then user validates cart capacity reached for number of items that can be added
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006006 |

  @DIGIX-T1586  @HomeCoreCategories_OrderPlacement
  Scenario Outline:DIGIX-T1586_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Breakfast All Day > Product Details Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    When the user taps on category "Breakfast All Day"
    And the user the adds products 1 from PDP page
    #And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      |   5550002071 |

  @DIGIX-T1587 @prodrereun
  Scenario Outline:DIGIX-T1587_[US][Delivery][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Home Page Merch Enabled Category - Breakfast All Day > Product Details Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    When the user taps on category "Breakfast All Day"
    And the user the adds products 2 from PDP page
    #And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550009422 |


  @DIGIX-T1682
  Scenario Outline: DIGIX-T1682_[US][Delivery][Product Discovery] Place a Convenience order by adding Single Product from [Core sub Category_1 > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the adds products 1 from PDP page

    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550001584 |

  @DIGIX-T1684
  Scenario Outline:DIGIX-T1684_ [US][Delivery][Product Discovery] Place a Convenience order by adding the Single Product(s) from [Core sub Category_2 > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Desserts"
    And the user the adds products 1 from PDP page

    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550002217 |


  @DIGIX-T1686 @prodnewbuild
  Scenario Outline: DIGIX-T1686_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single Product from [Core sub Category_4 > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Fruits & Veggies"
    And the user taps on specific product by name "Banana"
    And the user taps on add to cart on PDP

    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006402 |


  @DIGIX-T1707
  Scenario Outline: DIGIX-T1707_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Recent Search Results]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    And User search for "Chips" by using search type "Recent"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004927 |


  @DIGIX-T1708
  Scenario Outline: DIGIX-T1708_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Popular Search Results]
    Given The app is launched
    And the user deletes the existing cart for "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page
    Then user select the delivery address "39216"
    And User search for "Chips" by using search type "Popular"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550000755   |

  @DIGIX-T1578
  Scenario Outline: DIGIX-T1578_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Best Sellers > Product Details page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    When the user taps on category "Best Sellers"
    And the user the adds products 1 from PDP page
  #  And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550004687 |

  @DIGIX-T1618
  Scenario Outline:DIGIX-T1618-[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Best Sellers > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    When the user taps on category "Best Sellers"
    And the user the add 1 product from PLP
   # And the user verifies that 1 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550008776 |

  @DIGIX-T1701
  Scenario Outline:DIGIX-T1701_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single Product from [Core sub Category_5 > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the adds products 1 from PDP page

    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550005070 |

  @DIGIX-T1702 @prodnewbuild
  Scenario Outline: DIGIX-T1702_[US][Delivery][Product Discovery] Place a Convenience order by adding the Multiple Product(s) from [Core sub Category_5 > Product Detail page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the adds products 2 from PDP page
#    And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:

      |mobileNumber|
      | 5550007727 |

  @DIGIX-T1709 @prodrereun @7NOrderDetails
  Scenario Outline:DIGIX-T1709_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from the [Order Details (Reorder)]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    And user is navigated to user profile screen
    And user reorder products from order history
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550007335 |

#This test case is applicable only for 7Now Application
  @DIGIX-T1710 @prodrereun @prodnewbuild
  Scenario Outline:DIGIX-T1710_[US][Delivery][Product Discovery]  Place a Convenience order by  adding   Single product(s) from the [Global Footer - Offer tab - Deals]
    Given the user logs in with "<mobileNumber>"
    And user select the delivery address "38463"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the add 1 product from PLP

    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550006005   |

    #This test case is applicable only for 7Now Application
  @DIGIX-T1711 @prodrereun @prodnewbuild
  Scenario Outline: DIGIX-T1711_[US][Delivery][Product Discovery]  Place a Convenience order by  adding   Multiple product(s) from the [Global Footer - Offer tab - Deals]
    Given the user logs in with "<mobileNumber>"
    And user select the delivery address "38463"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the add 2 product from PLP
#    And the user verifies that 2 product added on View Cart button
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550005210   |


  @DIGIX-T1703 @prodnewbuild
  Scenario Outline:DIGIX-T1703_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Upsell page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then user add 1 product on  upsell screen
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550006172 |

  @DIGIX-T1704 @prodnewbuild
  Scenario Outline:DIGIX-T1704_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Upsell page > Product Details page]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    Then user select "Fresh Food" subcategory
    When the user taps on category "Small Bites & Meals"
    And the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    Then user add 1 product on  upsell screen through PDP page
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550006323   |

  @DIGIX-T1719 @prodnewbuild @final7nowIos
  Scenario Outline:DIGIX-T1719_[US][Delivery][Product Discovery] Place a Convenience order to validate [Maximum Unique Products Allowed
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    Then user select "Candy" subcategory
    When the user taps on category "Chocolate"
    And the user the add 41 product from PLP
    Then user validates count on view cart button
    Then user verifies Cart capacity reached screen
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      |mobileNumber|
      | 5550007776 |

  @DIGIX-T1657 @prodnewbuild
  Scenario Outline: DIGIX-T1657_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Merch Enabled Category - Best Sellers]
    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "41940"
    And the user adds any 1 products in the cart from HOME > "Best Sellers"

    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550009052   |

  @DIGIX-T1658 @prodnewbuild
  Scenario: DIGIX-T1658_[US][Delivery][Product Discovery] Place a Convenience order by adding the Multiple product(s) from [Home Page Merch Enabled Category - Best Sellers]
    Given the user logs in the app
    Then user select the delivery address "41940"
    When the user taps on category "Best Sellers"
    And the user the add 2 product from PLP
#    And the user verifies that 2 product added on View Cart button
    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1661 @prodnewbuild
  Scenario: DIGIX-T1661_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Dynamic Category - Recently Bought]
    Given the user logs in the app
    Then user select the delivery address "41940"
    And the user adds any 1 products in the cart from HOME > "What's New"

    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1652 @prodnewbuild
  Scenario: DIGIX-T1652_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Dynamic Category - Recently Bought > Product List Page]
    Given the user logs in the app
    Then user select the delivery address "41940"
    And the user taps on category "Only At 7-Eleven"
    And the user the add 1 product from PLP

    And the user taps on view cart button
    And verify user is on the cart page
    And user validate details for Cart screen
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1580 @prodnewbuild
  Scenario: DIGIX-T1580_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Merch Enabled Category - Gold Pass Exclusive Deals > Product Details page]
    Given the user logs in the app
    Then user update the delivery address "41940"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user the add 1 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1581 @prodnewbuild
  Scenario: DIGIX-T1581_[US][Delivery][Product Discovery] Place a Convenience order by adding the Multiple product(s) from [Home Page Merch Enabled Category - Gold Pass Exclusive Deals > Product Details page]
    Given the user logs in the app
#    Then user navigates to order tab
    Then user update the delivery address "41940"
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user the add 2 product from PLP
    And the user navigates to cart screen
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


#  This test case is applicable only for 7Now Application
  @DIGIX-T1714 @prodrereun @prodnewbuild
  Scenario: DIGIX-T1714_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Global Footer - Deals > Product Details Page]
    Given the user logs in the app
    And user select the delivery address "38463"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the adds products 1 from PDP page
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  #This test case is applicable only for 7Now Application
  @DIGIX-T1715 @prodrereun @prodnewbuild
  Scenario: DIGIX-T1715_[US][Delivery][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Global Footer - Deals > Product Details Page]
    Given the user logs in the app
    And user select the delivery address "38463"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the adds products 1 from PDP page
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1716 @prodnewbuild
  Scenario: DIGIX-T1716_[US][Delivery][Product Discovery] Place a Convenience order by adding Multiple product(s) from the [Global Footer - Carts Tab -> View Cart]
    Given the user logs in the app
    Then user select the delivery address "38463"
    And user searches for "Chips"
    And the user waits for "5" seconds
    And the user the add 2 product from PLP
    And the user waits for "5" seconds
    And User go the cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1712 @prodnewbuild
  Scenario: DIGIX-T1712_[US][Delivery][Product Discovery] Place a Convenience Order by adding Single product(s) from the [Global Footer - Carts Tab -> View Cart]
    Given the user logs in the app
    Then user select the delivery address "41940"
    And User search for "Chips" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 2 product from PLP
    And the user waits for "5" seconds
    And User go the cart screen
    And verify user is on the cart page
    And User adds products from cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1659
  Scenario:DIGIX-T1659_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Merch Enabled Category - Gold Pass Exclusive Deals]
    Given the user logs in the app
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    When the user taps on category "Gold Pass Exclusive Deals"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1665
  Scenario:DIGIX-T1665_[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Breakfast All Day]
    Given the user logs in the app
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
    When the user taps on category "Breakfast All Day"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1663 @prodrereun @prodnewbuild
  Scenario:DIGIX-T1663_[US][Delivery][Product Discovery] Place a Convenience order by adding the Single product(s) from [Home Page Merch Enabled Category - Deals & Top Sellers]
    Given the user logs in the app
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1664 @prodnewbuild
  Scenario:DIGIX-T1664_[US][Delivery][Product Discovery] Place a Convenience order by adding the Multiple product(s) from [Home Page Merch Enabled Category - Deals & Top Sellers]
    Given the user logs in the app
    Then user select the delivery address "39216"
    Then user clicks on "convenience" Category
    When the user taps on category "Deals"
#    Then user scroll to what's new
    And the user the add 2 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1620 @prodnewbuild
  Scenario:DIGIX-T1620-[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Deals & Top Sellers > Product Display page]
    Given the user logs in the app
    Then user select the pickup store "39216"
    Then user clicks on "convenience" Category
    When the user taps on category "Deals"
#    Then user scroll to what's new
    When the user taps on category "Deals"
    And the user the adds products 1 from PDP page
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen




  @DIGIX-T1622 @prodnewbuild
  Scenario:DIGIX-T1622-[US][Delivery][Product Discovery] Place a Convenience order by adding Single product(s) from [Home Page Merch Enabled Category - Deals & Top Sellers > Product List page]
    Given the user logs in the app
    Then user select the delivery address "41940"
    Then user clicks on "convenience" Category
#    Then user scroll to what's new
    When the user taps on category "Deals"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen



  @DIGIX-T1820 @prodnewbuild
  Scenario Outline:DIGIX-T1820_[CA][Pickup][Product Discovery] Place a Convenience order by adding Single product from of [Core sub Category > Product List Page]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "32107"
    Then user clicks on "convenience" Category
    Then user select "Beverages" subcategory
    When the user taps on category "Coffee"
    And the user the add 1 product from PLP
    And the user click on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    And verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550001015   |

  @DIGIX-T1547 @prodnewbuild
  Scenario: DIGIX-T1547_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Search Results by Keyword Search]
    Given the user logs in the app
    And user select the pickup store "39216"
    And User search for "Drinks" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1548
  Scenario: DIGIX-T1548_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Search Results by Keyword Search]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Chips" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 2 product from PLP
    And the user waits for "5" seconds
    And the user taps on view cart button
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1549 @prodrereun
  Scenario: DIGIX-T1549_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Keyword search > Product Details Page]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Pizza" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the adds products 1 from PDP page
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1550
  Scenario: DIGIX-T1550_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Keyword search > Product Details Page]
    Given the user logs in the app
    And user select the pickup store "39216"
    And User search for "Chips" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the adds products 2 from PDP page
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1551 @ParallelTesting @prodnewbuild
  Scenario: DIGIX-T1551_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Recent Search Results]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Chips" by using search type "Recent"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1552 @ParallelTesting
  Scenario: DIGIX-T1552_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Recent Search Results]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Chips" by using search type "Recent"
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1553 @ParallelTesting @prodnewbuild
  Scenario: DIGIX-T1553_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Popular Search Results]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And User search for "Chips" by using search type "Popular"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1554
  Scenario: DIGIX-T1554_[[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Popular Search Results]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And the user waits for "5" seconds
    And User search for "Chips" by using search type "Popular"
    And the user the add 2 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  @DIGIX-T1555 @prodrereun @7NOrderDetails
  Scenario Outline: DIGIX-T1555_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from the [Order Details (Reorder)]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "38463"
    And user is navigated to user profile screen
    And user reorder products from order history
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550007456   |

  #This test case is applicable only for 7Now Application
  @DIGIX-T1556 @prodrereun @prodnewbuild
  Scenario: DIGIX-T1556_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from the [Global Footer > Offers Tab > Deals]
    Given the user logs in the app
    Then user select the pickup store "41940"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  #This test case is applicable only for 7Now Application
  @DIGIX-T1557 @prodrereun @prodnewbuild
  Scenario Outline: DIGIX-T1557_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from the [Global Footer > Offers Tab > Deals]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "41940"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the add 2 product from PLP
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen

    Examples:
      |mobileNumber|
      | 5550006007 |

  #This test case is applicable only for 7Now Application
  @DIGIX-T1558 @ParallelTesting @prodrereun @prodnewbuild
  Scenario: DIGIX-T1558_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from [Global Footer - Deals > Product Details Page]
    Given the user logs in the app
    Then user select the pickup store "41940"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the adds products 1 from PDP page
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  #This test case is applicable only for 7Now Application
  @DIGIX-T1559 @ParallelTesting @prodrereun @prodnewbuild
  Scenario: DIGIX-T1559_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from [Global Footer - Deals > Product Details Page]
    Given the user logs in the app
    Then user select the pickup store "41940"
    And User adds products from offers page
    And the user waits for "5" seconds
    And the user the adds products 1 from PDP page
    And the user waits for "5" seconds
    And the user taps on view cart button
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  #Only for conv flow
  @DIGIX-T1560
  Scenario: DIGIX-T1560_[US][Pickup][Product Discovery] Place a Convenience order by adding Single product(s) from the [Global Footer - Carts Tab -> Shop Now]
    Given the user logs in the app
    Then user select the pickup store "39216"
    And user searches for "Chips"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user waits for "5" seconds
    And User go the cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen


  #Only for conv flow

  @DIGIX-T1561 @ParallelTesting @prodnewbuild
  Scenario Outline: DIGIX-T1561_[US][Pickup][Product Discovery] Place a Convenience order by adding Multiple product(s) from the [Global Footer - Carts Tab -> Shop Now]
    Given the user logs in with "<mobileNumber>"
    Then user select the pickup store "39216"
    And user searches for "Chips"
    And the user waits for "5" seconds
    And the user the add 2 product from PLP
    And the user waits for "5" seconds
    And User go the cart screen
    And verify user is on the cart page
    And user taps on continue to checkout button
    Then verify Last chance before checkout screen
    And user is navigated to checkout screen
    Examples:
      | mobileNumber |
      | 5550004746   |
# *******New development_Jan release_Missed scope test cases*******
#  Kalpana

  @DIGIX-T3726 @ProductDiscoveryMissedScope
  Scenario Outline: DIGIX-T3726_Verify that user should not see Products with tag "Unavailable" in the given Unified Address
    Given the user logs in with "<mobileNumber>"
    #Then user select the delivery address "34997"
    When the user taps on category "Best Sellers"
    Then user verify text "Unavailable" is not displayed
    Then click on back button from category "Best Sellers"
    When the user taps on category "Deals"
    Then user verify text "Unavailable" is not displayed

    Examples:
      |mobileNumber|
      | 5550003813 |

#  Set the address as "1850 W Glendale, Phoenix, AZ" - Store ID 26085 and category as 'Beer & Seltzer'
  @DIGIX-T3723  @ProductDiscoveryMissedScope
  Scenario Outline: DIGIX-T3723_Verify that user is able to find the Products with tag "Alcohol Restricted Area" for Alcohol products
#    Given the user logs in with "<mobileNumber>"

    Given The app is launched
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>"
    Then verify user is on the home page

    Then user select the delivery address "26085"
    And User search for "Beer & Seltzer" by using search type "Keyword"
    And the user waits for "5" seconds
    Then user verify text "Delivery Restricted" is displayed
    And the user navigates to PDP page for 1 product
    And verify Add to Cart button is not available to proceed with checkout

    Examples:
      |mobileNumber|
      | 5550003814 |


# For below test case  @DIGIX-T3722, the mentioned location settings needs to be followed
# **************************************************************************************
#  Set the address as "7740 Bruton Smith Blvd, Concord, NC 28027, USA" or "7730 Bruton Smith Blvd, Concord" - Store ID 35550 and category as 'Beer & Seltzer'

#   Use below lines in Drivers.java file-> createBSIOSDriver and createBSAndroidDriver functions
#  --------------------------------------
#  options.setCapability("browserstack.timezone", "New_York");

#   Use below lines in browserstack.yml file
#  --------------------------------------
#  bstack:options:
#  timezone: "America/New_York"

  @DIGIX-T3722 @ProductDiscoveryMissedScope @prodnewbuild
  Scenario Outline: DIGIX-T3722_Verify that user is able to find the Products with tag "Limited Sale Hours" for Alcohol products
    And the user logs in the app
  #    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "35550"
    And user kills app
    And user relaunch app
    Then user login to app if login screen appeared
    And user select order tab as needed
    Then user clicks on "convenience" Category
    Then user select "Beer & Seltzer" subcategory
    And the user waits for "5" seconds
    Then user verify text "Limited Sale Hours" is displayed

    Examples:
      |mobileNumber|
      | 5550003815 |

#  Harshvardhan

  @DIGIX-T3728 @ProductDiscoveryMissedScope @prodnewbuild
  Scenario:DIGIX-T3728_Verify that user should not see Tobacco Products when the store is hidden/not show
    Given The app is launched
    Given the user logs in the app
#    Then the user deletes the existing cart for "<mobileNumber>"
#    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
    And user update the delivery address for "216 Woodlark Trail , Dallas, TX"
    And the user search for "Cigar"
    And the user validates "NO RESULTS FOUND" text is present on the screen
    And back arrow is clicked
    And user checks for tobacco in the category list

  @DIGIX-T3721 @ProductDiscoveryMissedScope @prodnewbuild
  Scenario: DIGIX-T3721_Verify that user is able to find the Products with Promotions(Buy3 Get1 free) in the given Unified Address
    Given the user logs in the app
  #    Given the user logs in with "<mobileNumber>"
    And verify user is on the home page
#    And user update the delivery address for "1900 Lake Fountain Drive , Orlando , FL "
#    And the user search for "Sprite Winter Spiced"
    And the user search for "Sprite 1L"
    And the user the add 1 product from PLP
    Then the user taps on view cart button
    Then user update the product quantity to 4 in Cart
    And the user click on view cart button
    And user checks the price is applied for three products when added four


#  //Dinesh

  @DIGIX-T3720 @ProductDiscoveryMissedScope @prodnewbuild
  Scenario: DIGIX-T3720_Verify that user is able to find the Products with Promotions(Buy1 Get1) in the given Unified Address
    And the user logs in the app
#    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "34997"
    And User search for "Snickers Bar 1.86oz" by using search type "Keyword"
    And the user waits for "5" seconds
    And the user the add 1 product from PLP
    And the user taps on view cart button
    And verify user is on the cart page
    And user update the product quantity to 2
    And user verify promo label "Buy1Get1" and price "1.59" for "Snickers Bar 1.86oz" product after promo applied

#    Examples:
#      |mobileNumber|
#      | 5550004350 |

  @DIGIX-T3724 @ProductDiscoveryMissedScope @prodnewbuild
  Scenario: DIGIX-T3724_Verify that user is able to find the Products with tag "Out of Stock" in the given Unified Address
    And the user logs in the app
#    Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "34997"
    And User search for "Totino's Pizza Rolls Pepperoni" by using search type "Keyword"
    And the user waits for "5" seconds
    Then user verify text "Out Of Stock" is displayed

#    Examples:
#      |mobileNumber|
#      | 5550004351 |

  @DIGIX-T3727 @ProductDiscoveryMissedScope @prodnewbuild
  Scenario: DIGIX-T3727_Verify that user is able to find the Products with tag "Sponsored" in the given Unified Address
    And the user logs in the app
#      Given the user logs in with "<mobileNumber>"
    Then user select the delivery address "34997"
    And User search for "Pizza" by using search type "Keyword"
    And the user waits for "5" seconds
    Then user verify text "Sponsored" is displayed

#    Examples:
#      |mobileNumber|
#      | 5550004352 |

  @DIGIX-T3725 @ProductDiscoveryMissedScope @prodnewbuild
  Scenario: DIGIX-T3725_Verify that user is able to find the Products with tag "GP Free Item" in the given Unified Address
    And the user logs in the app
  #    Given the user logs in with "<mobileNumber>"
    And user select the pickup store "39216"
    And user navigates to 7-Eleven tab
    And the user taps on category "Best Sellers"
    Then the user the add 1 product from PLP
    And the user taps on view cart button
    Then the user validates able for free item banner for student
    Then the user add free item "Extra Large Coffee - 7 Reserve Colombian 24oz" and validate it

#    Examples:
#      |mobileNumber|
#      | 5550004065 |




















