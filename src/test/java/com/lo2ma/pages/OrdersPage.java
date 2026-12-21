package com.lo2ma.pages;
import org.openqa.selenium.By;
public class OrdersPage extends BasePage {
    public void openOrders() { open("/account"); }
    public boolean historyDisplayed() { return bodyText().toLowerCase().contains("order"); }
    public void reorder() { click(buttonText("Reorder")); }
    public void cancelOrder() { click(buttonText("Cancel")); }
    public boolean trackingBarDisplayed() { return bodyText().contains("Pending") || bodyText().contains("Preparing"); }
}
