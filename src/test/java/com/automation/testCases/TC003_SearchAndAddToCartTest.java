package com.automation.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pageObjects.HomePage;
import com.automation.pageObjects.SearchPage;

public class TC003_SearchAndAddToCartTest extends BaseClass {

    @Test
    public void searchAndAddTest() {
        try {
            HomePage hp = new HomePage(driver);
            hp.enterProductName("HP LP3065");
            hp.clickSearch();

            SearchPage sp = new SearchPage(driver);
            boolean exists = sp.isProductExist("HP LP3065");
            Assert.assertTrue(exists, "Product HP LP3065 not found in search results");

            sp.clickAddToCart();
            // HP LP3065 has mandatory options, so clicking Add to Cart on search page redirects to Product Page.
            // We must click Add to Cart on the product page itself.
            driver.findElement(org.openqa.selenium.By.id("button-cart")).click();
            
            boolean success = sp.checkAddToCartSuccess();
            Assert.assertTrue(success, "Success message for add to cart not displayed");
            
        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
