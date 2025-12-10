package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class DesktopsPage extends Utility {
    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Desktops']")
    WebElement desktopPageTitle;

    @CacheLookup
    @FindBy(id = "products-orderby")
    WebElement sortByDropdown;

    @CacheLookup
    @FindBy(id = "products-pagesize")
    WebElement displayDropdown;

    @CacheLookup
    @FindBy(xpath = "//div[@class='product-grid']")
    List<WebElement> productNameList;


    public String getPageTitleText() {
        String message = getTextFromElement(desktopPageTitle);
        // CustomListeners.test.log(Status.PASS, "Get Welcome Text");
        return message;
    }
    public void selectSortBy(String position) {
        selectByVisibleTextFromDropDown(sortByDropdown, "Name: Z to A");

    }
    public void selectDisplay(String number) {
        selectByVisibleTextFromDropDown(displayDropdown, "12");

    }
    public void clickOnProduct(String productName){        //list
        for (WebElement menu : productNameList) {
            if (menu.getText().equalsIgnoreCase(productName)) {
                menu.click();
                break;
            }
        }
    }

}
