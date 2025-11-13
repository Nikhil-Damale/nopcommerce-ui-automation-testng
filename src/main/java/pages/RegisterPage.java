package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class RegisterPage extends BasePage {

    @FindBy(id = "gender-male")
    private WebElement genderMale;

    @FindBy(id = "gender-female")
    private WebElement genderFemale;

    @FindBy(id = "FirstName")
    private WebElement firstName;

    @FindBy(id = "LastName")
    private WebElement lastName;

    @FindBy(name = "DateOfBirthDay")
    private WebElement dobDay;

    @FindBy(name = "DateOfBirthMonth")
    private WebElement dobMonth;

    @FindBy(name = "DateOfBirthYear")
    private WebElement dobYear;

    @FindBy(id = "Email")
    private WebElement email;

    @FindBy(id = "Password")
    private WebElement password;

    @FindBy(id = "ConfirmPassword")
    private WebElement confirmPassword;

    @FindBy(id = "register-button")
    private WebElement registerButton;

    @FindBy(css = "div.result")
    private WebElement resultMessage;

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void selectGender(String gender) {
        if ("male".equalsIgnoreCase(gender)) genderMale.click();
        else genderFemale.click();
    }

    public void setFirstName(String fn) { firstName.sendKeys(fn); }
    public void setLastName(String ln) { lastName.sendKeys(ln); }

    public void setDOB(String day, String month, String year) {
        new Select(dobDay).selectByVisibleText(day);
        new Select(dobMonth).selectByVisibleText(month);
        new Select(dobYear).selectByVisibleText(year);
    }

    public void setEmail(String e) { email.sendKeys(e); }

    public void setPassword(String p) { password.sendKeys(p); confirmPassword.sendKeys(p); }

    public void clickRegister() { registerButton.click(); }

    public String getResultMessageText() {
        return resultMessage.getText();
    }
}