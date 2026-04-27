package com.automation.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//span[text()='My Account']")
    WebElement lnkMyAccount;

    @FindBy(linkText = "Register")
    WebElement lnkRegister;

    @FindBy(linkText = "Login")
    WebElement lnkLogin;

    @FindBy(name = "search")
    WebElement txtSearch;

    @FindBy(xpath = "//div[@id='search']//button")
    WebElement btnSearch;

    @FindBy(xpath = "//span[text()='Shopping Cart']")
    WebElement lnkShoppingCart;

    @FindBy(xpath = "//span[text()='Checkout']")
    WebElement lnkCheckout;

    public void clickMyAccount() {
        lnkMyAccount.click();
    }

    public void clickRegister() {
        lnkRegister.click();
    }

    public void clickLogin() {
        lnkLogin.click();
    }

    public void enterProductName(String pName) {
        txtSearch.sendKeys(pName);
    }

    public void clickSearch() {
        btnSearch.click();
    }

    public void clickShoppingCart() {
        lnkShoppingCart.click();
    }

    public void clickCheckout() {
        lnkCheckout.click();
    }
}
