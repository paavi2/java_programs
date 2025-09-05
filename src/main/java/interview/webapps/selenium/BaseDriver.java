package interview.webapps.selenium;

import io.appium.java_client.functions.ExpectedCondition;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class BaseDriver {

    private static WebDriver driver;

    public static WebDriver getDriver(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Wait up to 20 seconds when locating elements
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20l));

        // Wait up to 30 seconds for pages to load
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30l));

        driver.get("https://www.rummycircle.com/");

        Set<String> widnows = driver.getWindowHandles();
        driver.switchTo().window("window");

        //Webdriver
        new WebDriverWait(driver, Duration.ofMillis(1000))
                .until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id(""))));



        new FluentWait<>(driver)
                .pollingEvery(Duration.ofMillis(10))
                .until(webDriver -> driver.findElement(By.id("")).isDisplayed())
                ;

        return driver;
    }

    public static void main(String[] args) {
        getDriver();
    }
}


//Playwright pw = Playwright.create();
//Browser browser = pw.newBrowser();
//Page page = browser.newPage();
//page.navigate("https://demo.midtrans.com/");
//page.locator("text=SIGN UP").click();
//Get the controll to the current tab
// page.fill("text=Enter your buisness name here","playwright");


//Class (Dataprovider)
//method (