package pageObjects;

import APIUtils.SpeedWayRegistrationAPIHandler;
import APIUtils.consumerAppAPIHandler;
import config.ConfigReader;
import config.Configuration;
import driver.DriverManager;
import driver.Drivers;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.pagefactory.*;
import io.restassured.response.Response;
import lombok.Getter;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import base.CommonActions;
import org.testng.asserts.SoftAssert;
import stepDefinitions.android.HookManager;
import utils.*;

import static driver.Drivers.isAlertPresent;
import static pageObjects.ConviniencePage.scenario;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static driver.Drivers.acceptIOSAllowPopup;
import static utils.WaitUtils.*;


public class LoginPage extends CommonActions {
    IOSDriver iosDriver;
    AndroidDriver androidDriver;
    private Configuration config;
    PageManager pages = PageManager.getInstance();
    HomePage homePage = pages.getHomePage();
    UserProfile userProfile = new UserProfile();
    private static final ThreadLocal<Response> response = new ThreadLocal<>();
    private static final ThreadLocal<String> mobileNumberOtp = new ThreadLocal<>();
    private static final ThreadLocal<String> emailOtp = new ThreadLocal<>();
    private static final ThreadLocal<String> otpNumber = new ThreadLocal<>();
    String uniqueEmail;


    LoginPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Sign In or Register') or contains(@name,'Sign in or Register')]")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Sign In or Register') or contains(@text,'Sign in or Register')]")
    private WebElement SignInorRegister;

    @iOSXCUITFindBy(accessibility = "button_signInOrRegister")
    @AndroidFindBy(id = "button_signInOrRegister")
    private WebElement signInorRegister7Now;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[(@label='Sign In or Register' or @label='Sign in or Register') and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Sign In or Register') or contains(@text,'Sign in or Register')]")
    private WebElement SignInorRegisterGuest;

    @iOSXCUITFindBy(accessibility = "button_signInOrRegister")
    @AndroidFindBy(id = "button_signInOrRegister")
    private WebElement signInorRegisterGuest7Now;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Continue as guest']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue as guest' or @name='Continue as Guest']")
    private WebElement continueAsGuest;

    @AndroidFindBy(id = "button_continueAsGuest")
    @iOSXCUITFindBy(accessibility = "button_continueAsGuest")
    private WebElement continueAsGuest7Now;

    //    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Enter one time code' or @name='otpTextView']")
    @iOSXCUITFindBy(accessibility = "Enter one time code")
    //@AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id, 'custom_otp_view')]")
    //@AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id, 'custom_otp_view')]")
    @AndroidFindBy(xpath = "//android.widget.EditText | //android.widget.EditText[@resource-id='otp_input']")
    private List<WebElement> OTPfield;

    @AndroidFindBy(accessibility = "Enter the one time code")
    private List<WebElement> OTPfieldQA;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Enter one time code' or @name='otpTextView']")
//    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id, 'custom_otp_view')]")
    //@AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id, 'custom_otp_view')]")
    @AndroidFindBy(className = "android.widget.EditText")
    private List<WebElement> OTPfieldSpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='What’s your email?']")
    @AndroidFindBy(xpath = "//*[contains(@text,\"s your email?\")]")
    private List<WebElement> enterEmailScreen_HeaderTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='What’s your email?' or contains(@name, 'email')]")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement emailField;

    @AndroidFindBy(xpath = "//android.widget.CheckBox[contains(@resource-id,'my_email_promotion')]")
    private WebElement newsPromotionsCheckbox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='First Name']")
    //@AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'account_details_first_name')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[1]")
    private WebElement firstNameField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Last Name']")
    //@AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'account_details_last_name')]")
    @AndroidFindAll({
            @AndroidBy(xpath = "//android.widget.EditText[contains(@resource-id,'account_details_last_name')]"),
            @AndroidBy(xpath = "//android.widget.EditText[2]")
    })
    //@AndroidFindBy(xpath = "//android.widget.EditText[2]")
    private WebElement lastNameField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Zip Code']")
    //@AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'USCountryCode')]")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement zipCodeUnitedStatesField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Canada']")
    //@AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@resource-id,'rb_canada')]")
    @AndroidFindBy(xpath = "(//android.widget.RadioButton)[2]")
    private WebElement zipCodeCanadaRadioButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Postal Code']")
    //@AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'etCACountryCode')]")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement zipCodeCanadaField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//android.widget.Button[text(), 'Continue']")
    private WebElement ContinueButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//*[@text='Continue']")
    //@AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']")
    private WebElement screenOtpContinueBtn;
    By screenOtpContinueBtnIOS = By.xpath("//XCUIElementTypeButton[@name='Continue']");
    By screenOtpContinueBtnAndroid = By.xpath("//*[@text='Continue']");

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Change Email']")
    //@AndroidFindBy(xpath = "//android.widget.Button[@text='Change Email']")
    @AndroidFindBy(xpath = "//*[@text='Change Email']")
    private List<WebElement> changeEmailElement;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Back' or @label='Back']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backButton;

    @iOSXCUITFindBy(xpath = "//*[@name=\"Don't locate me\"]")
    @AndroidFindBy(xpath = "//*[@text=\"Don't locate me\"]")
    // @AndroidFindBy(xpath = "//android.widget.TextView[@text='Don't locate me']")
    private List<WebElement> doNotLocateMe;

    @iOSXCUITFindBy(xpath = "//*[@name=\"Don't locate me\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Don't locate me']//following-sibling::android.widget.Button")
    private List<WebElement> doNotLocateMeSpeedway;

    @iOSXCUITFindBy(xpath = "dummy")
    //@AndroidFindBy(xpath = "//android.widget.Button[@text='Locate Me']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Locate Me\"]")
    private List<WebElement> locateMe;

    @iOSXCUITFindBy(xpath = "dummy")
//    @AndroidFindBy(xpath = "//android.widget.Button[@text='Locate Me']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Locate Me']//following-sibling::android.widget.Button")
    private List<WebElement> locateMeSpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Explore']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Explore']")
    private List<WebElement> explore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[(contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'close') or contains(translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'close') or contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'xmark') or contains(translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'xmark')) and contains(@visible,'true')]")
    @AndroidFindBy(xpath = "//android.view.View[contains(translate(@content-desc, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'close') and contains(@displayed,'true')]")
    private List<WebElement> shopNowCloseBtnElm;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Shop Now']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Shop Now']")
    private List<WebElement> shopNowBtn;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_button']")
    private WebElement allowPermission;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order']")
    private List<WebElement> orders;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Home']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home']")
    private WebElement homeTab;

    @AndroidFindBy(xpath = "//android.widget.TextView[starts-with(@text, 'Delivery') or starts-with(@text, 'Pickup')]/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[starts-with(@name, 'Delivery') or starts-with(@name, 'Pickup')]/following-sibling::XCUIElementTypeStaticText")
    private WebElement deliveryAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery · 20-25 mins' or @name='Pickup · 20-25 mins']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[matches(@text, '^(Delivery|Pickup)')]/following-sibling::android.widget.TextView")
    private WebElement getDeliveryAddress;

    @AndroidFindBy(xpath = "//android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='action-close' or @name='Close']")
    private WebElement closeOrderOptions;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Transaction History' or @content-desc='Order History']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order History']")
    private WebElement orderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order History' or @name='Transaction History']")
    private WebElement OrderOrTransactionHistory;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'$')]//parent::android.view.View//child::android.widget.Button)[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name, '₹') or contains(@name, '$')]//preceding-sibling::XCUIElementTypeButton)[2]")
    private WebElement addProductToCart;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Text Code']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='SEActionSheet.ButtonView' and @label='Text Code']")
    private WebElement textCode;

    @iOSXCUITFindBy(accessibility = "New device detected")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='New device detected']")
    private WebElement newDeviceDetected;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"otp_resend_cta\" or @text=\"Send new code\"]")
    @iOSXCUITFindBy(accessibility = "Send new code")
    private WebElement sendNewCode;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text='Delivery']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Delivery']")
    private WebElement deliveryPopupElm;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Add Address')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add Address']")
    private WebElement addAddressChevron;

    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text,'Delivery Address')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Address']")
    private WebElement enterDeliveryAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Confirm Address')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Confirm Address']")
    private WebElement confirmAddressBtn;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='SUGGESTIONS']//parent::android.view.ViewGroup//following-sibling::android.view.ViewGroup//child::androidx.recyclerview.widget.RecyclerView//child::android.view.ViewGroup//child::androidx.appcompat.widget.LinearLayoutCompat)[1]")
    @iOSXCUITFindBy(xpath = "(((//XCUIElementTypeStaticText[@name='SUGGESTIONS']//following-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeOther)[1]//child::XCUIElementTypeButton)[1]//child::XCUIElementTypeImage)[2]")
    private WebElement firstAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Request again in')]")
    //@AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Request again in')]")
    @AndroidFindBy(xpath = "//*[contains(@text,'Request again in')]")
    private WebElement requestAgainSecsCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label=\"Email new code\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Email new code\"]/following-sibling::android.widget.Button")
    private WebElement ClickOnEmailCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'get a code?')]")
    //@AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'get a code')]")
    @AndroidFindBy(xpath = "//*[@text=\"Didn’t get a code?\"]")
    private WebElement Didnt_Get_A_Code;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Text Code']")
    //@AndroidFindBy(xpath = "//android.widget.Button[@text='Text Code']")
    @AndroidFindBy(xpath = "//*[@text='Text Code']")
    private WebElement textCodeButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Call with code']")
    //@AndroidFindBy(xpath = "//android.widget.Button[@text='Call with code']")
    @AndroidFindBy(xpath = "//*[@text='Call with code']")
    private WebElement callWithCodeButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"Enter phone number\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.sei.android:id/tie_lookupInput']")
    private WebElement enterPhoneNumberField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'For additional verification enter the one time code we sent to')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'For additional verification enter the one time code')]")
    private WebElement For_additional_verification_enter_the_one_time_code_text;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'testmail.com')]")
    private WebElement emailAddressText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Verify Account']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Verify Account']")
    private WebElement verifyAccountText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Verify email']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Verify email']")
    private WebElement verifyEmailText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='New device detected']//following-sibling::android.widget.EditText")
    private WebElement thatCodesNotRightTryAgainMessage;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Enter the one time code')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, \"Enter the one time code\")]")
    private WebElement oneTimeCodeText;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='No thanks, start shopping ']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='No thanks, start shopping ']")
    private WebElement noThanksStartShopping;

//    @iOSXCUITFindBy(accessibility = "Continue")
//    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'btn_continue')]")
//    private WebElement screenOtpContinueBtn_;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    private List<WebElement> doNotLocateMeContinueButton;

    @AndroidFindBy(xpath = "//*[@text=\"What's your location?\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"What’s your location?\"]")
    private List<WebElement> whatsYourLocationText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Please enter a valid mobile phone number.']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Please enter a valid mobile phone number.']")
    private WebElement errorMsgTextForMobNumber;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeStaticText[`name == 'Login Failed'`]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Login Failed']")
    private WebElement Login_Failed_popUp;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == 'Contact Support'`]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Contact Support']")
    private WebElement Login_Failed_popUp_Contact_Support;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Do you have a Referral Code ?']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Do you have a Referral Code ?']")
    private WebElement referralCodeText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Continue']/following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Yes']")
    private WebElement referralCodeYesButton;

    //since "You're All set text" is not capturable in ios changing it to "Do you have a referral code"
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc=\"You’re All Set!\"])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Do you have a Referral Code ?\"]")
    private WebElement youAreAllSetText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'What') and contains(@name,'s a Referral Code')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'What') and contains(@text,'s a Referral Code')]")
    private WebElement whatsAReferralCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Refer a Friend Program']//following-sibling::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Refer a Friend Program']//following-sibling::android.widget.Button")
    private WebElement closeButtonOnHowItWorksPop;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Enter Referral Code']")
    private WebElement referralCodeTextField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Apply ']")
//    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Apply \"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Apply ']")
    private WebElement applyButton;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@content-desc='Congratulations!'])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"stars_congs\"]")
    private WebElement CongratulationsText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='You just got']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"You just got\"]")
    private WebElement youJustGotText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$10 OFF']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"$10 OFF\"]")
    private WebElement offText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='on your first Order of $15+*']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"on your first Order of $15+*\"]")
    private WebElement onYourFirstOrderText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Start Shopping ']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Start Shopping ']")
    private WebElement startShopping;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == 'Contact Support'`]")
    // @AndroidFindBy(xpath = "//android.widget.Button[@text='Contact Support']")
    @AndroidFindBy(xpath = "//*[@text='Contact Support']")
    private List<WebElement> contactSupport;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeNavigationBar[@name='_TtGC7SwiftUI19UIHosting']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Start Shopping \"]")
    private WebElement Verify_Account;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//android.widget.Button[text(), 'Continue']")
    private List<WebElement> ContinueButtonlist;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Contact Support']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Contact Support']")
    private WebElement contactsupport;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Mobile Number']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Update mobile number']")
    private WebElement updatemobilenumber;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Verify']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    private WebElement verifymobilenoBtn;


    @AndroidFindBy(xpath = "//android.widget.Button[@text='Email Code']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Email Code']")
    private WebElement Emailcode;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"What’s your email?\"]")
    @AndroidFindBy(xpath = "//*[@text='Email']")
    private WebElement emailTextField;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Breakfast All Day']//parent::android.view.View//following-sibling::android.view.View[1]//android.view.View[1]// android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Breakfast All Day']//parent::XCUIElementTypeButton//following-sibling::XCUIElementTypeScrollView[1]//child::XCUIElementTypeOther//child::XCUIElementTypeOther//child::XCUIElementTypeButton[1]")
    private WebElement clickOnPlusButton;


    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'privacy_policy')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Privacy Policy']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue as guest']//following-sibling::XCUIElementTypeButton[1]")
    private List<WebElement> privacyPolicyLnk;

    @AndroidFindBy(id = "link_privacyPolicy")
    @iOSXCUITFindBy(accessibility = "link_privacyPolicy")
    private List<WebElement> privacyPolicyLnk7Now;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'tv_terms_conditions')]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Terms of Use' or @text='Terms & Conditions']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Terms of Use' or @name='Terms & Conditions']")
    private List<WebElement> termsOfUseLnk;

    @AndroidFindBy(id = "link_termsOfUse")
    @iOSXCUITFindBy(accessibility = "link_termsOfUse")
    private List<WebElement> termsOfUseLnk7Now;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='USA Terms and Conditions']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='USA Terms and Conditions']")
    private List<WebElement> termsAndConditionsUSALnk;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CANADA Terms and Conditions']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CANADA Terms and Conditions']")
    private List<WebElement> termsAndConditionsCanadaLnk;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='USA Privacy Policy']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='USA Privacy Policy']")
    private List<WebElement> privacyPolicyUSALnk;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Canada Privacy Policy']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Canada Privacy Policy']")
    private List<WebElement> privacyPolicyCanadaLnk;

    @iOSXCUITFindBy(accessibility = "Navigate up")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Go back' or @content-desc='Navigate up']")
    private WebElement privacyPolicyAndTermsOfUseScreen_backBtn;

    @iOSXCUITFindBy(accessibility = "Navigate up")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Go back' or @content-desc='Navigate up']")
    private List<WebElement> privacyPolicyAndTermsOfUse_backBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageButton")
    private WebElement signInOrRegister_backBtn;

    @AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id='com.seven.eleven.phoenix.uat:id/container_view'])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Create new account']")
    private WebElement createNewAccountFromSendNewCode;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Remove Mobile Number?']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Remove Mobile Number?']")
    private WebElement removeMobNum;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='com.seven.eleven.phoenix.uat:id/container_view']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Create new account' and @visible='true']")
    private WebElement createNewAccountFromRemoveMobNum;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='deny cookies']")
    private List<WebElement> acceptOnlyNecessaryCookies;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Email Code']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Email Code']")
    private WebElement emailCodeButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Name']/following-sibling::*[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Name\"]/following-sibling::XCUIElementTypeStaticText")
    private WebElement nameOnAccountDetails;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Phone' or @text='Mobile Number']/following-sibling::*[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Phone' or @name='Mobile Number']/following-sibling::XCUIElementTypeStaticText")
    private WebElement phoneOnAccountDetails;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Email']/following-sibling::*[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Email\"]/following-sibling::XCUIElementTypeStaticText")
    private WebElement emailOnAccountDetails;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Zip/Postal Code' or @text='Country']/following-sibling::*[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Zip/Postal Code' or @name='Country']/following-sibling::XCUIElementTypeStaticText")
    private WebElement zipCodeOnAccountDetails;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, 'Delivery')]/following-sibling::android.widget.Button)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"home-navi-user\"]")
    private WebElement userMenu;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Account Details']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Account Details']")
    private WebElement accountDetails;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'For additional verification enter the one time code')]")
    private WebElement emailOneTimeCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'code we sent to')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Enter the one time code we sent')]")
    private WebElement VerifyPopulatedText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'code we sent to')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Enter the one time code we sent')]")
    private WebElement VerifyPopulatedTextDescription;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Send new code\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"otp_resend_cta\" or @text=\"Send new code\"]")
    private WebElement ClickOnSendNewCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Enter one time code']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Enter the one time code we sent')]")
    private WebElement VerifyOTPCodeScreen;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'Try again')]")
    private WebElement VerifyErrorMessageInOTPCodeScreen;

    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,\"tie_my_email\")]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"What’s your email?\"]")
    private WebElement editEmailAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Send new code' and @enabled='true']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Send new code' and @visible='true']")
    private WebElement sendNewCodeText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//android.widget.Button[text(), 'Continue']")
    private List<WebElement> Continue_Button;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Transaction History_icon']//XCUIElementTypeImage[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Transaction History']")
    private WebElement transactionHistoryChevron;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Pickup') or  contains(@text,'Delivery') or contains(@text,'Select Address')]//following-sibling::android.widget.Button)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Delivery') or contains(@label,'Pickup') or contains(@label,'Select Address')]//following-sibling::XCUIElementTypeStaticText")
    private WebElement selectAddressChevron;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Delivery')]")
    private List<WebElement> typeDelivery;

    @AndroidFindBy(xpath = "//*[@resource-id='com.seven.eleven.phoenix.uat:id/senow_btn_dialog_close_search']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='action-close']")
    private List<WebElement> closeOrderOption;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Email Code']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Email Code']")
    private WebElement ClickOnEmailCode_1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label=\"Allow Once\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Allow Once\"]")
    private List<WebElement> locationPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Email new code']")
