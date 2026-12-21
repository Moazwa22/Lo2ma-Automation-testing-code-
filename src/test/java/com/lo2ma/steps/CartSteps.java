package com.lo2ma.steps;
import com.lo2ma.pages.CartPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class CartSteps {
    private final CartPage cartPage = new CartPage();
    @Given("the user opens the cart page")
    public void openPage() { cartPage.openCart(); }
    @Then("the cart page should be displayed")
    public void pageDisplayed() { assertFalse(cartPage.bodyText().isBlank()); }
}
