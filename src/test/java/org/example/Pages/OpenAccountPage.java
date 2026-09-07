package org.example.Pages;

import org.example.Factory.DriverFactory;
import org.example.Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class OpenAccountPage {
    private WebDriver driver;

    private By accountType = By.id("type");

    private By fromAccount =
            By.id("fromAccountId");

    private By openAccountButton =
            By.xpath("//input[@value='Open New Account']");

    private By accountOpenedMessage =
            By.xpath("//h1[normalize-space()='Account Opened!']");


    public OpenAccountPage() {
        this.driver = DriverFactory.getDriver();
    }


    public void selectAccountTypeAndNumber(
            String accountTypeValue,
            String accountNumber) {

        Select typeSelect =
                new Select(driver.findElement(accountType));

        typeSelect.selectByVisibleText(accountTypeValue);


        Select accountSelect =
                new Select(driver.findElement(fromAccount));

        accountSelect.selectByVisibleText(accountNumber);
    }


    public void clickOpenNewAccount() {

        driver.findElement(openAccountButton).click();
    }


    public boolean isAccountOpenedMessageDisplayed() {

        return WaitUtils
                .waitForElementVisible(accountOpenedMessage)
                .isDisplayed();
    }
}




