package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventorySteps {

    private final LoginPage loginPage     = new LoginPage();
    private final InventoryPage inventory = new InventoryPage();

    @Given("I am logged in as {string}")
    public void iAmLoggedInAs(String username) {
        loginPage.navigateTo();
        loginPage.login(username, "secret_sauce");
    }

    @Then("the inventory page should display {int} products")
    public void inventoryShouldDisplay(int count) {
        Assert.assertEquals(inventory.getProductNames().size(), count, "Product count mismatch");
    }

    @When("I sort products by {string}")
    public void iSortProductsBy(String sortValue) {
        inventory.sortBy(sortValue);
    }

    @Then("the products should be sorted alphabetically A to Z")
    public void productsSortedAZ() {
        List<String> names  = inventory.getProductNames();
        List<String> sorted = new ArrayList<>(names);
        Collections.sort(sorted);
        Assert.assertEquals(names, sorted, "Products not sorted A→Z");
    }

    @Then("the products should be sorted alphabetically Z to A")
    public void productsSortedZA() {
        List<String> names  = inventory.getProductNames();
        List<String> sorted = new ArrayList<>(names);
        sorted.sort(Collections.reverseOrder());
        Assert.assertEquals(names, sorted, "Products not sorted Z→A");
    }

    @Then("the products should be sorted by price ascending")
    public void productsSortedPriceLowHigh() {
        List<Double> prices = inventory.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Price at index " + i + " is not <= price at " + (i + 1));
        }
    }

    @Then("the products should be sorted by price descending")
    public void productsSortedPriceHighLow() {
        List<Double> prices = inventory.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) >= prices.get(i + 1),
                    "Price at index " + i + " is not >= price at " + (i + 1));
        }
    }

    @When("I add item at index {int} to the cart")
    public void iAddItemAtIndex(int index) {
        inventory.addItemToCartByIndex(index);
    }

    @Then("the cart badge should show {int}")
    public void cartBadgeShouldShow(int expected) {
        Assert.assertEquals(inventory.getCartBadgeCount(), expected, "Cart badge count mismatch");
    }

    @Then("I should be on the inventory page")
    public void iShouldBeOnInventoryPage() {
        Assert.assertTrue(inventory.isOnInventoryPage(),
                "Expected inventory page but was: " + inventory.getDriver().getCurrentUrl());
    }
}
