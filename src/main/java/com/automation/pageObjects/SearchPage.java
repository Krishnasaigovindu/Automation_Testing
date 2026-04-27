package com.automation.pageObjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage {

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//div[@class='caption']//a")
    List<WebElement> searchResults;

    @FindBy(xpath = "//span[text()='Add to Cart']")
    WebElement btnAddToCart;

    @FindBy(xpath = "//div[contains(@class,'alert-success')]")
    WebElement msgSuccess;

    public boolean isProductExist(String productName) {
        for (WebElement result : searchResults) {
            if (result.getText().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    public void clickAddToCart() {
        btnAddToCart.click();
    }

    public boolean checkAddToCartSuccess() {
        try {
            return msgSuccess.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
