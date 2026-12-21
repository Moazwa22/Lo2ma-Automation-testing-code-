package com.lo2ma.pages;
import com.lo2ma.utils.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.List;
public abstract class BasePage {
    protected final WebDriver driver = DriverFactory.getDriver();
    protected final WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    protected void open(String path) { driver.get(DriverFactory.BASE_URL + path); }
    protected WebElement visible(By by) { return wait.until(ExpectedConditions.visibilityOfElementLocated(by)); }
    protected WebElement clickable(By by) { return wait.until(ExpectedConditions.elementToBeClickable(by)); }
    protected void click(By by) { clickable(by).click(); }
    protected void type(By by, String value) { WebElement e = visible(by); e.clear(); e.sendKeys(value); }
    protected String text(By by) { return visible(by).getText(); }
    protected boolean isDisplayed(By by) {
        List<WebElement> els = driver.findElements(by);
        return !els.isEmpty() && els.get(0).isDisplayed();
    }
    public String bodyText() { return driver.findElement(By.tagName("body")).getText(); }
    public String currentUrl() { return driver.getCurrentUrl(); }
    protected static By byPlaceholder(String p) { return By.cssSelector("input[placeholder='" + p + "']"); }
    protected static By buttonText(String t) {
        return By.xpath("//button[contains(normalize-space(.),'" + t + "')]");
    }
    protected static By linkText(String t) { return By.partialLinkText(t); }
}
