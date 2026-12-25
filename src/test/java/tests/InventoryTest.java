package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.ProductPage;
import utils.ConfigReader;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

public class InventoryTest extends BaseTest {

    @Test
    public void sortByNameTest() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));
        List<String> names = inventoryPage.getProductNames();

        inventoryPage.sortBy("Name (Z to A)");
        Assert.assertEquals(inventoryPage.getProductNames(), names.stream().sorted(Comparator.reverseOrder()).toList());

        inventoryPage.sortBy("Name (A to Z)");
        Assert.assertEquals(inventoryPage.getProductNames(), names.stream().sorted().toList());
    }

    @Test
    public void sortByPriceTest() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));
        List<BigDecimal> prices = inventoryPage.getProductPrices();

        inventoryPage.sortBy("Price (low to high)");
        Assert.assertEquals(inventoryPage.getProductPrices(), prices.stream().sorted().toList());

        inventoryPage.sortBy("Price (high to low)");
        Assert.assertEquals(inventoryPage.getProductPrices(), prices.stream().sorted(Comparator.reverseOrder()).toList());
    }

    @Test
    public void openProductTest() {
        loginAs(ConfigReader.get("username")).openProduct("Sauce Labs Bike Light");

        Assert.assertEquals(new ProductPage(driver).getProductName(), "Sauce Labs Bike Light");
    }
}
