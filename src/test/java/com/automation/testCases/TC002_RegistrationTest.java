package com.automation.testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.automation.base.BaseClass;
import com.automation.pageObjects.HomePage;
import com.automation.pageObjects.RegisterPage;
import com.github.javafaker.Faker;

public class TC002_RegistrationTest extends BaseClass {

    @Test
    public void registrationTest() {
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickRegister();

            RegisterPage regpage = new RegisterPage(driver);
            Faker faker = new Faker();

            String password = faker.internet().password();
            
            regpage.setFirstName(faker.name().firstName());
            regpage.setLastName(faker.name().lastName());
            String email = faker.internet().emailAddress();
            regpage.setEmail(email);
            regpage.setTelephone(faker.phoneNumber().cellPhone());
            regpage.setPassword(password);
            regpage.setConfirmPassword(password);
            regpage.setPrivacyPolicy();
            regpage.clickContinue();

            String confmsg = regpage.getConfirmationMsg();
            
            Assert.assertEquals(confmsg, "Your Account Has Been Created!", "Registration failed");
            
            System.out.println("Registered user with email: " + email);
        } catch (Exception e) {
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }
}
