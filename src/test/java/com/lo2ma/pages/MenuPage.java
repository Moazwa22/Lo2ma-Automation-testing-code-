package com.lo2ma.pages;
import org.openqa.selenium.By;
public class MenuPage extends BasePage {
    private final By searchBox = byPlaceholder("Search for dishes...");
    public void openMenu() { open("/menu"); }
    public void search(String term) { type(searchBox, term); }
    public void filterByCategory(String category) { click(buttonText(category)); }
    public void addDishToCart(String dish) { click(By.cssSelector("button[aria-label='Add " + dish + " to cart']")); }
    public void openDish(String dish) { click(linkText(dish)); }
    public boolean dishIsDisplayed(String dish) { return bodyText().contains(dish); }
    public boolean noResultsShown() { return bodyText().toLowerCase().contains("no"); }
}
