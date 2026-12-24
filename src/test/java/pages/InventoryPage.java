package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class InventoryPage {
    private WebDriver driver;

    private By inventoryContainer = By.id("inventory_container");
    private By inventoryTitle = By.className("title");
    private By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    private By cartIcon = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        // The title element exists on every page, so wait for something only this page has.
        WaitUtils.waitForElementVisible(driver, inventoryContainer);
    }

    public String getPageTitle() {
        return WaitUtils.waitForElementVisible(driver, inventoryTitle).getText();
    }

    public void addBackpackToCart() {
        WaitUtils.waitForElementClickable(driver, addBackpackButton).click();
    }

    public void openCart() {
        WaitUtils.waitForElementClickable(driver, cartIcon).click();
    }

    public String getCartBadgeCount() {
        return WaitUtils.waitForElementVisible(driver, cartBadge).getText();
    }
}