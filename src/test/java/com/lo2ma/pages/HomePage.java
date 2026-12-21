package com.lo2ma.pages;
import org.openqa.selenium.By;
public class HomePage extends BasePage {
    public void openHome() { open("/"); }
    public void clickOrderNow() { click(buttonText("Order Now")); }
    public void clickViewFullMenu() { click(linkText("View Full Menu")); }
    public void openCategory(String name) { click(buttonText(name)); }
    public void addDishToCart(String dish) { click(By.cssSelector("button[aria-label='Add " + dish + " to cart']")); }
    public boolean isLoaded() { return isDisplayed(buttonText("Order Now")); }
}
