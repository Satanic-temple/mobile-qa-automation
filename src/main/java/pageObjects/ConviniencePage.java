package pageObjects;


import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.cucumber.java.Scenario;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import stepDefinitions.android.HookManager;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import java.time.Duration;
import java.util.*;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class ConviniencePage extends CommonActions {
    private JSONObject testData;
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    static Scenario scenario;
    ProductDetailsPage pdp;

    ConviniencePage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }


    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View/android.view.View[2]/android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Fresh Food']")
    private List<WebElement> addToCartelm;

    @iOSXCUITFindBy(accessibility = "button_back")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Convenience logo\"]//following-sibling::android.widget.Button[1]")
    private List<WebElement> closeButtonElm;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,\"What are you craving?\")]//parent::android.widget.EditText//following-sibling::android.view.View)[3]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeScrollView)[3]//XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeScrollView[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]")
    private WebElement firstSection7Now;

    @iOSXCUITFindBy(iOSNsPredicate = "name BEGINSWITH 'list_products_'")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[1]/android.view.View[3]")
    private WebElement firstSection7Eleven;

    @iOSXCUITFindBy(accessibility = "list_categories")
    @AndroidFindBy(id= "list_categories")
    private WebElement categorylistHorizontalElm;

    //@AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Search 7-Eleven\"]//parent::android.widget.EditText[1]//following-sibling::android.view.View[2]//child::android.view.View[2])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Search')]//parent::android.widget.EditText[1]//following-sibling::android.view.View[3]//child::android.view.View[2])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeScrollView)[3]//XCUIElementTypeOther[1]/XCUIElementTypeOther[1]")
    private WebElement firstSection7NowConvinience;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@value='View Cart']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']/parent::android.view.View//child::android.view.View//child::android.widget.TextView")
    private WebElement viewcartBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@value='View Cart']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']/parent::android.view.View//child::android.view.View//child::android.widget.TextView")
    private List<WebElement> viewcartBtn2;


    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Maximum tip is $30\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Maximum tip is $30.00\"]")
    private WebElement maxTipIsThirty;

    @iOSXCUITFindBy(accessibility = "view_searchBarContainer")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'What are you craving')]")
    private WebElement clickOnSearch;

    @iOSXCUITFindBy(accessibility = "list_categories")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='All']//parent::android.view.View//parent::android.view.View")
    private WebElement categorylistHorizontalElmForAgeRestrictedItem;

    @iOSXCUITFindBy(accessibility = "list_categories")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='All']//parent::android.view.View//parent::android.view.View)[1]")
    private WebElement categorylistHorizontalElm7ElevenTabForAgeRestrictedItem;

    @AndroidFindBy(xpath = "//(android.widget.TextView/following-sibling::android.view.View/android.view.View[2])[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton/following-sibling::XCUIElementTypeScrollView/XCUIElementTypeOther)[3]")
    private List<WebElement> ageRestrictedItemsList;

    public void clickOnSubcategoryCategory(String subcategory) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int maxRetries = 10;
            int retryCount = 0;
            while (getWebElements(subcategory).isEmpty()&& retryCount < maxRetries) {
                if(!getWebElements("Search 7-Eleven").isEmpty()){
                    swipeHorizontallyAndroid(categorylistHorizontalElm, "left");
                    retryCount++;
                    waitForSeconds(1);
                }else {
                    swipeHorizontallyAndroid(categorylistHorizontalElm,"left");
                    retryCount++;
                    System.out.println("Attempt " + (retryCount + 1) + ": Subcategory not found. Swiping...");
                }
            }
            waitForSeconds(1);
            WebElement subcategoryandroid= androidDriver.findElement(new AppiumBy.ByAccessibilityId(subcategory));

            clickElement(subcategoryandroid);
            waitForSeconds(5);
        } else {
            WebElement element;
            int maxSwipes = 6;
            boolean found = false;
            // Convert subcategory name to accessibility ID format (e.g., "Fresh Food" -> "button_categoryItem_freshfood")
            String accessibilityId = "button_categoryItem_" + subcategory.toLowerCase().replace(" ", "").replace("&", "").replace("-", "").replace("/", "");
            for (int i = 0; i < maxSwipes; i++) {
                try {
                    element = iosDriver.findElement(AppiumBy.accessibilityId(accessibilityId));
                    Point location = element.getLocation();
                    int elementX = location.getX();
                    Dimension screenSize = iosDriver.manage().window().getSize();
                    int screenWidth = screenSize.getWidth();
                    System.out.println("Element X: " + elementX + ", Screen width: " + screenWidth);
                    if (elementX >= 0 && elementX <= screenWidth) {
                        element.click();
                        found = true;
                        break;
                    }
                } catch (NoSuchElementException | ElementClickInterceptedException e) {
                    // Optional logging
                }
                // Always perform swipe if not found/clicked yet
                WebElement scrollSection = iosDriver.findElement(AppiumBy.accessibilityId("list_categories"));
                swipeHorizontallyIOS(scrollSection,"left");
            }
            if (!found) {
                throw new RuntimeException("Subcategory '" + subcategory + "' not found on screen.");
            }
        }
    }

    public void clickOnTextElement(String text) {
        waitForSeconds(3);
        if(config.getPlatform().equalsIgnoreCase("android")) {
            try {
                String elm = String.format("//android.widget.TextView[contains(@text, '%s')]", text);
                WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(), Duration.ofSeconds(70));
                WebElement element =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath((elm))));
                element.click();
            }catch (Exception ex){
                Reporter.writeLog("Element is displayed"+ex.getMessage());
            }
        }else {
            try{
                String elm1=String.format("//*[contains(@name,'%s')]",text);

                if(!iosDriver.findElements(By.xpath(elm1)).isEmpty()){
                    WebDriverWait wait = new WebDriverWait(DriverManager.getIOSdDriver(), Duration.ofSeconds(70));
                    WebElement clickElm =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath((elm1))));
                    iosDriver.findElements(By.xpath(elm1)).get(0).click();
                }else {
                    String elm=String.format("//*[contains(@label,'%s')]",text);
                    WebDriverWait wait = new WebDriverWait(DriverManager.getIOSdDriver(), Duration.ofSeconds(70));
                    WebElement clickElm =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath((elm))));
                    iosDriver.findElement(By.xpath(elm)).click();
                }
            }catch (Exception ex){
                Reporter.writeLog("Element is displayed"+ex.getMessage());
            }
        }
        waitForSeconds(10);
    }



    public void validateText(String text) throws InterruptedException {
        waitForSeconds(5);
        waitForElementToAppear(20,getWebElement(text));
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollToText(text);
            boolean b=getWebElement(text).getText().equalsIgnoreCase(text);
            Assert.assertTrue(b);
            waitForSeconds(4);
        } else {
            scrollToWebElementiOS(text);
            waitForSeconds(2);
            boolean b=getWebElement(text).getText().equalsIgnoreCase(text);
            Assert.assertTrue(b);
            waitForSeconds(4);
//            System.out.println(getWhatsYourEmailHeader.getText());
//            Assert.assertEquals(getWhatsYourEmailHeader.getText(),text,"'What’s your email?'Text is matching on email screen");
        }
    }

    public void validatePartialText(String partialText) {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            //  String elm=String.format("//android.widget.TextView[contains(@text, '%s']",text);
            String elm = String.format("//android.widget.TextView[contains(@text, '%s')]", partialText);

            //System.out.println(elm);
            boolean b=androidDriver.findElement(By.xpath(elm)).isDisplayed();
            Assert.assertTrue(b);
        }

        else {
            String elm1=String.format("//*[contains(@name,'%s')]",partialText);

            if(!iosDriver.findElements(By.xpath(elm1)).isEmpty()){
                boolean b= iosDriver.findElements(By.xpath(elm1)).get(0).isDisplayed();
                Assert.assertTrue(b);

            }else {
                String elm=String.format("//*[contains(@label,'%s')]",partialText);
                boolean b=iosDriver.findElement(By.xpath(elm)).isDisplayed();
                Assert.assertTrue(b);
            }
        }

    }

    public void validateTextIsDisplayedOrNot(String text) {

        try {
            List<WebElement> elements = getWebElementForNegativeScenario(text);
            if (!elements.isEmpty()) {
                boolean b = elements.get(0).isDisplayed();
                // Assert that the element is not displayed if element is displayed then it will fail
                Assert.assertFalse(b);
            }
        } catch (Exception e) {
            Reporter.writeLog("Element is not displayed: " + e.getMessage());
        }

    }
    public void addProducts_SwipeAndroid(int count) throws InterruptedException {
        //  WebElement elm = androidDriver.findElement(By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[3]/android.view.View[2]/android.view.View[2]"));
        int productsAdded = 0;
        int maxSwipes = 15; // Limit max swipes to avoid infinite scrolling
        int swipeCount = 0;
        WebElement firstSection;
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            scenario=HookManager.getScenario();
            // if(scenario.getName().contains("convenience experience")){
            if(!getWebElements("Browse").isEmpty()){
                firstSection= firstSection7Now;
            }else {
                firstSection = firstSection7NowConvinience;
            }
        } else {
            firstSection = firstSection7Eleven;
        }
        while (productsAdded < count && swipeCount < maxSwipes && getWebElements("Cart capacity reached!").isEmpty()) {
            try {
                // WebElement firstSection= androidDriver.findElement(By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[3]/android.view.View[1]//following-sibling::android.view.View[1]"));
                List<WebElement> plusButtons = firstSection.findElements(By.xpath("//android.widget.Button"));
                for (int i = 0; i < plusButtons.size() && productsAdded < count; i++) {
                    List<WebElement> plusButtons1 = firstSection.findElements(By.xpath("//android.widget.Button"));
                    try {// Dynamically locate element to prevent stale reference
                        //plusButton = new WebDriverWait(androidDriver, Duration.ofSeconds(5)).until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//android.widget.Button)[" + (i + 3) + "]"))));
                        //plusButton.click();
                        waitForSeconds(1);
                        clickElement(plusButtons1.get(i));
                        waitForSeconds(1);
                        if (!addToCartelm.isEmpty()) {
                            clickElement(addToCartelm.get(0));
                            swipeAtPosition(1000, 1428, 400, 1400);
                        }
                        System.out.println("Added product " + (productsAdded + 1));
                        productsAdded++;
                        waitForSeconds(1); // Wait for UI update
                    } catch (StaleElementReferenceException e) {
                        System.out.println("StaleElementException occurred, retrying...");
                    }
                }
                // If not enough products are added, swipe and retry
                if (productsAdded < count) {
                    waitForSeconds(2);
                    bsSwipeAndroid(firstSection,"left",0.7,0.3);
                    //swipeAction(firstSection, "left");
                    //swipeAtPosition(990, 1532, 100, 1532);
                    waitForSeconds(1);
                    swipeCount++;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Total products added: " + productsAdded + "/" + count);

    }

    public void addProducts_SwipeiOS(int count) {
        WebElement firstSection;
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            scenario = HookManager.getScenario();
            if (!getWebElements("Browse").isEmpty()) {
                firstSection = firstSection7NowConvinience;
            } else {
                firstSection =firstSection7Now ;
            }
        }else {
            firstSection = firstSection7Eleven;
        }
        for(int i=1; i<=count;i++) {

            List<WebElement> plusButtons = firstSection.findElements(By.xpath("(//XCUIElementTypeButton[@name='stepperExpandingPlusButton'])["+i+"]"));
            clickElement(plusButtons.get(0));
            waitForSeconds(2);
            bsSwipeIOS(firstSection, 0.3, 0.6);
            //swipeHorizontallyIOS(firstSection,"left");
            // swipeActionWithParam(firstSection, "left", 200, 0.6F);
            waitForSeconds(4);
            System.out.println("Added product " + i);
        }
    }


    public void addProducts_PDP(int count) throws InterruptedException {
        WebElement firstSection;
        int productsAdded = 0;
        int maxSwipes = 10; // Limit max swipes to avoid infinite scrolling
        int swipeCount = 0;

        if (config.getAppName().equalsIgnoreCase("7Now")) {
            scenario=HookManager.getScenario();
            if(!getWebElements("Browse").isEmpty()){
                firstSection=firstSection7NowConvinience;
            }else {
                firstSection = firstSection7Now;
            }
        } else {
            firstSection = firstSection7Eleven;
        }
        while (productsAdded < count && swipeCount < maxSwipes) {
            try {
                // WebElement firstSection= androidDriver.findElement(By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[3]/android.view.View[1]//following-sibling::android.view.View[1]"));
                List<WebElement> productImages = firstSection.findElements(By.xpath("//android.widget.Button//following-sibling::android.widget.TextView"));
                for (int i = 0; i < productImages.size() && productsAdded < count; i++) {
                    List<WebElement> productImages1 = firstSection.findElements(By.xpath("//android.widget.Button//following-sibling::android.widget.TextView"));
                    try {
                        waitForSeconds(2);
                        clickElement(productImages1.get(i));
                        waitForSeconds(1);
                        System.out.println("Added product " + (productsAdded + 1));
                        productsAdded++;
                        waitForSeconds(1); // Wait for UI update
                    } catch (StaleElementReferenceException e) {
                        System.out.println("StaleElementException occurred, retrying...");
                    }
                }
                // If not enough products are added, swipe and retry
                if (productsAdded < count) {
                    waitForSeconds(2);
                    swipeAction(firstSection, "left");
                    //swipeAtPosition(990, 1532, 100, 1532);
                    waitForSeconds(1);
                    swipeCount++;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Total products added: " + productsAdded + "/" + count);
    }


    public void addProducts_PDPAndroid(int count) throws InterruptedException {
        WebElement firstSection;
        int productsAdded = 0;
        int maxSwipes = 10; // Limit max swipes to avoid infinite scrolling
        int swipeCount = 0;

        if (config.getAppName().equalsIgnoreCase("7Now")) {
            scenario=HookManager.getScenario();
            if(!getWebElements("Browse").isEmpty()){
                firstSection=firstSection7Now;
            }else {
                firstSection = firstSection7NowConvinience;
            }
        } else {
            firstSection = firstSection7Eleven;
        }
        while (productsAdded < count && swipeCount < maxSwipes) {
            try {
                // WebElement firstSection= androidDriver.findElement(By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[3]/android.view.View[1]//following-sibling::android.view.View[1]"));
                List<WebElement> productImages = firstSection.findElements(By.xpath("//android.widget.Button//following-sibling::android.widget.TextView"));
                for (int i = 0; i < productImages.size() && productsAdded < count; i++) {
                    List<WebElement> productImages1 = firstSection.findElements(By.xpath("//android.widget.Button//following-sibling::android.widget.TextView"));
                    try {
                        waitForSeconds(2);
                        clickElement(productImages1.get(i));
                        waitForSeconds(3);
                        pdp=new ProductDetailsPage();
                        pdp.addProductsPDP();
                        waitForSeconds(1);
                        System.out.println("Added product " + (productsAdded + 1));
                        productsAdded++;
                        waitForSeconds(1); // Wait for UI update
                    } catch (StaleElementReferenceException e) {
                        System.out.println("StaleElementException occurred, retrying...");
                    }
                }
                // If not enough products are added, swipe and retry
                if (productsAdded < count) {
                    waitForSeconds(2);
                    swipeAction(firstSection, "left");
                    //swipeAtPosition(990, 1532, 100, 1532);
                    waitForSeconds(1);
                    swipeCount++;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Total products added: " + productsAdded + "/" + count);
    }
    public void addProducts_PDPiOS(int count) {
        WebElement firstSection;
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            scenario = HookManager.getScenario();
            if (!getWebElements("Browse").isEmpty()) {
                firstSection = firstSection7NowConvinience;
            } else {
                firstSection =firstSection7Now ;
            }
        }else {
            firstSection = firstSection7Eleven;
        }
        for(int i=1; i<=count;i++) {

            List<WebElement> images =firstSection.findElements(By.xpath("(//XCUIElementTypeButton[@name='stepperExpandingPlusButton']/preceding-sibling::XCUIElementTypeImage[1])"));
            clickElement(images.get(0));
            waitForSeconds(1);
            pdp=new ProductDetailsPage();
            pdp.addProductsPDP();
            waitForSeconds(1);
            //swipeHorizontallyIOS(firstSection, "left");
            bsSwipeIOS(firstSection, 0.7, 0.3);
            waitForSeconds(1);
            System.out.println("Added product " + i);
        }
    }

    public void addProducts_PDPAndroidWithScroll(int count, String text) throws InterruptedException {
        scrollToText(text);
        elementToCenter(text);
        int productsAdded = 0;
        int maxSwipes = 10; // Limit max swipes to avoid infinite scrolling
        int swipeCount = 0;

        WebElement CarouselSection=androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+text+"']//parent::android.view.View//following-sibling::android.view.View[1]"));

        while (productsAdded < count && swipeCount < maxSwipes) {
            try {
                // WebElement firstSection= androidDriver.findElement(By.xpath("//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[3]/android.view.View[1]//following-sibling::android.view.View[1]"));
                List<WebElement> productImages = CarouselSection.findElements(By.xpath("//android.widget.Button//following-sibling::android.widget.TextView"));
                for (int i = 0; i < productImages.size() && productsAdded < count; i++) {
                    List<WebElement> productImages1 = CarouselSection.findElements(By.xpath("//android.widget.Button//following-sibling::android.widget.TextView"));
                    try {
                        waitForSeconds(2);
                        clickElement(productImages1.get(i));
                        waitForSeconds(1);
                        pdp=new ProductDetailsPage();
                        pdp.addProductsPDP();
                        waitForSeconds(1);
                        System.out.println("Added product " + (productsAdded + 1));
                        productsAdded++;
                        waitForSeconds(1); // Wait for UI update
                    } catch (StaleElementReferenceException e) {
                        System.out.println("StaleElementException occurred, retrying...");
                    }
                }
                // If not enough products are added, swipe and retry
                if (productsAdded < count) {
                    waitForSeconds(2);
                    swipeAction(CarouselSection, "left");
                    //swipeAtPosition(990, 1532, 100, 1532);
                    waitForSeconds(1);
                    swipeCount++;
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Total products added: " + productsAdded + "/" + count);
    }

    public void addProducts_PDPiOSWithScroll(int count, String subategoryName) throws InterruptedException {
        scrollToText(subategoryName);
        for(int i=1; i<=count;i++) {
            WebElement scrollableSection= iosDriver.findElement(By.xpath("((//XCUIElementTypeButton[@name='"+subategoryName+"']//following-sibling::XCUIElementTypeScrollView)[1]//child::XCUIElementTypeOther//child::XCUIElementTypeOther)[1]"));
            List<WebElement> productImages =scrollableSection.findElements(By.xpath("(//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"]/preceding-sibling::XCUIElementTypeImage[1])"));
            clickElement(productImages.get(0));
            waitForSeconds(7);
            pdp=new ProductDetailsPage();
            pdp.addProductsPDP();
            waitForSeconds(1);
            swipeAction(scrollableSection, "left");
            waitForSeconds(1);
            System.out.println("Added product " + i);
        }
    }
    public void validateAndAddProducts() throws InterruptedException {
        WebElement firstSection;
        int maxAttempt=5;
        int swipeCount=0;
        String noOfItems = viewcartBtn.getText();
        int noOfItem = Integer.parseInt(noOfItems);
        if(!(noOfItem ==17)){   //To get cart capacity reached popup after adding 16 unique products
//            int num =16-noOfItem;
            while(!viewcartBtn2.isEmpty() && !viewcartBtn.getText().equalsIgnoreCase("17") && swipeCount<maxAttempt){
                noOfItems = viewcartBtn.getText();
                noOfItem = Integer.parseInt(noOfItems);
                System.out.println("No of items in Cart: "+noOfItem);
                int num =16-noOfItem;
                System.out.println("Items yet to be added: "+num);

                if(config.getPlatform().equalsIgnoreCase("android")){
                    if (config.getAppName().equalsIgnoreCase("7Now")) {
                        scenario=HookManager.getScenario();
                        // if(scenario.getName().contains("convenience experience")){
                        if(!getWebElements("Browse").isEmpty()){
                            firstSection=firstSection7Now;
                        }else {
                            firstSection = firstSection7NowConvinience;
                        }
                    } else {
                        firstSection = firstSection7Eleven;
                    }
                    swipeAction(firstSection, "left");
                    addProducts_SwipeAndroid(num+1);
                    swipeCount++;
                }else{
                    if (config.getAppName().equalsIgnoreCase("7Now")) {
                        firstSection = firstSection7Now;
                    } else {
                        firstSection = firstSection7Eleven;
                    }
                    swipeAction(firstSection, "left");
                    addProducts_SwipeiOS(num+1);
                    swipeCount++;
                }

            }

        }
    }
    public void clickOnBackButton(){
        if(!closeButtonElm.isEmpty()) {
            closeButtonElm.get(0).click();
        }
    }

    public void swipeUntilVisibleText(String subcategory) {
        int maxSwipes = 6;
        boolean found = false;
        // Convert subcategory name to accessibility ID format
        String accessibilityId = "button_categoryItem_" + subcategory.toLowerCase().replace(" ", "").replace("&", "").replace("-", "").replace("/", "");
        for (int i = 0; i < maxSwipes; i++) {
            try {
                WebElement element = iosDriver.findElement(AppiumBy.accessibilityId(accessibilityId));
                Point location = element.getLocation();
                int elementX = location.getX();
                Dimension screenSize = iosDriver.manage().window().getSize();
                int screenWidth = screenSize.getWidth();
                System.out.println("Element X: " + elementX + ", Screen width: " + screenWidth);
                if (elementX >= 0 && elementX <= screenWidth) {
                    element.click();
                    found = true;
                    break;
                }
            } catch (NoSuchElementException | ElementClickInterceptedException e) {
                // Optional logging
            }
            // Always perform swipe if not found/clicked yet
            Map<String, Object> scrollParams = new HashMap<>();
            scrollParams.put("direction", "right");
            scrollParams.put("predicateString", "name == '" + accessibilityId + "'");
            iosDriver.executeScript("mobile: scroll", scrollParams);
        }
        if (!found) {
            throw new RuntimeException("Subcategory '" + subcategory + "' not found on screen.");
        }
    }

    public void verifiescartIconIsNotDisplayed(String carts) {

        try {
            List<WebElement> elements = getWebElementForNegativeScenario(carts);
            if (!elements.isEmpty()) {
                boolean b = elements.get(0).isDisplayed();
                // Assert that the element is not displayed if element is displayed then it will fail
                Assert.assertFalse(b);
                Reporter.writeLog("Carts Icon is not displayed as it is a non unified address");
            }
        } catch (Exception e) {
            Reporter.writeLog("Element is not displayed: " + e.getMessage());
        }

    }
    //
    public void verifyTextMaxTipIsThirty() {
        SoftAssert softAssert = new SoftAssert();
        try {
            boolean displayed = false;
            try {
                displayed = maxTipIsThirty.isDisplayed();
                Reporter.writeLog("UI element 'maxTipIsThirty' isDisplayed() returned: " + displayed);
            } catch (NoSuchElementException e) {
                Reporter.writeLog("ERROR: UI element 'maxTipIsThirty' not found — " + e.getMessage());
            }
            softAssert.assertTrue(displayed, "Expected element 'maxTipIsThirty' to be visible");
        } catch (Exception e) {
            Reporter.writeLog("UNEXPECTED ERROR in verifyTextMaxTipIsThirty: " + e.toString());
            // Optionally fail fast if truly unexpected
            throw new RuntimeException("Unexpected error in verifyTextMaxTipIsThirty", e);
        } finally {
            // This will report any soft assertion failures at the end
            softAssert.assertAll();
            Reporter.writeLog("Completed verification of 'maxTipIsThirty'");
        }
    }

    public void clickSearch() {
        try {
            clickOnSearch.click();
            Reporter.writeLog("Clicked on search successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on search: " + e.getMessage());
        }
    }

    public void clickOnSubcategoryCategoryForAgeRestrictedItem(String subcategory) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int maxRetries = 10;
            int retryCount = 0;
            while (getWebElements(subcategory).isEmpty()&& retryCount < maxRetries) {
                if(!getWebElements("Search 7-Eleven").isEmpty()){
                    swipeHorizontallyAndroid(categorylistHorizontalElm7ElevenTabForAgeRestrictedItem, "left");
                    retryCount++;
                    waitForSeconds(2);
                }else {
                    swipeHorizontallyAndroid(categorylistHorizontalElmForAgeRestrictedItem,"left");
//                    swipeAction(categorylistHorizontalElm, "left");
//                    retryCount++;
//                    waitForSeconds(2);
//                    Rectangle rect = categorylistHorizontalElm.getRect();
//                    int centerX = rect.getX() + rect.getWidth() / 2;
//                    int centerY = rect.getY() + rect.getHeight() / 2;
//                    modifySwipeGesture(centerX,centerY,"left");
//                    retryCount++;
//                    System.out.println("Attempt " + (retryCount + 1) + ": Subcategory not found. Swiping...");
                }
            }
            waitForSeconds(2);

            WebElement agerestrictedSubcategory = androidDriver.findElement(
                    By.xpath("//android.widget.TextView[contains(@text,\""+subcategory+"\")]"));


            //  WebElement agerestrictedSubcategory = androidDriver.findElement(AppiumBy.accessibilityId(subcategory));

            clickElement(agerestrictedSubcategory);
            waitForSeconds(10);

        } else {
//            WebElement scrollable = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"All\"]//parent::XCUIElementTypeOther[1]"));
//          //  swipeAction(scrollable,"left");
//            while (iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name='"+subcategory+" selected']")).isEmpty()) {
//               // List<WebElement> sucategories = categorylistHorizontalElm.findElements(By.xpath("//*"));
//                Map<String, Object> params1 = new HashMap<String, Object>();
//                params1.put("direction", "left");
//                params1.put("percent", 0.3);
//                params1.put("predicateString", "name=='" + subcategory + "'");
//                params1.put("element", ((RemoteWebElement) scrollable).getId());
//                iosDriver.executeScript("mobile:scroll", params1);
//            }
//            clickElement(getWebElement(subcategory));
//            waitForSeconds(4);

            int maxSwipes = 6;
            boolean found = false;
            // Convert subcategory name to accessibility ID format
            String accessibilityId = "button_categoryItem_" + subcategory.toLowerCase().replace(" ", "").replace("&", "").replace("-", "").replace("/", "");
            for (int i = 0; i < maxSwipes; i++) {
                try {
                    WebElement element = iosDriver.findElement(AppiumBy.accessibilityId(accessibilityId));
                    Point location = element.getLocation();
                    int elementX = location.getX();
                    Dimension screenSize = iosDriver.manage().window().getSize();
                    int screenWidth = screenSize.getWidth();
                    System.out.println("Element X: " + elementX + ", Screen width: " + screenWidth);
                    if (elementX >= 0 && elementX <= screenWidth) {
                        element.click();
                        found = true;
                        break;
                    }
                } catch (NoSuchElementException | ElementClickInterceptedException e) {
                    // Optional logging
                }
                // Always perform swipe if not found/clicked yet
                WebElement scrollSection = iosDriver.findElement(AppiumBy.accessibilityId("list_categories"));
                swipeHorizontallyIOS(scrollSection,"left");
            }
            if (!found) {
                throw new RuntimeException("Subcategory '" + subcategory + "' not found on screen.");
            }
        }
    }

    public void userAbleToSeeTheListOfAgeRestrictedItemsUnderTheMenu() {
        try {
            if (!ageRestrictedItemsList.isEmpty()) {
                Reporter.writeLog("Age-restricted items list is displayed under the menu, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Age-restricted items list is unexpectedly not visible under the menu.");
                Assert.fail("Age-restricted items list should be visible under the menu.");
            }

        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }

    }
}