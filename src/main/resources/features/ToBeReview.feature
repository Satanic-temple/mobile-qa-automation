 Feature: Review
 
#  @DIGIX-T1734
#  Scenario Outline: DIGIX-T1734_Verify that the User is not able to login with a Non-prepaid or Invalid Number.
#    Given The app is launched
#    When the user taps on SignInOrRegister
#    Then user enters non_prepaid or unsupported "<mobileNumber>" to Login
#    And verify error message for invalid mobile number
#
#    Examples:
#      | mobileNumber |
#      | 1111111111   |
      
#  @DIGIX-T1733
#  Scenario Outline: DIGIX-T1733_Verify that the User is not able to login to the consumer app with a Landline Number
#    Given The app is launched
#    And the user taps on SignInOrRegister
#    Then user enters a "<landlineNumber>" to Login
#    And App should not proceed to OTP Screen and Shows an error message saying "Please enter a valid mobile phone number."
#
#    Examples:
#      | landlineNumber |
#      | 1111111111     |
#
#  @DIGIX-T1858
#  Scenario Outline: DIGIX-T1858_[ Update New Number ] Verify the User is able to update landline new number for exisitng account with email & No wallet
#    Given The app is launched
#    And the user deletes the existing cart for "<mobileNumber>"
#    When the user taps on SignInOrRegister
#    Then the user login in the app using "<mobileNumber>"
#    Then taps on Didn't get a code
#    And the user click on Email Code
#    Then the user enters the email OTP for "<mobileNumber>"
#    Then the User enter "<landlineNumber>" to Login new landline number and click On continue
#
#    Examples:
#      | landlineNumber |  | mobileNumber |  |
#      | 1111111111     |  | 5550001175   |  |
