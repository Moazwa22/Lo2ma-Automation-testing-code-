package com.lo2ma.utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.time.Duration;
public class DriverFactory {
    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    public static final String BASE_URL = System.getProperty("base.url", "https://lo2ma-script.ahmedmagdy.tech");
    public static WebDriver getDriver() {
        if (driver.get() == null) {
            ChromeOptions options = new ChromeOptions();
            if (Boolean.getBoolean("headless")) options.addArguments("--headless=new");
            WebDriver d = new ChromeDriver(options);
            d.manage().window().maximize();
            d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
            driver.set(d);
        }
        return driver.get();
    }
    public static void quitDriver() {
        if (driver.get() != null) { driver.get().quit(); driver.remove(); }
    }
}
