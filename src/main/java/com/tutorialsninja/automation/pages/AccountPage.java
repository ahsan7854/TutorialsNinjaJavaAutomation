package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage extends HeaderComponent {

    private By myAccountHeading = By.xpath("//div[@id='content']//child::h2[contains(text(),'My Account')]");
    private By editAccountLink = By.xpath("//a[contains(text(),'Edit your account information')]");

    public AccountPage(WebDriver driver) {
        super(driver);
    }

    public boolean isMyAccountHeadingDisplayed() {
        return isDisplayed(myAccountHeading);
    }
}
