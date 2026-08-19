package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends HeaderComponent {

    private By emailInput = By.cssSelector("#input-email");
    private By passwordInput = By.cssSelector("#input-password");
    private By loginButton = By.xpath("//input[@value='Login']");
    private By warningAlert = By.xpath("//div[contains(@class,'alert-danger')]");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(loginButton);
    }

    public String getWarningMessage() {
        try {
            if (findElements(warningAlert).size() > 0) {
                return getText(warningAlert);
            }
        } catch (Exception e) {
            // Ignore
        }
        return "";
    }
}
