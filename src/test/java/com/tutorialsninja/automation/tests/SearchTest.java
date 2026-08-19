package com.tutorialsninja.automation.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.tutorialsninja.automation.pages.HomePage;
import com.tutorialsninja.automation.pages.SearchPage;
import com.tutorialsninja.automation.utils.ExcelReader;

import java.io.File;
import java.util.List;

public class SearchTest extends BaseTest {

    @DataProvider(name = "excelSearchData")
    public Object[][] getSearchData() {
        String filePath = System.getProperty("user.dir") + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "testdata" + File.separator + "testdata.xlsx";
        return ExcelReader.getTestData(filePath, "SearchData");
    }

    @Test(priority = 1, dataProvider = "excelSearchData", description = "Data-Driven Search Tests from Excel")
    public void testSearchProductFromExcel(String keyword, String expectedProduct, String expectedResult) {
        System.out.println("Running Search Test for keyword: '" + keyword + "' (Expected Result: " + expectedResult + ")");

        HomePage homePage = new HomePage(driver);
        homePage.openHomePage(baseUrl);
        homePage.searchForProduct(keyword);

        SearchPage searchPage = new SearchPage(driver);
        Assert.assertTrue(searchPage.isSearchHeaderDisplayed(), "Search results header not displayed.");

        if (expectedResult.equalsIgnoreCase("Found")) {
            List<String> titles = searchPage.getProductTitles();
            System.out.println("--> Products found: " + titles);
            boolean found = false;
            for (String t : titles) {
                if (t.toLowerCase().contains(expectedProduct.toLowerCase())) {
                    found = true;
                    break;
                }
            }
            Assert.assertTrue(found, "Expected product '" + expectedProduct + "' not found in search results: " + titles);
            System.out.println("--> Search test passed for '" + keyword + "'");
        } else {
            Assert.assertTrue(searchPage.isNoProductMessageDisplayed(), "No-product message expected for keyword: " + keyword);
            System.out.println("--> Search test passed for non-existent item: '" + keyword + "'");
        }
    }
}
