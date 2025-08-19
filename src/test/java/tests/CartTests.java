package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import java.util.List;

import static org.testng.Assert.*;

public class CartTests extends BaseTest {

    @Test
    public void isCartEmpty() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.openCart();
        assertTrue(cartPage.isCartEmpty(), "Cart should be empty");
    }

    @Test
    public void isCartNotEmpty() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(2);
        productsPage.openCart();
        assertFalse(cartPage.isCartEmpty(), "Cart should not be empty");
    }

    @Test
    public void doesCartHasTrueAmountOfProducts() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(3);
        productsPage.openCart();
        assertTrue(cartPage.hasItemsCount(3), "Cart should contain 3 products");
    }

    @Test
    public void doesCartContainCorrectProduct() {
        loginPage.login("standard_user", "secret_sauce");

        productsPage.addProductsToCart(1);
        productsPage.openCart();

        List<WebElement> cartItems = driver.findElements(By.cssSelector(".cart_item"));
        assertFalse(cartItems.isEmpty(), "Cart should contain at least one item");

        String firstProductNameInCart = cartItems.get(0)
                .findElement(By.cssSelector(".inventory_item_name")).getText();

        List<WebElement> inventoryItems = driver.findElements(By.cssSelector(".inventory_item_name"));
        String firstProductNameInInventory = inventoryItems.get(0).getText();

        assertEquals(firstProductNameInCart, firstProductNameInInventory, "Cart should contain the added product");
    }

    @Test
    public void removeFirstItemFromCart() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(1);
        productsPage.openCart();

        assertFalse(cartPage.isCartEmpty(), "Cart should not be empty before removal");

        cartPage.removeFirstItemFromCart();
        assertTrue(cartPage.isCartEmpty(), "Cart should be empty after removing the item");
    }

    @Test
    public void continueToCheckout() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(2);
        productsPage.openCart();

        cartPage.clickCheckout();
        assertTrue(driver.getCurrentUrl().contains("checkout-step-one"), "User should be redirected to checkout page");
    }

    @Test
    public void continueShopping() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(2);
        productsPage.openCart();

        cartPage.continueShopping();
        assertTrue(driver.getCurrentUrl().contains("inventory.html"), "User should be redirected back to products page");
    }

    @AfterMethod
    public void cleanCart() {
        cartPage.resetCart();
    }
}
