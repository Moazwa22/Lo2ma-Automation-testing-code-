package com.lo2ma.steps;
import com.lo2ma.pages.AdminPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class AdminSteps {
    private final AdminPage adminPage = new AdminPage();
    @Given("the user opens the admin page")
    public void openPage() { adminPage.openAdmin(); }
    @Then("the admin page should be displayed")
    public void pageDisplayed() { assertFalse(adminPage.bodyText().isBlank()); }
}
