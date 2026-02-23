@Employee_Verification
Feature: Employee SpeedWay

  @DIGIX-T2900 @EmployeeSpeedWay @OctoberDevelopment
  Scenario Outline: DIGIX-T2900_[Speedway (Mega Menu)][Speedway Employees] - To validate whether Employee ID is verified successfully if user enters a valid EMP ID.
    Given The app is launched
    And user delinks the account for speedway app "<previousMobileNumber1>"
    And user delinks the account for speedway app "<previousMobileNumber3>"
    And user delinks the account for speedway app "<mobileNumber>"
    Then user delink empId using "<previousMobileNumber3>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Employee verification
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "2139797" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user is navigated to Employee verification
    Examples:
      |previousMobileNumber1  |previousMobileNumber3| mobileNumber |
      |5550002006             |5550002005           | 5550002004   |


  @DIGIX-T2926 @USAlocation @EmployeeSpeedWay @OctoberDevelopment
  Scenario Outline: DIGIX-T2926_[Speedway (Mega Menu)][Speedway Employees]To verify whether Employee discount is displayed in Fuel hub screen if user's EMP ID is verified.
    Given The app is launched
    And user delinks the account for speedway app "<previousMobileNumber1>"
    And user delinks the account for speedway app "<previousMobileNumber3>"
    And user delinks the account for speedway app "<mobileNumber>"
    Then user delink empId using "<previousMobileNumber3>"
    When the user taps on SignInOrRegister
    Then the user enters "<mobileNumber>" and click on continue for Speedway of registered user
    Then the user enters mobile otp for speedway using "<mobileNumber>"
    Then the user enters email otp for speedway using "<mobileNumber>" while allowing location
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Employee verification
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "2139797" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user is navigated to Employee verification
    And user click on back button on Employee Verification
    And user close user profile for SPW
    And user taps on fuel icon in footer
    And the user waits for "5" seconds
    And click on i button of Fuel and verify "Employee Fuel Discount"
    Examples:
      |previousMobileNumber1  |previousMobileNumber3| mobileNumber |
      |5550002004             | 5550002005          | 5550002006   |



  @DIGIX-T2925 @EmployeeSpeedWay @OctoberDevelopment
  Scenario Outline: DIGIX-T2925[Speedway (Mega Menu)][Speedway Employees]To verify whether same Employee ID can be used to validate happy path in both 7-Eleven apps
    Then user launches speedway app
    And user delinks the account for speedway app "<previousMobileNumber1>"
    And user delinks the account for speedway app "<previousMobileNumber3>"
    And user delinks the account for speedway app "<mobileNumber>"
    Then user delink empId using "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Employee verification
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "2139797" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user is navigated to Employee verification
    And user kills app for Speedway
    Then user launches sevenEleven application
    Then the user logs in with "<mobileNumber>"
    When the user clicks on User profile
    And user clicks on sevenEleven Employees
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "2139797" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user clicks on sevenEleven Employees
    Examples:
      |previousMobileNumber1  |previousMobileNumber3|  mobileNumber |
      |5550002004             |5550002006           | 5550002005    |


  @DIGIX-T2927 @EmployeeSpeedWay @OctoberDevelopment
  Scenario Outline: DIGIX-T2927_To validate whether inline error message is displayed if user enters an invalid EMP ID. (cloned)
    Given The app is launched
    And user delinks the account for speedway app "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
