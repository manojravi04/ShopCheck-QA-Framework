package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import utils.ConfigReader;

import java.util.List;

public class CheckoutTest extends BaseTest {

    @Test
    public void completeCheckoutTest() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));

        inventoryPage.addToCart("Sauce Labs Backpack");

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1");

        inventoryPage.openCart();

        CartPage cartPage = new CartPage(driver);

        Assert.assertEquals(cartPage.getCartTitle(), "Your Cart");
        Assert.assertEquals(cartPage.getItemNames(), List.of("Sauce Labs Backpack"));

        cartPage.clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCheckoutInfo("Manoj", "Test", "L6Y123");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getCheckoutOverviewTitle(), "Checkout: Overview");

        checkoutPage.clickFinish();

        Assert.assertEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!");
    }

    @Test
    public void orderTotalTest() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bike Light");
        inventoryPage.openCart();
        new CartPage(driver).clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInfo("Manoj", "Test", "L6Y123");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getItemTotal(), checkoutPage.getSumOfItemPrices());
        Assert.assertEquals(checkoutPage.getTotal(), checkoutPage.getItemTotal().add(checkoutPage.getTax()));
    }

    @DataProvider
    public Object[][] missingFields() {
        return new Object[][]{
                {"missing first name", "", "Test", "L6Y123", "First Name is required"},
                {"missing last name", "Manoj", "", "L6Y123", "Last Name is required"},
                {"missing postal code", "Manoj", "Test", "", "Postal Code is required"},
        };
    }

    @Test(dataProvider = "missingFields")
    public void requiredFieldTest(String scenario, String firstName, String lastName, String postalCode, String expectedError) {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.openCart();
        new CartPage(driver).clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInfo(firstName, lastName, postalCode);
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: " + expectedError);
    }
}
