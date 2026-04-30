package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryPage extends BasePage {

    private static final By PAGE_TITLE    = By.cssSelector(".title");
    private static final By SORT_DROPDOWN = By.cssSelector("[data-test='product-sort-container']");
    private static final By PRODUCT_NAMES = By.cssSelector(".inventory_item_name");
    private static final By PRODUCT_PRICES= By.cssSelector(".inventory_item_price");
    private static final By ADD_BTN       = By.cssSelector("[data-test^='add-to-cart']");
    private static final By CART_BADGE    = By.cssSelector(".shopping_cart_badge");
    private static final By CART_ICON     = By.cssSelector(".shopping_cart_link");

    public void sortBy(String value) {
        new Select(waitForVisible(SORT_DROPDOWN)).selectByValue(value);
    }

    public void addItemToCartByIndex(int index) {
        driver.findElements(ADD_BTN).get(index).click();
    }

    public void addFirstItemToCart() { addItemToCartByIndex(0); }

    public void goToCart()           { click(CART_ICON); }

    public String getPageTitle()     { return getText(PAGE_TITLE); }

    public List<String> getProductNames() {
        return driver.findElements(PRODUCT_NAMES)
                .stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return driver.findElements(PRODUCT_PRICES)
                .stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .collect(Collectors.toList());
    }

    public int getCartBadgeCount() {
        if (!isDisplayed(CART_BADGE)) return 0;
        return Integer.parseInt(getText(CART_BADGE));
    }

    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory");
    }
}
