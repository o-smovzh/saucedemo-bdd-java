package steps;

import io.cucumber.java.en.*;
import pages.MenuPage;

public class LogoutSteps {

    private final MenuPage menu = new MenuPage();

    @When("I open the burger menu and click logout")
    public void iOpenMenuAndLogout() {
        menu.logout();
    }

    @When("I navigate directly to the inventory page")
    public void iNavigateDirectlyToInventory() {
        menu.getDriver().get("https://www.saucedemo.com/inventory.html");
    }
}
