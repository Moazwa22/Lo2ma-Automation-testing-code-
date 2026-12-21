package com.lo2ma.pages;
import org.openqa.selenium.By;
public class AccountPage extends BasePage {
    public void openAccount() { open("/account"); }
    public boolean loginRequired() { return bodyText().contains("Login Required"); }
    public void openOrderHistory() { click(linkText("Order")); }
    public void editName(String name) { type(byPlaceholder("Full Name"), name); click(buttonText("Save")); }
}
