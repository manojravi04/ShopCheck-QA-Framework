package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.ProductPage;
import utils.ConfigReader;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

/**
 * Defects documented in docs/bug-reports.md. Each test asserts the correct behaviour and expects that
 * assertion to fail, so the suite stays green while the bug exists and goes red once it is fixed.
 */
public class KnownBugsTest extends BaseTest {

    private static final String BUGGY_USER = "problem_user";

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-001.*")
    public void bug001ItemTotalIsNotRounded() {
        InventoryPage inventoryPage = loginAs(ConfigReader.get("username"));
        inventoryPage.addToCart("Sauce Labs Bike Light");
        inventoryPage.addToCart("Sauce Labs Fleece Jacket");
        inventoryPage.openCart();
        new CartPage(driver).clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInfo("Manoj", "Test", "L6Y123");
        checkoutPage.clickContinue();

        Assert.assertEquals(checkoutPage.getItemTotal(), checkoutPage.getSumOfItemPrices(), "BUG-001");
    }

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-002.*")
    public void bug002EmptyCartCanBeOrdered() {
        loginAs(ConfigReader.get("username")).openCart();
        new CartPage(driver).clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInfo("Manoj", "Test", "L6Y123");
        checkoutPage.clickContinue();
        checkoutPage.clickFinish();

        Assert.assertNotEquals(checkoutPage.getConfirmationMessage(), "Thank you for your order!", "BUG-002");
    }

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-003.*")
    public void bug003LastNameCannotBeEntered() {
        InventoryPage inventoryPage = loginAs(BUGGY_USER);
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.openCart();
        new CartPage(driver).clickCheckout();

        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCheckoutInfo("Manoj", "Test", "L6Y123");

        Assert.assertEquals(checkoutPage.getLastName(), "Test", "BUG-003");
    }

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-004.*")
    public void bug004SomeProductsCannotBeAddedToCart() {
        InventoryPage inventoryPage = loginAs(BUGGY_USER);
        inventoryPage.addToCart("Sauce Labs Fleece Jacket");
        inventoryPage.openCart();

        Assert.assertEquals(new CartPage(driver).getItemNames(), List.of("Sauce Labs Fleece Jacket"), "BUG-004");
    }

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-005.*")
    public void bug005ItemsCannotBeRemovedFromProductList() {
        InventoryPage inventoryPage = loginAs(BUGGY_USER);
        inventoryPage.addToCart("Sauce Labs Backpack");
        inventoryPage.addToCart("Sauce Labs Bike Light");
        inventoryPage.removeFromCart("Sauce Labs Backpack");

        Assert.assertEquals(inventoryPage.getCartBadgeCount(), "1", "BUG-005");
    }

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-006.*")
    public void bug006ProductLinkOpensWrongProduct() {
        loginAs(BUGGY_USER).openProduct("Sauce Labs Backpack");

        Assert.assertEquals(new ProductPage(driver).getProductName(), "Sauce Labs Backpack", "BUG-006");
    }

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-007.*")
    public void bug007SortingHasNoEffect() {
        InventoryPage inventoryPage = loginAs(BUGGY_USER);
        List<String> names = inventoryPage.getProductNames();

        inventoryPage.sortBy("Name (Z to A)");

        Assert.assertEquals(inventoryPage.getProductNames(),
                names.stream().sorted(Comparator.reverseOrder()).toList(), "BUG-007");
    }

    @Test(expectedExceptions = AssertionError.class, expectedExceptionsMessageRegExp = "(?s)BUG-008.*")
    public void bug008AllProductsShowTheSameImage() {
        List<String> images = loginAs(BUGGY_USER).getImageSources();

        Assert.assertEquals(new HashSet<>(images).size(), images.size(), "BUG-008");
    }
}
