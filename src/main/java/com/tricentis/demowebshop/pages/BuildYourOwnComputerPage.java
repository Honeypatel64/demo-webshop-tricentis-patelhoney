package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class BuildYourOwnComputerPage extends Utility {
    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Build your own computer']")
    WebElement getTitle;

    @CacheLookup
    @FindBy(id = "product_attribute_16_5_4")
    WebElement processorDropdown;

    @CacheLookup
    @FindBy(id = "//select[@id='product_attribute_16_6_5']")
    WebElement ramDropdown;

    @CacheLookup
    @FindBy(id = "product_attribute_16_3_6_18")
    WebElement hDDRadioButton;

    @CacheLookup
    @FindBy(id = "product_attribute_16_4_7_20")
    WebElement osButton;

    @CacheLookup
    @FindBy(id = "product_attribute_16_8_8_22")
    WebElement softwareCheckBox;

    @CacheLookup
    @FindBy(id = "add-to-cart-button-16")
    WebElement addToCartButton;

    @CacheLookup
    @FindBy(xpath = "//p[@class='content']")
    WebElement productAddedMessage;





    public String getPageTitleText() {
        return getTextFromElement(getTitle);
    }
    public void selectProcessor(String processorName) {
        selectByVisibleTextFromDropDown(processorDropdown, "2.2 GHz Intel Pentium Dual-Core E2200");

    }
    public void selectRam(String ramGB) {
        selectByVisibleTextFromDropDown(ramDropdown, "2 GB");

    }
    public void selectHdd(String hDdGB) {
        clickOnElement(hDDRadioButton);

    }
    public void selectOS(String oSName) {
        clickOnElement(osButton);

    }
    public void selectSoftware(String softwareName) {
        clickOnElement(softwareCheckBox);

    }
    public void clickAddToCart() {        // single
        clickOnElement(addToCartButton);
    }
    public String getSuccessMessage() {
        return getTextFromElement(productAddedMessage);
    }
}
