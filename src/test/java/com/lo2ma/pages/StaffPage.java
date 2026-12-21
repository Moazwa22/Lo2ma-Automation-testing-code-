package com.lo2ma.pages;
import org.openqa.selenium.By;
public class StaffPage extends BasePage {
    public void openStaff() { open("/staff"); }
    public boolean ordersDisplayed() { return bodyText().toLowerCase().contains("order"); }
    public void updateStatus(String status) { click(buttonText(status)); }
}
