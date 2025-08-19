package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckoutCompletePage extends AbstractPage {

    @FindBy(id="back-to-products")
    private WebElement backToHomeButton;

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public void clickBackToHome() {
        wait.until(ExpectedConditions.elementToBeClickable(backToHomeButton)).click();
    }
}

