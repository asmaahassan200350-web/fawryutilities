package Pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    AndroidDriver driver;
    private WebDriverWait wait;

    public LoginPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(150));
    }


    private By username= By.id("com.fawry.utility.automation:id/etUserName");
    private By password = By.id("com.fawry.utility.automation:id/etPassword");
    private By button = By.id("com.fawry.utility.automation:id/btnLogin");
    // Invalid login message
    private By errorMessage = By.id("com.fawry.utility.automation:id/textMessage");
private By showthepassword =By.id("com.fawry.utility.automation:id/text_input_end_icon");
    private By confirmButton = By.id("com.fawry.utility.automation:id/btnPositive");
    private By cancelButton = By.id("com.fawry.utility.automation:id/btnNegative");


    // Actions
    public void enterUsername(String usrname) {
        driver.findElement(username).sendKeys(usrname);
    }

    public boolean IsDisplayedUsernameBox(){
        waitForVisibility(username);
        return driver.findElement(username).isDisplayed();
    }

    public void enterpassword(String pass) {
        driver.findElement(password).sendKeys(pass);

    }
    public boolean IsDisplayedPasswordBox(){
        waitForVisibility(password);
        return driver.findElement(password).isDisplayed();
    }

    public void clickbutton() {
        waitForClickable(button);
        driver.findElement(button).click();

    }
    public boolean isLoginButtonPresent() {

        return waitForPresence(button).isDisplayed();
    }
    public boolean isloginpageshow() {
        return driver.findElement(button).isDisplayed();
    }
    public String getpassword(){
        return driver.findElement(password).getText();
    }

    public boolean getErrorMessageText() throws InterruptedException {
        Thread.sleep(2000);
        return driver.findElement(errorMessage).getText().equals("بعض البيانات المطلوبة غير مرسلة");
    }


    public boolean isPasswordHidden() {
        return driver.findElement(password).getAttribute("password").equals("true");
    }


    public WebElement waitForVisibility(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }


    public WebElement waitForClickable(By locator) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }


        public WebElement waitForPresence (By locator) {
            return wait.until(
                    ExpectedConditions.presenceOfElementLocated(locator)
            );
        }

    public void clickconfirm() throws InterruptedException {
        Thread.sleep(2000);
        waitForVisibility(confirmButton);
        driver.findElement(confirmButton).click();
    }
}





