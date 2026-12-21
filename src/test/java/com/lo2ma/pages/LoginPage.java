package com.lo2ma.pages;
import org.openqa.selenium.By;
public class LoginPage extends BasePage {
    private final By email = byPlaceholder("Email Address");
    private final By password = byPlaceholder("Password");
    public void openLogin() { open("/login"); }
    public void login(String mail, String pass) { type(email, mail); type(password, pass); click(buttonText("Login")); }
    public boolean isLoaded() { return isDisplayed(email); }
    public boolean errorShown() { return bodyText().toLowerCase().contains("invalid") || currentUrl().contains("/login"); }
}
