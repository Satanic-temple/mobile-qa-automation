package base;

import config.Configuration;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.*;

import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import driver.DriverManager;
import io.appium.java_client.AppiumBy;

import io.appium.java_client.android.AndroidDriver;
import org.testng.asserts.SoftAssert;
import pageObjects.PageManager;
import stepDefinitions.android.HookManager;
import utils.Reporter;
import utils.RunTimeData;
import utils.WaitUtils;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.*;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class CommonActions {

    private static final Duration EXPLICIT_WAIT = Duration.ofSeconds(10);
    private final AndroidDriver androidDriver = DriverManager.getAndroidDriver();
    private final IOSDriver iosDriver = DriverManager.getIOSdDriver();
    private static Configuration config;

    protected static String RunningAPP;
    protected static String CurrentBundleID;

    private static final ThreadLocal<String> element_text_value  = new ThreadLocal<>();

    public static void backgroundAppForSeconds(long seconds) {
        config = Configuration.getInstance().loadConfiguration();
        if (seconds <= 0) {
            return;
        }
        Reporter.writeLog("Running in BG for " + seconds + " seconds");
        try {
            Duration duration = Duration.ofSeconds(seconds);
            AndroidDriver android = DriverManager.getAndroidDriver();
            IOSDriver ios = DriverManager.getIOSdDriver();

            if (android != null) {
                Reporter.writeLog("Running in BG using Android driver");
                android.runAppInBackground(duration);
                return;
            }

            if (ios != null) {
                Reporter.writeLog("Running in BG using iOS driver");
                ios.runAppInBackground(duration);
                return;
            }

            Reporter.writeLog("No driver available for backgrounding; falling back to wait");
            waitForSeconds((int) seconds);
        } catch (Exception e) {
            Reporter.writeLog("Failed to run app in background: " + e.getMessage());
            waitForSeconds((int) seconds);
        }
    }

    public static void setElementTextValue(String value){
        element_text_value.set(value);
    }

    public WebElement getElementTextValue(){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            return androidDriver.findElement(By.xpath("//*[@text='"+element_text_value.get()+"' or @class='"+element_text_value.get()+"']"));
        }else {
            return iosDriver.findElement(By.xpath("//*[@name='"+element_text_value.get()+"' or @label='"+element_text_value.get()+"']"));
        }
    }

    public WebElement getLastElementTextValue(){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            return androidDriver.findElement(By.xpath("(//*[@text='"+element_text_value.get()+"' or @class='"+element_text_value.get()+"'])[last()]"));
        }else {
            return iosDriver.findElement(By.xpath("(//*[@name='"+element_text_value.get()+"' or @label='"+element_text_value.get()+"'])[last()]"));
        }
    }

    protected SoftAssert softAssertion() {
        return HookManager.getSoftAssert();
    }


    protected static WebElement elementToBeClickable(WebElement ele) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            return new WebDriverWait(DriverManager.getAndroidDriver(), EXPLICIT_WAIT)
                    .until(ExpectedConditions.elementToBeClickable(ele));
        }else {
            return new WebDriverWait(DriverManager.getIOSdDriver(), EXPLICIT_WAIT)
                    .until(ExpectedConditions.elementToBeClickable(ele));
        }
    }

    protected void clickElement(WebElement ele) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            isElementNotNull(ele);
            try {
                ele = elementToBeClickable(ele);
                ele.click();
            } catch (Exception e) {
                Assert.fail(e.getMessage());
            }
        }else{
            waitForElementToAppear(5,ele);
            ele.click();
        }
    }
    /**
     * Types the specified text into the given WebElement after ensuring it is visible.
     * Works for both Android and iOS platforms.
     *
     * @param ele  The input field WebElement
     * @param text The text to be entered
     */
    protected void typeText(WebElement ele, String text) {
        config = Configuration.getInstance().loadConfiguration();
        // Ensure element is not null
        isElementNotNull(ele);

        try {
            // Validate input text
            if (text == null || text.trim().isEmpty()) {
                Reporter.writeLog("⚠️ Skipped typing as input text is null or empty.");
                return;
            }

            // Wait for visibility
            int waitTime = (int) EXPLICIT_WAIT.toSeconds();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WaitUtils.waitForElementToAppear(waitTime, ele, androidDriver);
            } else {
                WaitUtils.waitForElementToAppear(waitTime, ele, iosDriver);
            }

            // Click the field
            ele.click();

            // Perform Android editor action to ensure focus
            if (config.getPlatform().equalsIgnoreCase("android")) {
                androidDriver.executeScript("mobile:performEditorAction",
                        ImmutableMap.of("action", "done"));
            }

            // Clear existing text and send new input
            doClear(ele);
            ele.sendKeys(text);

            Reporter.writeLog("Typed text: '" + text + "'");

        } catch (Exception e) {
            Reporter.writeLog("Failed to type text '" + text + "' into element: " + e.getMessage());
            e.printStackTrace(); // optional, for full trace in logs
            Assert.fail("Exception in typeText: " + e.getMessage());
        }
    }
    protected void typeTextCharByChar(WebElement ele, String text) {
        config = Configuration.getInstance().loadConfiguration();
        isElementNotNull(ele);
        try {
            if (text == null || text.trim().isEmpty()) {
                Reporter.writeLog("⚠️ Skipped typing as input text is null or empty.");
                return;
            }

            int waitTime = (int) EXPLICIT_WAIT.toSeconds();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WaitUtils.waitForElementToAppear(waitTime, ele, androidDriver);
            } else {
                WaitUtils.waitForElementToAppear(waitTime, ele, iosDriver);
            }

            ele.click();
            Thread.sleep(500); // let the field fully focus

            for (char c : text.toCharArray()) {
                ele.sendKeys(String.valueOf(c));
                Thread.sleep(200); // small delay between digits
            }

            Reporter.writeLog("Typed text char-by-char: '" + text + "'");
        } catch (Exception e) {
            Reporter.writeLog("Failed to type text char-by-char: " + e.getMessage());
            Assert.fail("Exception in typeTextCharByChar: " + e.getMessage());
        }
    }

    protected void doClear(WebElement ele) {
        ele.clear();
    }

    public void longPressAction(WebElement ele) {
        ((JavascriptExecutor) androidDriver).executeScript("mobile: longClickGesture",
                ImmutableMap.of("elementId", ((RemoteWebElement) ele).getId(),
                        "duration", 2000));
    }
    public void scrollToEndAction() {
        boolean canScrollMore;
        do {
            canScrollMore = (Boolean) ((JavascriptExecutor) androidDriver).executeScript("mobile: scrollGesture",
                    ImmutableMap.of("left", 100, "top", 100, "width", 200, "height", 200, "direction", "down", "percent", 3.0));
        } while (canScrollMore);
    }

//    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Energy\")")
//    private List<WebElement>  elements1;
    public void scrollToText(String text) throws InterruptedException {

        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            boolean found = false;

            Dimension screenSize = androidDriver.manage().window().getSize();
            int anchorX = screenSize.getWidth() / 2;
            int startY = (int) (screenSize.getHeight() / 1.3);
            int endY = screenSize.getHeight() / 2;
            try {
                androidDriver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text=\"" + text + "\"]"));
//                List<WebElement> elements = androidDriver.findElements(
//                        AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")")
//                );
                if (!elements.isEmpty()) {
                    WebElement element = elements.get(0);
                    try {
                        if (element.isDisplayed()) {
                            found = true;
                            System.out.println("Element found without scrolling.");
                        }
                    } catch (StaleElementReferenceException e) {
                        System.out.println("Stale element on first check. Will scroll.");
                    }
                }
                if (!found) {
                    for (int j = 0; j <= 25; j++) {
                        elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text=\"" + text + "\"]"));
                        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                            System.out.println("Element found after " + j + " scroll attempt(s).");
                            break;
                        }
                        swipeAtPosition(anchorX, startY, anchorX, endY);
                        Thread.sleep(300);
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found.");
            }

            finally {
                // restore global implicit wait
                androidDriver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
            }

        }
        else { // iOS
            boolean found = false;
            int maxScrollAttempts = 25;
            int scrollCount = 0;

            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenHeight = screenSize.getHeight();
            int anchorX = screenSize.getWidth() / 2;
            int scrollStartY = (int) (screenHeight / 1.3);
            int scrollEndY = screenHeight / 2;


       try {
           List<WebElement> elements = iosDriver.findElements(By.xpath("//*[@label='" + text + "']"));

           if (!elements.isEmpty()) {
               try {
                   iosDriver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);

                   WebElement element = elements.get(0);
                   int elementY = element.getLocation().getY();
                   if (elementY >= 0 && elementY <= screenHeight && element.isDisplayed()) {
                       found = true;
                   }
               } catch (StaleElementReferenceException e) {
                   System.out.println("Stale element on first check. Will scroll.");
               }
           }

           if (!found) {
               while (!found && scrollCount < maxScrollAttempts) {
                   Reporter.writeLog("Scrolling...");
                   swipeAtPositionIOS(anchorX, scrollStartY, anchorX, scrollEndY);
                   Thread.sleep(500);
                   try {
                       elements = iosDriver.findElements(By.xpath("//*[@label='" + text + "']"));
                       if (!elements.isEmpty()) {
                           WebElement element = elements.get(0);
                           int elementY = element.getLocation().getY();
                           if (elementY >= 0 && elementY <= screenHeight && element.isDisplayed()) {
                               found = true;

                               break;
                           }
                       }
                   } catch (StaleElementReferenceException e) {
                       System.out.println("Stale element after scroll. Retrying...");
                   }

                   scrollCount++;
               }
               Thread.sleep(500);
               if (found) {
                   System.out.println("Element found after " + scrollCount + 1 + " scroll attempt(s).");
               } else {
                   System.out.println("Element not found within " + maxScrollAttempts + " attempts.");
               }

           }
       }
       catch (StaleElementReferenceException e) {
           System.out.println("Stale element after scroll. Retrying...");
       }
       finally {
           // restore global implicit wait
           iosDriver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
       }

        }
    }

    public void scrollToPartialText(String text) throws InterruptedException {

        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            boolean found = false;
            Dimension screenSize = androidDriver.manage().window().getSize();
            int anchorX = screenSize.getWidth() / 2;
            int startY = (int) (screenSize.getHeight() / 1.3);
            int endY = screenSize.getHeight() / 2;
            try {
                androidDriver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text,\"" + text + "\")]"));
