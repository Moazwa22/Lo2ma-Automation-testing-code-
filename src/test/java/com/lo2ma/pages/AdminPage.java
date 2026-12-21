package com.lo2ma.pages;
import org.openqa.selenium.By;
public class AdminPage extends BasePage {
    public void openAdmin() { open("/admin"); }
    public boolean dashboardDisplayed() { return bodyText().toLowerCase().contains("dashboard") || bodyText().toLowerCase().contains("statistics"); }
    public void openMenuManagement() { click(linkText("Menu")); }
    public void openUsers() { click(linkText("Users")); }
}
