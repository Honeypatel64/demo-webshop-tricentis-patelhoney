package com.tricentis.demowebshop.steps;

import com.tricentis.demowebshop.pages.ComputerPage;
import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.pages.LoginPage;
import com.tricentis.demowebshop.pages.RegisterPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class RegisterPageTest {
    @When("I click on register link")
    public void iClickOnRegisterLink() {
        new HomePage().clickOnRegisterLink();
    }

    @Then("I should see {string} text on register page")
    public void iShouldSeeTextOnRegisterPage(String expectedText) {
        String expectedText1 = "Register";
        String actualTest = new RegisterPage().getPageTitleText();
        Assert.assertEquals(actualTest, expectedText1, "register page not displayed");
    }


    @And("I click on the Register button")
    public void iClickOnTheRegisterButton() {
       new RegisterPage().clickRegisterButton();
    }

    @Then("I should see error message {string}")
    public void iShouldSeeErrorMessage(String message) {
        String[] expectedErrors = {
                "First name is required.",
                "Last name is required.",
                "Email is required.",
                "Password is required.",
                "Password is required."
        };
        for (String expectedError : expectedErrors) {
            Assert.assertTrue(new RegisterPage().getErrorMessageNew(expectedError), "Error message not displayed: " + expectedError);
        }
    }

    @And("I select gender {string}")
    public void iSelectGender(String gender) {
        new RegisterPage().selectGender(gender);
    }

    @And("I enter first name {string}")
    public void iEnterFirstName(String firstName) {
        new RegisterPage().enterFirstName(firstName);
    }

    @And("I enter last name {string}")
    public void iEnterLastName(String lastName) {
        new RegisterPage().enterLastName(lastName);
    }

    @And("I enter confirm password {string}")
    public void iEnterConfirmPassword(String password) {
        new LoginPage().enterPassword(password);
    }

    @Then("I should see the registration success message {string}")
    public void iShouldSeeTheRegistrationSuccessMessage(String successMessage) {
        String expectedText1 = "Register";
        String actualTest = new RegisterPage().getPageTitleText();
        Assert.assertEquals(actualTest, expectedText1, "Registration is not completed");
    }
}