//    @AndroidFindBy(xpath = "//android.widget.Button[@text='Email new code']")
//    @AndroidFindBy(xpath="//android.widget.TextView[@text='Email new code']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Email new code\"]/following-sibling::android.widget.Button")
    private WebElement emailNewCode;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Don’t allow']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Don’t Allow']")
    private List<WebElement> locationPopUp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='Back']")
    private WebElement backBtnInMobileOTP;


    //@AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='Enter mobile number']")
    //@AndroidFindBy(xpath = "//android.widget.EditText[@content-desc='Enter mobile number']")
    @AndroidFindBy(className = "android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Enter mobile number']")
    private WebElement mobileNumberField;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Enter mobile number']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enter mobile number']")
    private List<WebElement> enterMobileNumberText;
    //    @iOSXCUITFindBy(xpath =  "//XCUIElementTypeStaticText[@name='Please enter a valid mobile phone number.']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Enter mobile number\"])[3]")
    private WebElement errorLineOnEnterMobilePage;
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Enter mobile number\"])[1]")
    private WebElement enterMobileNumber;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Enter mobile number\" and @value=\"Enter mobile number\"]//following-sibling::XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "//android.widget.EditText[@content-desc=\"Enter mobile number\"]")
    private WebElement MobileNumberLength;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='7 Rewards logo' or @content-desc='Speedy Rewards logo']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='7Rewards_Logo']")
    private WebElement rewardsLogo;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'pts')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@content-desc,'points')]")
    private WebElement rewardPoints;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Didn't get a code?\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Didn’t get a code?\" or @resource-id=\"otp_resend_cta\"]")
    private WebElement ClickOnDidntGetCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'account_menu_button') or contains(@name,'home-navi-user') or @name='account']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Account Menu']")
    private WebElement clickOnProfile;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Address']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='home-navi-user']")
    private WebElement userProfileWithoutAddingAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='New device detected']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'New device detected')]")
    private WebElement newDeviceDetectedText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Create your passcode']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CREATE YOUR PASSCODE']")
    private WebElement createYourPasscodeText;

    //    @AndroidFindBy(xpath = "//android.widget.EditText[@text='4–8 digit passcode']")
    @AndroidFindBy(xpath="//android.widget.EditText[android.widget.TextView[@text=\"4–8 digit passcode\"]]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='4-8 digit passcode']/preceding-sibling::XCUIElementTypeSecureTextField")
    private WebElement passcode;

    @AndroidFindBy(xpath = "//android.widget.EditText[android.widget.TextView[@text='Confirm Passcode']]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Confirm Passcode']/preceding-sibling::XCUIElementTypeSecureTextField)[2]")
    private WebElement confirmPasscode;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']/following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    private WebElement passcodeConfirmBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Congrats')]")
    private WebElement rewardPointsSpeedWay;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Already have a Speedy Rewards card?']")
    private WebElement alreadyHaveRewardCard;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Link it to your new digital account and track all your points in the app.']")
    private WebElement linkNewDigitalAccount;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Close']")
    private List<WebElement> closeRewardPointsPopup;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'By continuing you agree to Speedway')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'By continuing, you agree to Speedway’s')]")
    private WebElement byContinuingToSpeedway;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Terms & Conditions']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Terms & Conditions']")
    private List<WebElement> termsAndConditionsSpeedWay;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Speedway Privacy Notice']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Speedway Privacy Notice']")
    private List<WebElement> privacyPolicySpeedWay;

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Back']")
    private WebElement navigateUpBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='That email’s already in use']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"That email's already in use\"]")
    private WebElement emailAlreadyInUse;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'com is in use on another account.')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'com is in use on another account. ')]")
    private WebElement useAnotherAccount;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Change Email']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Change Email']")
    private WebElement changeEmail;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='What’s your name?']")
    private WebElement whatsYourNameScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Update mobile number']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Update mobile number']")
    private WebElement updatemobileNumber;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Mobile Number']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Update mobile number']")
    private WebElement updateMobileNumberField;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Verify' or @text='Continue']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Verify' or @name='Continue' or @label='Verify']")
    private WebElement verifyMobileOtp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Verify mobile number']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Verify mobile number']")
    private WebElement verifyMobileNumberText;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'com.speedway.mobile:id/button_text')]")
    private WebElement emailnewCodeSpeedway;

    @iOSXCUITFindBy(accessibility = "Sign In or Register")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Sign In or Register']")
    private List<WebElement> SignInorRegisterButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='No thanks, start shopping ']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='No thanks, start shopping ']")
    private WebElement NoThanks;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'your location?')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'your location?')]")
    private List<WebElement> whatsYourLocation;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']")
    private List<WebElement> continueOnHomePage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Help Center')]/following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Help Center')]")
    private WebElement helpCenterText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'.com')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text,'.com')]")
    private WebElement clearEmailField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"CONSUMER PRIVACY NOTICE\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONSUMER PRIVACY NOTICE\"]")
    private WebElement ConsumerPrivacyNotice;

    @iOSXCUITFindBy(xpath = "//*[@name=\"Locate me\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Locate me\"]")
    private List<WebElement> LocateMe;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='resendCodeButton']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'get a code')]")
    private WebElement didntGetACode;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.speedway.mobile:id/tv_otp_bs_send_code_title\"]\n")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"SEActionSheet.TitleView\"]")
    private WebElement DidNotGetCodeForSpeedway;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Check your Spam or Junk folders')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Check your Spam or Junk folders')]")
    private WebElement JunkFolderText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Try email again')]")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Send new code')]")
    private WebElement SendNewCodeOrTryAgainBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Verify Email\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Verify email')]")
    private WebElement VerifyEmailHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'.com')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'.com')]")
    private WebElement EmailId;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@value,'Send New Code')]")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Send new code')]")
    private WebElement SendNewCodeBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@value,'Send New Code')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Send new code')]")
    private WebElement SendNewCodeText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Don’t Allow']")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_deny_button']")
    private List<WebElement> dontLocateMeSpw;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Status']/following-sibling::XCUIElementTypeButton[@name='action-close'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Status']/following-sibling::android.view.View/android.widget.Button")
    private List<WebElement> OrderStatusClose;


    @AndroidFindBy(xpath="//android.widget.Button[contains(@resource-id,'permission_allow_one_time_button')]")
    private List<WebElement> allowThisTimeSpw;

    @iOSXCUITFindBy(xpath="//*[@label='Allow While Using App']")
    private List<WebElement> allowThisTimeSpwIOS;

    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"That email's already in use\")")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"That email's already in use\"]")
    private WebElement emailAlreadyInUseModal;


    public void ClickOnProfile() {
        clickElement(clickOnProfile);
    }

    /**
     * Clicks on the Privacy Policy link.
     */
    public void clickOnPrivacyPolicyLink() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                waitForElementToAppear(10, privacyPolicyLnk7Now.get(0));
                clickElement(privacyPolicyLnk7Now.get(0));
            } else {
                waitForElementToAppear(10, privacyPolicyLnk.get(0));
                clickElement(privacyPolicyLnk.get(0));
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on Privacy Policy link", e);
        }
    }

    /**
     * Verifies that USA and Canada Privacy Policy links are visible.
     */
    public void isUSandCanadaPrivacyPolicyLinksAreVisible() {
        SoftAssert softAssert = new SoftAssert();
        try {
            if (!acceptOnlyNecessaryCookies.isEmpty()) {
                acceptOnlyNecessaryCookies.get(0).click();
            }

            waitForElementToAppear(80, privacyPolicyUSALnk.get(0));
            softAssert.assertTrue(privacyPolicyUSALnk.get(0).isDisplayed(), "USA Privacy policy links are not displayed");
            softAssert.assertTrue(privacyPolicyCanadaLnk.get(0).isDisplayed(), "Canada Privacy policy links are not displayed");

        } catch (Exception e) {
            throw new RuntimeException("Error while checking visibility of Privacy Policy links", e);
        } finally {
            softAssert.assertAll();
        }
    }

    /**
     * Verifies that USA and Canada Privacy Policy links are clickable and lead to correct pages.
     */
    public void isUSandCanadaPrivacyPolicyLinksAreClickable() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                privacyPolicyUSALnk.get(0).click();
                Assert.assertTrue(!getContainsWebElements("PRIVACY NOTICE").isEmpty(), "USA Privacy policy page is not displayed");
                privacyPolicyAndTermsOfUseScreen_backBtn.click();

                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    clickElement(privacyPolicyLnk.get(0));
                }else{
                    clickElement(privacyPolicyLnk7Now.get(0));
                }
                waitForElementToAppear(100, privacyPolicyCanadaLnk.get(0));
                privacyPolicyCanadaLnk.get(0).click();
                waitForElementToAppear(35, ConsumerPrivacyNotice);
                Assert.assertTrue(ConsumerPrivacyNotice.isDisplayed(), "Canada Privacy policy page is not displayed");
//                waitForElementToAppear(5,privacyPolicyAndTermsOfUseScreen_backBtn);
//                Assert.assertTrue(!getContainsWebElements("CONSUMER PRIVACY NOTICE").isEmpty(), "Canada Privacy policy page is not displayed");
                privacyPolicyAndTermsOfUseScreen_backBtn.click();
            } else {
                privacyPolicyUSALnk.get(0).click();
                waitForSeconds(15);
                if (!acceptOnlyNecessaryCookies.isEmpty()) {
                    acceptOnlyNecessaryCookies.get(0).click();
                }
                Assert.assertTrue(!getContainsWebElements("PRIVACY NOTICE").isEmpty(), "USA Privacy policy page is not displayed");
                Reporter.writeLog("USA Privacy policy page is displayed");
                relaunchApp();
                waitForElementToAppear(30, privacyPolicyCanadaLnk.get(0));
                privacyPolicyCanadaLnk.get(0).click();
                waitForSeconds(15);
                if (!acceptOnlyNecessaryCookies.isEmpty()) {
                    acceptOnlyNecessaryCookies.get(0).click();
                }
                Assert.assertTrue(!getContainsWebElements("CONSUMER PRIVACY NOTICE").isEmpty(), "Canada Privacy policy page is not displayed");
                relaunchApp();
            }
        }catch (Exception e) {
            throw new RuntimeException("Failed to verify clickability of Privacy Policy links", e);
        }
    }

    /**
     * Clicks on the Terms of Use link.
     */
    public void clickOnTermsOfUseLink() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                waitForElementToAppear(10, termsOfUseLnk7Now.get(0));
                clickElement(termsOfUseLnk7Now.get(0));
            }else {
                waitForElementToAppear(10, termsOfUseLnk.get(0));
                clickElement(termsOfUseLnk.get(0));
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to click on Terms of Use link", e);
        }
    }

    /**
     * Verifies that USA Terms and Conditions link is visible.
     */
    public void isUSandCanadaTermsAndConditionLinksAreVisible() {
        try {
            if (!acceptOnlyNecessaryCookies.isEmpty()) {
                acceptOnlyNecessaryCookies.get(0).click();
            }
            waitForElementToAppear(15, termsAndConditionsUSALnk.get(0));
            Assert.assertTrue(!termsAndConditionsUSALnk.isEmpty(), "USA Terms and Conditions links are not displayed");
        } catch (Exception e) {
            throw new RuntimeException("Error while checking visibility of Terms and Conditions links", e);
        }
    }

    /**
     * Verifies that USA and Canada Terms and Conditions links are clickable and functional.
     */
    public void isUSandCanadaTermsAndConditionLinksAreClickable() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                termsAndConditionsUSALnk.get(0).click();
                waitForElementToAppear(25, privacyPolicyAndTermsOfUseScreen_backBtn);
                Assert.assertTrue(!getContainsWebElements("TERMS & CONDITIONS").isEmpty(), "USA Terms and Conditions page is not displayed");
                privacyPolicyAndTermsOfUseScreen_backBtn.click();


                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    waitForElementToAppear(15, termsOfUseLnk.get(0));
                    clickElement(termsOfUseLnk.get(0));
                } else {
                    waitForElementToAppear(15, termsOfUseLnk7Now.get(0));
                    clickElement(termsOfUseLnk7Now.get(0));
                }

                waitForElementToAppear(10, termsAndConditionsCanadaLnk.get(0));
                clickElement(termsAndConditionsCanadaLnk.get(0));
                waitForSeconds(10);
                Assert.assertTrue(!getContainsWebElements("TERMS & CONDITIONS").isEmpty(), "Canada Terms and Conditions page is not displayed");
                privacyPolicyAndTermsOfUseScreen_backBtn.click();
            } else {
                termsAndConditionsUSALnk.get(0).click();
                waitForSeconds(15);
                if (!acceptOnlyNecessaryCookies.isEmpty()) {
                    acceptOnlyNecessaryCookies.get(0).click();
                }
                Assert.assertTrue(!getContainsWebElements("TERMS & CONDITIONS").isEmpty(), "USA Terms and Conditions page is not displayed");
                relaunchApp();
                waitForElementToAppear(10, termsAndConditionsCanadaLnk.get(0));
                clickElement(termsAndConditionsCanadaLnk.get(0));
                waitForSeconds(10);
                if (!acceptOnlyNecessaryCookies.isEmpty()) {
                    acceptOnlyNecessaryCookies.get(0).click();
                }
                Assert.assertTrue(!getContainsWebElements("TERMS & CONDITIONS").isEmpty(), "Canada Terms and Conditions page is not displayed");
                relaunchApp();
            }
        }catch(Exception e){
            throw new RuntimeException("Failed to verify clickability of Terms and Conditions links", e);
        }
    }

    /**
     * Clicks the back button on the Privacy Policy and Terms of Use screen.
     */
    public void clickBackBtn_privacyPolicyAndTermsOfUseScreen() {
        try {
            if (!privacyPolicyAndTermsOfUse_backBtn.isEmpty()) {
                waitForElementToAppear(2, privacyPolicyAndTermsOfUseScreen_backBtn);
                clickElement(privacyPolicyAndTermsOfUseScreen_backBtn);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to click back button on Privacy Policy and Terms screen", e);
        }
    }

    /**
     * Enters the given mobile number into the mobile number input field.
     *
     * @param number The mobile number to enter.
     */
    public void enterMobileNumber(String number) {
        try {
            // Validate input
            if (number == null || number.trim().isEmpty()) {
                Reporter.writeLog("Invalid mobile number input: number is null or empty.");
                throw new IllegalArgumentException("Mobile number cannot be null or empty.");
            }

            // Interact with the UI element
            clickElement(mobileNumberField);
            typeText(mobileNumberField, number);
            Reporter.writeLog("Entered mobile number: " + number);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Mobile number field not found: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while entering mobile number: " + e.getMessage());
            e.printStackTrace(); // Optional: stack trace for debug
            throw e;
        }
    }

    /**
     * Enters the provided email ID into the email field.
     *
     * @param email the email address to enter
     */
    public void enterEmailId(String email) {
        try {
            waitForElementToAppear(10, emailField);
            clickElement(emailField);
            emailField.clear();
            System.out.println(email);
            typeText(emailField, email);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter email ID: " + email, e);
        }
    }

    /**
     * Checks the checkbox to receive news and promotions.
     *
     * @param checkOrUncheck the option to select or unselect checkbox
     */
    public void userChecksOrUnchecksTheCheckboxToReceiveNewsAndPromotions(String checkOrUncheck) {
        try {
            if (checkOrUncheck.equalsIgnoreCase("check") || checkOrUncheck.equalsIgnoreCase("checks")) {
                if (newsPromotionsCheckbox.getAttribute("checked").equalsIgnoreCase("false")) {
                    clickElement(newsPromotionsCheckbox);
                }
            } else if (checkOrUncheck.equalsIgnoreCase("uncheck") || checkOrUncheck.equalsIgnoreCase("unchecks")) {
                if (newsPromotionsCheckbox.getAttribute("checked").equalsIgnoreCase("true")) {
                    clickElement(newsPromotionsCheckbox);
                }
            } else {
                Assert.fail("Give proper messaage in the feature file either 'checks' or 'unchecks' to check or uncheck the checkbox.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to check the checkbox to receive news and promotions", e);
        }
    }

    /**
     * Enters the provided first name into the first name field.
     *
     * @param firstName the first name to enter
     */
    public void enterFirstName(String firstName) {
        try {
            waitForElementToAppear(5, firstNameField);
            clickElement(firstNameField);
            typeText(firstNameField, firstName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter first name: " + firstName, e);
        }
    }

    /**
     * Enters the provided last name into the last name field.
     *
     * @param lastName the last name to enter
     */
    public void enterLastName(String lastName) {
        try {
            waitForElementToAppear(5, lastNameField);
            // clickElement(lastNameField);
            typeText(lastNameField, lastName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter last name: " + lastName, e);
        }
    }

    /**
     * Taps the back button on the current screen.
     */
    public void tapBackButton() {
        try {
            waitForElementToAppear(10, backButton);
            clickElement(backButton);
        } catch (Exception e) {
            throw new RuntimeException("Failed to tap the back button", e);
        }
    }

    /**
     * Enters a United States ZIP code.
     *
     * @param zipCode the ZIP code to enter
     */
    public void enterUnitedStatesZipCode(String zipCode) {
        try {
            waitForElementToAppear(5, zipCodeUnitedStatesField);
            clickElement(zipCodeUnitedStatesField);
            typeText(zipCodeUnitedStatesField, zipCode);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter United States ZIP code: " + zipCode, e);
        }
    }

    /**
     * Enters a Canadian ZIP code.
     *
     * @param zipCode the ZIP code to enter
     */
    public void enterCanadaZipCode(String zipCode) {
        try {
            waitForElementToAppear(5, zipCodeCanadaRadioButton);
            clickElement(zipCodeCanadaRadioButton);
            waitForElementToAppear(5, zipCodeCanadaField);
            clickElement(zipCodeCanadaField);
            typeText(zipCodeCanadaField, zipCode);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter Canada ZIP code: " + zipCode, e);
        }
    }


    /**
     * Navigates to a tab by its name on either Android or iOS.
     *
     * @param tabName the name of the tab to navigate to
     */
    public void navigateToTab(String tabName) {
        try {
            WebElement tab;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                tab = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + tabName + "']"));
            } else {
                tab = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + tabName + "'])[1]"));
            }

            clickElement(tab);
            Assert.assertTrue(tab.isDisplayed(), "User is on " + tabName + " tab");

        } catch (Exception e) {
            throw new RuntimeException("Failed to navigate to tab: " + tabName, e);
        }
    }


    private String fetchOtpWithRetry(String mobileNumber, boolean isMobileOtp) throws InterruptedException, IOException {
        int retries = 5;
        int waitSeconds = 2;
        String otp = null;

        otp = isMobileOtp
                ? consumerAppAPIHandler.getMobileOtp(mobileNumber)
                : consumerAppAPIHandler.getEmailOtp(mobileNumber);
        return otp;
    }

    private String fetchOtpWithRetrySpeedWay(String mobileNumber, boolean isMobileOtp) throws InterruptedException, IOException {
        int retries = 5;
        int waitSeconds = 2;
        String otp = null;

        otp = isMobileOtp
                ? SpeedWayRegistrationAPIHandler.speedWay_GetMobileOTP(mobileNumber)
                : SpeedWayRegistrationAPIHandler.speedWay_getEmailOtp(mobileNumber);
        ;
        return otp;
    }

    private String fetchOtpWithRetrySpeedWayUpdateMobileNumber(String mobileNumber, boolean isMobileOtp) throws InterruptedException, IOException {
        int retries = 5;
        int waitSeconds = 2;
        String otp = null;

        otp = isMobileOtp
                ? SpeedWayRegistrationAPIHandler.speedWay_getMobileOtp_updateMobileNumber(mobileNumber)
                : SpeedWayRegistrationAPIHandler.speedWay_getEmailOtp_updateEmail(mobileNumber);
        ;
        return otp;
    }

    private String fetchOtpWithRetrySpeedWayMergeAccountUpdateMobileNumber(String mobileNumber, boolean isMobileOtp) throws InterruptedException, IOException {
        int retries = 5;
        int waitSeconds = 2;
        String otp = null;

        otp = isMobileOtp
                ? SpeedWayRegistrationAPIHandler.speedWay_getMobileOtp_mergeAccountUpdateMobileNumber(mobileNumber)
                : SpeedWayRegistrationAPIHandler.speedWay_getEmailOtp(mobileNumber);
        ;
        return otp;
    }

    private String fetchOtpWithRetryMergeAccountUpdateMobileNumber(String mobileNumber, boolean isMobileOtp) throws InterruptedException, IOException {
        int retries = 5;
        int waitSeconds = 2;
        String otp = null;

        otp = isMobileOtp
                ? consumerAppAPIHandler.getMobileOtp_mergeAccountUpdateMobileNumber(mobileNumber)
                : consumerAppAPIHandler.getEmailOtp(mobileNumber);
        ;
        return otp;
    }

    /**
     * Logs in a user by entering their mobile number, handling OTP verification,
     * and completing any post-login modals or popups.
     *
     * @param mobileNumber The user's mobile number to login with.
     * @throws Exception If any error occurs during the login process.
     */
    public void userLogin(String mobileNumber) throws Exception {

        try {
            // Platform-specific login flow: Android or iOS
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(15, mobileNumberField, androidDriver);
                enterMobileNumber(mobileNumber);
                clickElement(ContinueButton);
                mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
                Assert.assertTrue(getWebElements("Login Failed").isEmpty(),
                        "'Login Failed. Please contact support' is displayed.");
                typeText(OTPfield.get(0), mobileNumberOtp.get());
                clickElement(OTPfield.get(0));
                waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(5);
                if (!OTPfield.isEmpty()) {
                    emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                    typeText(OTPfield.get(0), emailOtp.get());
                    clickElement(OTPfield.get(0));
                    waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                    clickElement(screenOtpContinueBtn);
                }

            } else { // iOS flow
                waitForElementToAppear(10, mobileNumberField, iosDriver);
                enterMobileNumber(mobileNumber);
                waitForElementToAppear(15, ContinueButton, iosDriver);
                clickElement(ContinueButton);
                waitForSeconds(4);
                mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
                typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//                clickElement(OTPfield.get(0));
                waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(5);
                if (!OTPfield.isEmpty()) {
                    emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                    typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                    clickElement(OTPfield.get(0));
                    waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
                    clickElement(screenOtpContinueBtn);
                }
            }
            // Post-login modals/popups handling
            scenario = HookManager.getScenario();
            if (scenario.getSourceTagNames().contains("@location")) {
                Reporter.writeLog("Handling location popup in test case flow...");
            } else {
                if (!doNotLocateMe.isEmpty()) {
                    clickElement(doNotLocateMe.get(0));
                }
                if (!doNotLocateMeContinueButton.isEmpty()) {
                    clickElement(doNotLocateMeContinueButton.get(0));
                }
            }
        } catch (AssertionError ae) {
            Reporter.writeLog("Assertion failed during login: " + ae.getMessage());
            throw new Exception("Login assertion failure", ae);
        } catch (IOException ioe) {
            Reporter.writeLog("IO exception during OTP fetch: " + ioe.getMessage());
            throw new Exception("Failed to fetch OTP", ioe);
        } catch (InterruptedException ie) {
            Reporter.writeLog("Interrupted during wait or sleep: " + ie.getMessage());
            Thread.currentThread().interrupt(); // Preserve interrupt status
            throw new Exception("Login interrupted", ie);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception during login: " + e.getMessage());
            throw new Exception("Login failed due to unexpected error", e);
        }
    }

    public void userLoginLocation(String mobileNumber) throws Exception {

        try {
            // Platform-specific login flow: Android or iOS
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(15, mobileNumberField, androidDriver);
                enterMobileNumber(mobileNumber);
                clickElement(ContinueButton);
                waitForSeconds(5);

                mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
                Assert.assertTrue(getWebElements("Login Failed").isEmpty(),
                        "'Login Failed. Please contact support' is displayed.");
                typeText(OTPfield.get(0), mobileNumberOtp.get());
                clickElement(OTPfield.get(0));

                waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);

                if (!OTPfield.isEmpty()) {
                    waitForSeconds(5);
                    emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                    typeText(OTPfield.get(0), emailOtp.get());
                    clickElement(OTPfield.get(0));
                    waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                }

            } else { // iOS flow
                waitForElementToAppear(10, mobileNumberField, iosDriver);
                enterMobileNumber(mobileNumber);
                clickElement(ContinueButton);
                waitForSeconds(6);

                mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
                typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//                clickElement(OTPfield.get(0));

                waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(6);

                if (!OTPfield.isEmpty()) {
                    waitForSeconds(7);
                    emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                    waitForSeconds(3);
                    typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                    clickElement(OTPfield.get(0));
                    waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                }
            }

