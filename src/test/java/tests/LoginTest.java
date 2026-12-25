package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {
        Assert.assertEquals(loginAs(ConfigReader.get("username")).getPageTitle(), "Products");
    }

    @DataProvider
    public Object[][] rejectedLogins() {
        String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");

        return new Object[][]{
                {"unknown user", "wrong_user", "wrong_password", "Username and password do not match"},
                {"wrong password", username, "wrong_password", "Username and password do not match"},
                {"locked out user", "locked_out_user", password, "this user has been locked out"},
                {"empty username", "", password, "Username is required"},
                {"empty password", username, "", "Password is required"},
        };
    }

    @Test(dataProvider = "rejectedLogins")
    public void invalidLoginTest(String scenario, String username, String password, String expectedError) {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains(expectedError), "Unexpected error message: " + error);
    }
}
