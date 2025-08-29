@GetStarted
Feature: Get Started functionality

  Background: 
    Given clicked get started button
    And clicked I am a homeowner

  Scenario: Submit incomplete email
    When send "John" for firstName field
    And send "Smith" for lastName field
    And send "John@smith" for email field
    And enter "1111111111" for phone number
    And enter "1" for average utility bill
    And enter "88 Race St, Cincinnati, OH 45202, USA" and select address from dropdown
    And select agree checkbox
    And click submit button
    Then verify this field is required error

  Scenario: Address not selected from dropdown
    When send "John" for firstName field
    And send "Smith" for lastName field
    And send "JohnSmith@gmail.com" for email field
    And enter "1111111111" for phone number
    And enter "1" for average utility bill
    And enter "Cincinnati" for address field
    And select agree checkbox
    And click submit button
    Then verify address not selected from dropdown error