//            // Post-login modals/popups handling
//            scenario= HookManager.getScenario();
//            if(scenario.getSourceTagNames().contains("@location")) {
//                Reporter.writeLog("Handling location popup in test case flow...");
//            }else{
//                if (!doNotLocateMe.isEmpty()) {
//                    clickElement(doNotLocateMe.get(0));
//                }
//                if (!doNotLocateMeContinueButton.isEmpty()) {
//                    clickElement(doNotLocateMeContinueButton.get(0));
//                }
//            }

//            if (!shopNowCloseBtnElm.isEmpty()) {
//                clickElement(shopNowCloseBtnElm.get(0));
//            }

        } catch (AssertionError ae) {
            Reporter.writeLog("Assertion failed during login: " + ae.getMessage());
            throw new Exception("Login assertion failure", ae);
        } catch (IOException ioe) {
            Reporter.writeLog("IO exception during OTP fetch: " + ioe.getMessage());
            throw new Exception("Failed to fetch OTP", ioe);
        } catch (InterruptedException ie) {
            Reporter.writeLog("Interrupted during wait or sleep: " + ie.getMessage());
            Thread.currentThread().interrupt(); // Preserve interrupt status
            throw new Exception("Login interrupted", ie);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception during login: " + e.getMessage());
            throw new Exception("Login failed due to unexpected error", e);
        }
    }


    /**
     * Logs in the user using OTP on the Email OTP Page.
     */
    public void userLoginEmailOtpPage(String mobileNumber) throws IOException, InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(10, mobileNumberField, androidDriver);
                enterMobileNumber(mobileNumber);
                clickElement(ContinueButton);

                // Fetch OTP and enter
                mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
                typeText(OTPfield.get(0), mobileNumberOtp.get());
                clickElement(OTPfield.get(0));

                waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            } else {
                waitForElementToAppear(10, mobileNumberField, iosDriver);
                enterMobileNumber(mobileNumber);
                clickElement(mobileNumberField); // focus field
                clickElement(ContinueButton);

                mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
                typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//                clickElement(OTPfield.get(0));

                waitForElementToAppear(10, ContinueButton, iosDriver);
                clickElement(ContinueButton);
                waitForSeconds(3);
            }

            // Handle location/modal popups
            if (!doNotLocateMe.isEmpty()) {
                clickElement(doNotLocateMe.get(0));
            }
            if (!shopNowCloseBtnElm.isEmpty()) {
                clickElement(shopNowCloseBtnElm.get(0));
            }

        } catch (Exception e) {
            throw new RuntimeException("Login failed on Email OTP page for mobile number: " + mobileNumber, e);
        }
    }

    /**
     * Logs in the user from the Home Page using OTP (email-based).
     */
    public void userLoginHomePage(String mobileNumber) throws IOException, InterruptedException {
        try {
            if (!OTPfield.isEmpty()) {
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));

                if (config.getPlatform().equalsIgnoreCase("android")) {
                    typeText(OTPfield.get(0), emailOtp.get());
                    clickElement(OTPfield.get(0));
                    waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                    clickElement(screenOtpContinueBtn);
                } else {
                    typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                    clickElement(OTPfield.get(0));
                    waitForElementToAppear(10, ContinueButton, iosDriver);
                    clickElement(ContinueButton);
                }

                waitForSeconds(3);
            }

            // Handle location/modal popups
            if (!doNotLocateMe.isEmpty()) {
                clickElement(doNotLocateMe.get(0));
            }
            if (!shopNowCloseBtnElm.isEmpty()) {
                clickElement(shopNowCloseBtnElm.get(0));
            }

        } catch (Exception e) {
            throw new RuntimeException("Login failed on Home Page for mobile number: " + mobileNumber, e);
        }
    }

    /**
     * Verifies that the New Device detected Text is displayed.
     */
    public void verifyNewDeviceDetectedText() {
        try {
            clickElement(newDeviceDetectedText);
            Reporter.writeLog("✅New Device Detected Text is displayed");

        } catch (Exception e) {
            Reporter.writeLog("New Device Detected text is not displayed" + e.getMessage());
            throw new RuntimeException("User is not on New Device Detected page", e);
        }
    }

    /**
     * Verifies that the Continue button is displayed based on platform.
     */
    public void verifyContinueButtonIsDisplayed() {
        try {
            boolean isDisplayed;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                isDisplayed = ContinueButton.isDisplayed();
            } else {
                isDisplayed = ContinueButton.isDisplayed();
            }
            Assert.assertTrue(isDisplayed, "Continue button is not displayed on " + config.getPlatform());
            waitForSeconds(4);
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Continue button visibility", e);
        }
    }

    /**
     * Verifies that the Continue button is not displayed.
     */
    public void verifyContinueButtonIsNotDisplayed() {
        try {
            if (isElementVisible(5, screenOtpContinueBtnAndroid, screenOtpContinueBtnIOS)) {
                boolean isDisplayed = screenOtpContinueBtn.isDisplayed();
                Assert.assertFalse(isDisplayed, "Continue button is unexpectedly displayed");
            } else {
                Reporter.writeLog("Continue button is not visible as expected.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Continue button non-visibility", e);
        }
    }

    /**
     * Taps on the "Sign In or Register" button in the application.
     * <p>
     * This method handles platform-specific popups (like iOS permissions),
     * checks if the "Sign In or Register" element is present, and if not,
     * performs sign-out operations to ensure the application is in the expected state.
     *
     * @throws InterruptedException if the thread is interrupted during sleep or wait operations
     */
    public void TapOnSigninOrRegister() throws InterruptedException {
        try {
            // Load configuration for the current platform
            config = Configuration.getInstance().loadConfiguration();

            // Handle iOS-specific permission popup if present
            if (config.getAppName().equalsIgnoreCase("7Now") || config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    Drivers.acceptIOSAllowPopup(iosDriver);
                } else {
                    Drivers.acceptAndroidAllowPopup(androidDriver);
                }
            }

            // Check if the Sign In or Register
            if (!isElementPresent(15, SignInorRegister) && !isElementPresent(5, signInorRegister7Now)) {

                // If not present, ensure user is signed out and ready for fresh login
                homePage.closeFeedback();               // Close any feedback dialog if visible

                //checking if Order options screen slide visible for address set
                if (!getWebElements("Order Options").isEmpty()) {
                    clickElement(closeOrderOptions);         // Closes Order options screen slide
                    homePage.navigateToGuestUserProfile();
                } else {
                    homePage.navigateToUserProfile();       // Navigate to user profile section
                }

                if (!getWebElements("Sign Out").isEmpty()) {
                    userProfile.profileSignOut();           // Initiate sign out
                    userProfile.confirmSignOut();           // Confirm the sign out
                }
            }

            // Tap the Sign In or Register button based on app type
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                if (signInorRegister7Now.isDisplayed()) {
                    clickElement(signInorRegister7Now);
                } else {
                    tapOnSigninOrRegisterFromGuestUser();
                }
            } else {
                if (SignInorRegister.isDisplayed()) {
                    clickElement(SignInorRegister);
                } else {
                    tapOnSigninOrRegisterFromGuestUser();
                }
            }

        } catch (NoSuchElementException e) {
            // Handle case when expected UI element is not found
            Reporter.writeLog("Element not found: " + e.getMessage());
            throw e; // Re-throw if needed for test failure reporting

        } catch (Exception e) {
            // Handle any unexpected exceptions
            Reporter.writeLog("Unexpected error in TapOnSigninOrRegister: " + e.getMessage());
            e.printStackTrace(); // Optionally log stack trace for debugging
            throw e;

        }
    }

    public void RegistrationFlowAndroid(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        try {
            WaitUtils.waitForElementToAppear(15, mobileNumberField, androidDriver);
            enterMobileNumber(mobileNumber);
            WaitUtils.waitForElementToAppear(15, ContinueButton, androidDriver);
            clickElement(ContinueButton);
            waitForSeconds(10);

            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeText(OTPfield.get(0), mobileNumberOtp.get());

            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);

            if (!doNotLocateMe.isEmpty()) {
                androidDriver.quit(); // Skip registration if already logged in
                return;
            }

            if (!enterEmailScreen_HeaderTxt.isEmpty()) {
                Reporter.writeLog("User is not registered. Continuing with the registration process.");
                waitForSeconds(3);
                enterEmailId(email);
                WaitUtils.waitForElementToAppear(15, ContinueButton, androidDriver);
                clickElement(ContinueButton);
                waitForSeconds(6);

                // Handle account lock due to too many login attempts
                if (!getWebElements("Account locked: too many login attempts.").isEmpty()) {
                    Reporter.writeLog("Account locked: too many login attempts for " + mobileNumber);
                    return;
                }

                waitForSeconds(4);
                WaitUtils.waitForElementToAppear(10, OTPfield.get(0), androidDriver);
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeText(OTPfield.get(0), emailOtp.get());

                WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);

                // Handle "email already in use" error
                if (!getWebElements("That email's already in use").isEmpty() || !getWebElements(" already in use").isEmpty()) {
                    if (!contactSupport.isEmpty()) {
                        Reporter.writeLog(email + " is already in use. Contact Support or sign in.");
                        return;
                    } else if (!changeEmailElement.isEmpty()) {
                        Reporter.writeLog(email + " is already in use.");

                        if (changeEmail != null && !changeEmail.isBlank()) {
                            Reporter.writeLog("Changing email from " + email + " to " + changeEmail + " and continuing registration.");
                            clickElement(changeEmailElement.get(0));
                            waitForSeconds(4);

                            if (!enterEmailScreen_HeaderTxt.isEmpty()) {
                                System.out.println(changeEmail);
                                enterEmailId(changeEmail);
                                WaitUtils.waitForElementToAppear(15, ContinueButton, androidDriver);
                                clickElement(ContinueButton);
                                waitForSeconds(3);
                                WaitUtils.waitForElementToAppear(10, OTPfield.get(0), androidDriver);
                                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                                typeText(OTPfield.get(0), emailOtp.get());
                                WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, androidDriver);
                                clickElement(screenOtpContinueBtn);
                                waitForSeconds(3);
                            }
                        } else {
                            Reporter.writeLog(email + " is already in use and no alternate email was provided.");
                            return;
                        }
                    }
                }

                // Fill user info
                enterFirstName(firstName);
                enterLastName(lastName);
                clickElement(ContinueButton);
                waitForSeconds(2);

                // Enter ZIP code based on country
                if (country.equalsIgnoreCase("US")) {
                    enterUnitedStatesZipCode(zipCode);
                } else if (country.equalsIgnoreCase("Canada")) {
                    enterCanadaZipCode(zipCode);
                }

                clickElement(ContinueButton);
                waitForSeconds(20);

                // Post-login modals/popups handling
                scenario = HookManager.getScenario();
                if (scenario.getSourceTagNames().contains("@location")) {
                    Reporter.writeLog("Handling location popup in test case flow...");
                } else {
                    if (!doNotLocateMe.isEmpty()) {
                        clickElement(doNotLocateMe.get(0));
                    }
                }

                waitForSeconds(6);
            }

        } catch (Exception e) {
            throw new RuntimeException("Registration flow failed for mobile: " + mobileNumber + ", email: " + email, e);
        }
    }


    public void signInOrRegisterButtonIsVisible() {
        try {
            Reporter.writeLog("Checking if 'Sign In or Register' button is visible...");

            config = Configuration.getInstance().loadConfiguration();

            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Drivers.acceptIOSAllowPopup(DriverManager.getIOSdDriver());
            }
            if (config.getAppName().equalsIgnoreCase("7Now")) {
            waitForElementToAppear(4, signInorRegister7Now);
            Assert.assertTrue(signInorRegister7Now.isDisplayed());
            } else {
                waitForElementToAppear(4, SignInorRegister);
                Assert.assertTrue(SignInorRegister.isDisplayed());
            }
            Reporter.writeLog("'Sign In or Register' button is visible.");

        } catch (Exception e) {
            Reporter.writeLog("Exception while checking 'Sign In or Register' button visibility: " + e.getMessage());
            throw new AssertionError("Failed to validate 'Sign In or Register' button visibility", e);
        }
    }


    /**
     * Verifies that the delivery address displayed matches the expected address.
     *
     * @param expectedAddress The expected delivery address
     */
    public void verifyDeliveryAddress(String expectedAddress) throws InterruptedException {
        try {
            waitForSeconds(4);
            String actualAddress;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                actualAddress = deliveryAddress.getText();
            } else {
                actualAddress = deliveryAddress.getAttribute("name");
            }

            Reporter.writeLog("Verifying delivery address... Expected: \"" + expectedAddress + "\", Actual: \"" + actualAddress + "\"");
            Assert.assertEquals(actualAddress, expectedAddress, "Delivery address does not match!");

        } catch (Exception e) {
            throw new RuntimeException("Failed to verify delivery address", e);
        }
    }


    String address;

    /**
     * Retrieves the delivery address shown on the screen based on the current platform.
     *
     * @return the delivery address as a string
     */
    public String getDeliveryAddress() throws InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                address = deliveryAddress.getText();
            } else {
                address = deliveryAddress.getAttribute("name");
            }

            Reporter.writeLog("Fetched delivery address: " + address);
            return address;

        } catch (Exception e) {
            throw new RuntimeException("Failed to retrieve delivery address", e);
        }
    }


    /**
     * Handles user flow when tapping "Continue as Guest".
     */
    public void UserTapsOnContinueAsGuest() {
        try {
            // Load configuration for the current platform
            config = Configuration.getInstance().loadConfiguration();

            // Handle iOS-specific permission popup if present
            if (config.getAppName().equalsIgnoreCase("7Now") || config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    Drivers.acceptIOSAllowPopup(iosDriver);
                } else {
                    Drivers.acceptAndroidAllowPopup(androidDriver);
                }
            }
            waitForSeconds(5);
            // Check if the Sign In or Register
            if (!isElementPresent(15, SignInorRegister) && !isElementPresent(5, signInorRegister7Now)) {
                // If SignInOrRegister is not present, sign out the existing user
                if (!shopNowCloseBtnElm.isEmpty()) {
                    clickElement(shopNowCloseBtnElm.get(0));
                }

                homePage.closeFeedback();
                homePage.navigateToUserProfile();
                userProfile.profileSignOut();
                userProfile.confirmSignOut();
                waitForSeconds(3);
            }

            // Tap on "Continue as Guest"
            if (config.getAppName().equalsIgnoreCase("7Now"))
                clickElement(continueAsGuest7Now);
            else
                clickElement(continueAsGuest);
            waitForSeconds(4);

            // Handle location permission screen
            if (!doNotLocateMe.isEmpty()) {
                clickElement(doNotLocateMe.get(0));
            }

            waitForSeconds(5);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed during 'Continue as Guest' flow", e);
        }
    }

    /**
     * Verifies that the user is on the specified Sign In or Register tab (7NOW app only).
     *
     * @param tabName The name of the tab expected to be displayed
     */
    public void verifySignInOrRegisterPage(String tabName) {
        try {
            if (config.getAppName().equalsIgnoreCase("7NOW")) {
                WebElement tab;

                if (config.getPlatform().equalsIgnoreCase("android")) {
                    tab = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + tabName + "']"));
                } else {
                    tab = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + tabName + "'])[2]"));
                }

                Assert.assertTrue(tab.isDisplayed(), "Expected to be on tab: '" + tabName + "', but it was not displayed.");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Sign In or Register tab: " + tabName, e);
        }
    }

    /**
     * Clicks on the user profile and navigates to Order History or Transaction History,
     * based on the platform and app configuration.
     */
    public void clickOnUserProfileAndCheckTransactionOrOrderHistory() throws InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (config.getAppName().equalsIgnoreCase("7NOW")) {
                    clickElement(userProfileWithoutAddingAddress);
                } else {
                    WebElement userProfile = androidDriver.findElement(
                            By.xpath("//android.widget.ImageView[@content-desc='Account Menu']")
                    );
                    clickElement(userProfile);
                }

                clickElement(orderHistory); // Order History common to Android

            } else { // iOS
                if (config.getAppName().equalsIgnoreCase("7NOW")) {
                    clickElement(userProfileWithoutAddingAddress);
                    clickElement(orderHistory);
                } else {
                    WebElement account = iosDriver.findElement(
                            By.xpath("//XCUIElementTypeButton[contains(@name,\"account\")]")
                    );
                    clickElement(account);

                    WebElement transactionHistory = iosDriver.findElement(
                            By.xpath("//XCUIElementTypeStaticText[@name='Transaction History']")
                    );
                    clickElement(transactionHistory);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to access Order or Transaction History", e);
        }
    }

    public void clickTransactionOrOrderHistoryInUserProfile() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(3, orderHistory);
            clickElement(orderHistory);
            Reporter.writeLog("Clicked order or transaction history");
        } else {
            waitForElementToAppear(5, OrderOrTransactionHistory);
            clickElement(OrderOrTransactionHistory);
            Reporter.writeLog("Clicked order or transaction history");
        }
    }


    /**
     * Verifies that the user is on either the "Order Options" tab or the "Hi There!" home page,
     * based on app and platform configuration.
     */
    public void verifyOrderTypeOrHomePage() throws InterruptedException {
        String appName = config.getAppName();
        boolean isAndroid = config.getPlatform().equalsIgnoreCase("android");
        boolean is7Now = appName.equalsIgnoreCase("7Now");

        if (is7Now) {
            // For 7Now app, verify "Order Options" tab
            navigateToTab("Order Options");
            clickElement(closeOrderOptions);
        } else {
            // For other apps, verify "Hi There!" on Home page
            if (isAndroid) {
                scrollToEndAction(); // Android-specific scroll if needed
            }
            navigateToTab("Hi There!");
        }
    }

    /**
     * Scrolls to and adds a product to the cart.
     */
    public void AddProductToCart() {

        try {
            scrollDown();
            clickElement(addProductToCart);
            Reporter.writeLog("✅ Product successfully added to cart");

        } catch (Exception e) {
            Reporter.writeLog("Failed to add product to cart: " + e.getMessage());
            throw new RuntimeException("AddProductToCart failed", e);
        }
    }


    /**
     * Attempts to log in using an incorrect OTP to validate error handling.
     */
    public void userLoginToEnterWrongOtp(String mobileNumber) throws IOException, InterruptedException {
        String wrongOtp = "000000"; // Use the same invalid OTP for both platforms

        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(10, mobileNumberField, androidDriver);
                enterMobileNumber(mobileNumber);
                clickElement(ContinueButton);

                typeText(OTPfield.get(0), wrongOtp);
                waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);

            } else {
                waitForElementToAppear(5, mobileNumberField, iosDriver);
                enterMobileNumber(mobileNumber);
                clickElement(mobileNumberField); // This may be redundant unless it triggers something
                clickElement(ContinueButton);

                waitForSeconds(2);
                typeTextCharByChar(OTPfield.get(0), wrongOtp);
//                clickElement(OTPfield.get(0)); // This click might be unnecessary if typing focuses
                waitForElementToAppear(10, ContinueButton, iosDriver);
                clickElement(ContinueButton);
            }

            Reporter.writeLog("Attempted login with wrong OTP: " + wrongOtp);
            waitForSeconds(3);

        } catch (Exception e) {
            Reporter.writeLog("Failed during wrong OTP login attempt: " + e.getMessage());
            throw new RuntimeException("userLoginToEnterWrongOtp failed", e);
        }
    }

    /**
     * Handles OTP entry (mobile and email) during login/registration flow.
     * Fetches OTP using retry logic and enters it for both mobile number and email (if prompted).
     */
    public void EnterOtp(String mobileNumber) throws IOException, InterruptedException {
        waitForSeconds(5);

        try {
            // Mobile OTP flow
            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));


            if (config.getPlatform().equalsIgnoreCase("android")) {
                typeText(OTPfield.get(0), mobileNumberOtp.get());
                waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
            } else {
                typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//                clickElement(OTPfield.get(0)); // optional, in case tap is needed
                waitForElementToAppear(10, ContinueButton, iosDriver);
                clickElement(ContinueButton);
            }

            waitForSeconds(3);

            // Email OTP flow (if prompted again)
            if (!OTPfield.isEmpty()) {
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));

                if (config.getPlatform().equalsIgnoreCase("android")) {
                    typeText(OTPfield.get(0), emailOtp.get());
                    waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                    clickElement(screenOtpContinueBtn);
                } else {
                    typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                    clickElement(OTPfield.get(0));
                    waitForElementToAppear(10, ContinueButton, iosDriver);
                    clickElement(ContinueButton);
                }

                waitForSeconds(3);
            }

            // Handle post-OTP modals or popups
            if (!doNotLocateMe.isEmpty()) {
                clickElement(doNotLocateMe.get(0));
            }

            waitForSeconds(5);

            if (!shopNowCloseBtnElm.isEmpty()) {
                clickElement(shopNowCloseBtnElm.get(0));
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to enter OTP: " + e.getMessage());
            throw new RuntimeException("EnterOtp failed", e);
        }
    }


    /**
     * Verifies that the displayed error message matches the expected text.
     *
     * @param expectedMessage The expected error message string.
     */
    public void VerifyErrorMessage(String expectedMessage) {
        String actualMessage = "";

        try {
            // Attempt to locate the error message by exact text using XPath
            WebElement errorElement = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"" + expectedMessage + "\"]"));
            actualMessage = errorElement.getText();

            Reporter.writeLog("🔍 Actual Error Message: " + actualMessage);
            Assert.assertEquals(actualMessage, expectedMessage, "Error message does not match expected text.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to find or verify error message: " + e.getMessage());
            throw new AssertionError("Error message verification failed.", e);
        }
    }


    /**
     * Adds a delivery address by entering a partial address and selecting the first suggestion.
     */
    public void addDeliveryAddress_() {
        waitForSeconds(5);

        try {
            clickElement(addAddressChevron);
            waitForSeconds(2);

            if (config.getPlatform().equalsIgnoreCase("android")) {
                typeText(enterDeliveryAddress, "15185 Preston Rd");
            } else {
                typeText(enterDeliveryAddress, "Preston Rd");
            }

            waitForSeconds(5); // Wait for suggestions to populate
            clickElement(firstAddress);
            clickElement(confirmAddressBtn);

            Reporter.writeLog("Delivery address added successfully.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to add delivery address: " + e.getMessage());
            throw new RuntimeException("addDeliveryAddress_ failed", e);
        }
    }

    /**
     * Handles the "Don't Locate Me" tap during location prompt flow.
     */
    public void tapsOnDontLocateMe() {
        try {
            if (!whatsYourLocationText.isEmpty()) {
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    clickElement(doNotLocateMe.get(0));
                } else {
                    if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                        clickElement(screenOtpContinueBtn);
                        waitForSeconds(3);
                    } else {
                        clickElement(doNotLocateMe.get(0));
                    }
                }
            } else {
                Reporter.writeLog("ℹ️ Location prompt is not displayed. Skipping 'Don't Locate Me' action.");
            }

            waitForSeconds(10);
            Reporter.writeLog("'Do not Locate Me' flow executed.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to tap 'Don't Locate Me': " + e.getMessage());
            throw new RuntimeException("tapsOnDo ntLocateMe() failed", e);
        }
    }


    /**
     * Verify Do you have a Referral Code? text
     */
    /**
     * Verifies the referral code section is displayed.
     */
    public void verifyReferralCodeSection() {
        try {
            waitForElementToAppear(10, referralCodeText);
            Assert.assertTrue(referralCodeText.isDisplayed(), "Referral code section is not displayed.");
            Reporter.writeLog(" Referral code section is visible.");
        } catch (Exception e) {
            throw new RuntimeException(" Referral code section assertion failed", e);
        }
    }

    /**
     * Clicks the 'Yes' button in the referral code prompt.
     */
    public void UserClickOnYesButton() {
        waitForElementToAppear(10, referralCodeYesButton);
        clickElement(referralCodeYesButton);
        Reporter.writeLog(" Clicked 'Yes' on referral prompt.");
    }

    /**
     * Verifies the 'You're all set!' text is visible.
     */
    public void verifyYouAllSetText() {
        waitForSeconds(2);
        waitForElementToAppear(10, youAreAllSetText);
        Assert.assertTrue(youAreAllSetText.isDisplayed(), "'You're all set!' text is not displayed.");
        Reporter.writeLog(" 'You're all set!' message is visible.");
        clickElement(whatsAReferralCode);
        waitForSeconds(2);
        waitForElementToAppear(5, closeButtonOnHowItWorksPop);
//        scrollDown();
//        scrollDown();
//        waitForSeconds(3);
//        scrollUp();
//        isTextDisplayedOnScreen("Refer a Friend Program");
//        isTextDisplayedOnScreen("How it works");
//        isTextDisplayedOnScreen("What is the Refer-a-Friend program");
        clickElement(closeButtonOnHowItWorksPop);
        waitForSeconds(2);
        waitForElementToAppear(5, whatsAReferralCode);
    }

    /**
     * Enters the given referral code.
     * //     * @param referralCode The referral code to input.
     */

    public void userEnterTheReferralCode(String refCodeVariable) {
        clickElement(referralCodeTextField);
        waitForSeconds(5);
        String referralCode = "RuntimeReferralCode".equalsIgnoreCase(refCodeVariable) ? RunTimeData.getData("RuntimeReferralCode", String.class) : refCodeVariable;
        typeText(referralCodeTextField, referralCode);
        Reporter.writeLog(" Referral Code entered: " + referralCode);
    }

    public void handleLocationPopupAfterLaunch() {
        IOSDriver driver = DriverManager.getIOSdDriver();

//         Existing popup handler (could be a generic accept/dismiss)
        Drivers.acceptIOSAllowPopup(driver);

        // Additional direct tap on "Don't Allow" for safety
        acceptIOSAllowPopup(driver);
    }

    /**
     * Taps on the Apply button for referral code.
     */
    public void userTapsOnApplyButton() {
        clickElement(youAreAllSetText);
        waitForElementToAppear(10, applyButton);
        clickElement(applyButton);
        Reporter.writeLog(" Clicked Apply button for referral code.");
        waitForSeconds(5);
    }

    /**
     * Verifies that the congratulatory screen appears.
     */
    public void verifyCongratulationPage() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WaitUtils.waitForElementToAppear(25, CongratulationsText, androidDriver);
            Assert.assertTrue(CongratulationsText.isDisplayed(), "'Congratulations' text is not displayed.");
        } else {
            WaitUtils.waitForElementToAppear(25, youJustGotText, iosDriver);
        }
        Reporter.writeLog(" Referral code applied successfully.");
    }

    /**
     * Verifies the breakdown message after referral code success.
     */
    public void verifyYouJustGotOffYourFirstOrder() {
        Assert.assertTrue(youJustGotText.isDisplayed(), "'You just got' text is not displayed.");
        Assert.assertTrue(offText.isDisplayed(), "'Off' text is not displayed.");
        Assert.assertTrue(onYourFirstOrderText.isDisplayed(), "'On your first order' text is not displayed.");
        Reporter.writeLog(" Referral discount message verified.");
    }

    /**
     * Taps on the 'Start Shopping' button.
     */
    public void userClickOnStartShopping() {
        clickElement(startShopping);
        waitForSeconds(4);
        Reporter.writeLog(" Clicked on 'Start Shopping'.");
    }

    /**
     * Clicks the user profile to go to the account details screen.
     */
    public void clickOnTheUserProfileToGoToTheAccountDetails() {
        clickElement(accountDetails);
        Reporter.writeLog("✅ Navigated to Account Details from user profile.");
    }

    /**
     * Logs in using the mobile number and continues after entering OTP.
     * Handles both Android and iOS flows.
     */
    public void loginUsingNumAndClickOnContinue(String mobileNumber) throws IOException, InterruptedException {
        waitForElementToAppear(10, mobileNumberField, androidDriver);
        enterMobileNumber(mobileNumber);
        clickElement(ContinueButton);
        waitForSeconds(6);

        mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
        String otp = mobileNumberOtp.get();
        Reporter.writeLog("OTP fetched: " + otp);

        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfield.get(0), otp);
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);
        } else {
//            typeText(OTPfield.get(0), otp);
//            clickElement(OTPfield.get(0)); // Optional: to trigger keyboard hide or focus shift
            typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
            // Wait for ContinueButton to be refreshed/clickable
            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(5));
            wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(ContinueButton)));
            clickElement(ContinueButton);
            waitForSeconds(3);
        }
    }

    /**
     * Taps on "Didn't get a code?" link on the OTP screen.
     */
    public void tapsOnDidnTGetACode() {
        try {
            clickElement(ClickOnDidntGetCode);
            Reporter.writeLog("Tapped on 'Didn't get a code?'.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on 'Didn't get a code?': " + e.getMessage());
            throw new RuntimeException("Failed to click 'Didn't get a code?'", e);
        }
    }

    /**
     * Clicks on the "Email me the code" option in the OTP popup.
     */
    public void GetAPopupOptionSayingEmailTheCode() {
        try {
            clickElement(emailNewCode);
            Reporter.writeLog("✅ Clicked on 'Email me the code' option.");
        } catch (Exception e) {
            Reporter.writeLog("❌ Failed to click on 'Email me the code': " + e.getMessage());
            throw new RuntimeException("Unable to interact with 'Email me the code' option.", e);
        }
    }

    /**
     * Fetches and enters the email OTP, then submits it.
     * Handles both Android and iOS platforms.
     *
     * @param mobileNumber The mobile number used to fetch the OTP
     */
    public void enterEmailOtpAndSubmit(String mobileNumber) throws IOException, InterruptedException {
        String otp;
        try {
            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
            otp = emailOtp.get();
            Reporter.writeLog("✅ Email OTP fetched: " + otp);
        } catch (Exception e) {
            Reporter.writeLog("❌ Failed to fetch email OTP: " + e.getMessage());
            throw new RuntimeException("OTP fetch failed", e);
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(OTPfield.get(0), androidDriver);
            typeText(OTPfield.get(0), otp);
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
        } else {
            waitForSeconds(3);
            waitForElementToAppear(OTPfield.get(0), iosDriver);
//            typeText(OTPfield.get(0), otp);
//            clickElement(OTPfield.get(0));  // May trigger validation
            typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
            clickElement(ContinueButton);
        }

        if (!doNotLocateMe.isEmpty()) {
            clickElement(doNotLocateMe.get(0));
        }

        if (!shopNowCloseBtnElm.isEmpty()) {
            clickElement(shopNowCloseBtnElm.get(0));
        }
    }


    public void clickOnDoNotLocateMe() {
        if (!doNotLocateMe.isEmpty()) {
            clickElement(doNotLocateMe.get(0));
        }

        if (!doNotLocateMeContinueButton.isEmpty()) {
            clickElement(doNotLocateMeContinueButton.get(0));
        }
    }

    /**
     * Unlocks the account (if needed), enters the mobile number, and clicks the Continue button.
     *
     * @param mobileNumber The user's mobile number to enter.
     * @throws IOException if unlocking the account or UI interaction fails.
     */
    public void EnterMobileNumberAndContinue(String mobileNumber) throws IOException {
        try {
            // Step 1: Unlock the account (backend or API pre-condition)
            response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
            if (response.get().getStatusCode() == 423) {
                consumerAppAPIHandler.unlockAccount(mobileNumber);
            }
//            unlockAccount(mobileNumber);
            Reporter.writeLog("Account unlocked for mobile number: " + mobileNumber);

            // Step 2: Enter mobile number into the UI field
            enterMobileNumber(mobileNumber);
            Reporter.writeLog("Entered mobile number: " + mobileNumber);

            // Step 3: Wait for and click the "Continue" button
            waitForElementToAppear(5, ContinueButton);
            clickElement(ContinueButton);
            Reporter.writeLog("Clicked on Continue button.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to enter mobile number and continue: " + e.getMessage());
            throw new RuntimeException("Error in EnterMobileNumberAndContinue", e);
        }
    }

    public void ValidateOtpPage() {
        waitForSeconds(4);
        waitForElementToAppear(10, OTPfield.get(0));
        Assert.assertTrue(OTPfield.get(0).isDisplayed(), "OTP Field is not displayed");
        Reporter.writeLog("OTP Field is displayed");
    }

    public void ClickOnDintGetCode() {
        Didnt_Get_A_Code.click();
        waitForSeconds(2);
    }

    public void ValidateDidntGetCodePopup() {
        Assert.assertTrue(textCodeButton.isDisplayed());
        Assert.assertTrue(callWithCodeButton.isDisplayed());
    }

    public void TapsOnTextCode() {
        clickElement(textCodeButton);
        waitForSeconds(2);
    }

    public void ValidateRequestAgainInSecsText() {
        waitForSeconds(2);
        waitForElementToAppear(4, requestAgainSecsCode);
        Assert.assertTrue(requestAgainSecsCode.isDisplayed());
    }

    public void EnterResendMobileOtp(String mobileNumber) throws IOException, InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
