package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckoutPage {
    private WebDriver driver;

    private By firstNameInput = By.id("first-name");
    private By lastNameInput = By.id("last-name");
    private By postalCodeInput = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.cssSelector("[data-test='finish']");
    private By confirmationMessage = By.className("complete-header");
    private By checkoutOverviewTitle = By.className("title");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterCheckoutInfo(String firstName, String lastName, String postalCode) {
        WaitUtils.waitForElementVisible(driver, firstNameInput).clear();
        WaitUtils.waitForElementVisible(driver, firstNameInput).sendKeys(firstName);

        WaitUtils.waitForElementVisible(driver, lastNameInput).clear();
        WaitUtils.waitForElementVisible(driver, lastNameInput).sendKeys(lastName);

        WaitUtils.waitForElementVisible(driver, postalCodeInput).clear();
        WaitUtils.waitForElementVisible(driver, postalCodeInput).sendKeys(postalCode);
    }

    public void clickContinue() {
        WaitUtils.waitForElementClickable(driver, continueButton).click();
    }

    public String getCheckoutOverviewTitle() {
        // The previous step has a title too, so wait for the overview's own button.
        WaitUtils.waitForElementVisible(driver, finishButton);
        return WaitUtils.waitForElementVisible(driver, checkoutOverviewTitle).getText();
    }

    public void clickFinish() {
        WaitUtils.waitForElementClickable(driver, finishButton).click();
    }

    public String getConfirmationMessage() {
        return WaitUtils.waitForElementVisible(driver, confirmationMessage).getText();
    }
}