package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ProductPage extends BasePage {

    @FindBy(css = "h1")
    private WebElement productTitle;

    @FindBy(id = "add-to-cart-button-4")
    private WebElement addToCartButton; // id might vary; adjust if needed

    @FindBy(css = "div.bar-notification.success")
    private WebElement successBar;

    @FindBy(linkText = "Shopping cart")
    private WebElement shoppingCartLink;

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return productTitle.getText();
    }

    public void clickAddToCart() {
        addToCartButton.click();
        // wait for success bar
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(successBar));
    }

    public void goToShoppingCart() {
        shoppingCartLink.click();
    }
}