package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class SearchPage extends HeaderComponent {

    private By searchResultsHeader = By.xpath("//h1[contains(text(),'Search -')]");
    private By productTitles = By.xpath("//div[@class='product-thumb']//h4/a");
    private By noProductMessage = By.xpath("//p[contains(text(),'There is no product that matches the search criteria.')]");
    
    // XPath Following Axes locator for Add to Cart button
    private By addToCartButton = By.xpath("//div[@class='product-thumb']//following::button[contains(@onclick,'cart.add')]");
    private By successAlert = By.cssSelector(".alert-success");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSearchHeaderDisplayed() {
        return isDisplayed(searchResultsHeader);
    }

    public List<String> getProductTitles() {
        List<WebElement> elements = findElements(productTitles);
        List<String> titles = new ArrayList<>();
        for (WebElement el : elements) {
            titles.add(el.getText());
        }
        return titles;
    }

    public boolean isNoProductMessageDisplayed() {
        return isDisplayed(noProductMessage);
    }

    public void addFirstProductToCart() {
        click(addToCartButton);
    }

    public String getSuccessMessage() {
        if (isDisplayed(successAlert)) {
            return getText(successAlert);
        }
        return "";
    }
}
