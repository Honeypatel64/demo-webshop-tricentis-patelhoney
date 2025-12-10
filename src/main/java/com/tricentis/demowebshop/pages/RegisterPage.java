package com.tricentis.demowebshop.pages;

import com.tricentis.demowebshop.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class RegisterPage extends Utility {
    @CacheLookup
    @FindBy(xpath = "//h1[normalize-space()='Register']")
    WebElement registerPageTitle;

    @CacheLookup
//    @FindBy(xpath = "//input[@id='gender-male']")
//    List<WebElement> genderRadioButton;

    @FindBy(id = "gender-female")
    WebElement femaleRadio;
    @FindBy(id = "gender-male")
    WebElement maleRadio;

    @CacheLookup
    @FindBy(id = "FirstName")
    WebElement firstNameField;

    @CacheLookup
    @FindBy(id = "LastName")
    WebElement lastNameField;

    @CacheLookup
    @FindBy(id = "Email")
    WebElement emailField;

    @CacheLookup
    @FindBy(name = "Password")
    WebElement passwordField;

    @CacheLookup
    @FindBy(name = "ConfirmPassword")
    WebElement confirmPasswordField;

    @CacheLookup
    @FindBy(xpath = "//input[@id='register-button']")
    WebElement registerButton;

    @CacheLookup
    @FindBy(className = "field-validation-error")
    List<WebElement> errorMessage;

    @CacheLookup
    @FindBy(xpath = "//div[@class='result']")
    WebElement registrationSuccessMessage;

    @CacheLookup
    @FindBy(xpath = "//input[@value='Continue']")
    WebElement continueButton;
    @FindBy(xpath = "//span[@class='field-validation-error']")
    List<WebElement> errorList;





    public String getPageTitleText() {
        String message = getTextFromElement(registerPageTitle);
        // CustomListeners.test.log(Status.PASS, "Get Welcome Text");
        return message;
    }
//    public void selectGender(String gender) {        //list
//        for (WebElement menu : genderRadioButton) {
//            if (menu.getText().equalsIgnoreCase(gender)) {
//                menu.click();
//                break;
//            }
//        }
//    }
    public void enterFirstName(String firstName) {
        sendTextToElement(firstNameField, firstName);
    }
    public void enterLastName(String lastName) {
        sendTextToElement(lastNameField, lastName);
    }

    public void enterEmail(String email) {
        sendTextToElement(emailField, email);
        //CustomListeners.test.log(Status.PASS, "Enter EmailId " + email);
    }

    public void enterPassword(String password) {
        sendTextToElement(passwordField, password);
        //CustomListeners.test.log(Status.PASS, "Enter Password " + password);
    }
    public void enterConfirmPassword(String confPassword) {
        sendTextToElement(confirmPasswordField, confPassword);
        //CustomListeners.test.log(Status.PASS, "Enter Password " + password);
    }



    public String clickRegisterButton() {
        clickOnElement(registerButton);
        return null;
    }


    public String getErrorMessage(String field) {        //list
        for (WebElement menu : errorMessage) {
            if (menu.getText().equalsIgnoreCase(field)) {
                return menu.getText();
            }
        }
        return null;

    }
    public String getRegistrationSuccessMessage() {
        String message = getTextFromElement(registrationSuccessMessage);
        //CustomListeners.test.log(Status.PASS, "Click on loginButton");
        return message;

    }
    public void clickContinueButton() {
        clickOnElement(continueButton);
        //CustomListeners.test.log(Status.PASS, "Click on loginButton");
    }
    public void selectGender(String gender) {
        if (gender.equalsIgnoreCase("Male")) {
            clickOnElement(maleRadio);
        } else {
            clickOnElement(femaleRadio);
        }
    }
    public boolean getErrorMessageNew(String errorMessage) {
        for (WebElement errormessageList : errorList) {
            if (errormessageList.getText().equalsIgnoreCase(errorMessage)) {
                return true;
            }
        }
        return false;
    }
}
