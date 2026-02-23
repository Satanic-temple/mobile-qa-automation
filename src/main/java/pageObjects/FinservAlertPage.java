package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import utils.Reporter;
import utils.WaitUtils;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class FinservAlertPage extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    // --------------------- Mobile Alert Locators ---------------------
    // Using By locators instead of PageFactory because mobile alerts are transient (appear only after actions), platform-specific (Android/iOS), and require dynamic waits/retries. PageFactory initializes elements at object creation which may fail for such dynamic elements.

    // iOS (using @label which is the correct attribute)
    private final By DECLINED_HEADING_IOS = By.xpath("//XCUIElementTypeStaticText[@name=\"Payment can't be processed\" or @label=\"Payment can't be processed\"]");
    private final By DECLINED_MESSAGE_IOS = By.xpath("//XCUIElementTypeStaticText[@name=\"Your selected card was declined. Please select another payment method.\" or @label=\"Your selected card was declined. Please select another payment method.\"]");

    private final By INSUFFICIENT_HEADING_IOS = By.xpath("//XCUIElementTypeStaticText[@name=\"Insufficient funds\" or @label=\"Insufficient funds\"]");
    private final By INSUFFICIENT_MESSAGE_IOS = By.xpath("//XCUIElementTypeStaticText[@name=\"Try another payment method.\" or @label=\"Try another payment method.\"]");

    private final By DUPLICATE_PAYMENT_HEADING_IOS = By.xpath("//XCUIElementTypeStaticText[@name='Duplicate payment method' or @label='Duplicate payment method']");
    private final By DUPLICATE_PAYMENT_MESSAGE_IOS = By.xpath("//XCUIElementTypeStaticText[@name='Card you entered already exists in our system' or @label='Card you entered already exists in our system']");

    // Android
    private final By DECLINED_HEADING_ANDROID = By.xpath("//*[@text=\"Payment can't be processed\"]");
    private final By DECLINED_MESSAGE_ANDROID = By.xpath("//*[@text=\"Your selected card was declined. Please select another payment method.\"]");

    private final By INSUFFICIENT_HEADING_ANDROID = By.xpath("//*[@text='Insufficient funds']");
    private final By INSUFFICIENT_MESSAGE_ANDROID = By.xpath("//*[@text='Try another payment method.']");

    private final By DUPLICATE_PAYMENT_HEADING_ANDROID = By.xpath("//*[@text='Duplicate payment method']");
    private final By DUPLICATE_PAYMENT_MESSAGE_ANDROID = By.xpath("//*[@text='This payment method already exists. Please select another payment method.']");

    // Common CTA
    private final By ALERT_GOT_IT_IOS = By.xpath("//XCUIElementTypeButton[@name=\"Got It\" or @label=\"Got It\"]");
    private final By ALERT_GOT_IT_ANDROID = By.xpath("//*[@text=\"Got it\"]");

    // ===================== ALERT KEYS ENUM =====================
    public enum AlertKey {
        DECLINED,
        INSUFFICIENT_FUNDS,
        DUPLICATE_PAYMENT_METHOD
    }

    // ===================== CONSTRUCTOR =====================
    public FinservAlertPage() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            androidDriver = DriverManager.getAndroidDriver();
        } else {
            iosDriver = DriverManager.getIOSdDriver();
        }
    }

    // ===================== GENERIC METHODS =====================

    /** Waits for alert to appear based on key */
    public void waitForAlert(AlertKey alertKey) {
        Reporter.writeLog("Waiting for " + alertKey + " alert to appear");
        waitForSeconds(10); // initial wait for transaction/alert
        WebElement headingElement = waitAndFind(getAlertHeadingLocator(alertKey));
        Reporter.writeLog("Found " + alertKey + " alert successfully: " + getElementText(headingElement));
    }

    /** Verifies heading and message for the alert */
    public void verifyAlert(AlertKey alertKey) {
        Reporter.writeLog("Verifying " + alertKey + " alert");

        WebElement headingElement = waitAndFind(getAlertHeadingLocator(alertKey));
        WebElement messageElement = waitAndFind(getAlertMessageLocator(alertKey));

        String actualHeading = getElementText(headingElement);
        String actualMessage = getElementText(messageElement);

        String expectedHeading = getExpectedHeading(alertKey);
        String expectedMessage = getExpectedMessage(alertKey);

        Assert.assertEquals(actualHeading, expectedHeading, "Alert heading mismatch for " + alertKey);
        Assert.assertEquals(actualMessage, expectedMessage, "Alert message mismatch for " + alertKey);

        Reporter.writeLog("Verified " + alertKey + " alert - Heading: " + actualHeading + ", Message: " + actualMessage);
    }

    /** Dismisses alert using common CTA */
    public void dismissAlert() {
        Reporter.writeLog("Dismissing alert by clicking 'Got it' button");
        By gotItLocator = config.getPlatform().equalsIgnoreCase("Android") ? ALERT_GOT_IT_ANDROID : ALERT_GOT_IT_IOS;
        WebElement gotItButton = waitAndFind(gotItLocator);
        clickElement(gotItButton);
        waitForSeconds(2);
        Reporter.writeLog("Alert dismissed successfully");
    }

    // ===================== HELPER METHODS =====================

    /** Waits and returns WebElement based on platform */
    private WebElement waitAndFind(By locator) {
        WebElement element = findElement(locator);
        waitForElementToAppear(15, element);
        return element;
    }

    /** Finds element using the correct driver */
    private WebElement findElement(By locator) {
        return config.getPlatform().equalsIgnoreCase("Android") ? androidDriver.findElement(locator) : iosDriver.findElement(locator);
    }

    /** Returns the heading locator based on alert key and platform */
    private By getAlertHeadingLocator(AlertKey alertKey) {
        switch (alertKey) {
            case DECLINED:
                return config.getPlatform().equalsIgnoreCase("Android") ? DECLINED_HEADING_ANDROID : DECLINED_HEADING_IOS;
            case INSUFFICIENT_FUNDS:
                return config.getPlatform().equalsIgnoreCase("Android") ? INSUFFICIENT_HEADING_ANDROID : INSUFFICIENT_HEADING_IOS;
            case DUPLICATE_PAYMENT_METHOD:
                return config.getPlatform().equalsIgnoreCase("Android") ? DUPLICATE_PAYMENT_HEADING_ANDROID : DUPLICATE_PAYMENT_HEADING_IOS;
            default:
                throw new IllegalArgumentException("Unknown alert key: " + alertKey);
        }
    }

    /** Returns the message locator based on alert key and platform */
    private By getAlertMessageLocator(AlertKey alertKey) {
        switch (alertKey) {
            case DECLINED:
                return config.getPlatform().equalsIgnoreCase("Android") ? DECLINED_MESSAGE_ANDROID : DECLINED_MESSAGE_IOS;
            case INSUFFICIENT_FUNDS:
                return config.getPlatform().equalsIgnoreCase("Android") ? INSUFFICIENT_MESSAGE_ANDROID : INSUFFICIENT_MESSAGE_IOS;
            case DUPLICATE_PAYMENT_METHOD:
                return config.getPlatform().equalsIgnoreCase("Android") ? DUPLICATE_PAYMENT_MESSAGE_ANDROID : DUPLICATE_PAYMENT_MESSAGE_IOS;
            default:
                throw new IllegalArgumentException("Unknown alert key: " + alertKey);
        }
    }

    /** Returns expected heading text for alert */
    private String getExpectedHeading(AlertKey alertKey) {
        switch (alertKey) {
            case DECLINED: return "Payment can't be processed";
            case INSUFFICIENT_FUNDS: return "Insufficient funds";
            case DUPLICATE_PAYMENT_METHOD: return "Duplicate payment method";
            default: throw new IllegalArgumentException("Unknown alert key: " + alertKey);
        }
    }

    /** Returns expected message text for alert */
    private String getExpectedMessage(AlertKey alertKey) {
        switch (alertKey) {
            case DECLINED: return "Your selected card was declined. Please select another payment method.";
            case INSUFFICIENT_FUNDS: return "Try another payment method.";
            case DUPLICATE_PAYMENT_METHOD: return "Card you entered already exists in our system";
            default: throw new IllegalArgumentException("Unknown alert key: " + alertKey);
        }
    }

    /** Returns element text based on platform */
    private String getElementText(WebElement element) {
        return config.getPlatform().equalsIgnoreCase("Android") ? element.getText() : element.getAttribute("name");
    }
}
