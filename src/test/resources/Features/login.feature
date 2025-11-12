Feature: Login with Excel data

  Background:
    Given browser is open
    And user is on login page

  Scenario: Login using Excel data
    When user enters credentials from Excel
    And And user click on login
    Then user is navigated to the About button
    Then user is navigated to the logout button