//            mobileNumberOtp.set(consumerAppAPIHandler.getMobileOtp(mobileNumber));
            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            if (!OTPfield.isEmpty()) {
//                emailOtp.set(consumerAppAPIHandler.getEmailOtp(mobileNumber));
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeText(OTPfield.get(0), emailOtp.get());
                WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            }
        } else {
//            mobileNumberOtp.set(consumerAppAPIHandler.getMobileOtp(mobileNumber));
            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
            clickElement(ContinueButton);
            waitForSeconds(3);

            if (!OTPfield.isEmpty()) {
//                emailOtp.set(consumerAppAPIHandler.getEmailOtp(mobileNumber));
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                clickElement(OTPfield.get(0));
                WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
                clickElement(ContinueButton);
                waitForSeconds(3);
            }
        }

        if (!whatsYourLocationText.isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(doNotLocateMe.get(0));
            } else {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                } else {
                    clickElement(doNotLocateMe.get(0));
                }
            }
        }

        waitForSeconds(5);

        if (!shopNowCloseBtnElm.isEmpty()) {
            clickElement(shopNowCloseBtnElm.get(0));
        }

        // Clear ThreadLocals to prevent memory leaks
        mobileNumberOtp.remove();
        emailOtp.remove();
    }

    public void UserEntersMobileOTP(String mobileNumber) throws IOException, InterruptedException {
        waitForSeconds(5);
        mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));

        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);
        } else {
            typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//            clickElement(OTPfield.get(0));
            clickElement(verifyAccountText);
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);
        }

    }

    public void VerifyEmailAddressScreen() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(For_additional_verification_enter_the_one_time_code_text.isDisplayed());
            Assert.assertTrue(emailAddressText.isDisplayed());
        } else {
            Assert.assertTrue(For_additional_verification_enter_the_one_time_code_text.isDisplayed());
        }
    }

    public void ClickOnBackButton() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(backButton);
            waitForSeconds(4);
        } else {

            WebElement backButton = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Back']"));
            clickElement(backButton);
            waitForSeconds(4);
        }
    }

    public void verifyEnterMobileNumberScreen() {
        if (!enterMobileNumberText.isEmpty()) {
            Assert.assertTrue(enterMobileNumberText.get(0).isDisplayed());
        } else {
            Assert.assertTrue(verifyAccountText.isDisplayed());
        }
    }

    public void enterIncorrectOTP(String incorrectOTP) {
        typeText(OTPfield.get(0), incorrectOTP);
        waitForSeconds(2);
        clickElement(OTPfield.get(0));
        clickElement(screenOtpContinueBtn);
        waitForSeconds(3);
    }


    public void RegistrationFlowiOS(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        waitForElementToAppear(10, mobileNumberField, iosDriver);
        enterMobileNumber(mobileNumber);
        clickElement(mobileNumberField);
        clickElement(ContinueButton);
        waitForSeconds(10);
        mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
        waitForSeconds(5);
        typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//        clickElement(verifyAccountText);
        WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
        waitForSeconds(5);
        clickElement(screenOtpContinueBtn);
        waitForSeconds(4);


        if (!getWebElements("New device detected").isEmpty()) {
            Reporter.writeLog("User is already registered on " + mobileNumber);
            mobileNumberOtp.remove();
            emailOtp.remove();
            return;
        }
        if (enterEmailScreen_HeaderTxt.get(0).isDisplayed()) {
            Reporter.writeLog("user is not registered. Continuing with the registration process");
            waitForSeconds(3);
            enterEmailId(email);
            WaitUtils.waitForElementToAppear(15, ContinueButton, iosDriver);
            clickElement(ContinueButton);
            waitForSeconds(3);

            if (!getWebElements("Account locked: too many login attempts.").isEmpty()) {
                Reporter.writeLog("Account locked: too many login attempts for " + mobileNumber);
                mobileNumberOtp.remove();
                emailOtp.remove();
                return;
            }

            WaitUtils.waitForElementToAppear(10, OTPfield.get(0), iosDriver);
            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
            typeTextCharByChar(OTPfield.get(0), emailOtp.get());
            clickElement(verifyEmailText);
            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            if (!getWebElements("That email’s already in use").isEmpty() || !getWebElements(" already in use").isEmpty()) {
                if (!contactSupport.isEmpty()) {
                    Reporter.writeLog(email + " email is already in use. Please contact Support for assistance or sign in with existing number.");
                    mobileNumberOtp.remove();
                    emailOtp.remove();
                    return;
                } else if (!changeEmailElement.isEmpty()) {
                    Reporter.writeLog(email + " email is already in use.");
                    if (changeEmail != null && !changeEmail.isBlank()) {
                        Reporter.writeLog("Changing the email from " + email + " to " + changeEmail + " and proceeding with the registration process.");
                        clickElement(changeEmailElement.get(0));
                        waitForSeconds(4);
                        if (!enterEmailScreen_HeaderTxt.isEmpty()) {
                            emailField.clear();
                            enterEmailId(changeEmail);
                            WaitUtils.waitForElementToAppear(15, ContinueButton, iosDriver);
                            clickElement(ContinueButton);
                            waitForSeconds(3);
                            WaitUtils.waitForElementToAppear(10, OTPfield.get(0), iosDriver);
                            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                            typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                            clickElement(OTPfield.get(0));
                            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
                            clickElement(screenOtpContinueBtn);
                            waitForSeconds(3);
                        }
                    } else {
                        Reporter.writeLog(email + " email is already in use and no other email is provided to update.");
                        mobileNumberOtp.remove();
                        emailOtp.remove();
                        return;
                    }
                }
            }

            enterFirstName(firstName);
            enterLastName(lastName);
            clickElement(ContinueButton);
            waitForSeconds(2);

            if (country.equalsIgnoreCase("US")) {
                enterUnitedStatesZipCode(zipCode);
            } else if (country.equalsIgnoreCase("Canada")) {
                enterCanadaZipCode(zipCode);
            }

            clickElement(ContinueButton);
            waitForSeconds(15);
            // === Step 2: Handle location permission popup
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }

            if (!whatsYourLocation.isEmpty()) {
                continueOnHomePage.get(0).click();
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    acceptIOSAllowPopup(iosDriver);
                }
            }
        }

        mobileNumberOtp.remove();
        emailOtp.remove();
    }

    public void UserRegisterTheNewUser(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        waitForSeconds(5);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            RegistrationFlowAndroid(mobileNumber, email, firstName, lastName, country, zipCode, changeEmail);
        } else {
            RegistrationFlowiOS(mobileNumber, email, firstName, lastName, country, zipCode, changeEmail);
        }
        Reporter.writeLog(" User is registered with details:" + mobileNumber + email + firstName + lastName + country + zipCode + changeEmail);
    }

    public void registerTheNewUserWithInvalidZipCode(String mobileNumber, String email, String firstName, String lastName, String invalidZipCode) throws IOException, InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            enterMobileNumber(mobileNumber);
            clickElement(ContinueButton);

            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            enterEmailId(email);
            waitForSeconds(3);
            clickElement(ContinueButton);

            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
            typeText(OTPfield.get(0), emailOtp.get());
            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            enterFirstName(firstName);
            enterLastName(lastName);
            clickElement(ContinueButton);
            enterUnitedStatesZipCode(invalidZipCode);

        } else {
            enterMobileNumber(mobileNumber);
            clickElement(ContinueButton);
            waitForSeconds(10);
            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            enterEmailId(email);
            waitForSeconds(10);
            clickElement(ContinueButton);
            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
            typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            enterFirstName(firstName);
            enterLastName(lastName);
            clickElement(ContinueButton);

            zipCodeUnitedStatesField.sendKeys(invalidZipCode);
            waitForSeconds(2);
            zipCodeUnitedStatesField.clear();
        }

        mobileNumberOtp.remove();
        emailOtp.remove();
    }

    public void registerTheNewUserWithInvalidZipCodeOnQABuild(String mobileNumber, String email, String firstName, String lastName, String invalidZipCode) throws IOException, InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            enterMobileNumber(mobileNumber);
            clickElement(ContinueButton);

            typeText(OTPfieldQA.get(0), "911000");
            clickElement(OTPfieldQA.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            enterEmailId(email);
            waitForSeconds(3);
            clickElement(ContinueButton);
            typeText(OTPfieldQA.get(0), "911000");
            clickElement(OTPfieldQA.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            enterFirstName(firstName);
            enterLastName(lastName);
            clickElement(ContinueButton);
            enterUnitedStatesZipCode(invalidZipCode);

        } else {
            enterMobileNumber(mobileNumber);
            clickElement(ContinueButton);
            waitForSeconds(10);
            typeText(OTPfieldQA.get(0), "911000");
            clickElement(OTPfieldQA.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            enterEmailId(email);
            waitForSeconds(10);
            clickElement(ContinueButton);
            typeText(OTPfieldQA.get(0), "911000");
            clickElement(OTPfieldQA.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);
            enterFirstName(firstName);
            enterLastName(lastName);
            clickElement(ContinueButton);

            zipCodeUnitedStatesField.sendKeys(invalidZipCode);
            waitForSeconds(2);
            zipCodeUnitedStatesField.clear();
        }
    }

    public void tapsOnDontLocateMeAndNoThanksStartShopping() {
        if (!whatsYourLocationText.isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(doNotLocateMe.get(0));
            } else {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                } else {
                    clickElement(doNotLocateMe.get(0));
                }
            }
        }
        waitForSeconds(3);
        if (!getWebElements("Do you have a Referral Code ?").isEmpty()) {
            clickElement(noThanksStartShopping);
            waitForSeconds(3);
        }
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }
            if(!orders.isEmpty() && orders.get(0).isDisplayed()){
                waitForSeconds(2);
                clickElement(orders.get(0));
            }}
    }

    public void popupsHandled() {
        if (!whatsYourLocationText.isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(doNotLocateMe.get(0));
            } else {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                } else {
                    clickElement(doNotLocateMe.get(0));
                }
            }
        }
        waitForSeconds(50);
        if (!getWebElements("Do you have a Referral Code ?").isEmpty()) {
            clickElement(noThanksStartShopping);
            waitForSeconds(3);
        }
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }
            waitForSeconds(2);
        }
        waitForSeconds(5);
    }

    public void userLoginSuccessfully(String mobileNumber) throws IOException, InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WaitUtils.waitForElementToAppear(5, mobileNumberField, androidDriver);
            enterMobileNumber(mobileNumber);
            clickElement(ContinueButton);

            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            if (!OTPfield.isEmpty()) {
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeText(OTPfield.get(0), emailOtp.get());
                clickElement(OTPfield.get(0));
                WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            }
        } else {
            WaitUtils.waitForElementToAppear(5, mobileNumberField, iosDriver);
            enterMobileNumber(mobileNumber);
            clickElement(mobileNumberField);
            clickElement(ContinueButton);

            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
            clickElement(ContinueButton);
            waitForSeconds(3);

            if (!OTPfield.isEmpty()) {
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                clickElement(OTPfield.get(0));
                WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
                clickElement(ContinueButton);
                waitForSeconds(3);
            }
        }

        if (!whatsYourLocationText.isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(doNotLocateMe.get(0));
            } else {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                } else {
                    clickElement(doNotLocateMe.get(0));
                }
            }
        }
        waitForSeconds(5);

        if (!shopNowCloseBtnElm.isEmpty()) {
            clickElement(shopNowCloseBtnElm.get(0));
        }

        // Remove ThreadLocal values to prevent memory leaks
        mobileNumberOtp.remove();
        emailOtp.remove();
    }