//                List<WebElement> elements = androidDriver.findElements(
//                        AppiumBy.androidUIAutomator("new UiSelector().text(\"" + text + "\")")
//                );
                if (!elements.isEmpty()) {
                    WebElement element = elements.get(0);
                    try {
                        if (element.isDisplayed()) {
                            found = true;
                            System.out.println("Element found without scrolling.");
                        }
                    } catch (StaleElementReferenceException e) {
                        System.out.println("Stale element on first check. Will scroll.");
                    }
                }
                if (!found) {
                    for (int j = 0; j <= 25; j++) {
                        elements = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text,\"" + text + "\")]"));
                        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                            System.out.println("Element found after " + j + " scroll attempt(s).");
                            break;
                        }
                        swipeAtPosition(anchorX, startY, anchorX, endY);
                        waitForSeconds(1);
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found.");
            }

            finally {
                // restore global implicit wait
                androidDriver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
            }

        }
        else { // iOS
            boolean found = false;
            int maxScrollAttempts = 25;
            int scrollCount = 0;

            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenHeight = screenSize.getHeight();
            int anchorX = screenSize.getWidth() / 2;
            int scrollStartY = (int) (screenHeight / 1.3);
            int scrollEndY = screenHeight / 2;
            try {
                List<WebElement> elements = iosDriver.findElements(By.xpath("//*[contains(@name,'" + text + "')]"));

                if (!elements.isEmpty()) {
                    try {
                        iosDriver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);

                        WebElement element = elements.get(0);
                        int elementY = element.getLocation().getY();
                        if (elementY >= 0 && elementY <= screenHeight && element.isDisplayed()) {
                            found = true;
                        }
                    } catch (StaleElementReferenceException e) {
                        System.out.println("Stale element on first check. Will scroll.");
                    }
                }

                if (!found) {
                    while (!found && scrollCount < maxScrollAttempts) {
                        Reporter.writeLog("Scrolling...");
                        swipeAtPositionIOS(anchorX, scrollStartY, anchorX, scrollEndY);
                        waitForSeconds(2);
                        try {
                            elements = iosDriver.findElements(By.xpath("//*[contains(@name,\"" + text + "\")]"));
                            if (!elements.isEmpty()) {
                                WebElement element = elements.get(0);
                                int elementY = element.getLocation().getY();
                                if (elementY >= 0 && elementY <= screenHeight && element.isDisplayed()) {
                                    found = true;

                                    break;
                                }
                            }
                        } catch (StaleElementReferenceException e) {
                            System.out.println("Stale element after scroll. Retrying...");
                        }

                        scrollCount++;
                    }
                    waitForSeconds(2);
                    if (found) {
                        System.out.println("Element found after " + scrollCount + 1 + " scroll attempt(s).");
                    } else {
                        System.out.println("Element not found within " + maxScrollAttempts + " attempts.");
                    }

                }
            }
            catch (StaleElementReferenceException e) {
                System.out.println("Stale element after scroll. Retrying...");
            }
            finally {
                // restore global implicit wait
                iosDriver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
            }

        }
    }

    public void swipeAction(WebElement ele, String direction){
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android"))
        {
            ((JavascriptExecutor) androidDriver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                    "elementId", ((RemoteWebElement) ele).getId(),
                    "direction", direction,
                    "percent", 1,
                    "speed",1500
            ));
        }
        else
        {
            Map<String, Object> params1 = new HashMap<String, Object>();
            params1.put("direction", direction);
            params1.put("percent",0.3);
            params1.put("element", ((RemoteWebElement)ele).getId());
            iosDriver.executeScript("mobile:swipe", params1);
        }
    }

    public void modifySwipeGesture(int centerX,int centerY, String direction){

        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android"))
        {
            ((JavascriptExecutor) androidDriver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                    "left", centerX - 20,
                    "top", centerY - 20,
                    "width", 100,
                    "height", 100,
                    "direction", direction,
                    "percent", 0.6F,
                    "speed", 800
            ));
        }
    }


    private void isElementNotNull(WebElement ele) {
        if (ele == null) {
            Reporter.writeLog("Element is null");
            Assert.fail("Element is null");
        }
    }

    public void scrollDown() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android"))
        {
            Dimension size = androidDriver.manage().window().getSize();
            int startX = size.getWidth() / 2;
            int startY = size.getHeight() /2;
            int endX = startX;
            int endY = (int) (size.getHeight() * 0.25);
            PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence sequence = new Sequence(finger1, 1)
                    .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                    .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(new Pause(finger1, Duration.ofMillis(200)))
                    .addAction(finger1.createPointerMove(Duration.ofMillis(100), PointerInput.Origin.viewport(), endX, endY))
                    .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            androidDriver.perform(Collections.singletonList(sequence));
        }
        else{
            try {
                Dimension size = iosDriver.manage().window().getSize();
                int width = size.getWidth();
                int height = size.getHeight();

                int startX = width / 2;
                int startY = (int) (height * 0.9); // Start near bottom
                int endY = startY - (int) (height * 0.5); // Scroll up 50% of screen height

                PointerInput finger1 = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
                Sequence swipe = new Sequence(finger1, 1)
                        .addAction(finger1.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                        .addAction(finger1.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                        .addAction(new Pause(finger1, Duration.ofMillis(200)))
                        .addAction(finger1.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY))
                        .addAction(finger1.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

                iosDriver.perform(Collections.singletonList(swipe));
            }
            catch (WebDriverException e) {
                if (e.getMessage().contains("unrecognized selector")) {
                    System.out.println("Error: Failed to find the element or interact with it due to unrecognized selector.");
                } else {

                    System.out.println("Unexpected WebDriverException: " + e.getMessage());
                    throw e;
                }
            } catch (Exception e) {

                System.out.println("Unexpected exception: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public void scrollToWebElementiOS(String text) {
        Map<String, Object> params = new HashMap<>();
        // params.put("element", ((RemoteWebElement) ele).getId());
        params.put("direction", "down");
        params.put("predicateString", "label == '" + text + "'");
        iosDriver.executeScript("mobile:scroll", params);
    }

    public void swipeAtPositionBoth(int startX, int startY, int endX, int endY) {
        HashMap<String, Object> dragParams = new HashMap<>();
        dragParams.put("startX", startX);
        dragParams.put("startY", startY);
        dragParams.put("endX", endX);
        dragParams.put("endY", endY);
        dragParams.put("speed", 1000); // Adjust speed if necessary
        if (config.getPlatform().equalsIgnoreCase("android")) {
            ((JavascriptExecutor) androidDriver).executeScript("mobile: dragGesture", dragParams);
        }
        else{
            iosDriver.executeScript("mobile: dragGesture", dragParams);
        }
    }

    public void swipeActionWithParam(WebElement ele, String direction, int speed, float percent) {
        Rectangle rect = ele.getRect();
        int startX = rect.getX() + rect.getWidth() / 2;
        int startY = rect.getY() + rect.getHeight() / 2;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            Map<String, Object> androidParams = Map.of(
                    "direction", direction,
                    "percent", percent,
                    "speed", speed,
                    "left", startX - 20,
                    "top", startY - 20
            );
            ((JavascriptExecutor) androidDriver).executeScript("mobile: swipeGesture", androidParams);
        } else {
            Map<String, Object> iosParams = new HashMap<>();
            iosParams.put("element", ((RemoteWebElement) ele).getId());
            iosParams.put("direction", direction);
            iosParams.put("percent", percent);
            iosParams.put("speed", speed);
            iosParams.put("left", startX-20);
            iosParams.put("top", startY-20);

            iosDriver.executeScript("mobile:swipe", iosParams);
        }
    }



    public WebElement getWebElement(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String elm;
            if (text.contains("'")) {
                // Split on apostrophe and build using concat
                String[] parts = text.split("'");
                StringBuilder concatBuilder = new StringBuilder("concat(");
                for (int i = 0; i < parts.length; i++) {
                    concatBuilder.append("'").append(parts[i]).append("'");
                    if (i < parts.length - 1) {
                        concatBuilder.append(", \"'\", ");
                    }
                }
                concatBuilder.append(")");
                elm = "//android.widget.TextView[contains(@text," + concatBuilder.toString() + ")]";
            } else {
                //elm = "//android.widget.TextView[contains(@text,'" + text + "')]";
                elm=String.format("//android.widget.TextView[contains(@text,'%s')]",text);
            }
            WebDriverWait wait = new WebDriverWait(androidDriver,Duration.ofSeconds(60));
            return wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath(elm))));
            //return androidDriver.findElement(By.xpath(elm));
        }else {
//            String elm=String.format("//*[contains(@label,'%s')]",text);
            String elm= "//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public WebElement xpathAndroid(String text){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String ele = "//*[@text="+ buildXpathForText(text) +"]";
            return androidDriver.findElement(By.xpath(ele));
        }
        return null;
    }


    public WebElement dynamicXpathAndroidIOS(String text){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+"]";
            return androidDriver.findElement(By.xpath(ele));
        }else{
            String elm= "//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public WebElement dynamicXpathAndroidIOSLast(String text){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "(//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+"])[last()]";
            return androidDriver.findElement(By.xpath(ele));
        }else{
            String elm= "(//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"])[last()]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public WebElement dynamicContainsXpathAndroidIOS(String text){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "//*[contains(@text,"+buildXpathForText(text)+") or contains(@content-desc,"+buildXpathForText(text)+")]";
            return androidDriver.findElement(By.xpath(ele));
        }else{
            String elm= "//*[contains(@name,"+buildXpathForText(text)+") or contains(@label,"+buildXpathForText(text)+")]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public boolean isElementNotDisplayed(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            try {
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(5));
                return wait.until(
                        ExpectedConditions.invisibilityOfElementLocated(
                                By.xpath("//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]")
                        )
                );
            }catch(Exception e){
                System.out.println("IOS, Element was not displayed and wait for Visible timed out method threw an exception.");
                return false;

            }

        }else{
            try {
                WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(5));
                 return wait.until(
                        ExpectedConditions.invisibilityOfElementLocated(
                                By.xpath("//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+"]")
                        )
                );
            }catch(Exception e){
                System.out.println("Android, Element was not displayed and wait for Visible timed out method threw an exception.");
                return  false;

            }

        }

    }

    public boolean isElementContainsNotDisplayed(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            try {
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(5));
                return wait.until(
                        ExpectedConditions.invisibilityOfElementLocated(
                                By.xpath("(//*[contains(@name,"+buildXpathForText(text)+") or contains(@label,"+buildXpathForText(text)+")])[last()]")
                        )
                );
            }catch(Exception e){
                System.out.println("IOS, Element was not displayed and wait for Visible timed out method threw an exception.");
                return false;

            }

        }else{
            try {
                WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(5));
                return wait.until(
                        ExpectedConditions.invisibilityOfElementLocated(
                                By.xpath("//*[contains(@text,"+buildXpathForText(text)+") or contains(@content-desc,"+buildXpathForText(text)+")]")
                        )
                );
            }catch(Exception e){
                System.out.println("Android, Element was not displayed and wait for Visible timed out method threw an exception.");
                return  false;

            }

        }

    }

    public WebElement precedingSiblingForPromptableDiscount(String text){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+"]";
            return androidDriver.findElement(By.xpath(ele));
        }else{
            String elm= "//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]";
            return iosDriver.findElement(By.xpath(elm));
        }
    }

    public List<WebElement> dynamicXpathWebelements(String text){
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            String ele = "//*[@text="+buildXpathForText(text)+" or @content-desc="+buildXpathForText(text)+"]";
            return androidDriver.findElements(By.xpath(ele));
        }else{
            String elm= "//*[@name="+buildXpathForText(text)+" or @label="+buildXpathForText(text)+"]";
            return iosDriver.findElements(By.xpath(elm));
        }
    }

    public String buildXpathForText(String text){
        if(!text.contains("'")){
            return "'"+text+"'";
        }
        String [] parts=text.split("'");
        StringBuilder xpath = new StringBuilder("concat(");
        for(int i=0;i<parts.length;i++){
            xpath.append("'").append(parts[i]).append("'");
            if(i<parts.length-1){
                xpath.append(", \"'\", ");
            }
        }
        xpath.append(")");
        return xpath.toString();

    }


    public void clickElementByName(String name) throws InterruptedException {
        clickElement(getWebElements(name).get(0));
    }

    public void userScrollAndTapsOnName(String name) throws InterruptedException {
        waitForSeconds(3);
        scrollToText(name);
        waitForSeconds(3);
        elementToCenter(name);
        waitForSeconds(3);
        clickElementByName(name);
        waitForSeconds(3);
    }

    public List<WebElement> getWebElementForNegativeScenario(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String elm=String.format("//android.widget.TextView[@text='%s']",text);
//            List<WebElement> elements = androidDriver.findElements(By.xpath(elm));
            return androidDriver.findElements(By.xpath(elm));
        }else {
            String elm=String.format("//*[contains(@label,'%s')]",text);
            return iosDriver.findElements(By.xpath(elm));
        }
    }
    // Swipe method using mobile: swipeGesture
    public void swipeAtPosition(int startX, int startY, int endX, int endY) {
        HashMap<String, Object> dragParams = new HashMap<>();
        dragParams.put("startX", startX);
        dragParams.put("startY", startY);
        dragParams.put("endX", endX);
        dragParams.put("endY", endY);
        dragParams.put("speed", 300); // Adjust speed if necessary
        ((JavascriptExecutor) androidDriver).executeScript("mobile: dragGesture", dragParams);
    }

    public void swipeAtPositionIOS(int startX, int startY, int endX, int endY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(100)))
                .addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        iosDriver.perform(Collections.singletonList(swipe));
    }

    public void slowSwipeAtPositionIOS(int startX, int startY, int endX, int endY) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1)
                .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                .addAction(new Pause(finger, Duration.ofMillis(200)))
                .addAction(finger.createPointerMove(Duration.ofMillis(1500), PointerInput.Origin.viewport(), endX, endY))
                .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        iosDriver.perform(Collections.singletonList(swipe));
    }

    public void slowScroll() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            Dimension size = androidDriver.manage().window().getSize();
            int startX = size.getWidth() / 2;
            int startY = (int) (size.getHeight() * 0.7);
            int endX = startX;
            int endY = (int) (size.getHeight() * 0.3);

            HashMap<String, Object> dragParams = new HashMap<>();
            dragParams.put("startX", startX);
            dragParams.put("startY", startY);
            dragParams.put("endX", endX);
            dragParams.put("endY", endY);
            dragParams.put("speed", 300);
            ((JavascriptExecutor) androidDriver).executeScript("mobile: dragGesture", dragParams);
        } else {
            Dimension size = iosDriver.manage().window().getSize();
            int startX = size.getWidth() / 2;
            int startY = (int) (size.getHeight() * 0.7);
            int endX = startX;
            int endY = (int) (size.getHeight() * 0.3);

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1)
                    .addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY))
                    .addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()))
                    .addAction(new Pause(finger, Duration.ofMillis(100)))
                    .addAction(finger.createPointerMove(Duration.ofMillis(1500), PointerInput.Origin.viewport(), endX, endY))
                    .addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            iosDriver.perform(Collections.singletonList(swipe));
        }
    }

    public List<WebElement> getWebElements(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String elm = String.format("//*[@text=\"%s\"]", text);
            return androidDriver.findElements(By.xpath(elm));
        }else {
            String elm=String.format("//*[contains(@label,'%s')]",text);
            return iosDriver.findElements(By.xpath(elm));
        }
    }

    public List<WebElement> getContainsWebElements(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String elm=String.format("//*[contains(translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'%s')]",text.toLowerCase());
            // System.out.println(elm);
            return androidDriver.findElements(By.xpath(elm));
        }else {
            String elm=String.format("//*[contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'%s')][@visible='true']",text.toLowerCase());
            return iosDriver.findElements(By.xpath(elm));
        }
    }

    public void typeText2(WebElement ele, String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(ele);
            elementToBeClickable(ele);
            WebElement activeElement = androidDriver.switchTo().activeElement();
            activeElement.sendKeys(text);
            Actions actions = new Actions(androidDriver);
            actions.sendKeys(Keys.ENTER).perform();
        }
        else {
            clickElement(ele);
            elementToBeClickable(ele);
            WebElement activeElement = iosDriver.switchTo().activeElement();
            activeElement.sendKeys(text);
            Actions actions = new Actions(iosDriver);
            waitForSeconds(1);
            actions.sendKeys(Keys.ENTER).perform();
        }
    }

    public void elementToCenter(String text) {
        config = Configuration.getInstance().loadConfiguration();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                waitForSeconds(1);

                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + text + "']"));
                if (elements.isEmpty()) {
                    System.out.println("Element with text '" + text + "' not found on the screen.");
                    return;
                }

                WebElement element = elements.get(0);

                Point elementLocation = element.getLocation();
                Dimension elementSize = element.getSize();
                int elementCenterY = elementLocation.getY() + (elementSize.height / 2);

                Dimension screenSize = androidDriver.manage().window().getSize();
                int screenHeight = screenSize.getHeight();
                int screenCenterY = screenHeight / 2;

                int offset = screenCenterY - elementCenterY;
                int maxSwipeDistance = 1000;  // Max swipe distance in pixels,
                offset = Math.max(Math.min(offset, maxSwipeDistance), -maxSwipeDistance);

                int anchorX = screenSize.getWidth() / 2;

                int startY = screenCenterY;
                int endY = screenCenterY + offset;

                swipeVerticallyAndroid(startY, endY, anchorX);

                waitForSeconds(1);

            } catch (Exception e) {
                System.out.println("Android error: " + e.getMessage());
                e.printStackTrace();
            }

        }
        else {
            try {
                List<WebElement> elements = iosDriver.findElements(By.xpath("//*[contains(@label, '" + text + "')]"));

                if (elements.isEmpty()) {
                    System.out.println("Element with text '" + text + "' not found on the screen.");
                    return;
                }

                WebElement element = elements.get(0);

                Point elementLocation = element.getLocation();
                Dimension elementSize = element.getSize();
                int elementCenterY = elementLocation.getY() + (elementSize.height / 2);

                Dimension screenSize = iosDriver.manage().window().getSize();
                int screenHeight = screenSize.getHeight();
                int screenCenterY = screenHeight / 2;

                int moveY = screenCenterY - elementCenterY;

                int anchorX = screenSize.getWidth() / 2;

                int startY = elementCenterY;
                int endY = elementCenterY + moveY;

                Reporter.writeLog("centering the element");
                swipeAtPositionIOS(anchorX,startY,anchorX,endY);
                Thread.sleep(500);
                //waitForSeconds(1);

            } catch (WebDriverException e) {
                System.out.println("WebDriverException: " + e.getMessage());
                if (e.getMessage().contains("unrecognized selector")) {
                    System.out.println("Error: Element not interactable due to selector issue.");
                }
            } catch (Exception e) {
                System.out.println("Unexpected exception: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public void elementToTop(String text) {
        config = Configuration.getInstance().loadConfiguration();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                //waitForSeconds(3);
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + text + "']"));
                if (elements.isEmpty()) {
                    System.out.println("Element with text '" + text + "' not found on the screen.");
                    return;
                }

                WebElement element = elements.get(0);

                Point elementLocation = element.getLocation();
                Dimension elementSize = element.getSize();
                int elementCenterY = elementLocation.getY() + (elementSize.height / 2);

                Dimension screenSize = androidDriver.manage().window().getSize();
                int screenHeight = screenSize.getHeight();
                int screenCenterY = screenHeight / 2;

                int offset = screenCenterY - elementCenterY;
                int maxSwipeDistance = 1000;  // Max swipe distance in pixels,
                offset = Math.max(Math.min(offset, maxSwipeDistance), -maxSwipeDistance);

                int anchorX = screenSize.getWidth() / 2;

                int startY = (int) (screenHeight * 0.92);
                int endY = endY = (int) (screenHeight * 0.8) + offset;

                swipeVerticallyAndroid(startY, endY, anchorX);

                waitForSeconds(1);

            } catch (Exception e) {
                System.out.println("Android error: " + e.getMessage());
                e.printStackTrace();
            }

        }
        else {
            try {
                List<WebElement> elements = iosDriver.findElements(By.xpath("//*[contains(@name, '" + text + "')][@visible='true']"));

                if (elements.isEmpty()) {
                    System.out.println("Element with text '" + text + "' not found on the screen.");
                    return;
                }

                WebElement element = elements.get(0);

                Point elementLocation = element.getLocation();
                Dimension elementSize = element.getSize();
                int elementCenterY = elementLocation.getY() + (elementSize.height / 2);

                Dimension screenSize = iosDriver.manage().window().getSize();
                int screenHeight = screenSize.getHeight();
                int screenCenterY = screenHeight / 2;

                int moveY = screenCenterY - elementCenterY;

                int anchorX = screenSize.getWidth() / 2;

//                int startY = elementCenterY;
//                int endY = elementCenterY + moveY;

                int startY = (int) (screenHeight * 0.92);
                int endY = endY = (int) (screenHeight * 0.68) + moveY;

                Reporter.writeLog("moving the element to top");
                swipeAtPositionIOS(anchorX,startY,anchorX,endY);
                Thread.sleep(500);
                //waitForSeconds(1);

            } catch (WebDriverException e) {
                System.out.println("WebDriverException: " + e.getMessage());
                if (e.getMessage().contains("unrecognized selector")) {
                    System.out.println("Error: Element not interactable due to selector issue.");
                }
            } catch (Exception e) {
                System.out.println("Unexpected exception: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public void swipeVerticallyAndroid(int startY, int endY, int anchorX) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), anchorX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), anchorX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Arrays.asList(swipe));
    }

    public void swipeVerticallyIOS(int startY, int endY, int anchorX) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), anchorX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), anchorX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        iosDriver.perform(Arrays.asList(swipe));
    }

    public void elementToCenterForWhatNew() {
        // Find the element by its text
        if(config.getPlatform().equalsIgnoreCase("android")) {
            WebElement element = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'New')]"));
            // Get the element's location and size
            Point elementLocation = element.getLocation();
            Dimension elementSize = element.getSize();
            int elementCenterY = elementLocation.getY() + (elementSize.height / 2);
            // Get the screen height
            Dimension screenSize = androidDriver.manage().window().getSize();
            int screenHeight = screenSize.getHeight();
            // Calculate the scroll distance (how far the element is from the center of the screen)
            int moveY = (screenHeight / 2) - elementCenterY;
            // Create Actions object
            Actions actions = new Actions(androidDriver);
            // Perform the swipe gesture by dragging the screen upwards or downwards
            actions.moveToElement(element)
                    .clickAndHold()
                    .moveByOffset(0, moveY)  // Scroll the element to center vertically
                    .release()
                    .perform();
        }
        else
        {
            try {
                // Locate the element by XPath
                WebElement element = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'New')]"));
                // Get the element's location and size
                Point elementLocation = element.getLocation();
                Dimension elementSize = element.getSize();
                int elementCenterY = elementLocation.getY() + (elementSize.height / 2);
                // Get the screen height
                Dimension screenSize = iosDriver.manage().window().getSize();
                int screenHeight = screenSize.getHeight();
                // Calculate the scroll distance (how far the element is from the center of the screen)
                int moveY = (screenHeight / 2) - elementCenterY;
                // Create Actions object to perform the swipe gesture
                Actions actions = new Actions(iosDriver);
                // Perform the swipe gesture
                actions.moveToElement(element)
                        .clickAndHold()
                        .moveByOffset(0, moveY)  // Scroll the element to center vertically
                        .release()
                        .perform();

            } catch (WebDriverException e) {
                if (e.getMessage().contains("unrecognized selector")) {
                    System.out.println("Error: Failed to find the element or interact with it due to unrecognized selector.");
                } else {
                    System.out.println("Unexpected WebDriverException: " + e.getMessage());
                    throw e;
                }
            } catch (Exception e) {
                System.out.println("Unexpected exception: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    public void elementToCenterForDeals() {
        // Find the element by its text
        if(config.getPlatform().equalsIgnoreCase("android")) {
            WebElement element = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Deals & Top Sellers')]"));
            // Get the element's location and size
            Point elementLocation = element.getLocation();
            Dimension elementSize = element.getSize();
            int elementCenterY = elementLocation.getY() + (elementSize.height / 2);
            // Get the screen height
            Dimension screenSize = androidDriver.manage().window().getSize();
            int screenHeight = screenSize.getHeight();
            // Calculate the scroll distance (how far the element is from the center of the screen)
            int moveY = (screenHeight / 2) - elementCenterY;
            // Create Actions object
            Actions actions = new Actions(androidDriver);
            // Perform the swipe gesture by dragging the screen upwards or downwards
            actions.moveToElement(element)
                    .clickAndHold()
                    .moveByOffset(0, moveY)  // Scroll the element to center vertically
                    .release()
                    .perform();
        }
        else
        {
            try {
                // Locate the element by XPath
                WebElement element = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'Deals & Top Sellers')]"));
                // Get the element's location and size
                Point elementLocation = element.getLocation();
                Dimension elementSize = element.getSize();
                int elementCenterY = elementLocation.getY() + (elementSize.height / 2);
                // Get the screen height
                Dimension screenSize = iosDriver.manage().window().getSize();
                int screenHeight = screenSize.getHeight();
                // Calculate the scroll distance (how far the element is from the center of the screen)
                int moveY = (screenHeight / 2) - elementCenterY;
                // Create Actions object to perform the swipe gesture
                Actions actions = new Actions(iosDriver);
                // Perform the swipe gesture
                actions.moveToElement(element)
                        .clickAndHold()
                        .moveByOffset(0, moveY)  // Scroll the element to center vertically
                        .release()
                        .perform();

            } catch (WebDriverException e) {
                if (e.getMessage().contains("unrecognized selector")) {
                    System.out.println("Error: Failed to find the element or interact with it due to unrecognized selector.");
                } else {
                    System.out.println("Unexpected WebDriverException: " + e.getMessage());
                    throw e;
                }
            } catch (Exception e) {
                System.out.println("Unexpected exception: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }


    public void scrollToEle(){
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                TRY:
                for (int j = 0; j <= 12; j++) {
                    try {
                        // Modify the XPath here to use contains() for the text "New"
                        List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text, 'New')]"));

                        if (!elements.isEmpty()) {
                            // Element found with the text containing "New"
                            break TRY;  // Exit loop if element is found
                        }

                        // Scroll forward if element is not found
                        androidDriver.findElement(AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

                    } catch (NoSuchElementException e) {
                        System.out.println("Element not found ");
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found ");
            }
        } else {
            // iOS section - Unchanged, no modification needed for this example
            List<WebElement> elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'New')]"));
            WebElement scrollableElement = iosDriver.findElement(By.xpath("(//XCUIElementTypeScrollView)[1]"));

            // Set up a flag and scroll parameters
            boolean found = false;
            int maxScrollAttempts = 25;  // Limit to prevent infinite scrolling
            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenHeight = screenSize.height;
            int scrollIncrement = (int)(screenHeight * 0.6);  // Scroll by 60% of screen height
            int scrollCount = 0;

            while (!found && scrollCount < maxScrollAttempts) {
                // Get the starting Y position of the scrollable element
                int startY = scrollableElement.getLocation().getY();
                int endY = startY + scrollIncrement;  // Scroll down by a larger increment

                // Perform a small scroll using mobile:swipe
                Map<String, Object> params = new HashMap<>();
                params.put("direction", "up");
                params.put("element", ((RemoteWebElement) scrollableElement).getId());
                params.put("startY", startY);     // Starting Y coordinate
                params.put("endY", endY);         // Ending Y coordinate (scroll increment)
                params.put("duration", 1);        // Adjust duration for smoothness (optional)
                params.put("toVisible", true);    // Ensure the element is visible
                iosDriver.executeScript("mobile:swipe", params);

                // Wait for the UI to settle with a small sleep (increase if needed)
                try {
                    Thread.sleep(500);  // Increase wait time
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Check if the element is visible after the scroll
                elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'New')]"));
                if (!elements.isEmpty()) {
                    WebElement element = elements.get(0); // Check the first found element
                    if (element.isDisplayed()) {
                        found = true;  // Element found and visible
                    }
                }

                // If the element wasn't found, increment the scroll count
                scrollCount++;
            }

            waitForSeconds(5);  // Wait for 10 seconds before completing (adjust as needed)

            if (found) {
                System.out.println("Element found after " + scrollCount + " scroll attempts.");
            } else {
                System.out.println("Element not found within " + maxScrollAttempts + " attempts.");
            }
        }

    }

    public void scrollToDealsCategory(){
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                TRY:
                for (int j = 0; j <= 12; j++) {
                    try {
                        // Modify the XPath here to use contains() for the text "New"
                        List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text, 'Deals & Top Sellers')]"));

                        if (!elements.isEmpty()) {
                            // Element found with the text containing "New"
                            break TRY;  // Exit loop if element is found
                        }

                        // Scroll forward if element is not found
                        androidDriver.findElement(AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

                    } catch (NoSuchElementException e) {
                        System.out.println("Element not found ");
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found ");
            }
        } else {
            // iOS section - Unchanged, no modification needed for this example
            List<WebElement> elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'New')]"));
            WebElement scrollableElement = iosDriver.findElement(By.xpath("(//XCUIElementTypeScrollView)[1]"));

            // Set up a flag and scroll parameters
            boolean found = false;
            int maxScrollAttempts = 25;  // Limit to prevent infinite scrolling
            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenHeight = screenSize.height;
            int scrollIncrement = (int)(screenHeight * 0.6);  // Scroll by 60% of screen height
            int scrollCount = 0;

            while (!found && scrollCount < maxScrollAttempts) {
                // Get the starting Y position of the scrollable element
                int startY = scrollableElement.getLocation().getY();
                int endY = startY + scrollIncrement;  // Scroll down by a larger increment

                // Perform a small scroll using mobile:swipe
                Map<String, Object> params = new HashMap<>();
                params.put("direction", "up");
                params.put("element", ((RemoteWebElement) scrollableElement).getId());
                params.put("startY", startY);     // Starting Y coordinate
                params.put("endY", endY);         // Ending Y coordinate (scroll increment)
                params.put("duration", 1);        // Adjust duration for smoothness (optional)
                params.put("toVisible", true);    // Ensure the element is visible
                iosDriver.executeScript("mobile:swipe", params);

                // Wait for the UI to settle with a small sleep (increase if needed)
                try {
                    Thread.sleep(1000);  // Increase wait time
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Check if the element is visible after the scroll
                elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'Deals & Top Sellers')]"));
                if (!elements.isEmpty()) {
                    WebElement element = elements.get(0); // Check the first found element
                    if (element.isDisplayed()) {
                        found = true;  // Element found and visible
                    }
                }

                // If the element wasn't found, increment the scroll count
                scrollCount++;
            }

            waitForSeconds(5);  // Wait for 10 seconds before completing (adjust as needed)

            if (found) {
                System.out.println("Element found after " + scrollCount + " scroll attempts.");
            } else {
                System.out.println("Element not found within " + maxScrollAttempts + " attempts.");
            }
        }

    }

    public void fingerSwipe_ToCloseCompleteScreenDownFromLeftCornerIOS(int startX, int startY, int endY){
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        iosDriver.perform(Arrays.asList(swipe));

    }

    public void scrollToMyText(){
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                TRY:
                for (int j = 0; j <= 12; j++) {
                    try {
                        // Modify the XPath here to use contains() for the text "New"
                        List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text, 'Total')]"));

                        if (!elements.isEmpty()) {
                            // Element found with the text containing "New"
                            break TRY;  // Exit loop if element is found
                        }

                        // Scroll forward if element is not found
                        androidDriver.findElement(AppiumBy.androidUIAutomator(
                                "new UiScrollable(new UiSelector().scrollable(true)).scrollForward()"));

                    } catch (NoSuchElementException e) {
                        System.out.println("Element not found ");
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found ");
            }
        } else {
            // iOS section - Unchanged, no modification needed for this example
            List<WebElement> elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'New')]"));
            WebElement scrollableElement = iosDriver.findElement(By.xpath("(//XCUIElementTypeScrollView)[1]"));

            // Set up a flag and scroll parameters
            boolean found = false;
            int maxScrollAttempts = 25;  // Limit to prevent infinite scrolling
            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenHeight = screenSize.height;
            int scrollIncrement = (int)(screenHeight * 0.6);  // Scroll by 60% of screen height
            int scrollCount = 0;

            while (!found && scrollCount < maxScrollAttempts) {
                // Get the starting Y position of the scrollable element
                int startY = scrollableElement.getLocation().getY();
                int endY = startY + scrollIncrement;  // Scroll down by a larger increment

                // Perform a small scroll using mobile:swipe
                Map<String, Object> params = new HashMap<>();
                params.put("direction", "up");
                params.put("element", ((RemoteWebElement) scrollableElement).getId());
                params.put("startY", startY);     // Starting Y coordinate
                params.put("endY", endY);         // Ending Y coordinate (scroll increment)
                params.put("duration", 1);        // Adjust duration for smoothness (optional)
                params.put("toVisible", true);    // Ensure the element is visible
                iosDriver.executeScript("mobile:swipe", params);

                // Wait for the UI to settle with a small sleep (increase if needed)
                try {
                    Thread.sleep(2000);  // Increase wait time
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

                // Check if the element is visible after the scroll
                elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'Total')]"));
                if (!elements.isEmpty()) {
                    WebElement element = elements.get(0); // Check the first found element
                    if (element.isDisplayed()) {
                        found = true;  // Element found and visible
                    }
                }

                // If the element wasn't found, increment the scroll count
                scrollCount++;
            }

            waitForSeconds(5);  // Wait for 10 seconds before completing (adjust as needed)

            if (found) {
                System.out.println("Element found after " + scrollCount + " scroll attempts.");
            } else {
                System.out.println("Element not found within " + maxScrollAttempts + " attempts.");
            }
        }

    }
    public void clickOn(String text){
        try {
            scrollToText(text);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String elm=String.format("//*[contains(@text,'%s')]",text);
            WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(),Duration.ofSeconds(70));
            WebElement clickElm =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath((elm))));
            if(!androidDriver.findElements(By.xpath(elm)).isEmpty()){
                clickElement(androidDriver.findElements(By.xpath(elm)).get(0));
            }

        }else {
            String elm=String.format("//*[@label='%s']",text);
            WebDriverWait wait = new WebDriverWait(DriverManager.getIOSdDriver(),Duration.ofSeconds(70));
            WebElement clickElm =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath((elm))));

            if(!iosDriver.findElements(By.xpath(elm)).isEmpty()){
                clickElement(iosDriver.findElements(By.xpath(elm)).get(0));
            }
        }
        waitForSeconds(5);
    }
    public void killApp() {
        config = Configuration.getInstance().loadConfiguration();
        HashMap<String, String> startActivityArgs = new HashMap<>();
        RunningAPP = config.getAppName();
        CurrentBundleID = config.getBundleId();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if(config.getAppName().equalsIgnoreCase("7Now")){
                startActivityArgs.put("appId", "com.seven.eleven.phoenix.uat");
                DriverManager.getAndroidDriver().executeScript("mobile:terminateApp", startActivityArgs);
                startActivityArgs.clear();
            }
            else{
                startActivityArgs.put("appId", "com.sei.android");
                DriverManager.getAndroidDriver().executeScript("mobile:terminateApp", startActivityArgs);
                startActivityArgs.clear();
            }

        }else {
            if(config.getAppName().equalsIgnoreCase("7Now")){
                startActivityArgs.put("bundleId", "com.sevennowuat.PhoenixiOS");
                DriverManager.getIOSdDriver().executeScript("mobile:terminateApp", startActivityArgs);
                startActivityArgs.clear();
            }
            else{
                startActivityArgs.put("bundleId", "com.sei.enterprise.sherman");
                DriverManager.getIOSdDriver().executeScript("mobile:terminateApp", startActivityArgs);
                startActivityArgs.clear();
            }
        }
    }

    public void relaunchApp() {

        config = Configuration.getInstance().loadConfiguration();
        HashMap<String, String> startActivityArgs = new HashMap<>();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if(config.getAppName().equalsIgnoreCase("7Now")){
                DriverManager.getAndroidDriver().activateApp("com.seven.eleven.phoenix.uat");
            }
            else{
                DriverManager.getAndroidDriver().activateApp("com.sei.android");
                waitForSeconds(8);
                PageManager.getInstance().getHomePage().selectOrderTab();
            }

        }else {
            if(config.getAppName().equalsIgnoreCase("7Now")){
                startActivityArgs.put("bundleId", "com.sevennowuat.PhoenixiOS");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                List<WebElement> locationPopup= iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]"));
                if(!locationPopup.isEmpty()){
                    locationPopup.get(0).click();
                }
            }
            else{
                startActivityArgs.put("bundleId", "com.sei.enterprise.sherman");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                List<WebElement> locationPopup= iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]"));
                if(!locationPopup.isEmpty()){
                    locationPopup.get(0).click();
                }
                PageManager.getInstance().getHomePage().selectOrderTab();
            }
        }
    }

    public void relaunchAppAlone() {

        config = Configuration.getInstance().loadConfiguration();
        HashMap<String, String> startActivityArgs = new HashMap<>();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if(config.getAppName().equalsIgnoreCase("7Now")){
                DriverManager.getAndroidDriver().activateApp("com.seven.eleven.phoenix.uat");
            }
            else{
                DriverManager.getAndroidDriver().activateApp("com.sei.android");
            }

        }else {
            if(config.getAppName().equalsIgnoreCase("7Now")){
                startActivityArgs.put("bundleId", "com.sevennowuat.PhoenixiOS");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                List<WebElement> locationPopup= iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]"));
                if(!locationPopup.isEmpty()){
                    locationPopup.get(0).click();
                }
            }
            else{
                startActivityArgs.put("bundleId", "com.sei.enterprise.sherman");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                List<WebElement> locationPopup= iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]"));
                if(!locationPopup.isEmpty()){
                    locationPopup.get(0).click();
                }
            }
        }
    }

    public void isTextDisplayed(String text){
        waitForSeconds(3);
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            WebElement elm=androidDriver.findElement(By.xpath("//*[contains(@text, \"" + text + "\")]"));
            Assert.assertTrue(elm.isDisplayed());
        }else {
            List<WebElement> elm=iosDriver.findElements(By.xpath("//*[contains(@label, \"" + text + "\")]"));
            Assert.assertTrue(!elm.isEmpty());
        }
    }

    public boolean isTextDisplayedOnScreen(String text){
        waitForSeconds(3);
        config = Configuration.getInstance().loadConfiguration();
        List<WebElement> elm;
        if(config.getPlatform().equalsIgnoreCase("android")) {
            elm = androidDriver.findElements(By.xpath("//*[contains(translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")]"));
        }else {
            elm = iosDriver.findElements(By.xpath("//*[contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")][@visible='true']"));
        }
        return !elm.isEmpty();
    }

    public boolean isContentOrTextDisplayedOnScreen(String text){
        waitForSeconds(3);
        config = Configuration.getInstance().loadConfiguration();
        List<WebElement> elm;
        if(config.getPlatform().equalsIgnoreCase("android")) {
            elm = androidDriver.findElements(By.xpath("//*[contains(translate(@content-desc, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\") or contains(translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")]"));
        }else {
            elm = iosDriver.findElements(By.xpath("//*[contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")][@visible='true']"));
        }
        return !elm.isEmpty();
    }

    public boolean isContentDisplayedOnScreen(String text){
        config = Configuration.getInstance().loadConfiguration();
        List<WebElement> elm;
        if(config.getPlatform().equalsIgnoreCase("android")) {
            elm = androidDriver.findElements(By.xpath("//*[contains(translate(@content-desc, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")]"));
        }else {
            elm = iosDriver.findElements(By.xpath("//*[contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")][@visible='true']"));
        }
        return !elm.isEmpty();
    }

    public boolean isTextDisplayedOnThePLPView(String text){
        waitForSeconds(3);
        config = Configuration.getInstance().loadConfiguration();
        List<WebElement> elm;
        if(config.getPlatform().equalsIgnoreCase("android")) {
            elm = androidDriver.findElements(By.xpath("//android.widget.EditText//following-sibling::android.view.View//*[contains(translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")]"));
        }else {
            elm = iosDriver.findElements(By.xpath("//XCUIElementTypeScrollView//*[contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), \"" + text.toLowerCase() + "\")][@visible='true']"));
        }
        return !elm.isEmpty();
    }

    public String PhoneNumberFormatter(String phoneNumber) {
        String areaCode = phoneNumber.substring(0, 3);
        String centralOfficeCode = phoneNumber.substring(3, 6);
        String lineNumber = phoneNumber.substring(6, 10);
        String formatted = "(" + areaCode + ") " + centralOfficeCode + "-" + lineNumber;

        return formatted;
    }

    public  String maskEmail(String email) {
        String[] parts = email.split("@");
        String localPart = parts[0];
        String domain = parts[1];

        if (localPart.length() >= 3) {
            char firstChar = localPart.charAt(0);
            char lastChar = localPart.charAt(localPart.length() - 1);
            return firstChar + "***" + lastChar + "@" + domain;
        } else {
            // Handle short usernames gracefully
            return "***@" + domain;
        }
    }

    public void HoldAndSwipeDown(WebElement element) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            Actions actions = new Actions(androidDriver);
            // Perform the swipe gesture
            actions.clickAndHold(element)
                    .moveByOffset(0, 500) // move down by 300 pixels
                    .release()
                    .perform();
        }else{
            Rectangle rect = element.getRect();
            int anchorX = rect.getWidth()/2;
            int elementHeight = rect.getHeight();
            int elementStartY = rect.getY() + 50;
            int elementEndY = rect.getY() + elementHeight - 50;

            swipeAtPositionIOS(anchorX,elementStartY,anchorX,elementEndY);

        }
    }

    public void scrollUp() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            try {
                List<WebElement> scollables=androidDriver.findElements(AppiumBy.androidUIAutomator(
                        "new UiScrollable(new UiSelector().scrollable(true))"));
                if(!scollables.isEmpty()) {
                    androidDriver.findElement(AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true)).scrollBackward()"));
                }else{
                    System.out.println("Page is not scrollable");
                }
            }catch (NoSuchElementException e){
                System.out.println("Scroll Failed");
            }
        }else{
            Map<String, Object> params = new HashMap<>();
            params.put("direction", "up");
            iosDriver.executeScript("mobile: scroll", params);

        }
    }
    public List<WebElement> getIWebElementWithExactText(String text) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String elm=String.format("//android.widget.TextView[@text='%s']",text);
            //System.out.println(elm);
            return androidDriver.findElements(By.xpath(elm));
        }else {
            String elm=String.format("//*[@label='%s']",text);
            return iosDriver.findElements(By.xpath(elm));
        }
    }

    public void softAssertElementIfNotDisplayed(WebElement element, String errorMessage) {
        SoftAssert softAssert = new SoftAssert();
        try {
            softAssert.assertFalse(element.isDisplayed(), errorMessage);
            Reporter.writeLog("No such delivery elements found on checkout screen for pickup as expected ");
        } catch (Exception e) {
            Reporter.writeLog(e.getMessage());
        }
    }

    public void swipeHorizontallyIOS(WebElement section,String direction) {
        Rectangle rect = section.getRect();
        int y = rect.y + rect.height / 2;

        int startX, endX;
        double swipeDistancePercentage = 0.3;

        if (direction.equalsIgnoreCase("left")) {
            startX = rect.x + (int) (rect.width * 0.6);
            endX = startX - (int) (rect.width * swipeDistancePercentage);
        } else {
            startX = rect.x + (int) (rect.width * 0.4);
            endX = startX + (int) (rect.width * swipeDistancePercentage);
        }

        System.out.println("Swipe from (" + startX + ", " + y + ") to (" + endX + ", " + y + ")");

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        iosDriver.perform(Collections.singletonList(swipe));
    }

    public void swipeHorizontallyAndroid(WebElement section,String direction) {
        Rectangle rect = section.getRect();

        int y = rect.y + rect.height / 2;
        int startX, endX;

        if (direction.equalsIgnoreCase("left")) {
            startX = rect.x + (int) (rect.width * 0.8);
            endX = rect.x + (int) (rect.width * 0.2);
        } else {
            startX = rect.x + (int) (rect.width * 0.2);
            endX = rect.x + (int) (rect.width * 0.8);
        }

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(swipe));
    }
    public void bsSwipeIOS(WebElement ele, double startXPercent, double endYPercent){
        Rectangle rect = ele.getRect();
        int y = rect.y + rect.height / 2;
        int startX = rect.x + (int)(rect.width * startXPercent);
        int endX = rect.x + (int)(rect.width * endYPercent); // 45% swipe

        Map<String, Object> params = new HashMap<>();
        params.put("fromX", startX);
        params.put("fromY", y);
        params.put("toX", endX);
        params.put("toY", y);
        params.put("duration", 0.4);

        iosDriver.executeScript("mobile: dragFromToForDuration", params);

    }

    public void bsSwipeAndroid(WebElement ele, String direction, double startXPercent, Double startYPercent){
        Rectangle rect = ele.getRect();

        int y = rect.y + rect.height / 2;
        int startX, endX;

        if (direction.equalsIgnoreCase("left")) {
            startX = rect.x + (int) (rect.width * startXPercent);
            endX = rect.x + (int) (rect.width * startYPercent);
        } else {
            startX = rect.x + (int) (rect.width * startYPercent);
            endX = rect.x + (int) (rect.width * startXPercent);
        }

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);
        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, y));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Collections.singletonList(swipe));
    }

    public static boolean isElementPresent(int waitTime, WebElement ele) {
        config = Configuration.getInstance().loadConfiguration();
        WebDriver driver = config.getPlatform().equalsIgnoreCase("android")
                ? DriverManager.getAndroidDriver()
                : DriverManager.getIOSdDriver();

        int retries = 2;
        while (retries > 0) {
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waitTime));
                wait.until(ExpectedConditions.visibilityOf(ele));
                return true;
            } catch (TimeoutException e) {
                return false; // element not visible within timeout
            } catch (StaleElementReferenceException e) {
                retries--;  // retry on stale element
                Reporter.writeLog("StaleElementReferenceException caught, retrying... Attempts left: " + retries);
            } catch (Exception e) {
                Reporter.writeLog("Unexpected error in isElementPresent: " + e.getMessage());
                return false;
            }
        }
        return false;
    }

    public List<WebElement> getWebElementsContaining(String partialText) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String elm = String.format("//*[contains(@text,'%s')]", partialText);
            return androidDriver.findElements(By.xpath(elm));
        } else {
            String elm = String.format("//*[contains(@label,'%s')]", partialText);
            return iosDriver.findElements(By.xpath(elm));
        }
    }

    public boolean isElementVisibleInElement(WebElement container, WebElement target) {
        Rectangle containerRect = container.getRect();
        Rectangle targetRect = target.getRect();

        int containerLeft = containerRect.getX();
        int containerRight = containerLeft + containerRect.getWidth();

        int targetLeft = targetRect.getX();
        int targetRight = targetLeft + targetRect.getWidth();

        return (targetLeft >= containerLeft && targetRight <= containerRight);
    }

    public void swipeInsideElement(WebElement element) {
        config = Configuration.getInstance().loadConfiguration();

        int startX = element.getLocation().getX() + (int) (element.getSize().getWidth() * 0.8);
        int endX = element.getLocation().getX() + (int) (element.getSize().getWidth() * 0.2);
        int y = element.getLocation().getY() + (element.getSize().getHeight() / 2);

        if (config.getPlatform().equalsIgnoreCase("android")) {
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence swipe = new Sequence(finger, 1);
            swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, y));
            swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            swipe.addAction(finger.createPointerMove(Duration.ofMillis(300), PointerInput.Origin.viewport(), endX, y));
            swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            androidDriver.perform(Collections.singletonList(swipe));
        } else {
            // iOS-specific swipe using mobile: dragFromToForDuration
            Map<String, Object> params = new HashMap<>();
            params.put("fromX", startX);
            params.put("fromY", y);
            params.put("toX", endX);
            params.put("toY", y);
            params.put("duration", 0.5); // seconds
            iosDriver.executeScript("mobile: dragFromToForDuration", params);
        }
    }

    public static boolean isElementVisible(int waitTime,By androidLocator, By iosLocator) {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (androidLocator == null) {
                return false;
            }
            try {
                WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(), Duration.ofSeconds(waitTime));
                wait.until(ExpectedConditions.visibilityOfElementLocated(androidLocator));
                return true;
            } catch (TimeoutException e) {
                return false;
            }
        } else {
            if (iosLocator == null) {
                return false;
            }
            try {
                WebDriverWait wait = new WebDriverWait(DriverManager.getIOSdDriver(), Duration.ofSeconds(waitTime));
                wait.until(ExpectedConditions.visibilityOfElementLocated(iosLocator));
                return true;
            } catch (TimeoutException e) {
                return false;
            }
        }
    }
    public boolean isIOS() {
        return config.getPlatform().equalsIgnoreCase("ios");
    }

    public void scrollDownBit() {
        int screenHeight = androidDriver.manage().window().getSize().height;
        int screenWidth = androidDriver.manage().window().getSize().width;

        int startX = screenWidth / 2;
        int startY = (int) (screenHeight * 0.6);
        int endY = (int) (screenHeight * 0.4);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(500), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(Arrays.asList(swipe));
    }

    public void scrollUpBit() {
        int screenHeight = androidDriver.manage().window().getSize().height;
        int screenWidth = androidDriver.manage().window().getSize().width;

        int startX = screenWidth / 2;
        int startY = (int) (screenHeight * 0.48);
        int endY   = (int) (screenHeight * 0.52);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX,
                startY
        ));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(500),
                PointerInput.Origin.viewport(),
                startX,
                endY
        ));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        androidDriver.perform(List.of(swipe));
    }

    /**
     * Finds and optionally clicks on an element using image-based recognition.
     * @param imagePath Relative path to the image file (e.g. "src/main/resources/imgElements/littleFar.png")
     * @return WebElement found using image recognition
     */
    public WebElement findElementByImage(String imagePath) {
        try {
            byte[] fileContent = Files.readAllBytes(Paths.get(imagePath));
            String base64Image = Base64.getEncoder().encodeToString(fileContent);

            By imageLocator = AppiumBy.image(base64Image);

            WebDriver driver = config.getPlatform().equalsIgnoreCase("android")
                    ? DriverManager.getAndroidDriver()
                    : DriverManager.getIOSdDriver();

            // Explicit wait for the image to be visible (retry for 10 seconds)
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.presenceOfElementLocated(imageLocator));

        } catch (IOException e) {
            System.err.println("Error reading image file: " + e.getMessage());
            throw new RuntimeException("Image file issue", e);
        } catch (TimeoutException | NoSuchElementException e) {
            System.err.println("Element not found using image: " + imagePath);
            throw new RuntimeException("Image-based element not found", e);
        }
    }

    /**
     * This Method best works for scroll to text for iOS irrespective of screen size.
     * given fixed amount of scroll (not dependent on screen height and width
     */

    public void scrollToVisibleText(String visibleText) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            scrollToText(visibleText);
        }else {
            // Define a predicate to find the element by visible text
            By predicate = By.xpath("//XCUIElementTypeStaticText[@name=\"" + visibleText + "\"]");

            try {
                // Max scroll attempts to avoid infinite loops
                int maxScrolls = 20;
                int scrollCount = 0;

                while (scrollCount < maxScrolls) {
                    try {
                        WebElement element = iosDriver.findElement(predicate);
                        if (element.isDisplayed()) {
                            return;
                        }
                    } catch (Exception e) {
                        Reporter.writeLog("scrolling more.........");
                    }

                    // Perform a precise small scroll (drag)
                    HashMap<String, Object> params = new HashMap<>();
                    params.put("duration", 0.3); // 300ms drag
                    params.put("fromX", 200);
                    params.put("fromY", 450); // Start lower
                    params.put("toX", 200);
                    params.put("toY", 300);       // End higher = scroll down

                    iosDriver.executeScript("mobile: dragFromToForDuration", params);

                    scrollCount++;
                }
            } catch (Exception e) {
                throw new RuntimeException("Element with text '" + visibleText + "' not found after scrolling.");
            }
        }
    }

    public void userScrollToVisibleText(String visibleText) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")){
            scrollToText(visibleText);
        }else {
            // Define a predicate to find the element by visible text
            By predicate = By.xpath("//*[@name=\"" + visibleText + "\"][@visible='true']");

            try {
                // Max scroll attempts to avoid infinite loops
                int maxScrolls = 20;
                int scrollCount = 0;

                while (scrollCount < maxScrolls) {
                    try {
                        WebElement element = iosDriver.findElement(predicate);
                        if (element.isDisplayed()) {
                            return;
                        }
                    } catch (Exception e) {
                        Reporter.writeLog("scrolling more.........");
                    }

                    // Perform a precise small scroll (drag)
                    HashMap<String, Object> params = new HashMap<>();
                    params.put("duration", 0.3); // 300ms drag
                    params.put("fromX", 200);
                    params.put("fromY", 450); // Start lower
                    params.put("toX", 200);
                    params.put("toY", 300);       // End higher = scroll down

                    iosDriver.executeScript("mobile: dragFromToForDuration", params);

                    scrollCount++;
                }
            } catch (Exception e) {
                throw new RuntimeException("Element with text '" + visibleText + "' not found after scrolling.");
            }
        }
    }

    public void tapOnProductCategory(String visibleText) throws InterruptedException {
        scrollToVisibleText(visibleText);
        try {
            waitForSeconds(3);
            WebElement category;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                category = androidDriver.findElement(By.xpath("//android.widget.TextView[@text= \"" + visibleText + "\"]"));
            } else {
                category = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"" + visibleText + "\"]"));
            }
            clickElement(category);
            Reporter.writeLog("Clicked on "+ visibleText +" Product category");

        } catch (Exception e) {
            Reporter.writeLog("Unable to find and click on "+ visibleText +" Product category");
            throw new RuntimeException(e);
        }

    }

    public void scrollToTextTillTextVisible(String text) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            Dimension screenSize = androidDriver.manage().window().getSize();
            int anchorX = screenSize.getWidth() / 2;
            int startY = (int) (screenSize.getHeight() / 1.3);
            int endY = screenSize.getHeight() / 2;

            try {
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + text + "']"));

                if (!elements.isEmpty()) {
                    System.out.println("Element found without scrolling.");
                }
                else {
                    for (int j = 0; j <= 80; j++) {
                        elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + text + "']"));
                        if (!elements.isEmpty()) {
                            System.out.println("Element found after " + j + " scroll attempt(s).");
                            break;
                        }
                        swipeAtPosition(anchorX, startY, anchorX, endY);
                        waitForSeconds(1);
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found.");
            }
            //Footer Compensation
            List<WebElement> footer_711 = androidDriver.findElements(By.xpath("(//android.widget.FrameLayout[@content-desc=\"Order\"]//parent::android.view.ViewGroup)[1]"));
            List<WebElement> footer = androidDriver.findElements(By.xpath("(//android.widget.TextView[@text=\"Home\"]//parent::android.view.View//parent::android.view.View)[1]"));

            if (config.getAppName().equalsIgnoreCase("7Now")) {
                if (!footer.isEmpty()) {
                    Rectangle rect = footer.get(0).getRect();
                    int scrollStartY = rect.getY() - 50;
                    int scrollEndY =  scrollStartY - rect.getHeight();

                    swipeAtPosition(anchorX, scrollStartY, anchorX, scrollEndY);
                    Reporter.writeLog("Footer Displayed, scrolling more to compensate footer height");
                }
            } else {
                if (!footer_711.isEmpty()) {
                    Rectangle rect = footer_711.get(0).getRect();
                    int scrollStartY_711 = rect.getY() - 50;
                    int scrollEndY_711 = scrollStartY_711 - rect.getHeight();

                    swipeAtPosition(anchorX, scrollStartY_711, anchorX, scrollEndY_711);
                    Reporter.writeLog("Footer Displayed, scrolling more to compensate footer height");
                }
            }
        }
        else { // iOS
            boolean found = false;
            int maxScrollAttempts = 40;
            int scrollCount = 0;

            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenHeight = screenSize.getHeight();
            int anchorX = screenSize.getWidth() / 2;
            int scrollStartY = (int) (screenHeight / 1.3);
            int scrollEndY = screenHeight / 2;

            List<WebElement> elements = iosDriver.findElements(By.xpath("//*[@name='"+text+"']"));


            if (!elements.isEmpty()) {
                try {
                    WebElement element = elements.get(0);
                    int elementY = element.getLocation().getY();
                    if (elementY >= 0 && elementY <= screenHeight-90) {
                        found = true;
                    }
                } catch (StaleElementReferenceException e) {
                    System.out.println("Stale element on first check. Will scroll.");
                }
            }

            if (!found) {
                while (!found && scrollCount < maxScrollAttempts) {
                    Reporter.writeLog("Scrolling...");
                    swipeAtPositionIOS(anchorX, scrollStartY, anchorX, scrollEndY);
                    waitForSeconds(2);
                    try {
                        elements = iosDriver.findElements(By.xpath("//*[@name='" + text + "']"));
                        if (!elements.isEmpty()) {
                            WebElement element = elements.get(0);
                            int elementY = element.getLocation().getY();
                            if (elementY >= 0 && elementY <= screenHeight-90) {
                                found = true;

                                break;
                            }
                        }
                    } catch (StaleElementReferenceException e) {
                        System.out.println("Stale element after scroll. Retrying...");
                    }

                    scrollCount++;
                }
                waitForSeconds(2);
                if (found) {
                    System.out.println("Element found after " + scrollCount + " scroll attempt(s).");
                } else {
                    System.out.println("Element not found within " + maxScrollAttempts + " attempts.");
                }

            }
            // Footer compensation scroll - had to comment
//            List<WebElement> footerElements = iosDriver.findElements(By.xpath("//XCUIElementTypeTabBar[@name=\"Tab Bar\"]"));
//            if (!footerElements.isEmpty()) {
//                Rectangle rect = footerElements.get(0).getRect();
//                int footerHeight = rect.getHeight();
//                int footerStartY = rect.getY() - 50;
//                int footerEndY = footerStartY - footerHeight;
//
//                swipeAtPositionIOS(anchorX, footerStartY, anchorX, footerEndY);
//                waitForSeconds(1);
//                Reporter.writeLog("iOS: Compensating for footer height: " + footerHeight);
//
//                // Final check after footer scroll
//                elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='" + text + "']"));
//                if (!elements.isEmpty()) {
//                    System.out.println("Element became visible after footer compensation scroll.");
//                }
//            }
        }
    }

    public void deleteAppData(){
        if(config.getPlatform().equalsIgnoreCase("android")) {
            androidDriver.removeApp(CurrentBundleID);
        }
    }

    public String getElementValue(String attribute) {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            WebElement value = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='" + attribute + "']//following-sibling::XCUIElementTypeStaticText[1]"));
            return value.getText();
        } else {
            WebElement value = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + attribute + "']//following-sibling::android.widget.TextView[1]"));
            return value.getText();
        }
    }


    public void killAppSpeedWay() {
        try {
            config = Configuration.getInstance().loadConfiguration();
            HashMap<String, String> startActivityArgs = new HashMap<>();
            RunningAPP = config.getAppName();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                AndroidDriver driver = DriverManager.getAndroidDriver();
                String appPackage = "com.speedway.mobile";

                try {
                    boolean terminated = driver.terminateApp(appPackage);
                    if (!terminated) {
                        System.out.println("terminateApp did not terminate the app, trying adb force-stop...");
                        // Fallback: Force stop the app using adb shell command
                        Map<String, Object> args = new HashMap<>();
                        args.put("command", "am");
                        args.put("args", Arrays.asList("force-stop", appPackage));
                        driver.executeScript("mobile: shell", args);
                    } else {
                        System.out.println("App terminated successfully with terminateApp.");
                    }
                } catch (Exception e) {
                    System.out.println("Exception while terminating app: " + e.getMessage());
                    // As a last resort fallback
                    Map<String, Object> args = new HashMap<>();
                    args.put("command", "am");
                    args.put("args", Arrays.asList("force-stop", appPackage));
                    driver.executeScript("mobile: shell", args);
                }
            } else {
                startActivityArgs.put("bundleId", "com.sei.enterprise.speedway");
                DriverManager.getIOSdDriver().executeScript("mobile:terminateApp", startActivityArgs);
                startActivityArgs.clear();
            }
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to Terminate or kill the app" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void relaunchAppSpeedWay() {
        try {

            config = Configuration.getInstance().loadConfiguration();
            HashMap<String, String> startActivityArgs = new HashMap<>();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                DriverManager.getAndroidDriver().activateApp("com.speedway.mobile");
                PageManager.getInstance().getHomePage().selectOrderTab();

            } else {
                startActivityArgs.put("bundleId", "com.sei.enterprise.speedway");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                PageManager.getInstance().getHomePage().selectOrderTab();

            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to Launch the app" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void relaunchSpeedWayApp() {
        try {

            config = Configuration.getInstance().loadConfiguration();
            HashMap<String, String> startActivityArgs = new HashMap<>();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                DriverManager.getAndroidDriver().activateApp("com.speedway.mobile");
                waitForSeconds(5);

            } else {
                startActivityArgs.put("bundleId", "com.sei.enterprise.speedway");
                DriverManager.getIOSdDriver().executeScript("mobile:launchApp", startActivityArgs);
                waitForSeconds(5);

            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to Launch the app" + e.getMessage());
            throw new RuntimeException(e);
        }

    }


    public void RevokeLocationPermissionIOS() {
        if(config.getPlatform().equalsIgnoreCase("ios")) {
            JavascriptExecutor js = (JavascriptExecutor) iosDriver;
            js.executeScript("browserstack_executor: {\"action\": \"updateAppSettings\", \"arguments\": { \"Permission Settings\": { \"Location\": { \"ALLOW LOCATION ACCESS\": \"Ask Next Time Or When I Share\" } } }}");
        }
    }
    public boolean scrollDownToElement(WebElement element) {
        int count =1;
        boolean status = false;
        do {
            scrollDown();
            Reporter.writeLog("Scrolling count: " + count);
            status = isElementPresent(5, element);
            count++;
        } while (!status && count <= 10);
        return status;
    }

    public boolean scrollToIOSPredicate(String predicate, int maxScrollAttempts) {
        config = Configuration.getInstance().loadConfiguration();
        if (!config.getPlatform().equalsIgnoreCase("ios")) {
            return false;
        }

        for (int attempt = 1; attempt <= maxScrollAttempts; attempt++) {
            try {
                List<WebElement> matches = iosDriver.findElements(AppiumBy.iOSNsPredicateString(predicate));
                for (WebElement match : matches) {
                    try {
                        if (match != null && match.isDisplayed()) {
                            return true;
                        }
                    } catch (Exception ignored) {
                    }
                }

                Map<String, Object> params = new HashMap<>();
                params.put("direction", "down");
                params.put("predicateString", predicate);
                iosDriver.executeScript("mobile:scroll", params);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            } catch (Exception e) {
                Reporter.writeLog("scrollToIOSPredicate failed: " + e.getMessage());
            }
        }

        return false;
    }

    public boolean scrollToIOSPredicateInElement(WebElement container, String predicate, int maxScrollAttempts) {
        config = Configuration.getInstance().loadConfiguration();
        if (!config.getPlatform().equalsIgnoreCase("ios")) {
            return false;
        }

        String containerId = null;
        if (container != null) {
            try {
                containerId = ((RemoteWebElement) container).getId();
            } catch (Exception ignored) {
            }
        }

        for (int attempt = 1; attempt <= maxScrollAttempts; attempt++) {
            try {
                List<WebElement> matches = iosDriver.findElements(AppiumBy.iOSNsPredicateString(predicate));
                for (WebElement match : matches) {
                    try {
                        if (match != null && match.isDisplayed()) {
                            return true;
                        }
                    } catch (Exception ignored) {
                    }
                }

                Map<String, Object> params = new HashMap<>();
                params.put("direction", "down");
                params.put("predicateString", predicate);
                if (containerId != null) {
                    params.put("element", containerId);
                }
                iosDriver.executeScript("mobile:scroll", params);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return false;
                }
            } catch (Exception e) {
                Reporter.writeLog("scrollToIOSPredicateInElement failed: " + e.getMessage());
            }
        }

        return false;
    }

    public void scrollToTextForRestaurant(String text) throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            boolean found = false;
            Dimension screenSize = androidDriver.manage().window().getSize();
            int anchorX = screenSize.getWidth() / 2;
            int startY = (int) (screenSize.getHeight() * 0.55);
            int endY = (int) (screenSize.getHeight() * 0.45);
            try {
                androidDriver.manage().timeouts().implicitlyWait(0, TimeUnit.SECONDS);
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text=\"" + text + "\"]"));
                if (!elements.isEmpty()) {
                    WebElement element = elements.get(0);
                    try {
                        if (element.isDisplayed()) {
                            found = true;
                            System.out.println("Element found without scrolling.");
                        }
                    } catch (StaleElementReferenceException e) {
                        System.out.println("Stale element on first check. Will scroll.");
                    }
                }
                if (!found) {
                    for (int j = 0; j <= 90; j++) {
                        elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text=\"" + text + "\"]"));
                        if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                            System.out.println("Element found after " + j + " scroll attempt(s).");
                            break;
                        }
                        swipeAtPosition(anchorX, startY, anchorX, endY);
                        waitForSeconds(1);
                    }
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found.");
            }
            finally {
                // restore global implicit wait
                androidDriver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
            }
        }
        else { // iOS
            boolean found = false;
            int maxScrollAttempts = 90;
            int scrollCount = 0;

            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenHeight = screenSize.getHeight();
            int anchorX = screenSize.getWidth() / 2;
            int scrollStartY = (int) (screenHeight * 0.55);
            int scrollEndY = (int) (screenHeight * 0.45);

//            List<WebElement> elements = iosDriver.findElements(By.xpath("//*[@label='"+text+"']"));
            List<WebElement> elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + text + "')]"));

            if (!elements.isEmpty()) {
                try {
                    WebElement element = elements.get(0);
                    int elementY = element.getLocation().getY();
                    if (elementY >= 0 && elementY <= screenHeight && element.isDisplayed()) {
                        found = true;
                    }
                } catch (StaleElementReferenceException e) {
                    System.out.println("Stale element on first check. Will scroll.");
                }
            }

            if (!found) {
                while (!found && scrollCount < maxScrollAttempts) {
                    Reporter.writeLog("Scrolling...");
                    slowSwipeAtPositionIOS(anchorX, scrollStartY, anchorX, scrollEndY);
                    Thread.sleep(800);
                    try {
//                        elements = iosDriver.findElements(By.xpath("//*[@label=\"" + text + "\"]"));
                        elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + text + "')]"));

                        if (!elements.isEmpty()) {
                            WebElement element = elements.get(0);
                            int elementY = element.getLocation().getY();
                            if (elementY >= 0 && elementY <= screenHeight  && element.isDisplayed()) {
                                found = true;

                                break;
                            }
                        }
                    } catch (StaleElementReferenceException e) {
                        System.out.println("Stale element after scroll. Retrying...");
                    }

                    scrollCount++;
                }
                //waitForSeconds(2);
                Thread.sleep(300);
                if (found) {
                    System.out.println("Element found after " + scrollCount+1 + " scroll attempt(s).");
                } else {
                    System.out.println("Element not found within " + maxScrollAttempts + " attempts.");
                }

            }
        }
    }

    public String getValue(String attribute) {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            String iosXpath = "(//XCUIElementTypeStaticText[@label='" + attribute + "'] | //XCUIElementTypeStaticText[@name='" + attribute + "'])//following-sibling::XCUIElementTypeStaticText[1]";

            WebElement value = iosDriver.findElement(By.xpath(iosXpath));

            String label = value.getAttribute("label");
            String name  = value.getAttribute("name");

            if (label != null && !label.trim().isEmpty()) {
                return label.trim();
            } else if (name != null && !name.trim().isEmpty()) {
                return name.trim();
            } else {
                return value.getText().trim();
            }
        } else {
            String androidXpath = "//android.widget.TextView[@text='" + attribute + "']/following-sibling::android.widget.TextView[1]";
            WebElement value = androidDriver.findElement(By.xpath(androidXpath));
            return value.getText().trim();
        }
    }

    public void userClicksOn(String name) {
        try {
            WebElement element;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                element = androidDriver.findElement(By.xpath("//*[contains(@text,'" + name + "') or contains(@content-desc,'" + name + "')]"));
            }
            else{
                element = iosDriver.findElement(By.xpath("//*[contains(@label,'" + name + "')][@visible='true']"));
            }
            element.click();
            Reporter.writeLog("Clicked on element: " + name);
        } catch (Exception e) {
            throw new RuntimeException("Click element failed." + e.getMessage());
        }
    }

    public void iosScrollDownBit() {
        HashMap<String, Object> params = new HashMap<>();
        params.put("direction", "up");
        params.put("velocity", 400);
        iosDriver.executeScript("mobile: swipe", params);
    }

    public void iosScrollUpBit() {
        HashMap<String, Object> params = new HashMap<>();
        params.put("direction", "down");
        params.put("velocity", 500);
        iosDriver.executeScript("mobile: swipe", params);
    }

    public void unavailableItemName() {
        try {
            scrollToText("Out Of Stock");

            if (getWebElement("Out Of Stock").isDisplayed()) {
                WebElement element;
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    element = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text=\"Out Of Stock\"])[1]//following-sibling::android.widget.TextView[1]"));
                } else {
                    element = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name=\"Out Of Stock\"])[1]//following-sibling::XCUIElementTypeStaticText[1]"));
                }

                RunTimeData.setData("OutofStockItem", element.getText());
                Reporter.writeLog("Found OOS item : " + element.getText());
            } else {
                Reporter.writeLog("OOS items not displayed / available");
            }
        } catch (Exception e) {
            Reporter.writeLog(e.getMessage());
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Home\"]")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc=\"Home\"]")
    private WebElement hometab711;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains (@content-desc,'Account')]")
    private List<WebElement> profileicon_711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'utility-user-obscure') or contains(@name,'account_menu_button') or contains(@name,'account')]")
    private WebElement userProfile_711forIOS;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Home']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home']")
    private WebElement homeTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='account']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Account Menu']")
    private WebElement userProfile_711;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pickup') or contains(@text,'Delivery')]//following-sibling::android.widget.Button[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='home-navi-user']")
    private WebElement userProfile;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Methods']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Payment Methods Menu Item']")
    private WebElement paymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Back' or @label='Back']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backButton;

    public void navigateToUserProfile() {
        try {
            Reporter.writeLog("Navigating to user profile...");

            // Check if the app name is "7Eleven" for custom navigation flow
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("App detected: 7Eleven");
                waitForElementToAppear(5,hometab711);
                //clickElement(hometab711);
                hometab711.click();
                Reporter.writeLog("Clicked on Home tab (7-Eleven)");

                // Handle platform-specific UI navigation
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    Reporter.writeLog("Platform detected: Android");
                    if (!profileicon_711.isEmpty()) {
                        try {
                            waitForElementToAppear(10, profileicon_711.get(0), androidDriver);
                            clickElement(profileicon_711.get(0));
                            Reporter.writeLog("Clicked on profile Tab (7-Eleven)");
                        } catch (NoSuchElementException | ElementClickInterceptedException e) {
                            Reporter.writeLog("Failed to find or click on profile element: " + e.getMessage());
                            e.printStackTrace();
                        }
                    } else {
                        try {
                            String imagePath = "src/main/resources/imgElements/user_profile.png";
                            WebElement element = findElementByImage(imagePath);
                            // interact with the element
                            element.click();
                            Reporter.writeLog("Successfully found and clicked the element by image: " + imagePath);
                        } catch (RuntimeException e) {
                            Reporter.writeLog("Failed to find/click image-based element: " + e.getMessage());
                            e.printStackTrace(); // Optional: helpful in debugging
                        }
                        Reporter.writeLog("Clicked on user profile (Android - 7-Eleven)");
                    }
                } else {
                    Reporter.writeLog("Platform detected: iOS");
                    waitForElementToAppear(5, userProfile_711forIOS);
                    //clickElement(userProfile_711forIOS);
                    userProfile_711forIOS.click();
                    Reporter.writeLog("Clicked on user profile (iOS - 7-Eleven)");
                }

            }
            else if(config.getAppName().equalsIgnoreCase("7Now"))
            {
                Reporter.writeLog("App detected: 7Now");

                clickElement(homeTab);
                Reporter.writeLog("Clicked on Home tab (7Now)");
                waitForElementToAppear(5, userProfile);
                clickElement(userProfile);
                Reporter.writeLog("Clicked on user profile (7Now)");
            }
            else {
                Reporter.writeLog("App detected: Speedway");

                clickElement(homeTab);
                Reporter.writeLog("Clicked on Home tab (SpeedWay)");
                waitForElementToAppear(10,userProfile_711);
                clickElement(userProfile_711);
                Reporter.writeLog("Clicked on user profile (SpeedWay)");
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while navigating to user profile: " + e.getMessage());
            throw new AssertionError("Failed to navigate to user profile screen", e);
        }
    }

    public void clickOnPaymentMethod() {
        try {
            waitForElementToAppear(10,paymentMethod);
            Reporter.writeLog("Attempting to click on Payment Method.");
            clickElement(paymentMethod);
            waitForSeconds(3);
            Reporter.writeLog("Clicked on Payment Method successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Payment Method: " + e.getMessage());
            throw new RuntimeException("Failed to click on Payment Method", e);
        }
    }

    public void tapBackButton() {
        try {
            waitForSeconds(5);
//            waitForElementToAppear(10, backButton);
            clickElement(backButton);
        } catch (Exception e) {
            throw new RuntimeException("Failed to tap the back button", e);
        }
    }

    public void userClickOnExactName(String name) {
        try {
            WebElement element;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                element = androidDriver.findElement(By.xpath("//*[@text='" + name + "' or @content-desc='" + name + "']"));
            }
            else{
                element = iosDriver.findElement(By.xpath("//*[@label='" + name + "']"));
            }
            element.click();
            Reporter.writeLog("Clicked on element: " + name);
        } catch (Exception e) {
            throw new RuntimeException("Click element failed." + e.getMessage());
        }
    }

    public boolean scrollUpToElement(WebElement element) {
        int count =1;
        boolean status = false;
        do {
            scrollUpBit();
            Reporter.writeLog("Scrolling count: " + count);
            status = isElementPresent(5, element);
            count++;
        } while (!status && count <= 10);
        return status;
    }

    /**
     * Returns the element's displayed value.
     * Tries to read the DOM attribute "value" first and falls back to visible text when the value attribute is empty.
     * @param element the element to read
     * @return the element value/text, or null if it cannot be retrieved
     */
    public String getValue(WebElement element) {
        try {
            String value = element.getDomAttribute("value");
            if (value != null && !value.trim().isEmpty()) {
                return value;
            }
            return element.getText();
        } catch (Exception e) {
            Reporter.writeLog("Failed to get value for locator: " + element + ". Error: " + e.getMessage());
            return null;
        }
    }

    public void scrollToWebElementAndroid(String contentDesc) {

        try {
            androidDriver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().scrollable(true))"
                                    + ".scrollIntoView(new UiSelector()"
                                    + ".description(\"" + contentDesc + "\"));"
                    )
            );
        } catch (Exception e) {
            throw new RuntimeException("Unable to scroll to element: " + contentDesc, e);
        }
    }


}
