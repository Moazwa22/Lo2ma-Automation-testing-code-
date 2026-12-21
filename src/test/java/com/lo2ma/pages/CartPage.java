package com.lo2ma.pages;
import org.openqa.selenium.By;
public class CartPage extends BasePage {
    public void openCart() { open("/cart"); }
    public boolean isEmpty() { return bodyText().contains("Your cart is empty"); }
    public void proceedToCheckout() { click(linkText("Proceed to Checkout")); }
    public void clearCart() { click(buttonText("Clear Cart")); }
    public void removeDish(String dish) { click(By.cssSelector("button[aria-label='Remove " + dish + " from cart']")); }
    public void applyPromo(String code) { type(byPlaceholder("Enter promo code"), code); click(buttonText("Apply")); }
    public String heading() { return text(By.tagName("h1")); }
}
