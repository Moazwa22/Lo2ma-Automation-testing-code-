package com.lo2ma.hooks;
import com.lo2ma.utils.DriverFactory;
import io.cucumber.java.*;
import org.openqa.selenium.*;
public class Hooks {
    @Before
    public void setUp(Scenario scenario) {
        DriverFactory.getDriver().manage().deleteAllCookies();
        System.out.println("Starting scenario: " + scenario.getName());
    }
    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] shot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
            scenario.attach(shot, "image/png", "failure-screenshot");
        }
        DriverFactory.quitDriver();
    }
}
