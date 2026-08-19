package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

public class CartPage extends HeaderComponent {

    private By cartHeader = By.xpath("//h1[contains(text(),'Shopping Cart')]");
    
    // XPath Following-Sibling and Preceding-Sibling Axes locators
    private By productNames = By.xpath("//div[@class='table-responsive']//table//td[@class='text-left']/a");
    private By emptyCartMessage = By.xpath("//div[@id='content']//p[contains(text(),'Your shopping cart is empty!')]");
    private By checkoutButton = By.xpath("//a[contains(text(),'Checkout')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCartPage(String baseUrl) {
        openUrl(baseUrl.replaceAll("/+$", "") + "/index.php?route=checkout/cart");
    }

    public List<String> getCartProductNames() {
        List<WebElement> elements = findElements(productNames);
        List<String> names = new ArrayList<>();
        for (WebElement el : elements) {
            names.add(el.getText());
        }
        return names;
    }

    public boolean isCartHeaderDisplayed() {
        return isDisplayed(cartHeader);
    }

    public boolean isEmptyCartMessageDisplayed() {
        return isDisplayed(emptyCartMessage);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }
}
