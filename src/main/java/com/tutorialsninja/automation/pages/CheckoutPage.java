package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends HeaderComponent {

    private By checkoutHeader = By.xpath("//div[@id='content']//h1");
    private By checkoutBreadcrumb = By.xpath("//ul[@class='breadcrumb']//a[contains(text(),'Checkout')]");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCheckoutHeaderDisplayed() {
        try {
            if (getCurrentUrl().contains("checkout")) {
                return true;
            }
            if (getTitle().toLowerCase().contains("checkout")) {
                return true;
            }
            return isDisplayed(checkoutHeader) || isDisplayed(checkoutBreadcrumb);
        } catch (Exception e) {
            return false;
        }
    }
}
