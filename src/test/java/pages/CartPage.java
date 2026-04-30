package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends BasePage {

    private static final By CART_ITEMS      = By.cssSelector(".cart_item");
    private static final By ITEM_NAMES      = By.cssSelector(".inventory_item_name");
    private static final By REMOVE_BTNS     = By.cssSelector("[data-test^='remove']");
    private static final By CHECKOUT_BTN    = By.id("checkout");
    private static final By CONTINUE_BTN    = By.id("continue-shopping");

    public void removeFirstItem()       { driver.findElements(REMOVE_BTNS).get(0).click(); }
    public void clickCheckout()         { click(CHECKOUT_BTN); }
    public void clickContinueShopping() { click(CONTINUE_BTN); }

    public int getCartItemCount()       { return driver.findElements(CART_ITEMS).size(); }
    public boolean isCartEmpty()        { return getCartItemCount() == 0; }
    public boolean isOnCartPage()       { return driver.getCurrentUrl().contains("cart"); }

    public List<String> getCartItemNames() {
        return driver.findElements(ITEM_NAMES)
                .stream().map(WebElement::getText).collect(Collectors.toList());
    }
}
