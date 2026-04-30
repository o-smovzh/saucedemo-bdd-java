package steps;

import io.cucumber.java.en.*;
import org.testng.Assert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;

public class CartCheckoutSteps {

    private final InventoryPage inventory = new InventoryPage();
    private final CartPage      cart      = new CartPage();
    private final CheckoutPage  checkout  = new CheckoutPage();

    @Given("I have added item at index {int} to the cart")
    public void iHaveAddedItemAtIndex(int index) {
        inventory.addItemToCartByIndex(index);
    }

    @Given("I navigate to the cart page")
    public void iNavigateToCartPage() {
        inventory.goToCart();
    }

    @Then("the cart should contain {int} item")
    public void cartShouldContain(int count) {
        Assert.assertEquals(cart.getCartItemCount(), count,
                "Cart item count mismatch");
    }

    @When("I remove the first item from the cart")
    public void iRemoveFirstItem() {
        cart.removeFirstItem();
    }

    @Then("the cart should be empty")
    public void cartShouldBeEmpty() {
        Assert.assertTrue(cart.isCartEmpty(), "Cart is not empty");
    }

    @When("I click continue shopping")
    public void iClickContinueShopping() {
        cart.clickContinueShopping();
    }

    @When("I click checkout")
    public void iClickCheckout() {
        cart.clickCheckout();
    }

    @Then("I should be on checkout step one")
    public void iShouldBeOnCheckoutStepOne() {
        Assert.assertTrue(checkout.isOnStepOne(),
                "Expected checkout step one but was: " + checkout.getDriver().getCurrentUrl());
    }

    @Then("I should be on checkout step two")
    public void iShouldBeOnCheckoutStepTwo() {
        Assert.assertTrue(checkout.isOnStepTwo(),
                "Expected checkout step two but was: " + checkout.getDriver().getCurrentUrl());
    }

    @When("I enter last name {string} and postal code {string}")
    public void iEnterLastNameAndPostalCode(String lastName, String postalCode) {
        checkout.enterLastName(lastName);
        checkout.enterPostalCode(postalCode);
    }

    @When("I enter first name {string} and last name {string}")
    public void iEnterFirstAndLastName(String firstName, String lastName) {
        checkout.enterFirstName(firstName);
        checkout.enterLastName(lastName);
    }

    @When("I click continue on checkout")
    public void iClickContinueOnCheckout() {
        checkout.clickContinue();
    }

    @When("I fill in checkout info with first name {string} last name {string} postal code {string}")
    public void iFillCheckoutInfo(String first, String last, String zip) {
        checkout.fillCheckoutInfo(first, last, zip);
    }

    @When("I click finish")
    public void iClickFinish() {
        checkout.clickFinish();
    }

    @Then("the order should be confirmed with a thank you message")
    public void orderShouldBeConfirmed() {
        Assert.assertTrue(checkout.isOrderConfirmed(),
                "Order confirmation not shown");
    }

    @Then("I should see a checkout error containing {string}")
    public void checkoutErrorContaining(String text) {
        Assert.assertTrue(checkout.isErrorDisplayed(), "Checkout error not shown");
        Assert.assertTrue(checkout.getErrorMessage().contains(text),
                "Error did not contain: " + text);
    }
}
