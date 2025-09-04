package interview.webapps.selenium.concepts;
import interview.webapps.selenium.BaseDriver;
import org.openqa.selenium.*;
        import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class Selenium4Demo {
    public static void main(String[] args) throws Exception {
        int arr[] = {1,2,0,1};
        List list = Arrays.asList(arr);

        WebDriver driver = BaseDriver.getDriver();
        Actions actions = new Actions(driver);

        // 1. Alert Handling
        driver.get("https://demoqa.com/alerts");
        Alert alert;
        driver.findElement(By.id("alertButton")).click();
        alert = driver.switchTo().alert();
        System.out.println("Alert says: " + alert.getText());
        alert.accept();

        driver.findElement(By.id("confirmButton")).click();
        alert = driver.switchTo().alert();
        alert.dismiss();

        driver.findElement(By.id("promtButton")).click();
        alert = driver.switchTo().alert();
        alert.sendKeys("Hello Selenium 4");
        alert.accept();

        // 2. Dropdown Handling
        driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select");
        driver.switchTo().frame("iframeResult");
        Select dropdown = new Select(driver.findElement(By.tagName("select")));
        dropdown.selectByVisibleText("Opel");
        dropdown.selectByIndex(1);
        dropdown.selectByValue("audi");
        driver.switchTo().defaultContent();

        // 3. Drag & Drop, Right Click, Left Click, Long Press
        driver.get("https://www.w3schools.com/html/html5_draganddrop.asp");
        WebElement src = driver.findElement(By.id("drag1"));
        WebElement tgt = driver.findElement(By.id("div1"));
        actions.dragAndDrop(src, tgt).perform();

        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        WebElement ctx = driver.findElement(By.cssSelector(".context-menu-one"));
        actions.contextClick(ctx).perform();           // Right click
        WebElement option = driver.findElement(By.cssSelector(".context-menu-item:nth-child(1)"));
        actions.click(option).perform();               // Left click

        actions.clickAndHold(ctx).pause(2000).release().perform();  // Long press

        // 4. Broken Link Handling
        driver.get("https://example.com");
        List<WebElement> links = driver.findElements(By.tagName("a"));
        for (WebElement link : links) {
            String href = link.getAttribute("href");
            if (href != null) {
                try {
                    HttpURLConnection conn = (HttpURLConnection) new URL(href).openConnection();
                    conn.setConnectTimeout(5000);
                    conn.connect();
                    int status = conn.getResponseCode();
                    System.out.println(href + " -> " + status + (status < 400 ? " OK" : " Broken"));
                } catch (Exception e) {
                    System.out.println(href + " -> Error: " + e.getMessage());
                }
            }
        }

        // 5. Switch to Window
        driver.get("https://www.selenium.dev");
        String mainHandle = driver.getWindowHandle();
        ((JavascriptExecutor)driver).executeScript("window.open('https://www.google.com','_blank');");
        Set<String> handles = driver.getWindowHandles();
        for (String h : handles) {
            if (!h.equals(mainHandle)) {
                driver.switchTo().window(h);
                System.out.println("New window title: " + driver.getTitle());
                driver.close();
            }
        }
        driver.switchTo().window(mainHandle);
        // 6. Shadow DOM Handling (Selenium 4+)
        driver.get("https://bonigarcia.dev/selenium-webdriver-java/shadow-dom.html");
        WebElement host = driver.findElement(By.id("content"));
        SearchContext shadowRoot = host.getShadowRoot();  // New in Selenium 4
        WebElement shadowText = shadowRoot.findElement(By.cssSelector("p"));
        System.out.println("Shadow DOM text: " + shadowText.getText());

        // 7. Take Screenshot
        driver.get("https://example.com");
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        System.out.println("Screenshot captured at: " + screenshot.getAbsolutePath());

        driver.quit();
    }
}
