package com.tutorialsninja.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends HeaderComponent {

    // Advanced CSS Selectors and XPath Axes
    private By firstNameInput = By.cssSelector("#input-firstname");
    private By lastNameInput = By.cssSelector("#input-lastname");
    private By emailInput = By.cssSelector("#input-email");
    private By telephoneInput = By.xpath("//input[@id='input-telephone']");
    private By passwordInput = By.cssSelector("#input-password");
    private By confirmPasswordInput = By.xpath("//input[@id='input-confirm']");
    
    private By subscribeYesRadio = By.xpath("//input[@name='newsletter'][@value='1']");
    private By subscribeNoRadio = By.xpath("//input[@name='newsletter'][@value='0']");
    
    private By privacyPolicyCheckbox = By.xpath("//input[@name='agree']");
    private By continueButton = By.xpath("//input[@value='Continue']");
    
    private By successHeading = By.xpath("//div[@id='content']//child::h1[contains(text(),'Created')]");
    private By warningAlert = By.xpath("//div[contains(@class,'alert-danger')]");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void registerAccount(String firstName, String lastName, String email, String telephone, String password, String subscribe) {
        type(firstNameInput, firstName);
        type(lastNameInput, lastName);
        type(emailInput, email);
        type(telephoneInput, telephone);
        type(passwordInput, password);
        type(confirmPasswordInput, password);

        if (subscribe != null && subscribe.equalsIgnoreCase("Yes")) {
            click(subscribeYesRadio);
        } else {
            click(subscribeNoRadio);
        }

        click(privacyPolicyCheckbox);
        click(continueButton);
    }

    public boolean isRegistrationSuccessful() {
        return isDisplayed(successHeading);
    }

    public String getWarningMessage() {
        if (isDisplayed(warningAlert)) {
            return getText(warningAlert);
        }
        return "";
    }
}
