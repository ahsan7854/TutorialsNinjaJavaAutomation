package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends HeaderComponent {

    private By slideshow = By.cssSelector("#slideshow0");
    private By featuredProducts = By.xpath("//div[@class='product-layout']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openHomePage(String baseUrl) {
        openUrl(baseUrl);
    }

    public boolean isSlideshowDisplayed() {
        return isDisplayed(slideshow);
    }

    public int getFeaturedProductsCount() {
        return findElements(featuredProducts).size();
    }
}
