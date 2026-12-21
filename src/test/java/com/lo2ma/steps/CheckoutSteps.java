package com.lo2ma.steps;
import com.lo2ma.pages.CheckoutPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class CheckoutSteps {
    private final CheckoutPage checkoutPage = new CheckoutPage();
    @Given("the user opens the checkout page")
    public void openPage() { checkoutPage.openCheckout(); }
    @Then("the checkout page should be displayed")
    public void pageDisplayed() { assertFalse(checkoutPage.bodyText().isBlank()); }
}
