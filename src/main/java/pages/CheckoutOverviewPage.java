package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class CheckoutOverviewPage extends AbstractPage {

    @FindBy(id="cancel")
    private WebElement cancelButton;

    @FindBy(id="finish")
    private WebElement finishButton;

    @FindBy(css=".cart_item .inventory_item_name")
    private List<WebElement> productNames;

    public CheckoutOverviewPage(WebDriver driver) {
        super(driver);
    }

    public void clickCancel() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelButton)).click();
    }

    public void clickFinish() {
        wait.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }

    public boolean areProductsCorrect(List<String> expectedProducts) {
        List<String> actualProducts = productNames.stream()
                .map(e -> e.getText().trim()) // исчисти празни места
                .collect(Collectors.toList());

        // Сортирај ги листите за да не зависи од редослед
        List<String> expectedSorted = expectedProducts.stream().sorted().toList();
        List<String> actualSorted = actualProducts.stream().sorted().toList();

        return expectedSorted.equals(actualSorted);
    }

    // CheckoutOverviewPage.java
    public List<String> getOverviewProducts() {
        // Најди ги сите елементи што го содржат ИМЕТО на продуктите (не опис/цена)
        List<WebElement> names = driver.findElements(By.className("inventory_item_name"));

        return names.stream()
                .map(e -> e.getText().trim())
                .collect(Collectors.toList());
    }
}

