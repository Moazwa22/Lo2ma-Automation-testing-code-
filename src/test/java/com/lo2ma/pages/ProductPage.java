package com.lo2ma.pages;
import org.openqa.selenium.By;
public class ProductPage extends BasePage {
    public void openProduct(int id) { open("/product/" + id); }
    public void addToCart() { click(buttonText("Add")); }
    public boolean detailsDisplayed() { return bodyText().contains("EGP") || bodyText().contains("Add"); }
}
