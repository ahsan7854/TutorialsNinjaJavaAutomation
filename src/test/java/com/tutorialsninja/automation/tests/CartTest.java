package com.tutorialsninja.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.tutorialsninja.automation.pages.CartPage;
import com.tutorialsninja.automation.pages.HomePage;
import com.tutorialsninja.automation.pages.SearchPage;

import java.util.List;

public class CartTest extends BaseTest {

    @Test(priority = 1, description = "Add Product to Cart & Verify Cart Table using XPath Axes")
    public void testAddProductToCartAndVerify() {
        System.out.println("Running Add to Cart & Verification Test...");

        HomePage homePage = new HomePage(driver);
        homePage.openHomePage(baseUrl);
        homePage.searchForProduct("MacBook");

        SearchPage searchPage = new SearchPage(driver);
        searchPage.addFirstProductToCart();

        String msg = searchPage.getSuccessMessage();
        System.out.println("--> Success banner text: " + msg);
        Assert.assertTrue(msg.contains("Success: You have added") || msg.contains("MacBook"), "Unexpected success banner text: " + msg);

        CartPage cartPage = new CartPage(driver);
        cartPage.openCartPage(baseUrl);
        Assert.assertTrue(cartPage.isCartHeaderDisplayed(), "Shopping Cart header is not displayed.");

        List<String> cartProducts = cartPage.getCartProductNames();
        System.out.println("--> Products in Cart table: " + cartProducts);
        boolean containsMacBook = false;
        for (String p : cartProducts) {
            if (p.contains("MacBook")) {
                containsMacBook = true;
                break;
            }
        }
        Assert.assertTrue(containsMacBook, "MacBook not found in cart list: " + cartProducts);
        System.out.println("--> Add to Cart test completed successfully!");
    }
}
