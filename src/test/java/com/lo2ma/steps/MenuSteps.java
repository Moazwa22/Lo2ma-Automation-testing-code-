package com.lo2ma.steps;
import com.lo2ma.pages.MenuPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class MenuSteps {
    private final MenuPage menuPage = new MenuPage();
    @Given("the user opens the menu page")
    public void openPage() { menuPage.openMenu(); }
    @Then("the menu page should be displayed")
    public void pageDisplayed() { assertFalse(menuPage.bodyText().isBlank()); }
}
