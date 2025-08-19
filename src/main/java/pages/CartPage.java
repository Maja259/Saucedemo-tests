package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class CartPage extends AbstractPage{

    @FindBy(css=".cart_item")
    private List<WebElement> cartItems;

    @FindBy(css=".cart_button")
    private List<WebElement> removeButtons;

    @FindBy(id="checkout")
    private WebElement checkoutButton;

    @FindBy(id="continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(css=".inventory_item_name")
    private List<WebElement> productNames;


    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartEmpty(){
        return cartItems.isEmpty();
    }

    public boolean hasItemsCount(int expectedCount) {
        return cartItems.size() == expectedCount;
    }

    public boolean areProductsCorrect(List<String> expectedProducts) {
        List<String> actualProducts = productNames.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        return actualProducts.containsAll(expectedProducts) && expectedProducts.containsAll(actualProducts);
    }

    public void removeFirstItemFromCart() {
        if (!cartItems.isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(removeButtons.get(0))).click();
        }
    }

    public void clickCheckout(){
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton));
        checkoutButton.click();
    }

    public void continueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingButton));
        continueShoppingButton.click();
    }

    public void resetCart() {
        // Проверка дали сме на cart страница
        if (driver.getCurrentUrl().contains("cart.html")) {
            List<WebElement> cartItems = driver.findElements(By.cssSelector(".cart_item"));
            for (WebElement item : cartItems) {
                List<WebElement> removeButtons = item.findElements(By.cssSelector("button"));
                if (!removeButtons.isEmpty()) {
                    wait.until(ExpectedConditions.elementToBeClickable(removeButtons.get(0))).click();
                }
            }
        }
    }

    // CartPage.java
    public List<String> getAddedProductNames() {
        List<WebElement> names = driver.findElements(By.className("inventory_item_name"));

        return names.stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }

}
