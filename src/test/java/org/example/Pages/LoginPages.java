package org.example.Pages;
import org.example.Factory.DriverFactory;
import org.example.Utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPages  {

    private WebDriver driver;

    // Locators
    private By username = By.xpath("//input[@name='username']");
    private By password = By.xpath("//input[@name='password']");
    private By loginButton = By.xpath("//input[@type='submit']");

    // Constructor
    public LoginPages() {

        this.driver = DriverFactory.getDriver();
    }

    // Actions
    public void enterUsername(String usernameValue) {
        WaitUtils.waitForElementVisible(username)
                .sendKeys(usernameValue);
    }

    public void enterPassword(String passwordValue)
    {
        WaitUtils.waitForElementVisible(password)
                .sendKeys(passwordValue);
    }

    public void clickLogin()
    {
        WaitUtils.waitForElementClickable(loginButton).click();
    }


}
