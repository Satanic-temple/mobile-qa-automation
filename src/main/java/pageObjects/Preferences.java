package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import stepDefinitions.android.CommonStepDef;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class Preferences extends CommonActions {
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    public Preferences() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Preferences']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Preferences']")
    private WebElement preferences;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle' and @label='Preferences']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'toolbar_title') and @text='Preferences']")
    private WebElement preferencesTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Notifications']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Notifications']")
    private WebElement notifications;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle' and @label='Notifications']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'toolbar_title') and @text='Notifications']")
    private WebElement notificationsTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SMS Toggle']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SMS']/following-sibling::android.view.View[1]")
    private WebElement smsToggle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SMS Toggle']//preceding-sibling::XCUIElementTypeStaticText[@name='Pending']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SMS']/following-sibling::android.widget.TextView[@text='Pending']")
    private WebElement smsTogglePendingStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Security']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Security']")
    private WebElement security;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle' and @label='Security']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'toolbar_title') and @text='Security']")
    private WebElement securityTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Enable Passcode']/following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Passcode']")
    private WebElement enablePasscodeToggle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='toggle-off']")
    private WebElement enablePasscodeToggleOff;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='toggle-on']")
    private WebElement enablePasscodeToggleOn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Change Passcode']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Change Passcode']/following-sibling::android.widget.Button")
    private List<WebElement> changePasscodeButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Email Toggle']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Email']/following-sibling::android.view.View[1]")
    private WebElement emailToggle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Device Settings']//following-sibling::android.view.View")
    private WebElement utilitySettingsIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Message frequency varies and may change. Standard text messaging and data rates may apply. For help, text “HELP”. To stop Messages, text “STOP” to the short code or phone number you received messages from. See Terms and Privacy details for more details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Message frequency varies and may change. Standard text messaging and data rates may apply. For help, text \"HELP\". To stop Messages, text \"STOP\" to the short code or phone number you received messages from. See Terms and Privacy details for more details.']")
    private List<WebElement> smsMessageDescription;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Push Notifications Toggle']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Push Notifications']/following-sibling::android.view.View[1]")
    private WebElement pushNotificationsToggle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='store-locator-pin' or @name='store_locator_button']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Store Locator']")
    private WebElement storeLocatorIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'Search by Location')]/preceding-sibling::XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='search']/parent::android.widget.EditText")
    private WebElement locationSearchBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='SUGGESTIONS']/following-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'store suggestions list with total elements')]//following-sibling::android.view.View[1]")
    private WebElement suggestionListFirstEle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='FILTER BY']//following-sibling::XCUIElementTypeScrollView[2]//child::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Store 1 of')]")
    private WebElement secondResultPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='AnnotationContainer']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Google Maps']")
    private WebElement googleMaps;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Get Directions']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Get Directions']")
    private WebElement getDirections;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Store Hours']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Get Directions']/parent::android.view.View/following-sibling::android.view.View[1]")
    private WebElement storeHours;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Call Store']")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='Call Store Menu Item']")
    private WebElement callStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay For Fuel']")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='Pay for Fuel Menu Item']")
    private WebElement payForFuel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Fuel Prices']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Fuel Prices']")
    private WebElement fuelPrices;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='AMENITIES']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='AMENITIES']")
    private WebElement amenities;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='store-locator-cross']")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Close']")
    private WebElement googleMapCloseButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Hi')]//following-sibling::XCUIElementTypeButton[@name='xmark' or @label='Close']")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[contains(@resource-id,'closeMenu')]//child::android.widget.ImageView[1]")
    private WebElement closeUserProfileForSPW;



    public void clickOnPreferences(){
        try {
            Reporter.writeLog("Attempting to click on Preferences");
            scrollDown();
            clickElement(preferences);
            waitForElementToAppear(10, preferencesTitle);
            Assert.assertTrue(preferencesTitle.isDisplayed(),"User not navigated to Preferences screen");
            Reporter.writeLog("User navigated to the Preferences screen successfully");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Preferences: " + e.getMessage());
            Assert.fail("Unexpected exception occurred while clicking on Preferences");
        }
    }

    public void tapsOnNotificationsSubMenu(){
        Reporter.writeLog("Attempting to click on Notifications");
        clickElement(notifications);
    }

    public void tapsOnSecuritySubMenu(){
        Reporter.writeLog("Attempting to click on Security");
        clickElement(security);
    }

    public void verifyNotificationsHeader(){
        try {
            waitForElementToAppear(30, notificationsTitle);
            Assert.assertTrue(notificationsTitle.isDisplayed());
            Reporter.writeLog("Notifications screen is displayed");
        }
        catch(Exception e) {
            Reporter.writeLog("Failed to navigate to Notifications screen: " + e.getMessage());
            throw e;
        }
    }

    public void verifySecurityHeader(){
        try {
            waitForElementToAppear(30, securityTitle);
            Assert.assertTrue(securityTitle.isDisplayed());
            Reporter.writeLog("Security screen is displayed");
        }
        catch(Exception e) {
            Reporter.writeLog("Failed to navigate to Security screen: " + e.getMessage());
            throw e;
        }
    }

    public void validateNotificationsScreen(String appName) {
        try {
            CommonStepDef commonStep = new CommonStepDef();
            commonStep.theUserValidatesTextIsPresentOnTheScreen("In-App Notifications");
            commonStep.theUserValidatesTextIsPresentOnTheScreen("Device Settings");
            commonStep.theUserValidatesTextIsPresentOnTheScreen("Allow 24 hours for changes to apply");
            if (appName.equalsIgnoreCase("Speedway")) {
                commonStep.theUserValidatesTextIsPresentOnTheScreen("Receive Speedway email, SMS, and push notification communications including announcements, new releases, special offers, and marketing for Speedway Rewards app and other Speedway products, services, and programs.");
            } else if (appName.equalsIgnoreCase("7Eleven")) {
                commonStep.theUserValidatesTextIsPresentOnTheScreen("Receive 7-Eleven email, SMS, and push notification communications including announcements, new releases, special offers, and marketing for 7-Eleven Rewards app and other 7-Eleven products, services, and programs.");
            } else {
                Reporter.writeLog("Given appName is neither 'Speedway' nor '7Eleven'");
            }
            commonStep.theUserValidatesTextIsPresentOnTheScreen("Push Notifications");
            commonStep.theUserValidatesTextIsPresentOnTheScreen("Email");
            commonStep.theUserValidatesTextIsPresentOnTheScreen("SMS");

            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                commonStep.theUserValidatesTextIsPresentOnTheScreen("BANNER, SOUNDS, BADGES");
                commonStep.theUserValidatesTextIsPresentOnTheScreen("utility-settings");
                commonStep.theUserValidatesTextIsPresentOnTheScreen("PROMOTIONS");
                commonStep.theUserValidatesTextIsPresentOnTheScreen("Push Notifications Toggle");
                commonStep.theUserValidatesTextIsPresentOnTheScreen("Email Toggle");
                commonStep.theUserValidatesTextIsPresentOnTheScreen("SMS Toggle");
                if (appName.equalsIgnoreCase("Speedway")) {
                    commonStep.theUserValidatesTextIsPresentOnTheScreen("Reply to text message to confirm opt-in. Message and data rates may apply.");
                }else if (appName.equalsIgnoreCase("7Eleven")) {
                    Assert.assertTrue(smsMessageDescription.get(0).isDisplayed());
                    Reporter.writeLog("SMS Message description is displayed");
                } else {
                    Reporter.writeLog("Given appName is neither 'Speedway' nor '7Eleven'");
                }

            } else {
                Assert.assertTrue(utilitySettingsIcon.isDisplayed());
                Reporter.writeLog("Utility Settings Icon is displayed");
                commonStep.theUserValidatesTextIsPresentOnTheScreen("Promotions");
                Assert.assertTrue(pushNotificationsToggle.isDisplayed());
                Reporter.writeLog("Push Notifications toggle is displayed");
                Assert.assertTrue(emailToggle.isDisplayed());
                Reporter.writeLog("Email toggle is displayed");
                Assert.assertTrue(smsToggle.isDisplayed());
                Reporter.writeLog("SMS toggle is displayed");
                if (!smsMessageDescription.isEmpty()) {
                    Assert.assertTrue(smsMessageDescription.get(0).isDisplayed());
                    Reporter.writeLog("SMS Message description is displayed");
                } else {
                    commonStep.theUserValidatesTextIsPresentOnTheScreen("Reply to text message to confirm opt-in. Message and data rates may apply.");
                }
            }
        }
        catch(Exception e) {
            Reporter.writeLog("Failed to validate notifications screen: " + e.getMessage());
//            throw e;
        }
    }

    public void verifyWhenUserTapsOnSMSToggleButton(String toggleStatus){
        try {
            String initialStatus;
            switch (toggleStatus) {
                case "ON":
                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        String toggleValueForOn = "true";
                        initialStatus = smsToggle.getText();
                        if (!initialStatus.equalsIgnoreCase(toggleValueForOn)) {
                            clickElement(smsToggle);
                            Reporter.writeLog("SMS toggle set as 'ON' as expected");
                        } else {
                            Reporter.writeLog("SMS toggle already set as 'ON' ");
                        }
                        WaitUtils.waitForSeconds(2);
                        if (smsToggle.getText().equalsIgnoreCase("true")) {
                            Reporter.writeLog("Final SMS toggle status is 'ON' as expected");
                        } else {
                            Assert.fail("SMS toggle not set as 'ON'");
                        }
                    } else { // For Android
                        clickElement(smsToggle);
                        Reporter.writeLog("SMS toggle set as 'ON' as expected");
                    }
                    waitForElementToAppear(20, smsTogglePendingStatus);
                    Assert.assertTrue(smsTogglePendingStatus.isDisplayed(), "'Pending' status is not displayed");
                    Reporter.writeLog("'Pending' status is displayed for SMS toggle 'ON' setup");
                    break;
                case "OFF":
                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        String toggleValueForOff = "false";
                        initialStatus = smsToggle.getText();
                        if (!initialStatus.equalsIgnoreCase(toggleValueForOff)) {
                            clickElement(smsToggle);
                            Reporter.writeLog("SMS toggle set as 'OFF' as expected");
                        } else {
                            Reporter.writeLog("SMS toggle already set as 'OFF' ");
                        }
                        WaitUtils.waitForSeconds(2);
                        if (smsToggle.getText().equalsIgnoreCase("false")) {
                            Reporter.writeLog("Final SMS toggle status is 'OFF' as expected");
                        } else {
                            Assert.fail("SMS toggle not set as 'OFF'");
                        }
                    } else { // For Android
                        clickElement(smsToggle);
                        Reporter.writeLog("SMS toggle set as 'OFF' as expected");
                    }
                    break;
                default:
                    Reporter.writeLog("Given toggle status not matched with the defined list");
                    break;
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'verifyWhenUserTapsOnSMSToggleButton' function: " + e.getMessage());
            throw e;
        }
    }

    public void verifyWhenUserTapsOnEmailToggleButton(String toggleStatus){
        try {
            String initialStatus;
            switch (toggleStatus) {
                case "ON":
                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        String toggleValueForOn = "true";
                        initialStatus = emailToggle.getText();
                        if (!initialStatus.equalsIgnoreCase(toggleValueForOn)) {
                            clickElement(emailToggle);
                            Reporter.writeLog("Email toggle set as 'ON' as expected");
                        } else {
                            Reporter.writeLog("Email toggle already set as 'ON' ");
                        }
                        WaitUtils.waitForSeconds(2);
                        if (emailToggle.getText().equalsIgnoreCase("true")) {
                            Reporter.writeLog("Final Email toggle status is 'ON' as expected");
                        } else {
                            Assert.fail("Email toggle not set as 'ON'");
                        }
                    } else { // For Android
                        clickElement(emailToggle);
                        Reporter.writeLog("Email toggle set as 'ON' as expected");
                        WaitUtils.waitForSeconds(2);
                    }
                    break;
                case "OFF":
                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        String toggleValueForOff = "false";
                        initialStatus = emailToggle.getText();
                        if (!initialStatus.equalsIgnoreCase(toggleValueForOff)) {
                            clickElement(emailToggle);
                            Reporter.writeLog("Email toggle set as 'OFF' as expected");
                        } else {
                            Reporter.writeLog("Email toggle already set as 'OFF' ");
                        }
                        WaitUtils.waitForSeconds(2);
                        if (emailToggle.getText().equalsIgnoreCase("false")) {
                            Reporter.writeLog("Final Email toggle status is 'OFF' as expected");
                        } else {
                            Assert.fail("Email toggle not set as 'OFF'");
                        }
                    } else { // For Android
                        clickElement(emailToggle);
                        Reporter.writeLog("Email toggle set as 'OFF' as expected");
                    }
                    break;
                default:
                    Reporter.writeLog("Given toggle status not matched with the defined list");
                    break;
            }
        }catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'verifyWhenUserTapsOnEmailToggleButton' function: " + e.getMessage());
            throw e;
        }
    }

    public void verifyEnablePasscodeToggleIsTurnedOff() {
        try {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Assert.assertTrue(enablePasscodeToggleOff.isDisplayed(), "Enable Passcode toggle is not 'Turned OFF' by default");
                Reporter.writeLog("Enable Passcode toggle is 'Turned OFF' by default successfully");
            } else {
                Assert.assertTrue(changePasscodeButton.isEmpty(), "Enable Passcode toggle is not 'Turned OFF' by default");
                Reporter.writeLog("Enable Passcode toggle is 'Turned OFF' by default successfully");
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'verifyEnablePasscodeToggleIsTurnedOff' function: " + e.getMessage());
            throw e;
        }
    }

    public void enterNewPasscode(String passcode) {
        try {
            WebElement element;
            String elm;
            WebDriverWait wait;

            int[] digits = new int[passcode.length()];
            for (int i = 0; i < passcode.length(); i++) {
                digits[i] = passcode.charAt(i) - '0'; // Convert char to int
            }

            Reporter.writeLog("Attempting to enter your new passcode: " + passcode);

            for (int digit : digits) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    elm = String.format("//XCUIElementTypeStaticText[@name='Enter your new passcode']//following-sibling::XCUIElementTypeButton[@name='%s']", digit);
                    wait = new WebDriverWait(iosDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                } else {
                    elm = String.format("//android.widget.TextView[@text='Enter your new passcode']/parent::android.view.View//following-sibling::android.view.View/child::android.widget.TextView[@text='%s']", digit);
                    wait = new WebDriverWait(androidDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                }
                clickElement(element);
                Reporter.writeLog("Selected passcode digit: " + digit);
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'enterNewPasscode' function: " + e.getMessage());
            throw e;
        }
    }

    public void confirmNewPasscode(String passcode) {
        try {
            WebElement element;
            String elm;
            WebDriverWait wait;

            int[] digits = new int[passcode.length()];
            for (int i = 0; i < passcode.length(); i++) {
                digits[i] = passcode.charAt(i) - '0'; // Convert char to int
            }

            Reporter.writeLog("Attempting to enter confirm your new passcode: " + passcode);

            for (int digit : digits) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                    if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                        elm = String.format("//XCUIElementTypeStaticText[@name='Confirm Passcode']//following-sibling::XCUIElementTypeButton[@name='%s']", digit);
//                    } else {
//                        elm = String.format("//XCUIElementTypeStaticText[@name='Confirm your new passcode']//following-sibling::XCUIElementTypeButton[@name='%s']", digit);
//                    }
                    wait = new WebDriverWait(iosDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                } else {
                    elm = String.format("//android.widget.TextView[@text='Confirm your new passcode']/parent::android.view.View//following-sibling::android.view.View/child::android.widget.TextView[@text='%s']", digit);
                    wait = new WebDriverWait(androidDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                }
                clickElement(element);
                Reporter.writeLog("Selected passcode digit: " + digit);
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'confirmNewPasscode' function: " + e.getMessage());
            throw e;
        }
    }

    public void enterPasscode(String passcode) {
        try {
            WebElement element;
            String elm;
            WebDriverWait wait;

            int[] digits = new int[passcode.length()];
            for (int i = 0; i < passcode.length(); i++) {
                digits[i] = passcode.charAt(i) - '0'; // Convert char to int
            }

            Reporter.writeLog("Attempting to enter your passcode: " + passcode);

            for (int digit : digits) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    elm = String.format("//XCUIElementTypeStaticText[@name='Enter your passcode']//following-sibling::XCUIElementTypeButton[@name='%s']", digit);
                    wait = new WebDriverWait(iosDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                } else {
                    elm = String.format("//android.widget.TextView[@text='Enter your passcode']/parent::android.view.View//following-sibling::android.view.View/child::android.widget.TextView[@text='%s']", digit);
                    wait = new WebDriverWait(androidDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                }
                clickElement(element);
                Reporter.writeLog("Selected passcode digit: " + digit);
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'enterPasscode' function: " + e.getMessage());
            throw e;
        }
    }

    public void enterCurrentPasscode(String passcode) {
        try {
            WebElement element;
            String elm;
            WebDriverWait wait;

            int[] digits = new int[passcode.length()];
            for (int i = 0; i < passcode.length(); i++) {
                digits[i] = passcode.charAt(i) - '0'; // Convert char to int
            }

            Reporter.writeLog("Attempting to enter your current passcode: " + passcode);

            for (int digit : digits) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    elm = String.format("//XCUIElementTypeStaticText[@name='Enter your current passcode']//following-sibling::XCUIElementTypeButton[@name='%s']", digit);
                    wait = new WebDriverWait(iosDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                } else {
                    elm = String.format("//android.widget.TextView[@text='Enter your current passcode']/parent::android.view.View//following-sibling::android.view.View/child::android.widget.TextView[@text='%s']", digit);
                    wait = new WebDriverWait(androidDriver, Duration.ofSeconds(60));
                    element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(elm)));
                }
                clickElement(element);
                Reporter.writeLog("Selected passcode digit: " + digit);
            }
        }
        catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'enterCurrentPasscode' function: " + e.getMessage());
            throw e;
        }
    }

    public void userTapsOnEnablePasscodeToggleButton(String toggleStatus,String passcode){
        try {
            switch (toggleStatus) {
                case "ON":
                    clickElement(enablePasscodeToggle);
                    Reporter.writeLog("Clicked Enable Passcode toggle button to turn it 'ON'");

                    enterNewPasscode(passcode);
                    confirmNewPasscode(passcode);

                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        waitForElementToAppear(20, enablePasscodeToggleOn);
                        Assert.assertTrue(enablePasscodeToggleOn.isDisplayed(), "Enable Passcode toggle is not turned ON");
                        Reporter.writeLog("Enable Passcode toggle is turned 'ON' successfully");
                    } else {
                        Assert.assertTrue(!changePasscodeButton.isEmpty(), "Enable Passcode toggle is not turned ON");
                        Reporter.writeLog("Enable Passcode toggle is turned 'ON' successfully");
                    }
                    break;
                case "OFF":
                    clickElement(enablePasscodeToggle);
                    Reporter.writeLog("Clicked Enable Passcode toggle button to turn it 'OFF'");

                    enterPasscode(passcode);

                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        waitForElementToAppear(20, enablePasscodeToggleOff);
                        Assert.assertTrue(enablePasscodeToggleOff.isDisplayed(), "Enable Passcode toggle is not turned OFF");
                        Reporter.writeLog("Enable Passcode toggle is turned 'OFF' successfully");
                    } else {
                        Assert.assertTrue(changePasscodeButton.isEmpty(), "Enable Passcode toggle is not turned OFF");
                        Reporter.writeLog("Enable Passcode toggle is turned 'OFF' successfully");
                    }
                    break;
                default:
                    Reporter.writeLog("Given toggle status not matched with the defined list");
                    break;
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'userTapsOnEnablePasscodeToggleButton' function: " + e.getMessage());
            throw e;
        }
    }

    public void clickOnBackButton() {
            clickElement(backButton);
            Reporter.writeLog("Clicked back button successfully");
            waitForSeconds(2);
    }

    public void verifyWhenUserTapsOnChangePasscode(String passcode, String newPasscode){
        try {
            if (!changePasscodeButton.isEmpty()) {
                clickElement(changePasscodeButton.get(0));
                Reporter.writeLog("Clicked 'Change Passcode' button successfully");
                enterCurrentPasscode(passcode);
                enterNewPasscode(newPasscode);
                confirmNewPasscode(newPasscode);
            } else {
                Assert.fail("'Change Passcode' button not exists");
            }
        }
        catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'verifyWhenUserTapsOnChangePasscode' function: " + e.getMessage());
            throw e;
        }
    }

    public void verifyStoreLocatorPage(String storeAddress) throws InterruptedException {
        try {
            Actions actions;
            clickElement(storeLocatorIcon);
            Reporter.writeLog("Clicked Store Locator Icon in home page");
            waitForElementToAppear(30, locationSearchBox);
            locationSearchBox.click();
            locationSearchBox.sendKeys(storeAddress);
            Reporter.writeLog("Entered store address '" + storeAddress + "'");

            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                actions = new Actions(iosDriver);
            } else {
                actions = new Actions(androidDriver);
            }

            waitForElementToAppear(60, suggestionListFirstEle);
            clickElement(suggestionListFirstEle);
            actions.sendKeys(Keys.ENTER).perform();
            Reporter.writeLog("Store suggestions list is populated as expected");
            waitForElementToAppear(60, secondResultPage);
            clickElement(secondResultPage);

//         Google map page elements
            waitForElementToAppear(60, googleMaps);
            Assert.assertTrue(googleMaps.isDisplayed());
            Reporter.writeLog("Google Map page has opened successfully");
            Reporter.writeLog("Verifying elements in Google Map page");
            Assert.assertTrue(getDirections.isDisplayed());
            Assert.assertTrue(storeHours.isDisplayed());
            Assert.assertTrue(callStore.isDisplayed());
            Assert.assertTrue(payForFuel.isDisplayed());
            scrollToText("Fuel Prices");
            Assert.assertTrue(fuelPrices.isDisplayed());

            if (config.getPlatform().equalsIgnoreCase("Android")) {
//          swipeVerticallyAndroid(500, 200, 200);
            scrollToText("AMENITIES");
            scrollDown();
            } else {
                swipeVerticallyIOS(500,200,200);
                if (!isElementPresent(10,amenities)) {
                    swipeVerticallyIOS(500,200,200);
                }
            }
            Assert.assertTrue(amenities.isDisplayed());
            Reporter.writeLog("Verified Google Map page successfully");
            scrollUp();
            if (!isElementPresent(20,googleMapCloseButton)) {
                scrollUp();
            }
            clickElement(googleMapCloseButton);
            Reporter.writeLog("Clicked close button in Google Map page");
        }
        catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'verifyStoreLocatorPage' function: " + e.getMessage());
            throw e;
        }
    }

    public void userCloseUserProfileForSpeedway() {
        try {
            Actions actions;
            waitForElementToAppear(30, closeUserProfileForSPW);
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                actions = new Actions(iosDriver);
            } else {
                actions = new Actions(androidDriver);
            }
            actions.moveToElement(closeUserProfileForSPW).click().perform();
            if (isElementPresent(10, closeUserProfileForSPW)) {
                actions.moveToElement(closeUserProfileForSPW).click().perform();
            }
            Reporter.writeLog("Clicked close button in user profile of speedway");
        }
        catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'userCloseUserProfileForSpeedway' function: " + e.getMessage());
            throw e;
        }
    }

    public void enterPasscodeWhenAppKeptInTheBackgroundAndBringingBackAgain(String passcode) {
        try {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Reporter.writeLog("Keeping app in the background for 5 seconds and bringing it back");
                iosDriver.runAppInBackground(Duration.ofSeconds(5));
                enterPasscode(passcode);
            } else {
                Reporter.writeLog("Keeping app in the background for 5 seconds and bringing it back");
                androidDriver.runAppInBackground(Duration.ofSeconds(5));
                enterPasscode(passcode);
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error in 'enterPasscodeWhenAppKeptInTheBackgroundAndBringingBackAgain' function: " + e.getMessage());
            throw e;
        }
    }


}
