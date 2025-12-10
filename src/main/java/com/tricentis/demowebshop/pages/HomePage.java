package com.tricentis.demowebshop.pages;

import com.aventstack.extentreports.Status;
import com.tricentis.demowebshop.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Utility {
    @CacheLookup
    @FindBy(linkText = "Log in")
    WebElement loginLink;

    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Welcome, Please Sign In!']")
    WebElement welcomeText;

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Register']")
    WebElement registerLink;


    @CacheLookup
    @FindBy(id = "Email")
    WebElement emailField;

    @CacheLookup
    @FindBy(name = "Password")
    WebElement passwordField;

    @CacheLookup
    @FindBy(xpath = "//input[@value = 'Log in']")
    WebElement loginButton;

    //@CacheLookup
    @FindBy(xpath = "//div[@class = 'validation-summary-errors']")
    WebElement errorMessage;

    @CacheLookup
    @FindBy(xpath = "//a[@class='ico-logout']")
    WebElement logoutLink;

    @CacheLookup
    @FindBy(xpath = "//ul[@class='top-menu']//a[normalize-space()='Computers']\n")
    WebElement computersTab;



    public String getWelcomeText() {
        String message = getTextFromElement(welcomeText);

        return message;
    }

    public void enterEmail(String email) {
        sendTextToElement(emailField, email);

    }

    public void enterPassword(String password) {
        sendTextToElement(passwordField, password);

    }

    public void clickOnLoginButton() {
        clickOnElement(loginButton);

    }
    public void clickOnLoginLink() {
        clickOnElement(loginLink);
    }
    public void clickOnRegisterLink() {
        clickOnElement(registerLink);
    }
    public void clickOnComputersTab() {
        clickOnElement(computersTab);
    }

    public String getErrorMessage() {
        return getTextFromElement(logoutLink);
    }

    public String getLogoutLink() {
        return getTextFromElement(logoutLink);
    }
}
