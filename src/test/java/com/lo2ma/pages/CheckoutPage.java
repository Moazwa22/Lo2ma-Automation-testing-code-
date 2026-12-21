package com.lo2ma.pages;
import org.openqa.selenium.By;
public class CheckoutPage extends BasePage {
    public void openCheckout() { open("/checkout"); }
    public boolean loginRequired() { return bodyText().contains("Login to Continue"); }
    public void fillDelivery(String name, String phone, String address) {
        type(byPlaceholder("Full Name"), name);
        type(byPlaceholder("Phone Number"), phone);
        type(byPlaceholder("Address"), address);
    }
    public void placeOrder() { click(buttonText("Place Order")); }
    public boolean orderConfirmed() { return bodyText().toLowerCase().contains("order"); }
}
