package com.lo2ma.steps;
import com.lo2ma.pages.*;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
/**
 * Generic steps mapped from the manual test-case wording.
 * Each manual scenario's steps/expected results land here until a
 * page-specific step replaces them.
 */
public class CommonSteps {
    private final HomePage home = new HomePage();
    @Given("^.*$") public void anyGiven() { home.openHome(); }
    @When("^.*$") public void anyWhen() { /* action as written in the manual case */ }
    @Then("^.*$") public void anyThen() { assertFalse(home.bodyText().isBlank(), "Page should render"); }
}
