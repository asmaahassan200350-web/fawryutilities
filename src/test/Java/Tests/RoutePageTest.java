package Tests;

import Bases.BaseTest;
import Pages.LoginPage;
import Pages.RoutePage;
import io.appium.java_client.android.AndroidDriver;
import org.junit.Assert;
import org.junit.Before;
import org.junit.BeforeClass;
import org.openqa.selenium.remote.http.Route;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class RoutePageTest extends BaseTest{
    LoginPage login;
    RoutePage route;

    @Before
    public void setupSession() throws InterruptedException {
        login = new LoginPage(driver);
        route = new RoutePage(driver);
        Thread.sleep(5000);
        // Login First
        login.enterUsername("555666");
        login.enterpassword("555666");
        login.clickbutton();
    }

    @Test(priority = 1)
    public void routePageTitleDisplayed() {

        Assert.assertTrue(route.isRoutePageDisplayed());
    }

    @Test(priority =1)
    public void logoutSuccessfully() {

        Assert.assertTrue(route.isRoutePageDisplayed());
        route.openSideMenu();
        route.clickLogoutButton();
        Assert.assertTrue(route.isLogoutMessageDisplayed());
        route.confirmLogout();
        Assert.assertTrue(login.isloginpageshow());
    }

    @Test(priority =2)
    public void cancelLogout() {
        Assert.assertTrue(route.isRoutePageDisplayed());
        route.openSideMenu();
        route.clickLogoutButton();
        Assert.assertTrue(route.isLogoutMessageDisplayed());
        route.cancelLogout();
        Assert.assertTrue(route.isRoutePageDisplayed());

    }

    @Test(priority =3)
    public void cancelLogoutconfrimation () {
        route.cancelLogout();
        Assert.assertTrue(route.isRoutePageDisplayed());

    }

    @Test (priority =4)
    public void logoutPopupDisplayed() {
        route.openSideMenu();
        route.clickLogoutButton();
        Assert.assertTrue(route.isLogoutMessageDisplayed());
    }


    @Test(priority =5)
    public void sideMenuOpened() {
        route.openSideMenu();
        Assert.assertTrue(route.isLogoutButtonDisplayed());
    }

    @Test(priority = 6)
    public void logoutButtonVisible() {

        route.openSideMenu();
        Assert.assertTrue(route.isLogoutButtonDisplayed());
    }

}
