package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.LoginPage;
import pages.InventoryPage;

public class LoginSteps {

    private final LoginPage loginPage     = new LoginPage();
    private final InventoryPage inventory = new InventoryPage();

    @Given("I am on the SauceDemo login page")
    public void iAmOnTheLoginPage() {
        loginPage.navigateTo();
    }

    @When("I enter username {string} and password {string}")
    public void iEnterCredentials(String username, String password) {
        if (!username.isEmpty()) loginPage.enterUsername(username);
        if (!password.isEmpty()) loginPage.enterPassword(password);
    }

    @When("I click the login button")
    public void iClickLoginButton() {
        loginPage.clickLogin();
    }

    @Then("I should be redirected to the inventory page")
    public void iShouldBeOnInventoryPage() {
        Assert.assertTrue(inventory.isOnInventoryPage(),
                "Expected inventory page but URL was: " + loginPage.getDriver().getCurrentUrl());
    }

    @Then("the page title should be {string}")
    public void thePageTitleShouldBe(String expectedTitle) {
        Assert.assertEquals(inventory.getPageTitle(), expectedTitle, "Page title mismatch");
    }

    @Then("I should see an error message containing {string}")
    public void iShouldSeeErrorContaining(String expectedText) {
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Error message was not displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedText),
                "Error did not contain: " + expectedText);
    }

    @Then("I should be on the login page")
    public void iShouldBeOnLoginPage() {
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Expected login page but URL was: " + loginPage.getDriver().getCurrentUrl());
    }
}
