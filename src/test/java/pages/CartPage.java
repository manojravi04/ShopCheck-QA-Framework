package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CartPage {
    private WebDriver driver;

    private By cartTitle = By.className("title");
    private By backpackItem = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");
    private By removeButton = By.id("remove-sauce-labs-backpack");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        // The title element exists on every page, so wait for something only this page has.
        WaitUtils.waitForElementVisible(driver, checkoutButton);
    }

    public String getCartTitle() {
        return WaitUtils.waitForElementVisible(driver, cartTitle).getText();
    }

    public String getItemName() {
        return WaitUtils.waitForElementVisible(driver, backpackItem).getText();
    }

    public void removeItem() {
        WaitUtils.waitForElementClickable(driver, removeButton).click();
    }

    public void clickCheckout() {
        WaitUtils.waitForElementClickable(driver, checkoutButton).click();
    }
}