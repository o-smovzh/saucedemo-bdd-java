package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final By USERNAME  = By.id("user-name");
    private static final By PASSWORD  = By.id("password");
    private static final By LOGIN_BTN = By.id("login-button");
    private static final By ERROR_MSG = By.cssSelector("[data-test='error']");

    public static final String URL = "https://www.saucedemo.com/";

    public void navigateTo()                  { driver.get(URL); }
    public void enterUsername(String u)        { type(USERNAME, u); }
    public void enterPassword(String p)        { type(PASSWORD, p); }
    public void clickLogin()                   { click(LOGIN_BTN); }
    public boolean isErrorDisplayed()          { return isDisplayed(ERROR_MSG); }
    public String  getErrorMessage()           { return getText(ERROR_MSG); }
    public boolean isOnLoginPage()             { return driver.getCurrentUrl().equals(URL); }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
