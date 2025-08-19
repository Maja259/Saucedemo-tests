package tests;

import org.testng.annotations.Test;
import java.util.List;
import static org.testng.Assert.assertTrue;

public class HappyPathTest extends BaseTest {

    @Test
    public void happyPathPurchaseTest() {
        // Login
        loginPage.login("standard_user", "secret_sauce");

        // Add products to cart
        productsPage.addProductsToCart(2);

        // Open cart
        productsPage.openCart();
        List<String> expectedProducts = cartPage.getAddedProductNames();

        // Verify products in cart
        assertTrue(cartPage.areProductsCorrect(expectedProducts),
                "Products in cart are incorrect");

        // Continue to checkout
        cartPage.clickCheckout();

        // Enter checkout information
        checkoutInfoPage.enterCheckoutInformation("Maja", "T", "1000");
        checkoutInfoPage.clickContinue();

        // Verify products in checkout overview
        assertTrue(checkoutOverviewPage.areProductsCorrect(expectedProducts),
                "Products in checkout overview are incorrect");

        // Finish checkout
        checkoutOverviewPage.clickFinish();

        // Back to home page
        checkoutCompletePage.clickBackToHome();

        // Logout
        productsPage.logout();
    }
}
