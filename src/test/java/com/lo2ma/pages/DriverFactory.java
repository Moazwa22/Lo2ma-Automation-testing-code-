package com.lo2ma.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public class DriverFactory {
    private static WebDriver driver;
    public static final String BASE_URL = System.getProperty("base.url", "https://lo2ma-script.ahmedmagdy.tech");
    public static WebDriver get() {
        if (driver == null) {
            driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        }
        return driver;
    }
    public static WebDriverWait wait10() { return new WebDriverWait(get(), Duration.ofSeconds(10)); }
    public static void quit() { if (driver != null) { driver.quit(); driver = null; } }
}
