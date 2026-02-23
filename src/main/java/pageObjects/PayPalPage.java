package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.Reporter;

import static utils.WaitUtils.waitForElementToAppear;

public class PayPalPage extends CommonActions {


    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    PayPalPage() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new AppiumFieldDecorator(androidDriver), this);
        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new AppiumFieldDecorator(iosDriver), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeAlert[@name='“7-Eleven_UAT_Ent” Wants to Use “paypal.com” to Sign In']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Wants to Use')]")
    private WebElement paypalLoginAlert;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Wants to Use')]")
    private WebElement continueButtonInPayPalLoginAlert;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Email or mobile')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='email']")
    private WebElement paypalEmailField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Forgot email?']/..//following-sibling::XCUIElementTypeButton[@name='Next']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Forgot email?']//following-sibling::android.widget.Button")
    private WebElement paypalNextButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='PayPal Logo']")
    @AndroidFindBy(xpath = "//android.widget.Image[@content-desc='PayPal Logo']")
    private WebElement paypalLoginTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Try another way']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Try another way']")
    private WebElement button_TryAnotherWay;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Log In Another Way, web dialog']")
    @AndroidFindBy(xpath = "//android.webkit.WebView//*[contains(text(),'Pay with PayPal')]")
    private WebElement bottomSheet_loginAnotherWay;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Use password instead']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Use password instead']")
    private WebElement button_usePasswordInstead;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Password']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='password']")
    private WebElement paypalPasswordField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Log In']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Forgot password?']//following-sibling::android.widget.Button")
    private WebElement button_PayPalLogIn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Agree and Continue']")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='consentButton']")
    private WebElement button_AgreeAndContinue;

    /**
     * Verifies that the PayPal login alert is displayed.
     */
    public void verifyPayPalLoginAlertDisplayed() {
        waitForElementToAppear(10, paypalLoginAlert);
        Assert.assertTrue(paypalLoginAlert.isDisplayed(), "PayPal login alert is displayed");
        Reporter.writeLog("PayPal login alert verified successfully");
    }

    /**
     * Clicks the Continue button in the PayPal login alert.
     */
    public void clickContinueButtonInPayPalLoginAlert() {
        waitForElementToAppear(10, continueButtonInPayPalLoginAlert);
        clickElement(continueButtonInPayPalLoginAlert);
    }

    /**
     * Verifies that the PayPal login bottom sheet is displayed.
     */
    public void verifyPaypalLoginBottomsheet() {
        waitForElementToAppear(60, paypalLoginTitle);
        Assert.assertTrue(isElementPresent(60, paypalLoginTitle), "PayPal login bottomsheet is not displayed");
    }

    /**
     * Enters the email address in the PayPal email field.
     * @param email the email address to enter
     */
    public void enterPayPalEmailAddress(String email) {
        waitForElementToAppear(60, paypalEmailField);
        typeText(paypalEmailField, email);
    }

    /**
     * Clicks the Next button on the PayPal login screen.
     */
    public void clickNextButton() {
        waitForElementToAppear(20, paypalNextButton);
        clickElement(paypalNextButton);
    }

    /**
     * Clicks the 'Try another way' button on the PayPal login screen.
     */
    public void clickTryAnotherWayButton() {
        waitForElementToAppear(10, button_TryAnotherWay);
        button_TryAnotherWay.click();
    }

    /**
     * Verifies that the 'Log In Another Way' bottom sheet is displayed.
     */
    public void verifyLoginAnotherWayBottomSheet() {
        waitForElementToAppear(10, bottomSheet_loginAnotherWay);
        Assert.assertTrue(bottomSheet_loginAnotherWay.isDisplayed(), "Login another Way bottomsheet is not displayed");
    }

    /**
     * Clicks the 'Use password instead' button on the PayPal login screen.
     */
    public void clickUsePasswordInsteadButton() {
        waitForElementToAppear(10, button_usePasswordInstead);
        clickElement(button_usePasswordInstead);
    }

    /**
     * Enters the password in the PayPal password field.
     * @param password the password to enter
     */
    public void enterPayPalPassword(String password) {
        waitForElementToAppear(60, paypalPasswordField);
        paypalPasswordField.clear();
        typeText(paypalPasswordField, password);
    }

    /**
     * Clicks the Log In button on the PayPal login screen.
     */
    public void clickPayPalLogInButton() {
        waitForElementToAppear(10, button_PayPalLogIn);
        clickElement(button_PayPalLogIn);
    }

    /**
     * Clicks the 'Agree and Continue' button on the PayPal consent screen.
     */
    public void clickAgreeAndContinueButton() {
        waitForElementToAppear(60, button_AgreeAndContinue);
        clickElement(button_AgreeAndContinue);
    }

    /**
     * Performs complete PayPal login flow with email and password.
     * @param email the PayPal account email
     * @param password the PayPal account password
     */
    public void loginToPayPal(String email, String password) {
        enterPayPalEmailAddress(email);
        clickNextButton();
        clickElement(button_TryAnotherWay);
        waitForElementToAppear(10, button_usePasswordInstead);
        clickElement(button_usePasswordInstead);
        enterPayPalPassword(password);
        clickPayPalLogInButton();
        clickAgreeAndContinueButton();
    }
}

