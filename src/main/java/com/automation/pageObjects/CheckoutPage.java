package com.automation.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//h1[text()='Checkout']")
    WebElement txtCheckoutHeader;

    @FindBy(id = "button-payment-address")
    WebElement btnBillingContinue;

    @FindBy(id = "button-shipping-address")
    WebElement btnDeliveryContinue;

    @FindBy(id = "button-shipping-method")
    WebElement btnShippingContinue;

    @FindBy(xpath = "//input[@name='agree']")
    WebElement chkTerms;

    @FindBy(id = "button-payment-method")
    WebElement btnPaymentContinue;

    @FindBy(id = "button-confirm")
    WebElement btnConfirmOrder;

    @FindBy(xpath = "//h1[text()='Your order has been placed!']")
    WebElement msgOrderSuccess;

    public boolean isCheckoutPageDisplayed() {
        try {
            return txtCheckoutHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
