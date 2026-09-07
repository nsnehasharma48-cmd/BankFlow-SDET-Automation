package org.example.Hooks;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.example.Factory.DriverFactory;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import io.cucumber.java.Scenario;
public class Hooks {


   @Before
   public void setUp()
   {
       System.out.println("Starting browser...");

       DriverFactory.initializeDriver();
   }

    @After
    public void tearDown(Scenario scenario) {

       if (scenario.isFailed())
       {
byte[] screenshot =
        ((TakesScreenshot) DriverFactory.getDriver())
                .getScreenshotAs(OutputType.BYTES);

           scenario.attach(
                   screenshot,
                   "image/png",
                   "Failure Screenshot"
           );

       }

        DriverFactory.quitDriver();
    }
}


