package org.example.stepDefinitions;
import org.example.Factory.DriverFactory;
import org.example.Pages.DashboardPage;
import org.example.Pages.LoginPages;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class LoginSteps {
private LoginPages loginPage;
    @Given("user is on the banking login page")
    public void userIsOnBankingLoginPage() {

        DriverFactory.getDriver().get("https://parabank.parasoft.com/parabank/index.htm");
      loginPage=new LoginPages();
        System.out.println("Banking login page opened");
    }

    @When("user enters valid {string} and {string}")
    public void userEntersValidUsernameAndPassword(String username, String password) {

      loginPage.enterUsername(username);
      loginPage.enterPassword(password);
    }

    @When("user clicks the login button")
    public void userClicksLoginButton() {

        System.out.println("Login button clicked");
        loginPage.clickLogin();
    }

    @Then("user should see the banking dashboard")
    public void userShouldSeeBankingDashboard() {

        DashboardPage dashboardPage = new DashboardPage();
        dashboardPage.isAccountsOverviewDisplayed();
        Assert.assertTrue(dashboardPage.isAccountsOverviewDisplayed(), "Accounts Overview is not displayed");


    }
}

