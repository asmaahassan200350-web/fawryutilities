package Bases;

import io.appium.java_client.android.AndroidDriver;
import org.junit.Before;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.BeforeSuite;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseTest {
    public  AndroidDriver driver;
    @BeforeSuite
   public void setupdriver() throws MalformedURLException {
       DesiredCapabilities caps=new DesiredCapabilities();
       caps.setCapability("platformName", "Android");
       caps.setCapability("appium:platformVersion", "7.1.1");
       caps.setCapability( "appium:deviceName", "1170659915");
       caps.setCapability("appium:appPackage", "com.fawry.utility.automation");
       caps.setCapability(  "appium:appActivity", "com.fawry.utility.presentation.activity.MainActivity");
       caps.setCapability("appium:automationName", "UiAutomator2");
       caps.setCapability("appium:autoGrantPermissions", true);

        driver=  new AndroidDriver (new URL("http://localhost:4723/wd/hub"), caps);






   }

}
