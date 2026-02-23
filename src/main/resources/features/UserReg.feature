@userReg
Feature: User Registration

@DIGIX-BULK-REGISTRATION
Scenario: Register multiple users from JSON
  Given The app is launched
  Then the user registers multiple users from json "src/test/resources/UserTestData/users.json"

