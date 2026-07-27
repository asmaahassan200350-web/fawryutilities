package Pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RoutePage {
    AndroidDriver driver;
    private WebDriverWait wait;

    public RoutePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(150));
    }
    // Home / Route page
    private By routeTitle = By.id("com.fawry.utility.automation:id/tvYawmiaName");

    // Side menu
    private By sideMenu = By.id("com.fawry.utility.automation:id/navDrawerToolBar");

    // Logout
    private By logoutButton = By.xpath("//android.widget.TextView[@text='تسجيل الخروج']");

    private By logoutConfirmationMessage = By.id("com.fawry.utility.automation:id/textTitle");

    private By confirmLogoutButton = By.id("com.fawry.utility.automation:id/btnPositive");

    private By cancelLogoutButton = By.id("com.fawry.utility.automation:id/btnNegative");


    // Actions
    public void openSideMenu() {
        waitForClickable(sideMenu);
        driver.findElement(sideMenu).click();
    }

    public void clickLogoutButton() {
        waitForClickable(logoutButton);
        driver.findElement(logoutButton).click();
    }

    public boolean isLogoutMessageDisplayed() {
        return driver.findElement(logoutConfirmationMessage).isDisplayed();
    }

    public void confirmLogout() {
        waitForVisibility(confirmLogoutButton);
        driver.findElement(confirmLogoutButton).click();
    }

    public void cancelLogout() {
        waitForVisibility(confirmLogoutButton);
        driver.findElement(cancelLogoutButton).click();
    }

    public boolean isRoutePageDisplayed() {
        waitForVisibility(routeTitle);
        return driver.findElement(routeTitle).isDisplayed();
    }

    public boolean isLogoutButtonDisplayed() {
        waitForVisibility(logoutButton);
        return driver.findElement(logoutButton).isDisplayed();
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


}




