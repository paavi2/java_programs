package mobileapps.utils;

import mobileapps.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AppiumHelper extends BasePage {

    public BasePage clickElement(By byObj){
        isElementPresent(byObj,15);
        driver.findElement(byObj).click();
        return this;
    }

    public BasePage sendText(By byObj,String text){
        isElementPresent(byObj,10);
        driver.findElement(byObj).sendKeys(text);
        return this;
    }

    public String getPageSource(){
        return driver.getPageSource();
    }

    public boolean isElementPresent(By elementId, int timeToWaitInSeconds) {
        boolean flag;
        try {
            flag = (new WebDriverWait(driver, Duration.ofSeconds(timeToWaitInSeconds)))
                    .until(webDriver -> ExpectedConditions.visibilityOfElementLocated(elementId).apply(webDriver))
                    .isDisplayed();
        } catch (Exception e) {
            flag = false;
            System.out.println("Element is not present, PageSource => "+driver.getPageSource());
        }
        return flag;
    }
}