//Saranya

    /*
    Error message - "Enter valid mobile number phone." text is not available in Dom.
    So validating it is not redirecting to OTP Page still on Enter mobile number page
     */
    public void verifyErrorMessageForInvalidMobileNumber() {
        clickElement(enterMobileNumberText.get(0));
        Assert.assertTrue(enterMobileNumberText.get(0).isDisplayed(), "Invalid mobile number error message is not displayed");
        Reporter.writeLog(enterMobileNumberText.get(0).getText() + " text is not displayed");
    }

    public void tapOnSigninOrRegisterFromGuestUser() {
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            waitForElementToAppear(5,signInorRegisterGuest7Now);
            clickElement(signInorRegisterGuest7Now);
        } else {
            waitForElementToAppear(5,SignInorRegisterGuest);
            clickElement(SignInorRegisterGuest);
        }
    }

    public void clickOnSendNewCode() {
        clickElement(sendNewCode);
    }

    public void clickOnCreateNewAccountFromSendNewCode() {
        clickElement(createNewAccountFromSendNewCode);
    }

    public void clickOnCreateNewAccountFromRemoveMobNumScreen() {
        Assert.assertTrue(removeMobNum.isDisplayed());
        Reporter.writeLog("Remove Mobile Number? Text is Displayed");
        clickElement(createNewAccountFromRemoveMobNum);
        waitForSeconds(2);
        Assert.assertTrue(mobileNumberField.isDisplayed());
        Reporter.writeLog("Mobile Number Field is Displayed");
    }


    public void OTPfieldclear() {

        OTPfield.clear();
    }

    public void enterOtpandContinue(String number) {
        otpNumber.set(number);
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(OTPfield.get(0), androidDriver);
                clickElement(OTPfield.get(0));
                typeText(OTPfield.get(0), otpNumber.get());
                WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            } else {
                waitForElementToAppear(OTPfield.get(0), iosDriver);
                clickElement(OTPfield.get(0));
                typeText(OTPfield.get(0), otpNumber.get());
                //clickElement(Verify_Account); // as in original code
                clickElement(OTPfield.get(0));
                waitForElementToAppear(10, ContinueButton, iosDriver);
                clickElement(ContinueButton);
                waitForSeconds(10);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void userenterOtpandContinue(String number) {
        otpNumber.set(number);
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(OTPfield.get(0), androidDriver);
                clickElement(OTPfield.get(0));
                typeText(OTPfield.get(0), otpNumber.get());
                WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            } else {
                WaitUtils.waitForElementToAppear(20, OTPfield.get(0), iosDriver);
                waitForElementToAppear(OTPfield.get(0), iosDriver);
                clickElement(OTPfield.get(0));
                typeTextCharByChar(OTPfield.get(0), otpNumber.get());
//                clickElement(OTPfield.get(0));
                WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void verify_Login_Failed_popUp() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertEquals(Login_Failed_popUp.getText(), "Login Failed");
            Assert.assertEquals(Login_Failed_popUp_Contact_Support.getText(), "Contact Support");
            Reporter.writeLog("Login Failed Displayed");

        } else {
            Assert.assertEquals(Login_Failed_popUp.getText(), "Login Failed");
            Assert.assertEquals(Login_Failed_popUp_Contact_Support.getText(), "Contact Support");
            Reporter.writeLog("Login Failed Displayed");
        }
    }

    public void TapsOnCallWithCode() {
        clickElement(callWithCodeButton);
    }

    public void clickContinue() {
        clickElement(ContinueButton);
        Reporter.writeLog("user clicked on continue button");
    }

    public void landingPageVerification() {
        if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
            clickElement(locationPopUp.get(0));
        }
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Drivers.acceptIOSAllowPopup(DriverManager.getIOSdDriver());
        }
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            Assert.assertTrue(signInorRegister7Now.isDisplayed());
            Reporter.writeLog("SignInOrRegisterButton is Displayed");
            Assert.assertTrue(continueAsGuest7Now.isDisplayed());
            Reporter.writeLog("Continue As a Guest button is Displayed");
        } else {
            Assert.assertTrue(SignInorRegister.isDisplayed());
            Reporter.writeLog("SignInOrRegisterButton is Displayed");
            Assert.assertTrue(continueAsGuest.isDisplayed());
            Reporter.writeLog("Continue As a Guest button is Displayed");
        }
    }

    public void isContinueButtonNotDispalyed(String notDisplayed) {
        if (notDisplayed.equalsIgnoreCase("not displayed")) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Assert.assertTrue(getWebElements("Continue").isEmpty());
            } else {
                Assert.assertFalse(getWebElements("Continue").isEmpty());
            }
        } else {
            Assert.assertFalse(getWebElements("Continue").isEmpty());
        }
    }

    public void enterPartialOTP() {
        String partialOTP = "123";
        typeText(OTPfield.get(0), partialOTP);
    }

    public void verifyEmailOTPScreen(String screenName, String mobileNumber) throws IOException, InterruptedException {
        if (screenName.equalsIgnoreCase("email OTP")) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeText(OTPfield.get(0), emailOtp.get());
                clickElement(OTPfield.get(0));
            } else {
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                clickElement(OTPfield.get(0));
            }
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Assert.assertTrue(ClickOnDidntGetCode.isDisplayed());
                Reporter.writeLog("Did not get code text displayed");
            } else {
                Assert.assertTrue(ClickOnDidntGetCode.isDisplayed());
                Reporter.writeLog("Did not get code text displayed");
            }
            isContinueButtonNotDispalyed("displayed");
            Reporter.writeLog("Continue button displayed");
        }
        if (screenName.equalsIgnoreCase("verify account")) {
            Assert.assertTrue(getWebElement("Verify Account").isDisplayed());
            Assert.assertTrue(ClickOnDidntGetCode.isDisplayed());
        }
    }

    public void verifyWelcomeScreen() {
        signInOrRegisterButtonIsVisible();
        Reporter.writeLog("Sign In or Register button is displayed");
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            Assert.assertTrue(continueAsGuest7Now.isDisplayed());
            Reporter.writeLog("Continue as guest button is displayed");
        } else {
            Assert.assertTrue(continueAsGuest.isDisplayed());
            Reporter.writeLog("Continue as guest button is displayed");
        }
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(androidDriver.findElement(By.xpath("//android.widget.TextView[@text=concat('By continuing you agree to 7-Eleven',\"'\",'s')]")).isDisplayed());
        } else {
            Assert.assertTrue(iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"By continuing, you agree to 7-Eleven’s\"]")).isDisplayed());
        }
        Assert.assertTrue(getWebElement("Privacy Policy").isDisplayed());
        Assert.assertTrue(getWebElement("Terms of Use").isDisplayed());
        Reporter.writeLog("Privacy policy  and terms of use  displayed");
    }

    public void enterRandomEmailId() {
        String baseEmail = "testuser@gmail.com";
        String timestamp = String.valueOf(System.currentTimeMillis());
        uniqueEmail = baseEmail.replace("@", "time" + timestamp + "@");
        typeText(emailTextField, uniqueEmail);
    }


    public void clickContactSupport() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(contactsupport);
            waitForSeconds(4);
        } else {
            WebElement contactsupport = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Contact Support']"));
            clickElement(contactsupport);
            waitForSeconds(4);
        }
    }

    public void userLogintoupdate(String mobileNumber) throws IOException, InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(10, mobileNumberField, androidDriver);
            enterMobileNumber(mobileNumber);
            clickElement(ContinueButton);
        } else {
            waitForElementToAppear(10, mobileNumberField, iosDriver);
            enterMobileNumber(mobileNumber);
            clickElement(mobileNumberField);
            clickElement(ContinueButton);
        }
    }

    public void ClickonEmailcode() {
        clickElement(ClickOnEmailCode_1);
    }


    public void verifyMobileOtpScreen(String phoneNumber) {
        waitForSeconds(10);
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);

            Assert.assertTrue(verifyAccountText.isDisplayed());
            Assert.assertTrue(oneTimeCodeText.isDisplayed());
            String formattedPhoneNumber = PhoneNumberFormatter(phoneNumber);
            WebElement mobileNumber = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + formattedPhoneNumber + "']"));
            Assert.assertTrue(mobileNumber.isDisplayed());

        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
            Assert.assertTrue(verifyAccountText.isDisplayed());
            String formattedPhoneNumber = PhoneNumberFormatter(phoneNumber);
            String accessibilityId = "Enter the one time code we sent to \n" + formattedPhoneNumber;
            WebElement mobileNumber = iosDriver.findElement(AppiumBy.accessibilityId(accessibilityId));
            Assert.assertTrue(mobileNumber.isDisplayed());
        }


    }

    public void verifyWrongMobileOtpScreen(String phoneNumber) {
        Assert.assertTrue(verifyAccountText.isDisplayed());
        Assert.assertTrue(oneTimeCodeText.isDisplayed());
        String formattedPhoneNumber = PhoneNumberFormatter(phoneNumber);
        WebElement mobileNumber = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + formattedPhoneNumber + "')]"));
        Assert.assertTrue(mobileNumber.isDisplayed());
        Assert.assertTrue(sendNewCode.isDisplayed());
        //Assert.assertFalse(screenOtpContinueBtn.isDisplayed());
    }

    public void verifyWrongEmailOtpScreen(String email) {
        Assert.assertTrue(newDeviceDetected.isDisplayed());
        Assert.assertTrue(emailOneTimeCode.isDisplayed());
        String formattedEmail = maskEmail(email);
        WebElement otpEmail = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + formattedEmail + "')]"));
        Assert.assertTrue(otpEmail.isDisplayed());
        Assert.assertTrue(sendNewCode.isDisplayed());
    }

    public void verifyWrongEmailOtpScreenWhileRegistration(String email) {
        Assert.assertTrue(verifyEmailText.isDisplayed());
        Assert.assertTrue(oneTimeCodeText.isDisplayed());
        WebElement otpEmail = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + email + "']"));
        Assert.assertTrue(otpEmail.isDisplayed());
        Assert.assertTrue(sendNewCode.isDisplayed());
    }

    public void verifyWhatsYourEmailScreen() {
        Assert.assertTrue(!enterEmailScreen_HeaderTxt.isEmpty());
    }

    public void verifyWhatsYourNameScreen() {
        Assert.assertTrue(firstNameField.isDisplayed());
    }

    public void verifyAccountDetails(String mobileNumber, String email, String firstName, String lastName, String ZipCode) {
        waitForSeconds(2);
        String formattedName = firstName + " " + lastName;
        Assert.assertEquals(nameOnAccountDetails.getText(), formattedName, "Name text does not match!");
        String formattedmobileNumber = PhoneNumberFormatter(mobileNumber);
        formattedmobileNumber = "+1 " + formattedmobileNumber;
        Assert.assertEquals(phoneOnAccountDetails.getText(), formattedmobileNumber, "Name text does not match!");
        Assert.assertEquals(emailOnAccountDetails.getText(), email, "Name text does not match!");
        Assert.assertEquals(zipCodeOnAccountDetails.getText(), ZipCode, "Name text does not match!");
    }

    public void navigateToAccountDetails() {
        String appName = config.getAppName().toLowerCase();
        if (appName.equals("7eleven") || appName.equals("speedway")) {
            clickElement(homeTab);
            waitForElementToAppear(10, clickOnProfile);
            clickElement(clickOnProfile);
            waitForSeconds(3);
        } else {
            clickElement(userProfileWithoutAddingAddress);
        }
        clickElement(accountDetails);
    }

    /**
     * Enters a mobile number, fetches the OTP, types it into the UI, and waits for the continue button to appear.
     * This method does not click the continue button.
     *
     * @param mobileNumber The mobile number to use for login and OTP fetching.
     * @throws IOException          If OTP retrieval fails.
     * @throws InterruptedException If thread sleep is interrupted.
     */
    public void enterMobileOtpAndWaitForContinueButton(String mobileNumber) throws IOException, InterruptedException {
        // Step 1: Enter mobile number and click "Continue"
        enterMobileNumber(mobileNumber);
        clickElement(ContinueButton);

        try {
            // Step 2: Platform-specific OTP handling
            if (config.getPlatform().equalsIgnoreCase("android")) {
                // Fetch OTP using API
                mobileNumberOtp.set(consumerAppAPIHandler.getMobileOtp(mobileNumber));
                // Type OTP into the first OTP field
                typeText(OTPfield.get(0), mobileNumberOtp.get());
                // Wait for Continue button to appear
                waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            } else {
                mobileNumberOtp.set(consumerAppAPIHandler.getMobileOtp(mobileNumber));
                typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//                clickElement(OTPfield.get(0));  // May trigger focus or keyboard on iOS
                waitForElementToAppear(10, ContinueButton, iosDriver);
            }

            waitForSeconds(3);  // Let UI settle

        } catch (Exception e) {
            Reporter.writeLog("Exception while entering mobile OTP: " + e.getMessage());
            throw new RuntimeException("Failed to complete mobile OTP entry", e);
        }
    }


    public void verifyAccountScreen() {

        Assert.assertTrue(ClickOnDidntGetCode.isDisplayed());
        Reporter.writeLog("DidntGetCode is displayed");

        Assert.assertTrue(ContinueButton.isDisplayed());
        Reporter.writeLog("ContinueButton is displayed");
        Assert.assertTrue(VerifyPopulatedTextDescription.isDisplayed());
        Reporter.writeLog("VerifyPopulatedTextDescription is displayed");

        Assert.assertTrue(VerifyPopulatedText.isDisplayed());
        Reporter.writeLog("VerifyPopulatedText is displayed");

    }

    public void enterWrongEmailOtpAndSubmit(String mobileNumber) throws IOException, InterruptedException {
        String wrongOtp = "000000"; // Safe hardcoded invalid OTP
        Reporter.writeLog("Using wrong OTP: " + wrongOtp);

        if (config.getPlatform().equalsIgnoreCase("android")) {
            String realOtp = consumerAppAPIHandler.getEmailOtp(mobileNumber);
            Reporter.writeLog("Real OTP (not using): " + realOtp);

            if (OTPfield == null || OTPfield.isEmpty() || OTPfield.get(0) == null) {
                Assert.fail("OTP field is not available on Android");
            }

            waitForElementToAppear(OTPfield.get(0), androidDriver);
            Reporter.writeLog("Typing into OTP field...");
            typeText(OTPfield.get(0), wrongOtp);

            waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

        } else {
            String realOtp = consumerAppAPIHandler.getEmailOtp(mobileNumber);
            Reporter.writeLog("Real OTP (not using): " + realOtp);

            if (OTPfield == null || OTPfield.isEmpty() || OTPfield.get(0) == null) {
                Assert.fail("OTP field is not available on iOS");
            }

            waitForElementToAppear(OTPfield.get(0), iosDriver);
            typeText(OTPfield.get(0), wrongOtp);
            clickElement(OTPfield.get(0));

            waitForElementToAppear(10, ContinueButton, iosDriver);
            clickElement(ContinueButton);
            waitForSeconds(3);
        }
    }


    public void verifyErrorMessageInOTPScreen() {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(VerifyErrorMessageInOTPCodeScreen.isDisplayed());
            Reporter.writeLog("Error message is displayed");

        } else {
            Assert.assertTrue(VerifyPopulatedTextDescription.isDisplayed());
            Reporter.writeLog("Verify email is displayed");

            Assert.assertTrue(VerifyPopulatedText.isDisplayed());
            Reporter.writeLog("VerifyPopulatedText is displayed");
            Assert.assertTrue(ClickOnSendNewCode.isDisplayed());
            Reporter.writeLog("SendNewCode is displayed");

        }

    }

    public void tapOnSendNewCodeLink() {

        clickElement(ClickOnSendNewCode);
    }

    public void clickOnEmailNewCode() {
        waitForElementToAppear(2, emailNewCode);
        clickElement(emailNewCode);
    }

    public void appShouldNavigateToEmailOTPCodeScreen() {
        Assert.assertTrue(VerifyOTPCodeScreen.isDisplayed());
        Reporter.writeLog("Navigated to OTP Code Screen");
    }

    public void enterInvalidEmailIdAndClickOnContinue(String email) {
        enterEmailId(email);
        clickElement(ContinueButton);
    }


    public void neverReceivedOTPMessageInTheEmail() {
        Assert.assertTrue(VerifyOTPCodeScreen.isDisplayed());
        Reporter.writeLog("didn't received otp for invalid/blocked email ");
    }

    public void reenterRandomEmailId() {
        String baseEmail = "testuser@gmail.com";
        String timestamp = String.valueOf(System.currentTimeMillis());
        uniqueEmail = baseEmail.replace("@", "time" + timestamp + "@");
        doClear(editEmailAddress);
        typeText(editEmailAddress, uniqueEmail);
    }

    public String returnRandomMailId() {
        String baseEmail = "testuser@gmail.com";
        String timestamp = String.valueOf(System.currentTimeMillis());
        uniqueEmail = baseEmail.replace("@", "time" + timestamp + "@");
        return uniqueEmail;
    }

    public void verifySendNewCode() {
        Assert.assertTrue(sendNewCodeText.isDisplayed());
        Reporter.writeLog("User is on Send New Code option screen");
    }


    public void otherUserLogin(String phoneNumber) throws IOException, InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WaitUtils.waitForElementToAppear(5, enterPhoneNumberField, androidDriver);
            clickElement(enterPhoneNumberField);
            typeText(enterPhoneNumberField, phoneNumber);
            clickElement(ContinueButton);
            waitForSeconds(2);
            if (!OTPfield.isEmpty()) {
                try {
                    emailOtp.set(consumerAppAPIHandler.getEmailOtp(phoneNumber));
                    typeText(OTPfield.get(0), emailOtp.get());
                    WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                } finally {
                    emailOtp.remove();
                }
            }
        } else {
            WaitUtils.waitForElementToAppear(5, enterPhoneNumberField, iosDriver);
            clickElement(enterPhoneNumberField);
            typeTextCharByChar(enterPhoneNumberField, phoneNumber);
            clickElement(ContinueButton);
            waitForSeconds(2);
            if (!OTPfield.isEmpty()) {
                try {
                    emailOtp.set(consumerAppAPIHandler.getEmailOtp(phoneNumber));
                    typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                    clickElement(OTPfield.get(0));
                    WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
                    clickElement(ContinueButton);
                    waitForSeconds(3);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void clickOnTransactionHistory() throws InterruptedException {
        waitForElementToAppear(7, transactionHistoryChevron);
        clickElement(transactionHistoryChevron);
    }

    @Getter
    public static int TotalCartLimit;

    public void validateCartLimitFromAPIRequest() throws Exception {
        String totalcartlimit = consumerAppAPIHandler.getCartLimit();
        Reporter.writeLog("Total cart Limit: " + totalcartlimit);
        TotalCartLimit = Integer.parseInt(totalcartlimit);
    }


    public void closeLocationPopup() {
        if (!locationPopup.isEmpty()) {
            int i = 0;
            while (!locationPopup.isEmpty()) {
                clickElement(locationPopup.get(i));
                i++;
            }
        }
        String appName = config.getAppName().toLowerCase();
        if (appName.equals("7eleven") || appName.equals("speedway")) {
            if (!locationPopUp.isEmpty()) {
                try {
                    if (locationPopUp.get(0).isDisplayed()) {
                        clickElement(locationPopUp.get(0));
                        waitForSeconds(2);
                    }
                } catch (Exception e) {
                    // Element might be stale, invisible, or not interactable — safely ignore
                    Reporter.writeLog("Location poup already handled  or not found");
                }

            }
        }
        waitForSeconds(10);
        Reporter.writeLog("Closed Location Popup");
    }

    public void closeLocatonPopupInBS() {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            try {
                if (isAlertPresent(iosDriver)) {
                    Alert alert = iosDriver.switchTo().alert();
                    alert.dismiss(); // or alert.accept();
                }
            } catch (NoAlertPresentException e) {
                Reporter.writeLog("Location poup already handled  or not found");
            }
        }
    }

    public void verifyRewardPoints(String expectedRewardPoints,String tabName) {
        waitForSeconds(2);
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            navigateToTab(tabName);
            Assert.assertTrue(rewardsLogo.isDisplayed(), "Reward points Logo is not displayed");
            Assert.assertTrue(rewardPoints.isDisplayed(), "Reward points not displayed");
            Reporter.writeLog("Reward points is visible in homepage as " + rewardPoints.getText());
        } else if (config.getAppName().equalsIgnoreCase("speedway")) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForSeconds(30);
                navigateToTab(tabName);
                Assert.assertTrue(rewardsLogo.isDisplayed(), "Reward points Logo is not displayed");
                Assert.assertTrue(rewardPoints.isDisplayed(), "Reward points not displayed");
                rewardPoints.getText().equalsIgnoreCase(expectedRewardPoints);
                Reporter.writeLog("Reward points is visible in homepage as " + rewardPoints.getText());
            }
        } else {
            waitForSeconds(5);
            navigateToTab("Order Options");//verifying user is on Order tab or not
            clickElement(closeOrderOptions);
        }
    }

    public void Updatemobilenumber(String number) {
        clickElement(updatemobilenumber);
        typeText(updatemobilenumber, number);
        clickElement(ContinueButton);
    }

    /**
     * User is on create your passcode screen
     * Entering passcode and confirm passcode
     * Clicks on Continue button to redirect to the next page.
     */
    public void enterPasscode() {
        waitForElementToAppear(2, createYourPasscodeText);
        Assert.assertTrue(createYourPasscodeText.isDisplayed(), "Create your Passcode text is not displayed");
        Reporter.writeLog("User is on " + createYourPasscodeText.getText() + " Screen");
        clickElement(passcode);
        typeText(passcode, "156178");
        Reporter.writeLog("User entered passcode");
        clickElement(confirmPasscode);
        typeText(confirmPasscode, "156178");
        Reporter.writeLog("User entered Confirm Passcode");
        WaitUtils.waitForElementToAppear(5, passcodeConfirmBtn);
        clickElement(passcodeConfirmBtn);
        Reporter.writeLog("User clicked confirm button in Passcode screen");
        waitForSeconds(20);
    }

    /**
     * User is on Reward points popup screen
     * Validates the reward points and other text present in reward point screen
     */
    public void userVerifyRewardPoints() {
        if(config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(15,rewardPointsSpeedWay);
//            clickElement(rewardPointsSpeedWay);
            Assert.assertTrue(rewardPointsSpeedWay.isDisplayed(), "Reward points Popup not displayed for the New Register User");
            Reporter.writeLog("New user reward points popup has been displayed as " + rewardPointsSpeedWay.getText());
            Assert.assertTrue(alreadyHaveRewardCard.isDisplayed(), "Already have a Speedy Rewards card? not present in Reward points popup screen");
            Assert.assertTrue(linkNewDigitalAccount.isDisplayed(), "Link it to your new digital account not displayed in Reward points popup screen ");
            Reporter.writeLog("User verified " + alreadyHaveRewardCard.getText());
        }
    }

    /**
     * User close the reward point popup screen
     */
    public void closeRewardpointsPopup() {
        if (!closeRewardPointsPopup.isEmpty()) {
            clickElement(closeRewardPointsPopup.get(0));
        }
        Reporter.writeLog("Reward point popup has been closed");
    }

    /**
     * SpeedWay
     * Unlocks the account (if needed), enters the mobile number, and clicks the Continue button.
     *
     * @param mobileNumber The user's mobile number to enter.
     * @throws IOException if unlocking the account or UI interaction fails.
     */
    public void EnterMobileNumberAndContinueSpeedWay(String mobileNumber) throws IOException {
        try {
            // Step 1: Unlock the account (backend or API pre-condition)
            SpeedWayRegistrationAPIHandler.SpeedWay_UnlockAccount(mobileNumber);
            Reporter.writeLog("Account unlocked for mobile number: " + mobileNumber);

            // Step 2: Enter mobile number into the UI field
            enterMobileNumber(mobileNumber);

            // Step 3: Wait for and click the "Continue" button
            waitForElementToAppear(15, ContinueButton);
            clickElement(ContinueButton);
            Reporter.writeLog("Clicked on Continue button.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to enter mobile number and continue: " + e.getMessage());
            throw new RuntimeException("Error in EnterMobileNumberAndContinue", e);
        }
    }

    /**
     * SpeedWay
     * User fetch OTP for Mobile number
     */
    public void userEntersMobileOTPForSpeedWay(String mobileNumber) throws IOException, InterruptedException {
        waitForSeconds(15);
        mobileNumberOtp.set(fetchOtpWithRetrySpeedWay(mobileNumber, true));

        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfieldSpeedway.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(15, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);
        } else {
            typeText(OTPfieldSpeedway.get(0), mobileNumberOtp.get());
            clickElement(OTPfieldSpeedway.get(0));
            clickElement(verifyAccountText);
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);
        }
    }

    /**
     * SpeedWay
     * User fetch OTP for Email
     */
    public void userEntersEmailOTPForSpeedWay(String mobileNumber) {
        waitForSeconds(15);
        try {
            emailOtp.set(fetchOtpWithRetrySpeedWay(mobileNumber, false));
            Reporter.writeLog("✅ Email OTP fetched: " + emailOtp.get());
        } catch (Exception e) {
            Reporter.writeLog("❌ Failed to fetch email OTP: " + e.getMessage());
            throw new RuntimeException("OTP fetch failed", e);
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForSeconds(3);
            waitForElementToAppear(OTPfieldSpeedway.get(0), androidDriver);
            typeText(OTPfieldSpeedway.get(0), emailOtp.get());
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
        } else {
            waitForElementToAppear(OTPfieldSpeedway.get(0), iosDriver);
            typeText(OTPfieldSpeedway.get(0), emailOtp.get());
            clickElement(OTPfieldSpeedway.get(0));  // May trigger validation
            WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
            clickElement(ContinueButton);
        }

        if (!shopNowCloseBtnElm.isEmpty()) {
            clickElement(shopNowCloseBtnElm.get(0));
        }

    }

    public void userEnterWrongMobileOtp(String number) {
        otpNumber.set(number); // Use the same invalid OTP for both platforms
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WaitUtils.waitForElementToAppear(10, OTPfield.get(0), androidDriver);
                typeText2(OTPfield.get(0), otpNumber.get());
                WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            } else {
                waitForSeconds(4);
                WaitUtils.waitForElementToAppear(20, OTPfield.get(0), iosDriver);
                typeText(OTPfield.get(0), otpNumber.get());
                clickElement(OTPfield.get(0));
                clickElement(verifyAccountText);
                WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, iosDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);
            }

            Reporter.writeLog("Attempted login with wrong OTP: " + otpNumber.get());
            waitForSeconds(3);

        } catch (Exception e) {
            Reporter.writeLog("Failed during wrong OTP login attempt: " + e.getMessage());
            throw new RuntimeException("userLoginToEnterWrongOtp failed", e);
        }
    }


    public void continueAsGuestButtonIsVisible() {
        try {
            Reporter.writeLog("Checking if 'Continue As Guest' button is visible...");

            config = Configuration.getInstance().loadConfiguration();

            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Drivers.acceptIOSAllowPopup(DriverManager.getIOSdDriver());
            }
            if (config.getAppName().equalsIgnoreCase("7Now"))
                Assert.assertTrue(continueAsGuest7Now.isDisplayed());
            else
                Assert.assertTrue(continueAsGuest.isDisplayed());
            Reporter.writeLog("'Continue As Guest' button is visible.");

        } catch (Exception e) {
            Reporter.writeLog("Exception while checking 'Continue As Guest' button visibility: " + e.getMessage());
            throw new AssertionError("Failed to validate 'Continue As Guest' button visibility", e);
        }
    }

    /**
     * verify By continuing you agree to Speedway text in Welcome screen
     */
    public void verifyByContinutingToAgreeText() {
        Assert.assertTrue(byContinuingToSpeedway.isDisplayed(), "By continuing you agree to Speedway text is not present in welcome screen");
        Reporter.writeLog(byContinuingToSpeedway.getText() + " is displayed on the login screen");
    }

    /**
     * Verifies that Privacy policy link is visible for SpeedWay App.
     */
    public void isPrivacyPolicyLinksAreVisibleForSpeedWay() {
        try {
            waitForSeconds(8);
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Drivers.acceptIOSAllowPopup(iosDriver);
            } else {
                Drivers.acceptAndroidAllowPopup(androidDriver);
            }
            if (!acceptOnlyNecessaryCookies.isEmpty()) {
                acceptOnlyNecessaryCookies.get(0).click();
            }
            waitForElementToAppear(15, privacyPolicySpeedWay.get(0));
            Assert.assertTrue(!privacyPolicySpeedWay.isEmpty(), "Privacy Policy links are not displayed");
        } catch (Exception e) {
            throw new RuntimeException("Error while checking visibility of Privacy Policy links", e);
        }
    }

    /**
     * Verifies that Terms and Conditions link is visible for SpeedWay App.
     */
    public void isTermsAndConditionLinksAreVisibleForSpeedWay() {
        try {
            waitForSeconds(5);
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Drivers.acceptIOSAllowPopup(iosDriver);
            } else {
                Drivers.acceptAndroidAllowPopup(androidDriver);
            }
            if (!acceptOnlyNecessaryCookies.isEmpty()) {
                acceptOnlyNecessaryCookies.get(0).click();
            }
            waitForElementToAppear(10, termsAndConditionsSpeedWay.get(0));
            Assert.assertTrue(!termsAndConditionsSpeedWay.isEmpty(), "Terms and Conditions links are not displayed");
        } catch (Exception e) {
            throw new RuntimeException("Error while checking visibility of Terms and Conditions links", e);
        }
    }

    /**
     * User navigate back for SpeedWay App.
     */
    public void navigateUp() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(navigateUpBtn);
        } else {
            CommonActions commonActions = new CommonActions();
            commonActions.fingerSwipe_ToCloseCompleteScreenDownFromLeftCornerIOS(196, 70, 705);
            waitForSeconds(5);
            // iOS doesn't allow direct click on addmoreItems, so use coordinate-based tap
            int x = 0;
            int y = 349;
            iosDriver.executeScript("mobile: tap", Map.of("x", x, "y", y));
        }
    }

    /**
     * User validate Email is Aldreay in use for blocked Email for SpeedWay App.
     */
    public void VerifyThatEmailIsAlreadyInUse(String blockedEmail) {
        try {
            String expectedMessage;
            waitForSeconds(4);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                navigateToTab("That email’s already in use");
                expectedMessage = "Email " + blockedEmail + " is in use on another account.";
            } else {
                WebElement tab = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"That email's already in use\"]"));
                clickElement(tab);
                expectedMessage = "Email " + blockedEmail + " is in use on another account. ";
            }
            Assert.assertTrue(emailAlreadyInUse.isDisplayed(), "That email’s already in use text is not displayed");
            String actualMessage = useAnotherAccount.getText();
            Assert.assertEquals(actualMessage, expectedMessage);

        } catch (Exception e) {
            throw new RuntimeException("Error while checking visibility of text That email’s already in use", e);
        }
    }


    public void verifyEmailAlreadyInUseModalAndClickChangeEmail() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, emailAlreadyInUseModal, androidDriver);
                Assert.assertTrue(emailAlreadyInUseModal.isDisplayed(), "'That email's already in use' modal is not displayed");
                Reporter.writeLog("'That email's already in use' modal is displayed");

                waitForElementToAppear(5, changeEmailElement.get(0), androidDriver);
                clickElement(changeEmailElement.get(0));
                Reporter.writeLog("Clicked on 'Change Email' button");
            } else {
                waitForElementToAppear(10, emailAlreadyInUseModal, iosDriver);
                Assert.assertTrue(emailAlreadyInUseModal.isDisplayed(), "'That email's already in use' modal is not displayed");
                Reporter.writeLog("'That email's already in use' modal is displayed");

                waitForElementToAppear(5, changeEmailElement.get(0), iosDriver);
                clickElement(changeEmailElement.get(0));
                Reporter.writeLog("Clicked on 'Change Email' button");
            }
            waitForSeconds(2);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
            throw new RuntimeException("'That email's already in use' modal or 'Change Email' button not found", e);
        } catch (Exception e) {
            Reporter.writeLog("Error while verifying modal and clicking Change Email: " + e.getMessage());
            throw new RuntimeException("Failed to verify email already in use modal and click Change Email button", e);
        }
    }

    public void verifyEmailAlreadyInUseModalAndClickChangeEmailInSpeedway() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, emailAlreadyInUseModal, androidDriver);
                Assert.assertTrue(emailAlreadyInUseModal.isDisplayed(), "'That email's already in use' modal is not displayed");
                Reporter.writeLog("'That email's already in use' modal is displayed");

                waitForElementToAppear(5, changeEmailElement.get(0), androidDriver);
                clickElement(changeEmailElement.get(0));
                Reporter.writeLog("Clicked on 'Change Email' button");
            } else {
                waitForElementToAppear(10, emailAlreadyInUseModal, iosDriver);
                Assert.assertTrue(emailAlreadyInUseModal.isDisplayed(), "'That email's already in use' modal is not displayed");
                Reporter.writeLog("'That email's already in use' modal is displayed");

                waitForElementToAppear(5, changeEmailElement.get(0), iosDriver);
                clickElement(changeEmailElement.get(0));
                Reporter.writeLog("Clicked on 'Change Email' button");
            }
            waitForSeconds(2);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
            throw new RuntimeException("'That email's already in use' modal or 'Change Email' button not found", e);
        } catch (Exception e) {
            Reporter.writeLog("Error while verifying modal and clicking Change Email: " + e.getMessage());
            throw new RuntimeException("Failed to verify email already in use modal and click Change Email button", e);
        }
    }
    /**
     * User click on change Email for SpeedWay App.
     */
    public void clickOnChangeMail() {
        try {
            clickElement(changeEmail);
            waitForSeconds(4);
        } catch (Exception e) {
            throw new RuntimeException("User failed to click on Change Email", e);
        }
    }

    /**
     * User validate what's your screen on SpeedWay App.
     */
    public void verifyWhatYourNameScreen() {
        waitForElementToAppear(5, firstNameField);
        Assert.assertTrue(firstNameField.isDisplayed(), "What's your name? screen not displayed");
        Reporter.writeLog(firstNameField + " screen is displayed.");
    }

    /**
     * User validate update mobile number screen
     */
    public void validateUpdateMobileNumberScreen() {
        try {
            waitForElementToAppear(5, updatemobileNumber);
            Assert.assertTrue(updatemobileNumber.isDisplayed(), "Update Mobile Number screen not displayed");
            Reporter.writeLog(updatemobileNumber + " screen is displayed.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify " + updatemobileNumber + "Screen", e);
        }
    }

    /**
     * SpeedWay
     * Enter new mobile number in the update mobile number screen
     */
    public void enterMobileNumberInUpdateMobileNumberScreen(String mobileNumber) throws IOException {
        try {
            // Step 1: Enter mobile number into the UI field
            enterNewMobileNumber(mobileNumber);

            // Step 2: Wait for and click the "Continue" button
            waitForElementToAppear(5, ContinueButton);
            clickElement(ContinueButton);
            Reporter.writeLog("Clicked on Continue button.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to enter mobile number and continue: " + e.getMessage());
            throw new RuntimeException("Error in EnterMobileNumberAndContinue", e);
        }
    }

    /**
     * Enters the given new mobile number into the update mobile number input field.
     *
     * @param number The mobile number to enter.
     */
    public void enterNewMobileNumber(String number) {
        try {
            // Validate input
            if (number == null || number.trim().isEmpty()) {
                Reporter.writeLog("Invalid mobile number input: number is null or empty.");
                throw new IllegalArgumentException("Mobile number cannot be null or empty.");
            }

            // Interact with the UI element
            clickElement(updateMobileNumberField);
            typeText(updateMobileNumberField, number);
            Reporter.writeLog("Entered mobile number: " + number);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Mobile number field not found: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while entering mobile number: " + e.getMessage());
            e.printStackTrace(); // Optional: stack trace for debug
            throw e;
        }
    }

    /**
     * SpeedWay
     *
     * @param mobileNumber The user's mobile number to enter.
     * @throws IOException if unlocking the account or UI interaction fails.
     **/
    public void EnterMobileNumberAndContinueSpeedWayWithRegisteredUser(String mobileNumber) throws IOException {
        try {
            // Step 1: Enter mobile number into the UI field
            enterMobileNumber(mobileNumber);

            // Step 2: Wait for and click the "Continue" button
            waitForElementToAppear(5, ContinueButton);
            clickElement(ContinueButton);
            Reporter.writeLog("Clicked on Continue button.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to enter mobile number and continue: " + e.getMessage());
            throw new RuntimeException("Error in EnterMobileNumberAndContinue", e);
        }
    }

    /**
     * SpeedWay
     * User fetch OTP for Updated Mobile number
     */
    public void userEntersMobileOTPForSpeedWayUpdateMobileNumber(String mobileNumber) throws IOException, InterruptedException {
        mobileNumberOtp.set(fetchOtpWithRetrySpeedWayUpdateMobileNumber(mobileNumber, true));

        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(15, verifyMobileOtp, androidDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        } else {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            clickElement(OTPfield.get(0));
            clickElement(verifyMobileNumberText);
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        }
    }

    public void userEntersUpdateEmailOTPForSpeedWay(String mobileNumber) {
        waitForSeconds(15);
        try {
            emailOtp.set(fetchOtpWithRetrySpeedWayUpdateMobileNumber(mobileNumber, false));
            Reporter.writeLog("✅ Email OTP fetched: " + emailOtp.get());
        } catch (Exception e) {
            Reporter.writeLog("❌ Failed to fetch email OTP: " + e.getMessage());
            throw new RuntimeException("OTP fetch failed", e);
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForSeconds(3);
            waitForElementToAppear(OTPfield.get(0), androidDriver);
            typeText(OTPfield.get(0), emailOtp.get());
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, androidDriver);
            clickElement(verifyMobileOtp);
        } else {
            waitForElementToAppear(OTPfield.get(0), iosDriver);
            typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//            clickElement(OTPfield.get(0));  // May trigger validation
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
            clickElement(verifyMobileOtp);
        }
    }

    public void verifyFirstAndLastNameFieldWithInvalidInputs() {
        enterFirstName("18*&$hfg");
//        enterLastName("098753");
//        clickContinue();
        enterLastName("098753");
        Assert.assertEquals(firstNameField.getText(), "", "First name does not match expected value.");
        firstNameField.clear();
        Assert.assertEquals(lastNameField.getText(), "", "First name does not match expected value.");
        lastNameField.clear();
    }

    /**
     * Logs in a user by entering their mobile number, handling OTP verification,
     * and completing any post-login modals or popups.
     *
     * @param mobileNumber The user's mobile number to login with.
     * @throws Exception If any error occurs during the login process.
     */
    public void userLoginSpeedWay(String mobileNumber) throws Exception {
        try {
            EnterMobileNumberAndContinueSpeedWay(mobileNumber);
            userEntersMobileOTPForSpeedWay(mobileNumber);
            waitForSeconds(2);
            if (!OTPfieldSpeedway.isEmpty()) {
                userEntersEmailOTPForSpeedWay(mobileNumber);
            }
            waitForSeconds(2);
            // Post-login modals/popups handling
            if (!doNotLocateMeSpeedway.isEmpty()) {
                clickElement(doNotLocateMeSpeedway.get(0));
            }
            if (!doNotLocateMeContinueButton.isEmpty()) {
                clickElement(doNotLocateMeContinueButton.get(0));
            }
            if (!locateMe.isEmpty()) {
                clickElement(locateMe.get(0));
                if (!dontLocateMeSpw.isEmpty()) {
                    clickElement(dontLocateMeSpw.get(0));
                }
            }



        } catch (AssertionError ae) {
            Reporter.writeLog("Assertion failed during login: " + ae.getMessage());
            throw new Exception("Login assertion failure", ae);
        } catch (IOException ioe) {
            Reporter.writeLog("IO exception during OTP fetch: " + ioe.getMessage());
            throw new Exception("Failed to fetch OTP", ioe);
        } catch (InterruptedException ie) {
            Reporter.writeLog("Interrupted during wait or sleep: " + ie.getMessage());
            Thread.currentThread().interrupt(); // Preserve interrupt status
            throw new Exception("Login interrupted", ie);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception during login: " + e.getMessage());
            throw new Exception("Login failed due to unexpected error", e);
        }
    }

    public void VerifyEmailNewCodeSpeedWay() {
        try {
            WaitUtils.waitForElementToAppear(10, emailnewCodeSpeedway);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                Assert.assertTrue(emailnewCodeSpeedway.isDisplayed());
            } else {
                waitForSeconds(2);
                Assert.assertTrue(getWebElement("Email new code").isDisplayed());
            }

            Reporter.writeLog("Email New Code is displayed in send new code page");

        } catch (Exception e) {
            Reporter.writeLog("Failed to fetch Email new code" + e.getMessage());
            throw new RuntimeException(e);

        }
    }

    public void tapOnSignInOrRegisterAfterRelaunch() throws Exception {
        String mobileNumber = TestDataCache.getMobileNumber();
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Drivers.acceptIOSAllowPopup(iosDriver);
        } else {
            Drivers.acceptAndroidAllowPopup(androidDriver);
        }
        if (!locationPopup.isEmpty()) {
            locationPopup.get(0).click();
        }

        By ioslocator = By.xpath("//XCUIElementTypeButton[contains(@name,'Sign In or Register') or contains(@name,'Sign in or Register')][@visible='true']");
        By androidlocator = By.xpath("//android.widget.Button[@text='Sign In or Register']");


        if (isElementVisible(5, androidlocator, ioslocator)) {

            clickElement(SignInorRegisterButton.get(0));
            userLogin(mobileNumber);
            homePage.verifyHomeScreen();
        } else {
            Reporter.writeLog("user is already logged in ");
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                List<WebElement> locationPopup = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Don’t Allow\"]"));
                if (!locationPopup.isEmpty()) {
                    locationPopup.get(0).click();
                }
            }
        }
    }

    public void clickNoBtn() {
        waitForElementToAppear(10, NoThanks);
        clickElement(NoThanks);
        Reporter.writeLog(" Clicked 'Yes' on referral prompt.");
    }

    public void UserEntersUpdateMobileOTP(String mobileNumber) throws IOException, InterruptedException {
        waitForSeconds(10);
        mobileNumberOtp.set(fetchOtpWithRetryUpdateMobileNumber(mobileNumber, true));
        Reporter.writeLog("Mobile OTP fetched: " + mobileNumberOtp.get());
        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, androidDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        } else {
            waitForElementToAppear(4, OTPfield.get(0));
            typeTextCharByChar(OTPfield.get(0), mobileNumberOtp.get());
//            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        }

    }

    public void userEntersUpdateEmailOTP(String mobileNumber) {
        waitForSeconds(15);
        try {
            emailOtp.set(fetchOtpWithRetryUpdateMobileNumber(mobileNumber, false));
            Reporter.writeLog("✅ Email OTP fetched: " + emailOtp.get());
        } catch (Exception e) {
            Reporter.writeLog("❌ Failed to fetch email OTP: " + e.getMessage());
            throw new RuntimeException("OTP fetch failed", e);
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForSeconds(3);
            waitForElementToAppear(OTPfield.get(0), androidDriver);
            typeText(OTPfield.get(0), emailOtp.get());
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, androidDriver);
            clickElement(verifyMobileOtp);
        } else {
            waitForElementToAppear(OTPfield.get(0), iosDriver);
            typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//            clickElement(OTPfield.get(0));  // May trigger validation
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
            clickElement(verifyMobileOtp);
        }
    }

    private String fetchOtpWithRetryUpdateMobileNumber(String mobileNumber, boolean isMobileOtp) throws InterruptedException, IOException {
        int retries = 5;
        int waitSeconds = 2;
        String otp = null;

        otp = isMobileOtp
                ? consumerAppAPIHandler.getUpdateMobileOtp(mobileNumber)
                : consumerAppAPIHandler.getUpdateEmailOtp(mobileNumber);
        return otp;
    }


    public boolean verifyIOSLocationPopupNotPresent() {
        try {
            // Optional: relaunch the app if needed
            // driver.terminateApp("your.app.bundle.id");
            // driver.launchApp();

            Thread.sleep(3000); // Wait for possible popup to appear

            boolean isPresent = Drivers.handleLocationPopupIfPresent(iosDriver);

            if (isPresent) {
                System.err.println("Location popup is present when it should NOT be.");
                return false;
            } else {
                System.out.println("Location popup is NOT present as expected.");
                return true;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isAndroidLocationPermissionPopupPresent() {
        try {

            waitForSeconds(5);

//            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(10));

            WebElement permissionMessage = androidDriver.findElement(
                    By.xpath("//android.widget.TextView[@resource-id='com.android.permissioncontroller:id/permission_message']")
            );

            String messageText = permissionMessage.getText();
            System.out.println("Permission message: " + messageText);


            if (messageText != null && messageText.toLowerCase().contains("location")) {
                System.out.println("Location permission popup is present.");
                return true;
            } else {
                System.out.println("Permission popup is not for location.");
            }
        } catch (NoSuchElementException e) {
            System.out.println("No permission popup is present.");
        } catch (Exception e) {
            System.err.println("Error while checking permission popup: " + e.getMessage());
        }

        return false;
    }

    public void clearTheEmailIdField() {
        try {
            clickElement(clearEmailField);
            clearEmailField.clear();
            Reporter.writeLog("Email field text has been cleared");
        } catch (Exception e) {
            Reporter.writeLog("Failed to clear the text of email field");
        }
    }

    public void closeOrderTypeOrHomePage() throws InterruptedException {
        try {
            String appName = config.getAppName();
            boolean isAndroid = config.getPlatform().equalsIgnoreCase("android");
            boolean is7Now = appName.equalsIgnoreCase("7Now");

            if (is7Now) {
                // For 7Now app, verify "Order Options" tab
                waitForSeconds(10);
                navigateToTab("Order Options");
                clickElement(closeOrderOptions);
            }
//            else {
//                waitForSeconds(10);
//                navigateToTab("Order Options");
//                clickElement(closeOrderOptions);
//                clickElement(homeTab);
//            }
            Reporter.writeLog("User closed the 'Order options' screen");
        }catch (Exception e) {
            Reporter.writeLog("Failed to close the 'Order options' screen");
        }
    }

    public void checkTheTimeRunningOnRequestAgain() throws InterruptedException {
        try {
            int previousValue = -1;
            boolean countdownDecrementing = true;

            // Track countdown for a few seconds to validate it’s decrementing
            for (int i = 0; i < 18; i++) {
                String currentText = requestAgainSecsCode.getText(); // e.g., "Request again in 18"
                System.out.println("Countdown: " + currentText);

                // Extract number from string (e.g., 18 from "Request again in 18")
                Pattern pattern = Pattern.compile("\\d+");
                Matcher matcher = pattern.matcher(currentText);
                int currentValue = -1;

                if (matcher.find()) {
                    currentValue = Integer.parseInt(matcher.group());
                } else {
                    System.out.println("Could not extract number from countdown text: " + currentText);
                    countdownDecrementing = false;
                    break;
                }

                if (previousValue != -1 && currentValue >= previousValue) {
                    System.out.println("Countdown not decrementing: was " + previousValue + ", now " + currentValue);
                    countdownDecrementing = false;
                    break;
                }

                previousValue = currentValue;
                waitForSeconds(1);
            }

            // Assertion for countdown behavior
            Assert.assertTrue(countdownDecrementing, "Countdown is not decrementing as expected");

            // Verify "Didn't get a code?" link is active/clickable
            waitForElementToAppear(4, Didnt_Get_A_Code);
            Assert.assertTrue(Didnt_Get_A_Code.isDisplayed(), "Resend link should be active after countdown");

            Reporter.writeLog("Countdown finished and Didn't get code link is active.");
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to validate 'Request Again' countdown");
        }
    }

    public void EnterMobileNumberAndContinueOnUpdateMobileNumberField(String mobileNumber) throws IOException {
        try {
            // Step 1: Unlock the account (backend or API pre-condition)
            response.set(consumerAppAPIHandler.enterMobileNumber_GrantTypeOTP("/auth/jwt/token", mobileNumber));
            if (response.get().getStatusCode() == 423) {
                consumerAppAPIHandler.unlockAccount(mobileNumber);
            }
//            unlockAccount(mobileNumber);
            Reporter.writeLog("Account unlocked for mobile number: " + mobileNumber);

            // Step 2: Enter mobile number into the UI field
            clickElement(updateMobileNumberField);
            typeText(updateMobileNumberField, mobileNumber);
            Reporter.writeLog("Entered mobile number: " + mobileNumber);

            // Step 3: Wait for and click the "Continue" button
            waitForElementToAppear(5, ContinueButton);
            clickElement(ContinueButton);
            Reporter.writeLog("Clicked on Continue button.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to enter mobile number and continue: " + e.getMessage());
            throw new RuntimeException("Error in EnterMobileNumberAndContinue", e);
        }
    }

    public void continueButtonIsNotDisplayed() {
        waitForSeconds(4);
        boolean isDisplayed = false;
        try {
            // Only attempt to check visibility if the element exists
            isDisplayed = ContinueButton.isDisplayed();
            Reporter.writeLog("Continue button displayed: " + isDisplayed);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Continue button not found in DOM (as expected).");
        }

        if (isDisplayed) {
            Assert.fail("Continue button is unexpectedly displayed");
        } else {
            Reporter.writeLog("Continue button is not visible as expected.");
        }
        waitForSeconds(4);
    }

    public void enterMobieNumberMoreThan10Digits(String mobileNumber)
    {
        try {
            // 1. Find and focus the mobile number input field
            mobileNumberField.clear();
            mobileNumberField.click(); // Focus the field

            // 2. Enter the number using pressKey
            if(config.getPlatform().equalsIgnoreCase("android")) {
                for (char digit : mobileNumber.toCharArray()) {
                    AndroidKey key = AndroidKey.valueOf("DIGIT_" + digit);  // Converts '1' to DIGIT_1 etc.
                    androidDriver.pressKey(new KeyEvent(key));
                }
            }
            else {
                typeText(mobileNumberField, mobileNumber);
            }

            // 3. Get the actual value from the input field
            String actualValue = mobileNumberField.getText().replaceAll("[^0-9]", "");

            // 4. Log the actual value
            Reporter.writeLog("Entered Mobile number: " + mobileNumber);
            Reporter.writeLog("Actually entered mobile number: " + actualValue);

            // 5. Validate that the field did NOT accept more than 10 digits
            Assert.assertEquals(actualValue.length(), 10, "Mobile number field accepted more than 10 digits");

            String expectedTrimmed = mobileNumber.substring(0, 10);
            Assert.assertEquals(actualValue, expectedTrimmed, "Field value does not match expected 10-digit input");
        }
        catch (Exception e) {
            Reporter.writeLog("Exception occurred while entering and validating mobile number: " + e.getMessage());
            e.printStackTrace(); // Optional: for console debugging
            Assert.fail("Test failed due to exception while validating mobile number field", e);
        }
    }

    //    User delete the firstname from speedway account
    public void speedWay_deleteFirstName(String mobileNumber) throws IOException {
        SpeedWayRegistrationAPIHandler.SpeedWay_deleteFirstName(mobileNumber);
    }

    //    User delete the firstname from speedway account
    public void speedWay_deleteEmailID(String mobileNumber) throws IOException {
        SpeedWayRegistrationAPIHandler.SpeedWay_deleteEmailId(mobileNumber);
    }

    //    User delete the firstname from an account
    public void deleteFirstName(String mobileNumber) throws IOException {
        consumerAppAPIHandler.deleteFirstName(mobileNumber);
    }

    //    User delete the firstname from an account
    public void deleteEmailID(String mobileNumber) throws IOException {
        consumerAppAPIHandler.deleteEmailId(mobileNumber);
    }

    public void theUserEntersEmailOtpForSpeedwayUsingWhileAllowingLocation(String mobileNumber) {
        waitForSeconds(15);
        try {
            emailOtp.set(fetchOtpWithRetrySpeedWay(mobileNumber, false));
            Reporter.writeLog("✅ Email OTP fetched: " + emailOtp.get());
        } catch (Exception e) {
            Reporter.writeLog("❌ Failed to fetch email OTP: " + e.getMessage());
            throw new RuntimeException("OTP fetch failed", e);
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForSeconds(3);
            waitForElementToAppear(OTPfield.get(0), androidDriver);
            typeText(OTPfield.get(0), emailOtp.get());
            WaitUtils.waitForElementToAppear(10, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);
        } else {
            waitForElementToAppear(OTPfield.get(0), iosDriver);
            typeText(OTPfield.get(0), emailOtp.get());
            clickElement(OTPfield.get(0));  // May trigger validation
            WaitUtils.waitForElementToAppear(10, ContinueButton, iosDriver);
            clickElement(ContinueButton);
        }

//        if (!LocateMe.isEmpty()) {
//            clickElement(LocateMe.get(0));
//        }

        if (!shopNowCloseBtnElm.isEmpty()) {
            clickElement(shopNowCloseBtnElm.get(0));
        }
    }
    public void RegistrationFlowiOSFor7EHomescreen(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        waitForElementToAppear(10, mobileNumberField, iosDriver);
        enterMobileNumber(mobileNumber);
        clickElement(mobileNumberField);
        clickElement(ContinueButton);
        waitForSeconds(10);
        mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
        waitForSeconds(5);
        typeText(OTPfield.get(0), mobileNumberOtp.get());
        clickElement(verifyAccountText);
        WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
        waitForSeconds(5);
        clickElement(screenOtpContinueBtn);
        waitForSeconds(4);


        if (!getWebElements("New device detected").isEmpty()) {
            Reporter.writeLog("User is already registered on " + mobileNumber);
            mobileNumberOtp.remove();
            emailOtp.remove();
            return;
        }
        if (enterEmailScreen_HeaderTxt.get(0).isDisplayed()) {
            Reporter.writeLog("user is not registered. Continuing with the registration process");
            enterEmailId(email);
            WaitUtils.waitForElementToAppear(15, ContinueButton, iosDriver);
            clickElement(ContinueButton);
            waitForSeconds(3);

            if (!getWebElements("Account locked: too many login attempts.").isEmpty()) {
                Reporter.writeLog("Account locked: too many login attempts for " + mobileNumber);
                mobileNumberOtp.remove();
                emailOtp.remove();
                return;
            }

            WaitUtils.waitForElementToAppear(10, OTPfield.get(0), iosDriver);
            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
            typeText(OTPfield.get(0), emailOtp.get());
            clickElement(verifyEmailText);
            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            if (!getWebElements("That email’s already in use").isEmpty() || !getWebElements(" already in use").isEmpty()) {
                if (!contactSupport.isEmpty()) {
                    Reporter.writeLog(email + " email is already in use. Please contact Support for assistance or sign in with existing number.");
                    mobileNumberOtp.remove();
                    emailOtp.remove();
                    return;
                } else if (!changeEmailElement.isEmpty()) {
                    Reporter.writeLog(email + " email is already in use.");
                    if (changeEmail != null && !changeEmail.isBlank()) {
                        Reporter.writeLog("Changing the email from " + email + " to " + changeEmail + " and proceeding with the registration process.");
                        clickElement(changeEmailElement.get(0));
                        waitForSeconds(4);
                        if (!enterEmailScreen_HeaderTxt.isEmpty()) {
                            emailField.clear();
                            enterEmailId(changeEmail);
                            WaitUtils.waitForElementToAppear(15, ContinueButton, iosDriver);
                            clickElement(ContinueButton);
                            waitForSeconds(3);
                            WaitUtils.waitForElementToAppear(10, OTPfield.get(0), iosDriver);
                            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                            typeTextCharByChar(OTPfield.get(0), emailOtp.get());
//                            clickElement(OTPfield.get(0));
                            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
                            clickElement(screenOtpContinueBtn);
                            waitForSeconds(3);
                        }
                    } else {
                        Reporter.writeLog(email + " email is already in use and no other email is provided to update.");
                        mobileNumberOtp.remove();
                        emailOtp.remove();
                        return;
                    }
                }
            }

            enterFirstName(firstName);
            enterLastName(lastName);
            clickElement(ContinueButton);
            waitForSeconds(2);

            if (country.equalsIgnoreCase("US")) {
                enterUnitedStatesZipCode(zipCode);
            } else if (country.equalsIgnoreCase("Canada")) {
                enterCanadaZipCode(zipCode);
            }

            clickElement(ContinueButton);
            waitForSeconds(5);
        }

        mobileNumberOtp.remove();
        emailOtp.remove();
    }
    public void userEntersMobileOTPForSpeedWayUpdateMobileNumberPasscode(String mobileNumber) throws IOException, InterruptedException {
        mobileNumberOtp.set(fetchOtpWithRetrySpeedWayUpdateMobileNumber(mobileNumber, true));

        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(15, verifyMobileOtp, androidDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        } else {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            clickElement(OTPfield.get(0));
//            clickElement(verifyMobileNumberText);
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        }
    }

    public void tapsOnDontLocateMeAndNoThanksStartShoppingForHomescreen() {
        if (!whatsYourLocationText.isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(doNotLocateMe.get(0));
            } else {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                } else {
                    clickElement(doNotLocateMe.get(0));
                }
            }
        }
        waitForSeconds(50);
        if (!getWebElements("Do you have a Referral Code ?").isEmpty()) {
            clickElement(noThanksStartShopping);
            waitForSeconds(3);
        }
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }
            waitForSeconds(2);
        }
    }

    /**
     * SpeedWay
     * User fetch OTP for merge account Updated Mobile number
     */
    public void entersMobileOtpForSpeedwayMergeAccountsUsingMobileNumber(String mobileNumber) throws IOException, InterruptedException {
        waitForSeconds(10);
        mobileNumberOtp.set(fetchOtpWithRetrySpeedWayMergeAccountUpdateMobileNumber(mobileNumber, true));
        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(15, verifyMobileOtp, androidDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        } else {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        }
    }

    /**
     * User fetch OTP for merge account Updated Mobile number
     */
    public void entersMobileOtpForMergeAccountsUsingMobileNumber(String mobileNumber) throws IOException, InterruptedException {
        waitForSeconds(10);
        mobileNumberOtp.set(fetchOtpWithRetryMergeAccountUpdateMobileNumber(mobileNumber, true));
        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            WaitUtils.waitForElementToAppear(15, verifyMobileOtp, androidDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        } else {
            typeText(OTPfield.get(0), mobileNumberOtp.get());
            clickElement(OTPfield.get(0));
            WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
            clickElement(verifyMobileOtp);
            waitForSeconds(3);
        }
    }

    public void clickOnDidntGetACode()
    {
        try {
            clickElement(didntGetACode);
            Reporter.writeLog("User clicked on 'Didn't get a code'");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on 'Didn't get a code'" + e);
        }
    }

    public void DidnTGetACodePopUp() {
        try {
            Assert.assertTrue(DidNotGetCodeForSpeedway.isDisplayed(), "Didn’t get a code? text is not displayed");
            Reporter.writeLog("Didn't get a code? text is displayed");

            Assert.assertTrue(JunkFolderText.isDisplayed(), "Check your Spam or Junk folders for new email with verification code text is not displayed");
            Reporter.writeLog("Check your Spam or Junk folders for new email with verification code text is displayed");

        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on 'Didn't get a code?': " + e.getMessage());
            throw new RuntimeException("Failed to click 'Didn't get a code?'", e);
        }
    }

    public void SendNewCodeOrTryAgainBtn(){
        try {
            waitForElementToAppear(2, SendNewCodeOrTryAgainBtn);
            Assert.assertTrue(SendNewCodeOrTryAgainBtn.isDisplayed());
            Reporter.writeLog("Send New Code Or Try Again Btn Speedway text is displayed");
            clickElement(SendNewCodeOrTryAgainBtn);
            Reporter.writeLog("Send New Code Or Try Again Btn Speedway text clicked successfully");
        }
        catch (Exception e){
            Reporter.writeLog("User is not on DidnT Get A Code PopUp " + e.getMessage());
        }
    }


    public void userenterOtpandContinueForSpeedway(String number) {
        otpNumber.set(number);
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(OTPfield.get(0), androidDriver);
                clickElement(OTPfield.get(0));
                typeText(OTPfield.get(0), otpNumber.get());
                WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
                clickElement(verifyMobileOtp);
            } else {
                WaitUtils.waitForElementToAppear(20, OTPfield.get(0), iosDriver);
                waitForElementToAppear(OTPfield.get(0), iosDriver);
                clickElement(OTPfield.get(0));
                typeText(OTPfield.get(0), otpNumber.get());
                clickElement(OTPfield.get(0));
                WaitUtils.waitForElementToAppear(10, verifyMobileOtp, iosDriver);
                clickElement(verifyMobileOtp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void verifyUserIsOnEmailOTPScreen(String Email)
    {
        try {
            waitForElementToAppear(2, VerifyEmailHeader);
            Assert.assertTrue(VerifyEmailHeader.isDisplayed(),"Email Header text is not Displayed");
            Reporter.writeLog("Email Header text is Displayed");

            waitForElementToAppear(5, EmailId);
            Assert.assertTrue(EmailId.isDisplayed(), "Verify mobile number text is not Displayed");
            Reporter.writeLog(EmailId.getText() + " text is Displayed");

            waitForElementToAppear(35, SendNewCodeText);
            Assert.assertTrue(SendNewCodeText.isDisplayed());


        } catch (Exception e) {
            Reporter.writeLog("Failed to validate Email ID screen");
            throw new RuntimeException(e);
        }
    }

    public void SendNewCodeEmailScreen(){
        try {
            waitForElementToAppear(2, SendNewCodeBtn);
            Assert.assertTrue(SendNewCodeBtn.isDisplayed());
            Reporter.writeLog("Send New Code Speedway text is displayed");
            clickElement(SendNewCodeBtn);
            Reporter.writeLog("Send New Code Speedway text clicked successfully");
        }
        catch (Exception e){
            Reporter.writeLog("User is not on Email Screen" + e.getMessage());
        }
    }

    public void clickOnAccountDetails7NowIOS() {
        try {
            if (config.getPlatform().equalsIgnoreCase("IOS")) {
                if (config.getAppName().equalsIgnoreCase("7Now")) {
                    waitForElementToAppear(5, clickOnProfile);
                    clickElement(clickOnProfile);
                    Reporter.writeLog("Clicking on 'Account Details' button...");
                    accountDetails.click();
                    Reporter.writeLog("'Account Details' button clicked successfully.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 'Account Details' button: " + e.getMessage());
            throw new AssertionError("Unable to click on 'Account Details' button", e);
        }
    }

    public void navigateUpButton()
    {
        try {
            clickElement(navigateUpBtn);
            Reporter.writeLog("Navigated to back screen");
        }
        catch (Exception e){
            Reporter.writeLog("Failed to navigated to back screen" + e.getMessage());
        }
    }

    public void keepAppInBackground(){
        try {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Reporter.writeLog("Keeping app in the background for 5 seconds and bringing it back");
                iosDriver.runAppInBackground(Duration.ofSeconds(5));
            } else {
                Reporter.writeLog("Keeping app in the background for 5 seconds and bringing it back");
                androidDriver.runAppInBackground(Duration.ofSeconds(5));
            }
        } catch(Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
            throw e;
        }
    }

    public void uninstallApp() {
        try {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Reporter.writeLog("Uninstalling the app");
                String bundleID = config.getBundleId();
                iosDriver.removeApp(bundleID);
            } else {
                Reporter.writeLog("Uninstalling the app");
                String bundleID = config.getBundleId();
                androidDriver.removeApp(bundleID);
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
            throw e;
        }
    }

    public void validateVisibilityIfFeedbackPopup(String mobileNumber){
        try {
            // Load configuration for the current platform
            config = Configuration.getInstance().loadConfiguration();

            // Handle iOS-specific permission popup if present
            if (config.getAppName().equalsIgnoreCase("7Now") || config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    Drivers.acceptIOSAllowPopup(iosDriver);
                } else {
                    Drivers.acceptAndroidAllowPopup(androidDriver);
                }
            }

            // Check if the Sign In or Register
            if (!isElementPresent(15, SignInorRegister) && !isElementPresent(5, signInorRegister7Now)) {
                WebDriverWait wait;
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    if (!OrderStatusClose.isEmpty()) {
                        clickElement(OrderStatusClose.get(0));
                    }
                    wait  = new WebDriverWait(androidDriver, Duration.ofSeconds(200));
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(" (//android.widget.TextView[contains(@text, 'Rate your order') or contains(@text, 'Your opinion matters')])[1]")));
                }else{
                    wait = new WebDriverWait(iosDriver, Duration.ofSeconds(200));
                    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[contains(@name, 'Rate your order') or contains(@name, 'Your opinion matters')])[1]")));
                }
                Reporter.writeLog("'Rate your order from 7-Eleven' text is displayed.");
            }else {
                // Tap the Sign In or Register button
                if (config.getAppName().equalsIgnoreCase("7Now")) {
                    if (signInorRegister7Now.isDisplayed()) {
                        clickElement(signInorRegister7Now);
                    } else {
                        tapOnSigninOrRegisterFromGuestUser();
                    }
                } else {
                    if (SignInorRegister.isDisplayed()) {
                        clickElement(SignInorRegister);
                    } else {
                        tapOnSigninOrRegisterFromGuestUser();
                    }
                }
                userLogin(mobileNumber);
                homePage.verifyHomeScreen();
            }

        } catch (NoSuchElementException e) {
            // Handle case when expected UI element is not found
            Reporter.writeLog("Element not found: " + e.getMessage());
            throw e; // Re-throw if needed for test failure reporting
        } catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }


    public void userCaptureRewardPoints()
    {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(rewardPoints);
            Assert.assertTrue(rewardsLogo.isDisplayed(), "Reward points Logo is not displayed");
            Assert.assertTrue(rewardPoints.isDisplayed(), "Reward points not displayed");
            Reporter.writeLog("Reward points is visible in homepage as " + rewardPoints.getText());
            String actualRewardPoints = rewardPoints.getText();
            RunTimeData.setData("initialRewardPoints", actualRewardPoints);
        }
    }

    public void captureRewardPointsAfterMergedTheAccounts(String country)
    {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(rewardPoints);
            Assert.assertTrue(rewardsLogo.isDisplayed(), "Reward points Logo is not displayed");
            Assert.assertTrue(rewardPoints.isDisplayed(), "Reward points not displayed");
            Reporter.writeLog("Reward points is visible in homepage as " + rewardPoints.getText());

            String mergedRewardPoints = rewardPoints.getText();
            String mergedRewardPointsOnly = rewardPoints.getText().replaceAll("\\D+", "");
            int mergedPoints = Integer.parseInt(mergedRewardPointsOnly);
            Reporter.writeLog("Reward points after merged the account - " + mergedPoints);

            String pointsOnly = RunTimeData.getData("initialRewardPoints", String.class).replaceAll("\\D+", "");
            Reporter.writeLog("Reward points before merging the account - " + pointsOnly);
            if(country.equalsIgnoreCase("US")) {
                int totalPoints = Integer.parseInt(pointsOnly) + 800;
                Reporter.writeLog("Reward points to be expected after adding 800 points to the old account - " + totalPoints);
                Assert.assertEquals(mergedPoints, totalPoints, "Reward points mismatch after merge");
            }
            else {
                int totalPoints = Integer.parseInt(pointsOnly) + 1000;
                Reporter.writeLog("Reward points to be expected after adding 800 points to the old account - " + totalPoints);
                Assert.assertEquals(mergedPoints, totalPoints, "Reward points mismatch after merge");
            }

            Reporter.writeLog("Reward points is showing correctly after merged");
        }
    }
    @AndroidFindBy(xpath="//android.widget.TextView[@text='An error has occurred']")
    private WebElement anErrorHasOccured;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='An error has occurred']//following-sibling::android.widget.TextView")
    private WebElement pageContentNotAvailable;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='An error has occurred']//following-sibling::android.widget.Button")
    private WebElement tryAgain;

    public void verifyNetworkErrorMsg(){
        waitForElementToAppear(10, anErrorHasOccured);
        Assert.assertTrue(anErrorHasOccured.isDisplayed());
        Assert.assertTrue(pageContentNotAvailable.isDisplayed());
        Assert.assertTrue(tryAgain.isDisplayed());

        while(tryAgain.isDisplayed()){
            clickElement(tryAgain);
        }
    }

    public void tapsOnLocationWithoutOrders() {
        if (!whatsYourLocationText.isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(doNotLocateMe.get(0));
            } else {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    clickElement(screenOtpContinueBtn);
                    waitForSeconds(3);
                } else {
                    clickElement(doNotLocateMe.get(0));
                }
            }
        }
        waitForSeconds(3);
        if (!getWebElements("Do you have a Referral Code ?").isEmpty()) {
            clickElement(noThanksStartShopping);
            waitForSeconds(3);
        }
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }
        }
    }

    public void UserRegisterTheNewUserforGP(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            RegistrationFlowAndroidforGP(mobileNumber, email, firstName, lastName, country, zipCode, changeEmail);
        } else {
            RegistrationFlowiOSforGP(mobileNumber, email, firstName, lastName, country, zipCode, changeEmail);
        }
        Reporter.writeLog(" User is registered with details:" + mobileNumber + email + firstName + lastName + country + zipCode + changeEmail);
    }

    public void RegistrationFlowAndroidforGP(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        try {
            WaitUtils.waitForElementToAppear(15, mobileNumberField, androidDriver);
            enterMobileNumber(mobileNumber);
            WaitUtils.waitForElementToAppear(15, ContinueButton, androidDriver);
            clickElement(ContinueButton);
            waitForSeconds(10);

            mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
            typeText(OTPfield.get(0), mobileNumberOtp.get());

            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, androidDriver);
            clickElement(screenOtpContinueBtn);

            if (!doNotLocateMe.isEmpty()) {
                androidDriver.quit(); // Skip registration if already logged in
                return;
            }

            if (!enterEmailScreen_HeaderTxt.isEmpty()) {
                Reporter.writeLog("User is not registered. Continuing with the registration process.");
                waitForSeconds(3);
                enterEmailId(email);
                WaitUtils.waitForElementToAppear(15, ContinueButton, androidDriver);
                clickElement(ContinueButton);
                waitForSeconds(6);

                // Handle account lock due to too many login attempts
                if (!getWebElements("Account locked: too many login attempts.").isEmpty()) {
                    Reporter.writeLog("Account locked: too many login attempts for " + mobileNumber);
                    return;
                }

                waitForSeconds(4);
                WaitUtils.waitForElementToAppear(10, OTPfield.get(0), androidDriver);
                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                typeText(OTPfield.get(0), emailOtp.get());

                WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, androidDriver);
                clickElement(screenOtpContinueBtn);
                waitForSeconds(3);

                // Handle "email already in use" error
                if (!getWebElements("That email's already in use").isEmpty() || !getWebElements(" already in use").isEmpty()) {
                    if (!contactSupport.isEmpty()) {
                        Reporter.writeLog(email + " is already in use. Contact Support or sign in.");
                        return;
                    } else if (!changeEmailElement.isEmpty()) {
                        Reporter.writeLog(email + " is already in use.");

                        if (changeEmail != null && !changeEmail.isBlank()) {
                            Reporter.writeLog("Changing email from " + email + " to " + changeEmail + " and continuing registration.");
                            clickElement(changeEmailElement.get(0));
                            waitForSeconds(4);

                            if (!enterEmailScreen_HeaderTxt.isEmpty()) {
                                System.out.println(changeEmail);
                                enterEmailId(changeEmail);
                                WaitUtils.waitForElementToAppear(15, ContinueButton, androidDriver);
                                clickElement(ContinueButton);
                                waitForSeconds(3);
                                WaitUtils.waitForElementToAppear(10, OTPfield.get(0), androidDriver);
                                emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                                typeText(OTPfield.get(0), emailOtp.get());
                                WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, androidDriver);
                                clickElement(screenOtpContinueBtn);
                                waitForSeconds(3);
                            }
                        } else {
                            Reporter.writeLog(email + " is already in use and no alternate email was provided.");
                            return;
                        }
                    }
                }

                // Fill user info
                enterFirstName(firstName);
                enterLastName(lastName);
                clickElement(ContinueButton);
                waitForSeconds(2);

                // Enter ZIP code based on country
                if (country.equalsIgnoreCase("US")) {
                    enterUnitedStatesZipCode(zipCode);
                } else if (country.equalsIgnoreCase("Canada")) {
                    enterCanadaZipCode(zipCode);
                }

                clickElement(ContinueButton);
                waitForSeconds(20);

