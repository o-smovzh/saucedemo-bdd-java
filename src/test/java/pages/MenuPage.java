package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MenuPage extends BasePage {

    private static final By BURGER_BTN  = By.id("react-burger-menu-btn");
    private static final By LOGOUT_LINK = By.id("logout_sidebar_link");
    private static final By MENU_WRAP   = By.cssSelector(".bm-menu-wrap");

    public void openMenu() {
        click(BURGER_BTN);
        wait.until(ExpectedConditions.attributeContains(MENU_WRAP, "aria-hidden", "false"));
    }

    public void logout() {
        openMenu();
        click(LOGOUT_LINK);
    }
}
