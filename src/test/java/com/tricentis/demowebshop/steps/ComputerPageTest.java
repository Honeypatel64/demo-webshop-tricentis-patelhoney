package com.tricentis.demowebshop.steps;

import com.tricentis.demowebshop.pages.*;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class ComputerPageTest {
    @When("I click on the Computers tab")
    public void iClickOnTheComputersTab() {
        new HomePage().clickOnComputersTab();

    }

    @Then("I should see text {string} on Computer page")
    public void iShouldSeeTextOnComputerPage(String expectedText) {
        String expectedText1 = "COMPUTERS";
        String actualTest = new ComputerPage().getPageTitleText();
        Assert.assertEquals(actualTest, expectedText1, "Computers page not displayed");
    }


    @And("I click on the Desktops link")
    public void iClickOnTheDesktopsLink() {
        new ComputerPage().clickOnSunMenu("Desktops");
    }

    @Then("I should see text {string} on Desktops page")
    public void iShouldSeeTextOnDesktopsPage(String desktopsText) {
        String expectedText = "Desktops";
        String actualText = new DesktopsPage().getPageTitleText();
        Assert.assertEquals(actualText, expectedText, "Desktops page not displayed");
    }

    @And("I click on the product name {string}")
    public void iClickOnTheProductName(String productName) {
        new DesktopsPage().clickOnProduct("Build your own computer");
    }

    @And("I select processor {string}")
    public void iSelectProcessor(String processor) {
        new BuildYourOwnComputerPage().selectProcessor(processor);
    }

    @And("I select RAM {string}")
    public void iSelectRAM(String ram) {
        new BuildYourOwnComputerPage().selectRam(ram);
    }

    @And("I select HDD {string}")
    public void iSelectHDD(String hdd) {
        new BuildYourOwnComputerPage().selectHdd(hdd);
    }

    @And("I select OS {string}")
    public void iSelectOS(String os) {
        new BuildYourOwnComputerPage().selectOS(os);
    }

    @And("I select Software {string}")
    public void iSelectSoftware(String software) {
        new BuildYourOwnComputerPage().selectSoftware(software);
    }

    @And("I click on Add to Cart button")
    public void iClickOnAddToCartButton() {
        new BuildYourOwnComputerPage().clickAddToCart();
    }
}