//         // Post-login modals/popups handling
//         scenario = HookManager.getScenario();
//         if (scenario.getSourceTagNames().contains("@location")) {
//          Reporter.writeLog("Handling location popup in test case flow...");
//         } else {
//          if (!doNotLocateMe.isEmpty()) {
//           clickElement(doNotLocateMe.get(0));
//          }
//         }

                waitForSeconds(6);
            }

        } catch (Exception e) {
            throw new RuntimeException("Registration flow failed for mobile: " + mobileNumber + ", email: " + email, e);
        }
    }

    public void RegistrationFlowiOSforGP(String mobileNumber, String email, String firstName, String lastName, String country, String zipCode, String changeEmail) throws IOException, InterruptedException {
        waitForElementToAppear(10, mobileNumberField, iosDriver);
        enterMobileNumber(mobileNumber);
        clickElement(mobileNumberField);
        clickElement(ContinueButton);
        waitForSeconds(10);
        mobileNumberOtp.set(fetchOtpWithRetry(mobileNumber, true));
        waitForSeconds(5);
        typeText(OTPfield.get(0), mobileNumberOtp.get());
        clickElement(verifyAccountText);
        WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
        waitForSeconds(5);
        clickElement(screenOtpContinueBtn);
        waitForSeconds(4);


        if (!getWebElements("New device detected").isEmpty()) {
            Reporter.writeLog("User is already registered on " + mobileNumber);
            mobileNumberOtp.remove();
            emailOtp.remove();
            return;
        }
        if (enterEmailScreen_HeaderTxt.get(0).isDisplayed()) {
            Reporter.writeLog("user is not registered. Continuing with the registration process");
            waitForSeconds(3);
            enterEmailId(email);
            WaitUtils.waitForElementToAppear(15, ContinueButton, iosDriver);
            clickElement(ContinueButton);
            waitForSeconds(3);

            if (!getWebElements("Account locked: too many login attempts.").isEmpty()) {
                Reporter.writeLog("Account locked: too many login attempts for " + mobileNumber);
                mobileNumberOtp.remove();
                emailOtp.remove();
                return;
            }

            WaitUtils.waitForElementToAppear(10, OTPfield.get(0), iosDriver);
            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
            typeText(OTPfield.get(0), emailOtp.get());
            clickElement(verifyEmailText);
            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
            clickElement(screenOtpContinueBtn);
            waitForSeconds(3);

            if (!getWebElements("That email’s already in use").isEmpty() || !getWebElements(" already in use").isEmpty()) {
                if (!contactSupport.isEmpty()) {
                    Reporter.writeLog(email + " email is already in use. Please contact Support for assistance or sign in with existing number.");
                    mobileNumberOtp.remove();
                    emailOtp.remove();
                    return;
                } else if (!changeEmailElement.isEmpty()) {
                    Reporter.writeLog(email + " email is already in use.");
                    if (changeEmail != null && !changeEmail.isBlank()) {
                        Reporter.writeLog("Changing the email from " + email + " to " + changeEmail + " and proceeding with the registration process.");
                        clickElement(changeEmailElement.get(0));
                        waitForSeconds(4);
                        if (!enterEmailScreen_HeaderTxt.isEmpty()) {
                            emailField.clear();
                            enterEmailId(changeEmail);
                            WaitUtils.waitForElementToAppear(15, ContinueButton, iosDriver);
                            clickElement(ContinueButton);
                            waitForSeconds(3);
                            WaitUtils.waitForElementToAppear(10, OTPfield.get(0), iosDriver);
                            emailOtp.set(fetchOtpWithRetry(mobileNumber, false));
                            typeText(OTPfield.get(0), emailOtp.get());
                            clickElement(OTPfield.get(0));
                            WaitUtils.waitForElementToAppear(25, screenOtpContinueBtn, iosDriver);
                            clickElement(screenOtpContinueBtn);
                            waitForSeconds(3);
                        }
                    } else {
                        Reporter.writeLog(email + " email is already in use and no other email is provided to update.");
                        mobileNumberOtp.remove();
                        emailOtp.remove();
                        return;
                    }
                }
            }

            enterFirstName(firstName);
            enterLastName(lastName);
            clickElement(ContinueButton);
            waitForSeconds(2);

            if (country.equalsIgnoreCase("US")) {
                enterUnitedStatesZipCode(zipCode);
            } else if (country.equalsIgnoreCase("Canada")) {
                enterCanadaZipCode(zipCode);
            }

            clickElement(ContinueButton);
            waitForSeconds(15);
//   // === Step 2: Handle location permission popup
//   if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
//    clickElement(locationPopUp.get(0));
//   }
//
//   if (!whatsYourLocation.isEmpty()) {
//    continueOnHomePage.get(0).click();
//    if (config.getPlatform().equalsIgnoreCase("iOS")) {
//     acceptIOSAllowPopup(iosDriver);
//    }
//   }
        }

        mobileNumberOtp.remove();
        emailOtp.remove();
    }

    public void userLoginSpeedWayWithAllow(String mobileNumber) throws Exception {
        try {
            EnterMobileNumberAndContinueSpeedWay(mobileNumber);
            userEntersMobileOTPForSpeedWay(mobileNumber);
            waitForSeconds(2);
            if (!OTPfieldSpeedway.isEmpty()) {
                userEntersEmailOTPForSpeedWay(mobileNumber);
            }
            waitForSeconds(2);

            if (!doNotLocateMeContinueButton.isEmpty()) {
                clickElement(doNotLocateMeContinueButton.get(0));
            }
            if (!locateMe.isEmpty()) {
                clickElement(locateMe.get(0));
                if (!allowThisTimeSpw.isEmpty()) {
                    clickElement(allowThisTimeSpw.get(0));
                }
                if(config.getPlatform().equalsIgnoreCase("iOS")){
                    Reporter.writeLog("Allowing location permission for iOS");
                    waitForVisible(iosDriver,allowThisTimeSpwIOS.get(0),5);
                    clickElement(allowThisTimeSpwIOS.get(0));
                }
            }



        } catch (AssertionError ae) {
            Reporter.writeLog("Assertion failed during login: " + ae.getMessage());
            throw new Exception("Login assertion failure", ae);
        } catch (IOException ioe) {
            Reporter.writeLog("IO exception during OTP fetch: " + ioe.getMessage());
            throw new Exception("Failed to fetch OTP", ioe);
        } catch (InterruptedException ie) {
            Reporter.writeLog("Interrupted during wait or sleep: " + ie.getMessage());
            Thread.currentThread().interrupt(); // Preserve interrupt status
            throw new Exception("Login interrupted", ie);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception during login: " + e.getMessage());
            throw new Exception("Login failed due to unexpected error", e);
        }

    }

    @iOSXCUITFindBy(accessibility = "Go")
    private WebElement goBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Open\"]")
    private WebElement openBtn;

    @iOSXCUITFindBy(xpath = "//*[@value=\"Search or enter website name\"]")
    private WebElement searchBar;

    public void launchMobileBrowser(String deeplink) throws InterruptedException {
        try {
            if(config.getPlatform().equalsIgnoreCase("ios")){
                waitForSeconds(10);
                iosDriver.activateApp("com.apple.mobilesafari");
                waitForSeconds(10);
                iosDriver.findElement(By.xpath("//*[@value=\"Search or enter website name\"]")).click();
                waitForSeconds(10);
                iosDriver.findElement(By.xpath("//*[@value=\"Search or enter website name\"]")).sendKeys(deeplink);
                waitForSeconds(10);
                clickElement(goBtn);
                waitForSeconds(10);
                // clickElement(openBtn);
                waitForSeconds(10);
            }
        } catch (java.util.NoSuchElementException e) {
            Reporter.writeLog("Element not found during home screen verification: " + e.getMessage());
            throw e;

        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Skip\"]")
    @iOSXCUITFindBy(accessibility = "Skip")
    private WebElement Skip;
    public void verifyUserIsOnReferralCodePage() {
        try {
            waitForElementToAppear(10, referralCodeTextField);
            Assert.assertTrue(getWebElement("Get $10 off your first order with a referral code.").isDisplayed(), "Referral code Page is not displayed.");
            Assert.assertTrue(applyButton.isDisplayed(), "Apply Button in Referral code Page is not displayed.");
            Assert.assertTrue(Skip.isDisplayed(), "Skip Button in Referral code Page is not displayed.");
            Reporter.writeLog(" Referral code Page is visible.");
        } catch (Exception e) {
            throw new RuntimeException(" Referral code Page assertion failed", e);
        }
    }
}

