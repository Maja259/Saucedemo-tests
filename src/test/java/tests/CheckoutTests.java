package tests;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class CheckoutTests extends BaseTest {

    @AfterMethod
    public void cleanCart() {
        cartPage.resetCart();
    }

    @Test
    public void checkoutFlowWithValidInformation() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(2);
        productsPage.openCart();

        cartPage.clickCheckout();
        checkoutInfoPage.enterCheckoutInformation("Maja", "T", "1000");
        checkoutInfoPage.clickContinue();

        assertTrue(driver.getCurrentUrl().contains("checkout-step-two"),
                "Should be on checkout overview page");

        checkoutOverviewPage.clickFinish();
        assertTrue(driver.getCurrentUrl().contains("checkout-complete"),
                "Should be on checkout complete page");
    }

    @Test
    public void cancelCheckoutFromInformationPage() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(1);
        productsPage.openCart();
        cartPage.clickCheckout();

        checkoutInfoPage.cancelCheckout();

        assertTrue(driver.getCurrentUrl().contains("cart.html"),
                "User should be redirected back to cart page");
    }

    @Test
    public void cancelCheckoutFromOverviewPage() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(1);
        productsPage.openCart();
        cartPage.clickCheckout();

        checkoutInfoPage.enterCheckoutInformation("Maja", "T", "1000");
        checkoutInfoPage.clickContinue();

        checkoutOverviewPage.clickCancel();

        assertTrue(driver.getCurrentUrl().contains("inventory.html"),
                "User should be redirected back to products page");
    }

    @Test
    public void checkProductsOnOverviewPage() {
        loginPage.login("standard_user", "secret_sauce");
        productsPage.addProductsToCart(2);
        productsPage.openCart();

        List<String> expectedProducts = cartPage.getAddedProductNames();

        cartPage.clickCheckout();
        checkoutInfoPage.enterCheckoutInformation("Maja", "T", "1000");
        checkoutInfoPage.clickContinue();

        List<String> actualProducts = checkoutOverviewPage.getOverviewProducts();

        List<String> expectedSorted = expectedProducts.stream().sorted().toList();
        List<String> actualSorted = actualProducts.stream().sorted().toList();

        assertEquals(actualSorted, expectedSorted,
                "Products on overview page should match added products");
    }


}