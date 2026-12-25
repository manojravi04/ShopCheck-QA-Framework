package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ProductPage {
    private WebDriver driver;

    private By productName = By.className("inventory_details_name");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getProductName() {
        return WaitUtils.waitForElementVisible(driver, productName).getText();
    }
}
