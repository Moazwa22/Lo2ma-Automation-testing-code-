package com.lo2ma.steps;
import com.lo2ma.pages.StaffPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class StaffSteps {
    private final StaffPage staffPage = new StaffPage();
    @Given("the user opens the staff page")
    public void openPage() { staffPage.openStaff(); }
    @Then("the staff page should be displayed")
    public void pageDisplayed() { assertFalse(staffPage.bodyText().isBlank()); }
}
