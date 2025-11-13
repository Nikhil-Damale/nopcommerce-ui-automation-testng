package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CheckoutPage extends BasePage {

    // Billing address fields
    @FindBy(id = "BillingNewAddress_FirstName")
    private WebElement firstName;

    @FindBy(id = "BillingNewAddress_LastName")
    private WebElement lastName;

    @FindBy(id = "BillingNewAddress_Email")
    private WebElement email;

    @FindBy(id = "BillingNewAddress_CountryId")
    private WebElement country;

    @FindBy(id = "BillingNewAddress_City")
    private WebElement city;

    @FindBy(id = "BillingNewAddress_Address1")
    private WebElement address1;

    @FindBy(id = "BillingNewAddress_ZipPostalCode")
    private WebElement zip;

    @FindBy(id = "BillingNewAddress_PhoneNumber")
    private WebElement phone;

    // Continue buttons - will attempt to locate the visible continue button in sequence
    @FindBy(css = "button.button-1.new-address-next-step-button")
    private WebElement billingContinue;

    @FindBy(css = "button.button-1.shipping-method-next-step-button")
    private WebElement shippingMethodContinue;

    @FindBy(css = "button.button-1.payment-method-next-step-button")
    private WebElement paymentMethodContinue;

    @FindBy(css = "button.button-1.payment-info-next-step-button")
    private WebElement paymentInfoContinue;

    @FindBy(css = "button.button-1.confirm-order-next-step-button")
    private WebElement confirmOrderButton;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void fillBillingAddress(String fn, String ln, String e, String countryVisible, String cityVal, String addr, String zipVal, String phoneVal) {
        firstName.clear(); firstName.sendKeys(fn);
        lastName.clear(); lastName.sendKeys(ln);
        email.clear(); email.sendKeys(e);
        new Select(country).selectByVisibleText(countryVisible);
        city.clear(); city.sendKeys(cityVal);
        address1.clear(); address1.sendKeys(addr);
        zip.clear(); zip.sendKeys(zipVal);
        phone.clear(); phone.sendKeys(phoneVal);
    }

    public void clickBillingContinue() {
        billingContinue.click();
    }

    public void clickShippingMethodContinue() {
        shippingMethodContinue.click();
    }

    public void clickPaymentMethodContinue() {
        paymentMethodContinue.click();
    }

    public void clickPaymentInfoContinue() {
        paymentInfoContinue.click();
    }

    public void clickConfirmOrder() {
        confirmOrderButton.click();
    }
}