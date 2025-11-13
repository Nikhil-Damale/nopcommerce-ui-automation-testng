package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(linkText = "Log in")
    private WebElement loginLink;

    @FindBy(id = "small-searchterms")
    private WebElement searchBox;

    @FindBy(css = "button[type='submit'][class*='search-box-button']")
    private WebElement searchButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void goToRegister() {
        registerLink.click();
    }

    public void goToLogin() {
        loginLink.click();
    }

    public void search(String text) {
        searchBox.clear();
        searchBox.sendKeys(text);
        searchButton.click();
    }
}