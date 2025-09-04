package mobileapps.pages;

import io.appium.java_client.AppiumDriver;
import mobileapps.drivers.BaseDriver;
import org.openqa.selenium.remote.RemoteWebElement;

public class BasePage extends RemoteWebElement {

    protected  AppiumDriver driver;


    protected BasePage(){
        driver = BaseDriver.getDriver();
    }
}
