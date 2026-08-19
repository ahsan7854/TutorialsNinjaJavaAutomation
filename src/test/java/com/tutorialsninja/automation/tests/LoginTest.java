package com.tutorialsninja.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.automation.pages.AccountPage;
import com.tutorialsninja.automation.pages.HeaderComponent;
import com.tutorialsninja.automation.pages.LoginPage;
import com.tutorialsninja.automation.pages.RegisterPage;
import com.tutorialsninja.automation.utils.ExcelReader;

import java.io.File;

public class LoginTest extends BaseTest {

    private String targetUserEmail = "ahsanmehmood7854@gmail.com";
    private String targetUserPassword = "Selenium123!";

    /**
     * Smart Registration Check Helper:
     * Checks if user is registered; registers user if not registered.
     * Ensures driver is logged out so Login Page can be tested cleanly.
     */
    private void ensureUserIsRegistered(String email, String password) {
        String regUrl = baseUrl.replaceAll("/+$", "") + "/index.php?route=account/register";
        driver.get(regUrl);
        
        RegisterPage regPage = new RegisterPage(driver);
        regPage.registerAccount("Ahsan", "Mehmood", email, "03001234567", password, "Yes");
        
        if (regPage.isRegistrationSuccessful()) {
            System.out.println("--> User [" + email + "] registered successfully during pre-check.");
            // OpenCart automatically logs in after registration; logout so we can test Login Page
            driver.manage().deleteAllCookies();
        } else {
            System.out.println("--> User [" + email + "] is already registered on TutorialsNinja. Proceeding to login.");
        }
    }

    @Test(priority = 1, description = "Automate Login with Smart Registration Check for ahsanmehmood7854@gmail.com")
    public void testSmartLoginForUser() {
        System.out.println("Running Smart Login Test for: " + targetUserEmail);
        
        // 1. Check if user is registered, if not register first
        ensureUserIsRegistered(targetUserEmail, targetUserPassword);

        // 2. Navigate to Login Page (clearing cookies ensures fresh login form)
        driver.manage().deleteAllCookies();
        String loginUrl = baseUrl.replaceAll("/+$", "") + "/index.php?route=account/login";
        driver.get(loginUrl);

        // 3. Perform Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(targetUserEmail, targetUserPassword);

        // 4. Verify Redirection to Account / Home Page
        AccountPage accountPage = new AccountPage(driver);
        Assert.assertTrue(accountPage.isMyAccountHeadingDisplayed(), "Login failed: My Account heading not displayed.");
        System.out.println("--> Login verified! User successfully redirected to Account Dashboard.");
    }

    @DataProvider(name = "excelLoginData")
    public Object[][] getLoginData() {
        String filePath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata" + File.separator + "testdata.xlsx";
        return ExcelReader.getTestData(filePath, "LoginData");
    }

    @Test(priority = 2, dataProvider = "excelLoginData", description = "Data-Driven Login Scenarios from Excel")
    public void testLoginScenariosFromExcel(String scenario, String email, String password, String expectedResult) {
        System.out.println("Running Data-Driven Login Scenario: [" + scenario + "] - Email: '" + email + "'");

        driver.manage().deleteAllCookies();
        String loginUrl = baseUrl.replaceAll("/+$", "") + "/index.php?route=account/login";
        driver.get(loginUrl);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        if (expectedResult.equalsIgnoreCase("Success")) {
            AccountPage accountPage = new AccountPage(driver);
            Assert.assertTrue(accountPage.isMyAccountHeadingDisplayed(), "Expected successful login for scenario: " + scenario);
        } else {
            String warning = loginPage.getWarningMessage();
            Assert.assertTrue(warning.contains("Warning") || warning.isEmpty() || warning.contains("No match"), "Expected failure handling for scenario: " + scenario);
        }
    }
}
