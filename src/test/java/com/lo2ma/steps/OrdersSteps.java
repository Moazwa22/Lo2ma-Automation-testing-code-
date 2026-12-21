package com.lo2ma.steps;
import com.lo2ma.pages.OrdersPage;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.*;
public class OrdersSteps {
    private final OrdersPage ordersPage = new OrdersPage();
    @Given("the user opens the orders page")
    public void openPage() { ordersPage.openOrders(); }
    @Then("the orders page should be displayed")
    public void pageDisplayed() { assertFalse(ordersPage.bodyText().isBlank()); }
}
