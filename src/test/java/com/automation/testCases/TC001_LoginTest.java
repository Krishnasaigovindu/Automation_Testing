package com.automation.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pageObjects.HomePage;
import com.automation.pageObjects.LoginPage;
import com.automation.pageObjects.MyAccountPage;

public class TC001_LoginTest extends BaseClass {

    @Test
    public void loginTest() {
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            LoginPage lp = new LoginPage(driver);
            lp.setEmail(readconfig.getEmail());
            lp.setPassword(readconfig.getPassword());
            lp.clickLogin();

            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExists();

            Assert.assertTrue(targetPage, "Login failed or My Account page not displayed");
            
            macc.clickLogout();
        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
