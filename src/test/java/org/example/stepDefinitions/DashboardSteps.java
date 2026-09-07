package org.example.stepDefinitions;
import io.cucumber.java.en.When;
import org.example.Pages.DashboardPage;

public class DashboardSteps {

    private DashboardPage dashboardPage = new DashboardPage();

    @When("user selects account {string}")
    public void userSelectsAccount(String accountNumber) {

        dashboardPage.selectAccount(accountNumber);

    }
}

