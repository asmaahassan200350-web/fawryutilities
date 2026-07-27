package Tests;

import Bases.BaseTest;
import Pages.LoginPage;
import Pages.RoutePage;
import io.appium.java_client.android.AndroidDriver;
import org.junit.Assert;
import org.junit.Before;
import org.openqa.selenium.bidi.log.Log;
import org.openqa.selenium.remote.http.Route;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    LoginPage login;
    RoutePage route;
    String usr= "555666";
    String password="555666";



    @Test(priority = 1)
    public void usernameBoxDisplayed() {
        login=new LoginPage(driver);
        Assert.assertTrue(login.IsDisplayedUsernameBox());
    }
    @Test(priority = 2)
    public void passwordBoxDisplayed() {

        Assert.assertTrue(login.IsDisplayedPasswordBox());
    }


    @Test(priority = 11)
    public void validLogin() throws InterruptedException {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername(usr);
        login.enterpassword(password);
        login.clickbutton();
        Thread.sleep(1000);
        Assert.assertTrue(route.isRoutePageDisplayed());
    }

    @Test(priority = 4)
    public void invalidUsername() throws InterruptedException {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
       login.enterUsername("asma");
        login.enterpassword("123456");
        login.clickbutton();
        Thread.sleep(2000);
        boolean validate = login.getErrorMessageText();
        login.clickconfirm();
        Assert.assertTrue(validate);
    }


    @Test(priority = 5)
    public void invalidPassword() throws InterruptedException {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername("asmaa");
        login.enterpassword("125");
        login.clickbutton();
        Thread.sleep(2000);
        boolean validate = login.getErrorMessageText();
        login.clickconfirm();
        Assert.assertTrue(validate);
    }

    @Test(priority = 6)
    public void emptyUsername() {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername("");
        login.enterpassword("123456");
        login.clickbutton();
        Assert.assertTrue(login.isloginpageshow());
    }

    @Test(priority = 7)
    public void emptyPassword() {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername("asmaa");
        login.enterpassword("");
        login.clickbutton();
        Assert.assertTrue(login.isloginpageshow());
    }

    @Test(priority = 8)
    public void emptyUsernameAndPassword() {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername("");
        login.enterpassword("");
        login.clickbutton();
        Assert.assertTrue(login.isloginpageshow());
    }

    @Test(priority = 9)
    public void specialCharacterUsername() throws InterruptedException {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername("@@@###");
        login.enterpassword("123456");
        login.clickbutton();
        Assert.assertTrue(login.isloginpageshow());
        login.clickconfirm();
    }

    @Test (priority = 10)
    public void specialCharacterPassword() throws InterruptedException {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername("asmaa");
        login.enterpassword("@@@###");
        login.clickbutton();
        Thread.sleep(2000);
        boolean validate = login.getErrorMessageText();
        login.clickconfirm();
        Assert.assertTrue(validate);
        Assert.assertTrue(login.isloginpageshow());
    }

    @Test(priority = 11)
    public void specialCharacterUsernameAndPassword() throws InterruptedException {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        login.enterUsername("@#@#@#@#");
        login.enterpassword("@@@###");
        login.clickbutton();
        Thread.sleep(2000);
        boolean validate = login.getErrorMessageText();
        login.clickconfirm();
        Assert.assertTrue(validate);
        Assert.assertTrue(login.isloginpageshow());
    }

    @Test(priority = 12)
    public void passwordShouldBeHidden() throws InterruptedException {
        login=new LoginPage(driver);
        route=new RoutePage(driver);
        Thread.sleep(20000);
        login.enterUsername("asmaa");
        login.enterpassword("1212");
       String pas= login.getpassword();
       System.out.println(pas);
        Assert.assertNotEquals(pas,"1212","they are equal");

    }
}
