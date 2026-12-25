package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

import java.math.BigDecimal;

public class CheckoutPage {
    private WebDriver driver;

    private By firstNameInput = By.id("first-name");
    private By lastNameInput = By.id("last-name");
    private By postalCodeInput = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.cssSelector("[data-test='finish']");
    private By confirmationMessage = By.className("complete-header");
    private By checkoutOverviewTitle = By.className("title");
    private By errorMessage = By.cssSelector("[data-test='error']");
    private By itemPrices = By.className("inventory_item_price");
    private By itemTotal = By.className("summary_subtotal_label");
    private By tax = By.className("summary_tax_label");
    private By total = By.className("summary_total_label");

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

    public String getErrorMessage() {
        return WaitUtils.waitForElementVisible(driver, errorMessage).getText();
    }

    public String getLastName() {
        return WaitUtils.waitForElementVisible(driver, lastNameInput).getAttribute("value");
    }

    public BigDecimal getSumOfItemPrices() {
        WaitUtils.waitForElementVisible(driver, finishButton);
        return driver.findElements(itemPrices).stream()
                .map(price -> toAmount(price.getText()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getItemTotal() {
        return toAmount(WaitUtils.waitForElementVisible(driver, itemTotal).getText());
    }

    public BigDecimal getTax() {
        return toAmount(WaitUtils.waitForElementVisible(driver, tax).getText());
    }

    public BigDecimal getTotal() {
        return toAmount(WaitUtils.waitForElementVisible(driver, total).getText());
    }

    // "Item total: $39.98" -> 39.98
    private static BigDecimal toAmount(String text) {
        return new BigDecimal(text.substring(text.indexOf('$') + 1));
    }
}
