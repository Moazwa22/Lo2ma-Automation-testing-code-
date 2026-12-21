package com.lo2ma.pages;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
public class Lo2maPage {
    private final WebDriver d = DriverFactory.get();
    public void open(String path) { d.get(DriverFactory.BASE_URL + path); }
    public void openHome() { open("/"); }
    public boolean pageContains(String text) {
        return DriverFactory.wait10().until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//*[contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'"
            + text.toLowerCase() + "')]"))) != null;
    }
    public void clickByText(String text) {
        DriverFactory.wait10().until(ExpectedConditions.elementToBeClickable(
            By.xpath("//*[self::button or self::a or @role='button'][contains(translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'"
            + text.toLowerCase() + "')]"))).click();
    }
    public void type(String labelOrPlaceholder, String value) {
        List<WebElement> inputs = d.findElements(By.xpath(
            "//input[contains(translate(@placeholder,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + labelOrPlaceholder.toLowerCase()
            + "') or contains(translate(@name,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + labelOrPlaceholder.toLowerCase()
            + "') or contains(translate(@type,'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz'),'" + labelOrPlaceholder.toLowerCase() + "')]"));
        WebElement el = inputs.get(0); el.clear(); el.sendKeys(value);
    }
    public String bodyText() { return d.findElement(By.tagName("body")).getText().toLowerCase(); }
}
