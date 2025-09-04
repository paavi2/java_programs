package interview.webapps.selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class BaseDriver {

    private static WebDriver driver;

    public static WebDriver getDriver(){
//        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Wait up to 20 seconds when locating elements
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20l));

        // Wait up to 30 seconds for pages to load
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30l));

        driver.get("https://www.rummycircle.com/");
        return driver;
    }

    public static void main(String[] args) {
        getDriver();
    }
}
