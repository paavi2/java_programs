package mobileapps.drivers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;

public class BaseDriver {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        synchronized (BaseDriver.class){
            if(driver == null){
                UiAutomator2Options caps = getCapabilities();
                URL appiumServerURL = null;
                try {
                    appiumServerURL = new URL("http://127.0.0.1:4723");
                } catch (MalformedURLException e) {
                    throw new RuntimeException(e);
                }
                driver = new AndroidDriver(appiumServerURL, caps);
            }
        }
        return driver;
    }

    public static UiAutomator2Options getCapabilities(){
        UiAutomator2Options options = new UiAutomator2Options();
        options.setCapability("platformName", "Android");
        options.setCapability("deviceName", "Pixel 3a XL");
        options.setCapability("app", "/Users/pavithra-prakasam/Documents/Innovation/Java_API/src/test/resources/apks/Kraken-RC.stage.40521.5133.debug.apk"); // Replace with the actual path to your .apk file
        // Or, if the app is already installed:
        options.setCapability("appPackage", "apps.rummycircle.com.mobilerummy.stage");
        options.setCapability("appActivity", "com.games24x7.coregame.common.deeplink.DeepLinkActivity");
        options.setCapability("adbExecTimeout", 220000);  // 220 seconds
        options.setCapability("uiautomator2ServerInstallTimeout", 60000);  // 60 seconds
        options.setCapability("androidInstallTimeout", 180000);  // 180 seconds
        options.setCapability("appium:newCommandTimeout", 600);  // 10 minutes

        return options;
    }

}
