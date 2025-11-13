package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OrderConfirmationPage extends BasePage {

    @FindBy(css = "div.title")
    private WebElement titleDiv;

    @FindBy(css = "div.section.order-completed div.title")
    private WebElement orderCompleteTitle;

    @FindBy(css = "div.order-completed .order-completed .title, div.order-completed .title")
    private WebElement completedTitle;

    @FindBy(css = "div.section.order-completed .title")
    private WebElement successMessage;

    @FindBy(css = "div.order-completed .title, div.section.order-completed div.title")
    private WebElement fallbackMessage;

    @FindBy(css = "div.order-completed .title")
    private WebElement finalMsg;

    @FindBy(css = "div.section.order-completed div.title")
    private WebElement msg2;

    @FindBy(xpath = "//div[@class='section order-completed']//strong")
    private WebElement strongMsg;

    @FindBy(css = "div.title")
    private WebElement genericTitle;

    public OrderConfirmationPage(WebDriver driver) {
        super(driver);
    }

    public String getConfirmationText() {
        // Attempt a few locators, return text that seems meaningful
        try { return strongMsg.getText(); } catch (Exception e) { }
        try { return successMessage.getText(); } catch (Exception e) { }
        try { return genericTitle.getText(); } catch (Exception e) { }
        return "";
    }
}