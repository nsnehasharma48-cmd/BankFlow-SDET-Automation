package org.example.Utils;

import org.example.Factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.openqa.selenium.By;

import java.time.Duration;

public class WaitUtils {

    private static final int TIMEOUT = 10;
    private static WebDriver driver()
    {
        return DriverFactory.getDriver();
    }
public static WebElement waitForElementVisible(By locator)
{
    WebDriverWait wait =  new WebDriverWait(driver(), Duration.ofSeconds(TIMEOUT));

    return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
    );
}

    public static WebElement waitForElementClickable(By locator) {

        WebDriverWait wait =
                new WebDriverWait(driver(), Duration.ofSeconds(TIMEOUT));

        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );

    }

}
