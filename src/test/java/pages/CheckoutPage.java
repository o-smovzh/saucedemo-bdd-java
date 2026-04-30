package pages;

import org.openqa.selenium.By;

public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME  = By.id("first-name");
    private static final By LAST_NAME   = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE    = By.id("continue");
    private static final By FINISH      = By.id("finish");
    private static final By ERROR_MSG   = By.cssSelector("[data-test='error']");
    private static final By CONFIRM_HDR = By.cssSelector(".complete-header");
    private static final By BACK_HOME   = By.id("back-to-products");

    public void enterFirstName(String v)  { type(FIRST_NAME, v); }
    public void enterLastName(String v)   { type(LAST_NAME, v); }
    public void enterPostalCode(String v) { type(POSTAL_CODE, v); }
    public void clickContinue()           { click(CONTINUE); }
    public void clickFinish()             { click(FINISH); }

    public void fillCheckoutInfo(String first, String last, String zip) {
        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(zip);
        clickContinue();
    }

    public boolean isErrorDisplayed()       { return isDisplayed(ERROR_MSG); }
    public String  getErrorMessage()        { return getText(ERROR_MSG); }
    public boolean isOrderConfirmed()       { return isDisplayed(CONFIRM_HDR) && getText(CONFIRM_HDR).toLowerCase().contains("thank you"); }
    public boolean isOnStepOne()            { return driver.getCurrentUrl().contains("checkout-step-one"); }
    public boolean isOnStepTwo()            { return driver.getCurrentUrl().contains("checkout-step-two"); }
    public boolean isOnConfirmationPage()   { return driver.getCurrentUrl().contains("checkout-complete"); }
}
