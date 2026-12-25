package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class CartPage {
    private WebDriver driver;

    private By cartTitle = By.className("title");
    private By itemNames = By.className("inventory_item_name");
    private By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        // The title element exists on every page, so wait for something only this page has.
        WaitUtils.waitForElementVisible(driver, checkoutButton);
    }

    public String getCartTitle() {
        return WaitUtils.waitForElementVisible(driver, cartTitle).getText();
    }

    public List<String> getItemNames() {
        return driver.findElements(itemNames).stream().map(WebElement::getText).toList();
    }

    public void removeItem(String productName) {
        By removeButton = By.id("remove-" + productName.toLowerCase().replace(" ", "-"));
        WaitUtils.waitForElementClickable(driver, removeButton).click();
    }

    public void clickCheckout() {
        WaitUtils.waitForElementClickable(driver, checkoutButton).click();
    }
}
