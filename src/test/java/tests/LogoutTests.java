package tests;

import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class LogoutTests extends BaseTest {

    @Test
    public void logoutFromProductsPage() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.logout();
        assertTrue(driver.getCurrentUrl().contains("saucedemo.com"), "User should be redirected to login page after logout");
    }
}
