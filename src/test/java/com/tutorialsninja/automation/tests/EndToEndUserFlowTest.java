package com.tutorialsninja.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.tutorialsninja.automation.pages.AccountPage;
import com.tutorialsninja.automation.pages.CartPage;
import com.tutorialsninja.automation.pages.CheckoutPage;
import com.tutorialsninja.automation.pages.HomePage;
import com.tutorialsninja.automation.pages.LoginPage;
import com.tutorialsninja.automation.pages.RegisterPage;
import com.tutorialsninja.automation.pages.SearchPage;

import java.util.List;

public class EndToEndUserFlowTest extends BaseTest {

    @Test(priority = 1, description = "Linear E2E Workflow: Register -> Login -> Add Products to Cart -> View Cart -> Checkout")
    public void testLinearUserWorkflow() {
        String email = "ahsanmehmood7854@gmail.com";
        String password = "Selenium123!";

        System.out.println("\n=======================================================");
        System.out.println("   STARTING LINEAR E2E WORKFLOW                        ");
        System.out.println("=======================================================");

        // STEP 1: REGISTER USER
        System.out.println("\n--- STEP 1: REGISTERING USER ---");
        String regUrl = baseUrl.replaceAll("/+$", "") + "/index.php?route=account/register";
        driver.get(regUrl);

        RegisterPage regPage = new RegisterPage(driver);
        regPage.registerAccount("Ahsan", "Mehmood", email, "03001234567", password, "Yes");
        
        // Clear session cookies so we can execute clean login step next
        driver.manage().deleteAllCookies();
        System.out.println("--> Step 1 Completed: User registration executed.");

        // STEP 2: LOGIN USER
        System.out.println("\n--- STEP 2: LOGGING IN USER ---");
        String loginUrl = baseUrl.replaceAll("/+$", "") + "/index.php?route=account/login";
        driver.get(loginUrl);

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(email, password);

        AccountPage accountPage = new AccountPage(driver);
        Assert.assertTrue(accountPage.isMyAccountHeadingDisplayed(), "Step 2 Failed: User login unsuccessful.");
        System.out.println("--> Step 2 Completed: User logged in successfully!");

        // STEP 3: SEARCH PRODUCTS & ADD TO CART
        System.out.println("\n--- STEP 3: SEARCHING & ADDING PRODUCTS TO CART ---");
        HomePage homePage = new HomePage(driver);
        
        // Add Product 1: MacBook
        homePage.searchForProduct("MacBook");
        SearchPage searchPage = new SearchPage(driver);
        searchPage.addFirstProductToCart();
        System.out.println("--> Added 'MacBook' to cart.");

        // Add Product 2: iPhone
        homePage.searchForProduct("iPhone");
        searchPage.addFirstProductToCart();
        System.out.println("--> Added 'iPhone' to cart.");
        System.out.println("--> Step 3 Completed: Products added to cart successfully.");

        // STEP 4: VIEW CART & VERIFY PRODUCTS
        System.out.println("\n--- STEP 4: VIEWING SHOPPING CART ---");
        CartPage cartPage = new CartPage(driver);
        cartPage.openCartPage(baseUrl);

        Assert.assertTrue(cartPage.isCartHeaderDisplayed(), "Step 4 Failed: Shopping Cart header not displayed.");
        List<String> cartItems = cartPage.getCartProductNames();
        System.out.println("--> Shopping Cart Contents: " + cartItems);
        Assert.assertFalse(cartItems.isEmpty(), "Step 4 Failed: Cart table is empty.");
        System.out.println("--> Step 4 Completed: Cart verified!");

        // STEP 5: PERFORM CHECKOUT
        System.out.println("\n--- STEP 5: PERFORMING CHECKOUT ---");
        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        Assert.assertTrue(checkoutPage.isCheckoutHeaderDisplayed(), "Step 5 Failed: Checkout page not displayed.");
        System.out.println("--> Step 5 Completed: Reached Checkout Page!");

        System.out.println("\n=======================================================");
        System.out.println("   LINEAR E2E WORKFLOW PASSED SUCCESSFULLY!            ");
        System.out.println("=======================================================\n");
    }
}
