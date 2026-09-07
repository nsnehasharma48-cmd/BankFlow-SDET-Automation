Feature: Open Saving account
@account
Scenario: Select an account

    Given user is on the banking login page
    When user enters valid "john" and "demo"
    And user clicks the login button
    And user clicks on Open new account from side menu
    And user selects account type "SAVINGS" and account number "12345"
    And user clicks on open new account button
    Then user should see "Account Opened!" message