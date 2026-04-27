package com.automation.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pageObjects.HomePage;
import com.automation.pageObjects.LoginPage;
import com.automation.pageObjects.SearchPage;
import com.automation.pageObjects.CheckoutPage;

public class TC004_EndToEndTest extends BaseClass {

    @Test
    public void endToEndTest() {
        try {
            // 1. Login
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            LoginPage lp = new LoginPage(driver);
            lp.setEmail(readconfig.getEmail());
            lp.setPassword(readconfig.getPassword());
            lp.clickLogin();

            // 1.5 Clear Cart (Deletes any out-of-stock items from previous runs)
            driver.get(baseURL + "index.php?route=checkout/cart");
            while (driver.findElements(org.openqa.selenium.By.xpath("//table//button[@data-original-title='Remove' or @title='Remove']")).size() > 0) {
                try {
                    driver.findElement(org.openqa.selenium.By.xpath("//table//button[@data-original-title='Remove' or @title='Remove']")).click();
                    Thread.sleep(1500);
                } catch (Exception ex) {
                    break;
                }
            }
            driver.get(baseURL); // Go back to Home Page

            // 2. Search Product
            hp.enterProductName("HP LP3065");
            hp.clickSearch();

            // 3. Add to Cart
            SearchPage sp = new SearchPage(driver);
            sp.clickAddToCart(); // Redirects to Product Page
            
            // Click Add to Cart on the product page
            driver.findElement(org.openqa.selenium.By.id("button-cart")).click();
            
            Assert.assertTrue(sp.checkAddToCartSuccess(), "Failed to add product to cart");

            // 4. Go to Checkout
            Thread.sleep(2000); // Wait for the success banner animation to finish
            hp.clickCheckout();
            
            CheckoutPage cp = new CheckoutPage(driver);
            Assert.assertTrue(cp.isCheckoutPageDisplayed(), "Checkout page did not load");
            
            System.out.println("End to End Test flow up to Checkout page completed successfully.");

        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
