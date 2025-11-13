package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultsPage extends BasePage {

    @FindBy(css = "h1")
    private WebElement pageTitle;

    @FindBy(linkText = "Apple MacBook Pro 13-inch")
    private WebElement macbookLink;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getTitle() {
        return pageTitle.getText();
    }

    public void openMacBookProduct() {
        macbookLink.click();
    }
}