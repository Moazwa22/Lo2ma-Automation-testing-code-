package com.lo2ma.steps;
import com.lo2ma.pages.AccountPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class AccountSteps {
    private final AccountPage accountPage = new AccountPage();
    @Given("the user opens the account page")
    public void openPage() { accountPage.openAccount(); }
    @Then("the account page should be displayed")
    public void pageDisplayed() { assertFalse(accountPage.bodyText().isBlank()); }
}