#    Then the user click on locate me button
#    And user clicks on while using the app
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Employee verification
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "a213979" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user verify error message "Invalid Employee ID"
    Examples:
      | mobileNumber |
      | 5550002007   |

  @DIGIX-T2924 @EmployeeSpeedWay @OctoberDevelopment
  Scenario Outline: DIGIX-T2924_To verify whether specific error message is displayed if user enters an already verified EMP ID. (cloned)
    Given The app is launched
    And user delinks the account for speedway app "<mobileNumber>"
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
#    Then the user click on locate me button
#    And user clicks on while using the app
    Then verify user is on the home page
    And user is navigated to user profile screen
    And user is navigated to Employee verification
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "2067497" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user verify error message "Employee ID already verified"
    Examples:
      |mobileNumber |
      |5550002008  |



  @DIGIX-T2921  @7E_Verification @OctoberDevelopment
  Scenario Outline: DIGIX-T2921_[7E]To validate whether inline error message is displayed if user enters an invalid EMP ID.
    Given user delink empId using "5550003027"
    Then the user logs in with "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user logs in the app for location flow using "<mobileNumber>"
    And verify user is on the home page
    When the user clicks on User profile
    And user clicks on sevenEleven Employees
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "y1917943" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user verify error message "Invalid Employee ID"
    Examples:
      | mobileNumber |previousmobileNumber| email                | firstName | lastName | country ||zipCode|
      | 5550003368   |5550002005 |5550003368@testmail.com |Harlan     | Durgan   | US      |  |75035|


  @DIGIX-T2923  @7E_Verification @OctoberDevelopment
  Scenario Outline: DIGIX-T2923_[7E]To validate whether Employee ID is verified successfully if user enters a valid EMP ID.

    Given the user logs in with "<mobileNumber>"
    Then user delink empId using "5550003027"
    Then user delink empId using "5550003028"
    Then user delink empId using "5550002005"
    When the user clicks on User profile
    And user clicks on sevenEleven Employees
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "1917943" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user clicks on sevenEleven Employees
    Examples:
      | mobileNumber |previousmobileNumber| email                | firstName | lastName | country ||zipCode|
      | 5550003027   |5550003038          | 3027@tcstestmail.com | Harlan     | Durgan   | US      |  |75035|

  @DIGIX-T2918 @7E_Verification @OctoberDevelopment
  Scenario Outline: DIGIX-T2918_[7E] To verify whether specific error message is displayed if user enters an already verified EMP ID.
    Given the user logs in with "<mobileNumber>"
    Then user delink empId using "<mobileNumber>"
    When the user clicks on User profile
    And user clicks on sevenEleven Employees
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "2163086" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user verify error message "Employee ID already verified"
    Examples:
      | mobileNumber |previousmobileNumber| email                | firstName | lastName | country |zipCode|
      | 5550003029   ||3029@testmail.com |Harlan     | Durgan   | US        |75035|


  @DIGIX-T2920 @USAlocation @7E_Verification @OctoberDevelopment @7E_Employee_Gauri
  Scenario Outline: DIGIX-T2920_[7E] To verify whether Employee discount is displayed in Fuel hub screen if user's EMP ID is verified.

    Given user delink empId using "5550003027"
    Then user delink empId using "5550003028"
    Then user delink empId using "5550003038"
    Then user delink empId using "5550002005"
    When the user taps on SignInOrRegister
    Then the user logs in the app for location flow using "<mobileNumber>"
    And the user click on locate me button
    Then select "Allow Once" for location popup
    When user click on home page
    When the user clicks on User profile
    And user clicks on sevenEleven Employees
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "1917943" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user clicks on sevenEleven Employees
    And user click on back button on Employee Verification
    And user close user profile
    And user taps on fuel icon in footer
    And  user click on AllServices on Fuel page
    And the user select "Mobile Fuel Pay" option and click on apply
    And click on i button of Fuel and verify "Employee Discount"
    Examples:
      |mobileNumber|previousmobileNumber|email                | firstName | lastName | country ||zipCode|
      |5550003028|5550003038|3028@testmail.com |Harlan     | Durgan   | US      |  |75220|


  @DIGIX-T2919 @7E_Verification @OctoberDevelopment @7E_Employee_Gauri
  Scenario Outline: DIGIX-T2919_[7E] To verify whether same Employee ID can be used to validate happy path in both 7-Eleven and Speedway Apps.
    Given user delink empId using "<mobileNumber>"
    Then user delink empId using "5550003028"
    Then user delink empId using "5550003027"
    Then user delinks the account for speedway app "5550002005"
    Given the user logs in with "<mobileNumber>"
#    Then the user taps on dont locate me and No thanks start shopping
    When the user clicks on User profile
    And user clicks on sevenEleven Employees
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "1917943" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user clicks on sevenEleven Employees
    Then user launches speedway app
    When the user taps on SignInOrRegister
    Then the user logs in the app using "<mobileNumber>" for speed way
    Then the user click on locate me button
    And user clicks on while using the app
    Then verify user is on the home page
    When the user clicks on User profile
    And user is navigated to Employee verification
    And user enters "345" ID in Employee Id textbox
    And user validates verify CTA is not shown
    And user enters "1917943" ID in Employee Id textbox
    And user validates verify CTA is displayed and click on verify
    And user validates verified toast message is displayed
    And user click on back button on Employee Verification
    And user is navigated to Employee verification
    Examples:
      | mobileNumber |previousmobileNumber |email             | firstName | lastName | country ||zipCode|
      | 5550002005   | 5550003028|2005@testmail.com | Harlan     | Durgan   | US      |  |75035|