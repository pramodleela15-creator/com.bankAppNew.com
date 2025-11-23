package pages;

import factory.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "username")
    private WebElement usernameTxt;

    @FindBy(id = "password")
    private WebElement passwordTxt;

    @FindBy(css = "button.radius")
    private WebElement loginBtn;

    @FindBy(id = "flash")
    private WebElement errorMsg;

    public void open() {
        driver.get("https://the-internet.herokuapp.com/login");
    }

    public void enterUsername(String user) {
        usernameTxt.sendKeys(user);
    }

    public void enterPassword(String pass) {
        passwordTxt.sendKeys(pass);
    }

    public void clickLogin() {
        loginBtn.click();
    }

    public String getErrorMessage() {
        return errorMsg.getText().trim();
    }
}
