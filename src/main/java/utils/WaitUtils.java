package utils;

import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    static Configuration config;
    public static void waitForElementToAppear(WebElement ele, AppiumDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(ele));
    }

    public static WebElement waitForElementToAppear(int waitTime, By locator) {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(), Duration.ofSeconds(waitTime));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } else {
            WebDriverWait wait = new WebDriverWait(DriverManager.getIOSdDriver(), Duration.ofSeconds(waitTime));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        }
    }

    public static WebElement waitForElementToAppear(int waitTime, WebElement ele, AppiumDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
       WebElement element = wait.until(ExpectedConditions.visibilityOf(ele));
       return element;
    }
    public static WebElement waitForElementToAppear(int waitTime, WebElement ele) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(), Duration.ofSeconds(waitTime));
            WebElement element = wait.until(ExpectedConditions.visibilityOf(ele));
            return element;
        }else{
            WebDriverWait wait = new WebDriverWait(DriverManager.getIOSdDriver(), Duration.ofSeconds(waitTime));
            WebElement element = wait.until(ExpectedConditions.visibilityOf(ele));
            return element;
        }
    }

    public static boolean waitForVisible(AppiumDriver driver, WebElement element, int timeoutInSeconds){
        try{
            WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(timeoutInSeconds));
            wait.until(ExpectedConditions.visibilityOf(element));
            return true;
        }catch(TimeoutException| StaleElementReferenceException e){
            return false;
        }
    }

    public static void waitForSeconds(int seconds) {
        try {
            //Reporter.writeLog("Waiting for seconds ...." + seconds);
            System.out.println("Waiting for seconds ...." + seconds);
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public static boolean waitForElementToDisappear(By locator, int timeoutInSeconds) {
        config = Configuration.getInstance().loadConfiguration();
        try {
            if(config.getPlatform().equalsIgnoreCase("android")) {
                WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(), Duration.ofSeconds(timeoutInSeconds));
                wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
                return true;
            } else {
                WebDriverWait wait = new WebDriverWait(DriverManager.getIOSdDriver(), Duration.ofSeconds(timeoutInSeconds));
                wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
                return true;
            }
        } catch(TimeoutException e) {
            return false;
        }
    }
}
