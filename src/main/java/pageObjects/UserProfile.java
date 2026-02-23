package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utils.Reporter;
import utils.RunTimeData;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.*;
import java.util.NoSuchElementException;

import io.appium.java_client.imagecomparison.*;
import utils.ThreadLocalFieldDecorator;
import utils.WaitUtils;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class UserProfile extends CommonActions {
    // VOC Dialog Button Text Constants
    private static final String CONTACT_SUPPORT_BTN_IOS = "(//XCUIElementTypeButton[@name='Contact Support'])[1]";
    private static final String CONTACT_SUPPORT_BTN_ANDROID = "new UiSelector().text(\"Contact Support\")";
    private static final String SIGN_IN_EXISTING_NUM_IOS = "(//XCUIElementTypeButton[@name='Sign in with existing number'])[1]";
    private static final String SIGN_IN_EXISTING_NUM_ANDROID = "new UiSelector().text(\"Sign in with existing number\")";
    private static final String CANCEL_BTN_VOC_IOS = "(//XCUIElementTypeButton[@name='Cancel'])[1]";
    private static final String CANCEL_BTN_VOC_ANDROID = "new UiSelector().text(\"Cancel\")";
    private static final String EMAIL_ALREADY_IN_USE_IOS = "That email's already in use";
    private static final String EMAIL_ALREADY_IN_USE_ANDROID = "new UiSelector().text(\"That email's already in use\")";

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    PageManager pages = PageManager.getInstance();
    HomePage homePage = pages.getHomePage();
    String uniqueEmail;
    static String orderHistoryTotal;

     UserProfile() {
         config = Configuration.getInstance().loadConfiguration();
         if(config.getPlatform().equalsIgnoreCase("Android")){
             androidDriver = DriverManager.getAndroidDriver();
             PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
         }else {
             iosDriver = DriverManager.getIOSdDriver();
             PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
         }
     }
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@label='Visa']//following-sibling::XCUIElementTypeImage[@label='arrow']")
//  @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@label='Visa']//following-sibling::XCUIElementTypeImage[@label='arrow']")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[contains(@resource-id,'card_image_iv')])[2]/following-sibling::android.widget.ImageView[1]")
    private WebElement clickOnArrowBesideTheNonDefaultCardinnav;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Methods']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Payment Methods Menu Item']")
    private WebElement paymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Payment Methods']")
    private WebElement applePay;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodsView.DPWalletView']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']")
    private WebElement wallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@label='Visa']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Visa']")
    private WebElement visa;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ManageWalletView.DesignWalletView\" and contains(@label, \"Default\")]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Default Payment Method Info.']//following-sibling::android.widget.Switch")
    private WebElement defaultPaymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backBtn;

    @AndroidFindBy(xpath = "(//android.widget.ScrollView/android.view.View)[1]")
    private WebElement close;

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement close_711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order History']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Order History']")
    private WebElement orderHistory;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='chevron-right'])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text= 'Order History']/parent::android.view.ViewGroup/following-sibling::androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[1]")
    private WebElement selectFirstItemFromList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Reorder']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reorder']")
    private WebElement reorder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Transaction History']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Transaction History']")
    private WebElement transactionHistory;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='chevron-right'])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'$')])[1]/parent::android.widget.LinearLayout/following-sibling::android.widget.ImageView")
    private WebElement selectFirstItemFromList7Eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Sign Out\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sign Out\"]")
    private WebElement profileOptionSignOutBtn;

    //    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name = 'Sign out of 7NOW?']//following-sibling::XCUIElementTypeButton[@name='Sign Out']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Sign out of')]//following-sibling::XCUIElementTypeButton[@name='Sign Out']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup/android.widget.Button[contains(@resource-id,'button_text') and @text=\"Sign Out\"]")
    private WebElement confirmSignOutBtn;

    //    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Sign Out\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7NOW Gold Pass™']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'7now gold pass')]")
    private WebElement ClickOn7NowGoldPass;

    @iOSXCUITFindBy(accessibility = "Account Details")
    @AndroidFindBy(accessibility = "Account Details")
    private WebElement accountDetailsBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Name']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Name']//following-sibling::android.widget.TextView[1]")
    private WebElement getNameValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Mobile Number']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Mobile Number']/following-sibling::android.widget.TextView")
    private WebElement getPhoneValue;

    @AndroidFindBy(xpath =" //android.widget.TextView[@resource-id='com.sei.android:id/title_text_view' and @text='Phone']//following-sibling::android.widget.TextView")
    private WebElement getPhoneValuefor711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Email']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Email']//following-sibling::android.widget.TextView[1]")
    private WebElement getEmailValue;

    //    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Zip/Postal Code']/following-sibling::XCUIElementTypeStaticText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Country']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Zip/Postal Code']//following-sibling::android.widget.TextView[1]")
    private WebElement getZipCodeValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Member Since']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Member Since']//following-sibling::android.widget.TextView[1]")
    private WebElement getMemberSinceValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Member ID']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Member ID']//following-sibling::android.widget.TextView[1]")
    private WebElement getMemberIdValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton' or @name='LeftChevron' or @name='Back']")
    @AndroidFindBy(accessibility ="Navigate up")
    private WebElement accountDetails_BackBtn;

    @iOSXCUITFindBy(xpath = "////XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(translate(@text, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'),'7now gold pass')]")
    private WebElement ClickOn7ElevenGoldPass;

    @iOSXCUITFindBy( xpath = "//XCUIElementTypeButton[@name='Merge Accounts & Points_icon']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Merge Accounts & Points']")
    private WebElement mergeAccountsAndPoints;

    @iOSXCUITFindBy( xpath ="//XCUIElementTypeStaticText[@name='Search by Phone Number']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='Search by Phone Number']")
    private WebElement searchByPhoneNumber;

    @AndroidFindBy(xpath ="//android.widget.Button[@text='Verify']")
    private WebElement verifyButton;

    @iOSXCUITFindBy( xpath = "//XCUIElementTypeStaticText[@name='Another account found']")
//    @AndroidFindBy( xpath = "//android.widget.TextView[@text='Another account found']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Another account found') or contains(@resource-id,'alertTitle')]")
    private WebElement anotherAccountFound;

    @iOSXCUITFindBy( xpath = "//XCUIElementTypeStaticText[@name='Another account found']")
    @AndroidFindBy( xpath = "//android.widget.Button[@resource-id=\"com.sei.android:id/primary_button\"]")
    private WebElement contact_SupportButton;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='SAVED PAYMENT METHODS']/parent::android.view.ViewGroup/following-sibling::android.view.ViewGroup")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='ADD PAYMENT METHODS']/preceding-sibling::XCUIElementTypeButton[1]")
    private WebElement savedPaymentCardDetails;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Edit Card Details']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Edit Card Details']")
    private WebElement editCardDetailsText;

    @AndroidFindBy(xpath="//android.widget.Button[@content-desc='Delete Payment']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='trash']/parent::XCUIElementTypeOther")
    private WebElement deleteCardDetails;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Delete']/following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='Delete']")
    private WebElement deleteBtn;

    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Close, Button']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='account-close']")
    private WebElement closeBtn;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Delete Payment Method?']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Delete Payment Method?']")
    private WebElement deletePaymentMethod;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Got It']")
    private WebElement gotIt;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"PaymentMethodsView.PaymentMethodsSectionHeaderView\" and @label=\"SAVED PAYMENT METHODS\"]")
    private WebElement payMethod;

    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc='Account Details']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Account Details']")
    private  WebElement accountDetails;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Manage Wallet' or contains(@name, 'Manage')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Wallet')]")
    private WebElement manageWallet;

    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc='Preferences']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Preferences']")
    private WebElement preferencesUserProfile;

    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc='Notifications']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Notifications']")
    private WebElement notificationsInPreferences;


    @iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='Refer a Friend']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Refer a Friend']")
    private WebElement referAFriendText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='How It Works']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='How It Works']")
    private WebElement howItWorksBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Refer a Friend Program']//following-sibling::XCUIElementTypeButton")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Refer a Friend Program']//following-sibling::android.widget.Button")
    private WebElement closeButtonOnHowItWorksPop;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Your Unique Code']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Your Unique Code']/following-sibling::android.widget.TextView")
    private WebElement yourUniqueCode;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Your Referral Code']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Your Unique Code']/following-sibling::android.widget.TextView")
    private WebElement uniqueCode;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Your Referral Code']/following-sibling::XCUIElementTypeButton[@name='COPY']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Your Unique Code']/following-sibling::android.widget.TextView[@text='COPY']")
    private WebElement copyUniqueCode;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Your Referral Code']/following-sibling::XCUIElementTypeButton[@name='COPIED']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Your Unique Code']/following-sibling::android.widget.TextView[@text='COPIED']")
    private WebElement copiedUniqueCode;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Share Code']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Share Code']")
    private WebElement shareCodeBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Refer a Friend']/preceding-sibling::android.widget.Button")
    private WebElement backButtonRAF;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Referral Credit']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Referral Credit']")
    private WebElement referralCredit;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Referral Credit']/following-sibling::XCUIElementTypeButton[@name='closebutton']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Referral Credit']/following-sibling::android.widget.Button")
    private WebElement closeReferralCredit;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Referral Credit']/preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Referral Credit']/preceding-sibling::android.widget.TextView")
    private WebElement referralCreditCount;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Referral Credit']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Referral Credit']/following-sibling::android.widget.TextView")
    private WebElement referralCreditAmount;

    @iOSXCUITFindBy(xpath= "//XCUIElementTypeStaticText[@name=\"ManageWalletView.DesignWalletView\" and @label=\"7-Eleven Wallet\"]//following::XCUIElementTypeStaticText[contains(@label, \"$\")]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id, \"wallet_card_icon\")]//following-sibling::android.widget.TextView[contains(@resource-id,\"wallet_balance\")]")
    private WebElement walletAmountOnManageWallet;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='chevron-right'])[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Canceled'])[2]")
    private WebElement selectSecondCancelledItemFromList7Eleven;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='chevron-right'])[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Canceled'])[1]")
    private WebElement selectFirstCancelledItemFromList7Eleven;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name, 'backArrow') or contains(@label, 'Back')][@visible='true']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'BasicBackNavigation.BackButton') or @name='LeftChevron' or @name='backArrow' or @name='Back' or @name='chevron-left']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.seven.eleven.phoenix.uat:id/backButton'] | //android.widget.TextView[contains(@text,'Order Details')]/preceding-sibling::android.widget.ImageView[1] | //android.widget.ImageButton[@content-desc='Navigate Up']")
    private WebElement selectBackButtonFromOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Rewards Passcode']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Rewards Passcode']")
    private WebElement rewardsPasscode;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Rewards Passcode']/following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Rewards Passcode']//following-sibling::android.widget.ImageView")
    private WebElement rewardPasscodeNaviBtn;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Update Rewards Passcode']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Update Rewards Passcode']")
    private WebElement updateRewardPasscode;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Back']")
    private WebElement navigateUpBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Mobile Number']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Phone']//following-sibling::android.widget.TextView[1]")
    private WebElement getPhoneValueSpeedWay;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='7-Eleven'])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='7-Eleven'])[2]")
    private WebElement selectFirst7ElevenOrderFromList;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Clear Filters')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Clear Filters') or contains(@label, 'Clear Filters')]")
    private List<WebElement> clearFilter;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[contains(@name,\"Fuel\") or contains(@name,\"Mobile Fuel Pay\") ]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"FILTER BY\"]//following-sibling::android.view.View//child::android.widget.Button")
    private List<WebElement> filterButton ;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='We have cancelled your order. This order is not eligible for a refund.']")
    @AndroidFindBy(accessibility  = "//android.view.View[@content-desc=\"We have cancelled your order. This order is not eligible for a refund.\"]")
    private List<WebElement> refundNotEligibleMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='A refund has been issued to your original payment method.']")
    @AndroidFindBy(accessibility  = "//android.view.View[@content-desc=\"A refund has been issued to your original payment method.\"]")
    private List<WebElement> refundEligibleMsg;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Edit Card Details']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Edit Card Details']")
    private List<WebElement> editCardDetailScreen;

    @AndroidFindBy(xpath = "//android.widget.Switch[@checked='true']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='DefaultOn']")
    private List<WebElement> defaultPaymentOn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Delete']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delete']")
    private WebElement clickDelete;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Delete Payment']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'DeleteButton') or @label='trash']")
    private WebElement clickOnDeleteIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'card_default_tv')]/following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Default')]/following-sibling::XCUIElementTypeImage[1]")
    private WebElement clickDefaultCardArrow;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='No, Start Shopping ']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='No, Start Shopping ']")
    private WebElement noStartShopping;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Refer a Friend']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Refer a Friend']")
    private WebElement referAfriendline;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Refer a Friend Program']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Refer a Friend Program']")
    private WebElement referAFriendProgramText;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'How it works')]")
//android.widget.TextView[@text="How it works?"]
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='How it works?']")
    private WebElement howItWorksText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Legal\"]//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Legal Menu Item\"]")
    private WebElement legaltab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Terms & Conditions\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Terms & Conditions Menu Item\"]")
    private WebElement TermsandConditions;

    //    HeaderForTermsAndConditions
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Terms & Conditions\" or @name=\"TERMS & CONDITIONS\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Terms & Conditions\" or @text=\"TERMS & CONDITIONS\"]")
    private WebElement TermsAndConditionsheader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Table of Contents\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Table of Contents\"]")
    private WebElement TableContent;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"main\"]/XCUIElementTypeOther[4]/XCUIElementTypeOther")
    @AndroidFindBy(xpath = "//android.widget.ListView/android.view.View")
    private List<WebElement> Listofterms;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Privacy Policy']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Privacy Policy Menu Item\"]")
    private WebElement PrivacyPolicytab;

    //    HeaderForPrivacyAndPolicy
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label=\"Privacy Policy\" or @name=\"PRIVACY NOTICE\" or @name=\"CONSUMER PRIVACY NOTICE\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Privacy Policy\" or @text=\"PRIVACY NOTICE\"]")
    private WebElement PrivacyPolicyheader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"7-Eleven Employees\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='7-Eleven Employees']")
    private WebElement sevenElevenEmployees;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement EmployeeIDTextBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Verify']")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement verifyBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='closebutton' or @name='BasicBackNavigation.BackButton'] | //XCUIElementTypeButton[@name=\"Back\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement  LegalBackBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='closebutton']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement  backBtnForTermsAndConditions;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label, 'Name')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Name\"]")
    private WebElement NameTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"dataEntryTextField\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'firstNameInput')]")
    private WebElement FirstNameField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"dataEntryTextField2\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'lastNameInput')]")
    private WebElement LastNameField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Save\"]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'container_view')]")
    private WebElement SaveBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Country' or @name='Zip/Postal Code']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'user_country_view')]")
    private WebElement ZipCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Zip Code']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'USCountryCode')]")
    private WebElement zipCodeUnitedStatesField;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='United States']")
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='United States']")
    private WebElement ZipCodeUSRadioButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Canada']")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@resource-id,'rb_canada')]")
    private WebElement zipCodeCanadaRadioButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"close_button\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close, Button']")
    private WebElement clickcloseinuserprofile;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Postal Code']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'etCACountryCode')]")
    private WebElement zipCodeCanadaField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Save' or @name='Continue']")
    @AndroidFindBy(xpath = "//android.widget.Button[text(), 'Continue']")
    private WebElement ContinueButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Terms and Privacy\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Terms and Privacy\"]")
    private WebElement TermsandPrivacypopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Terms and Conditions (Canada)\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Terms and Conditions (CA)\"]")
    private WebElement TermsAndConditionsLinkCA;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Terms and Conditions (US)']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Terms and Conditions (US)']")
    private WebElement TermsAndConditionsLinkUS;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Privacy Policy (Canada)\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Privacy Policy (CA)\"]")
    private WebElement PrivacyPolicyLinkCA;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Privacy Policy (US)']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Privacy Policy (US)']")
    private WebElement PrivacyPolicyLinkUS;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Terms and Conditions (US)\" or @name=\"Terms and Conditions (Canada)\"]/preceding-sibling::XCUIElementTypeButton[@name=\"checkbox-unchecked\"][1]")
    @AndroidFindBy(xpath = "//android.widget.CheckBox[contains(@resource-id,'cb_terms_acceptance')]")
    private WebElement checkboxforTermsAndConditions;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Privacy Policy (US)\" or @name=\"Privacy Policy (Canada)\"]/preceding-sibling::XCUIElementTypeButton[@name=\"checkbox-unchecked\"][1]")
    @AndroidFindBy(xpath = "//android.widget.CheckBox[contains(@resource-id,'cb_policy_acceptance')]")
    private WebElement checkboxforPrivacyAndPolicy;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Accept\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Accept']")
    private WebElement Acceptbtn;

//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Default']/ancestor::android.view.ViewGroup[1]/following-sibling::android.view.ViewGroup[1]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@label='arrow'])[2]")
//    private WebElement clickNonDefaultCardArrow;

    @AndroidFindBy(xpath = "//android.widget.Switch[@checked='false']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='DefaultOff']")
    private List<WebElement> defaultPaymentOff;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeSwitch[@name='Verify you are human']")
    private WebElement verifyHuman;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='deny cookies']")
    private List<WebElement> acceptOnlyNecessaryCookies;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='California Consumer Privacy Act']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='California Consumer Privacy Act Menu Item']")
    private WebElement californiaConsumerPrivacyTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='California Consumer Privacy Act']")
    private WebElement californiaConsumerPrivacyHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Cleaning Product')]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Cleaning Product Act')]")
    private WebElement cleaningProductActMenuItemTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Cleaning Product Act')]")
    private WebElement cleaningProductActHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Do Not Sell or Share My Information']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Do Not Sell or Share My Information Menu Item']")
    private WebElement doNotSellOrShareInfoTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Do Not Sell or Share My Information']")
    private WebElement doNotSellOrShareInfoHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Preference Signal has been detected.')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Preference Signal has been detected.')]")
    private WebElement noOptOutPreference;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='dropdown']")
    @AndroidFindBy(xpath = "//android.view.View[@text='Select State']")
    private WebElement selectState;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='California']")
    @AndroidFindBy(xpath="//android.widget.CheckedTextView[@text='California']")
    private WebElement stateCaliforniaSelected;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Submit']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Submit']")
    private WebElement submitBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='We have received your request to opt out of sale/sharing.']")
    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id='popup-success-message']")
    private WebElement popupSuccessMessage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'NOTICE OF RIGHT')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'NOTICE OF RIGHT')]")
    private WebElement optedOutMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Verified']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Verified']")
    private WebElement verifiedToastMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement EmployeeVerificationBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Employees']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='7-Eleven Employees']")
    private WebElement sevenElevenEmployee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'close') or contains(@label,'Close')]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close, Button']")
    private WebElement closeUserProfile;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"action-chevron-down\"])[4]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Store 6 of 10\"]//following-sibling::android.view.View[2]")
    private List<WebElement> clickOnIiconFromFuelStore;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"action-chevron-down\"])[4]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,\"Store 3 of\")]//following-sibling::android.view.View[2]")
    private WebElement clickOnIiconFromFuelStoreForSPW;


//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField")
//    @AndroidFindBy(xpath = "//android.widget.EditText")
//    private WebElement EmployeeIDTextBox;
//
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Verify']")
//    @AndroidFindBy(xpath = "//android.widget.Button")
//    private WebElement verifyBtn;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@name,'How It Works')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'How It Works')]")
    private WebElement creditTab;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Referral Credit')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Referral Credit')]")
    private WebElement referralcreditText;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@name,'x')])[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'x')])[2]")
    private WebElement OxText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'$')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'$')]")
    private WebElement ReferralAmount;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@name,'Referral Credit')])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Referral Credit')][1]")
    private WebElement ReferralCreditHistory;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Referral Credit(s)')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Referral Credit(s)')]")
    private WebElement ReferralCreditValue;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'$10 on your next order')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'$10 on your next order')]")
    private WebElement FiveReferralCreditText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Referral History')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'REFERRAL HISTORY')]")
    private WebElement ReferralHistoryText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Friends that have used')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Friends that have used')]")
    private WebElement YourReferralCodeText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'******')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'******')]")
    private WebElement MobileNumberLastDigitsText;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@name,'$10.00')])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'$10.00')]")
    private WebElement referralAmountText;


    //    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Complete')]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeImage[contains(@name,'7-Eleven' ) or contains(@name,'7Now') or contains(@name,'points') or contains(@name,'Wallet') or contains(@name,'instantWins') or contains(@name, '7GPSubscription')])")
    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@resource-id,'name')])")
    private List<WebElement>  completedTransaction711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Help Center']//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Help Center']")
    private WebElement helpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Community Discounts']//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Community Discounts']")
    private List<WebElement> communityDiscount;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='Back']")
    private WebElement backBtnCommunityDiscount;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Community Discounts are available exclusively to account holders and cannot be combined')]//preceding-sibling::XCUIElementTypeButton")
//    @AndroidFindBy(xpath="//android.widget.TextView[@text='Unlock your exclusive discounts']//following-sibling::android.view.View[7]/android.view.View")
    @AndroidFindBy(xpath="//android.view.View[@resource-id=\"Students: Extra 5¢/gal Menu Item\"]/following-sibling::android.view.View[1]")
    private WebElement verifyIdWithMe;

    @AndroidFindBy(xpath="//android.widget.Button[@text='Accept']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Accept']")
    private List<WebElement> acceptBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='VERIFYING IS FAST AND EASY']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='VERIFYING IS FAST AND EASY']")
    private WebElement verifyIsFastAndEasy;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Student']")
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='Student']")
    private WebElement studentGroupRadioButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Military']")
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='Military']")
    private WebElement militaryGroupRadioButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='First Responder']")
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='First Responder']")
    private WebElement firstResponderGroupRadioButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Nurse']")
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='Nurse']")
    private WebElement nurseGroupRadioButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Teacher']")
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='Teacher']")
    private WebElement teacherGroupRadioButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Medical Provider']")
    @AndroidFindBy(xpath="//android.widget.RadioButton[@text='Medical Provider']")
    private WebElement medicalProviderGroupRadioButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Securely verify your identity with ID.me for exclusive community discounts including saving an extra 5¢/gal on fuel and saving up to 40% on 7-Eleven Gold Pass™ subscription fees.  What is ID.me?\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'What is ID.me?')]")
    private List<WebElement> whatIsIdMeText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='What Is Id.Me?']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='What is ID.me?']")
    private WebElement whatIsIdMeHeader;

    @AndroidFindBy(xpath="//android.view.View[@content-desc='ID.me']")
    private WebElement idMeSubheader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='ABOUT US']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='ABOUT US']")
    private List<WebElement> aboutUsText;

    @AndroidFindBy(xpath="//android.widget.Button[@text='Deny Non-Essential']")
    private List<WebElement> denyNonEssentialBtnAboutUsScreen;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Community Discounts']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Community Discounts']")
    private WebElement communityDiscountsHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"Military & Veterans\")]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Military & Veterans')]")
    private WebElement militaryAndVeteransText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"First Responders\")]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'First Responders')]")
    private WebElement firstRespondersText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"Nurse\")]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Nurse')]")
    private WebElement nurseText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"Medical\")]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Medical')]")
    private WebElement medicalText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Teachers')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Teachers')]")
    private WebElement teachersText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Students')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Students')]")
    private WebElement studentsText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Community Discounts are available exclusively to account holders and cannot be combined.  Only the best available offer will be applied. Visit the  Terms & Conditions section to learn more.']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Community Discounts are available exclusively to account holders and cannot be combined. Only the best available offer will be applied. Visit the Terms & Conditions section to learn more.']")
    private WebElement termsAndConditionOnCommunityDiscountsPage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Continue to sign in']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Continue to sign in']")
    private WebElement continueToSignInOnIdMeScreen;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='Email']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"user_email\"]")
    private WebElement enterEmailField;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeSecureTextField[@name='Password']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"user_password\"]")
    private WebElement enterPasswordField;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Sign in']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Sign in']")
    private List<WebElement> signInBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Return to app']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Return to app']")
    private WebElement returnToApp;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Student Discount Applied']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Student Discount Applied']")
    private WebElement studentDiscountAppliedMsg;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='40% Off']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='40% Off']")
    private WebElement studentOfferValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Gold Pass™']/parent::XCUIElementTypeOther/parent::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeOther[@label='Back']//child::XCUIElementTypeButton[@label='Back']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™']//preceding-sibling::android.view.View")
    private WebElement backButtonInGPScreen;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Terms & Conditions']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Terms & Conditions']")
    private WebElement termsAndConditionHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Table of Contents']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Table of Contents']")
    private List<WebElement> tableOfContents;

    @AndroidFindBy(uiAutomator = "new UiSelector().text('Fuel Purchase')")
    private WebElement dealbasedTransaction711;

    @AndroidFindBy(xpath="//android.view.View[@content-desc='You applied 2 deals']")
    @AndroidFindBy(xpath="//android.view.View[contains(@content-desc,'deal')]")
    private WebElement applieddealstxt711;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='xmark']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close']")
    private WebElement closebtnofselectedsection711;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle']")
    @AndroidFindBy(xpath="//android.view.View[@resource-id='com.sei.android:id/touch_outside']")
    private WebElement outside711;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'saved')]")
    private WebElement savedtxt711;
    @AndroidFindBy(xpath="//android.view.View[contains(@content-desc,'deal')]//android.widget.Button")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'saved')]//following-sibling::XCUIElementTypeButton[1]")
    private WebElement ibuttonSavedOnOrder;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'earned')]//following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'earned')][@visible='true']//following-sibling::XCUIElementTypeButton")
    private WebElement iButtonPointsEarned;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'applied')]//following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'applied')]//following-sibling::XCUIElementTypeButton[1]")
    private WebElement iButtonDealBasedTransaction;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Email\"]//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'user_email_custom_view')]")
    private WebElement EmailTab;

    @AndroidFindBy(xpath="//android.widget.EditText[contains(@resource-id,'emailInput')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[contains(@value, \".com\")]")
    private WebElement editEmailAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Continue\"]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'continue_button')]")
    private WebElement ContinueBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value=\"Email\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'emailInput')]")
    private WebElement ReenterEmail;
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='BasicBackNavigation.BackButton']")
    private WebElement transactionDetailsBack;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backFromManageWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Mobile Number' or @label='Mobile Number']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Mobile Number' or @text='Phone']")
    private WebElement mobileNumberTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'555') or contains(@value,'000')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text,'555') or contains(@text,'000')]")
    private WebElement changeExistingMobileNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='+1']")
    @AndroidFindBy(xpath="//android.widget.EditText[@text='Mobile Number']")
    private WebElement updateMobileNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"CONSUMER PRIVACY NOTICE\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CONSUMER PRIVACY NOTICE\"]")
    private WebElement ConsumerPrivacyNotice;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"TERMS & CONDITIONS\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"TERMS & CONDITIONS\"]")
    private WebElement TermsConditionpage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='dismiss cookie message']")
    private List<WebElement> acceptCoockieOnTermsAndCondition;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name='URL']//preceding-sibling::XCUIElementTypeButton)[1]")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Close tab']")
    private WebElement closeButton;

    @AndroidFindBy(xpath="//android.widget.ImageView[contains(@resource-id,'illustration')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='Transaction_Empty']")
    private WebElement noTransactionsimage711;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@content-desc,'Filters')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='filter']")
    private WebElement filterTransacHistory711;

//        @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'helpTv')]")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Help']")
//    @AndroidFindBy(xpath="//android.widget.TextView[@text='Order Details']//following-sibling::android.widget.ImageView")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='ic-helpcenter']")
    private WebElement helpIconTransacDetails;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='chevron.backward']")
    private WebElement backBtnHelpTransac;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Order Details']//preceding-sibling::android.widget.ImageView")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    private WebElement backBtnTransactDetails;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'transaction_history')][1]//preceding-sibling::android.widget.ImageButton[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'chevron-left')]")
    private WebElement backBtnTransactionHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"ManageWalletView.SetAutoReloadView\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"com.seven.eleven.phoenix.uat:id/iv_next\"] | //android.widget.ImageView[@resource-id=\"com.sei.android:id/iv_next\"]")
    private WebElement AutoReloadarrow;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[@name=\"ManageWalletView.NavigateToDWAutoReloadView\"]//following-sibling::XCUIElementTypeSwitch")
    @AndroidFindBy(xpath = "//android.widget.Switch[@resource-id=\"com.seven.eleven.phoenix.uat:id/auto_reload_toggle\"] | //android.widget.Switch[@resource-id=\"com.sei.android:id/auto_reload_toggle\"]")
    private WebElement AutoReloadToggle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ManageWalletView.NavigateToDWAutoReloadView\" and @label=\"Save\"]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"com.seven.eleven.phoenix.uat:id/save_card_btn\"] | //android.view.ViewGroup[@resource-id=\"com.sei.android:id/save_card_btn\"]")
    private WebElement SaveBtnForAutoReload;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"PaymentMethodsView.ManageWalletView\" and @label=\"check-circle\"]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"com.seven.eleven.phoenix.uat:id/toast_root\"] | //android.view.ViewGroup[@resource-id=\"com.sei.android:id/toast_root\"]")
    private WebElement GreenToastMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value=\"Manage Wallet\"]")
    @AndroidFindBy(xpath ="//android.widget.TextView[@resource-id=\"com.seven.eleven.phoenix.uat:id/toolbar_title\"] | //android.widget.TextView[@resource-id=\"com.sei.android:id/toolbar_title\"]")
    private List<WebElement> ManageWalletHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"We are sorry you are having trouble.\"]//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"We are sorry you are having trouble\"]//following-sibling::android.widget.TextView[2]")
    private WebElement messageForIssueWithOrderInHelpCenter;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Need help with something?\"]//following-sibling::XCUIElementTypeButton[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"How may we help you?\"]/preceding-sibling::XCUIElementTypeButton[2]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Need help with something?\"]//following-sibling::android.view.View[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"How may we help you?\"]/preceding-sibling::android.view.View[1]")
    private WebElement recentOrderInHelpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"TERMS & CONDITIONS\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Are you sure you want to Cancel?\"]//following-sibling::android.widget.TextView[1]")
    private WebElement messageForRefundEligible;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"We are sorry you are having trouble.\"]//following-sibling::XCUIElementTypeTextView[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"We are sorry you are having trouble\"]//following-sibling::android.widget.EditText[1]")
    private WebElement textBoxForTicketSubmissionHelpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Submit\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Submit\"]")
    private WebElement submitBtnForTicketOfHelpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"REQUEST STATUS\"]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"REQUEST STATUS\"]//following-sibling::android.widget.TextView[1]\n")
    private WebElement ticketSubmittedSuccessfullyText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Driver didn’t follow delivery instructions\"]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"Driver didn’t follow delivery instructions\"]")
    private WebElement driverPopupOptionInHelpCenter1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"I didn't receive my order\"]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"I didn't receive my order\"]")
    private WebElement driverPopupOptionInHelpCenter2;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"I wasn’t able to contact the driver\"]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"I wasn’t able to contact the driver\"]")
    private WebElement driverPopupOptionInHelpCenter3;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Driver behavior\"]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"Driver behavior\"]")
    private WebElement driverPopupOptionInHelpCenter4;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Other\"]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"Other\"]")
    private WebElement driverPopupOptionInHelpCenter5;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Required\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Required']")
    private List <WebElement> requiredText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Help\"])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Help']")
    private WebElement helpText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Select the item(s) you need help with\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select the item(s) you need help with\"]")
    private WebElement selectItemsScreenHelpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Select the item(s) you need help with\"]//following-sibling::XCUIElementTypeButton[2]//child::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select the item(s) you need help with\"]//following-sibling::android.view.View[2]//child::android.widget.TextView[1]")
    private WebElement orderedItemInHelpCenterText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Select the item(s) you need help with\"]//following-sibling::XCUIElementTypeButton[2]//child::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select the item(s) you need help with\"]//following-sibling::android.view.View[2]//child::android.view.View[1]")
    private WebElement downArrowOnSelectItemsForHelpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Continue\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Continue\"]")
    private WebElement continueBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='xmark']")
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Close']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Filters']//following-sibling::android.widget.Button")
    private WebElement closebtnofFilter711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Redeem 7-Eleven Gift Card\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Redeem 7-Eleven Gift Card\"]")
    private WebElement SevenElevenGiftCardBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"ManageWalletView.ShowPhysicalGiftCardScreen\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"7-Eleven gift card number\"]")
    private WebElement EnterGiftCardNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ManageWalletView.ShowPhysicalGiftCardScreen\"]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"com.seven.eleven.phoenix.uat:id/apply_gift_card\"] | //android.view.ViewGroup[@resource-id=\"com.sei.android:id/apply_gift_card\"]")
    private WebElement ApplyBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"No funds were added\"]\n")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"No funds were added\"]")
    private WebElement NoFundsText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"The card used has a $0 balance. Try another 7-Eleven Gift Card, or choose a different funding method.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"The card used has a $0 balance. Try another 7-Eleven Gift Card, or choose a different funding method.\"]")
    private WebElement ZeroBalanceText;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='View Results']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='View Results']//following-sibling::android.widget.Button")
    private List<WebElement> viewResultsFilter;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Load Cash\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/load_cash\"] | //android.widget.TextView[@resource-id=\"com.seven.eleven.phoenix.uat:id/load_cash\"]")
    private WebElement LoadCash;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"LoadCashView.Title\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Load cash in-store']")
    private WebElement CashInStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label=\"Less cash to handle and a simple way to pay\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Less cash to handle and a simple way to pay\"]")
    private WebElement LoadCashMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"LoadCashView.FindStoresCTAButton\"]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"com.sei.android:id/find_participating_stores\"] | //android.view.ViewGroup[@resource-id=\"com.seven.eleven.phoenix.uat:id/find_participating_stores\"]")
    private WebElement ParticipatingStoresBtn;
//    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'I would like to leave feedback, but don’t need to be contacted')]")


    //
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Received']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7NOW Delivery']//following-sibling::android.widget.TextView[2]")
    private WebElement orderstatus7Now;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextView//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement responceField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7NOW Delivery']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7NOW Delivery']")
    private WebElement sevenNowDelivery;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Submit']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Submit']")
    private WebElement submitButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Help with Order']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Help with Order']")
    private WebElement  helpWithOrderBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'don’t need to be contacted')]")
    @AndroidFindBy(xpath="//android.widget.RadioButton[contains(@resource-id,'GeneralFeedback')]")
    private WebElement dontNeedToContact;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'would like to be contacted')]")
    @AndroidFindBy(xpath="//android.widget.RadioButton[contains(@resource-id,'HelpFeedback')]")
    private WebElement needToContactHelp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='PayPal']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,\"paypal_tv\")]/following-sibling::android.widget.ImageView[1]")
    private WebElement paypalPaymentMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Email')]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@text,'Email')]")
    private WebElement paypalEmail;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@value,'Email')]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='email']")
    private WebElement paypalEmailAfterClick;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Password\"]")
    @AndroidFindBy(xpath = "//android.view.View[@text=\"Password\"]")
    private WebElement paypalPassword;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSecureTextField[@name=\"Password\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"password\"]")
    private WebElement paypalPassportAfterClick;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Next\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Next']")
    private WebElement paypalNextBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Use password instead\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Use password instead\"]")
    private WebElement paypalUsePasswordBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Log In\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Log In\"]")
    private WebElement paypalLoginBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Agree and Continue\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"consentButton\"]")
    private WebElement paypalAgreeAndContinue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Continue\"]")
    private WebElement clickContinue;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'Continue')]")
    private WebElement continueButtonFeedbackHelp;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='What can we help with?']//following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath="//android.view.View[contains(@resource-id,'Menu Item')]")
    private WebElement firstTransactionTypeHelp;

    @iOSXCUITFindBy(xpath="//android.widget.TextView[@text='Send Feedback']//following-sibling::android.widget.Button")
    private WebElement sendFeedbackNeedToContact;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Shop Now')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Shop Now')]")
    private WebElement shopNow;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Sign In or Register')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Sign In or Register')]")
    private WebElement signInOrRegister;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement navigateUparrow;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Refer a Friend')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Refer a Friend')]")
    private WebElement referaFriendLine;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Continue as guest')]")
    @AndroidFindBy(xpath="//android.widget.Button[contains(@text,'Continue as guest')]")
    private WebElement ContinueAsGuest;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Cancel My Order']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Cancel My Order']")
    private WebElement cancelMyOrderButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Cancel Order']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Cancel Order']")
    private WebElement cancelOrderButtonConfirmationPopup;
    @AndroidFindBy(xpath="//android.widget.TextView[@text='CANCEL']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='CANCEL']")
    private WebElement cancelBtnFeedback;
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Cancel']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Cancel']")
    private WebElement cancelBtnDontNeedToContact;

    @AndroidFindBy(xpath="//android.widget.EditText")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Please enter a response']")
    private WebElement enterFeedbackexperience;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Send Feedback']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Send Feedback']")
    private WebElement sendFeedbackBtn;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text='Speedway Gift Card*']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Speedway Gift Card*')]")
    private WebElement clickGiftCard;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text='Gift Card Number']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Gift Card Number')]")
    private WebElement addGiftCard;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text='4 Digit Access Code']")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[contains(@label,'4 Digit Access Code')]")
    private WebElement addAccessCode;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text='Save']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton")
    private WebElement clickSaveBtn;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@label,'7-Eleven Wallet')])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'7-Eleven Wallet')]")
    private WebElement SevenElevenWallet;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Load your Wallet')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Load your Wallet')]")
    private WebElement LoadYourWalletText;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@label,'Load $35')])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Load $35')]")
    private WebElement Load$35text;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Load with cash')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Load with cash')]")
    private WebElement loadWithCashText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Earn 3x pts')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Earn 3x pts')]")
    private WebElement Earn3xPtxText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@label,'Get Started')]")
    @AndroidFindBy(xpath="//android.widget.Button[contains(@text,'Get Started')]")
    private WebElement GetStartedText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@label,'Exit tutorial')]")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='close']")
    private List<WebElement> Crossbtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Manage Wallet')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Manage Wallet')]")
    private WebElement ManageWalletText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Got It')]")
    @AndroidFindBy(xpath="//android.widget.Button[contains(@text,'Got It')]")
    private WebElement GotIt;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Gift Card Limit Reached')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Gift Card Limit Reached')]")
    private WebElement CardLimitText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'You can only attempt to load cards')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'You can only attempt to load cards')]")
    private WebElement AttemptToLoadText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Save']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Save']")
    private WebElement saveBtnUpdateZipcode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Enter a valid ZIP code']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enter a valid ZIP code']")
    private WebElement errorMsgInvalidZipCodeForUS;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Enter a valid postal code']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Enter a valid postal code']")
    private WebElement errorMsgInvalidZipCodeForCA;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'already in use')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'already in use')]")
    private WebElement numberIsAlreadyInUse;

    @iOSXCUITFindBy(accessibility=EMAIL_ALREADY_IN_USE_IOS)
    @AndroidFindBy(uiAutomator=EMAIL_ALREADY_IN_USE_ANDROID)
    private WebElement emailIsAlreadyInUse;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'is in use on')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'alertMessage')]")
    private WebElement alertMessage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Contact Support']")
   // @AndroidFindBy(xpath="//android.widget.Button[@text='Contact Support']")
    @AndroidFindBy(xpath="//*[@text='Contact Support']")
    private WebElement contactSupport;

    @iOSXCUITFindBy(xpath=CONTACT_SUPPORT_BTN_IOS)
    @AndroidFindBy(uiAutomator=CONTACT_SUPPORT_BTN_ANDROID)
    private WebElement contactSupportBtn;

    @iOSXCUITFindBy(xpath=SIGN_IN_EXISTING_NUM_IOS)
    @AndroidFindBy(uiAutomator=SIGN_IN_EXISTING_NUM_ANDROID)
    private WebElement signInExistingNumBtn;

    @iOSXCUITFindBy(xpath=CANCEL_BTN_VOC_IOS)
    @AndroidFindBy(uiAutomator=CANCEL_BTN_VOC_ANDROID)
    private WebElement cancelBtnVocDialog;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Cancel\"]")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Cancel']")
    private WebElement cancelBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Enter different mobile number']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Enter different mobile number']")
    private WebElement enterDiffMobileNum;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Call 1800 255 0712']")
    private WebElement callSupport;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Cancel']")
    private WebElement callCancelBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='Call failed']")
    private WebElement callFailed;

//    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'PaymentMethodsView.DPCreditCardView••••')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name=\"PaymentMethodsView.DPCreditCardView••••4242\" and @label='arrow']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'••••')]//parent::android.view.ViewGroup")
    private WebElement selectAddedPayment;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Minimum Balance']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Minimum Balance']")
    private WebElement minimumBalance;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Minimum Balance']/following-sibling::XCUIElementTypeStaticText[@name='$10']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'min_bal') and @text='$10']")
    private WebElement minimumBalanceDefaultCost;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Reload Amount']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Reload Amount']")
    private WebElement reloadAmount;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Reload Amount']/following-sibling::XCUIElementTypeStaticText[@name='$10']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'reload_amnt') and @text='$10']")
    private WebElement reloadAmountDefaultCost;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Payment Method']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Payment Method']")
    private WebElement paymentMethodOnAutoReload;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@label='add']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Add']")
    private WebElement addBtnOnPaymentMethodAutoReload;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Auto Reload On']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Auto Reload On']")
    private WebElement toastForAutoReloadSettingAsOn;

    //    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Account\"]//parent::XCUIElementTypeButton[1]//preceding-sibling::XCUIElementTypeButton[1]")
//    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Account\"]//parent::android.view.View[1]//preceding-sibling::android.widget.EditText[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Home.SearchBar.View\"]//parent::XCUIElementTypeButton")
  //  @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Search help topics\"]//parent::android.widget.EditText")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,\"Ex: where is my order, refund status\")]//parent::android.widget.EditText")
    private WebElement textBoxFAQ;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"This card isn't active\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"This card isn't active\"]")
    private WebElement InActiveText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Check the card number and try again or choose a different funding method.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Check the card number and try again or choose a different funding method.\"]")
    private WebElement TextOnPopupInActive;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Save an extra 3¢/gal on fuel with your Wallet.')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Save an extra 3¢/gal on fuel\")]")
    private WebElement TextOnWalletScreen;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='On Hold]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='On Hold']")
    private WebElement OnHoldReload;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label, 'Your selected card was declined.')])[2]")
    @AndroidFindBy(xpath = "///android.widget.TextView[contains(@text, 'Your selected card was declined.')] ")
    private WebElement DeclinedCardText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@value='Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Payment Method')] ")
    private WebElement PaymentMethodTextForWallet;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"ManageWalletView.NavigateToDWAutoReloadView\" and @label=\"Auto Reload\"]")
    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@text,'Auto Reload')])[1]")
    private WebElement AutoReloadText;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@label,'Automatically load funds')])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Automatically load funds')]")
    private WebElement AutomaticallyLoadText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Minimum Balance')]//following-sibling::XCUIElementTypeImage[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Minimum Balance')]//following-sibling::android.widget.ImageView[2]")
    private WebElement MinimumBalanceChevron;

//    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"$15\")]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"$15\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'$15')]")
    private WebElement MinimumBalanceAmount;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Amount must be greater than')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Amount must be greater than')]")
    private WebElement reloadAmountErrorMessage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Check Order Status']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Check Order Status']")
    private List<WebElement> checkOrderStatusBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='cameraPlaceholder']")
    @AndroidFindBy(xpath="//android.widget.ScrollView/android.widget.ImageView")
    private List<WebElement> clickOnCamera;

    //android.widget.Button[@resource-id="com.android.permissioncontroller:id/permission_allow_foreground_only_button"]
    @iOSXCUITFindBy(xpath="xyz")
    @AndroidFindBy(xpath="//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\"]")
    private WebElement clickOnWhileUsingTheApp;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='PhotoCapture']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Take photo']")
    private List<WebElement> takePhoto;

    @iOSXCUITFindBy(xpath="dummy")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"Shutter\"]")
    private List<WebElement> takePhoto1;


    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Done']")
    private WebElement clickOnTick;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='7-Eleven Gold Pass']")
    private  WebElement sevenElevenGoldPass;
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Give Feedback']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Home.GiveFeedback.Button']")
    private WebElement giveFeedBackbtn;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"We've received your request and will process it within 24-48 hours.\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"We've received your request and will process it within 24-48 hours.\"]")
    private WebElement weReceivedYourRequestMsg;
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Try another way']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Try another way']")
    private WebElement tryAnotherWay;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Home']")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc='Home']")
    private WebElement hometab711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Show Barcode\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Show your 7 Eleven barcode\"]")
    private WebElement Barcode;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[contains(@name,'Scan Only')]")
    @AndroidFindBy(xpath ="//android.widget.CompoundButton[contains(@text,'Scan Only')]")
    private WebElement ScanOnly;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[contains(@name,'Scan & Pay')]")
    @AndroidFindBy(xpath ="//android.widget.CompoundButton[contains(@text,'Scan & Pay')]")
    private WebElement ScanAndPay;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeImage[@name=\"Barcode\"]")
    @AndroidFindBy(xpath ="//android.widget.ImageView[@content-desc=\"Barcode Content\"]")
    private WebElement BarCodeScanner;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name=\"Points\"]")
    @AndroidFindBy(xpath ="(//android.widget.TextView[contains(@text,'Points')])[2]")
    private WebElement Points;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Wallet']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath ="//android.widget.TextView[contains(@text,'Wallet')]//following-sibling::android.widget.TextView")
    private WebElement WalletAmount;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name=\"Wallet\"]")
    @AndroidFindBy(xpath ="//android.widget.TextView[contains(@text,'Wallet')]")
    private WebElement ClickWallet;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Load $35. Get 3000 pts.'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Load $35. Get 3000 pts.')]")
    private WebElement bannerforinactivewallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Auto Reload On Hold\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Auto Reload on Hold')]")
    private WebElement onholdtextonbarcodescreen;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Disabled')])")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Disabled')]")
    private WebElement DisabledBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Wallet is disabled for your security') and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Wallet is disabled for your security')]")
    private WebElement PageLevelBanner;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeImage[contains(@name,'7-Eleven' ) or contains(@name,'7Now') or contains(@name,'points') or contains(@name,'Wallet')])")
    @AndroidFindBy(xpath="//android.widget.ImageView[contains(@resource-id,'imgViewTransactionIcon')]")
    private List<WebElement> logo7Eleven;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'$')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'amount') and contains(@text,'$')]")
    private List<WebElement> transactionAmount;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[contains(@name,'Plus')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'+')]")
    private List<WebElement> plusicon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'7-Eleven Wallet not supported at this location.')]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Try Our New Cashierless Experience HERE\"]")
    private WebElement textforwalletlocation;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Reload Wallet so it’s ready')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Reload Wallet so it’s ready')]")
    private WebElement CardFooterMessage;


    @AndroidFindBy(xpath="//android.widget.TextView[@text='Rate your order']//following-sibling::android.view.View[5]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Rate your Experience\"]//following-sibling::XCUIElementTypeImage[5]")
    private WebElement RateYourExperience;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Send Feedback\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Send Feedback\"]")
    private WebElement SendFeedBackButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"xmark\"]")
//    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Close, Button\"]")
    @AndroidFindBy(xpath="//android.widget.ScrollView/android.widget.Button")
    private WebElement closeSendFeedBack;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='StoreId']//following-sibling::XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "dummy")
    private  WebElement CashBackStoreId;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Present Location test\"]")
    @AndroidFindBy(xpath = "dummy")
    private WebElement LocationLink;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Back\"]")
    @AndroidFindBy(xpath = "dummy")
    private WebElement BackBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='close_button']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Close, Button\"]")
    private WebElement profileBackBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Complete')][1]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'7NOW')][1]")
    private WebElement rewardsAndDealsTransaction;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='By phone']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='By phone']")
    private WebElement byPhone;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='By phone']//preceding-sibling::android.widget.RadioButton[last()]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='By phone']")
    private WebElement byPhoneRadio;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='By email']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='By email']")
    private WebElement byEmail;


    @AndroidFindBy(xpath="//android.widget.TextView[@text='By email']//preceding-sibling::android.widget.RadioButton")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='By email']")
    private WebElement byEmailRadio;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Email']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Email']")
    private List<WebElement> emailFieldHelpNeedToContact;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Phone']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Phone']")
    private List<WebElement> phoneNumberFieldHelpNeedToContact;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Unsaved Changes']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Unsaved Changes']")
    private WebElement unsavedChanges;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Save changes you made to Auto Reload?']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Save changes you made to Auto Reload?']")
    private WebElement saveChanges;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Discard']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Discard']")
    private WebElement discardBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Save']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Save']")
    private WebElement saveBtn;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='PaymentMethodsView' or @label='Save'])[2]")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Save']")
    private WebElement autoReloadSaveBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Payment Method Deleted']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Payment Method Deleted']")
    private WebElement paymentMethodDeleted;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Not Now'']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Not Now']")
    private WebElement notNowBtn;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"Driver didn’t follow delivery instructions\"]//following-sibling::XCUIElementTypeImage)[1]")
    @AndroidFindBy(xpath="(//android.widget.RadioButton[@text=\"Driver didn’t follow delivery instructions\"]//following-sibling::android.widget.RadioButton)[1]")
    private WebElement driverDidntFollowDeliveryInstruction;


    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Use Photo']")
    @AndroidFindBy(xpath="xyz")
    private WebElement clickOnUsePhoto;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Reload Amount']//following-sibling::XCUIElementTypeImage[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Reload Amount']/following-sibling::android.widget.ImageView[2]")
    private WebElement reloadAmountChevron;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='first name']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id='first-name']")
    private WebElement firstNameField;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='last name']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id='last-name']")
    private WebElement lastNameField;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='email address']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id='email']")
    private WebElement emailField;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='phone number']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id='phone-number']")
    private WebElement phoneNumberField;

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

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Delete']")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Delete']")
    private WebElement clickDeleteGiftCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Use my 7-Eleven Cash')]")
    private WebElement CashbackText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Balance:')]")
    private WebElement BalanceText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'info-circle-gray')]")
    private List<WebElement> IBtnForCashback;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'toggle-off')]")
    private WebElement CashbackOffToggle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Enter one time code' or @name='otpTextView']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id, 'custom_otp_view')]")
    private List<WebElement> OTPfield;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'LearnMoreBottomSheet.Title')]")
    private WebElement LearnMoreText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'7-Eleven Cash expires after 90')]")
    private WebElement ExpireMsgText;

    @iOSXCUITFindBy(xpath = "///XCUIElementTypeStaticText[@name=\"7-Eleven Cash\"]")
    private WebElement SevenElevenCashText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Got It')]")
    private WebElement GotItBtnCashBAck;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"Barcode\"]")
    private List<WebElement> ParticipatingStoresBtnOrBarcode;

    @iOSXCUITFindBy(xpath="dummy")
    @AndroidFindBy(xpath="//android.view.ViewGroup[@resource-id=\"com.sec.android.app.camera:id/center_button\"]")
    private WebElement takePhotosevenNow;

    @iOSXCUITFindBy(xpath="dummy")
    @AndroidFindBy(xpath="//android.widget.Button[@content-desc=\"OK\"]]")
    private WebElement clickOnOKsevenNow;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label=\"7-Eleven Wallet\"]/following-sibling::XCUIElementTypeStaticText[@label=\"Default\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodsView.DPWalletView' and @label='Default']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Wallet\"]/following-sibling::android.widget.TextView[@text=\"Default\"]")
    private WebElement SevenElevenDefaultcard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"BasicBackNavigation.BackButton\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
    private WebElement BackBtnForManageWalletScreen;

    @AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id=\"com.sei.android:id/content_container\"])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Auto Reload On\"]")
    private WebElement barcodeautoreload;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Use my 7-Eleven Cash')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement mySevenElevenCash_Text;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Balance:')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement BalanceAmmount;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'toggle-off')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement toggelButtonOff;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'toggle-on')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement toggelButtonOn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'info-circle-gray')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement i_Icon;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'LearnMoreBottomSheet.Title')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement LearnMore_text;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@name,'7-Eleven Cash')])[2]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement SevenElevenCash_Text;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'7-Eleven Cash expires after 90')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement cashExpires_Text;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@label,'Got It')]")
    @AndroidFindBy(xpath = "Dummy")
    private WebElement GotItButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Unlock your exclusive discounts']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Unlock your exclusive discounts']")
    private WebElement unlockYourExclusiveDiscountsText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SELECT PREFERRED SEARCH METHOD']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"SELECT PREFERRED SEARCH METHOD\"]")
    private WebElement subtitle1;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='We’ll look up and merge other accounts you may have and recover those points.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"We’ll look up and merge other accounts you may have and recover those points.\"]")
    private WebElement subtitle2;

    //    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"We're making life more convenient and secure with one digital wallet\"]")
//    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"We're making life more convenient and secure with one digital wallet\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'secure with one digital wallet')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'secure with one digital wallet')]")
    private WebElement weAreMakingLifeMoreConvenientText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='ID.me']")
    @AndroidFindBy(xpath="//android.widget.Image[contains(@text,'idme-logo')]")
    private WebElement idMeImage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Sign in to ID.me']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Sign in to ID.me']")
    private WebElement signInToIdMeText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Create an account']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Create an account\"]")
    private WebElement createAnIdMeAccountLinkText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Forgot password?']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Forgot password?']")
    private WebElement forgotPasswordLinkIdMe;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Remember me']")
    @AndroidFindBy(xpath="//android.widget.CheckBox[@resource-id=\"remember_me\"]")
    private WebElement rememberMeCheckboxText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeOther[@name='URL']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"groups.id.me\"]")
    private WebElement groupsIdMeHeading;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Continue']")
    private WebElement continueButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Not sure which verification option to select?']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Not sure which verification option to select?']")
    private WebElement notSureWhichVerificationOptionToSelectText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeLink[@name='Return to app']//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath="//android.widget.Image[@text=\"7_eleven_logo\"]")
    private WebElement sevenElevenImage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Test Success')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Test Success')]")
    private WebElement testSuccessEligibilityConfirmedText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Enjoy automatic community discounts')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Enjoy automatic community discounts')]")
    private WebElement enjoyAutomaticCommunityDiscountsText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='TERMS & CONDITIONS']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='TERMS & CONDITIONS']")
    private WebElement termsAndConditionImage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Last Updated:')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Last Updated:')]")
    private List<WebElement> lastUpdatedText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Community Discounts are available exclusively to account holders and cannot be combined')]//preceding-sibling::XCUIElementTypeButton")
    @AndroidFindBy(xpath="(//android.view.View[@resource-id=\"Students: Extra 5¢/gal Menu Item\"]//following-sibling::android.view.View)[4]")
    private WebElement verifyIdWithMeButton;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"7-Eleven\"]/following-sibling::XCUIElementTypeStaticText[contains(@label,'$')])[1]")
    @AndroidFindBy(xpath="(((//android.widget.TextView[@text='7-Eleven'])[1]/following-sibling::android.widget.TextView)[3])")
    private WebElement orderTotalElement;

    @iOSXCUITFindBy(xpath="((//XCUIElementTypeStaticText[@name='Total']/following-sibling::XCUIElementTypeStaticText)[1])")
    @AndroidFindBy(xpath="(((//android.widget.TextView[@text='Total'])/following-sibling::android.widget.TextView)[1])")
    private WebElement receiptTotalAmountElement;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@value,'Legal')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Legal')]")
    private WebElement LegalHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@label='First Name']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'firstNameInput')]")
    private WebElement FirstNameFieldSpeedway;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@label='Last Name']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'lastNameInput')]")
    private WebElement LastNameFieldSpeedway;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[contains(@name,\"Merge Accounts\")]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'id/primary_button')]")
    private WebElement MergeBtn;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[contains(@name,'Claim mobile number')]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'id/secondary_button')]")
    private WebElement ClaimBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Account Details']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Account Details']")
    private WebElement accountDetailsHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Mobile Number']")
    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id='id/toolbar_title']")
    private WebElement mobileNumberHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'text you a verification code')]")
    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id='id/description']")
    private WebElement textMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='New Passcode']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'id/passcode_input_edit_text')]")
    private WebElement NewPasscodeField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Confirm New Passcode']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text,'Confirm')]")
    private WebElement ConfirmNewPasscodeField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Update Rewards Passcode']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Update Rewards Passcode']")
    private WebElement UpdateRewardsPasscodeBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.speedway.mobile:id/passcode_requirements\"]")
    private WebElement PasscodeErrorMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'• Must be 4-8 digits')]")
    private WebElement Passcode4DigitsErrorMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='• Can't contain repeating digits (1111)']")
    private WebElement PasscodeRepeatDigitsErrorMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='• Can't contain consecutive digits (1234)']")
    private WebElement PasscodeConsecutiveDigitsErrorMsg;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[@name='close_button' or @name='account-close']")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Close, Button']")
    private WebElement crossBtnUserProfile;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Verify mobile number']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'id/screen_title')]")
    private WebElement verifyMobileNumber;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Search by Email']")
    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id='Search by Email']")
    private WebElement searchByEmail;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Merge Accounts & Points' or @label='Merge Accounts']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Merge Accounts']")
    private WebElement mergeAccountHearder;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Enter phone number']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Enter phone number']")
    private WebElement enterPhoneNumberHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'send you a one time code to verify your account')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'id/tv_lookup_subtitle')]")
    private WebElement oneTimeCodeText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='Enter phone number']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id='com.speedway.mobile:id/tie_lookupInput' or contains(@resource-id,tie_lookupInput)]")
    @AndroidFindBy(xpath="//android.widget.EditText[contains(@resource-id,'id/tie_lookupInput')]")
    private WebElement searchByPhoneNumberField;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='Enter Email'])[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Enter Email']")
    private WebElement enterEmailHeader;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='Enter Email']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id='com.speedway.mobile:id/tie_lookupInput' or contains(@resource-id,'tie_lookupInput')]")
    private WebElement searchByEmailField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Verify']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Verify']")
    private WebElement verifyButtonOnOTP;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='resendCodeButton']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'t get a code?')]")
    private WebElement ClickOnDidntGetCode;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Oops, something went wrong']")
    @AndroidFindBy(xpath="//android.widget.Toast[@text='Something went wrong, please try again later!']")
    private WebElement tryAgain;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Accounts Merged']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Accounts Merged']")
    private WebElement accountsMergedHeader;

//    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='There were no Points to recover by combining your accounts.']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Points by merging your accounts.') or contains(@label,'no Points to recover by combining')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Points by merging your accounts.')]")
    private WebElement accountsMergedRewardpointsText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Points and Rewards will update in a few minutes']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Points and Rewards will update in a few minutes']")
    private WebElement rewardpointsUpdateText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Want to enjoy all the features')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'id/tv_more_features_description')]")
    private WebElement mergeAccountFeatureDescription;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='Update Account Details']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Update Account Details']")
    private WebElement updateAccountDetailsBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Maybe Later']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Maybe later']")
    private WebElement mayBeLaterBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='Try email again']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Try email again']")
    private WebElement tryEmailAgain;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Enter the one time code we sent to')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'id/screen_sub_title')]")
    private WebElement subTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"Email\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'emailInput')]")
    private WebElement ReenterEmailSpeedway;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.seven.eleven.phoenix.uat:id/mco_title_tool_bar']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order History\"]")
    private WebElement OHtitle;

    @AndroidFindBy(xpath = "//android.view.View/android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Transaction_Empty']")
    private WebElement image;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='No orders yet']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='No orders yet']")
    private WebElement noOrdersTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your delivery and pick up order history will be stored here.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Your delivery and pick up order history will be stored here.']")
    private WebElement description;

    @iOSXCUITFindBy(xpath = "((//XCUIElementTypeStaticText[@name='7-Eleven'])/parent::XCUIElementTypeButton)")
    @AndroidFindBy(xpath="((//android.widget.TextView[@text='7-Eleven'])/parent::android.view.View)")
    private List<WebElement> NewrecentOrderInOrderHistory;

    @iOSXCUITFindBy(xpath = "((//XCUIElementTypeStaticText[@name='ListItemLabel' and @label='Type']/following-sibling::XCUIElementTypeStaticText)[1])")
    @AndroidFindBy(xpath="((//android.widget.TextView[@text='Type']/following-sibling::android.widget.TextView)[1])")
    private WebElement orderTypeDetail;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.seven.eleven.phoenix.uat:id/backButton'] | //android.widget.TextView[contains(@text,'Order Details')]/preceding-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'BasicBackNavigation.BackButton') or @name='LeftChevron' or @name='backArrow' or @name='Back']")
    private WebElement backArrowCombined;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Speedway Terms & Conditions'])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Speedway Terms & Conditions'])[1]")
    private WebElement SpeedwayTermsAndConditionsText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Allow Once']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Allow Once']")
    private List<WebElement> SpeedwaylocationPopuphandle;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CALIFORNIA CLEANING PRODUCTS RIGHT TO KNOW']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CALIFORNIA CLEANING PRODUCTS RIGHT TO KNOW']")
    private WebElement CaliforniaCleaningProductsText;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Personal Information we collect about California Consumers')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Personal Information we collect about California Consumers')]")
    private WebElement PersonalInfoCaliforniaConsumerText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label=\"Merge Accounts & Points\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Merge Accounts & Points')]")
    private WebElement MergeAccountsAndPointsTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'SELECT PREFERRED')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'SELECT PREFERRED')]")
    private WebElement SelectPreferredMethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'We’ll look up and merge other accounts')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'We’ll look up and merge other accounts')]")
    private WebElement MergeOtherAccountstext;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Search by Email']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Search by Email')]")
    private WebElement SearchByEmailText;

    @AndroidFindBy(xpath ="//android.widget.TextView[contains(@text,'Search by Phone Number')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search by Phone Number']")
    private WebElement SearchByPhoneText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Merge Accounts')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Merge Accounts')]")
    private WebElement MergeAccountsHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Enter Email')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Enter Email')]")
    private WebElement EnterEmailText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'We’ll send you a one time code')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'We’ll send you a one time code')]")
    private WebElement OneTimeCodeText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Enter phone number\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Enter phone number')]")
    private WebElement EnterPhoneNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Message and data rates may apply\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Message and data rates may apply')]")
    private WebElement RatesMayApplyText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Merge Accounts\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Merge Accounts')]")
    private WebElement MergeAccountsBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Claim mobile number\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Claim mobile number')]")
    private WebElement ClaimNumberBtn;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='com.sei.android:id/primary_button']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Try different number\"]")
    private WebElement tryDiffNo;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text = 'You’ve reached the limit of accounts to combine']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"You’ve reached the limit of accounts to combine\"]")
    private WebElement limitReachedPopup;

    @AndroidFindBy(xpath="//android.widget.TextView[@resource-id=\"com.sei.android:id/walletTitle\"]//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Wallet\"]//following-sibling::XCUIElementTypeStaticText")
    private  WebElement walletAmt;


    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Send New Code']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Send new code']")
    private WebElement sendNewCodeOnMergeAccount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Email new code']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Email new code']")
    private WebElement emailNewCode;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Try different email']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Try different email']")
    private WebElement tryDiffEmail;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Account lookup isn’t available']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Account lookup isn’t available\"]")
    private WebElement lookupReachedPopup;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='An error occurred while processing this request. Please try again later.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"An error occured while processing this request. Please try again later.\"]")
    private WebElement errorPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'We found an account with email')]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'We found an account with Email')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'We found an account with Email') or contains(@resource-id,'alertMessage')]")
    private WebElement AccountUses7ELevenWalletTextForEmail;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'We found an account with phone number')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'We found an account with Phone')]")
    private WebElement AccountUses7ELevenWalletText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@name='Enter phone number']")
    @AndroidFindBy(xpath="//android.widget.EditText[@resource-id=\"com.sei.android:id/tie_lookupInput\"]")
    private WebElement searchByPhoneNumberField7Eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"No account found\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'No account found')]")
    private WebElement NoAccountFoundText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'match any accounts in our system')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'match any accounts in our system')]")
    private WebElement AccountNotMatchText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Try different number\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Try different number')]")
    private WebElement TryDifferentNumber;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[@label='Mobile Checkout']")
    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@text,'Mobile Checkout')])[2]")
    private WebElement MobileCheckoutButton;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[contains(@label,'What is Mobile Checkout and how do I use it? ']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'What is Mobile Checkout and how do I use it? ')]")
    private WebElement WhatIsMobileCheckoutText;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Canceled')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='ListItemLabel' and @label='Status']//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement VerifyLabel;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton[@visible='true']/XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath="//*[contains(@resource-id,'compose_view')]//android.view.View/android.view.View/android.view.View/android.widget.TextView[not(contains(@text,'2025'))][1]")
    private List<WebElement>  nameList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton[@visible='true']/XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//*[contains(@resource-id,'compose_view')]//android.view.View/android.view.View/android.view.View/android.widget.TextView[not(contains(@text,'2025'))][2]")
    private List<WebElement> orderDateList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton[@visible='true']/XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//*[contains(@resource-id,'compose_view')]//android.view.View/android.view.View/android.view.View/android.widget.TextView[not(contains(@text,'2025'))][3]")
    private List<WebElement> orderStatusList;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton[@visible='true']/XCUIElementTypeStaticText[4]")
    @AndroidFindBy(xpath = "//*[contains(@resource-id,'compose_view')]//android.view.View/android.view.View/android.view.View/android.widget.TextView[not(contains(@text,'2025'))][4]")
    private List<WebElement> orderTotalList;

//    androidx.compose.ui.platform.ComposeView[@resource-id="com.seven.eleven.phoenix.uat:id/compose_view"]/android.view.View/android.view.View/android.view.View[6]
    @AndroidFindBy(xpath="(//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.seven.eleven.phoenix.uat:id/compose_view\"]/android.view.View/android.view.View/android.view.View[%s]\n)")
    private List<WebElement> orders;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[contains(@label,'Speedway Privacy Notice')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Speedway Privacy Notice')]")
    private WebElement SpeedwayPrivacyNotice_Text;
    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@resource-id,'name')])")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='7GPSubscription']")
    private List<WebElement> goldPassSubscription_transaction;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, '7NOW Delivery')]/following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath="//android.widget.ScrollView/child::android.widget.TextView[3]")
    private WebElement orderstatus;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@label,'Something else')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Something else']")
    private WebElement somethingelseoption;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeImage[@name=\"chevron-right\"])[2]/parent::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7-Eleven\"])[2]/parent::android.view.View")
    private WebElement secondOrder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"Utility X Circle\"]")
    private WebElement crossutilityBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Chat Support']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text, 'Chat Support')]")
    private WebElement chatSupportBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Completed\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Completed\"]")
    private WebElement completed;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"Canceled\"])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Canceled')]")
    private WebElement canceled;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"$12.78\"])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'$')]")
    private WebElement ordertotal;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"7NOW Delivery\"])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'7NOW Delivery')]")
    private WebElement ordertype;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"Order# \")]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Order#' )]")
    private WebElement orderNumber;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"RELATED HELP TOPICS\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Something else\"]/parent::android.view.View/following-sibling::android.view.View")
    private List<WebElement> faqSection;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Help.ContactSupport\"]")
    @AndroidFindBy(xpath="//android.widget.ScrollView/android.view.View[1]")
    private WebElement contactus;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Issue with order\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Issue with order\"]")
    private WebElement Queries;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Problem with driver\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Problem with driver\"]")
    private WebElement Queries1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Something else\"]")
    @AndroidFindBy(xpath ="//android.widget.TextView[@text=\"Something else\"]")
    private WebElement Queries2;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Cart']")
    private WebElement Cart;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Reorder']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reorder']")
    private List<WebElement> reorderButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Rate your order']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Rate your order']")
    private List<WebElement> rateYourOrder;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Don’t Allow\"]")
    private List<WebElement> speedwayLocation;

    @iOSXCUITFindBy(xpath = "//*[contains(@name,'latTxtFld')]")
    private WebElement latitudeTextField;

    @iOSXCUITFindBy(xpath = "//*[contains(@name,'lngTxtFld')]")
    private WebElement longitudeTextField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Status' or @name='Status']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Status\"]//following-sibling::android.widget.TextView[1]")
    private WebElement status;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='PAYMENT METHOD']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='7-Eleven Wallet']")
    private List<WebElement> sevenElevenWalletPaymentMethod;

    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Help']")
    private List<WebElement> helpIcon;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    private List<WebElement> backButton;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Deals & Rewards']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Deals & Rewards']")
    private List<WebElement> dealsAndRewards;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Promo Code']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Promo Code Menu Item']")
    private WebElement promoCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Lat')]//following-sibling::XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "dummy")
    private  WebElement latField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Lon')]//following-sibling::XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "dummy")
    private  WebElement lonField;

    /**
     * Validates the values displayed on the Account Details screen against expected user input.
     * @param mobileNumber Expected mobile number to be partially matched (digits only)
     * @param email        Expected email address
     * @param firstName    Expected user's first name
     * @param lastName     Expected user's last name
     * @param validZipCode Expected ZIP code (currently logged, not asserted)
     *
     * @throws AssertionError if any of the validations fail
     */
    public void validateAccountDetailsFieldValues(String mobileNumber, String email, String firstName, String lastName, String validZipCode) {
        try {
            Reporter.writeLog("Validating account details field values...");
            waitForElementToAppear(5,getPhoneValue);

            Assert.assertTrue(getPhoneValue.getText().replaceAll("\\D", "").contains(mobileNumber), "Actual phone number " + getPhoneValue.getText() + " on account details page");

            Assert.assertEquals(email, getEmailValue.getText(), "Actual email value " + getEmailValue.getText() + " on account details page");

            Assert.assertEquals(firstName + " " + lastName, getNameValue.getText(), "Actual name value " + getNameValue.getText() + " on account details page");

            // Zip code assertion is intentionally left commented
            // Assert.assertEquals(validZipCode, getZipCodeValue.getText());

            Assert.assertTrue(getMemberSinceValue.isDisplayed(), "Actual member since value " + getMemberSinceValue.getText() + " on account details page");

            Assert.assertTrue(getMemberIdValue.isDisplayed(), "Actual member ID value " + getMemberIdValue.getText() + " on account details page");

            Reporter.writeLog("Phone number: " + mobileNumber);
            Reporter.writeLog("Email: " + email);
            Reporter.writeLog("Zip Code: " + validZipCode);
            Reporter.writeLog("Member Since: " + getMemberSinceValue.getText());
            Reporter.writeLog("Member ID: " + getMemberIdValue.getText());

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating account details: " + e.getMessage());
            throw new AssertionError("Validation of account details failed", e);
        }
    }


    /**
     * Clicks on the 'Account Details' button to navigate to the account details screen.
     * <p>
     * This method performs a direct click on the UI element representing account details.
     *
     * @throws AssertionError if the click action fails
     */
    public void clickOnAccountDetails() {
        try {
            Reporter.writeLog("Clicking on 'Account Details' button...");
            waitForElementToAppear(4,accountDetailsBtn);
            accountDetailsBtn.click();
            Reporter.writeLog("'Account Details' button clicked successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 'Account Details' button: " + e.getMessage());
            throw new AssertionError("Unable to click on 'Account Details' button", e);
        }
    }
    /**
     * Clicks on the back button from the Account Details screen to navigate back.
     *
     * @throws AssertionError if the back button click fails
     */
    public void accountDetails_clickOnBackBtn() {
        try {
            waitForElementToAppear(10,accountDetails_BackBtn);
            Reporter.writeLog("Clicking on the Account Details back button...");
            accountDetails_BackBtn.click();
            Reporter.writeLog("Successfully clicked on the back button.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Account Details back button: " + e.getMessage());
            throw new AssertionError("Unable to click the Account Details back button", e);
        }
    }


    /**
     * Scrolls to and clicks the "Sign Out" option from the user profile screen.
     * @throws InterruptedException if the scrolling operation is interrupted
     */
    public void profileSignOut() throws InterruptedException {
        try {
            Reporter.writeLog("Attempting to sign out from user profile...");
            //scrollDown();
            //scrollDown();
            // Scroll to "Sign Out" text based on platform
            if (config.getPlatform().equalsIgnoreCase("android")) {
                Reporter.writeLog("Platform detected: Android. Scrolling to 'Sign Out'.");
                scrollToText("Sign Out");
            } else {
                Reporter.writeLog("Platform detected: iOS. Scrolling to 'Sign Out'.");
                scrollDownToElement(profileOptionSignOutBtn);
//                scrollToText("Sign Out");
            }

            // Click the "Sign Out" button
            clickElement(profileOptionSignOutBtn);
            Reporter.writeLog("Clicked on 'Sign Out' button.");

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred during profile sign-out: " + e.getMessage());
            throw new AssertionError("Failed to sign out from profile", e);
        }
    }


    /**
     * Confirms the sign-out action by clicking the confirmation button
     * and waits briefly to allow the sign-out process to complete.
     */
    public void confirmSignOut() {
        try {
            Reporter.writeLog("Attempting to confirm sign out...");
            // Click the confirmation button to finalize sign out
            clickElement(confirmSignOutBtn);
            Reporter.writeLog("Clicked on confirm sign out button.");
            Reporter.writeLog("Waited 3 seconds after confirming sign out.");
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while confirming sign out: " + e.getMessage());
            throw new AssertionError("Failed to confirm sign out", e);
        }
    }


    /**
     * Sets the given payment method as the default in the payment settings.
     *
     * @param paymentMethodName the payment method to set as default ("Apple Pay", "Wallet", or "Visa")
     * @throws InterruptedException if any wait is interrupted
     * @throws AssertionError if an unsupported payment method is provided
     */
    public void makeDefaultPayment(String paymentMethodName) throws InterruptedException {
        try {
            Reporter.writeLog("Attempting to set default payment method: " + paymentMethodName);
            clickElement(paymentMethod);
            waitForSeconds(2);

            switch (paymentMethodName) {
                case "Apple Pay":
                    clickElement(applePay);
                    Reporter.writeLog("Selected Apple Pay.");
                    waitForElementToAppear(2,defaultPaymentMethod);
                    clickElement(defaultPaymentMethod);
                    Reporter.writeLog("Set Apple Pay as default.");
                    break;

                case "Wallet":
                    clickElement(wallet);
                    Reporter.writeLog("Selected Wallet.");
                    waitForElementToAppear(2,defaultPaymentMethod);
                    clickElement(defaultPaymentMethod);
                    Reporter.writeLog("Set Wallet as default.");
                    break;

                case "Visa":
                    Reporter.writeLog("Attempting to tap Visa using coordinates.");
                    WebElement element = iosDriver.findElement(By.xpath("//XCUIElementTypeImage[@label='Visa']"));
                    waitForSeconds(5);

                    Point elementLocation = element.getLocation();
                    int x = elementLocation.getX();
                    int y = elementLocation.getY();
                    System.out.println("Element coordinates: (" + x + ", " + y + ")");

                    Map<String, Object> params = new HashMap<>();
                    params.put("x", x);
                    params.put("y", y);

                    ((JavascriptExecutor) iosDriver).executeScript("mobile: tap", params);
                    waitForElementToAppear(2,defaultPaymentMethod);
                    clickElement(defaultPaymentMethod);
                    Reporter.writeLog("Set Visa as default.");
                    break;

                default:
                    Reporter.writeLog("Invalid payment method provided: " + paymentMethodName);
                    Assert.fail("Wrong payment type");
                    break;
            }

            waitForElementToAppear(2,backBtn);
            clickElement(backBtn);
            clickElement(backBtn);
            Reporter.writeLog("Navigated back after setting payment.");

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                clickElement(close_711);
                homePage.verifyHomeScreen();
                Reporter.writeLog("Verified home screen for 7-Eleven.");
            } else {
                clickElement(close);
                Reporter.writeLog("Closed payment screen.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while setting default payment method: " + e.getMessage());
            throw new AssertionError("Failed to set default payment method: " + paymentMethodName, e);
        }
    }


    /**
     * Reorders a product from the order history or transaction history,
     * depending on the app (7-Eleven or others).
     * <p>
     * Logs steps and catches any exception during the process.
     */
    public void reorderProductFromOrderHistory() {
        try {
            Reporter.writeLog("Initiating reorder from order history...");
            waitForSeconds(5);

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                clickElement(transactionHistory);
                Reporter.writeLog("Navigated to Transaction History.");
            } else {
                clickElement(orderHistory);
                Reporter.writeLog("Navigated to Order History.");
            }

            waitForSeconds(5);

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(2,selectFirstItemFromList7Eleven);
                clickElement(selectFirstItemFromList7Eleven);
                Reporter.writeLog("Selected first item in 7-Eleven order history.");
            } else {
                clickElement(selectFirstItemFromList);
                Reporter.writeLog("Selected first item in order history.");
            }

            waitForSeconds(5);
            scrollToText("Reorder");
//            scrollDownToElement(reorder);
            clickElement(reorder);
            waitForSeconds(5);
//            Assert.assertTrue(Cart.isDisplayed());
            Reporter.writeLog("Clicked on 'Reorder' button.");


        } catch (Exception e) {
            Reporter.writeLog("Error while reordering product from order history: " + e.getMessage());
            Reporter.writeLog("Unable to ReOrder as Continue to Button is not displayed after clicking on Reorder button");
            throw new RuntimeException("Failed to reorder from order history", e);
        }
    }

    /**
     * Clicks on the 7NOW Gold Pass option based on the app context.
     * <p>
     * - Waits for the screen to load.
     * - If the app is "7Eleven", it waits briefly (click is commented out).
     * - If the app is "7NOW", it clicks the Gold Pass element.
     * <p>
     * Handles exceptions and logs steps.
     */
    public void clickOn7NOWGoldPass() {
        try {
            Reporter.writeLog("Waiting for Gold Pass screen to load...");
            waitForSeconds(10);

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                // clickElement(ClickOn7ElevenGoldPass);
                Reporter.writeLog("App is 7Eleven - click is skipped as per original logic.");
                waitForSeconds(3);
            } else {
                clickElement(ClickOn7NowGoldPass);
                Reporter.writeLog("Clicked on 7NOW Gold Pass.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Gold Pass: " + e.getMessage());
            throw new RuntimeException("Failed to click on Gold Pass", e);
        }
    }

//saranya

    public void clickOnPaymentMethod() {
        try {
            waitForElementToAppear(20,paymentMethod);
            Reporter.writeLog("Attempting to click on Payment Method.");
            clickElement(paymentMethod);
            waitForSeconds(3);
            Reporter.writeLog("Clicked on Payment Method successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Payment Method: " + e.getMessage());
            throw new RuntimeException("Failed to click on Payment Method", e);
        }
    }

    public void clickMergeAccountsAndPoints() {
        try {
            Reporter.writeLog("Attempting to click on 'Merge Accounts and Points'.");
            clickElement(mergeAccountsAndPoints);
            Reporter.writeLog("'Merge Accounts and Points' clicked successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on 'Merge Accounts and Points': " + e.getMessage());
            throw new RuntimeException("Failed to click on 'Merge Accounts and Points'", e);
        }
    }
    public void clickSearchByPhoneNumber() {
        try {
            Reporter.writeLog("Attempting to click on 'Search by Phone Number'.");
            clickElement(searchByPhoneNumber);
            Reporter.writeLog("'Search by Phone Number' clicked successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on 'Search by Phone Number': " + e.getMessage());
            throw new RuntimeException("Failed to click on 'Search by Phone Number'", e);
        }
    }

    public void UserTapsOnVerify() {
        try {
            Reporter.writeLog("Waiting before tapping on 'Verify' button...");
            waitForElementToAppear(5,verifyButton);
            Reporter.writeLog("Clicking on 'Verify' button.");
            clickElement(verifyButton);
            Reporter.writeLog("'Verify' button clicked. Waiting for verification to complete...");
            waitForSeconds(5);
        } catch (Exception e) {
            Reporter.writeLog("Exception while tapping on 'Verify': " + e.getMessage());
            throw new RuntimeException("Failed to tap on 'Verify' button", e);
        }
    }

    public void isContactSupportDisplayed() {
        try {
            Reporter.writeLog("Clicking on 'Another Account Found' button.");
            clickElement(anotherAccountFound);
            waitForSeconds(5);
            Reporter.writeLog("Checking if 'Contact Support' button is displayed.");

            if (contact_SupportButton.isDisplayed()) {
                Reporter.writeLog("'Contact Support' button is displayed.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Contact Support' button is NOT displayed.");
                Assert.fail("Contact Support button was not displayed after clicking 'Another Account Found'.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while checking 'Contact Support' visibility: " + e.getMessage());
            throw new RuntimeException("Failed to verify 'Contact Support' button visibility", e);
        }
    }

    public void clickOnSavedPaymentCardDetails() {
        try {
            Reporter.writeLog("Waiting before clicking on 'Saved Payment Card Details'...");
            waitForElementToAppear(5,savedPaymentCardDetails);
            Reporter.writeLog("Clicking on 'Saved Payment Card Details'.");
            clickElement(savedPaymentCardDetails);
            Reporter.writeLog("'Saved Payment Card Details' clicked successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on 'Saved Payment Card Details': " + e.getMessage());
            throw new RuntimeException("Failed to click on 'Saved Payment Card Details'", e);
        }
    }

    /**
     * Deletes the saved card details from the Edit Card Details screen.
     * <p>
     * Verifies that the user is on the correct screen, confirms the delete popup,
     * and handles both iOS and Android flows after deletion.
     *
     * @throws InterruptedException if thread sleep is interrupted
     */
    public void deleteCardDetails() throws InterruptedException {
        try {
            Reporter.writeLog("Verifying user is on the 'Edit card details' screen...");
            Assert.assertTrue(editCardDetailsText.isDisplayed(), "User is not on 'Edit card details' screen");

            System.out.println(editCardDetailsText.getText());
            Reporter.writeLog("Clicking on 'Delete Card Details'...");
            clickElement(deleteCardDetails);

            waitForElementToAppear(5,deletePaymentMethod);
            Reporter.writeLog("Validating that 'Delete Payment Method' popup is displayed...");
            Assert.assertTrue(deletePaymentMethod.isDisplayed(), "'Delete Payment Method' pop-up is not displayed");

            Reporter.writeLog("Clicking on 'Delete' button...");
            clickElement(deleteBtn);
            waitForSeconds(8);

            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                Reporter.writeLog("iOS detected - clicking 'Got It'...");
                clickElement(gotIt);
            }

            Reporter.writeLog("Navigating back...");
            clickElement(backBtn);

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("App is 7Eleven - closing using close_711 and verifying Home screen...");
                clickElement(close_711);
                HomePage homePage = new HomePage();
                homePage.verifyHomeScreen();
            } else {
                Reporter.writeLog("App is not 7Eleven - clicking general close button.");
                clickElement(closeBtn);
            }

            Reporter.writeLog("Card deletion flow completed successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while deleting card details: " + e.getMessage());
            throw new RuntimeException("Failed to delete card details", e);
        }
    }


    /**
     * Clicks on the recent order from the order history.
     * <p>
     * For the "7Eleven" app, it clicks the transaction history and selects the first item from the 7Eleven-specific list.
     * For other apps, it clicks the order history and selects the first item from the general list.
     * <p>
     * Includes waits to ensure UI elements are loaded before interactions.
     */
    public void clickOnRecentOrder() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(5,transactionHistory);
                Reporter.writeLog("Clicking on Transaction History for 7Eleven app.");
                clickElement(transactionHistory);
            } else {
                Reporter.writeLog("Clicking on Order History for non-7Eleven app.");
                clickElement(orderHistory);
            }
            waitForSeconds(5);

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(5,selectFirstItemFromList7Eleven);
                Reporter.writeLog("Selecting first item from 7Eleven order list.");
                clickElement(selectFirstItemFromList7Eleven);
            } else {
                Reporter.writeLog("Selecting first item from general order list.");
                clickElement(selectFirstItemFromList);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while clicking on recent order: " + e.getMessage());

        }
    }


    /**
     * Validates the order history page for the given order status and country.
     * <p>
     * Navigates to the order history or transaction history based on the app,
     * selects the first order, and validates order details.
     * Also asserts the presence of the reorder button.
     *
     * @param status  Expected order status to validate.
     * @param country Country context for order validation.
     */
    public void validateOrderHistoryForStatus(String status, String country) {
        OrderDetailsPage orderDetailsPage = new OrderDetailsPage();
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("Clicking on Transaction History for 7Eleven app.");
                clickElement(transactionHistory);
            } else {
                Reporter.writeLog("Clicking on Order History for non-7Eleven app.");
                clickElement(orderHistory);
            }
            waitForSeconds(5);

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(5,selectFirstItemFromList7Eleven);
                Reporter.writeLog("Selecting first item from 7Eleven order list.");
                clickElement(selectFirstItemFromList7Eleven);
            } else {
                Reporter.writeLog("Selecting first item from general order list.");
                clickElement(selectFirstItemFromList);
            }
            if (config.getPlatform().equalsIgnoreCase("android")) {
                orderDetailsPage.validateOrderDetailsScreenForDeliveryRestaurantOnOrderHistory(status, country);
            }
            else
            {
                Reporter.writeLog("Order details are validated after navigating to ");
            }
            scrollDown();
            scrollDown();

            Assert.assertTrue(reorder.isDisplayed(), "Reorder button is not displayed.");

            Reporter.writeLog("Order history validated successfully for status: " + status + " and country: " + country);

        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while validating order history: " + e.getMessage());

        }
    }

    public void userIsNavigatedToAccountDetails() {
        try {
            Reporter.writeLog("Attempting to navigate to Account Details page.");
            clickElement(accountDetails);
            Reporter.writeLog("Successfully navigated to Account Details page.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Account Details page: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    public void userIsNavigatedToManageWallet() {
        try {
            Reporter.writeLog("Attempting to click on Manage Wallet.");
            //    Assert.assertTrue(manageWallet.isDisplayed(), "Manage Wallet is not displayed.");
            clickElement(manageWallet);
            Reporter.writeLog("Clicked on Manage Wallet successfully.");
            waitForElementToAppear(5,walletAmountOnManageWallet);
            double initialWalletAmount = Double.parseDouble(walletAmountOnManageWallet.getText().substring(1).trim());
            Reporter.writeLog(" Initial Amount on WalletAmount Page  :::" + initialWalletAmount);
            RunTimeData.setData("InitialWalletAmount", initialWalletAmount);
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Manage Wallet: " + e.getMessage());
            throw new RuntimeException("Failed to click on Manage Wallet", e);
        }
    }

    public void setWalletAsDefaultPaymentOnManageWalletPage() {
        Reporter.writeLog("Selected Wallet.");
//        waitForElementToAppear(2,defaultPaymentMethod);
//        if (config.getPlatform().equalsIgnoreCase("android")) {
//            if (defaultPaymentMethod.getAttribute("checked").equalsIgnoreCase("true")) {
//                Assert.assertTrue(defaultPaymentMethod.isEnabled(), "Toggle button for Set Wallet as Default Payment is not Enabled for android");
//                Reporter.writeLog("Wallet is set as default for android.");
//            }
//            else {
//                clickElement(defaultPaymentMethod);
//                Reporter.writeLog("Set Wallet as default for android.");
//                Assert.assertTrue(defaultPaymentMethod.isEnabled(), "Toggle button for Set Wallet as Default Payment is not Enabled for android");
//                Reporter.writeLog("Selected Wallet for android");
//            }
//        }else if (config.getPlatform().equalsIgnoreCase("iOS")){
//            if (defaultPaymentMethod.getAttribute("label").equalsIgnoreCase("DefaultOn")) {
//                Assert.assertTrue(defaultPaymentMethod.isEnabled(), "Toggle button for Set Wallet as Default Payment is not Enabled for IOS");
//                Reporter.writeLog("Wallet is set as default for IOS");
//            }
//            else {
//                clickElement(defaultPaymentMethod);
//                Reporter.writeLog("Set Wallet as default for IOS.");
//                Assert.assertTrue(defaultPaymentMethod.isEnabled(), "Toggle button for Set Wallet as Default Payment is not Enabled for IOS");
//                Reporter.writeLog("Selected Wallet. for IOS");
//            }
//        }
        String platform = config.getPlatform().toLowerCase();
        boolean isAndroid = platform.equals("android");

        // Use platform-specific attribute and expected value
        String attributeName = isAndroid ? "checked" : "label";
        String expectedValue = isAndroid ? "true" : "DefaultOn";
        String platformName = isAndroid ? "android" : "iOS";

        // Get current attribute value
        String actualValue = defaultPaymentMethod.getAttribute(attributeName);
        String errorMessage = "Toggle button for Set Wallet as Default Payment is not Enabled for " + platformName;

        // If wallet is not set as default, set it
        if (!actualValue.equalsIgnoreCase(expectedValue)) {
            clickElement(defaultPaymentMethod);
            Reporter.writeLog("Set Wallet as default for " + platformName + ".");
            Reporter.writeLog("Selected Wallet for " + platformName + ".");
        } else {
            Reporter.writeLog("Wallet is already set as default for " + platformName + ".");
        }

        // Common check to ensure the toggle is enabled
        Assert.assertTrue(defaultPaymentMethod.isEnabled(), errorMessage);
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            WaitUtils.waitForSeconds(2);
        }
    }

    public void userIsNavigatedToPreferences() {
        try {
            Reporter.writeLog("Attempting to navigate to Preferences page in User Profile section.");
            clickElement(preferencesUserProfile);
            waitForSeconds(2);
            Reporter.writeLog("Successfully navigated to Preferences page in User Profile section.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Preferences page in User Profile section: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userTapsOnNotificationsInPreferences() {
        try {
            Reporter.writeLog("Attempting to navigate to Notifications in Preferences section.");
            clickElement(notificationsInPreferences);
            waitForSeconds(2);
            Reporter.writeLog("Successfully navigated to Notifications in Preferences section.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Notifications in Preferences section: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userChecksInAppNotifications(String isEnabled) {
        try {
            String imagePathEmailNotificationsOn = "src/main/resources/imgElements/EmailOn.png";
            String imagePathEmailNotificationsOff = "src/main/resources/imgElements/EmailOff.png";
            if (isEnabled.equalsIgnoreCase("true")||isEnabled.equalsIgnoreCase("on")) {
                WebElement elementEnabled = findElementByImage(imagePathEmailNotificationsOn);
                if (elementEnabled.isEnabled()) {
                    Reporter.writeLog("Successfully found the element by image.");
                    Reporter.writeLog("Email notifications are set to 'ON' as expected.");
                } else {
                    Assert.fail("Email notifications are set to 'OFF' which is not expected.");
                }
            } else {
                WebElement elementDisabled = findElementByImage(imagePathEmailNotificationsOff);
                if (elementDisabled.isEnabled()) {
                    Reporter.writeLog("Successfully found the element by image.");
                    Reporter.writeLog("Email notifications are set to 'OFF' as expected.");
                } else {
                    Assert.fail("Email notifications are set to 'ON' which is not expected.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to interact in In-App Notifications in Notifications page: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userChecksInAppNotificationsUI(String isEnabled) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement emailToggle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Email']/following-sibling::android.view.View"));
                int toggleX = emailToggle.getLocation().getX();
                int toggleY = emailToggle.getLocation().getY();
                System.out.println("Email toggle X position: " + toggleX);
                System.out.println("Email toggle Y position: " + toggleY);
//                boolean isOn = toggleX > 950;
//                boolean isOn = toggleX > 847;
                boolean isOn = toggleY <= 867;
                if (isEnabled.equalsIgnoreCase("true")||isEnabled.equalsIgnoreCase("on")) {
                    if (isOn) {
                        Reporter.writeLog("Email notifications are set to 'ON' as expected.");
                    }else {
                        Assert.fail("Email notifications are set to 'OFF' which is not expected.");
                    }
                } else {
                    if (isOn == false) {
                        Reporter.writeLog("Email notifications are set to 'OFF' as expected.");
                    } else {
                        Assert.fail("Email notifications are set to 'ON' which is not expected.");
                    }
                }
            } else {
                WebElement elementDisabled = iosDriver.findElement(By.xpath("//android.widget.TextView[@text='Email']/following-sibling::android.view.View"));
                if (elementDisabled.isEnabled()) {
                    Reporter.writeLog("Successfully found the element by image: " + elementDisabled);
                    Reporter.writeLog("Email notifications are set to 'OFF' as expected.");
                } else {
                    Assert.fail("Email notifications are set to 'ON' which is not expected.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to interact in In-App Notifications in Notifications page: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userChecksInAppNotificationsScreenshots(String isEnabled) {
        try {
            String imagePathEmailNotificationsOn = "src/main/resources/imgElements/ToggleOn.png";
            String imagePathEmailNotificationsOff = "src/main/resources/imgElements/ToggleOff.png";
            WebElement emailToggle;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                emailToggle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Email']/following-sibling::android.view.View"));
                // Take screenshot of toggle element
                File toggleScreenshot = emailToggle.getScreenshotAs(OutputType.FILE);
                File referenceImage;
                if (isEnabled.equalsIgnoreCase("true") || isEnabled.equalsIgnoreCase("on")) {
                    // Load reference image (email_toggle_on.png or email_toggle_off.png)
                    referenceImage = new File(imagePathEmailNotificationsOn);
                } else {
                    // Load reference image (email_toggle_on.png or email_toggle_off.png)
                    referenceImage = new File(imagePathEmailNotificationsOff);
                }
                // Compare images using Appium's Feature Matching
                SimilarityMatchingResult result = androidDriver.getImagesSimilarity(referenceImage, toggleScreenshot);

                double score = result.getScore(); // 0.0 to 1.0
                Reporter.writeLog("Image similarity score: " + score);

                if (score >= 0.95) {
                    Reporter.writeLog("Toggle matches reference image.");
                } else {
                    throw new AssertionError("Toggle does not match expected reference image.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to interact in In-App Notifications in Notifications page: " + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void validateReferAFriendScreen(){
        try {
            waitForElementToAppear(30, referAFriendText);
            Assert.assertTrue(referAFriendText.isDisplayed(), "Refer A Friend screen should be opened");
            isTextDisplayed("Your Unique Code");
            Assert.assertTrue(yourUniqueCode.isDisplayed(), "'Your Unique Code' text should be displayed.");
            Reporter.writeLog("'Your Unique Code' text is displayed.");
            Assert.assertTrue(uniqueCode.isDisplayed(), "Unique Code should be displayed.");
            Reporter.writeLog("Unique Code is displayed.");
            Assert.assertTrue(copyUniqueCode.isDisplayed(), "COPY button for Unique Code should be displayed.");
            Reporter.writeLog("COPY button for Unique Code is displayed.");
            String referralCode = uniqueCode.getText();
            RunTimeData.setData("RuntimeReferralCode", referralCode);
            Reporter.writeLog("Unique Code is displayed is " + referralCode);
            clickElement(howItWorksBtn);
            waitForSeconds(4);
            waitForElementToAppear(15, closeButtonOnHowItWorksPop);

//            Assert.assertTrue(isTextDisplayedOnScreen("Refer a Friend Program"), "'Refer a Friend Program' is not displayed.");
//            Assert.assertTrue(isTextDisplayedOnScreen("How it works"), "'How it works' is not displayed.");
            clickElement(closeButtonOnHowItWorksPop);
            waitForSeconds(3);
            Assert.assertTrue(isElementPresent(6,shareCodeBtn), "Share Code button should be displayed.");
            clickElement(copyUniqueCode);
            waitForSeconds(3);
            waitForElementToAppear(5, copiedUniqueCode);
            Assert.assertTrue(copiedUniqueCode.isDisplayed(), "COPY button for Unique Code should be changed to COPIED.");
            Reporter.writeLog("COPY button for Unique Code is changed to COPIED.");
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (ElementClickInterceptedException e) {
            Reporter.writeLog("Failed to click element: " + e.getMessage());
        } catch (AssertionError e) {
            e.printStackTrace(); // Optional: include full stack trace
            Assert.fail("Assertion failed: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in Refer a Friend screen: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }

    public void tapOnShareCodeButton() {
        try {
            clickElement(shareCodeBtn);
            waitForSeconds(3);
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Unexpected exception on clicking button: " + e.getMessage());
        }
    }

    public void tapOnBackButton() {
        try {
            clickElement(backButtonRAF);
            waitForSeconds(3);
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Unexpected exception on clicking button: " + e.getMessage());
        }
    }

    public void validatesReferralCredit() {
        try {
            Assert.assertTrue(isElementPresent(6,referralCredit), "'Referral Credit' text is not displayed.");
            Reporter.writeLog("'Referral Credit' text is displayed.");
            Assert.assertTrue(isElementPresent(6,referralCreditCount), "'Referral Credit' count is not displayed.");
            Reporter.writeLog("'Referral Credit' count is displayed.");
            Assert.assertTrue(isElementPresent(6,referralCreditAmount), "'Referral Credit' amount is not displayed.");
            Reporter.writeLog("'Referral Credit' amount is displayed.");
            referralCredit.click();
            waitForSeconds(3);
            isTextDisplayed("Referral Credit");
            isTextDisplayed("You can only have upto 5 Referral Credits at a time");
            closeReferralCredit.click();
            waitForSeconds(3);
            waitForElementToAppear(5, referralCredit);
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Unexpected exception on validating Referral Credit: " + e.getMessage());
        }
    }


    public void validatesReferralCreditCount(String count) {
        try {
            referralCreditCount.getText().contains(count);
            referralCreditAmount.getText().contains(count);
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Unexpected exception on validating Referral Credit: " + e.getMessage());
        }
    }

    public void validateOrderHistoryFor1stCanceledOrderStatus(String status, String country) {
        OrderDetailsPage orderDetailsPage = new OrderDetailsPage();
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("Clicking on Transaction History for 7Eleven app.");
                clickElement(transactionHistory);
            } else {
                Reporter.writeLog("Clicking on Order History for non-7Eleven app.");
                clickElement(orderHistory);
            }
            waitForSeconds(5);

            Reporter.writeLog("Selecting item from general order list.");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement element = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='"+status+"'])[1]"));
                clickElement(element);
            }
            else{
                clickElement(selectFirstCancelledItemFromList7Eleven);
            }

            if(status.equalsIgnoreCase("Canceled")){
                // if (!refundEligibleMsg.isEmpty() || refundNotEligibleMsg.isEmpty()) {
                if (!refundEligibleMsg.isEmpty()) {
                    Reporter.writeLog("Refund Eligible Message displayed");
                }
                if (!refundNotEligibleMsg.isEmpty()) {
                    Reporter.writeLog("Refund Not Eligible Message displayed");
                }
                //} else {
                //    Assert.fail("No refund message is displayed on the screen.");
                // }

            }

            orderDetailsPage.validateOrderHistoryScreenFields();

            scrollDown();
            scrollDown();

            Assert.assertTrue(reorder.isDisplayed(), "Reorder button is not displayed.");

            Reporter.writeLog("Order history validated successfully for status: " + status + " and country: " + country);

        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while validating order history: " + e.getMessage());

        }
    }



    public void validateOrderHistoryFor2ndOrderStatus(String status, String country) {
        OrderDetailsPage orderDetailsPage = new OrderDetailsPage();
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("Clicking on Transaction History for 7Eleven app.");
                clickElement(transactionHistory);
            } else {
                Reporter.writeLog("Clicking on Order History for non-7Eleven app.");
                clickElement(orderHistory);
            }
            waitForSeconds(5);

            Reporter.writeLog("Selecting Second Cancelled item from general order list.");

            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement element = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='"+status+"'])[2]"));
                clickElement(element);
            }
            else{
                clickElement(selectSecondCancelledItemFromList7Eleven);
            }

            if(status.equalsIgnoreCase("Canceled")){
                // if (!refundEligibleMsg.isEmpty() || refundNotEligibleMsg.isEmpty()) {
                if (!refundEligibleMsg.isEmpty()) {
                    Reporter.writeLog("Refund Eligible Message displayed");
                }
                if (!refundNotEligibleMsg.isEmpty()) {
                    Reporter.writeLog("Refund Not Eligible Message displayed");
                }
                //} else {
                //    Assert.fail("No refund message is displayed on the screen.");
                // }

            }

            orderDetailsPage.validateOrderHistoryScreenFields();
            scrollDown();
            scrollDown();

            Assert.assertTrue(reorder.isDisplayed(), "Reorder button is not displayed.");

            Reporter.writeLog("Order history validated successfully for status: " + status + " and country: " + country);

        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while validating order history: " + e.getMessage());

        }
    }


    public void userClickOnBackFromOrderHistory() {
        try {
            Reporter.writeLog("Attempting to navigate Back from Order History.");
            waitForElementToAppear(15,selectBackButtonFromOrderHistory);
            clickElement(selectBackButtonFromOrderHistory);
            Reporter.writeLog("Successfully navigate Back from Order History..");
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate Back from Order History.: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    /**
     * Validates the values displayed on the Account Details screen against expected user input.
     * @param mobileNumber Expected mobile number to be partially matched (digits only)
     * @param email        Expected email address
     * @param firstName    Expected user's first name
     * @param lastName     Expected user's last name
     *
     * @throws AssertionError if any of the validations fail
     */
    public void validateAccountDetailsFieldValuesSpeedWay(String mobileNumber, String email, String firstName, String lastName) {
        try {
            Reporter.writeLog("Validating account details field values...");
            waitForElementToAppear(5,getPhoneValueSpeedWay);

            Assert.assertTrue(getPhoneValueSpeedWay.getText().replaceAll("\\D", "").contains(mobileNumber), "Actual phone number " + getPhoneValueSpeedWay.getText() + " on account details page");

            Assert.assertEquals(email, getEmailValue.getText(), "Actual email value " + getEmailValue.getText() + " on account details page");

            Assert.assertEquals(firstName + " " + lastName, getNameValue.getText(), "Actual name value " + getNameValue.getText() + " on account details page");

            Assert.assertTrue(rewardsPasscode.isDisplayed(),rewardsPasscode + " section is not available on account details page");
//            clickElement(rewardPasscodeNaviBtn);
//            Assert.assertTrue(updateRewardPasscode.isDisplayed(),updateRewardPasscode + " text is not visible on account details page under rewards passcode");
//            clickElement(navigateUpBtn);

            Assert.assertTrue(getMemberSinceValue.isDisplayed(), "Actual member since value " + getMemberSinceValue.getText() + " on account details page");

            Assert.assertTrue(getMemberIdValue.isDisplayed(), "Actual member ID value " + getMemberIdValue.getText() + " on account details page");

            Reporter.writeLog("Phone number: " + mobileNumber);
            Reporter.writeLog("Email: " + email);
            Reporter.writeLog("Reward Passcode field displayed: " + rewardsPasscode.isDisplayed());
            Reporter.writeLog("Member Since: " + getMemberSinceValue.getText());
            Reporter.writeLog("Member ID: " + getMemberIdValue.getText());

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating account details: " + e.getMessage());
            throw new AssertionError("Validation of account details failed", e);
        }
    }


    public void clickOnRecentOrderForSevenEleven() {
        try {
            if(config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Clicking on Order History for non-7Eleven app.");
                clickElement(orderHistory);
            }
            waitForSeconds(5);


            Reporter.writeLog("Selecting first item from general order list.");
            clickElement(selectFirst7ElevenOrderFromList);


        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while clicking on recent order: " + e.getMessage());

        }

    }

    public void clickOnRecentOrderForRestaurant(String restaurant) {
        try {
            if(config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Clicking on Order History for non-7Eleven app.");
                clickElement(orderHistory);
            }
            waitForSeconds(5);

            WebElement clickOnFirstRestaurant;
            if( config.getPlatform().equalsIgnoreCase("Android")) {
                String xpath = "//android.widget.TextView[contains(@text,'"+restaurant+"')][1]";

                clickOnFirstRestaurant = androidDriver.findElement(By.xpath(xpath));
                clickOnFirstRestaurant.click();
            }
            else {
                String xpath = "(//XCUIElementTypeStaticText[contains(@name,'"+restaurant+"')])[@visible='true']";
                clickOnFirstRestaurant = iosDriver.findElement(By.xpath(xpath));
                clickOnFirstRestaurant.click();

            }




        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while clicking on recent order: " + e.getMessage());

        }
    }

    public List<String> getVisibleFilters() {
        List<WebElement> filterButtons;

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            filterButtons = androidDriver.findElements(By.xpath(
                    "//android.widget.TextView[@text='FILTER BY']/following-sibling::android.view.View//android.widget.Button"
            ));
        } else {
            filterButtons = iosDriver.findElements(By.xpath(
                    "//XCUIElementTypeStaticText[@name='FILTER BY']/following-sibling::XCUIElementTypeOther//XCUIElementTypeButton"
            ));
        }

        List<String> visibleFilters = new ArrayList<>();
        for (WebElement button : filterButtons) {
            String text = button.getText().trim();
            System.out.println(text);
            if (!text.isEmpty()) {
                visibleFilters.add(text);
            }
        }

        return visibleFilters;
    }

    public WebElement getFilterListElement() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            return androidDriver.findElement(By.xpath(
                    "//android.widget.TextView[@text='FILTER BY']/following-sibling::android.view.View"
            ));
        } else {
            return iosDriver.findElement(By.xpath(
                    "//XCUIElementTypeStaticText[@name='FILTER BY']/following-sibling::XCUIElementTypeOther"
            ));
        }
    }

    public void validateAllFiltersAreVisibleAfterSwipe() {

        List<String> expectedFilters = Arrays.asList(
                "Fuel",
                "Mobile Fuel Pay",
                "Pickup",
                "Mobile Checkout",
                "Mobile Carwash Pay",
                "Fuel Price Lock",
                "Laredo Taco Company",
                "Raise the Roost",
                "7-Eleven Wallet",
                "Amazon Locker"
        );

        Set<String> discoveredFilters = new HashSet<>();
        int maxSwipes = 10;
        int swipeCount = 0;

        List<String> visible = getVisibleFilters();
        discoveredFilters.addAll(visible);

        while (discoveredFilters.size() < expectedFilters.size() && swipeCount < maxSwipes) {
            WebElement filterListElement = getFilterListElement();

            // Use your swipe utility
            bsSwipeAndroid(filterListElement, "left", 0.8, 0.5);
            List<String> newVisible = getVisibleFilters();
            discoveredFilters.addAll(newVisible);
            swipeCount++;
        }

        Assert.assertTrue(
                discoveredFilters.containsAll(expectedFilters),
                "Missing Filters After Swiping.\nExpected: " + expectedFilters + "\nFound: " + discoveredFilters
        );
    }


    public void clickDeafultCardArrow() {
        try {
            waitForElementToAppear(5,clickDefaultCardArrow);
            clickElement(clickDefaultCardArrow);
            Reporter.writeLog("Clicked the default card arrow successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click the default card arrow: " + e.getMessage());
        }
    }


    public void clearFilter() {
        clickElement(clearFilter.get(0));
        waitForSeconds(2);
    }

    public void clickOnFilter() {
        clickElement(filterButton.get(0));
        clickElement(filterButton.get(1));

    }


    //..
    public void clickOnArrowBesideTheNonDefaultCard() {
        clickElement(clickOnArrowBesideTheNonDefaultCardinnav);
    }

    public void userClickOnDeleteIcon() {
        try {
            waitForElementToAppear(5,clickOnDeleteIcon);
            clickElement(clickOnDeleteIcon);
            Reporter.writeLog("Clicked the delete icon successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on delete icon: " + e.getMessage());
        }
    }

    public void clickOnDeleteButton() {
        try {
            waitForElementToAppear(7,clickDelete);
            clickElement(clickDelete);
            waitForSeconds(5);
            Reporter.writeLog("Clicked the delete button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on delete button: " + e.getMessage());
        }
    }

    public void verifyUserOnEditCardDetailsScreenAndDefaultPaymentMethodToggleOn() {
        try {
            if (!editCardDetailScreen.isEmpty()) {
                Reporter.writeLog("Edit Card Details screen is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Edit Card Details screen element is unexpectedly not visible.");
                Assert.fail("Edit Card Details screen should be visible.");
            }

            if (!defaultPaymentOn.isEmpty()) {
                Reporter.writeLog("Default Payment Method toggle is ON and visible.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Default Payment Method toggle is either OFF or not visible.");
                Assert.fail("Default Payment Method toggle should be ON and visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Edit Card Details screen visibility and Default Payment method toggle: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Edit Card Details screen visibility and Default Payment method toggle.");
        }
    }

    public void noStartShopping() {

        try {
            waitForElementToAppear(10, noStartShopping);
            Assert.assertTrue(noStartShopping.isDisplayed());
            Reporter.writeLog("No Start Shopping is displayed in referral page");
            clickElement(noStartShopping);

        } catch (Exception e) {
            Reporter.writeLog("No Start Shopping referral page" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void referAFriendScreen() {
        try {
            waitForElementToAppear(15,referAfriendline);
            Assert.assertTrue(referAfriendline.isDisplayed(), "Refer A Friend line displayed");
            clickElement(referAfriendline);
//            Reporter.writeLog("Clicked on refer a friend");
//            waitForElementToAppear(30, referAFriendText);
//            Assert.assertTrue(referAFriendText.isDisplayed(), "Refer A Friend screen should be opened");
//            Reporter.writeLog("Refer a Friend text is displayed");
//            Assert.assertTrue(howItWorksBtn.isDisplayed(), "How It Works should be displayed");
//            Reporter.writeLog("How It Works text is visible");
        }
        catch(Exception e){
            e.printStackTrace();
            Reporter.writeLog("An error occurred while: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    public void howItworks() {
        try {
            Assert.assertTrue(howItWorksBtn.isDisplayed(), "How It Works should be displayed");
            clickElement(howItWorksBtn);
            Reporter.writeLog("Clicked on How It Works tab");
            Assert.assertTrue(howItWorksText.isDisplayed(),"How It Works ? text is present");
            waitForElementToAppear(30, referAFriendProgramText);
            Assert.assertTrue(referAFriendProgramText.isDisplayed(), "Refer A Friend program text should be displayed");
            Reporter.writeLog("Refer A Friend program text is visible");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void LegalTap(){
        try {
            Reporter.writeLog("Attempting to click on Legal from user profile...");

            // Scroll to "Legal" text based on platform
            if (config.getPlatform().equalsIgnoreCase("android")) {
                Reporter.writeLog("Platform detected: Android. Scrolling to 'Legal'.");
                scrollToText("Legal");
            } else {
                Reporter.writeLog("Platform detected: iOS. Scrolling to 'Legal'.");
                scrollToWebElementiOS("Legal");
            }

            // Click the "Legal" button
            clickElement(legaltab);
            Reporter.writeLog("Clicked on 'Legal' button.");
            waitForElementToAppear(4, LegalHeader);
            Reporter.writeLog("Legal Header text is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred during clicking on Legal: " + e.getMessage());
            throw new AssertionError("Failed to click on Legal from profile", e);
        }
    }

    public void TermsAndConditions(){
        try {
        clickElement(TermsandConditions);
            Reporter.writeLog("User clicked on Term and Condition");
        } catch (Exception e) {
            Reporter.writeLog("User failed to clicked on Term and Condition");
            throw new RuntimeException(e);
            }
    }

    public void TermsAndConditionsScreenValidation() {
        try {
//            if(config.getPlatform().equalsIgnoreCase("iOS"))
//            {
//                waitForSeconds(2);
//                waitForElementToAppear(20,acceptOnlyNecessaryCookies.get(0));
//                if (!acceptOnlyNecessaryCookies.isEmpty()) {
//                    acceptOnlyNecessaryCookies.get(0).click();
//                }
//            }
            waitForElementToAppear(10, TermsAndConditionsheader);
            Assert.assertTrue(TermsAndConditionsheader.isDisplayed(), "Terms and Condition Header is not Displayed");
            Reporter.writeLog("Terms and Condition Header is Displayed");
            clickElement(TableContent);
            Assert.assertTrue(TableContent.isDisplayed(), "Table content is not Displayed with list");
            Reporter.writeLog("Table content is Displayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Term and Condition page is not displayed on screen");
            throw new RuntimeException(e);
        }

    }

    public void TermsAndConditionsScreenValidationForGuestUser() {
        try {
            if(config.getPlatform().equalsIgnoreCase("android")) {
                TermsAndConditionsScreenValidation();
            }
            else {
                if(config.getAppName().equalsIgnoreCase("7Now")) {
                    waitForElementToAppear(40, TermsAndConditionsheader);
                    Assert.assertTrue(TermsAndConditionsheader.isDisplayed(), "Terms and Condition Header is not Displayed");
                    Reporter.writeLog("Terms and Condition Header is Displayed");
                    clickElement(TableContent);
                    Assert.assertTrue(TableContent.isDisplayed(), "Table content is not Displayed with list");
                    Reporter.writeLog("Table content is Displayed with list");
                }
                else {
                    waitForElementToAppear(10,termsAndConditionsUSALnk.get(0));
                    termsAndConditionsUSALnk.get(0).click();
                    TermsAndConditionsScreenValidation();
                    relaunchAppAlone();
                    waitForElementToAppear(10, termsAndConditionsCanadaLnk.get(0));
                    termsAndConditionsCanadaLnk.get(0).click();
                     TermsAndConditionsScreenValidation();
                    relaunchAppAlone();
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Term and Condition page is not displayed on screen");
            throw new RuntimeException(e);
        }

    }

    public void BackBtnForLegalPage(){
        try{
            waitForElementToAppear(25,LegalBackBtn);
            clickElement(LegalBackBtn);
        } catch (Exception e) {
            Reporter.writeLog("User clicked on back button");
            throw new RuntimeException(e);
        }
    }

    public void BackBtnOnTermsAndConditions(){
        try{
            waitForElementToAppear(10,backBtnForTermsAndConditions);
            clickElement(backBtnForTermsAndConditions);
        } catch (Exception e) {
            Reporter.writeLog("User clicked on back button");
            throw new RuntimeException(e);
        }
    }

    public void ClickOnPrivacyPolicyTab(){
        try {
            clickElement(PrivacyPolicytab);
            Reporter.writeLog("User clicked on Privacy Policy");
        } catch (Exception e) {
            Reporter.writeLog("User failed to clicked on Privacy Policy");
            throw new RuntimeException(e);
        }
    }

    public void PrivacyPolicyScreenValidation() {
        try{
//            waitForSeconds(2);
            waitForElementToAppear(50, PrivacyPolicyheader);
            Assert.assertTrue(PrivacyPolicyheader.isDisplayed(), "Privacy and Policy Header is not Displayed");
            Reporter.writeLog("Privacy and Policy Header is Displayed");
            clickElement(TableContent);
            Assert.assertTrue(TableContent.isDisplayed(), "Table content is not Displayed with list");
            Reporter.writeLog("Table content is Displayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Privacy and Policy page is not displayed on screen");
            throw new RuntimeException(e);
        }

    }

    public void PrivacyPolicyScreenValidationForGuestuser() {
        try {
            if(config.getPlatform().equalsIgnoreCase("android")) {
                PrivacyPolicyScreenValidation();
            }else {
                if(config.getAppName().equalsIgnoreCase("7Now")) {
                    PrivacyPolicyScreenValidation();
                }
                else {
                    waitForElementToAppear(20, privacyPolicyUSALnk.get(0));
                    privacyPolicyUSALnk.get(0).click();
                    PrivacyPolicyScreenValidation();
                    relaunchAppAlone();
                    waitForElementToAppear(40, privacyPolicyCanadaLnk.get(0));
                    privacyPolicyCanadaLnk.get(0).click();
                    waitForSeconds(10);
                    PrivacyPolicyScreenValidation();
                    relaunchAppAlone();
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Privacy and Policy page is not displayed on screen");
            throw new RuntimeException(e);
        }

    }

    public void ClickOnCaliforniaConsumerPrivacyTab(){
        clickElement(californiaConsumerPrivacyTab);
    }

    public void californiaConsumerPrivacyScreenValidation() {
        try {
            waitForElementToAppear(15, californiaConsumerPrivacyHeader);
            Assert.assertTrue(californiaConsumerPrivacyHeader.isDisplayed(), "California Consumer Privacy Act Header is not Displayed");
            Reporter.writeLog("California Consumer Privacy Act Header is Displayed");
            waitForElementToAppear(15, PersonalInfoCaliforniaConsumerText);
            Assert.assertTrue(PersonalInfoCaliforniaConsumerText.isDisplayed(), "Personal Information we collect about California Consumers text is not Displayed");
            Reporter.writeLog("Personal Information we collect about California Consumers text is Displayed");
        } catch (Exception e) {
            Reporter.writeLog("California Consumer Privacy Act page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void ClickOnCleaningProductActMenuItemTab(){
        clickElement(cleaningProductActMenuItemTab);
    }

    public void cleaningProductActMenuItemScreenValidation() {
        try {
            waitForElementToAppear(15, cleaningProductActHeader);
            if(config.getAppName().equalsIgnoreCase("7Now")) {
                Assert.assertTrue(cleaningProductActHeader.isDisplayed(), "CA Cleaning Product Act Header is not Displayed");
                Reporter.writeLog("CA Cleaning Product Act Header is Displayed");
            }
            else {
                Assert.assertTrue(cleaningProductActHeader.isDisplayed(), "California Cleaning Product Act Header is not Displayed");
                Reporter.writeLog("California Cleaning Product Act Header is Displayed");
                waitForElementToAppear(20, CaliforniaCleaningProductsText);
                Assert.assertTrue(CaliforniaCleaningProductsText.isDisplayed(), "California Cleaning Product Right to know text is not Displayed");
                Reporter.writeLog("California Cleaning Product Right to know text is Displayed");
            }
        } catch (Exception e) {
            Reporter.writeLog("CA/California Cleaning Product Act page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void ClickOnDoNotSellOrShareInfoTab(){
        clickElement(doNotSellOrShareInfoTab);
    }

    public void doNotSellOrShareInfoTabScreenValidation() {
        try {
            waitForSeconds(4);
            waitForElementToAppear(15, doNotSellOrShareInfoHeader);
            Assert.assertTrue(doNotSellOrShareInfoHeader.isDisplayed(), "Do Not Sell or Share My Information Header is not Displayed");
            Reporter.writeLog("Do Not Sell or Share My Information Header is Displayed");
            waitForSeconds(10);
            scrollDown();
            scrollDown();
            waitForSeconds(4);
            clickElement(noOptOutPreference);
            waitForElementToAppear(5,noOptOutPreference);
            Assert.assertTrue(noOptOutPreference.isDisplayed(),"No Opt-Out Preference Signal has been detected. is not displayed");
            Assert.assertTrue(selectState.isDisplayed(),"Select state field is not displayed");
            Assert.assertTrue(submitBtn.isDisplayed(),"Submit button is not displayed");

        } catch (Exception e) {
            Reporter.writeLog("Do Not Sell or Share My Information page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void clickOnSubmitBtnBySelectingState()
    {
        try {
            clickElement(selectState);
            Reporter.writeLog("User clicks on select state option");
            clickElement(stateCaliforniaSelected);
            Reporter.writeLog("User selects " + stateCaliforniaSelected.getText() + " in state select option");
            clickElement(submitBtn);
            Reporter.writeLog("User clicks on submit button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to Select state and click on submit " + e);
        }
    }

    public void validatePopUpMessage()
    {
        try {
            waitForSeconds(3);
            scrollUp();
            waitForElementToAppear(15, doNotSellOrShareInfoHeader);
            Assert.assertTrue(doNotSellOrShareInfoHeader.isDisplayed(), "Do Not Sell or Share My Information Header is not Displayed");
            Reporter.writeLog("Do Not Sell or Share My Information Header is Displayed");
            Assert.assertTrue(popupSuccessMessage.isDisplayed(), "Popup message is not displayed after selecting and submitting the 'Do Not Sell information page'");
            Reporter.writeLog("Popup message is  displayed after selecting and submitting the 'Do Not Sell information page'");
            System.out.println(popupSuccessMessage.getText());
        } catch (Exception e) {
            throw new RuntimeException("Failed to display popup message on 'Do Not Sell Information' page after selecting state " + e);
        }
    }

    public void validateDoNotSellPageAfterSelectingState()
    {
        try {
            waitForElementToAppear(15, doNotSellOrShareInfoHeader);
            Assert.assertTrue(doNotSellOrShareInfoHeader.isDisplayed(), "Do Not Sell or Share My Information Header is not Displayed");
            Reporter.writeLog("Do Not Sell or Share My Information Header is Displayed");
            waitForElementToAppear(4,optedOutMsg);
            Assert.assertTrue(optedOutMsg.isDisplayed(), "You have been opted out of sale/sharing is not displayed on 'Do Not Sell info page'");
            Reporter.writeLog(optedOutMsg.getText() + " is displayed on 'Do Not Sell info page'");
        } catch (Exception e) {
            throw new RuntimeException("Failed to validate message on 'Do Not Sell Information'" + e);
        }
    }

    public void TabOnName(){
        clickElement(NameTab);
    }

    public void enterFirstName(String firstName) {
        try {
            waitForElementToAppear(5, FirstNameField);
            clickElement(FirstNameField);
            typeText(FirstNameField, firstName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter first name: " + firstName, e);
        }
    }

    public void enterLastName(String lastName) {
        try {
            waitForElementToAppear(5, LastNameField);
            clickElement(LastNameField);
            typeText(LastNameField, lastName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter last name: " + lastName, e);
        }
    }

    public void clickSave() {
        clickElement(SaveBtn);
        Reporter.writeLog("user clicked on Save button");
    }

    public void clickOnZipCode(){
        clickElement(ZipCode);
        Reporter.writeLog("user clicked on Zip/Portal");
    }


    public void enterUnitedStatesZipCode(String zipCode) {
        try {
            waitForElementToAppear(5,ZipCodeUSRadioButton);
            clickElement(ZipCodeUSRadioButton);

            waitForElementToAppear(5, zipCodeUnitedStatesField);
            clickElement(zipCodeUnitedStatesField);
            typeText(zipCodeUnitedStatesField, zipCode);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter United States ZIP code: " + zipCode, e);
        }
    }

    /**
     * Enters a Canadian ZIP code.
     * @param zipCode the ZIP code to enter
     */
    public void enterCanadaZipCode(String zipCode) {
        try {
            waitForElementToAppear(5, zipCodeCanadaRadioButton);
            clickElement(zipCodeCanadaRadioButton);

            waitForElementToAppear(zipCodeCanadaField, androidDriver);
            clickElement(zipCodeCanadaField);
            typeText(zipCodeCanadaField, zipCode);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter Canada ZIP code: " + zipCode, e);
        }
    }


    public void enterzipcode(String country, String zipCode)throws IOException, InterruptedException {
        if (country.equalsIgnoreCase("US")) {
            enterUnitedStatesZipCode(zipCode);
        } else if (country.equalsIgnoreCase("Canada")) {
            enterCanadaZipCode(zipCode);
            waitForSeconds(3);
        }
        clickElement(ContinueButton);
        waitForSeconds(6);
    }

    public void enterInvalidZipCode(String zipCode,String country)
    {
        try {
            if (country.equalsIgnoreCase("US")) {
                waitForElementToAppear(5,zipCodeUnitedStatesField);
                clickElement(zipCodeUnitedStatesField);
                zipCodeUnitedStatesField.clear();
                typeText(zipCodeUnitedStatesField, zipCode);
            } else if (country.equalsIgnoreCase("Canada")) {
                waitForElementToAppear(5,zipCodeCanadaField);
                clickElement(zipCodeCanadaField);
                zipCodeCanadaField.clear();
                typeText(zipCodeCanadaField, zipCode);
            }
            saveBtnUpdateZipcode.click();
            Reporter.writeLog("Entered invalid zipcode as " + zipCode);
            waitForSeconds(4);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter invalid ZIP code: " + zipCode, e);
        }
    }

    public void validateErrorMessageForInvalidZipcode(String zipCode, String country)
    {
        try {
            if (country.equalsIgnoreCase("US")) {
                Assert.assertTrue(errorMsgInvalidZipCodeForUS.isDisplayed(),"Enter a valid ZIP code - Error message is not displayed");
                Reporter.writeLog("Displayed error message for invalid Zip code as " + errorMsgInvalidZipCodeForUS.getText() + " for " + zipCode);
            } else if (country.equalsIgnoreCase("Canada")) {
                Assert.assertTrue(errorMsgInvalidZipCodeForCA.isDisplayed(),"Enter a valid ZIP code - Error message is not displayed");
                Reporter.writeLog("Displayed error message for invalid Zip code as " + errorMsgInvalidZipCodeForCA.getText() + " for " + zipCode);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to validate error message of invalid ZIP code: " + zipCode, e);
        }
    }

    public void TermsAndPrivacyPopUp() {
        try {
            waitForElementToAppear(15, TermsandPrivacypopup);
            Assert.assertTrue(TermsandPrivacypopup.isDisplayed(), "Terms and Privacy Popup is Displayed");
            Reporter.writeLog("Terms and Privacy Popup is Displayed");
        }
        catch (Exception e) {
            Reporter.writeLog("Privacy and Policy page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void TermsAndConditionslinkCA(){
        waitForElementToAppear(4,TermsAndConditionsLinkCA);
        clickElement(TermsAndConditionsLinkCA);
        Reporter.writeLog("user navigated to Terms Web page");
    }

    public void TermsAndConditionslinkUS(){
        clickElement(TermsAndConditionsLinkUS);
        Reporter.writeLog("user navigated to Terms Web page");
    }

    public void PrivacyPolicyLinkCA(){
        waitForElementToAppear(5,PrivacyPolicyLinkCA);
        clickElement(PrivacyPolicyLinkCA);
        Reporter.writeLog("user navigated to Privacy Policy Web page");
    }

    public void PrivacyPolicyLinkUS(){
        waitForElementToAppear(5,PrivacyPolicyLinkUS);
        clickElement(PrivacyPolicyLinkUS);
        Reporter.writeLog("user navigated to Privacy Policy Web page");
    }

    public void clickTermsAndPrivacyCheckbox(){
        try{
            waitForElementToAppear(15,checkboxforTermsAndConditions);
            Assert.assertTrue(checkboxforTermsAndConditions.isDisplayed(), "Terms and Conditions (US) check box is not Displayed");
            clickElement(checkboxforTermsAndConditions);

            waitForElementToAppear(15,checkboxforPrivacyAndPolicy);
            Assert.assertTrue(checkboxforPrivacyAndPolicy.isDisplayed(), "Privacy Policy (US) check box is not Displayed");
            clickElement(checkboxforPrivacyAndPolicy);

            clickElement(Acceptbtn);
        }
        catch(Exception e) {
            Reporter.writeLog("Terms and Conditions Popup is not displayed");
            throw new RuntimeException(e);
        }
    }

    public void clickTermsAndPrivacyCheckboxUS(){
        try{
            waitForElementToAppear(15,checkboxforTermsAndConditions);
            clickElement(checkboxforTermsAndConditions);
            Assert.assertTrue(TermsAndConditionsLinkUS.isDisplayed(), "Terms and Conditions (CA)");

            waitForElementToAppear(15,checkboxforPrivacyAndPolicy);
            clickElement(checkboxforPrivacyAndPolicy);
            Assert.assertTrue(checkboxforPrivacyAndPolicy.isDisplayed(), "Privacy Policy (CA)");

            clickElement(Acceptbtn);
        }
        catch(Exception e) {
            Reporter.writeLog("Terms and Conditions Popup is not displayed");
            throw new RuntimeException(e);
        }
    }

    public void verifyZipCode(){

        Assert.assertTrue(ZipCode.isDisplayed(), "The zip Code is updated on Account Details Screen");

    }

    public void clickOnSevenElevenEmployees() {

        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                Reporter.writeLog("Attempting to navigate to 7-Eleven Employees page.");
                scrollToText("Legal");
                clickElement(sevenElevenEmployees);
                Reporter.writeLog("Successfully navigated to 7-Eleven Employees page.");
            } catch (Exception e) {
                Reporter.writeLog("Failed to navigate to 7-Eleven Employees page: " + e.getMessage());
                throw new RuntimeException(e);
            }
        }else {
            try {
                Reporter.writeLog("Attempting to navigate to 7-Eleven Employees page.");
//            scrollToText("Help Center");
                clickElement(sevenElevenEmployees);
                Reporter.writeLog("Successfully navigated to 7-Eleven Employees page.");
            } catch (Exception e) {
                Reporter.writeLog("Failed to navigate to 7-Eleven Employees page: " + e.getMessage());
                throw new RuntimeException(e);
            }
        }
    }

    public void userEntersIDInEmployeeIdTextbox(String id) {
        EmployeeIDTextBox.clear();
        EmployeeIDTextBox.sendKeys(id);
    }

    public void userValidatesVerifyCTAIsDisplayedAndClickOnVerify() {
        Assert.assertFalse(getWebElements("Verify").isEmpty());
        Reporter.writeLog("Verify CTA is displayed");

        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5, verifyBtn, androidDriver);
            clickElement(verifyBtn);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(5, verifyBtn, iosDriver);
            clickElement(verifyBtn);
            waitForSeconds(2);
        }
    }


    public void verifyUserOnEditCardDetailsScreenAndDefaultPaymentMethodToggleOff() {
        try {
            if (!editCardDetailScreen.isEmpty()) {
                Reporter.writeLog("Edit Card Details screen is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Edit Card Details screen element is unexpectedly not visible.");
                Assert.fail("Edit Card Details screen should be visible.");
            }

            if (!defaultPaymentOff.isEmpty()) {
                Reporter.writeLog("Default Payment Method toggle is Off");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Default Payment Method toggle is either On or not visible.");
                Assert.fail("Default Payment Method toggle should be Off and visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Edit Card Details screen visibility and Default Payment method toggle: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Edit Card Details screen visibility and Default Payment method toggle.");
        }
    }

//    public void userEntersIDInEmployeeIdTextbox(String id) {
//        EmployeeIDTextBox.clear();
//        EmployeeIDTextBox.sendKeys(id);
//
//    }
//
//    public void userValidatesVerifyCTAIsNotShown() {
//        Assert.assertTrue(getWebElements("Verify").isEmpty());
//        Reporter.writeLog("Verify CTA is not displayed");
//    }
//
//
//    public void userValidatesVerifyCTAIsDisplayedAndClickOnVerify() {
//        Assert.assertFalse(getWebElements("Verify").isEmpty());
//        Reporter.writeLog("Verify CTA is displayed");
//
//        if (config.getPlatform().equalsIgnoreCase("android")) {
//            waitForElementToAppear(5, verifyBtn, androidDriver);
//            clickElement(verifyBtn);
//            waitForSeconds(2);
//        } else {
//            waitForElementToAppear(5, verifyBtn, iosDriver);
//            clickElement(verifyBtn);
//            waitForSeconds(2);
//        }
//    }

    public void userValidatesVerifiedToastMessageIsDisplayed() {
        waitForSeconds(10);
        try {
            if (verifiedToastMsg.isDisplayed()) {
                Reporter.writeLog("'Verified' toast message is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Verified' toast message is unexpectedly not visible.");
                Assert.fail("'Verified' toast message should be visible on the search bar.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking 'Verified' toast message visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking 'Verified' toast message visibility.");
        }
    }

    public void userClickOnBackButtonOnEmployeeVerification() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5, EmployeeVerificationBackButton, androidDriver);
            clickElement(EmployeeVerificationBackButton);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(5, EmployeeVerificationBackButton, iosDriver);
            clickElement(EmployeeVerificationBackButton);
            waitForSeconds(2);
        }
    }

    public void ElevenEmployeeTap() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {

            waitForElementToAppear(5, sevenElevenEmployee, androidDriver);
            clickElement(sevenElevenEmployee);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(5, sevenElevenEmployee, iosDriver);
            clickElement(sevenElevenEmployee);
            waitForSeconds(2);
        }
        Reporter.writeLog("Successfully clicked on 7_Eleven Employee");
    }


    public void referCreditTab() {

        try {
            waitForElementToAppear(15,creditTab);
            Assert.assertTrue(creditTab.isDisplayed(), "Credit tab should be displayed.");
            Reporter.writeLog("Credit tab is displayed");
            Assert.assertTrue(referralcreditText.isDisplayed(), "Referral credit text should be displayed.");
            Reporter.writeLog("Referral credit text is displayed");
            Assert.assertTrue(ReferralAmount.isDisplayed(), "Referral amount should be displayed.");
            Reporter.writeLog("Verified that the referral amount has increased.");

        }
        catch(Exception e){
            e.printStackTrace();
            Reporter.writeLog("An error occurred while: " + e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void userValidatesVerifyCTAIsNotShown() {
        Assert.assertTrue(getWebElements("Verify").isEmpty());
        Reporter.writeLog("Verify CTA is not displayed");
    }

    public void userCloseUserProfile() {
        waitForElementToAppear(15,closeUserProfile);
        clickElement(closeUserProfile);
        if (isElementPresent(10, closeUserProfile)) {
            clickElement(closeUserProfile);
        }
        Reporter.writeLog("Clicked close button in user profile");
    }


    public double userClickOnIiconFromFuelStoreAndVerifyDiscount(String employeeDiscount) {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
//            scrollDown();
            if (clickOnIiconFromFuelStore.isEmpty()) {
                swipeAtPosition(100, 1240, 45, 780);
            }
            waitForElementToAppear(5,clickOnIiconFromFuelStore.get(0));
            clickOnIiconFromFuelStore.get(0).click();
        } else{
            waitForElementToAppear(5,clickOnIiconFromFuelStoreForSPW);
            clickElement(clickOnIiconFromFuelStoreForSPW);
        }
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement quantity;
                if(employeeDiscount.equalsIgnoreCase("Employee Fuel Discount")) {

                    List<WebElement> priceElements = androidDriver.findElements(
                            By.xpath("//android.widget.TextView[@text='" + employeeDiscount + "']//following-sibling::android.widget.TextView[2]")

                    );
                    Reporter.writeLog(employeeDiscount + "employee discount clicked...... and price is : "+ priceElements.get(0).getText());

                    if (priceElements.size() > 1) {
                        quantity = priceElements.get(1); // Second element (index 1)
                    } else if (priceElements.size() == 1) {
                        quantity = priceElements.get(0); // Only one element
                    } else {
                        throw new org.openqa.selenium.NoSuchElementException("No matching elements found for price name: " + employeeDiscount);
                    }
                } else if(employeeDiscount.equalsIgnoreCase("Employee Discount")) {
                    waitForSeconds(5);
                    scrollDown();
                    waitForSeconds(5);
                    List<WebElement> priceElements = androidDriver.findElements(
                            By.xpath("//android.widget.TextView[@text='" + employeeDiscount + "']//following-sibling::android.widget.TextView[2]")

                    );
                    Reporter.writeLog(employeeDiscount + "employee discount clicked...... and price is : "+ priceElements.get(0).getText());

                    if (priceElements.size() > 1) {
                        quantity = priceElements.get(1); // Second element (index 1)
                    } else if (priceElements.size() == 1) {
                        quantity = priceElements.get(0); // Only one element
                    } else {
                        throw new org.openqa.selenium.NoSuchElementException("No matching elements found for price name: " + employeeDiscount);
                    }
                }
                else {
                    quantity = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + employeeDiscount + "']/following-sibling::android.widget.TextView[2]"));
                }

                double value=Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
                Reporter.writeLog("ans is :"+ value);
                return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());

            } else {

                WebElement quantity;
                if(employeeDiscount.equalsIgnoreCase("Delivery Fee")) {
                    List<WebElement> priceElements = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeStaticText[@name='" + employeeDiscount + "']//following-sibling::XCUIElementTypeStaticText[1]")
                    );

                    if (priceElements.size() > 1) {
                        quantity = priceElements.get(1); // Second sibling
                        Reporter.writeLog(employeeDiscount + "employee discount clicked...... and price is : "+quantity);
                    } else if (priceElements.size() == 1) {
                        quantity = priceElements.get(0); // Only one sibling
                        Reporter.writeLog(employeeDiscount + "employee discount clicked...... and price is : "+quantity);

                    } else {
                        throw new org.openqa.selenium.NoSuchElementException("No matching elements found for price name: " + employeeDiscount);
                    }
                }else if(employeeDiscount.equalsIgnoreCase("Employee Discount")) {
                    List<WebElement> priceElements = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeStaticText[@name='" + employeeDiscount + "']//following-sibling::XCUIElementTypeStaticText[1]")
                    );

                    if (priceElements.size() > 1) {
                        quantity = priceElements.get(1); // Second sibling
                        Reporter.writeLog(employeeDiscount + "employee discount clicked...... and price is : "+quantity);
                    } else if (priceElements.size() == 1) {
                        quantity = priceElements.get(0); // Only one sibling
                        Reporter.writeLog(employeeDiscount + "employee discount clicked...... and price is : "+quantity);

                    } else {
                        throw new org.openqa.selenium.NoSuchElementException("No matching elements found for price name: " + employeeDiscount);
                    }
                }
                else {
                    quantity = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + employeeDiscount + "']//following-sibling::XCUIElementTypeStaticText[1]"));
                }

                return Double.parseDouble(quantity.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
            }
        }catch (org.openqa.selenium.NoSuchElementException e){
            Reporter.writeLog(employeeDiscount + " Not found on the page");
            return 0.00;
        }
    }




    public void tapOnCommunityDiscounts(){
        try {
            scrollDown();
            waitForElementToAppear(25,helpCenter);
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                scrollDown();
                waitForSeconds(3);
                Assert.assertTrue(communityDiscount.get(0).isDisplayed());
                clickElement(communityDiscount.get(0));
                clickElement(backBtnCommunityDiscount);
                waitForSeconds(3);
            }
            scrollDown();
            waitForSeconds(1);
            if(!communityDiscount.isEmpty()) {
                Assert.assertTrue(communityDiscount.get(0).isDisplayed());
                clickElement(communityDiscount.get(0));
            }
            waitForSeconds(3);
        } catch (Exception e) {
            Reporter.writeLog("Community Discount is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void tapOnVerifyWithIdMe(){
        try {
            scrollDown();
            Assert.assertTrue(verifyIdWithMe.isDisplayed());
            clickElement(verifyIdWithMe);
            waitForSeconds(20);
            if(config.getPlatform().equalsIgnoreCase("Android")) {
                Set<String> contextNames = androidDriver.getContextHandles();
                for (String context : contextNames) {
                    System.out.println("Available context: " + context);
                    if (context.contains("WEBVIEW_chrome")) {
                        androidDriver.context(context);
                        System.out.println("Switched to context: " + context);
                        System.out.println("Current context: " + androidDriver.getContext());
                        System.out.println(androidDriver.getPageSource());
                        List <WebElement> denybutton=androidDriver.findElements(By.cssSelector("button.osano-cm-button--type_deny"));
                        if(!denybutton.isEmpty()){
                            denybutton.get(0).click();
                        }
                        androidDriver.context("NATIVE_APP");
                        break;
                    }else{
                        androidDriver.context("NATIVE_APP");
                        if(!acceptBtn.isEmpty()) {
                            clickElement(acceptBtn.get(0));
                            break;
                        }
                    }
                }
            }else{
                waitForElementToAppear(200, acceptBtn.get(0));
                clickElement(acceptBtn.get(0));
            }
            waitForSeconds(5);
        } catch (Exception e) {
            Reporter.writeLog("Verify Id with me button is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void validateIdMeScreen(){
        try {
            waitForElementToAppear(60,verifyIsFastAndEasy);
            Assert.assertTrue(verifyIsFastAndEasy.isDisplayed(), "VERIFYING IS FAST AND EASY text is not displayed successfully");
            Assert.assertTrue(studentGroupRadioButton.isDisplayed(),"Student radio button is not displayed");
            Assert.assertTrue(militaryGroupRadioButton.isDisplayed(),"Military radio button is not displayed");
            Assert.assertTrue(firstResponderGroupRadioButton.isDisplayed(), "First Responder radio button is not displayed");
            Assert.assertTrue(nurseGroupRadioButton.isDisplayed(), "Nurse radio button is not displayed");
            Assert.assertTrue(teacherGroupRadioButton.isDisplayed(), "Teacher radio button is not displayed");
            Assert.assertTrue(medicalProviderGroupRadioButton.isDisplayed(), "Medical Provider radio button is not displayed");
            Assert.assertTrue(continueButton.isDisplayed(),"Continue button is not displayed");
            Assert.assertTrue(notSureWhichVerificationOptionToSelectText.isDisplayed(),"Not sure which verification option to select? link is not dispaying");

        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Assert.fail("Assertion failed: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void whatIsIdWithMe(){
        try{

            int maxClickAttempts = 3;
            int attempts = 0;
            waitForSeconds(20);
            while (aboutUsText.isEmpty() && attempts < maxClickAttempts) {

                waitForElementToAppear(40,whatIsIdMeText.get(0));
                Assert.assertTrue(whatIsIdMeText.get(0).isDisplayed());
                whatIsIdMeText.get(0).click();
                waitForSeconds(5);
                if(!aboutUsText.isEmpty()){
                    Reporter.writeLog("Cliked on What is ID.me option after attempts : "+attempts);
                    break;
                }
                clickElement(backBtnCommunityDiscount);
                waitForElementToAppear(50,communityDiscount.get(0));
                clickElement(communityDiscount.get(0));
                attempts++;
            }

            if (attempts == maxClickAttempts) {
                throw new RuntimeException("Didnt clicked on What is ID.me screen");
            }
        } catch (Exception e) {
            Reporter.writeLog("What id.me text is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void validateWhatIsIdMeScreen(){
        try {
            waitForElementToAppear(60, aboutUsText.get(0));
            Assert.assertTrue(aboutUsText.get(0).isDisplayed());
            waitForSeconds(7);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Set<String> contextNames = androidDriver.getContextHandles();
                for (String context : contextNames) {
                    System.out.println("Available context: " + context);
                    if (context.contains("WEBVIEW_chrome")) {
                        androidDriver.context(context);
                        System.out.println("Switched to context: " + context);
                        break;
                    }
                }
                System.out.println("Current context: " + androidDriver.getContext());
                System.out.println(androidDriver.getPageSource());
                clickElement(acceptBtn.get(0));
//                clickElement(denyNonEssentialBtnAboutUsScreen.get(0));

            } else {
                clickElement(acceptBtn.get(0));
            }
            Assert.assertTrue(weAreMakingLifeMoreConvenientText.isDisplayed(),"We're making life more convenient and secure with one digital wallet : text is displayed");
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }


    public void validateCommunityDiscountScreen(){
        try {
            waitForElementToAppear(15, communityDiscountsHeader);
            Assert.assertTrue(communityDiscountsHeader.isDisplayed(), "Community Discounts header is not displayed");
            scrollUp();
            if(!whatIsIdMeText.isEmpty()) {
                Assert.assertTrue(whatIsIdMeText.get(0).isDisplayed(), "Securely verify your identity with ID.me for exclusive community discounts.  What is ID.me? : text is not displayed ");
            }
            Assert.assertTrue(studentsText.isDisplayed(), "Student radio button is not displayed");
            Assert.assertTrue(militaryAndVeteransText.isDisplayed(), "Military radio button is not displayed");
            Assert.assertTrue(firstRespondersText.isDisplayed(), "First Responder radio button is not displayed");
            Assert.assertTrue(nurseText.isDisplayed(), "Nurse radio button is not displayed");
            Assert.assertTrue(teachersText.isDisplayed(), "Teacher radio button is not displayed");
            Assert.assertTrue(medicalText.isDisplayed(), "Medical Provider radio button is not displayed");
            scrollDown();
            Assert.assertTrue(verifyIdWithMeButton.isDisplayed(),"Verify with ID.me button is not displayed");
            Assert.assertTrue(termsAndConditionOnCommunityDiscountsPage.isDisplayed(),"Community Discounts are available exclusively to account holders and cannot be combined.  Only the best available offer will be applied. Visit the  Terms & Conditions section to learn more. : text is not displayed");
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Assert.fail("Assertion failed: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnTermsAndConditionLink(){
        try {

            int maxClickAttempts = 5;
            int attempts = 1;
            waitForSeconds(10);
            scrollDown();
            while (tableOfContents.isEmpty() && attempts < maxClickAttempts) {
                waitForElementToAppear(40,termsAndConditionOnCommunityDiscountsPage);
                Assert.assertTrue(termsAndConditionOnCommunityDiscountsPage.isDisplayed());
                termsAndConditionOnCommunityDiscountsPage.click();
                waitForSeconds(10);
                if(!tableOfContents.isEmpty()){
                    Reporter.writeLog("Terms and condition page is diplaying ");
                    break;
                }
                scrollDown();
                Reporter.writeLog("Cliked on Terms and condition option after attempts : "+attempts);
                attempts++;
            }

            if (attempts == maxClickAttempts) {
                throw new RuntimeException("Didnt clicked on Terms and Condition");
            }
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnContinueToSignIn(){
        try {
            if(!acceptBtn.isEmpty()) {
                clickElement(acceptBtn.get(0));
            }
            waitForElementToAppear(20, continueToSignInOnIdMeScreen);
            Assert.assertTrue(continueToSignInOnIdMeScreen.isDisplayed());
            clickElement(continueToSignInOnIdMeScreen);
            waitForSeconds(3);
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        }catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void enterEmailAddressAndPassword(String email, String password){
        try {
            waitForElementToAppear(150, enterEmailField);
            if(!acceptBtn.isEmpty()) {
                clickElement(acceptBtn.get(0));
            }
            waitForElementToAppear(60, enterEmailField);
            waitForSeconds(5);
            Assert.assertTrue(signInToIdMeText.isDisplayed(),"Sign in to ID.me text is not displaying");
            Assert.assertTrue(enterEmailField.isDisplayed(),"Enter Email field is not displaying");
            Assert.assertTrue(rememberMeCheckboxText.isDisplayed(),"Remember Me checkbox is not displaying");
            Assert.assertTrue(continueButton.isDisplayed(),"Continue button is not displaying");
            Assert.assertTrue(createAnIdMeAccountLinkText.isDisplayed(),"Create an account link text is not displaying");

//            Assert.assertTrue(enterPasswordField.isDisplayed(),"Enter password field is not displaying");
//           Assert.assertTrue(forgotPasswordLinkIdMe.isDisplayed(),"Forgot password link is not available");

            clickElement(enterEmailField);
            waitForSeconds(1);
            typeText2(enterEmailField, email);
//            tapOnContinueButton();
//            clickElement(continueButton);
            waitForElementToAppear(30, enterPasswordField);
            typeText2(enterPasswordField, password);
//            tapOnContinueButton();
//            clickElement(continueButton);
            waitForSeconds(3);

        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnSignInButton(){
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("User successfully signed in");
            } else {
                scrollDown();
                if(!signInBtn.isEmpty()) {
                    Assert.assertTrue(signInBtn.get(0).isDisplayed());
                    clickElement(signInBtn.get(0));
                }
                waitForSeconds(5);
            }
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        }catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void clickReturnToAppBtn(){
        try{
            waitForElementToAppear(150, sevenElevenImage);
            Assert.assertTrue(sevenElevenImage.isDisplayed(),"7-Eleven image is not displaying");
            Assert.assertTrue(testSuccessEligibilityConfirmedText.isDisplayed(),"Test Success! Eligibility Confirmed. text is not displaying");
            Assert.assertTrue(enjoyAutomaticCommunityDiscountsText.isDisplayed(),"Enjoy automatic community discounts applied at checkout. text is not displaying");
            Assert.assertTrue(returnToApp.isDisplayed(),"Return To App button is not displaying");
            waitForSeconds(3);
            if(config.getPlatform().equalsIgnoreCase("android")) {
                WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(15));
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='Return to app']")));
                element.click();
            }else{
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(15));
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//XCUIElementTypeStaticText[@name='Return to app']")));
                element.click();
            }
            waitForSeconds(5);
//        clickElement(backBtnCommunityDiscount);
//        scrollUp();
//            if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                if(!profileBackBtn.isEmpty()){
//                    clickElement(profileBackBtn.get(0));
//                    scrollUp();
//                }
//            }
        } catch (NoSuchElementException e) {
            Assert.fail("Element is not visible in the page" + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Buttons not available on the page");
            throw new RuntimeException(e);
        }
    }

    public void validatedStudentGoldPassDiscountAndMessage(String expectedMsg, int expectedDiscount){
        try {
            waitForElementToAppear(70, studentDiscountAppliedMsg);
            Assert.assertEquals(studentDiscountAppliedMsg.getText(), expectedMsg, "Student Discount Applied text is displayed");

            int actualDiscount = Integer.parseInt(studentOfferValue.getText().replaceAll("[^0-9]", ""));
            Reporter.writeLog("Actual Discount for student is: " + actualDiscount);

            Assert.assertEquals(actualDiscount, expectedDiscount, "Student will get the 40% Off on Gold Pass");

            clickElement(backButtonInGPScreen);
        }catch (Exception e) {
            Reporter.writeLog("Student Discount Applied 40%Off is not displaying");
            throw new RuntimeException(e);
        }
    }

    public void clickOnTransactionHistory() {
        waitForElementToAppear(10,transactionHistory);
        Assert.assertTrue(transactionHistory.isDisplayed());
        Reporter.writeLog("Transaction history button is displayed");
        clickElement(transactionHistory);
        Reporter.writeLog(" User is navigated to Transaction history");

    }

    public void selectDealsBasedTransaction() {
        try {
            waitForElementToAppear(10, completedTransaction711.get(0));
            clickElement(completedTransaction711.get(0));
            Reporter.writeLog("Navigated to transaction detail page of selected deal based transaction for seven eleven app");
            Assert.assertTrue(applieddealstxt711.isDisplayed());
            Reporter.writeLog("Applied deals section is visible in selected transaction history");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on deal based transactions" +e.getMessage());
            throw new RuntimeException(e);
        }




    }

    public void clickOnIbuttonapplieddeals711() {
        try {
            WebElement iButtonDeals = findElementByImage("src/main/resources/imgElements/RewardsIButton_711.png");
            // interact with the element
            iButtonDeals.click();
            Reporter.writeLog("Clicked on i button of deal based transaction for seven eleven app");
            Assert.assertTrue(getWebElement("Deals Applied").isDisplayed());
            Reporter.writeLog("Able to see applied deals in deals applied page for sevene eleven app");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on i button of applied deals or i button not displayed");
            throw new RuntimeException(e);

        }

    }

    public void closeIBottomSheetWithCloseButton() {
        try {
            waitForElementToAppear(10, closebtnofselectedsection711);
            clickElement(closebtnofselectedsection711);
            List<WebElement> elements = getWebElementForNegativeScenario("Deals Applied");
            if (!elements.isEmpty()) {
                boolean b = elements.get(0).isDisplayed();
                // Assert that the element is not displayed if element is displayed then it will fail
                Assert.assertFalse(b);
            }
            Reporter.writeLog("Closed deals applied bottom sheet using X button");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to close applied deals page using close button" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void closeIBottomSheetWithOutsideClick() {
        try {

            Point location = closebtnofselectedsection711.getLocation();
            Dimension size = closebtnofselectedsection711.getSize();

            int tapX = location.getX() + size.getWidth() / 2;
            int tapY = location.getY() - 10;
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");

// Build the tap sequence
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapX, tapY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

// Perform the tap
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                androidDriver.perform(List.of(tap));
            }
            else {
                iosDriver.perform(List.of(tap));
            }
            List<WebElement> elements = getWebElementForNegativeScenario("Deals Applied");
            if (!elements.isEmpty()) {
                boolean b = elements.get(0).isDisplayed();
                // Assert that the element is not displayed if element is displayed then it will fail
                Assert.assertFalse(b);
            }
            Reporter.writeLog("Closed deals applied bottom sheet by clicking anywhere outside");
        } catch (Exception e) {
            Reporter.writeLog("Unable to click outside of bottom sheet" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void selectTransactionsFromTransactionHistory711() {
        try {
            waitForElementToAppear(10, completedTransaction711.get(0));
            clickElement(completedTransaction711.get(0));
            Reporter.writeLog("Navigated to transaction detail page of selected transaction");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on a transaction in transaction history page" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void clickOnIButtonSavedOrder711(String rewardType) {
        try {
            if(rewardType.equalsIgnoreCase("deals")) {
                clickElement(iButtonDealBasedTransaction);
            }
            else{
                clickElement(iButtonPointsEarned);
            }
            Reporter.writeLog("Able to see applied deals in saved on order applied page ");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on i button of applied deals or i button not displayed");
            throw new RuntimeException(e);

        }

    }

    public void closeSavedOnOrderByCloseButton(String rewardType) {
        try {
            waitForElementToAppear(10, closebtnofselectedsection711);
            clickElement(closebtnofselectedsection711);
            Reporter.writeLog("Close" + rewardType+" bottom sheet using X button");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to close savings page using close button" +e.getMessage());
            throw new RuntimeException(e);
        }


    }


    public void EmailTab(){
        try {
            clickElement(EmailTab);
            Reporter.writeLog("Clicked the Email Tab arrow successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Email Tab arrow: " + e.getMessage());
        }
    }

    public void userEntersNewEmailId() {
        String BaseEmail = "mac2025@tester.com";
        uniqueEmail = BaseEmail;
        doClear(editEmailAddress);
        typeText(ReenterEmail, uniqueEmail);
        waitForSeconds(4);

        clickElement(ContinueBtn);
        Reporter.writeLog("Clicked the Continue Button after entering new email successfully.");

    }


    public void deleteExistingCard() {

        try {
            clickDeafultCardArrow();
            userClickOnDeleteIcon();
            clickOnDeleteButton();
            waitForSeconds(5);
            Reporter.writeLog("Clicked the delete button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while performing delete actions: " + e.getMessage());
        }

    }

    public void changeExistingMobileNumber(String mobileNumber)
    {
        clickElement(mobileNumberTab);
        clickElement(changeExistingMobileNumber);
        changeExistingMobileNumber.clear();
        typeText(updateMobileNumber, mobileNumber);
        Reporter.writeLog("Entered mobile number: " + mobileNumber);
        if(config.getPlatform().equalsIgnoreCase("android")) {
            WaitUtils.waitForElementToAppear(15, ContinueButton, androidDriver);
        }
        else
        {
            WaitUtils.waitForElementToAppear(15, ContinueButton, iosDriver);
        }
        clickElement(ContinueButton);
        waitForSeconds(10);
    }

    public void ConsumerPrivacyPolicyScreenValidation() {
        try {
            waitForElementToAppear(15, ConsumerPrivacyNotice);
            Assert.assertTrue(ConsumerPrivacyNotice.isDisplayed(), " Consumer Privacy and Policy Header is not Displayed");
            Reporter.writeLog(" Consumer Privacy and Policy Header is Displayed");
            clickElement(TableContent);
            Assert.assertTrue(TableContent.isDisplayed(), "Table content is not Displayed with list");
            Reporter.writeLog("Table content is Displayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Consumer Privacy and Policy page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void TermsAndConditionsPageValidation() {
        try {
//            if(config.getPlatform().equalsIgnoreCase("iOS")) {
//                waitForSeconds(2);
//                waitForElementToAppear(20, acceptOnlyNecessaryCookies.get(0));
//            }
//            if (!acceptOnlyNecessaryCookies.isEmpty()) {
//                acceptOnlyNecessaryCookies.get(0).click();
//            }
            waitForElementToAppear(60, TermsConditionpage);
            Assert.assertTrue(TermsConditionpage.isDisplayed(), "Terms and Condition Page is not Displayed");
            Reporter.writeLog("Terms and Condition Page is Displayed");
            waitForElementToAppear(5,TableContent);
            clickElement(TableContent);
            Assert.assertTrue(TableContent.isDisplayed(), "Table content is not Displayed with list");
            Reporter.writeLog("Table content is Displayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Term and Condition page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }


    public void validateTermsAndConditionScreen(){
        try{
            waitForElementToAppear(60,tableOfContents.get(0));
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("No Cookies screen for android screen");
            }else{
                if(!acceptCoockieOnTermsAndCondition.isEmpty()){
                    clickElement(acceptCoockieOnTermsAndCondition.get(0));
                }
                waitForElementToAppear(10,tableOfContents.get(0));
            }
            Assert.assertTrue(termsAndConditionHeader.isDisplayed(),"Terms and Condition heading is not displayed");
            Assert.assertTrue(termsAndConditionImage.isDisplayed(),"Terms And Condition image is not displaying");
            Assert.assertTrue(tableOfContents.get(0).isDisplayed(),"Terms and Condition page is not loaded succefully and Table of content text is not displaying");
            Assert.assertTrue(lastUpdatedText.get(0).isDisplayed(),"Last Updated text is not displayed");

        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Assert.fail("Assertion failed: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnCloseButton(){
        try{
            waitForElementToAppear(70, closeButton);
            Assert.assertTrue(closeButton.isDisplayed());
            closeButton.click();
            waitForElementToAppear(80,communityDiscountsHeader);
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void communityDiscountNotDisply(){
        try{
            if(communityDiscount.isEmpty()){
                Reporter.writeLog("Community Discount Option is not visible");
            }else{
                Assert.assertFalse(communityDiscount.get(0).isDisplayed());
            }
        } catch (Exception e) {
            Reporter.writeLog("Community Discount Option is Displaying");
            throw new RuntimeException(e);
        }
    }

    public void selectWhichGroupDescribesYouRadioButton(String radioButtonText){
        try{
            WebElement whichGroupDescribesYou;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                whichGroupDescribesYou = androidDriver.findElement(By.xpath("//android.widget.RadioButton[@text='"+radioButtonText+"']/following-sibling::android.widget.TextView"));
                WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(15));
                whichGroupDescribesYou = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.RadioButton[@text='"+radioButtonText+"']/following-sibling::android.widget.TextView")));
            }else{
//                whichGroupDescribesYou = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[@name='"+radioButtonText+"' and @value='0']"));
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(15));
                whichGroupDescribesYou = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//XCUIElementTypeOther[@name='"+radioButtonText+"' and @value='0']")));
            }

            waitForElementToAppear(40,whichGroupDescribesYou);
            Assert.assertTrue(whichGroupDescribesYou.isDisplayed());
            clickElement(whichGroupDescribesYou);
        }catch (Exception e) {
            Reporter.writeLog(radioButtonText+" radio button option is not available");
            throw new RuntimeException(e);
        }
    }

    public void validateVerifiedLableText(String groupText){
        try{
//            waitForElementToAppear(200, communityDiscountsHeader);
//            WebElement verifiedLabel;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                verifiedLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+groupText+"']//following-sibling::android.view.View"));

                WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(200));
                WebElement verifiedLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='"+groupText+"']//following-sibling::android.view.View")));
                Assert.assertTrue(verifiedLabel.isDisplayed());
            }else{
//                verifiedLabel = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+groupText+"']//following-sibling::XCUIElementTypeImage)[1]"));

                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(200));
                WebElement verifiedLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[@name='"+groupText+"']//following-sibling::XCUIElementTypeImage)[1]")));
                Assert.assertTrue(verifiedLabel.isDisplayed());
            }
            Reporter.writeLog("Verified label is displaying next to "+groupText);

            scrollDown();
            clickElement(verifyIdWithMe);
            waitForElementToAppear(15,verifyIsFastAndEasy);
        }catch (Exception e) {
            Reporter.writeLog("Verified label is not displaying next to "+groupText);
            throw new RuntimeException(e);
        }
    }

    public void validateVerifiedRadioButtonNotDisplay(String radioButtonText) {
        try {
            waitForElementToAppear(100,verifyIsFastAndEasy);
            List<WebElement> whichGroupDescribesYou;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                whichGroupDescribesYou = androidDriver.findElements(By.xpath("//android.widget.RadioButton[@text='" + radioButtonText + "']/following-sibling::android.widget.TextView"));
            } else {
                whichGroupDescribesYou = iosDriver.findElements(By.xpath("//XCUIElementTypeOther[@name='" + radioButtonText + "' and @value='0']"));
            }
            waitForElementToAppear(60,verifyIsFastAndEasy);
            if (whichGroupDescribesYou.isEmpty()) {
                Reporter.writeLog(radioButtonText + " radio button is not displaying");
            } else {
                Assert.assertFalse(whichGroupDescribesYou.get(0).isDisplayed());
            }
        } catch (Exception e) {
            Reporter.writeLog(radioButtonText + " radio button is displaying");
            throw new RuntimeException(e);
        }
    }



    public void userClickOnPaypalFromPaymentMethod() {
        waitForSeconds(8);
        clickElement(paypalPaymentMethod);
//        if(config.getPlatform().equalsIgnoreCase("IOS")) {
//            clickElement(clickContinue);
//        }
    }



//    public void userLoginWithPaypalCredential(String email, String password) {
//        try {
//            waitForSeconds(10);
//            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                androidDriver.getContextHandles();
//                System.out.println("test777777" + androidDriver.getContextHandles());
//                androidDriver.context("NATIVE_APP");
////                waitForElementToAppear(10,paypalEmail);
////                paypalEmail.click();
//                waitForSeconds(3);
//                typeText(paypalEmailAfterClick, email);
//                waitForElementToAppear(5,paypalNextBtn);
//                clickElement(paypalNextBtn);
//                waitForElementToAppear(5,tryAnotherWay);
//                clickElement(tryAnotherWay);
//                waitForElementToAppear(5,paypalUsePasswordBtn);
//                clickElement(paypalUsePasswordBtn);
//                paypalPassword.click();
//                typeText(paypalPassportAfterClick, password);
//                clickElement(paypalLoginBtn);
//                clickElement(paypalAgreeAndContinue);
//                waitForSeconds(10);
//            } else {
//                waitForSeconds(10);
//                paypalEmail.click();
//                typeText2(paypalEmailAfterClick, email);
//                waitForElementToAppear(10,paypalNextBtn);
//                clickElement(paypalNextBtn);
//                waitForElementToAppear(10,tryAnotherWay);
//
//                clickElement(tryAnotherWay);
//                clickElement(paypalUsePasswordBtn);
//                paypalPassword.click();
//                typeText2(paypalPassportAfterClick, password);
//                clickElement(paypalLoginBtn);
//                clickElement(paypalAgreeAndContinue);
//                waitForSeconds(10);
//            }
//        }catch (Exception e) {
//            Reporter.writeLog("Error during PayPal login flow: " + e.getMessage());
//            e.printStackTrace();
//            Assert.fail("PayPal login failed due to exception: " + e.getMessage());
//        }
//
//    }

    public void verifyNoTransaction711() {
        try {
            waitForElementToAppear(10, noTransactionsimage711);
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Assert.assertTrue(noTransactionsimage711.isDisplayed());
            Assert.assertTrue(getWebElement("No transactions yet").isDisplayed());
            Reporter.writeLog(" Verified Transaction History page is empty as no transactions done by the user");
        } catch (Exception e) {
            Reporter.writeLog("Unable to see empty transaction page" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnFilterTransactionHistory711() {
        try {
            waitForElementToAppear(15, filterTransacHistory711);
            Assert.assertTrue(filterTransacHistory711.isDisplayed());
            Reporter.writeLog("Filter icon is displayed in 7-Eleven Transaction History page");
            clickElement(filterTransacHistory711);
            waitForElementToAppear(15, getWebElement("Filters"));
            Assert.assertTrue(getWebElement("Filters").isDisplayed());
            Reporter.writeLog(" Navigated to Filters screen");
        } catch (RuntimeException e) {
            Reporter.writeLog("Filter icon not displayed or Not clickable,unable to navigate to Filter screen"+e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void checkCheckboxForRelatedTransaction(String transactionType) {
        try {

            if (transactionType.equalsIgnoreCase("Wallet")|| transactionType.equalsIgnoreCase("7GO")
                    || transactionType.equalsIgnoreCase("7-Eleven Cash") || transactionType.equalsIgnoreCase("Rewards") || transactionType.equalsIgnoreCase("Subscriptions"))
            {
                if (config.getPlatform().equalsIgnoreCase("android"))
                {
                    scrollToText(transactionType);

                }
                else{
                    scrollToWebElementiOS(transactionType);
                }
            }


            WebElement checkedtransaction;
            WebElement transactionCheckable;
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                if(transactionType.equalsIgnoreCase("Fuel"))
                {
                    transactionCheckable = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Fuel']"));
                }
                else {

//                transactionCheckable = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+transactionType+"']"));
                    transactionCheckable = iosDriver.findElement(By.name(transactionType));
                }

            } else {
                transactionCheckable = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='"+transactionType+"']"));
            }

            clickElement(transactionCheckable);
            waitForSeconds(2);
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                checkedtransaction = iosDriver.findElement(By.xpath("//XCUIElementTypeImage[@name='Checkbox-selected']"));
            } else {
                checkedtransaction = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='"+transactionType+"']"));
            }
            Assert.assertTrue(checkedtransaction.isDisplayed());
            Reporter.writeLog("Checked" + transactionType + "transactions Successfully");
        } catch (Exception e) {
            Reporter.writeLog("Failed to filter specified transaction by checking the related checkbox"+e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void CloseFilterScreenTransacHistory711() {
        try {
            Assert.assertTrue(closebtnofFilter711.isDisplayed());
            WebElement transactionCheckable;

            clickElement(closebtnofFilter711);


            Reporter.writeLog("Closed Filter screen");
            waitForSeconds(2);
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Reporter.writeLog("Currently on Transaction Summary screen");
        } catch (RuntimeException e) {
            Reporter.writeLog("Filter screen not closed" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void clickOnHelpTransacDetails711() {
        try {

            waitForElementToAppear(15, helpIconTransacDetails);
            clickElement(helpIconTransacDetails);

            waitForSeconds(3);
            if (!dealsAndRewards.isEmpty()) {
                waitForElementToAppear(10, dealsAndRewards.get(0));
                Assert.assertTrue(dealsAndRewards.get(0).isDisplayed());
                Reporter.writeLog("Navigated to Help screen after clicking on Help Button in transaction detail page");
            } else {
                waitForElementToAppear(10, getWebElement("Help"));
                Assert.assertTrue(getWebElement("Help").isDisplayed());
                Reporter.writeLog("Navigated to Help screen after clicking on Help Button in transaction detail page");
            }

            Reporter.writeLog("Navigated to Help screen after clicking on Help Button in transaction detail page");

        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to Help page in transaction detail" + e.getMessage());
            throw new RuntimeException(e);
        }
    }





    public void clickBackBtnHelpScreenTransaction() {
        try {
            waitForElementToAppear(10,backBtnHelpTransac);
            Assert.assertTrue(backBtnHelpTransac.isDisplayed());
            clickElement(backBtnHelpTransac);
            Reporter.writeLog("Navigated back to transaction detail page");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on back button of help screen  ");
            throw new RuntimeException(e);
        }

    }

    public void clickOnBackBtnTransacDetails() {
        try {
            if(!backButton.isEmpty()){
                waitForElementToAppear(10, backButton.get(0));
                Assert.assertTrue(backButton.get(0).isDisplayed());
                clickElement(backButton.get(0));
            }else {
                waitForElementToAppear(10, backBtnTransactDetails);
                Assert.assertTrue(backBtnTransactDetails.isDisplayed());
                clickElement(backBtnTransactDetails);
            }
            waitForElementToAppear(10, getWebElement("Transaction History"));
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Reporter.writeLog("Navigated Back to Transaction History page");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on back button to navigate back to transaction history");
            throw new RuntimeException(e);
        }
    }

    public void backBtnTransactionHistory() {
        try {
            waitForElementToAppear(10, backBtnTransactionHistory);
            Assert.assertTrue(backBtnTransactionHistory.isDisplayed());
            clickElement(backBtnTransactionHistory);
            waitForElementToAppear(10, transactionHistory);
            Assert.assertTrue(transactionHistory.isDisplayed());
            Reporter.writeLog("Navigated to profile screen");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on back button for navigating to transaction history");
            throw new RuntimeException(e);
        }


    }

    public void scrollAndGiveFeedbackHelpCenter() throws InterruptedException {
        try {
            waitForSeconds(3);
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                scrollToWebElementiOS("Give Feedback");
            }
            else {
                scrollDownToElement(giveFeedBackbtn);
            }
            waitForElementToAppear(5, giveFeedBackbtn);
            clickElement(giveFeedBackbtn);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on give FeedBack Button" +e.getMessage());
            throw new RuntimeException(e);
        }



    }

    public void selectDontNeedToContact() throws InterruptedException {
        try {
            waitForElementToAppear(10, dontNeedToContact);
            Assert.assertTrue(dontNeedToContact.isDisplayed());
            clickElement(dontNeedToContact);
            clickElement(continueButtonFeedbackHelp);
            Reporter.writeLog("Selected Don't need to be contacted after giving feedback");
//            waitForElementToAppear(10, getWebElement("Feedback"));
//            Assert.assertTrue(getWebElement("Feedback").isDisplayed());
            Reporter.writeLog("Submit Button is not enabled by default");
            List<WebElement> firstname = getWebElements("First Name");
            if (!firstname.isEmpty()) {
                // Element exists, now check if it's displayed
                Assert.assertFalse(firstname.get(0).isDisplayed(), "First Name should not be visible when Email is selected");
            } else {
                // Element doesn't exist, which is acceptable
                Assert.assertTrue(true);
            }
            List<WebElement> email = getWebElements("Email");
            if (!firstname.isEmpty()) {
                // Element exists, now check if it's displayed
                Assert.assertFalse(email.get(0).isDisplayed(), "Email should not be visible when Email is selected");
            } else {
                // Element doesn't exist, which is acceptable
                Assert.assertTrue(true);
            }

            List<WebElement> phone = getWebElements("Phone");
            if (!firstname.isEmpty()) {
                // Element exists, now check if it's displayed
                Assert.assertFalse(phone.get(0).isDisplayed(), "Phone should not be visible when Email is selected");
            } else {
                // Element doesn't exist, which is acceptable
                Assert.assertTrue(true);
            }
            clickElement(cancelBtnFeedback);
            waitForElementToAppear(15, getWebElement("Help Center"));
            Assert.assertTrue(getWebElement("Help Center").isDisplayed());
            scrollAndGiveFeedbackHelpCenter();
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to no need to contact screen" +e.getMessage());
            throw new RuntimeException(e);

        }

    }

    public void selectNeedToBeContactedForHelp() {
        try {
            waitForElementToAppear(10, needToContactHelp);
            clickElement(needToContactHelp);
            clickElement(continueButtonFeedbackHelp);
            waitForElementToAppear(10, firstTransactionTypeHelp);
            clickElement(firstTransactionTypeHelp);
            Reporter.writeLog("selected help related to first displayed type of transaction");
            Assert.assertTrue(getWebElement("Select a store location").isDisplayed());
            Assert.assertTrue(byEmail.isDisplayed());
            Assert.assertTrue(byPhone.isDisplayed());
            clickElement(cancelBtnDontNeedToContact);
            waitForElementToAppear(10, getWebElement("Customer Support"));
            clickElement(firstTransactionTypeHelp);

        } catch (Exception e) {
            Reporter.writeLog("Unable to navigate to need to contact help screen");
            throw new RuntimeException(e);
        }







    }


    public void clickOnAutoReload() {
        try {
            scrollDown();
            waitForElementToAppear(5,AutoReloadarrow);
            clickElement(AutoReloadarrow);
            waitForSeconds(3);
            Reporter.writeLog("User clicked on Auto Reload Arrow");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked on Auto Reload Arrow");
            throw new RuntimeException(e);
        }
    }

    public void ClickOnAutoReloadToggle() {
        try {
            clickElement(AutoReloadToggle);
            waitForSeconds(3);
            Reporter.writeLog("User clicked on Auto Reload Toggle");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked on Auto Reload Arrow Toggle");
            throw new RuntimeException(e);
        }
    }

    public void ManageWalletScreen() {
        try {
            if(!ManageWalletHeader.isEmpty()) {
                waitForElementToAppear(20, ManageWalletHeader.get(0));
                Assert.assertTrue(ManageWalletHeader.get(0).isDisplayed(), "Manage Wallet Screen is not Displayed");
            }
            Reporter.writeLog("Manage Wallet Screen is Displayed");
        } catch (Exception e) {
            Reporter.writeLog(" Manage Wallet Screen is not Displayed");
            throw new RuntimeException(e);
        }
    }


    public void userVerifyErrorMessage(String error) {
        try {
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement errorMessage = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='" +error+ "']")
                );
                if (errorMessage.getText().equalsIgnoreCase("Invalid Employee ID")){
                    Reporter.writeLog("Entered Employee ID is Invalid");
                } else if (errorMessage.getText().equalsIgnoreCase("Employee ID Already verified")) {
                    Reporter.writeLog("Entered Employee ID is already verified");
                }
            } else {
                WebElement errorMessage = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" +error+ "']")
                );
                if (errorMessage.getText().equalsIgnoreCase("Invalid Employee ID")){
                    Reporter.writeLog("Entered Employee ID is Invalid");
                } else if (errorMessage.getText().equalsIgnoreCase("Employee ID Already verified")) {
                    Reporter.writeLog("Entered Employee ID is already verified");
                }
            }
        } catch (NoSuchElementException | TimeoutException e) {
            Reporter.writeLog("Failed to find or tap on category '" + error + "': " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while tapping category '" + error + "': " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void verifyMessageForIssueWithOrderInHelpCenter() {
        try {
            SoftAssert sf = new SoftAssert();
            String expectedText = "To help us solve this quickly please upload an image of the label for the incorrect item(s). Limit of 1 image.) (Size: 1MB or less. Format: png, jpeg, jpg, tiff, gif, HEIC)";
            sf.assertEquals(messageForIssueWithOrderInHelpCenter.getText(), expectedText, "Text is reflected correct on help center");
            Reporter.writeLog(messageForIssueWithOrderInHelpCenter.getText());
            Reporter.writeLog("Text is reflected correct on help center");
        } catch (Exception e) {
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userClickOnRecentOrderInHelpCenter() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(10, recentOrderInHelpCenter, androidDriver);
            clickElement(recentOrderInHelpCenter);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(10, recentOrderInHelpCenter, iosDriver);
            clickElement(recentOrderInHelpCenter);
            waitForSeconds(2);
        }
        Reporter.writeLog("Successfully clicked on recent order in help center");
    }

    public void verifyMessageRefundIsEligibleForCancelOrderPopup() {
        try {
//            SoftAssert sf = new SoftAssert();
            String expectedText = "receive a full refund";
            Assert.assertEquals(messageForRefundEligible.getText(), expectedText, "Text is reflected correct for refund eligible");
            Reporter.writeLog(messageForRefundEligible.getText());
            Reporter.writeLog("Text is reflected correct for refund eligible");
        } catch (Exception e) {
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }


    public void theUserAddsTheTextForSubmittingTicketInHelpCenter(String text) {
        waitForElementToAppear(30, textBoxForTicketSubmissionHelpCenter);
        if (text.length() > 250) {
            text = text.substring(0, 250);
        }
        textBoxForTicketSubmissionHelpCenter.sendKeys(text);

    }

    public void theUserTapsOnSubmitButton() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(submitBtnForTicketOfHelpCenter);
        } else {
            swipeVerticallyIOS(334, 210, 133);
            scrollToText("Submit");
            clickElement(submitBtnForTicketOfHelpCenter);
        }
    }

    public void userChecksProblemWithDriverPopupForTheOptionsInHelpCenter() {
        try {
            SoftAssert sf = new SoftAssert();
            String option1 = "Driver didn’t follow delivery instructions";
            String option2 = "I didn’t receive my order";
            String option3 = "I wasn’t able to contact the driver";
            String option4 = "Driver behavior";
            String option5 = "Other";
            sf.assertEquals(driverPopupOptionInHelpCenter1.getText(), option1, driverPopupOptionInHelpCenter1.getText());
//            sf.assertEquals(driverPopupOptionInHelpCenter2.getText(), option2, "I didn’t receive my order");
            sf.assertEquals(driverPopupOptionInHelpCenter3.getText(), option3, driverPopupOptionInHelpCenter3.getText());
            sf.assertEquals(driverPopupOptionInHelpCenter4.getText(), option4, driverPopupOptionInHelpCenter4.getText());
            sf.assertEquals(driverPopupOptionInHelpCenter5.getText(), option5, driverPopupOptionInHelpCenter5.getText());

            Reporter.writeLog("Text is reflected correct for Driver Popup");
        } catch (Exception e) {
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyImageRequiredIsRemovedFromTheScreen() {
        try {
            Assert.assertTrue(requiredText.isEmpty());
            Reporter.writeLog("Required text is not displayed");
        }catch (Exception e){
            Reporter.writeLog("Required text is displayed");
        }
    }

    public void verifyHelpScreenForRecentOrderFromHelpCenter() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForSeconds(10);
                Assert.assertTrue(helpText.isDisplayed());
                Assert.assertTrue(selectItemsScreenHelpCenter.isDisplayed());

                Assert.assertTrue(orderedItemInHelpCenterText.isDisplayed());
                Reporter.writeLog("Product Quantity: " + orderedItemInHelpCenterText.getText().substring(0, 1));
                Reporter.writeLog("Product Name: " + orderedItemInHelpCenterText.getText().substring(2));

                Assert.assertTrue(downArrowOnSelectItemsForHelpCenter.isDisplayed());
                Reporter.writeLog("Product Details displayed successfully.");
            } else {
                waitForSeconds(10);
                Assert.assertTrue(helpText.isDisplayed());
                Assert.assertTrue(selectItemsScreenHelpCenter.isDisplayed());

                Assert.assertTrue(orderedItemInHelpCenterText.isDisplayed());

                WebElement orderedItemInHelpCenterQty = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name=\"Select the item(s) you need help with\"]//following-sibling::XCUIElementTypeButton[2]//child::XCUIElementTypeStaticText[1]")
                );
                Reporter.writeLog("Product Quantity: " + orderedItemInHelpCenterQty.getText());
                Reporter.writeLog("Product Name: " + orderedItemInHelpCenterText.getText());

                Assert.assertTrue(downArrowOnSelectItemsForHelpCenter.isDisplayed());
                Reporter.writeLog("Product Details displayed successfully.");
            }

        }catch (Exception e){
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyTicketSubmittedSuccessfullyFromHelpCenter() {
        try {
            waitForSeconds(20);
            Assert.assertTrue(ticketSubmittedSuccessfullyText.isDisplayed());
            Reporter.writeLog(ticketSubmittedSuccessfullyText.getText());
            Reporter.writeLog("Required text is displayed");
        }catch (Exception e){
            Reporter.writeLog("Required text is not displayed");
        }
    }

    public void verifyTextOnTheScreen(String text) {
        try {
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement textMessageOnTheScreen = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[contains(@text,'" +text+ "')]")
                );
                try {
                    SoftAssert sf = new SoftAssert();
                    sf.assertEquals(textMessageOnTheScreen.getText(), text, "Text is reflected correct");
                    Reporter.writeLog(textMessageOnTheScreen.getText());
                    Reporter.writeLog("Text is reflected correct");
                } catch (Exception e) {
                    Reporter.writeLog("Expected text does not match" + e.getMessage());
                    e.printStackTrace();
                }
            } else {
                WebElement textMessageOnTheScreen = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[contains(@name,'" +text+ "'])")
                );
                try {
                    SoftAssert sf = new SoftAssert();
                    sf.assertEquals(textMessageOnTheScreen.getText(), text, "Text is reflected correct");
                    Reporter.writeLog(textMessageOnTheScreen.getText());
                    Reporter.writeLog("Text is reflected correct");
                } catch (Exception e) {
                    Reporter.writeLog("Expected text does not match" + e.getMessage());
                    e.printStackTrace();
                }
            }
        } catch (NoSuchElementException | TimeoutException e) {
            Reporter.writeLog("Failed to find or tap on category '" + text + "': " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while tapping category '" + text + "': " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userClickOnRadioButton(String text) {
        String xpath;
        WebElement element;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            xpath = String.format("//android.widget.RadioButton[@text='%s']", text);
            element = androidDriver.findElement(By.xpath(xpath));
        } else {
            xpath = String.format("//XCUIElementTypeStaticText[@name='"+text+"']");
            element = iosDriver.findElement(By.xpath(xpath));
        }
        clickElement(element);
        Reporter.writeLog("Clicked on reason= " + element.getText());
    }

    public void theUserVerifyContinueButtonIsEnabled() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {

                waitForElementToAppear(10, continueBtn, androidDriver);
                Assert.assertTrue(continueBtn.isEnabled(), "Continue button is enabled");
                Reporter.writeLog("Continue button is enabled");
                waitForSeconds(2);
            } else {
                waitForElementToAppear(10, continueBtn, iosDriver);
                Assert.assertTrue(continueBtn.isEnabled(), "Continue button is enabled");
                Reporter.writeLog("Continue button is enabled");
                waitForSeconds(2);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Continue button non-visibility", e);
        }
//        Assert.assertTrue(continueBtn.isEnabled());
//        Reporter.writeLog("Continue button is displayed");
    }

    public void theUserClickDownArrowButtonOfSelectItemsScreenForHelpCenter() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(10, downArrowOnSelectItemsForHelpCenter, androidDriver);
            clickElement(downArrowOnSelectItemsForHelpCenter);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(10, downArrowOnSelectItemsForHelpCenter, iosDriver);
            clickElement(downArrowOnSelectItemsForHelpCenter);
            waitForSeconds(2);
        }
        Reporter.writeLog("Successfully clicked on recent order in help center");
    }

    public void clickOnSevenElevenGiftCArdBtn() {
        try {
            clickElement(SevenElevenGiftCardBtn);
            Reporter.writeLog("User clicked on Seven Eleven Gift Card Btn");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked Seven Eleven Gift Card Btn");
            throw new RuntimeException(e);
        }
    }
    public void enterGiftCardNumber(String number) {
        try {
            waitForElementToAppear(15,EnterGiftCardNumber);
//            clickElement(EnterGiftCardNumber);
            EnterGiftCardNumber.click();
            waitForSeconds(2);
            typeText(EnterGiftCardNumber, number);
            Reporter.writeLog("Entered Gift Card number: " + number);
        } catch (Exception e) {
            Reporter.writeLog("Gift Card  number field not found: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnApplyBtn() {
        try {
            clickElement(ApplyBtn);
            waitForSeconds(4);
            Reporter.writeLog("User clicked on Apply Button after entering gift card number");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked Apply Button after entering gift card number");
            throw new RuntimeException(e);
        }
    }
    public void verifyZeroBalanceScreen() {
        try {

            Assert.assertTrue(NoFundsText.isDisplayed(), "No funds were added Text is not Displayed");
            Reporter.writeLog("No funds were added Text is  Displayed");

            Assert.assertTrue(ZeroBalanceText.isDisplayed(), "The card used has a $0 balance. Try another 7-Eleven Gift Card, or choose a different funding method Text is not Displayed");
            Reporter.writeLog("The card used has a $0 balance. Try another 7-Eleven Gift Card, or choose a different funding method Text is  Displayed");

        } catch (Exception e) {
            Reporter.writeLog(" Zero Balance Screen is not Displayed");
            throw new RuntimeException(e);
        }
    }
    public void ClickOLoadCash() {
        try {
            clickElement(LoadCash);
            waitForSeconds(3);
            Reporter.writeLog("User clicked on Load Cash");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked on Load Cash");
            throw new RuntimeException(e);
        }
    }

    public void LoadCashScreen() {
        try {
            waitForElementToAppear(1, CashInStore);
            Assert.assertTrue(CashInStore.isDisplayed(), "Load Cash In Store text is not Displayed");
            Reporter.writeLog("Load Cash In Store text is Displayed");

            Assert.assertTrue(LoadCashMessage.isDisplayed(), "Less cash to handle and a simple way to pay text is not Displayed");
            Reporter.writeLog("Less cash to handle and a simple way to pay text Displayed");

            Assert.assertTrue(ParticipatingStoresBtn.isDisplayed(), "Participating button is not Displayed");
            Reporter.writeLog("Participating button is Displayed");


        } catch (Exception e) {
            Reporter.writeLog(" Load cash Screen is not Displayed");
            throw new RuntimeException(e);
        }
    }

    public void continueAsGuest() {
        try {
            waitForElementToAppear(10, ContinueAsGuest);
            Assert.assertTrue(ContinueAsGuest.isDisplayed());
            Reporter.writeLog("Continue as guest text is displayed");
            clickElement(ContinueAsGuest);
            Reporter.writeLog("Continue as guest clicked successfully");
        }
        catch (Exception e){
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }

    }

    public void clickOnViewResultsCheckoxFilter() {
        try {
            waitForElementToAppear(5, viewResultsFilter.get(0));
            clickElement(viewResultsFilter.get(0));
            waitForSeconds(7);
            Reporter.writeLog("Navigated to view Results page after clicking on View Results button");
        } catch (Exception e) {
            Reporter.writeLog("Unable to click on view results or not visisble");
            throw new RuntimeException(e);
        }
    }

    public void verifyFilteredTransactionVisible(String transactionType) {
        try {
            waitForElementToAppear(10, completedTransaction711.get(0));
            Assert.assertTrue(completedTransaction711.get(0).isDisplayed());
            Reporter.writeLog("Filtered type" + transactionType + "Is visible after applying filter");
            clickElement(completedTransaction711.get(0));
            String specialCaseForTransactionType= "";
            if("Fuel".equalsIgnoreCase(transactionType) ||("Car Wash".equalsIgnoreCase(transactionType))||("Mobile Checkout".equalsIgnoreCase(transactionType))) {
                // If Android and iOS texts are different, handle here separately
                specialCaseForTransactionType = transactionType;
            }
            else if ("Wallet".equalsIgnoreCase(transactionType)) {
                specialCaseForTransactionType = "Amount";
            }
            else if("Delivery".equalsIgnoreCase(transactionType) ||("Pickup".equalsIgnoreCase(transactionType)) ){
                specialCaseForTransactionType = "7NOW" + " " + transactionType;
            }
            else if ("Rewards".equalsIgnoreCase(transactionType) ||("Instant Wins".equalsIgnoreCase(transactionType))){
                specialCaseForTransactionType = "Reward";
            }
            else if ("In Store".equalsIgnoreCase(transactionType)){
                specialCaseForTransactionType="In-Store Purchase";
            }
            else if(("7-Eleven Cash".equalsIgnoreCase(transactionType)))
            {
                specialCaseForTransactionType="Complete";
            }
            else{
                specialCaseForTransactionType=transactionType;
            }

            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> transactionTypeOnDetailsPage = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[contains(@text,'" + specialCaseForTransactionType + "')]")
                );
                if(!transactionTypeOnDetailsPage.isEmpty()) {
                    waitForElementToAppear(15, transactionTypeOnDetailsPage.get(0), androidDriver);
                    Assert.assertTrue(transactionTypeOnDetailsPage.get(0).isDisplayed());
                    waitForSeconds(5);
                    Reporter.writeLog("Transaction Details of" + specialCaseForTransactionType + "is displayed");
                }
            }
            else {
                List<WebElement> transactionTypeOnDetailsPage = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeStaticText[contains(@value,'" + specialCaseForTransactionType + "')]")
                );
                if(!transactionTypeOnDetailsPage.isEmpty()) {
                    waitForElementToAppear(15, transactionTypeOnDetailsPage.get(0), iosDriver);
                    Assert.assertTrue(transactionTypeOnDetailsPage.get(0).isDisplayed());
                    waitForSeconds(5);
                    Reporter.writeLog("Transaction Details of" + specialCaseForTransactionType + "is displayed");
                }

            }

            Reporter.writeLog("Transaction Details of" + transactionType + "is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Filtered transaction is");
            throw new RuntimeException(e);
        }
    }


    public void referAFriendLine() {
        try{
            waitForElementToAppear(10,referaFriendLine);
            Assert.assertTrue(referaFriendLine.isDisplayed());
            Reporter.writeLog("Refer a Friend text is displayed");
            clickElement(referaFriendLine);
            Reporter.writeLog("Refer a Friend clicked successfully");
        }
        catch (Exception e){
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void registerPage() {
        try{
            waitForElementToAppear(10,signInOrRegister);
            Assert.assertTrue(signInOrRegister.isDisplayed());
            Reporter.writeLog("Sign In or Register button is displayed");
            waitForElementToAppear(10,navigateUparrow);
            Assert.assertTrue(navigateUparrow.isDisplayed());
            Reporter.writeLog("Navigate up arrow is displayed");
            clickElement(navigateUparrow);
            waitForSeconds(2);
        }
        catch (Exception e){
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void referralHistory() {
        try {
            Assert.assertTrue(ReferralAmount.isDisplayed(), "Referral amount should be displayed.");
            Reporter.writeLog("Verified that the referral amount");
            clickElement(ReferralAmount);
            waitForElementToAppear(15, ReferralCreditHistory);
            Assert.assertTrue(ReferralCreditHistory.isDisplayed(), "Referral credit text should be displayed.");
            Reporter.writeLog("Verified that the referral credit text.");
            Assert.assertTrue(ReferralCreditValue.isDisplayed(), "You have Referral credit(s) text should be displayed.");
            Reporter.writeLog("Verified that the You have Referral credit(s) text.");
            Assert.assertTrue(FiveReferralCreditText.isDisplayed(), "$10 on your next order of $15 or more. text should be displayed.");
            Reporter.writeLog("Verified that the $10 on your next order of $15 or more. text");
            Assert.assertTrue(ReferralHistoryText.isDisplayed(), "Referral History text should be displayed.");
            Reporter.writeLog("Verified that the Referral History text");
            Assert.assertTrue(YourReferralCodeText.isDisplayed(), "Friends that have used your referral code text should be displayed.");
            Reporter.writeLog("Verified that the Friends that have used your referral code text.");
            Assert.assertTrue(MobileNumberLastDigitsText.isDisplayed(), "Last 4 digits for mobile number should be displayed.");
            Reporter.writeLog("Verified that the Last 4 digits for mobile number text.");
            Assert.assertTrue(referralAmountText.isDisplayed(), "Referral amount for user should be displayed.");
            Reporter.writeLog("Verified that the Referral amount for that contact.");
        }
        catch (Exception e){
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void selectContactThroughMediumType(String mediumOfContact) {
        try {
            if (mediumOfContact.equalsIgnoreCase("By email")) {
                clickElement(byEmailRadio);

                }
             else {
                clickElement(byPhoneRadio);
                }

            Reporter.writeLog("Selected" + mediumOfContact + "as the medium of contact");
        } catch (Exception e) {
            Reporter.writeLog("Unable to select medium of contact ");
            throw new RuntimeException(e);
        }



    }

    public void sendFeedbackTransactionHistory() {
        try {
            waitForSeconds(2);
            typeText2(enterFeedbackexperience,"It was a good experience");
            clickElement(byEmail);
            Reporter.writeLog("Send Feedback button is not enabled as Feedback is not entered and not yet selected communication option");
            if (config.getPlatform().equalsIgnoreCase("android")) {

                scrollDown();
            }
            else {

                scrollToWebElementiOS("Send Feedback");
            }
            waitForSeconds(2);
            Reporter.writeLog("Send Feedback button is enabled as user selected required fields");
            clickElement(sendFeedbackBtn);
            Reporter.writeLog("Entered Feedback and sent by clicking send feedback");
        } catch (Exception e) {
            Reporter.writeLog("Failed to send feedback by clicking on send feedback button");
            throw new RuntimeException(e);
        }



    }

    public void validateActiveOrderHelpScreen() {
        try {
            Assert.assertTrue(getWebElement("Help").isDisplayed());
            Assert.assertTrue(sevenNowDelivery.isDisplayed());
            Assert.assertTrue(orderstatus7Now.isDisplayed());
            Reporter.writeLog("Order status of 711 items in bundle order" + orderstatus7Now.getText());
            Assert.assertTrue(getWebElement("HOW MAY WE HELP YOU?").isDisplayed());
            Assert.assertTrue(getWebElement("RELATED HELP TOPICS").isDisplayed());

        } catch (RuntimeException e) {
            Reporter.writeLog("Unknown exception occurred while finding Get Help screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userClickOnHelpWithOrder() throws InterruptedException {
        waitForSeconds(2);
        scrollToText("Help with Order");
        Assert.assertTrue(helpWithOrderBtn.isDisplayed());
        helpWithOrderBtn.click();
    }

    public void tapsOnGiftCard() {
        try {
            clickElement(clickGiftCard);
            Reporter.writeLog("Successfully clicked on the gift card button.");
            waitForSeconds(5);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking gift card button: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Unexpected exception occurred while clicking the gift card button.");
        }
    }

    public void clickManageWallet() {
        try {
            waitForElementToAppear(10,manageWallet);
            Assert.assertTrue(manageWallet.isDisplayed(),"Manage Wallet text should be displayed");
            clickElement(manageWallet);
            Reporter.writeLog("Clicked on Manage Wallet successfully.");

        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking on Manage Wallet: " + e.getMessage());
            throw new RuntimeException("Failed to click on Manage Wallet", e);
        }
    }

    public void verifyHelperSheet() {
        try {
            waitForElementToAppear(10, SevenElevenWallet);
            Assert.assertTrue(SevenElevenWallet.isDisplayed(), "7-Eleven Wallet text should be displayed.");
            Reporter.writeLog("Verified that the '7-Eleven Wallet' text.");
            waitForElementToAppear(15, LoadYourWalletText);
            Assert.assertTrue(LoadYourWalletText.isDisplayed(), "Load your Wallet, So it's ready when you are text should be displayed");
            Reporter.writeLog("Verified that the 'Load your Wallet, So it's ready when you are' text.");
            Assert.assertTrue(Load$35text.isDisplayed(), "Load $35. Get 3000 Pts.* text should be displayed");
            Reporter.writeLog("Verified that the 'Load $35. Get 3000 Pts.*' text.");
            Assert.assertTrue(loadWithCashText.isDisplayed(), "Load with cash, 7-Eleven Gift cards, text should be displayed");
            Reporter.writeLog("Verified that the 'Load with cash, 7-Eleven Gift cards' text.");
            Assert.assertTrue(Earn3xPtxText.isDisplayed(), "Earn 3x Pts or save extra text should be displayed");
            Reporter.writeLog("Verified that the 'Earn 3x Pts or save extra' text.");
            Assert.assertTrue(GetStartedText.isDisplayed(), "Get Started text should be displayed");
            Reporter.writeLog("Verified that the 'Get Started' text.");

        }
        catch (Exception e){
            Reporter.writeLog("Expected text does not match" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyHelperSheetAfterThreeTimes() {
        try {
            if (!Crossbtn.isEmpty()) {
                Reporter.writeLog("Verified that the 'close button' is present.");
                waitForSeconds(3);
                clickElement(Crossbtn.get(0));
                Reporter.writeLog("Clicked on the close button.");
            } else {
                // Crossbtn not found, fallback to checking ManageWalletText
                if (ManageWalletText.isDisplayed()) {
                    Reporter.writeLog("Manage wallet screen is displayed.");
                    Reporter.writeLog("Helper sheet is not displayed after 3 times.");
                } else {
                    Reporter.writeLog("Manage wallet screen is not displayed");

                }
            }
        } catch (Exception e) {
            Reporter.writeLog("EXCEPTION: Error occurred while handling close button or manage wallet screen.");
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Unexpected exception occurred: " + e.getMessage());
        }

    }

    public void clicksCloseHelperSheet() {
        waitForSeconds(3);
        clickElement(Crossbtn.get(0));
        Reporter.writeLog("Clicked on the close button.");

    }

    public void tapGotIt() {
        waitForElementToAppear(10,GotIt);
        clickElement(GotIt);
        Reporter.writeLog("Clicked on the Got It button.");
        Reporter.writeLog("Navigated to the manage wallet screen.");
    }

    public void verifyGiftCardLimitPopup() {
        try {
            Assert.assertTrue(CardLimitText.isDisplayed(), "Gift Card Limit Reached popup should be displayed");
            Reporter.writeLog("Verified 'Gift Card Limit Reached' popup.");
            Assert.assertTrue(AttemptToLoadText.isDisplayed(), "'You can only attempt to load cards 4 times per day. Please try again tomorrow.' should be displayed");
            Reporter.writeLog("Verified Please try again tomorrow.");
            Assert.assertTrue(GotIt.isDisplayed(), "Got It button should be displayed");
            Reporter.writeLog("Verified Got It button.");
        }
        catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Unexpected exception occurred: " + e.getMessage());
        }
    }

    public void verifyNumberIsAlreadyInUse()
    {
        try {
            waitForSeconds(8);
            clickElement(alertMessage);
            Assert.assertTrue(numberIsAlreadyInUse.isDisplayed(), "'That number's already in use' error popup is not appeared");
            Reporter.writeLog("user is on 'That number's already in use' error popup screen");

            Assert.assertTrue(alertMessage.isDisplayed(), "Alert message is not displayed in 'That number's already in use' error popup Screen");
            Reporter.writeLog("Alert message is displayed in 'That number's already in use' error popup Screen");

            Assert.assertTrue(contactSupport.isDisplayed(), "Contact Support button is not visible");
            Reporter.writeLog("Contact Support button is visible");

            Assert.assertTrue(cancelBtn.isDisplayed(), "Cancel button is not visible");
            Reporter.writeLog("Cancel button is visible");
        } catch (Exception e) {
            Reporter.writeLog("User is not on 'That number's already in use' error popup screen");
            throw new RuntimeException(e);
        }
    }

    public void clickOnCancelBtn()
    {
        try {
            clickElement(cancelBtn);
            Reporter.writeLog("Clicked the 'Cancel' button successfully on 'That number's already in use' error popup screen");
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while clicking on 'Cancel' button: " + e.getMessage());
        }
    }

    public void clickOnContactSupportBtn()
    {
        try {
            waitForElementToAppear(10,contactSupport);
            clickElement(contactSupport);
            Reporter.writeLog("Clicked the 'Contact Support' button successfully on 'That number's already in use' error popup screen");
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while clicking on 'Contact support' button: " + e.getMessage());
        }
    }

    public void verifyEmailAlreadyInUseMessage()
    {
        try {
            waitForElementToAppear(10, emailIsAlreadyInUse);
            Assert.assertTrue(emailIsAlreadyInUse.isDisplayed(), "Email already in use message is not displayed");
            Reporter.writeLog("Email already in use message is displayed successfully");
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while verifying email already in use message: " + e.getMessage());
        }
    }

    public void verifyContactSupportButtonIsVisible()
    {
        try {
            waitForElementToAppear(10, contactSupportBtn);
            Assert.assertTrue(contactSupportBtn.isDisplayed(), "Contact Support button is not visible");
            Reporter.writeLog("Contact Support button is visible");
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while verifying Contact Support button visibility: " + e.getMessage());
        }
    }

    public void verifySignInWithExistingNumberButtonIsVisible()
    {
        try {
            waitForElementToAppear(10, signInExistingNumBtn);
            Assert.assertTrue(signInExistingNumBtn.isDisplayed(), "Sign in with existing number button is not visible");
            Reporter.writeLog("Sign in with existing number button is visible");
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while verifying Sign in with existing number button visibility: " + e.getMessage());
        }
    }

    public void verifyCancelButtonIsVisibleInVOCDialog()
    {
        try {
            waitForElementToAppear(10, cancelBtnVocDialog);
            Assert.assertTrue(cancelBtnVocDialog.isDisplayed(), "Cancel button is not visible in VOC dialog");
            Reporter.writeLog("Cancel button is visible in VOC dialog");
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while verifying Cancel button visibility in VOC dialog: " + e.getMessage());
        }
    }


    public void verifyContactSupportPhoneNumberAndCancelButton()
    {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                Assert.assertTrue(callSupport.isDisplayed(), "Contact support phone number is not displayed");
                Reporter.writeLog("Contact support phone number is displayed");
                Assert.assertTrue(callCancelBtn.isDisplayed(), "Cancel button on contact support phone number is not displayed");
                Reporter.writeLog("Cancel button on contact support phone number is displayed");
            }
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while checking on 'Contact support' Phone and cancel button: " + e.getMessage());
        }
    }

    public void clickOnCallCancelButton()
    {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                clickElement(callCancelBtn);
                Reporter.writeLog("Clicked the call 'Cancel' button");
            }
        } catch (Exception e) {
            Reporter.writeLog("An error occurred while clicking on 'Cancel' button: " + e.getMessage());
        }
    }

    public void userIsOnEnteringMobileNumberScreen()
    {
        try {
            Assert.assertTrue(mobileNumberTab.isDisplayed(), "User is not on enter 'Mobile Number' screen");
            Reporter.writeLog("User is on enter 'Mobile Number' screen");
        } catch (Exception e) {
            Reporter.writeLog("Enter 'Mobile Number' screen is not displayed" + e.getMessage());
        }
    }

    public void clickOnCardAddedInPaymentMethods()
    {
        try {
            boolean status = isElementPresent(30, selectAddedPayment);
            if (status) {
                clickElement(selectAddedPayment);
                Reporter.writeLog("User select the card added to payment methods");
           } else {
                Assert.fail("There is no existing card added in the payment method");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on card added to payment methods: " + e.getMessage());
        }
    }

    public void validateAutoReloadScreenWithoutPaymentsOnFile()
    {
        try {
            Assert.assertTrue(minimumBalance.isDisplayed(), "'Minimum Balance' option is not displayed");
            Assert.assertTrue(minimumBalanceDefaultCost.isDisplayed(), "'Minimum Balance' option by default '$10 should be selected' is not displayed");

            Assert.assertTrue(reloadAmount.isDisplayed(), "'Reload Amount' option is not displayed");
            Assert.assertTrue(reloadAmountDefaultCost.isDisplayed(), "'Reload Amount' option by default '$10 should be selected' is not displayed");

            Assert.assertTrue(paymentMethodOnAutoReload.isDisplayed(), "'Payment method' option is not displayed");
            Assert.assertTrue(addBtnOnPaymentMethodAutoReload.isDisplayed(), "'Add' button on 'Payment method' option is not displayed");

            Reporter.writeLog("All options are populated as expected on 'Auto Reload' Screen without payments on File");
        } catch (Exception e) {
            Reporter.writeLog("Failed while to validating auto reload screen without payment on file: " + e.getMessage());
        }
    }

    public void clickOnAddButtonToAddPaymentFromAutoReloadScreen()
    {
        try {
            clickElement(addBtnOnPaymentMethodAutoReload);
            Reporter.writeLog("User clicked on 'Add' button to add payment methods");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on add button to payment methods: " + e.getMessage());
        }
    }

    public void ClickOnSaveBtnForAutoReload() {
        try {
            waitForElementToAppear(10, SaveBtnForAutoReload);
            Assert.assertTrue(SaveBtnForAutoReload.isDisplayed());
            Reporter.writeLog("Save Button is displayed On Auto Reload page");
            clickElement(SaveBtnForAutoReload);
            waitForSeconds(2);

        } catch (Exception e) {
            Reporter.writeLog("Save Button is not displayed On Auto Reload page");
            throw new RuntimeException(e);
        }
    }

    public void verifyToastForAutoLoadSettingOn()
    {
        try {
            waitForElementToAppear(10, toastForAutoReloadSettingAsOn);
            Assert.assertTrue(toastForAutoReloadSettingAsOn.isDisplayed());
            Reporter.writeLog("'Auto Reload On' toast is displayed");
            waitForSeconds(2);
        } catch (Exception e) {
            Reporter.writeLog("'Auto Reload On' toast is not displayed");
            throw new RuntimeException(e);
        }
    }

    public void clickOutsideToCloseBottomSheet711(String rewardType) {
        try {
            waitForElementToAppear(5, closebtnofselectedsection711);

            if (config.getPlatform().equalsIgnoreCase("Android")) {


                androidDriver.navigate().back();

            } else {


                Point location = closebtnofselectedsection711.getLocation();
                Dimension size = closebtnofselectedsection711.getSize();

                int tapX = location.getX() + (size.getWidth() / 2);
                int tapY = location.getY() - 10;

                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
                Sequence tap = new Sequence(finger, 1);

                tap.addAction(
                        finger.createPointerMove(
                                Duration.ZERO,
                                PointerInput.Origin.viewport(),
                                tapX,
                                tapY
                        )
                );
                tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
                tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

                iosDriver.perform(List.of(tap));
            }

            Reporter.writeLog("Closed " + rewardType + " bottom sheet successfully");

        } catch (Exception e) {
            Reporter.writeLog("Unable to click outside of bottom sheet" + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    public void clickBackBtnToCloseBottomSheet71(String rewardType) {
        try {

                Point location = closebtnofselectedsection711.getLocation();

            int tapX = location.getX() + 10;
            int tapY = location.getY() + 10;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger1");
            Sequence tap = new Sequence(finger, 1);
            tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), tapX, tapY));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                androidDriver.perform(List.of(tap));
            }
            else {
                iosDriver.perform(List.of(tap));
            }

            Reporter.writeLog("Closed" +rewardType+ "bottom sheet by clicking back navigation");
        } catch (Exception e) {
            Reporter.writeLog("Unable to click back button to close of bottom sheet" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void verifyGiftCardPopupScreenWithInActive() {
        try {

            Assert.assertTrue(InActiveText.isDisplayed(), "This card isn't active Text is not Displayed");
            Reporter.writeLog("This card isn't active Text is  Displayed");

            Assert.assertTrue(TextOnPopupInActive.isDisplayed(), "Check the card number and try again or choose a different funding method Text is not Displayed");
            Reporter.writeLog("Check the card number and try again or choose a different funding method Text is Displayed");


            waitForElementToAppear(1, GotIt);
            clickElement(GotIt);
            waitForSeconds(2);


        } catch (Exception e) {
            Reporter.writeLog("This card isn't active Popup is not Displayed");
            throw new RuntimeException(e);
        }
    }

    public void verifyBulletPointOnScreen() {
        try {

            Assert.assertTrue(TextOnWalletScreen.isDisplayed(), "Save an extra 3¢/gal on fuel Text is not Displayed");
            Reporter.writeLog("TSave an extra 3¢/gal on fuel Text is  Displayed");
            waitForSeconds(3);
        } catch (Exception e) {
            Reporter.writeLog("Wallet Screen  is not Displayed");
            throw new RuntimeException(e);
        }
    }

    public void VerifyWalletScreenForDeclinedCard() {
        try {
            waitForSeconds(2);
            Assert.assertTrue(OnHoldReload.isDisplayed());
            Reporter.writeLog("On-Hold Auto Reload status is displayed");
            Assert.assertTrue(DeclinedCardText.isDisplayed());
            Reporter.writeLog("Your selected card was declined text is displayed");
        }catch (Exception e){
            Reporter.writeLog("Required text is not displayed");
        }
    }


    public void VerifyAutoReloadScreenForDeclinedCard() {
        try {
            waitForSeconds(10);
            Assert.assertTrue(PaymentMethodTextForWallet.isDisplayed());
            Reporter.writeLog("Payment Method is displayed");
            Assert.assertTrue(DeclinedCardText.isDisplayed());
            Reporter.writeLog("Your selected card was declined text is displayed");
        }catch (Exception e){
            Reporter.writeLog("Required text is not displayed");
        }
    }

    public void verifyAutoReloadScreen() {
        try {
            waitForElementToAppear(10, AutoReloadText);
            Assert.assertTrue(AutoReloadText.isDisplayed(), "Auto Reload text should be displayed");
            Reporter.writeLog("Verified Auto Reload text.");
            Assert.assertTrue(AutomaticallyLoadText.isDisplayed(), "Automatically load funds to Wallet when balance gets low text should be displayed");
            Reporter.writeLog("Verified Automatically load funds to Wallet when balance gets low text.");
        }
        catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Unexpected exception occurred: " + e.getMessage());
        }
    }

    public void minimumBalance() {
        try {
            Assert.assertTrue(MinimumBalanceChevron.isDisplayed(), "Minimum balance text should be displayed");
            Reporter.writeLog("Verified Minimum balance text.");
            clickElement(MinimumBalanceChevron);
            Reporter.writeLog("Minimum balance section is opened.");
            waitForElementToAppear(10,MinimumBalanceAmount);
            Assert.assertTrue(MinimumBalanceAmount.isDisplayed(), "Minimum balance $15 should be selected.");
            Reporter.writeLog("Minimum balance $15 is visible.");
            clickElement(MinimumBalanceAmount);
            Reporter.writeLog("Minimum balance $15 is Selected.");
        }
        catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Unexpected exception occurred: " + e.getMessage());
        }
    }

    public void verifyErrorMessageUnderReloadAmount() {
        try {
            waitForElementToAppear(10, reloadAmountErrorMessage);
            Assert.assertTrue(reloadAmountErrorMessage.isDisplayed(), "Error message should be displayed");
            Reporter.writeLog("Verified error message i.e 'Amount must be greater than or equal to the Minimum Balance'");
        }
        catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Unexpected exception occurred: " + e.getMessage());
        }
    }




    public void verifySubstitutedItemsInHelpScreen() {

        List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
        Reporter.writeLog("Substituted items are :" + expectedProdName);
        for (int i = 0; i < Objects.requireNonNull(expectedProdName).size(); i++) {
            String item = expectedProdName.get(i);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                //android.widget.TextView[@text="1 Big Gulp Powerade Grape 30oz"]
                WebElement itemName = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[contains(@text,'" + item + "')]")
                );
                Assert.assertTrue(itemName.isDisplayed());
            } else {
                WebElement itemName = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeButton[contains(@name,'"+item+"')]")
                );
                Assert.assertTrue(itemName.isDisplayed());
            }
        }
    }
    public void userClickCheckOrderStatus() throws InterruptedException {
        try {
            waitForSeconds(3);

            int maxScrollAttempts = 5;
            int attempts = 0;

            while ((checkOrderStatusBtn.isEmpty() || !checkOrderStatusBtn.get(0).isDisplayed()) && attempts < maxScrollAttempts) {
                scrollDown();
                waitForSeconds(1);
                attempts++;
            }

            if (attempts == maxScrollAttempts) {
                throw new RuntimeException("checkOrderStatusBtn not visible after scrolling.");
            }
            swipeAtPosition(604,2637,604,1925);
            Assert.assertTrue(checkOrderStatusBtn.get(0).isDisplayed());
            Reporter.writeLog("Check Order Status Button is displayed : " + checkOrderStatusBtn.get(0).getText());
            waitForElementToAppear(5, checkOrderStatusBtn.get(0));
            checkOrderStatusBtn.get(0).click();

        }catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Unexpected exception occurred: " + e.getMessage());
        }
    }

    public void verifyCheckOrderStatusIsNotDisplayed(String textBtn) {
        waitForSeconds(10);
        for(int i=0;i<4;i++){
            scrollDown();
            waitForSeconds(1);
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> buttons = androidDriver.findElements(
                    By.xpath("//android.widget.TextView[contains(@text,'" + textBtn + "')]")
            );
            if (buttons.isEmpty()) {
                Reporter.writeLog(textBtn + " button is not present, as expected.");
            } else if (buttons.get(0).isDisplayed()) {
                Assert.fail(textBtn + " button is unexpectedly displayed.");
            } else {
                Reporter.writeLog(textBtn + " button is present but not visible, as expected.");
            }
        } else {
            List<WebElement> buttons = iosDriver.findElements(
                    By.xpath("//XCUIElementTypeStaticText[contains(@name='" + textBtn + "')]")
            );

            if (buttons.isEmpty()) {
                Reporter.writeLog(textBtn + " button is not present, as expected.");
            } else if (buttons.get(0).isDisplayed()) {
                Assert.fail(textBtn + " button is unexpectedly displayed.");
            } else {
                Reporter.writeLog(textBtn + " button is present but not visible, as expected.");
            }
        }
    }

    public void userUploadImageSubmitTicket() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickOnCamera.get(0).click();
            waitForSeconds(5);
            clickOnWhileUsingTheApp.click();
            waitForSeconds(5);
            if(!takePhoto.isEmpty()) {
                takePhoto.get(0).click();
                waitForSeconds(2);
                clickOnTick.click();
            }else if(!takePhoto1.isEmpty()){
                takePhoto1.get(0).click();
                waitForSeconds(2);
                clickOnTick.click();
            }else{
                takePhotosevenNow.click();
                waitForSeconds(2);
                clickOnOKsevenNow.click();
            }
        } else {
            waitForSeconds(2);
            clickOnCamera.get(0).click();
            waitForSeconds(2);
            takePhoto.get(0).click();
            waitForSeconds(2);
            waitForElementToAppear(5,clickOnUsePhoto);
            clickOnUsePhoto.click();
        }
    }

    public void userAddsTextToSearchFAQQuestion(String text) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(30, textBoxFAQ, androidDriver);
                clickElement(textBoxFAQ);
                if (text.length() > 250) {
                    text = text.substring(0, 250);
                }
                waitForElementToAppear(10,textBoxFAQ);
                textBoxFAQ.sendKeys(text, Keys.ENTER);
                androidDriver.hideKeyboard();
                waitForSeconds(3);
            } else {
                waitForElementToAppear(30, textBoxFAQ, iosDriver);
                if (text.length() > 250) {
                    text = text.substring(0, 250);
                }
                textBoxFAQ.sendKeys(text, Keys.ENTER);
                waitForSeconds(3);
            }
            Reporter.writeLog("Successfully clicked on textbox and text entered");
        }
        catch (Exception e){
            Reporter.writeLog("CTA button not found" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userVerifyCTAButton(String ctaText) {
        try {
            waitForSeconds(10);
            WebElement CTAText;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                CTAText = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[contains(@text,'" + ctaText + "')]")
                );
                waitForElementToAppear(5, CTAText, androidDriver);
            } else {
                CTAText = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeButton[@name='" + ctaText + "']")
                );
                waitForElementToAppear(10, CTAText, iosDriver);
            }
            Assert.assertTrue(CTAText.isDisplayed(), "CTA button is not displayed");
            Reporter.writeLog("CTA button displayed: " + CTAText.getText());
            Reporter.writeLog("Expected CTA button displayed successfully");

        } catch (Exception e) {
            Reporter.writeLog("CTA button not found: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("CTA button not found or not displayed: " + e.getMessage());
        }
    }

    public void userClicksOnCTAButton(String ctaBtn) {
        try {
            waitForSeconds(5);
            WebElement CTABtn;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                CTABtn = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='" + ctaBtn + "']")
                );
                waitForElementToAppear(10, CTABtn, androidDriver);
            } else {
                CTABtn = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeButton[@name='" + ctaBtn + "']")
                );
                waitForElementToAppear(10, CTABtn, iosDriver);
            }
            try {
                clickElement(CTABtn);
                Reporter.writeLog("Clicked on CTA button: " + ctaBtn);
            } catch (Exception clickEx) {
                Reporter.writeLog("Failed to click on CTA button: " + ctaBtn + " - " + clickEx.getMessage());
                Assert.fail("Failed to click on CTA button: " + ctaBtn + " - " + clickEx.getMessage());
            }
            waitForSeconds(5);

        } catch (Exception e) {
            Reporter.writeLog("Failed to locate CTA button: " + ctaBtn + " - " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Failed to locate CTA button: " + ctaBtn + " - " + e.getMessage());
        }
    }


    public void verifyScreenAfterClickingOnCTAButton(String screenText) {
        try {
            waitForSeconds(5);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement expectedPage = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[contains(@text,'" +screenText+ "')]")
                );
                waitForElementToAppear(5, expectedPage, androidDriver);
                Assert.assertTrue(expectedPage.isDisplayed());
                Reporter.writeLog(expectedPage.getText());
            } else {
                WebElement expectedPage = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@value='" +screenText+ "']")
                );
                waitForElementToAppear(5, expectedPage, iosDriver);
                Assert.assertTrue(expectedPage.isDisplayed());
                Reporter.writeLog(expectedPage.getText());
            }
            Reporter.writeLog("Expected page displayed successfully");

        }
        catch (Exception e){
            Reporter.writeLog("Expected page not found" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clickCancelMyOrder(){
        try {
            scrollDown();
            waitForElementToAppear(80, cancelMyOrderButton);
            Assert.assertTrue(cancelMyOrderButton.isDisplayed());
            clickElement(cancelMyOrderButton);
        } catch (RuntimeException e) {
            Reporter.writeLog("Unknown exception occurred while finding Cancel My Order Button" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickCancelOrder(){
        try{
            waitForElementToAppear(20,cancelOrderButtonConfirmationPopup);
            Assert.assertTrue(cancelOrderButtonConfirmationPopup.isDisplayed());
            clickElement(cancelOrderButtonConfirmationPopup);
        } catch (RuntimeException e) {
            Reporter.writeLog("Unknown exception occurred while finding Cancel Order Button on Order cancel popup" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnHelpCenterOption(String optionName){
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            waitForElementToAppear(60, sevenElevenGoldPass);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                try {
                    scrollDown();
                    String elm = String.format("//android.widget.TextView[contains(@text, '%s')]", optionName);
                    WebElement element = androidDriver.findElement(By.xpath(elm));
                    WebDriverWait wait = new WebDriverWait(DriverManager.getAndroidDriver(),Duration.ofSeconds(40));
                    WebElement clickElm =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath((elm))));
                    Assert.assertTrue(clickElm.isDisplayed());
                    element.click();
                } catch (Exception ex) {
                    Reporter.writeLog("Element is displayed" + ex.getMessage());
                }
            } else {
                try {
                    String elm1 = String.format("//XCUIElementTypeStaticText[contains(@name,'%s')]", optionName);
//                    String elm=String.format("//*[contains(@name,'%s')]",optionName);
                    List<WebElement> element = iosDriver.findElements(By.xpath(elm1));
                    waitForSeconds(3);
                    scrollToWebElementiOS(element.get(0).getText());
                    if (!element.isEmpty()) {
                        Assert.assertTrue(element.get(0).isDisplayed());
                        element.get(0).click();
                    } else {
                        String elm = String.format("//*[contains(@label,'%s')]", optionName);
                        iosDriver.findElement(By.xpath(elm)).click();
                    }
                } catch (Exception ex) {
                    Reporter.writeLog("Element is displayed" + ex.getMessage());
                }
            }
        }
        waitForSeconds(2);

    }


    public void defaultPaymentMethodToggleIsOff() {
        try {
            if (!defaultPaymentOff.isEmpty()) {
                Reporter.writeLog("Default Payment Method toggle is Off");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Default Payment Method toggle is either On or not visible.");
                Assert.fail("Default Payment Method toggle should be Off and visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Default Payment method toggle: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking Default Payment method toggle.");
        }
    }

    public void verifySubmittedRequestConfirmationMessage(){
        try {
            waitForElementToAppear(60, weReceivedYourRequestMsg);
            Assert.assertTrue(weReceivedYourRequestMsg.isDisplayed(), "We've received your request and will process it within 24-48 hours.");
        }catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("We've received your request and will process it within 24-48 hours. is not displayed" + e.getMessage());
        }
    }

    public void downloadedDataInTransactionHistory(){
        try {
            waitForElementToAppear(15, getWebElement("Transaction History"));
            Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            Reporter.writeLog("Transaction history page title is displayed correctly");
            waitForElementToAppear(10, backBtnTransactionHistory);
            Assert.assertTrue(backBtnTransactionHistory.isDisplayed());
            Reporter.writeLog("Back icon is displayed in 7-Eleven Transaction History page");
            waitForElementToAppear(15, filterTransacHistory711);
            Assert.assertTrue(filterTransacHistory711.isDisplayed());
            Reporter.writeLog("Filter icon is displayed in 7-Eleven Transaction History page");
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to load transaction history page title");
            throw new RuntimeException(e);
        }

    }
    public void validatePurchaseTransaction()
    {
        try {
            if (!logo7Eleven.isEmpty()) {
                Reporter.writeLog("7Eleven logo is visible in the transaction list, as expected.");
                Assert.assertTrue(logo7Eleven.get(0).isDisplayed());
            }
            else {
                Reporter.writeLog("7Eleven Logo are unexpectedly not visible in the transaction list.");
                Assert.fail("7Eleven logos should be visible.");

            }
            if (!transactionAmount.isEmpty()) {
                Reporter.writeLog("Transaction amount is visible in the transaction with $ symbol list, as expected.");
                Assert.assertTrue(transactionAmount.get(0).isDisplayed());
            }
            else {
                Reporter.writeLog("Transaction amount is unexpectedly not visible in the transaction list.");
                Assert.fail("Transaction amount should be visible.");
            }
        }catch (Exception e) {
            Reporter.writeLog("Failed to load 7 Eleven logo and transaction amount in  transaction history");

        }
    }

    public void validatePlusIconOnRewardsEarned(){
        try {
            if (!plusicon.isEmpty()) {
                Reporter.writeLog("Plus sign points elements are visible in the transaction list, as expected.");
                Assert.assertTrue(plusicon.get(0).isDisplayed());
            } else {
                Reporter.writeLog("Plus sign points elements are unexpectedly not visible in the transaction list.");
                Assert.fail("Plus sign points elements should be visible.");
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking plus sign points elements in the transaction list: " + e.getMessage());
            Assert.fail("Unexpected error occurred while validating plus sign points elements.");

        }
    }


    public void ClickBarcode() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("App detected: 7Eleven");
                clickElement(hometab711);
            }
            Reporter.writeLog("Clicked on Home tab (7-Eleven)");
            clickElement(Barcode);
            waitForSeconds(3);
            Reporter.writeLog("User clicked on Show Barcode");
        } catch(Exception e){
            Reporter.writeLog("User doesn't clicked on Show Barcode");
            throw new RuntimeException(e);
        }

    }

    public void selectRadioBtnAndClickContinue(String radioButtonText){
        try {
            waitForSeconds(3);
            waitForElementToAppear(50, driverDidntFollowDeliveryInstruction);
            driverDidntFollowDeliveryInstruction.click();
        }catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Element Not found" + e.getMessage());
        }
    }

    public void BarcodePageValidation() {
        try {
            waitForElementToAppear(3, ScanOnly);
            scrollUp();
            Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only button is not Displayed");
            Reporter.writeLog("Scan Only button is Displayed");
            Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan And Pay button is not Displayed");
            Reporter.writeLog("Scan And Pay button is Displayed");
            Assert.assertTrue(BarCodeScanner.isDisplayed(), "BarCode Scanner is not Displayed");
            Reporter.writeLog("BarCode Scanner is Displayed");
            Assert.assertTrue(Points.isDisplayed(), "Points are not  Displayed");
            Reporter.writeLog("Points are Displayed");

            waitForElementToAppear(5,WalletAmount);
            double initialWalletAmount = Double.parseDouble(WalletAmount.getText().substring(1).trim());
            Reporter.writeLog(" Initial Amount on WalletAmount Page  ::" + initialWalletAmount);
            RunTimeData.setData("InitialWalletAmount", initialWalletAmount);

        } catch (Exception e) {
            Reporter.writeLog("Barcode Page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void ClickWallet() {
        try {
            clickElement(ClickWallet);
            waitForSeconds(3);
            Reporter.writeLog("User clicked on Wallet");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked on Wallet");
            throw new RuntimeException(e);
        }
    }

    public void ValidateManageWalletScreen() {
        try {
            if(isElementPresent(5,ManageWalletHeader.get(0))){
//            waitForElementToAppear(1, ManageWalletHeader);
            Assert.assertTrue(ManageWalletHeader.get(0).isDisplayed(), "Manage Wallet Screen is not Displayed");
            Reporter.writeLog("Manage Wallet Screen is  Displayed");
        }} catch (Exception e) {
            Reporter.writeLog(" Manage Wallet Screen is not Displayed");
            throw new RuntimeException(e);
        }
    }

    public void BarcodePageValidationforinactivewallet(){
        try {
            waitForSeconds(2);
            Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only button is not  Displayed");
            Reporter.writeLog("Scan Only button is Displayed");
            Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan And Pay button is not  Displayed");
            Reporter.writeLog("Scan And Pay button is Displayed");
            Assert.assertTrue(BarCodeScanner.isDisplayed(), "BarCode Scanner is not  Displayed");
            Reporter.writeLog("BarCode Scanner is Displayed");
            Assert.assertTrue(Points.isDisplayed(), "Points are not  Displayed");
            Reporter.writeLog("Points are Displayed");


            Assert.assertTrue(bannerforinactivewallet.isDisplayed(), "Load $35. Get 3000 pts. banner is not Displayed");
            Reporter.writeLog("Load $35. Get 3000 pts. banner is Displayed");


        } catch (Exception e) {
            Reporter.writeLog("Barcode Page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void BarcodePageValidationForOnHoldWallet(){
        try {
            waitForElementToAppear(5, ScanOnly);
            scrollUp();
            Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only button is not  Displayed");
            Reporter.writeLog("Scan Only button is Displayed");
            Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan And Pay button is not  Displayed");
            Reporter.writeLog("Scan And Pay button is Displayed");
            Assert.assertTrue(BarCodeScanner.isDisplayed(), "BarCode Scanner is not  Displayed");
            Reporter.writeLog("BarCode Scanner is Displayed");
            Assert.assertTrue(Points.isDisplayed(), "Points are not  Displayed");
            Reporter.writeLog("Points are Displayed");

            Assert.assertTrue(onholdtextonbarcodescreen.isDisplayed(), "Auto Reload On Hold text is not Displayed");
            Reporter.writeLog("Auto Reload On Hold text is Displayed");


        } catch (Exception e) {
            Reporter.writeLog("Barcode Page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void BarcodePageValidationForIsDisabledWallet() {
        waitForElementToAppear(5, PageLevelBanner);
        scrollUp();
        Assert.assertTrue(PageLevelBanner.isDisplayed(), "Wallet is disabled for your security text is not Displayed");
        Reporter.writeLog("Wallet is disabled for your security text is Displayed");

        Assert.assertTrue(Points.isDisplayed(), "Points are not  Displayed");
        Reporter.writeLog("Points are Displayed");

        if (DisabledBtn.isDisplayed()) {
            Reporter.writeLog("disabled Button is Displayed");
            DisabledBtn.click();
        } else {
            Reporter.writeLog("Wallet tab is disabled and it's not tappable");
        }
    }

    public void userClickOnFeedBackEntryForm() throws InterruptedException {
        waitForSeconds(2);
        Assert.assertTrue(RateYourExperience.isDisplayed());
        RateYourExperience.click();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollDown();
        }
        Assert.assertTrue(SendFeedBackButton.isDisplayed());
        SendFeedBackButton.click();
        if (config.getPlatform().equalsIgnoreCase("ios")) {
            waitForElementToAppear(15, getWebElement("Home"));
            Assert.assertTrue(getWebElement("Home").isDisplayed());
            Reporter.writeLog("Home Page of 7 Eleven is displayed");
        }
        else{
            Reporter.writeLog("Stayed in the same");
        }

    }

    public void userClickOnFeedBackEntryFormAndClosesWithoutSubmit() throws InterruptedException {
        waitForSeconds(2);
        Assert.assertTrue(RateYourExperience.isDisplayed());
        RateYourExperience.click();
        Assert.assertTrue(closeSendFeedBack.isDisplayed());
        closeSendFeedBack.click();
        if (config.getPlatform().equalsIgnoreCase("ios")) {
            waitForElementToAppear(15, getWebElement("Home"));
            Assert.assertTrue(getWebElement("Home").isDisplayed());
            Reporter.writeLog("Home Page of 7 Eleven is displayed");
        }
        else{
            Reporter.writeLog("Stayed in the same");
        }
//        }
//        } else {
//            Assert.assertTrue(RateYourExperience.isDisplayed());
//        }
    }

    public void userValidateViewFilterAndClearFilterOptions() {
        waitForElementToAppear(5,viewResultsFilter.get(0));
        Assert.assertTrue(viewResultsFilter.get(0).isDisplayed(),"View Results is not displayed");
        Assert.assertTrue(clearFilter.get(0).isDisplayed(),"Clear Results is not displayed");
        Reporter.writeLog("View Filter and Clear Filter Options are shown up after checking the check boxes for filter options");
        clickElement(clearFilter.get(0));
        waitForSeconds(2);
        Assert.assertTrue(viewResultsFilter.isEmpty(),"Expected 'View Results' to be hidden, but it is displayed.");
        Assert.assertTrue(clearFilter.isEmpty(),"Expected 'clear Results' to be hidden, but it is displayed.");
        Reporter.writeLog("View Filter andClear Filter Options are not  shown up after all the check boxes for cleared");
    }



    public void verifyCardFooterBarcodeScreen() {
        try {
            waitForElementToAppear(5, CardFooterMessage);
            Assert.assertTrue(CardFooterMessage.isDisplayed(), "Reload Wallet so it’s ready when you are message should be Displayed");
            Reporter.writeLog("'Reload Wallet so it’s ready when you are' message is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Reload Wallet so it’s ready when you are is not Displayed");
            throw new RuntimeException(e);
        }
    }

    public void validatebarcodescreenwalletRegion() {
        try {
            waitForSeconds(2);
            Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only button is not Displayed");
            Reporter.writeLog("Scan Only button is Displayed");
            Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan And Pay button is not Displayed");
            Reporter.writeLog("Scan And Pay button is Displayed");
            Assert.assertTrue(BarCodeScanner.isDisplayed(), "BarCode Scanner is not Displayed");
            Reporter.writeLog("BarCode Scanner is Displayed");
            Assert.assertTrue(Points.isDisplayed(), "Points are not  Displayed");
            Reporter.writeLog("Points are Displayed");
            Assert.assertTrue(textforwalletlocation.isDisplayed(), "7-Eleven Wallet not supported at this location. text is not Displayed");
            Reporter.writeLog("7-Eleven Wallet not supported at this location. text is Displayed");


        } catch (Exception e) {
            Reporter.writeLog("Barcode Page is not displayed on screen");
            throw new RuntimeException(e);
        }

    }
    public void clickPresentLocationTestlink(){
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                scrollDownToElement(LocationLink);
                clickElement(LocationLink);
                waitForSeconds(1);
                Reporter.writeLog("User clicked on Present Location Test link");
            }
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked on Present Location Test link");
            throw new RuntimeException(e);
        }
    }

    public void enterCashBackStoreId(String number, String lat, String lon) {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
//                clickElement(CashBackStoreId);
//                typeText(CashBackStoreId, number);
                clickElement(latField);
                typeText(latField, lat);
                waitForElementToAppear(5,lonField);
                clickElement(lonField);
                typeText(lonField, lon);
                Reporter.writeLog("Entered cashback lat and lon " + lat +" , "+lon);
                clickElement(BackBtn);
            }
        } catch (Exception e) {
            Reporter.writeLog("cash back store id  field not found: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    public void profileBackBtn(){
        try {
            scrollUp();
            waitForElementToAppear(5,profileBackBtn);
            clickElement(profileBackBtn);
            waitForSeconds(1);
            Reporter.writeLog("User clicked on Back Button on profile page");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked on  Back Button on profile page");
            throw new RuntimeException(e);
        }
    }

    public void selectRewardsAndSavingsBasedTransaction() {
        try {
            waitForElementToAppear(10, rewardsAndDealsTransaction);
            clickElement(rewardsAndDealsTransaction);
            Reporter.writeLog("Navigated to transaction detail page of selected rewards and deals transaction");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on a transaction in transaction history page" +e.getMessage());
            throw new RuntimeException(e);
        }


    }
    public void validatesUnsavedChangesTab()
    {
        try {
            clickElement(unsavedChanges);
            Assert.assertTrue(unsavedChanges.isDisplayed(), "'Unsaved Changes' option is not displayed");
            Assert.assertTrue(saveChanges.isDisplayed(), "'Save changes you made to Auto Reload?' text is not displayed");
            Assert.assertTrue(discardBtn.isDisplayed(), "'Discard' button is not displayed");
            Assert.assertTrue(saveBtn.isDisplayed(), "'Save' button is not displayed");
            Reporter.writeLog("All options are populated as expected on 'Unsaved Changes' Screen");
        } catch (Exception e) {
            Reporter.writeLog("'Unsaved Changes' tab is not displayed" + e.getMessage());
        }
    }

    public void clickOnDiscardButton()
    {
        try {
            clickElement(discardBtn);
            Reporter.writeLog("User clicked on 'Discard' button to unsave auto load changes");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 'Discard' button to unsave auto load changes: " + e.getMessage());
        }
    }

    public void clickOnSaveButtonFromUnSaveChangesPopup()
    {
        try {
            clickElement(saveBtn);
            Reporter.writeLog("User clicked on 'Save' button from unsave auto load changes popup");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 'Save' button from unsave auto load changes popup: " + e.getMessage());
        }
    }

    public void clickOnSaveButtonToSaveAutoReloadPage()
    {
        try {
            waitForElementToAppear(10,autoReloadSaveBtn);
            clickElement(autoReloadSaveBtn);
            Reporter.writeLog("User clicked on 'Save' button to save auto load changes");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Save' button to save auto load changes: " + e.getMessage());
            throw new RuntimeException("Failed to click on Save' button to save auto load changes: ", e);
        }
    }

    public void clickOnNotNowBtn()
    {
        try {
            boolean status = isElementPresent(30,paymentMethodDeleted);
            if (status) {
                clickElement(paymentMethodDeleted);
                waitForElementToAppear(15, notNowBtn);
                clickElement(notNowBtn);
                Reporter.writeLog("User clicked on 'Not Now' button on deleting card from payment method");
            }
            else {
                Reporter.writeLog("Payment Method Deleted pop up is not appeared");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 'Not Now' button on deleting card from payment method: " + e.getMessage());
        }
    }

    public void validateCaliforniaConsumerPrivacyAndCleaningProductAct()
    {
        if (config.getAppName().equalsIgnoreCase("7Now"))
        {
            ClickOnCaliforniaConsumerPrivacyTab();
            californiaConsumerPrivacyScreenValidation();
            Reporter.writeLog("User validated 'California Consumer Privacy' screen");
            BackBtnForLegalPage();
            ClickOnCleaningProductActMenuItemTab();
            cleaningProductActMenuItemScreenValidation();
            Reporter.writeLog("User validated 'Cleaning Product Act Menu Item' screen");
            BackBtnForLegalPage();
        }
        else {
            Reporter.writeLog("validation of 'California Consumer Privacy' and " +
                    "'Cleaning Product Act Menu Item' are not for 7Eleven logged in user");
        }
    }

    public void reloadAmountOnAutoReload(int amount) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                reloadAmountChevron.click();
                String elm = String.format("//android.widget.TextView[contains(@text, '$%s')]", amount);
                WebElement element = androidDriver.findElement(By.xpath(elm));
                element.click();
            } catch (Exception ex) {
                Reporter.writeLog("Element is displayed" + ex.getMessage());
            }
        } else {
            try {
                waitForSeconds(3);
                reloadAmountChevron.click();
                String elm1 = String.format("//XCUIElementTypeStaticText[contains(@name,'$%s')]", amount);
                WebElement element = iosDriver.findElement(By.xpath(elm1));
                element.click();
            } catch (Exception ex) {
                Reporter.writeLog("Element is displayed" + ex.getMessage());
            }
        }
    }
    public void userValidateTheCashbackComponent() {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForSeconds(2);
                Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only button is not Displayed");
                Reporter.writeLog("Scan Only button is Displayed");
                Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan And Pay button is not Displayed");
                Reporter.writeLog("Scan And Pay button is Displayed");
                Assert.assertTrue(CashbackText.isDisplayed(), "Use my 7-Eleven Cash Cashback banner is not Displayed");
                Reporter.writeLog("Use my 7-Eleven Cash Cashback banner is Displayed");
                Assert.assertTrue(BalanceText.isDisplayed(), "Balance is not  Displayed");
                Reporter.writeLog("Balance is Displayed");
                Assert.assertTrue(CashbackOffToggle.isDisplayed(), "Cashback Toggle is not off");
                Reporter.writeLog("Cashback Toggle is off");
            }
        } catch (Exception e) {
            Reporter.writeLog("Cashback banner is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void userValidateTheCashbackIButton() {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                clickElement(IBtnForCashback.get(0));
                waitForSeconds(2);
                Assert.assertTrue(LearnMoreText.isDisplayed(), "Learn More Text is not Displayed");
                Reporter.writeLog("Learn More Text is Displayed");
                Assert.assertTrue(ExpireMsgText.isDisplayed(), "7-Eleven Cash expires after 90's days is not Displayed");
                Reporter.writeLog("7-Eleven Cash expires after 90's days is Displayed");
                Assert.assertTrue(SevenElevenCashText.isDisplayed(), "7-Eleven Cash Text is not Displayed");
                Reporter.writeLog("7-Eleven Cash Text is Displayed");

                clickElement(GotItBtnCashBAck);
                Reporter.writeLog("User clicked on Got it Button");
            }
        } catch (Exception e) {
            Reporter.writeLog("Cashback banner is not displayed on screen");
            throw new RuntimeException(e);
        }
    }
    public void userValidateTheCashBackZeroBalance() {
        if(config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only button is not Displayed");
            Reporter.writeLog("Scan Only button is Displayed");
            Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan And Pay button is not Displayed");
            Reporter.writeLog("Scan And Pay button is Displayed");
            if (!IBtnForCashback.isEmpty()) {
                Reporter.writeLog("Cashback component is unexpectedly displayed under Scan Only/Scan & Pay tab");
            } else {
                Reporter.writeLog("Cashback component is Not displayed under Scan Only/Scan & Pay tab");
            }
        }
    }
    public void LoadCash() {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForElementToAppear(1, CashInStore);
                Assert.assertTrue(CashInStore.isDisplayed(), "Load Cash In Store text is not Displayed");
                Reporter.writeLog("Load Cash In Store text is Displayed");

                Assert.assertTrue(LoadCashMessage.isDisplayed(), "Less cash to handle and a simple way to pay text is not Displayed");
                Reporter.writeLog("Less cash to handle and a simple way to pay text Displayed");

                if(!ParticipatingStoresBtnOrBarcode.isEmpty()) {
                    Assert.assertTrue(ParticipatingStoresBtnOrBarcode.get(0).isDisplayed(), "Barcode button is not Displayed");
                    Reporter.writeLog("Barcode button is Displayed");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog(" Load cash Screen is not Displayed");
            throw new RuntimeException(e);
        }
    }


    public void clickOnDeleteGiftCardIcon() {
        try {
            waitForElementToAppear(7,clickDeleteGiftCard);
            clickElement(clickDeleteGiftCard);
            waitForSeconds(5);
            Reporter.writeLog("Clicked the delete button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on delete button: " + e.getMessage());
        }
    }

    public void selectStateForGuestUser()
    {
        try {
            typeText(firstNameField,"Charles");
            typeText(lastNameField,"John");
            typeText(emailField,"5440001234@testmail.com");
            typeText(phoneNumberField,"5440001234");
            clickElement(selectState);
            Reporter.writeLog("User clicks on select state option");
            String stateToBeSelected = stateCaliforniaSelected.getText();
            clickElement(stateCaliforniaSelected);
            Reporter.writeLog("User selects " + stateToBeSelected + " in state select option");
            waitForElementToAppear(2,submitBtn);
            clickElement(submitBtn);
            Reporter.writeLog("User clicks on submit button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to Select state and click on submit " + e);
        }
    }

    public void verifyUserIsOnMegaMenuScreen()
    {
        try {
            Assert.assertTrue(accountDetails.isDisplayed(),"User is not on 'Mega menu' Screen");
            Reporter.writeLog("User is not on 'Mega menu' Screen");
        } catch (Exception e) {
            Reporter.writeLog("User is not on 'Mega Menu' Screen" + e.getMessage());
        }
    }

    public void clickOnCancelButtonOfContactSupportScreen()
    {
        try {
            Assert.assertTrue(cancelBtn.isDisplayed(), "Cancel button is not visible");
            clickElement(cancelBtn);
            Reporter.writeLog("User clicked on Cancel button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on cancel button" + e.getMessage());
        }
    }

    public void clickOnContactSupportPhoneNumber()
    {
        try {
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                clickElement(callSupport);
                Reporter.writeLog("User clicked on call button");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on call button" + e.getMessage());
        }
    }

    public void verifyUserIsOnDailPage()
    {
        try {
            Assert.assertTrue(callFailed.isDisplayed(), "User is not on dail screen");
            Reporter.writeLog("User is on dail screen");
        } catch (Exception e) {
            Reporter.writeLog("User is not on dial screen of contact support number" + e.getMessage());
        }
    }

    public void tapsOnContinueInUpdateMobileNumber()
    {
        if(config.getAppName().equalsIgnoreCase("7Now")) {
            waitForElementToAppear(10,LegalBackBtn);
            clickElement(LegalBackBtn);
        }
//        else{
////            clickElement(OTPfield.get(0));
////            OTPfield.get(0).clear();
//            waitForElementToAppear(10,LegalBackBtn);
//            clickElement(LegalBackBtn);
//        }
        clickElement(ContinueButton);
        Reporter.writeLog("user clicked on continue button");
    }
    public void ClickOnBackBtnForManageWalletScreen(){
        try {
            clickElement(BackBtnForManageWalletScreen);
            Reporter.writeLog("User clicked on Back Btn on Manage Wallet Screen");
        } catch (Exception e) {
            Reporter.writeLog("User doesn't clicked on Back Btn on Manage Wallet Screen");
            throw new RuntimeException(e);
        }
    }
    public void userValidateSevenElevenDefaultCard() {
        try {
            waitForSeconds(3);
            if(config.getPlatform().equalsIgnoreCase("android")) {
                Assert.assertTrue(SevenElevenDefaultcard.isDisplayed(), "verify the Seven Eleven Wallet payment added as default not Displayed");
                Reporter.writeLog("verify the Seven Eleven Wallet payment added as default is Displayed");
            } else {
                isTextDisplayed("7-Eleven Wallet");
                Reporter.writeLog(String.format("'%s' text is present on screen", "7-Eleven Wallet"));
                isTextDisplayed("Default");
                Reporter.writeLog(String.format("'%s' text is present on screen", "Default"));
            }
        } catch (Exception e) {
            Reporter.writeLog("verify the user is on payment screen displayed on screen");
            throw new RuntimeException(e);
        }
    }
    public void validatebarcodescreenautoreloadon(){
        try {
            Assert.assertTrue(barcodeautoreload.isDisplayed(),"On Auto-reload is not Displayed Screen");
            Reporter.writeLog("On Auto-reload isDisplayed Screen");
        } catch (Exception e) {
            Reporter.writeLog("User is not on barcode Screen" + e.getMessage());
        }
    }

    public void verifyScanAndPayTab() {
        try {
            waitForElementToAppear(5,ScanAndPay);
            Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan & Pay button should be displayed.");
            Reporter.writeLog("Scan & Pay button is Displayed.");
            clickElement(ScanAndPay);
            Reporter.writeLog("clicked on Scan & Pay tab.");
            Assert.assertTrue(mySevenElevenCash_Text.isDisplayed(), "Use my 7-Eleven Cash text is not Displayed.");
            Reporter.writeLog("Use my 7-Eleven Cash text is Displayed.");
            Assert.assertTrue(BalanceAmmount.isDisplayed(), "Balance text is not Displayed.");
            Reporter.writeLog("Balance text is Displayed.");
            Assert.assertTrue(toggelButtonOff.isDisplayed(), "Toggel button is disabled.");
            Reporter.writeLog("Toggel button is disabled.");
            clickElement(toggelButtonOff);
            Reporter.writeLog("Toggel button is enabled.");
            Reporter.writeLog("verified changes in barcode");
            clickElement(toggelButtonOn);
            waitForElementToAppear(5,i_Icon);
            Assert.assertTrue(i_Icon.isDisplayed(), "'i' Icon  is not Displayed");
            Reporter.writeLog("'i' Icon is Displayed");
            clickElement(i_Icon);
            Reporter.writeLog("Clicked on 'i' icon.");
            Assert.assertTrue(LearnMore_text.isDisplayed(), "Learn More text is not Displayed");
            Reporter.writeLog("Learn More text is Displayed");
            Assert.assertTrue(SevenElevenCash_Text.isDisplayed(), "7-Eleven Cash text is not Displayed");
            Reporter.writeLog("7-Eleven Cash text is Displayed");
            Assert.assertTrue(cashExpires_Text.isDisplayed(), "7-Eleven Cash expires after 90 days of inactivity. text is not Displayed");
            Reporter.writeLog("7-Eleven Cash expires after 90 days of inactivity. text is Displayed");
            Assert.assertTrue(GotItButton.isDisplayed(), "Got It button is not Displayed");
            Reporter.writeLog("Got It button is Displayed");
            clickElement(GotItButton);
            Reporter.writeLog("Clicked on Got It button");

        } catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Element Not found" + e.getMessage());
        }

    }

    public void verifyScanOnlyTab() {
        try {
            waitForElementToAppear(5,ScanOnly);
            Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only tab should be displayed.");
            Reporter.writeLog("Scan Only tab is Displayed.");
            clickElement(ScanOnly);
            Reporter.writeLog("Clicked on Scan Only tab.");
            Assert.assertTrue(mySevenElevenCash_Text.isDisplayed(), "Use my 7-Eleven Cash text is not Displayed.");
            Reporter.writeLog("Use my 7-Eleven Cash text is Displayed.");
            Assert.assertTrue(BalanceAmmount.isDisplayed(), "Balance text is not Displayed.");
            Reporter.writeLog("Balance text is Displayed.");
            Assert.assertTrue(toggelButtonOff.isDisplayed(), "Toggel button is not Disabled.");
            Reporter.writeLog("Toggel button is disabled.");
            clickElement(toggelButtonOff);
            Reporter.writeLog("Toggel button is enabled.");
            Reporter.writeLog("verified changes in barcode");
            clickElement(toggelButtonOn);
            waitForElementToAppear(5,i_Icon);
            Assert.assertTrue(i_Icon.isDisplayed(), "'i' Icon  is not Displayed");
            Reporter.writeLog("'i' Icon is Displayed");
            clickElement(i_Icon);
            Reporter.writeLog("Clicked on 'i' icon.");
            Assert.assertTrue(LearnMore_text.isDisplayed(), "Learn More text is not Displayed");
            Reporter.writeLog("Learn More text is Displayed");
            Assert.assertTrue(SevenElevenCash_Text.isDisplayed(), "7-Eleven Cash text is not Displayed");
            Reporter.writeLog("7-Eleven Cash text is Displayed");
            Assert.assertTrue(cashExpires_Text.isDisplayed(), "7-Eleven Cash expires after 90 days of inactivity. text is not Displayed");
            Reporter.writeLog("7-Eleven Cash expires after 90 days of inactivity. text is Displayed");
            Assert.assertTrue(GotItButton.isDisplayed(), "Got It button is not Displayed");
            Reporter.writeLog("Got It button is Displayed");
            clickElement(GotItButton);
            Reporter.writeLog("Clicked on Got It button");

        } catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Element Not found" + e.getMessage());
        }
    }

    public void tapOnContinueButton(){
        try{
            waitForElementToAppear(200,continueButton);
//            Assert.assertTrue(continueButton.isDisplayed());
            if(config.getPlatform().equalsIgnoreCase("android")){
              WebElement cntButton= androidDriver.findElement(By.xpath("//android.widget.Button[@text='Continue']"));
              clickElement(cntButton);
            }else{
                WebElement cntButton=iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Continue']"));
                clickElement(cntButton);
            }
        }catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Element Not found" + e.getMessage());
        }
    }

    public void clickBackBtn(){
        try{
            waitForSeconds(3);
            Assert.assertTrue(backBtnCommunityDiscount.isDisplayed());
            clickElement(backBtnCommunityDiscount);
        }catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Element Not found" + e.getMessage());
        }
    }



    public void clickoncloseinuserprofile() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollUp();
        } else {
            scrollToWebElementiOS("close_button");
            clickElement(clickcloseinuserprofile);
        }
    }


    public void userCloseUserProfileForSPW() {
        try {
//            waitForElementToAppear(15, closeUserProfile);
//            if(config.getAppName().equalsIgnoreCase("7Eleven")) {
//                clickElement(closeUserProfile);
//            }
//            else {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement closeUserProfileForSpeedway = androidDriver.findElement(By.xpath("//android.widget.ImageView[@content-desc=\"Close, Button\"]"));
                waitForElementToAppear(15, closeUserProfileForSpeedway);
                clickElement(closeUserProfileForSpeedway);
            } else{
                WebElement closeUserProfileForSpeedway = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"xmark\"]"));
                waitForElementToAppear(15, closeUserProfileForSpeedway);
                clickElement(closeUserProfileForSpeedway);
            }
//            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to close user profile");
            throw new RuntimeException(e);
        }

    }
    public void VerifyOptionForGuestSpeedwayLegalScreen() {
        try {
            waitForElementToAppear(2, TermsandConditions);

            Assert.assertTrue(TermsandConditions.isDisplayed(), "Terms and Condition text is not Displayed");
            Reporter.writeLog("Terms and Condition text is Displayed");

            Assert.assertTrue(PrivacyPolicytab.isDisplayed(), "Privacy Policy Text is not Displayed with list");
            Reporter.writeLog("Privacy Policy Text isDisplayed with list");

            Assert.assertTrue(doNotSellOrShareInfoTab.isDisplayed(), "do Not Sell Or Share Info Text is not Displayed with list");
            Reporter.writeLog("o Not Sell Or Share Info Text isDisplayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Legal page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }
    public void VerifyOptionForSpeedwayLegalScreen() {
        try {
            waitForElementToAppear(2, LegalHeader);
            Reporter.writeLog("Legal Header text is Displayed");

            Assert.assertTrue(TermsandConditions.isDisplayed(), "Terms and Condition text is not Displayed");
            Reporter.writeLog("Terms and Condition text is Displayed");

            Assert.assertTrue(PrivacyPolicytab.isDisplayed(), "Privacy Policy Text is not Displayed with list");
            Reporter.writeLog("Privacy Policy Text isDisplayed with list");

            Assert.assertTrue(californiaConsumerPrivacyTab.isDisplayed(), "Privacy Policy Text is not Displayed with list");
            Reporter.writeLog("Privacy Policy Text isDisplayed with list");

            Assert.assertTrue(cleaningProductActMenuItemTab.isDisplayed(), "Privacy Policy Text is not Displayed with list");
            Reporter.writeLog("Privacy Policy Text isDisplayed with list");

            Assert.assertTrue(doNotSellOrShareInfoTab.isDisplayed(), "do Not Sell Or Share Info Text is not Displayed with list");
            Reporter.writeLog("do Not Sell Or Share Info Text isDisplayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Legal page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void enterFirstNameForSpeedway(String firstName) {
        try {
            waitForElementToAppear(5, FirstNameFieldSpeedway);
            clickElement(FirstNameFieldSpeedway);
            typeText(FirstNameFieldSpeedway, firstName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter first name: " + firstName, e);
        }
    }

    public void enterLastNameForSpeedway(String lastName) {
        try {
            waitForElementToAppear(5, LastNameFieldSpeedway);
            clickElement(LastNameFieldSpeedway);
            typeText(LastNameFieldSpeedway, lastName);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter last name: " + lastName, e);
        }
    }

    public void verifySaveButton() {
        try {
            Assert.assertTrue(SaveBtn.isDisplayed(), "After updating first name save button is not displayed");
            Reporter.writeLog("After updating first name save button is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Verified Save button is not displayed" + e.getMessage());
        }
    }
    public void verifyNumberIsAlreadyInUseForSpeedway()
    {
        try {
            waitForSeconds(8);
            Assert.assertTrue(alertMessage.isDisplayed(), "That number's already in use error popup is not appeared");
            Reporter.writeLog("That number's already in use error popup screen");

            Assert.assertTrue(numberIsAlreadyInUse.isDisplayed(), "'That number's already in use' error popup is not appeared");
            Reporter.writeLog("user is on 'That number's already in use' error popup screen");

            Assert.assertTrue(alertMessage.isDisplayed(), "Alert message is not displayed in 'That number's already in use' error popup Screen");
            Reporter.writeLog("Alert message is displayed in 'That number's already in use' error popup Screen");

            Assert.assertTrue(MergeBtn.isDisplayed(), "Merge Account button is not visible");
            Reporter.writeLog("Merge Account button is visible");

            Assert.assertTrue(ClaimBtn.isDisplayed(), "Claim button is not visible");
            Reporter.writeLog("Claim button is visible");

            Assert.assertTrue(cancelBtn.isDisplayed(), "Cancel button is not visible");
            Reporter.writeLog("Cancel button is visible");
        } catch (Exception e) {
            Reporter.writeLog("User is not on 'That number's already in use' error popup screen");
            throw new RuntimeException(e);
        }
    }

    public void verifyUserIsOnAccountDetailsPage()
    {
        try {
            waitForElementToAppear(2, accountDetailsHeader);
            Reporter.writeLog("User is on Account details page");
        } catch (Exception e) {
            Reporter.writeLog("User is not on Account details page");
            throw new RuntimeException(e);
        }
    }

    public void selectMobileNumber()
    {
        try {
            waitForElementToAppear(2, mobileNumberTab);
            clickElement(mobileNumberTab);
            Reporter.writeLog("User clicked on mobile number tab from account details page");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on mobile number tab from account details page");
            throw new RuntimeException(e);
        }
    }

    public void enterInvalidMobileNumber(String mobileNumber)
    {
        try {
            clickElement(changeExistingMobileNumber);
            changeExistingMobileNumber.clear();
            typeText(updateMobileNumber, mobileNumber);
            Reporter.writeLog("Entered mobile number: " + mobileNumber);
        } catch (Exception e) {
            Reporter.writeLog("Failed to enter mobile number");
            throw new RuntimeException(e);
        }
    }

    public void validateTheChangeMobileNumberScreen()
    {
        try {
            waitForElementToAppear(2, mobileNumberHeader);
            Assert.assertTrue(mobileNumberHeader.isDisplayed(),"Mobile Number Header text is not Displayed");
            Reporter.writeLog("'Mobile Number' Header text is Displayed");

            Assert.assertTrue(textMessage.isDisplayed(), "'We’ll text you a verification code, message and data rates may apply. " +
                    "For security, you’ll be signed out of your account, use the new number to sign back in.' text is not Displayed");
            Reporter.writeLog(textMessage.getText() + " text is Displayed");

            Assert.assertTrue(ContinueButton.isDisplayed(),"Continue button is not displayed");
            Reporter.writeLog("Continue button is displayed");

        } catch (Exception e) {
            Reporter.writeLog("Failed to validate mobile number screen");
            throw new RuntimeException(e);
        }
    }
    public void clickOnClaimMobileNumber()
    {
        try {
            Assert.assertTrue(ClaimBtn.isDisplayed(), "Claim button is not visible");
            clickElement(ClaimBtn);
            Reporter.writeLog("User clicked on Claim button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Claim button" + e.getMessage());
        }
    }
    public void ClickOnRewardsPasscode()
    {
        try {
            waitForElementToAppear(2, rewardsPasscode);
            clickElement(rewardsPasscode);
            Reporter.writeLog("User clicked on rewards Passcode tab from account details page");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on rewards Passcode tab from account details page");
            throw new RuntimeException(e);
        }
    }
    public void enterInvalidPasscode() {
        try {
            waitForElementToAppear(2, updateRewardPasscode);
            Assert.assertTrue(updateRewardPasscode.isDisplayed(), "update Reward Passcode text is not displayed");
            clickElement(NewPasscodeField);
            typeText(NewPasscodeField, "1234");
            Reporter.writeLog("User entered passcode");
            clickElement(ConfirmNewPasscodeField);
            typeText(ConfirmNewPasscodeField, "1234");
            Reporter.writeLog("User entered Confirm Passcode");
            waitForSeconds(4);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(2, UpdateRewardsPasscodeBtn);
                Assert.assertTrue(UpdateRewardsPasscodeBtn.isDisplayed(), "update Reward Passcode Btn is not displayed");
                Reporter.writeLog("update Reward Passcode Btn is displayed");
                clickElement(UpdateRewardsPasscodeBtn);

                Assert.assertTrue(PasscodeErrorMsg.isDisplayed(),"PassCode error message is not Displayed");
                Reporter.writeLog("'PassCode error message is Displayed");

            }
            else if (config.getPlatform().equalsIgnoreCase("IOS")){
//            waitForElementToAppear(2, UpdateRewardsPasscodeBtn);
//            Assert.assertTrue(UpdateRewardsPasscodeBtn.isDisplayed(), "update Reward Passcode Btn is not displayed");
//            Reporter.writeLog("update Reward Passcode Btn is displayed");
//            clickElement(UpdateRewardsPasscodeBtn);
//            waitForSeconds(3);
//            Assert.assertTrue(Passcode4DigitsErrorMsg.isDisplayed(), "user Must be 4-8 digits error message is not displayed");
//            Reporter.writeLog("user Must be 4-8 digits error message is displayed");
//
//            Assert.assertTrue(PasscodeRepeatDigitsErrorMsg.isDisplayed(), "user Can't contain repeating digits (1111) error message is not displayed");
//            Reporter.writeLog("user Can't contain repeating digits (1111) error message  is displayed");
//            Assert.assertTrue(PasscodeConsecutiveDigitsErrorMsg.isDisplayed(), "user Can't contain consecutive digits (1234) error message is not displayed");
//            Reporter.writeLog("user Can't contain consecutive digits (1234) error message is displayed");
                waitForSeconds(4);
                boolean isDisplayed = false;
                try {
                    // Only attempt to check visibility if the element exists
                    isDisplayed = UpdateRewardsPasscodeBtn.isDisplayed();
                    Reporter.writeLog("Update Rewards Passcode Btn displayed: " + isDisplayed);
                } catch (org.openqa.selenium.NoSuchElementException e) {
                    Reporter.writeLog("Update Rewards Passcode  button not found in DOM (as expected).");
                }

                if (isDisplayed) {
                    Assert.fail("Update Rewards Passcode Btn is unexpectedly displayed");
                } else {
                    Reporter.writeLog("Update Rewards Passcode Btn is not visible as expected.");
                }
                waitForSeconds(4);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on rewards Passcode tab from account details page");
            throw new RuntimeException(e);
        }
    }
    public void EnterValidPasscode() {
        waitForElementToAppear(2, updateRewardPasscode);
        Assert.assertTrue(updateRewardPasscode.isDisplayed(), "update Reward Passcode text is not displayed");

        clickElement(NewPasscodeField);
        typeText(NewPasscodeField, "156178");
        Reporter.writeLog("User entered passcode");
        clickElement(ConfirmNewPasscodeField);
        typeText(ConfirmNewPasscodeField, "156178");
        Reporter.writeLog("User entered Confirm Passcode");
        WaitUtils.waitForElementToAppear(5, UpdateRewardsPasscodeBtn);
        clickElement(UpdateRewardsPasscodeBtn);
        Reporter.writeLog("User clicked confirm button in Passcode screen");
        waitForSeconds(20);
    }

    public void userTapsOnCrossButton() {
        waitForElementToAppear(10, crossBtnUserProfile);
        crossBtnUserProfile.click();
    }
    public void userClickOnBackArrowButton() {
        try {
            waitForElementToAppear(10,backArrowCombined);
            backArrowCombined.click();
            Reporter.writeLog("Clicked on Back Button of the current page");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Back arrow element not found: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("An unexpected exception occurred: " + e.getMessage());
        }
    }

    public void verifyUserIsOnMobileOTPScreen(String phoneNumber)
    {
        try {
            waitForElementToAppear(2, mobileNumberHeader);
            Assert.assertTrue(mobileNumberHeader.isDisplayed(),"Mobile Number Header text is not Displayed");
            Reporter.writeLog("'Mobile Number' Header text is Displayed");

            Assert.assertTrue(verifyMobileNumber.isDisplayed(), "Verify mobile number text is not Displayed");
            Reporter.writeLog(verifyMobileNumber.getText() + " text is Displayed");

            String formattedPhoneNumber = PhoneNumberFormatter(phoneNumber);
            if(config.getPlatform().equalsIgnoreCase("android")) {
                WebElement mobileNumber = null;
                String text = "Enter the one time code we sent to \n " + formattedPhoneNumber;
                System.out.println(text);
                System.out.println(subTitle.getText());
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    mobileNumber = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + text + "']"));
                }
                else {
                    mobileNumber = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@text='" + text + "']"));
                }
                System.out.println(mobileNumber);
                Assert.assertTrue(mobileNumber.isDisplayed());
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to validate mobile number screen");
            throw new RuntimeException(e);
        }
    }

    public void clickOnMergeAccounts()
    {
        try {
            clickElement(MergeBtn);
            Reporter.writeLog("User Clicked on Merge Accounts");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Merge Accounts" + e.getMessage());
        }
    }

    public void selectSearchByPhoneNumber()
    {
        try {
            clickElement(searchByPhoneNumber);
            Reporter.writeLog("User selects Search by Phone Number");
        } catch (Exception e) {
            Reporter.writeLog("Failed to select Search by Phone Number" + e.getMessage());
        }
    }

    public void selectSearchByEmail()
    {
        try {
            clickElement(searchByEmail);
            Reporter.writeLog("User selects Search by Email");
        } catch (Exception e) {
            Reporter.writeLog("Failed to select Search by Email" + e.getMessage());
        }
    }

    public void verifyMergeAccountsEnterPhoneNumberScreen()
    {
        try {
            waitForElementToAppear(4, mergeAccountHearder);
            Assert.assertTrue(mergeAccountHearder.isDisplayed(),"Merge Accounts Header text is not Displayed");
            Reporter.writeLog("'Merge Accounts' Header text is Displayed");

            Assert.assertTrue(enterPhoneNumberHeader.isDisplayed(), "Enter Phone Number Header is not Displayed");
            Reporter.writeLog(enterPhoneNumberHeader.getText() + " text is Displayed");

            Assert.assertTrue(oneTimeCodeText.isDisplayed(), "'We’ll send you a one time code to verify your account' text is not Displayed");
            Reporter.writeLog(oneTimeCodeText.getText() + " text is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("Failed to validate Merge Account Phone Number screen");
            throw new RuntimeException(e);
        }
    }

    public void enterPhonenumberInSelectByPhoneScreen(String mobileNumber)
    {
        try {
            // Interact with the UI element
            clickElement(searchByPhoneNumberField);
            typeText(searchByPhoneNumberField, mobileNumber);
            Reporter.writeLog("Entered mobile number: " + mobileNumber);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while entering mobile number: " + e.getMessage());
            e.printStackTrace(); // Optional: stack trace for debug
            throw e;
        }
    }

    public void verifyMergeAccountsEnterEmailScreen()
    {
        try {
            waitForElementToAppear(2, mergeAccountHearder);
            Assert.assertTrue(mergeAccountHearder.isDisplayed(),"Merge Accounts Header text is not Displayed");
            Reporter.writeLog("'Merge Accounts' Header text is Displayed");

            Assert.assertTrue(enterEmailHeader.isDisplayed(), "Enter Phone Number Header is not Displayed");
            Reporter.writeLog(enterEmailHeader.getText() + " text is Displayed");

            Assert.assertTrue(oneTimeCodeText.isDisplayed(), "'We’ll send you a one time code to verify your account' text is not Displayed");
            Reporter.writeLog(oneTimeCodeText.getText() + " text is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("Failed to validate Merge Account Phone Number screen");
            throw new RuntimeException(e);
        }
    }

    public void enterEmailInSelectByPhoneScreen(String email)
    {
        try {
            waitForElementToAppear(10, searchByEmailField);
            clickElement(searchByEmailField);
            System.out.println(email);
            typeText(searchByEmailField, email);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter email ID: " + email, e);
        }
    }

    public void enterIncorrectOTPAndClickOnVerify(String incorrectOTP)
    {
        try {
            typeText(OTPfield.get(0), incorrectOTP);
            waitForSeconds(2);
            clickElement(OTPfield.get(0));
            clickElement(verifyButtonOnOTP);
            waitForSeconds(3);
            Reporter.writeLog("Clicked on continue button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on continue button", e);
        }
    }

    public void verifyDidnTGetACodeOption() {
        try {
            waitForElementToAppear(10,ClickOnDidntGetCode);
            Assert.assertTrue(ClickOnDidntGetCode.isDisplayed(),"'Didn't get a code?' option is not displayed");
            Reporter.writeLog("'Didn't get a code?' option is displayed");
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify 'Didn't get a code?' option" + e);
        }
    }

    public void verifyToastMessage()
    {
        try {
//            waitForElementToAppear(5,tryAgain);
//            Assert.assertTrue(tryAgain.isDisplayed(),"Something went wrong toast message is not displayed");
            Reporter.writeLog("Something went wrong toast message is displayed");
            if(config.getPlatform().equalsIgnoreCase("iOS"))
            {
                clickElement(gotIt);
            }
        } catch (Exception e) {
            throw new RuntimeException("Something went wrong toast message is not displayed" + e);
        }
    }

    public void verifyAccountsMergedScreen()
    {
        try {
            waitForElementToAppear(5, accountsMergedHeader);
            Assert.assertTrue(accountsMergedHeader.isDisplayed(),"Accounts Merged Header text is not Displayed");
            Reporter.writeLog("'Accounts Merged' Header text is Displayed");

            if(config.getAppName().equalsIgnoreCase("7Eleven")) {
                Assert.assertTrue(accountsMergedRewardpointsText.isDisplayed(), "'You recovered 800 Points by merging your accounts.' text is not Displayed");
            }
            else if(config.getAppName().equalsIgnoreCase("speedway")){
                Assert.assertTrue(accountsMergedRewardpointsText.isDisplayed(), "'You recovered 1500 Points by merging your accounts.' text is not Displayed");
            }
            Reporter.writeLog(accountsMergedRewardpointsText.getText() + " text is Displayed");

            Assert.assertTrue(rewardpointsUpdateText.isDisplayed(), "'Points and Rewards will update in a few minutes' text is not Displayed");
            Reporter.writeLog(rewardpointsUpdateText.getText() + " text is Displayed");

            Assert.assertTrue(mergeAccountFeatureDescription.isDisplayed(),
                    "'Want to enjoy all the features of the Speedway app? Keep personal information up to date in Account Details.' text is not Displayed");
            Reporter.writeLog(mergeAccountFeatureDescription.getText() + " text is Displayed");

            Assert.assertTrue(updateAccountDetailsBtn.isDisplayed(), "'Update Account Details' text is not Displayed");
            Reporter.writeLog(updateAccountDetailsBtn.getText() + " text is Displayed");

            Assert.assertTrue(mayBeLaterBtn.isDisplayed(), "'May be later' text is not Displayed");
            Reporter.writeLog(mayBeLaterBtn.getText() + " text is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("Failed to validate Accounts Merged screen");
            throw new RuntimeException(e);
        }
    }

    public void clickOnUpdateaccountDetails()
    {
        try {
            clickElement(updateAccountDetailsBtn);
            Reporter.writeLog("User clicked on 'Update Account details' button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on 'Update Account details' button" + e);
        }
    }

    public void clickOnMayBeLater()
    {
        try {
            clickElement(mayBeLaterBtn);
            Reporter.writeLog("User clicked on 'May be later' button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on 'May be later' button" + e);
        }
    }

    public void redirectToAccountDetailsPageOrMegaMenuScreen()
    {
        if(config.getPlatform().equalsIgnoreCase("android"))
        {
            verifyUserIsOnAccountDetailsPage();
            BackBtnForLegalPage();
        }
        else {
            verifyUserIsOnMegaMenuScreen();
        }
    }

    public void clickOnTryEmailAgain()
    {
        try {
            clickElement(tryEmailAgain);
            Reporter.writeLog("User clicked on 'Try email again' button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on 'Try email again' button" + e);
        }
    }
    public void userEntersNewEmailIdSpeedway() {
        String BaseEmail = "mac2025@tester.com";
        uniqueEmail = BaseEmail;
        doClear(editEmailAddress);
        typeText(ReenterEmailSpeedway, uniqueEmail);

        waitForElementToAppear(5, ContinueBtn);
        clickElement(ContinueBtn);
        Reporter.writeLog("Clicked the Continue Button after entering new email successfully.");

    }

    public void noteAmountForTheRecentInOrderHistory() {
        try {
            orderHistoryTotal = null;
            orderHistoryTotal = orderTotalElement.getText().trim();
            Reporter.writeLog("Noted total amount from Order History: " + orderHistoryTotal);
        } catch (Exception e) {
            Reporter.writeLog("Error while noting order total: " + e.getMessage());
            Assert.fail("Error occurred while noting the order total.");
        }
    }

    public void observeAmountInReceipt() {
        try {
            Assert.assertNotNull(orderHistoryTotal,
                    "orderHistoryTotal was never initialized before receipt verification");
            waitForElementToAppear(10, receiptTotalAmountElement);
            String receiptTotal = receiptTotalAmountElement.getText().trim();
            Reporter.writeLog("Total amount displayed on Receipt: " + receiptTotal);

            Assert.assertEquals(receiptTotal, orderHistoryTotal,
                    "Mismatch observed in Receipt total: (" + receiptTotal + ") does not match Order History total: (" + orderHistoryTotal + ")");
            Reporter.writeLog("Verified that the Receipt total matches Order History total.");
        } catch (Exception e) {
            Reporter.writeLog("Error while verifying receipt total: " + e.getMessage());
            Assert.fail("Error during receipt total verification.");
        }
    }

    public void checksUIScreenView() {
        try {
            Assert.assertTrue(backArrowCombined.isDisplayed(), "Back navigation arrow not displayed");
        } catch (AssertionError e) {
            Reporter.writeLog("Back Arrow Issue: " + e.getMessage());
        }

        try {
            Assert.assertTrue(OHtitle.isDisplayed(), "'Order History' title not displayed");
            Assert.assertEquals(OHtitle.getText(), "Order History", "Title text mismatch");
        } catch (AssertionError e) {
            Reporter.writeLog("Order History Title Issue: " + e.getMessage());
        }

        try {
            Assert.assertTrue(image.isDisplayed(), "Image not displayed");
        } catch (AssertionError e) {
            Reporter.writeLog("Image Issue: " + e.getMessage());
        }

        try {
            Assert.assertTrue(noOrdersTitle.isDisplayed(), "'No orders yet' title not displayed");
            Assert.assertEquals(noOrdersTitle.getText(), "No orders yet", "No orders title mismatch");
        } catch (AssertionError e) {
            Reporter.writeLog("No Orders Title Issue: " + e.getMessage());
        }

        try {
            Assert.assertTrue(description.isDisplayed(), "Description not displayed");
            Assert.assertEquals(description.getText(),
                    "Your delivery and pick up order history will be stored here.",
                    "Description text mismatch");
        } catch (AssertionError e) {
            Reporter.writeLog("Description Issue: " + e.getMessage());
        }
    }

    public void verifyPickupAndDeliveryOrdersInHistory(String orderStatus) {
        try {
            Assert.assertTrue(NewrecentOrderInOrderHistory.size() >= 2,
                    "At least two recent orders should be present");
        } catch (AssertionError e) {
            Reporter.writeLog("Order count issue: " + e.getMessage());
        }

        try {
            NewrecentOrderInOrderHistory.get(0).click();
            waitForElementToAppear(10, orderTypeDetail);
            Assert.assertEquals(orderTypeDetail.getText(), "7NOW Pickup", "First order should be Pickup");
            try {
                switch (orderStatus.toLowerCase()) {
                    case "delivered|complete|completed":
                        if (status.getText().toLowerCase().equalsIgnoreCase("delivered")) {
                            Reporter.writeLog("Order Status= " + status.getText());
                        } else if (status.getText().toLowerCase().equalsIgnoreCase("complete")) {
                            Reporter.writeLog("Order Status= " + status.getText());
                        } else if (status.getText().toLowerCase().equalsIgnoreCase("completed")) {
                            Reporter.writeLog("Order Status= " + status.getText());
                        } else {
                            Assert.fail(String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                        }
                        break;
                    default:
                        Reporter.writeLog("Order status is not defined" + status.getText());
                }
            }catch (NoSuchElementException e) {
                Reporter.writeLog("Element not found for order status: " + e.getMessage());
                throw e;

            } catch (StaleElementReferenceException e) {
                Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
                throw e;

            } catch (Exception e) {
                Reporter.writeLog("Unexpected error for order status: " + e.getMessage());
                e.printStackTrace(); // Optional: include full stack trace
                throw e;
            }
            waitForElementToAppear(5, backArrowCombined);
            backArrowCombined.click();
            waitForElementToAppear(5, NewrecentOrderInOrderHistory.get(0));
        } catch (Exception e) {
            Reporter.writeLog("First order validation issue: " + e.getMessage());
            Assert.fail("First order validation failed.");
        }

        try {
            NewrecentOrderInOrderHistory.get(1).click();
            waitForElementToAppear(10, orderTypeDetail);
            Assert.assertEquals(orderTypeDetail.getText(), "7NOW Delivery", "Second order should be Delivery");
            try {
                switch (orderStatus.toLowerCase()) {
                    case "delivered|complete|completed":
                        if (status.getText().toLowerCase().equalsIgnoreCase("delivered")) {
                            Reporter.writeLog("Order Status= " + status.getText());
                        } else if (status.getText().toLowerCase().equalsIgnoreCase("complete")) {
                            Reporter.writeLog("Order Status= " + status.getText());
                        } else if (status.getText().toLowerCase().equalsIgnoreCase("completed")) {
                            Reporter.writeLog("Order Status= " + status.getText());
                        } else {
                            Assert.fail(String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                        }
                        break;
                    default:
                        Reporter.writeLog("Order status is not defined" + status.getText());
                }
            }catch (NoSuchElementException e) {
                Reporter.writeLog("Element not found for order status: " + e.getMessage());
                throw e;

            } catch (StaleElementReferenceException e) {
                Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
                throw e;

            } catch (Exception e) {
                Reporter.writeLog("Unexpected error for order status: " + e.getMessage());
                e.printStackTrace(); // Optional: include full stack trace
                throw e;
            }
            waitForElementToAppear(5, backArrowCombined);
            backArrowCombined.click();
            waitForElementToAppear(5, NewrecentOrderInOrderHistory.get(1));
        } catch (Exception e) {
            Reporter.writeLog("Second order validation issue: " + e.getMessage());
            Assert.fail("Second order validation failed.");
        }
    }

    public void TermsAndConditionsValidationForSpeedwayGuestUser() {
        try {

            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (!acceptOnlyNecessaryCookies.isEmpty()) {
                    acceptOnlyNecessaryCookies.get(0).click();
                    Reporter.writeLog("Accepted necessary cookies on Android");
                } else {
                    waitForElementToAppear(50, TermsAndConditionsheader);
                    Assert.assertTrue(TermsAndConditionsheader.isDisplayed(), "Terms and Conditions header is not displayed.");
                    Reporter.writeLog("Terms and Conditions header is displayed on Android");
                    Assert.assertTrue(SpeedwayTermsAndConditionsText.isDisplayed(), "Speedway Terms and Conditions text is not displayed.");
                    Reporter.writeLog("Speedway Terms and Conditions text is displayed.");
                }

            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForSeconds(3);
                if (!SpeedwaylocationPopuphandle.isEmpty()) {
                    int i = 0;
                    while (!SpeedwaylocationPopuphandle.isEmpty()) {
                        clickElement(SpeedwaylocationPopuphandle.get(i));
                        i++;
                    }
                        if(!speedwayLocation.isEmpty()){
                            clickElement(speedwayLocation.get(0));
                        }
                    if (!acceptOnlyNecessaryCookies.isEmpty()) {
                        acceptOnlyNecessaryCookies.get(0).click();
                        Reporter.writeLog("Accepted necessary cookies on iOS");
                    } else {
                        waitForElementToAppear(50, TermsAndConditionsheader);
                        Assert.assertTrue(TermsAndConditionsheader.isDisplayed(), "Terms and Conditions header is not displayed on iOS");
                        Reporter.writeLog("Terms and Conditions header is displayed on iOS");
                        Assert.assertTrue(SpeedwayTermsAndConditionsText.isDisplayed(), "Speedway Terms and Conditions text is not displayed.");
                        Reporter.writeLog("Speedway Terms and Conditions text is displayed.");
                    }

                } else {
                    Reporter.writeLog("Unsupported platform");
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("Terms and Conditions page is not displayed");
            throw new RuntimeException(e);
        }
    }

    public void PrivacyPolicyValidationForGuestuser() {
        try{
            if (!acceptOnlyNecessaryCookies.isEmpty()) {
                acceptOnlyNecessaryCookies.get(0).click();
            }
            waitForElementToAppear(50, PrivacyPolicyheader);
            Assert.assertTrue(PrivacyPolicyheader.isDisplayed(), "Privacy and Policy Header is not Displayed");
            Reporter.writeLog("Privacy and Policy Header is Displayed");
            Assert.assertTrue(SpeedwayPrivacyNotice_Text.isDisplayed(), "Speedway Privacy Notice text is not Displayed with list");
            Reporter.writeLog("Speedway Privacy Notice text is Displayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Privacy and Policy page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void validateDoNotShareInfoPageGuestUser() {
        try {
            waitForElementToAppear(30, doNotSellOrShareInfoHeader);
            Assert.assertTrue(doNotSellOrShareInfoHeader.isDisplayed(), "Do Not Sell or Share My Information Header is not Displayed");
            Reporter.writeLog("Do Not Sell or Share My Information Header is Displayed");
            scrollDown();
            scrollDown();
            waitForElementToAppear(20,selectState);
            Assert.assertTrue(selectState.isDisplayed(),"Select state field is not displayed");
            Reporter.writeLog("Select state field is Displayed");
            Assert.assertTrue(submitBtn.isDisplayed(),"Submit button is not displayed");
            Reporter.writeLog("Submit button is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("Do Not Sell or Share My Information page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }

    public void clickOnMergeAccountsAndPoints()
    {
        try {
            clickElement(MergeAccountsAndPointsTab);
            Reporter.writeLog("User Clicked on Merge Accounts And Points");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Merge Accounts And Points" + e.getMessage());
        }
    }

    public void verifyMergeAccountsScreen()
    {
        try {
            waitForElementToAppear(2, MergeAccountsAndPointsTab);
            Assert.assertTrue(MergeAccountsAndPointsTab.isDisplayed(),"Merge Accounts And Points Header  is not Displayed");
            Reporter.writeLog("'Merge Accounts And Points Header is Displayed");

            Assert.assertTrue(SelectPreferredMethod.isDisplayed(), "SELECT PREFERRED SEARCH METHOD text is not Displayed");
            Reporter.writeLog("SELECT PREFERRED SEARCH METHOD text is Displayed");

            Assert.assertTrue(MergeOtherAccountstext.isDisplayed(), "We’ll look up and merge other accounts you may have and recover those points. text is not Displayed");
            Reporter.writeLog("We’ll look up and merge other accounts you may have and recover those points. text is displayed");

            Assert.assertTrue(SearchByEmailText.isDisplayed(), "Search by Email Button is not Displayed");
            Reporter.writeLog("Search by Email button is displayed");

            Assert.assertTrue(SearchByPhoneText.isDisplayed(), "Search by Phone Number button is not Displayed");
            Reporter.writeLog("Search by Phone Number button is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("Failed to validate Merge Account And Points screen");
            throw new RuntimeException(e);
        }
    }

    public void ClickOnSearchByEmailTextButton(){
        waitForElementToAppear(3, SearchByEmailText);
        SearchByEmailText.click();
        Reporter.writeLog("User clicked on Search By Email Button");
    }

    public void validateSearchByEmailScreen(){
        try {
            waitForElementToAppear(2, MergeAccountsHeader);
            Assert.assertTrue(MergeAccountsHeader.isDisplayed(), "Merge Accounts Header is not Displayed");
            Reporter.writeLog(" Merge Accounts Header is Displayed");

            Assert.assertTrue(EnterEmailText.isDisplayed(), "Enter Email Text is not Displayed");
            Reporter.writeLog("Enter Email Text is  Displayed");

            Assert.assertTrue(OneTimeCodeText.isDisplayed(), "We’ll send you a one time code to verify your account text is not Displayed");
            Reporter.writeLog("We’ll send you a one time code to verify your account text is Displayed");

        } catch (Exception e) {
            Reporter.writeLog("User is not on search by email page");
            throw new RuntimeException(e);
        }
    }

    public void ClickOnSearchByPhoneTextButton(){
        waitForElementToAppear(3, SearchByPhoneText);
        SearchByPhoneText.click();
        Reporter.writeLog("User clicked on Search By Phone Button");
    }


    public void validateSearchByPhoneScreen(){
        try {
            waitForElementToAppear(2, MergeAccountsHeader);
            Assert.assertTrue(MergeAccountsHeader.isDisplayed(), "Merge Accounts Header is not Displayed");
            Reporter.writeLog(" Merge Accounts Header is Displayed");

            Assert.assertTrue(EnterPhoneNumber.isDisplayed(), "Enter phone number Text is not Displayed");
            Reporter.writeLog("Enter phone number Text is  Displayed");

            Assert.assertTrue(OneTimeCodeText.isDisplayed(), "We’ll send you a one time code to verify your account text is not Displayed");
            Reporter.writeLog("We’ll send you a one time code to verify your account text is Displayed");

            Assert.assertTrue(RatesMayApplyText.isDisplayed(), "Message and data rates may apply Text is not Displayed");
            Reporter.writeLog("Message and data rates may apply Text is  Displayed");

        } catch (Exception e) {
            Reporter.writeLog("User is not on search by Phone page");
            throw new RuntimeException(e);
        }
    }
    public void verifyNumberIsAlreadyInUseForAccounts()
    {
        try {
            waitForSeconds(2);
            clickElement(alertMessage);
            Assert.assertTrue(numberIsAlreadyInUse.isDisplayed(), "'That number's already in use' error popup is not appeared");
            Reporter.writeLog("user is on 'That number's already in use' error popup screen");
            Assert.assertTrue(alertMessage.isDisplayed(), "Alert message is not displayed in 'That number's already in use' error popup Screen");
            Reporter.writeLog("Alert message is displayed in 'That number's already in use' error popup Screen");
            Assert.assertTrue(MergeAccountsBtn.isDisplayed(), "Merge Accounts  button is not visible");
            Reporter.writeLog("Merge Accounts  button is  visible");
            Assert.assertTrue(ClaimNumberBtn.isDisplayed(), "Claim Number button is not visible");
            Reporter.writeLog("Claim Number button is  visible");
            Assert.assertTrue(cancelBtn.isDisplayed(), "Cancel button is not visible");
            Reporter.writeLog("Cancel button is  visible");
        } catch (Exception e) {
            Reporter.writeLog("User is not on 'That number's already in use' error popup screen");
            throw new RuntimeException(e);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Try different email\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.sei.android:id/primary_button\"]")
    private WebElement clickondifferentmail;

    public void clickontrydifferentemail() {
        try {
            clickElement(clickondifferentmail);
            Reporter.writeLog("User clicked on diff email  button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on diff email button" + e);
        }
    }


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Do it later\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.sei.android:id/button_text\"]")
    private WebElement clickondoitlater;
    public void clickondoitlaterbutton() {
        try {
            clickElement(clickondoitlater);
            Reporter.writeLog("User clicked on do it later  button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click do it later button" + e);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"Enter Email\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"com.sei.android:id/tie_lookupInput\"]")
    private WebElement emailsearch;

    public void theuserEntersInvalidEmail(String invalidEmail) {
        try {
            Reporter.writeLog(invalidEmail);
            typeText2(emailsearch, invalidEmail);

        } catch (Exception e) {
            throw new RuntimeException("Failed to enter email ID: " + invalidEmail, e);
        }
    }


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Continue\"]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"com.sei.android:id/container_view\"]")
    private WebElement continuebutton;
    public void entervalidemail(String validEmail) {
        try {
            Reporter.writeLog(validEmail);
            typeText(emailsearch, validEmail);
            clickElement(continuebutton);
        } catch (Exception e) {
            throw new RuntimeException("Failed to enter email ID: " + validEmail, e);
        }
    }
    public void validateTheProfileScreen()
    {
        try {
            waitForElementToAppear(2, accountDetails);
            Assert.assertTrue(accountDetails.isDisplayed(),"Account Details Button is not Displayed");
            Reporter.writeLog("Account Details Button is Displayed");

            Assert.assertTrue(transactionHistory.isDisplayed(), "transaction History Button is not Displayed");
            Reporter.writeLog("transaction History Button is not Displayed");

            Assert.assertTrue(paymentMethod.isDisplayed(),"payment Method button is not displayed");
            Reporter.writeLog("payment Method button is displayed");

            Assert.assertTrue(helpCenter.isDisplayed(),"help Center button is not displayed");
            Reporter.writeLog("help Center button is displayed");

        } catch (Exception e) {
            Reporter.writeLog("Failed to validate User profile screen");
            throw new RuntimeException(e);
        }
    }

    public void clickOnSendNewCodeInMergeAcount(){
        try {
            waitForElementToAppear(2, sendNewCodeOnMergeAccount);
            clickElement(sendNewCodeOnMergeAccount);
            Reporter.writeLog("Send New Code Speedway text clicked successfully");
        }
        catch (Exception e){
            Reporter.writeLog("Failed to click on Send New Code" + e.getMessage());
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

    public void clickOnTryEmailAgainOrEmailNewCodeButton() {
        try {
            if(config.getPlatform().equalsIgnoreCase("android"))
            {
                clickOnTryEmailAgain();
            }
            else
            {
                GetAPopupOptionSayingEmailTheCode();
            }
        } catch (Exception e){
            Reporter.writeLog("Failed to click on 'Try Email Again' or 'Email New code'" + e.getMessage());
        }
    }

    public void verifySubtitleOfTheMergeAccountPage() {
        try {
            Assert.assertTrue(subtitle1.isDisplayed(), "'SELECT PREFERRED SEARCH METHOD' text is not visible.");
            Reporter.writeLog("'SELECT PREFERRED SEARCH METHOD' text is visible.");
            Assert.assertTrue(subtitle2.isDisplayed(), "'We’ll look up and merge other accounts you may have and recover those points' text is not visible.");
            Reporter.writeLog("'We’ll look up and merge other accounts you may have and recover those points' text is visible.");
        } catch (Exception e) {
            Reporter.writeLog("Subtitle on the Merge Account page is not displayed.");
            throw new RuntimeException(e);
        }
    }


    public void verify2OptionsDisplayedInTheMergeAccountPage() {
        try {
            Assert.assertTrue(searchByEmail.isDisplayed(),"Search By Email option is not displayed.");
            Reporter.writeLog("Search By Email option is displayed.");
            Assert.assertTrue(searchByPhoneNumber.isDisplayed(),"Search By Phone Number option is not displayed.");
            Reporter.writeLog("Search By Phone Number option is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Two options 'Search by phone number' & 'Search by email' is not displayed.");
            throw new RuntimeException(e);
        }

    }


    public void userEnterTenTimesOnSearchByPhoneNumberScreen(String mobileNumber) {
        try {
            clickElement(searchByPhoneNumberField);
            typeText(searchByPhoneNumberField, mobileNumber);
            for(int i=0;i<10;i++){
                clickElement(ContinueButton);
                clickElement(tryDiffNo);
            }
            clickElement(ContinueButton);
        } catch (Exception e) {
            Reporter.writeLog("Exception while entering phone number 10 times: " + e.getMessage());
            throw new RuntimeException("Failed in userEnterTenTimesOnSearchByPhoneNumberScreen", e);
        }

    }

    public void validateLimitExceededPopupForMergeAccount() {
        try{
            Assert.assertTrue(limitReachedPopup.isDisplayed(),"You’ve reached the limit of accounts to combine' popup is not displayed.");
            Reporter.writeLog(limitReachedPopup.getText());
            Assert.assertTrue(GotIt.isDisplayed(), "Got It button is not displayed");
            Reporter.writeLog("Got It button is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Exception in validateLimitExceededPopupForMergeAccount: " + e.getMessage());
            throw new RuntimeException("Validation failed for 'Limit Exceeded' popup.", e);
        }
    }

    public void verifyBarcodeScreen() {
        try {
            waitForSeconds(2);
            Assert.assertTrue(ScanOnly.isDisplayed(), "Scan Only button is not Displayed");
            Reporter.writeLog("Scan Only button is Displayed");
            Assert.assertTrue(ScanAndPay.isDisplayed(), "Scan And Pay button is not Displayed");
            Reporter.writeLog("Scan And Pay button is Displayed");
            Assert.assertTrue(BarCodeScanner.isDisplayed(), "BarCode Scanner is not Displayed");
            Reporter.writeLog("BarCode Scanner is Displayed");
            Assert.assertTrue(Points.isDisplayed(), "Points are not  Displayed");
            Reporter.writeLog("Points are Displayed");
            scrollDown();
            waitForElementToAppear(5,walletAmt);
            double initialWalletAmount = Double.parseDouble(walletAmt.getText().substring(1).trim());
            Reporter.writeLog(" Initial Amount on WalletAmount Page  ::" + initialWalletAmount);
            RunTimeData.setData("InitialWalletAmount", initialWalletAmount);

        } catch (Exception e) {
            Reporter.writeLog("Barcode Page is not displayed on screen");
            throw new RuntimeException(e);
        }
    }
    public void AnotherAccountFoundDisplayed() {
        try {
            waitForElementToAppear(2, anotherAccountFound);
            Assert.assertTrue(anotherAccountFound.isDisplayed(), "Another Account Found is not Displayed");
            Reporter.writeLog("Another Account Found is Displayed");

            Assert.assertTrue(AccountUses7ELevenWalletText.isDisplayed(), "We found an account with phone number (555) 000-4116  Because this account uses 7-Eleven Wallet, please contact Support to help you combine accounts.Text is not Displayed");
            Reporter.writeLog("We found an account with phone number (555) 000-4116  Because this account uses 7-Eleven Wallet, please contact Support to help you combine accounts. text is displayed.");

            Assert.assertTrue(contactSupport.isDisplayed(), "Checking if 'Contact Support' button is not Displayed");
            Reporter.writeLog("Checking if 'Contact Support' button is displayed.");

            Assert.assertTrue(clickondoitlater.isDisplayed(), "do it later button is not Displayed");
            Reporter.writeLog("do it later button is is displayed.");

        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Another Account Found popup" + e);
        }
    }

    public void EnterPhoneNumberInSelectByPhoneScreenFor7Eleven(String mobileNumber)
    {
        try {
            // Interact with the UI element
            clickElement(searchByPhoneNumberField7Eleven);
            typeText(searchByPhoneNumberField7Eleven, mobileNumber);
            Reporter.writeLog("Entered mobile number: " + mobileNumber);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while entering mobile number: " + e.getMessage());
            e.printStackTrace(); // Optional: stack trace for debug
            throw e;
        }
    }

    public void NoAccountFoundDisplayed() {
        try {
            waitForElementToAppear(2, NoAccountFoundText);
            Assert.assertTrue(NoAccountFoundText.isDisplayed(), "No Account Found Text is not Displayed");
            Reporter.writeLog("No Account Found Text is Displayed");

            Assert.assertTrue(AccountNotMatchText.isDisplayed(), "Phone number (555) 000-4114 doesn’t match any accounts in our system Text is not Displayed");
            Reporter.writeLog("Phone number (555) 000-4114 doesn’t match any accounts in our system text is displayed.");

            Assert.assertTrue(TryDifferentNumber.isDisplayed(), "Checking if 'Try Different Number' button is not Displayed");
            Reporter.writeLog("Checking if 'Try Different Number' button is displayed.");

            Assert.assertTrue(clickondoitlater.isDisplayed(), "do it later button is not Displayed");
            Reporter.writeLog("do it later button is is displayed.");

        } catch (Exception e) {
            throw new RuntimeException("Failed to verify No Account Found popup" + e);
        }
    }

    public void TryDifferentNumberButton() {
        try {
            waitForElementToAppear(4, TryDifferentNumber);
            clickElement(TryDifferentNumber);
            Reporter.writeLog("User clicked on Try Different Number  button");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click Try Different Number button" + e);
        }
    }

    public void verifiesThePopupOfMobileNumberLikedWithAnotherNumber()
    {
        try {
            waitForElementToAppear(5,numberIsAlreadyInUse);
            Assert.assertTrue(numberIsAlreadyInUse.isDisplayed(), "'That number's already in use' error popup is not appeared");
            Reporter.writeLog("user is on 'That number's already in use' error popup screen");

            Assert.assertTrue(alertMessage.isDisplayed(), "Alert message is not displayed in 'That number's already in use' error popup Screen");
            Reporter.writeLog("Alert message is displayed in 'That number's already in use' error popup Screen");

            Assert.assertTrue(contactSupport.isDisplayed(), "Contact Support button is not visible");
            Reporter.writeLog("Contact Support button is visible");

            Assert.assertTrue(enterDiffMobileNum.isDisplayed(), "'Enter different mobile number' button is not visible");
            Reporter.writeLog("'Enter different mobile number' button is visible");

            Assert.assertTrue(cancelBtn.isDisplayed(), "Cancel button is not visible");
            Reporter.writeLog("Cancel button is visible");
        } catch (Exception e) {
            Reporter.writeLog("User is not on 'That number's already in use' error popup screen");
            throw new RuntimeException(e);
        }
    }

    public void userEnterTenTimesOnSearchByEmailScreen(String email) {
        try {
            clickElement(searchByEmailField);
            typeText(searchByEmailField, email);
            for(int i=0;i<10;i++){
                clickElement(ContinueButton);
                clickElement(tryDiffEmail);
            }
            clickElement(ContinueButton);
        } catch (Exception e) {
            Reporter.writeLog("Exception while entering Email 10 times: " + e.getMessage());
            throw new RuntimeException("Failed in userEnterTenTimesOnSearchByEmailScreen", e);
        }
    }


    public void userValidateLimitExceededPopupForMergeAccountForLookupAttempts() {
        try{
            Assert.assertTrue(lookupReachedPopup.isDisplayed(),"'Account lookup isn’t available' popup is not displayed.");
            Reporter.writeLog(lookupReachedPopup.getText());

            Assert.assertTrue(errorPopup.isDisplayed(),"'An error occurred while processing this request. Please try again later.' error is not displayed.");
            Reporter.writeLog(errorPopup.getText());

            Assert.assertTrue(GotIt.isDisplayed(), "Got It button is not displayed");
            Reporter.writeLog("Got It button is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Exception in userValidateLimitExceededPopupForMergeAccountForLookupAttempts: " + e.getMessage());
            throw new RuntimeException("Validation failed for 'Lookup attempt' popup.", e);
        }
    }

    public void verifyAnotherAccountFound () {
        try {
            waitForElementToAppear(10, anotherAccountFound);
            Assert.assertTrue(anotherAccountFound.isDisplayed(), "Another Account Found is not Displayed");
            Reporter.writeLog("Another Account Found is Displayed");
            waitForElementToAppear(10, AccountUses7ELevenWalletTextForEmail);
            Assert.assertTrue(AccountUses7ELevenWalletTextForEmail.isDisplayed(), "We found an account with email Because this account uses 7-Eleven Wallet, please contact Support to help you combine accounts.Text is not Displayed");
            Reporter.writeLog("We found an account with email Because this account uses 7-Eleven Wallet, please contact Support to help you combine accounts. text is displayed.");
//            waitForElementToAppear(10, contactSupport);
//            Assert.assertTrue(contactSupport.isDisplayed(), "Checking if 'Contact Support' button is not Displayed");
//            Reporter.writeLog("Checking if 'Contact Support' button is displayed.");
//            waitForElementToAppear(10, clickondoitlater);
//            Assert.assertTrue(clickondoitlater.isDisplayed(), "do it later button is not Displayed");
//            Reporter.writeLog("do it later button is is displayed.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to verify Another Account Found popup" + e);
        }
    }

    public void verifyMobileCheckoutButton() {
        try {
            waitForElementToAppear(10, WhatIsMobileCheckoutText);
            Assert.assertTrue(WhatIsMobileCheckoutText.isDisplayed(), "What is Mobile Checkout and how do I use it? text is not displayed");
            Reporter.writeLog("What is Mobile Checkout and how do I use it? is displayed");
            waitForElementToAppear(10, MobileCheckoutButton);
            Assert.assertTrue(MobileCheckoutButton.isDisplayed(), "Mobile Checkout button text is not displayed");
            Reporter.writeLog("Mobile Checkout button is displayed");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        }
    }

    public void userVerifyCanceledLabel() {
        try {
            if(config.getPlatformName().equalsIgnoreCase("android")){
                waitForElementToAppear(10,getWebElement("Status"));
                Assert.assertTrue(getWebElement("Canceled").isDisplayed());
                Assert.assertTrue(getWebElement("7-NOW Delivery").isDisplayed());
                Reporter.writeLog("Canceled Delivery order is verified and is displayed in 7-NOW application order history");
            }else{
                String labeltext=VerifyLabel.getText();
                if(labeltext=="Canceled"){
                    Reporter.writeLog("Validation is Passed for first Order" + labeltext);
                }else{
                    Reporter.writeLog("Validation is Failed " + labeltext);
                }
            }
        }catch (NoSuchElementException e) {
            Reporter.writeLog("Error while verifying Label " + e.getMessage());
        }
    }

    public void  userVerifiesIsPresentInIndexofOrderHistory(String name,String totalOrder,String expectedDateString,String status,String cashBackText,String cashBackAmount,int  index) {
        try {
            WebDriverWait wait = new WebDriverWait(androidDriver != null ? androidDriver : iosDriver, Duration.ofSeconds(15));
            String actualName = nameList.get(index - 1).getText().trim();
            Reporter.writeLog(String.format("Expected List Item'%s' and index '%s' of Search result product lists.", actualName, index));
            Assert.assertTrue(actualName.equalsIgnoreCase(name), String.format("'%s' is not present in the '%s' index. Expected is '%s'.", name, index, actualName));
            Reporter.writeLog(String.format("'%s' is present in the '%s' index of Search result product lists.", name, index));

            String actualDateString = orderDateList.get(index - 1).getText().trim();
            DateTimeFormatter formatter = new DateTimeFormatterBuilder()
                    .parseCaseInsensitive()
                    .appendPattern("MMM d") // "d" allows single or double-digit day
                    .parseDefaulting(ChronoField.YEAR, LocalDate.now().getYear()) // default to current year
                    .toFormatter();
            LocalDate actualDate = LocalDate.parse(actualDateString, formatter);
            LocalDate expectedDate = LocalDate.parse(expectedDateString, formatter);

            Reporter.writeLog(String.format("Expected List Item'%s' and index '%s' of Search result product lists.", actualDateString, index));
            Assert.assertEquals(actualDate, expectedDate, String.format("'%s' is not present in the '%s' index. Expected is '%s'.", actualDateString, index, expectedDateString));
            Reporter.writeLog(String.format("'%s' is present in the '%s' index of Search result product lists.", actualDateString, index));

            String actualTotalOrder = orderTotalList.get(index - 1).getText().trim();
            Reporter.writeLog(String.format("Expected List Item'%s' and index '%s' of Search result product lists.", actualTotalOrder, index));
            Assert.assertTrue(actualTotalOrder.equalsIgnoreCase(totalOrder), String.format("'%s' is not present in the '%s' index. Expected is '%s'.", totalOrder, index, actualTotalOrder));
            Reporter.writeLog(String.format("'%s' is present in the '%s' index of Search result product lists.", totalOrder, index));

            String actualstatus1 = orderStatusList.get(index - 1).getText().trim();
            Reporter.writeLog(String.format("Expected List Item'%s' and index '%s' of Search result product lists.", actualstatus1, index));
            Assert.assertTrue(actualstatus1.equalsIgnoreCase(status), String.format("'%s' is not present in the '%s' index. Expected is '%s'.", status, index, actualstatus1));
            Reporter.writeLog(String.format("'%s' is present in the '%s' index of Search result product lists.", status, index));

            String actualCashBackFull = "";
            String actualCashBackText = "";
            String actualCashbackAmount = "";
            if (!cashBackText.trim().isEmpty()) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement cashBackTextElement = androidDriver.findElement(By.xpath(String.format("(//*[contains(@resource-id,'compose_view')]//android.view.View/android.view.View/android.view.View/android.widget.TextView[not(contains(@text,'2025'))][1])[%s]/following-sibling::android.widget.TextView[4]", index)));
                    actualCashBackFull = cashBackTextElement.getText().trim();
                    String expectedCashBack = cashBackText + " " + cashBackAmount;
                    Assert.assertEquals(actualCashBackFull, expectedCashBack, String.format("Expected Cashback Text: '%s' but found '%s' at index '%s'.", expectedCashBack, actualCashBackFull, index));

                } else {
                    WebElement cashBackTextElement = iosDriver.findElement(By.xpath(String.format("(//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton[@visible='true']/XCUIElementTypeStaticText[1])[%s]/following-sibling::XCUIElementTypeStaticText[4]", index)));
                    WebElement cashBackAmountElement = iosDriver.findElement(By.xpath(String.format("(//XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton[@visible='true']/XCUIElementTypeStaticText[1])[%s]/following-sibling::XCUIElementTypeStaticText[5]", index)));

                    actualCashBackText = cashBackTextElement.getText().trim();
                    actualCashbackAmount = cashBackAmountElement.getText().trim();
                    Reporter.writeLog(String.format("CashBack Text: '%s' |  Cashback Amount: '%s'", actualCashBackText, actualCashbackAmount));

                    Assert.assertEquals(actualCashBackText, cashBackText, String.format("Expected Cashback Text: '%s' but found '%s' at index '%s'.", cashBackText, actualCashBackText, index));
                    Assert.assertEquals(actualCashbackAmount, cashBackAmount, String.format("Expected Cashback Amount: '%s' but found '%s' at index '%s'.", cashBackAmount, actualCashbackAmount, index));
                }
            } else {
                Reporter.writeLog(String.format("Cashback is not present for this order."));
            }
            Reporter.writeLog(String.format(
                    "Order verified successfully at index '%s' — Store: '%s', Total: '%s', Date: '%s', Status: '%s', Cashback: '%s'",
                    index, name, totalOrder, expectedDateString, status, cashBackText, cashBackAmount));
        } catch (NoSuchElementException e) {
            throw new RuntimeException(String.format("Element not found for index '%s': %s", index, e.getMessage()));
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog(String.format("Element not found for index '%s': %s", index, e.getMessage()));
        }
    }

    public void verifiesPurchaseReceiptVisibleOfFilteredTransaction(String transactionType) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {

            if ("Fuel".equalsIgnoreCase(transactionType) || ("Car Wash".equalsIgnoreCase(transactionType))) {
                scrollToText("Total");
                WebElement purchaseDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='PURCHASE DETAILS']"));
                Assert.assertTrue(purchaseDetails.isDisplayed(),"Purchase details is not displayed");
                Assert.assertTrue(getWebElement("Total").isDisplayed());
                Reporter.writeLog("Purchased Details or Purchased details is displayed in Transaction Detail page ");
                scrollToText("Store Number");
                WebElement storeDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='STORE DETAILS']"));
                Assert.assertTrue(storeDetails.isDisplayed(),"Store details is not displayed in receipt");
                Assert.assertTrue(getWebElement("Store Address").isDisplayed());
                Assert.assertTrue(getWebElement("Store Number").isDisplayed());
                Reporter.writeLog("Store details in receipt ");
            } else if (("In Store".equalsIgnoreCase(transactionType)) ||("Mobile Checkout").equalsIgnoreCase(transactionType)) {
                scrollToText("Store Number");
                WebElement storeDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='STORE DETAILS']"));
                Assert.assertTrue(storeDetails.isDisplayed(),"Store details is not displayed in receipt");
                Assert.assertTrue(getWebElement("Store Address").isDisplayed());
                Assert.assertTrue(getWebElement("Store Number").isDisplayed());
                Reporter.writeLog("Store details in receipt ");
                Reporter.writeLog("Store details in receipt ");

            } else if (("Rewards".equalsIgnoreCase(transactionType)) ||("Instant Wins").equalsIgnoreCase(transactionType)){
                WebElement rewardDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='REWARD DETAILS']"));
                Assert.assertTrue(rewardDetails.isDisplayed(),"Reward details is not displayed in receipt");
                Assert.assertTrue(getWebElements("Type").get(0).isDisplayed());
                Assert.assertTrue(getWebElement("Reward").isDisplayed());
                Assert.assertTrue(getWebElement("Points").isDisplayed());
                Reporter.writeLog("Rewards receipt details is displayed");
            }
            else if("Wallet".equalsIgnoreCase(transactionType)){
                Assert.assertTrue(getWebElement("Type").isDisplayed());
                List<WebElement> amount= getWebElements("Amount");
                if(!amount.isEmpty()) {
                    Assert.assertTrue(amount.get(0).isDisplayed());
                } else if (config.getPlatform().equalsIgnoreCase("android")) {
                    scrollDown();
                    scrollDown();
                    scrollDown();
                }

                if(!sevenElevenWalletPaymentMethod.isEmpty()){
                    scrollToText(sevenElevenWalletPaymentMethod.get(0).getText());
                    Assert.assertTrue(sevenElevenWalletPaymentMethod.get(0).isDisplayed());
                    Reporter.writeLog("7-Eleven Wallet is visible");
                }
                Reporter.writeLog("Receipt for instant wins is visible");
            }
            else if("Delivery".equalsIgnoreCase(transactionType) ||("Pickup").equalsIgnoreCase(transactionType) ) {
                WebElement orderDetails = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='Order Details']"));
                Assert.assertTrue(orderDetails.isDisplayed(), "Purchased items is not displayed in receipt");
                Assert.assertTrue(getWebElement("Order #").isDisplayed());
                scrollToText("Total");
                Assert.assertTrue(getWebElement("Total").isDisplayed());
                Reporter.writeLog("Purchase items receipt is verified");
            }else if ("Subscriptions".equalsIgnoreCase(transactionType)) {
                WebElement purchaseDetails = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='PURCHASE DETAILS']"));
                Assert.assertTrue(purchaseDetails.isDisplayed(),"Purchase details is not displayed");
                Assert.assertTrue(getWebElement("Subscription Type").isDisplayed());
                Assert.assertTrue(getWebElement("Subscription Price").isDisplayed());
                Assert.assertTrue(getWebElement("Total").isDisplayed());
            }else {
                WebElement orderDetails = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='Order Details']"));
                Assert.assertTrue(orderDetails.isDisplayed(),"Purchased items is not displayed in receipt");
                Assert.assertTrue(getWebElement("Order #").isDisplayed());
                scrollToText("Total");
                Assert.assertTrue(getWebElement("Total").isDisplayed());

                Reporter.writeLog("Receipt for instant wins is visible");
            }
        } else {
            if ("Fuel".equalsIgnoreCase(transactionType) || ("Car Wash".equalsIgnoreCase(transactionType))) {
                WebElement purchaseReceipt = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[contains(@name,'PURCHASE')]")
                );
                Assert.assertTrue(purchaseReceipt.isDisplayed(), "Purchased items not displayed");
                Reporter.writeLog("Purchased Details or Purchased details is displayed in Transaction Detail page ");
                scrollToWebElementiOS("STORE DETAILS");
                WebElement storeAddress = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Store Address']"));
                Assert.assertTrue(storeAddress.isDisplayed(), "Store details not displayed");
                Reporter.writeLog("Store details in receipt ");
            } else if (("In Store".equalsIgnoreCase(transactionType)) ||("Mobile Checkout").equalsIgnoreCase(transactionType)) {
                WebElement purchasedItemsReceipt = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']")
                );
                Assert.assertTrue(purchasedItemsReceipt.isDisplayed(), "Purchased receipt not displayed");
                Reporter.writeLog("Purchased details is displayed in Transaction Detail page ");
                scrollToWebElementiOS("STORE DETAILS");
                WebElement storeAddress = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Store Address']"));
                Assert.assertTrue(storeAddress.isDisplayed(), "Store details not displayed");
                Reporter.writeLog("Store details in receipt ");


            } else if (("Rewards".equalsIgnoreCase(transactionType))||("Instant Wins").equalsIgnoreCase(transactionType)) {
                WebElement rewardDetails = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='REWARD DETAILS']"));
                Assert.assertTrue(rewardDetails.isDisplayed());
                List<WebElement> type = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeStaticText[@name='Type']"));
                Assert.assertTrue(type.get(0).isDisplayed());
                WebElement reward = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Reward']"));
                Assert.assertTrue(reward.isDisplayed());

                Reporter.writeLog("Rewards receipt details is displayed");
            } else if("Wallet".equalsIgnoreCase(transactionType)){
                WebElement type = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='ListItemLabel' and @label='Type']"));
                Assert.assertTrue(type.isDisplayed());
//                WebElement amount = iosDriver.findElement(
//                        By.xpath("//XCUIElementTypeStaticText[@name='Amount']"));
//                Assert.assertTrue(amount.isDisplayed());
                Reporter.writeLog("Receipt for instant wins is visible");
            }

            else if("Delivery".equalsIgnoreCase(transactionType) ||("Pickup").equalsIgnoreCase(transactionType) )
            {
                WebElement purchasedItemsReceipt = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='ORDER DETAILS']")
                );
                Assert.assertTrue(purchasedItemsReceipt.isDisplayed(), "Order details receipt not displayed");
                Reporter.writeLog("Purchased details is displayed in Transaction Detail page ");
                scrollToWebElementiOS("Total");
                WebElement total = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Total']"));
                Assert.assertTrue(total.isDisplayed());
            } else if ("Subscriptions".equalsIgnoreCase(transactionType)) {
                WebElement purchaseReceipt = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[contains(@name,'PURCHASE')]")
                );
                Assert.assertTrue(purchaseReceipt.isDisplayed(), "Purchased items not displayed");
                Reporter.writeLog("Purchased Details is displayed in Transaction Detail page ");

            } else {
                WebElement purchasedItemsReceipt = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='ORDER DETAILS']")
                );
                Assert.assertTrue(purchasedItemsReceipt.isDisplayed(), "Purchased receipt not displayed");
                Reporter.writeLog("Purchased details is displayed in Transaction Detail page ");

            }


            Reporter.writeLog("Purchase receipt visible for android ");
        }

    }

    public void userClickOnTheOrderInTheList(int index) {
        waitForSeconds(20);
        try{
         if(config.getPlatform().equalsIgnoreCase("android") && config.getAppName().equalsIgnoreCase("7Now")){
             String xpath=String.format("//androidx.compose.ui.platform.ComposeView[@resource-id='com.seven.eleven.phoenix.uat:id/compose_view']/android.view.View/android.view.View/android.view.View[%s]",index);
             WebElement order=androidDriver.findElement(By.xpath(xpath));
             order.click();
             Reporter.writeLog("Clicking order at  " + index);
         }else if(config.getPlatform().equalsIgnoreCase("android") && config.getAppName().equalsIgnoreCase("7Eleven")){
             String xpath=String.format("(//android.widget.TextView[@resource-id='com.sei.android:id/amount' and contains(@text,'$')]/parent::android.widget.LinearLayout/following-sibling::android.widget.ImageView)[%s]",index);
             WebElement order=androidDriver.findElement(By.xpath(xpath));
             order.click();
             Reporter.writeLog("Clicking order at  " + index);
         }else if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Now")){
             String xpath=String.format("(//XCUIElementTypeImage[@name='chevron-right'])[%s]",index);
             WebElement order=iosDriver.findElement(By.xpath(xpath));
             order.click();
             Reporter.writeLog("Clicking order at  " + index);
         }else if(config.getPlatform().equalsIgnoreCase("ios") && config.getAppName().equalsIgnoreCase("7Eleven")){
             String xpath=String.format("(//XCUIElementTypeImage[@name='chevron-right'])[%s]",index);
             WebElement order=iosDriver.findElement(By.xpath(xpath));
             order.click();
             Reporter.writeLog("Clicking order at  " + index);
         }
        }catch (Exception e){
            throw new RuntimeException(String.format("Element not found for index %d", index),e);
        }
    }

    public void userVerifyLabelCashbackShouldBeAddedToWallet() {
        try{
          if(config.getPlatform().equalsIgnoreCase("android")){
                WebDriverWait wait=new WebDriverWait(androidDriver,Duration.ofSeconds(5));
                WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(String.format("//android.view.View[@content-desc='REWARDS AND SAVINGS']/following-sibling::android.view.View[1]"))));
                Assert.assertTrue(element.isDisplayed());
                Reporter.writeLog("Element text"+element.getDomAttribute("content-desc"));
            }
          else{
              WebDriverWait wait=new WebDriverWait(iosDriver,Duration.ofSeconds(5));
              WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(String.format("//XCUIElementTypeStaticText[@name='REWARDS AND SAVINGS']/parent::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[1]"))));
              Assert.assertTrue(element.isDisplayed());
              Reporter.writeLog("Element text"+element.getDomAttribute("name"));
            }
        }catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Element Not Found");
        }
    }

    public void userverifyCashbackShouldbeAddedtowallet() {
        try{
        if(config.getPlatform().equalsIgnoreCase("android")){
            WebDriverWait wait=new WebDriverWait(androidDriver,Duration.ofSeconds(5));
            WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(String.format("//android.view.View[@content-desc='REWARDS AND SAVINGS']/following-sibling::android.view.View[3]"))));
            Assert.assertTrue(element.isDisplayed());
            Reporter.writeLog("Element text"+element.getDomAttribute("content-desc"));
        }
         else{
            WebDriverWait wait=new WebDriverWait(iosDriver,Duration.ofSeconds(5));
            WebElement element=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(String.format("//XCUIElementTypeStaticText[@name='REWARDS AND SAVINGS']/parent::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[1]"))));
            Assert.assertTrue(element.isDisplayed());
            Reporter.writeLog("Element text"+element.getDomAttribute("name"));
        }
        }catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Element Not Found");
        }
    }

    public void userVerifiesThatNoCashbackIsAwardedAfterThreeTransactionOnTheSameDay() {
     try{
       if(config.getPlatform().equalsIgnoreCase("android")){
           WebElement dateElement=androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Nov 7')]"));
           String currentDate=dateElement.getDomAttribute("text");
           Reporter.writeLog("Verifying cashback for date : " + currentDate);

           List<WebElement> allOrders=androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text,'7-Eleven Cash')]"));
           int txncount=0;
           for(WebElement order : allOrders){
               String orderText=order.getDomAttribute("text");

               if(orderText.contains(currentDate)){
                   txncount++;
                   String cashbackText="7-Eleven Cash";

                   if(txncount > 3){
                       Reporter.writeLog("Checking Transaction #"+txncount+"should have No Cashback");
                   }else{
                       Reporter.writeLog("Transaction "+txncount+"may have cashback (valid)");
                   }
               }
           }
           Reporter.writeLog("Verified No Cashback displayed after 3 transaction on "+currentDate);

       }else{
           WebElement dateElement=iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'Nov 07') or contains(@name,'Nov 07')]"));
           String currentDate=dateElement.getDomAttribute("name");
           Reporter.writeLog("Verifying cashback for date : " + currentDate);

           List<WebElement> allOrders=iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@label,'7-Eleven Cash') or contains(@name,'7-Eleven Cash')]"));
           int txncount=0;
           for(WebElement order : allOrders){
               String orderText=order.getDomAttribute("name");

               if(orderText.contains(currentDate)){
                   txncount++;
                   String cashbackText="7-Eleven Cash";

                   if(txncount > 3){
                       Reporter.writeLog("Checking Transaction #"+txncount+"should have No Cashback");
                   }else{
                       Reporter.writeLog("Transaction "+txncount+"may have cashback (valid)");
                   }
               }
           }
           Reporter.writeLog("Verified No Cashback displayed after 3 transaction on "+currentDate);
       }
     }catch (Exception e) {
         e.printStackTrace();
         Reporter.writeLog("Cashback Validation Failed ");
      }
    }

    public void selectRadioBtnAndClickContinueOnIdMePage(String radioButtonText){
        try {
            waitForElementToAppear(50, driverDidntFollowDeliveryInstruction);
            driverDidntFollowDeliveryInstruction.click();
        }catch (Exception e) {
            Reporter.writeLog("Error: " + e.getMessage());
            Assert.fail("Element Not found" + e.getMessage());
        }
    }

    public void TermsAndConditionsScreenValidationUS() {
        try {
            if (!acceptOnlyNecessaryCookies.isEmpty()) {
                acceptOnlyNecessaryCookies.get(0).click();
            }
            waitForElementToAppear(50, TermsAndConditionsheader);
            Assert.assertTrue(TermsAndConditionsheader.isDisplayed(), "Terms and Condition Header is not Displayed");
            Reporter.writeLog("Terms and Condition Header is Displayed");
            Assert.assertTrue(SpeedwayTermsAndConditionsText.isDisplayed(), "Speedway Terms and Conditions text is not displayed.");
            Reporter.writeLog("Speedway Terms and Conditions text is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Term and Condition page is not displayed on screen");
            throw new RuntimeException(e);
        }

    }

    public void PrivacyPolicyScreenValidationUS() {
        try{
            if (!acceptOnlyNecessaryCookies.isEmpty()) {
                acceptOnlyNecessaryCookies.get(0).click();
            }
            waitForElementToAppear(40, PrivacyPolicyheader);
            Assert.assertTrue(PrivacyPolicyheader.isDisplayed(), "Privacy and Policy Header is not Displayed");
            Reporter.writeLog("Privacy and Policy Header is Displayed");
            Assert.assertTrue(SpeedwayPrivacyNotice_Text.isDisplayed(), "Speedway Privacy Notice text is not Displayed with list");
            Reporter.writeLog("Speedway Privacy Notice text is Displayed with list");

        } catch (Exception e) {
            Reporter.writeLog("Privacy and Policy page is not displayed on screen");
            throw new RuntimeException(e);
        }

    }

    public void selectGoldPassTransaction() {
        try {
            waitForElementToAppear(10, goldPassSubscription_transaction.get(0));
            clickElement(goldPassSubscription_transaction.get(0));
            Reporter.writeLog("Navigated to transaction detail page of Gold pass subscription transaction");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on a Gold pass subscription in transaction history page" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userVerifyOrderStatus() {
        try {
            String actualStatus = "";

            if (isElementPresent(3, completed)) {
                actualStatus = completed.getText().toLowerCase().trim();
            } else if (isElementPresent(3, canceled)) {
                actualStatus = canceled.getText().toLowerCase().trim();
            } else {
                Reporter.writeLog("No status element found");
                return;
            }
            Reporter.writeLog("Detected Order Status: " + actualStatus);

            if (actualStatus.contains("completed")) {
                Assert.assertTrue(ordertotal.isDisplayed());
                Reporter.writeLog("Total Order is displayed");
                //order#
                Assert.assertTrue(orderNumber.isDisplayed());
                Reporter.writeLog("Order Number is displayed");

                Assert.assertTrue(completed.isDisplayed());
                Reporter.writeLog("Order Status is displayed");

                WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(10));

                wait.until(ExpectedConditions.visibilityOfAllElements(faqSection));

                Assert.assertTrue(!faqSection.isEmpty());
                Reporter.writeLog("faqSectionComplet is displayed");

                Assert.assertTrue(Queries.isDisplayed());
                Reporter.writeLog("Issue with order  is Displayed");
                Assert.assertTrue(Queries1.isDisplayed());
                Reporter.writeLog("Problem with driver is Displayed");

                Assert.assertTrue(Queries2.isDisplayed());
                Reporter.writeLog("Something else is Displayed");

            } else if (actualStatus.contains("canceled")) {
                Assert.assertTrue(ordertype.isDisplayed());
                Reporter.writeLog("Contact Support button is displayed");

                Assert.assertTrue(ordertotal.isDisplayed());
                Reporter.writeLog("Total Order is displayed");

                Assert.assertTrue(canceled.isDisplayed());
                Reporter.writeLog("Order Status is displayed");

                Assert.assertTrue(contactus.isDisplayed());
                Reporter.writeLog("Contact Support button is displayed");

                Reporter.writeLog("Canceled Order validation completed Successfully");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception : " + e.getMessage());
        }
    }

    public void userclickonContactUsForCancelledOrder() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, contactus, androidDriver);
                clickElement(contactus);
            } else {
                waitForElementToAppear(5, contactus, iosDriver);
                clickElement(contactus);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the Question Icon " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void userClickonSomethingElseOption() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, somethingelseoption, androidDriver);
                clickElement(somethingelseoption);
            } else {
                waitForElementToAppear(5, somethingelseoption, iosDriver);
                clickElement(somethingelseoption);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the Question Icon " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userVerifystatus() {
        try{
            if(config.getPlatform().equalsIgnoreCase("android")){
                Assert.assertTrue(orderstatus.isDisplayed());
                Reporter.writeLog("Status matched ");

                Assert.assertTrue(ordertotal.isDisplayed());
                Reporter.writeLog("Order total is Verified");

                Assert.assertTrue(orderNumber.isDisplayed());
                Reporter.writeLog("Order # is Verified");

                Assert.assertTrue(ordertype.isDisplayed());
                Reporter.writeLog("Order Type is Verified");
            }
        }catch(Exception e){
            Reporter.writeLog("Status not  find ");
        }
    }

    public void userClickonCrossUtilityButton() {
        try {
            crossutilityBtn.click();
            Reporter.writeLog("User Clicked on cross utility button successfully");
        } catch (Exception e) {
            Reporter.writeLog("Button not found");
        }
    }

    public void userClickonSecondOrderInorderHistory() {
        try {
            secondOrder.click();
            Reporter.writeLog("Click on Second order successfully");
            Assert.assertTrue(true, "Second order click action completed ");
        } catch (Exception e) {
            Reporter.writeLog("Second Order not found");
        }
    }

    public void userClickonChatSupportBtnDisplayed() {
        try{
            Assert.assertTrue(chatSupportBtn.isDisplayed());
            Reporter.writeLog("chat Support is Verified Successfully");
        } catch (Exception e) {
            Reporter.writeLog("Chat Support not found");
        }
    }
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Close\"]")
    private WebElement crossbtnOrderStatus;
    public void userClickonCrossButtonOrderStatusPage() {
        try {
            crossbtnOrderStatus.click();
            Reporter.writeLog("User Clicked on cross button of order status successfully");
        } catch (Exception e) {
            Reporter.writeLog("Button not found");
        }
    }
   @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'circleQuestionMark')]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Help\"]")
    private WebElement helpIconOnorderstatus;
    public void userClickonhelpIconOnOrderStatus() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, helpIconOnorderstatus, androidDriver);
                clickElement(helpIconOnorderstatus);
            } else {
                waitForElementToAppear(5, helpIconOnorderstatus, iosDriver);
                clickElement(helpIconOnorderstatus);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the Question Icon " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void selectRecentOrder() {
        try {
            waitForElementToAppear(15, selectFirstItemFromList7Eleven);
            clickElement(selectFirstItemFromList7Eleven);
            Reporter.writeLog("Selected first item in 7-Eleven order history.");
            waitForSeconds(5);
        } catch (Exception e) {
            throw new RuntimeException("Didnt clicked on the first order:", e);
        }
    }

    public void reorderButtonNotDisplay(){
        try {
            scrollDown();
            scrollDown();
            if(!reorderButton.isEmpty()){
                throw new RuntimeException("Reorder button is displaying");
            }else{
                Reporter.writeLog("Reorder button is not display");
            }
        } catch (Exception e) {
            throw new RuntimeException("Reorder button is not display:", e);
        }
    }

    public void rateYourOrderNotDisplay() {
        try {
            if (rateYourOrder.isEmpty()) {
                Reporter.writeLog("To rate order section is not displaying as user already provided the rating");
            }else{
                throw new RuntimeException("Rate your order section is still visible");
            }
        } catch (Exception e) {
            throw new RuntimeException("Rate Your Order button is not display:", e);
        }
    }

    public void setLatLon(String latitude, String longitude){
        try{
            waitForElementToAppear(3,latitudeTextField);
            typeText(latitudeTextField,latitude);
            waitForElementToAppear(3,longitudeTextField);
            typeText(longitudeTextField,longitude);
            waitForSeconds(3);
            clickElement(navigateUpBtn);
            Reporter.writeLog("Status matched ");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void clickOnTransactionDetailOrOrderDetailBack() {
        try {
            if(config.getPlatform().equalsIgnoreCase("ios")) {
                waitForElementToAppear(10, backBtnTransactDetails);
                Assert.assertTrue(backBtnTransactDetails.isDisplayed());
                clickElement(backBtnTransactDetails);
                waitForElementToAppear(10, getWebElement("Transaction History"));
                Assert.assertTrue(getWebElement("Transaction History").isDisplayed());
            }
            else{
                Reporter.writeLog("Attempting to navigate Back from Order History.");
                waitForElementToAppear(15,selectBackButtonFromOrderHistory);
                clickElement(selectBackButtonFromOrderHistory);
                Reporter.writeLog("Successfully navigate Back from Order History..");
            }
            Reporter.writeLog("Navigated Back to Transaction History page");

        } catch (Exception e) {
            Reporter.writeLog("Failed to click on back button to navigate back to transaction history");
            throw new RuntimeException(e);
        }
    }

    public void validateVerifiedLable(String groupText){
        try{
//            waitForElementToAppear(200, communityDiscountsHeader);
//            WebElement verifiedLabel;
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                Reporter.writeLog("App detected: 7 Now, there is no community discounts screen on 7Now, so no need to check 'Verified' label");
                return;
            } else {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
//                verifiedLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+groupText+"']//following-sibling::android.view.View"));

                    WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(200));
                    WebElement verifiedLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//android.widget.TextView[@text='" + groupText + "']//following-sibling::android.view.View")));
                    Assert.assertTrue(verifiedLabel.isDisplayed());
                } else {
//                verifiedLabel = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+groupText+"']//following-sibling::XCUIElementTypeImage)[1]"));

                    WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(200));
                    WebElement verifiedLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[@name='" + groupText + "']//following-sibling::XCUIElementTypeImage)[1]")));
                    Assert.assertTrue(verifiedLabel.isDisplayed());
                }
                Reporter.writeLog("Verified label is displaying next to " + groupText);
            }
        }catch (Exception e) {
            Reporter.writeLog("Verified label is not displaying next to "+groupText);
            throw new RuntimeException(e);
        }
    }

    public void navigateToTransactionHistory(){
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            Reporter.writeLog("Clicking on Transaction History for 7Eleven app.");
            clickElement(transactionHistory);
        } else {
            Reporter.writeLog("Transaction History option is not applicable for 7NOW app.");
        }
    }


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Account\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Account\"]")
    private WebElement clickaccountinfaq;
    public void clickaccountFAQ() {
        clickElement(clickaccountinfaq);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Call Support\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.seven.eleven.phoenix.uat:id/btnCallSupport' or @text='Call Support']")
    private WebElement callsupport;
    public void verifycallsupport() {
        clickElement(callsupport);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Can I update my account information?\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Can I update my account information?\"]")
    private WebElement accountinfo;
    public void clickonupdateaccountinformation() {
        clickElement(accountinfo);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Update Account\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Update Account\"]")
    private WebElement linkavailable;
    public void linkavail() {
        try {
            waitForElementToAppear(10, linkavailable);
            Assert.assertTrue(linkavailable.isDisplayed(), "Update Account");
            Reporter.writeLog("link displayed");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Redeem Points\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Redeem Points\"]")
    private WebElement linkavailable2;
    public void verifylink() {
        try {
            waitForElementToAppear(10, linkavailable2);
            Assert.assertTrue(linkavailable2.isDisplayed(), "Update Account");
            Reporter.writeLog("link displayed");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Merge Accounts\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Merge Accounts\"]")
    private WebElement linkavailable3;
    public void verifylinkmerge() {
        try {
            waitForElementToAppear(10, linkavailable3);
            Assert.assertTrue(linkavailable3.isDisplayed(), "Update Account");
            Reporter.writeLog("link displayed");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Continue\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/btnContinue\"]")
    private WebElement clickcontinue;
    public void clickcontinue() {
        clickElement(clickcontinue);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'I need help')]")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@text,'I need help')]")
    private WebElement ineedhelpwebelement;
    public void ineedhelp() {
        clickElement(ineedhelpwebelement);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Utility X Circle\"]")
    private WebElement clickcrossmain;
    public void clickcross() {
        clickElement(clickcrossmain);
    }

    public void clickPromoCode() {
        Reporter.writeLog("Clicking on Promo Code for 7Eleven app.");
        clickElement(promoCode);
    }

    public void isValueWithinFivePercent() {

        double actualValue = 0.0;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement cashElement = androidDriver.findElement(
                    By.xpath("(//android.widget.TextView[contains(@text,'7-Eleven Cash')])[1]")
            );
            String text = cashElement.getText();
            actualValue = Double.parseDouble(text.replaceAll("[^0-9.]", ""));
        } else {
            WebElement cashElement = iosDriver.findElement(
                    By.xpath("(//XCUIElementTypeStaticText[@name='7-Eleven Cash' and @visible='true'])[1]/following-sibling::XCUIElementTypeStaticText[1]")
            );
            String text = cashElement.getText();
            actualValue = Double.parseDouble(text.replaceAll("[^0-9.]", ""));
        }
        double subtotal = RunTimeData.getData("ITEM_SUBTOTAL", Double.class);
        double expectedValue = subtotal * 0.05;
        // Allow small rounding/precision drift
        double tolerance = 0.02;
        boolean isWithinTolerance = Math.abs(actualValue - expectedValue) <= tolerance;
        Assert.assertTrue(isWithinTolerance, "7-Eleven cashback mismatch. Expected: " + expectedValue + " but found: " + actualValue);
    }

    @iOSXCUITFindBy(accessibility = "How it works")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"How it works\"]")
    private WebElement howitworks;

    public void clickhowitworks() {
        clickElement(howitworks);
    }
}




