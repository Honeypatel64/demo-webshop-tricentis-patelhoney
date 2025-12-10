package com.tricentis.demowebshop.steps;

import com.tricentis.demowebshop.pages.HomePage;
import com.tricentis.demowebshop.pages.LoginPage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginPageTest {
    @Given("I am on homepage")
    public void iAmOnHomepage() {

    }

    @When("I click on login link")
    public void iClickOnLoginLink() {
        new HomePage().clickOnLoginLink();
    }


    @Then("I should see the message {string}")
    public void iShouldSeeTheMessage(String message) {
        String expectedText = "Welcome, Please Sign In!";
        String actualText = new LoginPage().getWelcomeText();
        Assert.assertEquals(actualText, expectedText, "message not displayed");
    }

    @And("I enter email {string}")
    public void iEnterEmail(String email) {
        new LoginPage().enterEmail(email);

    }

    @And("I enter password {string}")
    public void iEnterPassword(String password) {
        new LoginPage().enterPassword(password);

    }

    @And("I click on login button")
    public void iClickOnLoginButton() {
        new LoginPage().clickOnLoginButton();

    }

    @Then("I should see the login error message {string}")
    public void iShouldSeeTheLoginErrorMessage(String errorMessage) {
        String expectedMessage = "Login was unsuccessful. Please correct the errors and try again.\n" +
                "The credentials provided are incorrect";
        String actualMessage = new LoginPage().getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message not displayed");

    }

    @Then("I should see the logout link displayed")
    public void iShouldSeeTheLogoutLinkDisplayed() {
        String expectedMessage = "Log out";
        String actualLink = new LoginPage().getLogoutLink();
        Assert.assertEquals(actualLink,expectedMessage , "Logout link not displayed");

    }

    @Then("I should see the login link displayed")
    public void iShouldSeeTheLoginLinkDisplayed() {
        String expectedMessage = "Login link";
        String actualLink = new LoginPage().getLoginLink();
        Assert.assertEquals(actualLink,expectedMessage , "Login link is not displayed");
    }

    @And("I click on logout link")
    public void iClickOnLogoutLink() {
        new LoginPage().getLogoutLink();

    }
}
