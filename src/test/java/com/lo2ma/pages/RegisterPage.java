package com.lo2ma.pages;
import org.openqa.selenium.By;
public class RegisterPage extends BasePage {
    private final By fullName = byPlaceholder("Full Name");
    private final By email = byPlaceholder("Email Address");
    private final By password = byPlaceholder("Password");
    private final By confirm = byPlaceholder("Confirm Password");
    public void openRegister() { open("/signup"); }
    public void register(String name, String mail, String pass) {
        type(fullName, name); type(email, mail); type(password, pass); type(confirm, pass);
        click(buttonText("Create Account"));
    }
    public void submitEmpty() { click(buttonText("Create Account")); }
    public boolean isLoaded() { return isDisplayed(fullName); }
    public boolean stillOnRegister() { return currentUrl().contains("/signup"); }
}
