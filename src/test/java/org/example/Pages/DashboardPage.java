package org.example.Pages;

import org.example.Factory.DriverFactory;
import org.example.Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DashboardPage {

    private WebDriver driver;
    private  By accountsOverview =  By.xpath("//h1[normalize-space()='Accounts Overview']");

    public DashboardPage() {
        this.driver = DriverFactory.getDriver();
    }
    public boolean isAccountsOverviewDisplayed()
    {
        return WaitUtils
                .waitForElementVisible(accountsOverview)
                .isDisplayed();

    }
    private By openNewAccountLink =
            By.linkText("Open New Account");

    public void clickOpenNewAccount() {
        WaitUtils.waitForElementVisible(openNewAccountLink).click();
    }
    public void selectAccount(String accountNumber) {
 List<WebElement> rows = driver.findElements(By.xpath("//table//tbody/tr"));
for(WebElement row:rows) {
    if (row.getText().contains(accountNumber)) {
        row.findElement(By.xpath(".//a")).click();
        break;
    }
}

    }


    }
