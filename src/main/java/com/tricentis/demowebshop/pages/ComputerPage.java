package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ComputerPage extends Utility {
    @CacheLookup
    @FindBy(xpath ="//ul[@class='top-menu']//a[normalize-space()='Computers']")
    WebElement getTitle;

    @CacheLookup
    @FindBy(xpath = "//a[@title='Show products in category Desktops'][normalize-space()='Desktops']")
    List<WebElement> subMenuList;


    public String getPageTitleText() {
        return getTextFromElement(getTitle);
    }

    public void clickOnSunMenu(String subTab){        //list
        for (WebElement menu : subMenuList) {
            if (menu.getText().equalsIgnoreCase(subTab)) {
                menu.click();
                break;
            }
        }
    }
}
