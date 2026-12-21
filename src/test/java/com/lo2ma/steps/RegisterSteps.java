package com.lo2ma.steps;
import com.lo2ma.pages.RegisterPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class RegisterSteps {
    private final RegisterPage registerPage = new RegisterPage();
    @Given("the user opens the register page")
    public void openPage() { registerPage.openRegister(); }
    @Then("the register page should be displayed")
    public void pageDisplayed() { assertFalse(registerPage.bodyText().isBlank()); }
}
