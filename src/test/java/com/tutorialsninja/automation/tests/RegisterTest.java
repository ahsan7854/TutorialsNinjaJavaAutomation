package com.tutorialsninja.automation.tests;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.automation.pages.RegisterPage;
import com.tutorialsninja.automation.utils.ExcelReader;

import java.io.File;

public class RegisterTest extends BaseTest {

    @DataProvider(name = "excelRegisterData")
    public Object[][] getRegisterData() {
        String filePath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata" + File.separator + "testdata.xlsx";
        return ExcelReader.getTestData(filePath, "RegisterData");
    }

    @Test(priority = 1, dataProvider = "excelRegisterData", description = "Data-Driven Registration from Excel")
    public void testRegisterAccountFromExcel(String firstName, String lastName, String telephone, String password, String subscribe) {
        System.out.println("Running Registration Test for: " + firstName + " " + lastName);
        
        String regUrl = baseUrl.replaceAll("/+$", "") + "/index.php?route=account/register";
        driver.get(regUrl);

        RegisterPage regPage = new RegisterPage(driver);
        String uniqueEmail = "ninja_java_" + System.currentTimeMillis() + "@gmail.com";

        regPage.registerAccount(firstName, lastName, uniqueEmail, telephone, password, subscribe);
        Assert.assertTrue(regPage.isRegistrationSuccessful(), "Registration failed or success message missing.");
        System.out.println("--> Registration test passed for email: " + uniqueEmail);
    }

    @Test(priority = 2, description = "Registration Validation without Privacy Policy Agreement")
    public void testRegisterWithoutPrivacyPolicy() {
        System.out.println("Running Registration Validation Test (No Privacy Policy)");

        String regUrl = baseUrl.replaceAll("/+$", "") + "/index.php?route=account/register";
        driver.get(regUrl);

        RegisterPage regPage = new RegisterPage(driver);
        regPage.type(By.cssSelector("#input-firstname"), "NoPolicy");
        regPage.type(By.cssSelector("#input-lastname"), "Tester");
        regPage.type(By.cssSelector("#input-email"), "nopolicy_" + System.currentTimeMillis() + "@gmail.com");
        regPage.type(By.xpath("//input[@id='input-telephone']"), "123456789");
        regPage.type(By.cssSelector("#input-password"), "Pass12345!");
        regPage.type(By.xpath("//input[@id='input-confirm']"), "Pass12345!");

        // Click continue without checking Privacy Policy
        regPage.click(By.xpath("//input[@value='Continue']"));

        String warning = regPage.getWarningMessage();
        Assert.assertTrue(warning.contains("Warning: You must agree to the Privacy Policy!") || warning.contains("Warning"), "Expected privacy policy warning banner.");
        System.out.println("--> Privacy Policy validation test passed!");
    }
}
