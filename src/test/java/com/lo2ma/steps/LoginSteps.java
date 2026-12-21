package com.lo2ma.steps;
import com.lo2ma.pages.LoginPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class LoginSteps {
    private final LoginPage loginPage = new LoginPage();
    @Given("the user opens the login page")
    public void openPage() { loginPage.openLogin(); }
    @Then("the login page should be displayed")
    public void pageDisplayed() { assertFalse(loginPage.bodyText().isBlank()); }
}
