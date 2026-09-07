package org.example.Utils;

public class ConfigReader {

public static String getBrowser()
{
    String browser = System.getProperty("browser");
    if(browser == null || browser.isBlank())
    {
        browser = System.getenv("BROWSER");

    }
     if (browser == null || browser.isBlank()) {
        browser = "chrome";
    }
     return browser;
}
}




