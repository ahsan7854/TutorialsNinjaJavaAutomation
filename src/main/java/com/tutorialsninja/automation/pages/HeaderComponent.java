package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.tutorialsninja.automation.base.BasePage;

public class HeaderComponent extends BasePage {

    // Advanced XPath Axes & CSS Locators
    private By myAccountMenu = By.xpath("//span[text()='My Account']/parent::a");
    private By registerLink = By.xpath("//a[text()='Register']/ancestor::li");
    private By loginLink = By.xpath("//a[text()='Login']/ancestor::li");
    private By logoutLink = By.xpath("//a[text()='Logout']/ancestor::li");
    
    private By searchInput = By.cssSelector("input[name='search']");
    private By searchButton = By.xpath("//div[@id='search']//following::button[contains(@class,'btn-default')]");
    
    private By cartButton = By.xpath("//div[@id='cart']//button");
    private By shoppingCartLink = By.xpath("//a[@title='Shopping Cart']");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public void openMyAccountMenu() {
        click(myAccountMenu);
    }

    public void clickRegister() {
        openMyAccountMenu();
        click(registerLink);
    }

    public void clickLogin() {
        openMyAccountMenu();
        click(loginLink);
    }

    public void clickLogout() {
        openMyAccountMenu();
        click(logoutLink);
    }

    public void searchForProduct(String keyword) {
        type(searchInput, keyword);
        click(searchButton);
    }

    public void clickShoppingCart() {
        click(shoppingCartLink);
    }
}
