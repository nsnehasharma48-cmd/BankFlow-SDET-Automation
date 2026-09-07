Feature: Dashboard over view page

Scenario: Select an account

    Given user is on the banking login page
    When user enters valid "john" and "demo"
    And user clicks the login button
    Then user should see the banking dashboard
    When user selects account "12345"