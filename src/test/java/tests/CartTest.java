package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.InventoryPage;
import utils.ConfigReader;

import java.util.List;

public class CartTest extends BaseTest {

    @Test
    public void addMultipleItemsTest() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));

        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Fleece Jacket");
        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "2");

        inventoryPage.openCart();
        Assert.assertEquals(new CartPage(driver).getItemNames(),
                List.of("Sauce Labs Backpack", "Sauce Labs Fleece Jacket"));
    }

    @Test
    public void removeItemFromCartPageTest() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bike Light");
        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.removeItem("Sauce Labs Backpack");

        Assert.assertEquals(cartPage.getItemNames(), List.of("Sauce Labs Bike Light"));
    }

    @Test
    public void removeItemFromProductListTest() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bike Light");

        inventoryPage.removeFromCart("Sauce Labs Backpack");

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");
    }
}
