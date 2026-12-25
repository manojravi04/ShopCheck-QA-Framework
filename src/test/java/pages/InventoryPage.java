package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utils.WaitUtils;

import java.math.BigDecimal;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;

    private By inventoryContainer = By.id("inventory_container");
    private By inventoryTitle = By.className("title");
    private By sortDropdown = By.className("product_sort_container");
    private By productNames = By.className("inventory_item_name");
    private By productPrices = By.className("inventory_item_price");
    private By productImages = By.cssSelector("img.inventory_item_img");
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

    public void addToCart(String productName) {
        WaitUtils.waitForElementClickable(driver, By.id("add-to-cart-" + toId(productName))).click();
    }

    public void removeFromCart(String productName) {
        WaitUtils.waitForElementClickable(driver, By.id("remove-" + toId(productName))).click();
    }

    public void sortBy(String optionText) {
        new Select(WaitUtils.waitForElementVisible(driver, sortDropdown)).selectByVisibleText(optionText);
    }

    public List<String> getProductNames() {
        return driver.findElements(productNames).stream().map(WebElement::getText).toList();
    }

    public List<BigDecimal> getProductPrices() {
        return driver.findElements(productPrices).stream()
                .map(price -> new BigDecimal(price.getText().replace("$", "")))
                .toList();
    }

    public List<String> getImageSources() {
        return driver.findElements(productImages).stream().map(image -> image.getAttribute("src")).toList();
    }

    public void openProduct(String productName) {
        WaitUtils.waitForElementClickable(driver, By.linkText(productName)).click();
    }

    public void openCart() {
        WaitUtils.waitForElementClickable(driver, cartIcon).click();
    }

    public String getCartBadgeCount() {
        return WaitUtils.waitForElementVisible(driver, cartBadge).getText();
    }

    // "Sauce Labs Bike Light" has the button id "add-to-cart-sauce-labs-bike-light".
    private static String toId(String productName) {
        return productName.toLowerCase().replace(" ", "-");
    }
}
