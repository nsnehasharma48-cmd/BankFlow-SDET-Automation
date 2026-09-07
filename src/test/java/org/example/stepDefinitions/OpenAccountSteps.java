package org.example.stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Pages.DashboardPage;
import org.example.Pages.OpenAccountPage;

import static org.testng.Assert.assertTrue;

public class OpenAccountSteps {


    private OpenAccountPage openAccountPage =
            new OpenAccountPage();

    private DashboardPage dashboardPage =
            new DashboardPage();
    @And("user clicks on Open new account from side menu")
    public void userClicksOnOpenNewAccountFromSideMenu() {

        dashboardPage.clickOpenNewAccount();
    }
    @And("user selects account type {string} and account number {string}")
    public void userSelectsAccountTypeAndAccountNumber(
            String accountType,
            String accountNumber) {

        openAccountPage.selectAccountTypeAndNumber(
                accountType,
                accountNumber);
    }


    @And("user clicks on open new account button")
    public void userClicksOnOpenNewAccountButton() {

        openAccountPage.clickOpenNewAccount();
    }


    @Then("user should see {string} message")
    public void userShouldSeeMessage(String expectedMessage) {

        assertTrue(
                openAccountPage.isAccountOpenedMessageDisplayed(),
                "Account Opened message was not displayed"
        );
    }
}


