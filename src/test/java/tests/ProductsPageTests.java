package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import static org.testng.Assert.assertTrue;

public class ProductsPageTests extends BaseTest {

    @AfterMethod
    public void cleanCart() {
        cartPage.resetCart();
    }

    @Test
    public void addSingleProductToCart() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(1);
        productsPage.openCart();

        assertTrue(cartPage.getAddedProductNames().size() == 1,
                "Cart should contain exactly 1 product");
    }

    @Test
    public void addMultipleProductsToCart() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(3);
        productsPage.openCart();

        assertTrue(cartPage.getAddedProductNames().size() == 3,
                "Cart should contain exactly 3 products");
    }

    @Test
    public void openCartFromProductsPage() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.openCart();

        assertTrue(driver.getCurrentUrl().contains("cart.html"),
                "User should be redirected to the cart page");
    }

    @Test
    public void openBurgerMenu() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.openBurgerMenu();

        assertTrue(productsPage.isLogoutVisible(),
                "Logout option should be visible when burger menu is opened");
    }
}
