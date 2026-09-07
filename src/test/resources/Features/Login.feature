@ui
@smoke

Feature: Banking Application Login

  Background:
    Given user is on the banking login page
    @smoke
  Scenario Outline: Successful login with valid credentials

    Given user is on the banking login page
    When user enters valid "<username>" and "<password>"
    And user clicks the login button
    Then user should see the banking dashboard

      Examples:
        | username | password |
        | john| demo |