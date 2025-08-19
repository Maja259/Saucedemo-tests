package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage extends AbstractPage{

    @FindBy(css=".btn_inventory")
    private List<WebElement> addToCartButtons;

    @FindBy(css=".shopping_cart_link")
    private WebElement cartButton;

    @FindBy(id="react-burger-menu-btn")
    private WebElement menuButton;

    @FindBy(id="logout_sidebar_link")
    private WebElement logoutButton;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void addProductsToCart(int numberOfProducts){
        int count = Math.min(numberOfProducts, addToCartButtons.size());
        for(int i = 0; i < count; i++){
            wait.until(ExpectedConditions.elementToBeClickable(addToCartButtons.get(i))).click();
        }
    }

    public void openCart(){
        wait.until(ExpectedConditions.elementToBeClickable(cartButton));
        cartButton.click();
    }

    public void openBurgerMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(menuButton)).click();
    }

    public boolean isLogoutVisible() {
        return logoutButton.isDisplayed();
    }

    public void logout(){
        wait.until(ExpectedConditions.elementToBeClickable(menuButton));
        menuButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton));
        logoutButton.click();
    }

}
