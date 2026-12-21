package com.lo2ma.steps;
import com.lo2ma.pages.HomePage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class HomeSteps {
    private final HomePage homePage = new HomePage();
    @Given("the user opens the home page")
    public void openPage() { homePage.openHome(); }
    @Then("the home page should be displayed")
    public void pageDisplayed() { assertFalse(homePage.bodyText().isBlank()); }
}
