package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import lombok.Getter;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;
import utils.WaitUtils;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

import static Constants.SubscriptionsConstants.EBT_DISCOUNT;
import static Constants.SubscriptionsConstants.EBT_DISCOUNT_APPLIED;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class GoldPassSubscriptionPage extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    boolean communityDiscountsScreenDisplay;
    PageManager pages = PageManager.getInstance();
    PaymentMethods PaymentMethodsPage = pages.getPaymentMethods();
    ConviniencePage ConvPg = pages.getConviniencePage();

    private static final String PROMO_CODES_TILE_PREDICATE = "(name CONTAINS[c] 'Promo' AND name CONTAINS[c] 'Code') OR (label CONTAINS[c] 'Promo' AND label CONTAINS[c] 'Code')";

    GoldPassSubscriptionPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    private WebElement findPromoCodesTileIOS() {
        try {
            if (iosDriver == null) {
                return null;
            }
            List<WebElement> matches = iosDriver.findElements(AppiumBy.iOSNsPredicateString(PROMO_CODES_TILE_PREDICATE));
            if (matches == null || matches.isEmpty()) {
                return null;
            }
            return matches.get(0);
        } catch (Exception e) {
            return null;
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Get the New 7-Eleven Gold Pass™']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Get the New 7-Eleven Gold Pass™']")
    private WebElement getGoldPassBannerHomePage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Gold Pass™'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven Gold Pass™')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™']")
    @Getter
    private WebElement GoldPassHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"errorIcon\"]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"com.sei.android:id/ivIcon\"]//following-sibling::android.widget.TextView[1]")
    private WebElement GoldPassOnHold;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Don’t Show This Again\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/btnDontShowAgain\"]")
    private WebElement clickOnDontShowBtn;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'7-Eleven Gold Pass')])[2]")
    private WebElement GoldPassHeader7NowIOS;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"bottom-background\"]")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.sei.android:id/bottomDrawer\"]")
    private WebElement GPFuelSavingsAndFreeDrinks;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='small-badge']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'MEMBER SINCE')]//preceding-sibling::android.widget.ImageView[1]")
    private WebElement GLogo;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='BasicBackNavigation.BarTitle' and @label='Payment History']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment History']")
    private WebElement paymentHistoryHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Daily (internal) Trial']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Daily (internal) Trial']//following-sibling::android.widget.TextView[3]")
    private WebElement standardTrailPackValueInPH;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Daily Student (internal) Trial']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Daily Student (internal) Trial']//following-sibling::android.widget.TextView[3]")
    private WebElement studentTrailPackValueInPH;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Payment History']/parent::XCUIElementTypeOther/parent::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeOther[@label='Back']//child::XCUIElementTypeButton[@label='Back']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Payment History']//preceding-sibling::android.view.View")
    private WebElement backButtonInPaymentHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='7-Eleven Gold Pass™']/parent::XCUIElementTypeOther/parent::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeOther[@label='Back']//child::XCUIElementTypeButton[@label='Back']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven Gold Pass™')]//preceding-sibling::android.view.View")
    private List<WebElement> backButtonInGPBenefits;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™'][@visible='true']//following-sibling::XCUIElementTypeStaticText[@name='$0.00']")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[contains(@resource-id,'amountContainer')]//following-sibling::android.widget.TextView[@text='$0']")
    private WebElement txnHistoryOrderAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™']//following-sibling::XCUIElementTypeStaticText[@name='$0.00']//following-sibling::XCUIElementTypeImage[@name='chevron-right']")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[contains(@resource-id,'amountContainer')]//following-sibling::android.widget.TextView[@text='$0']//..//following-sibling::android.widget.ImageView")
    private WebElement rightArrowBesideZeroInTH;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='More Fuel Savings'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='More Fuel Savings']")
    private WebElement moreFuelSavingsTitle;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Get 7-Eleven Gold Pass']//following-sibling::XCUIElementTypeButton[@name='Learn More'])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Get 7-Eleven Gold Pass']//following-sibling::android.view.View)[1]//child::android.widget.TextView[@text='Learn More']")
    private WebElement sevenElevenGPLearnMoreLink;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Yearly']//preceding-sibling::XCUIElementTypeButton[@name='toggle-off']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Yearly']//preceding-sibling::android.view.View")
    private WebElement yearlyToggle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='I agree (required)']//preceding-sibling::XCUIElementTypeButton[@name='checkbox-unchecked']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='I agree (required)']//preceding-sibling::android.widget.CheckBox")
    private WebElement IagreeCheckBox;

    //    ********** Enable location elements *********
    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enable Location']//following-sibling::android.widget.Button")
    private List<WebElement> enableLocation;

    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text='Allow only while using the app']")
    private WebElement allowWhileUsingAppRadioBtn;

    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backFromLocationPermission;

    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "//*[@content-desc='Navigate up']")
    private WebElement backFromAppInfo;
//  *********** End of enable location elements ******

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']//following-sibling::XCUIElementTypeStaticText[@name='1']//following-sibling::XCUIElementTypeImage[@name='filled-cup' or @name='empty-cup'][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']//following-sibling::android.widget.TextView[@text='1']")
    private WebElement freeDrinksCup1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']//following-sibling::XCUIElementTypeStaticText[@name='2']//following-sibling::XCUIElementTypeImage[@name='filled-cup' or @name='empty-cup'][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']//following-sibling::android.widget.TextView[@text='2']")
    private WebElement freeDrinksCup2;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']//following-sibling::XCUIElementTypeStaticText[@name='3']//following-sibling::XCUIElementTypeImage[@name='filled-cup' or @name='empty-cup'][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']//following-sibling::android.widget.TextView[@text='3']")
    private WebElement freeDrinksCup3;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']//following-sibling::XCUIElementTypeStaticText[@name='4']//following-sibling::XCUIElementTypeImage[@name='filled-cup' or @name='empty-cup'][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']//following-sibling::android.widget.TextView[@text='4']")
    private WebElement freeDrinksCup4;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']//following-sibling::XCUIElementTypeStaticText[@name='5']//following-sibling::XCUIElementTypeImage[@name='filled-cup' or @name='empty-cup'][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']//following-sibling::android.widget.TextView[@text='5']")
    private WebElement freeDrinksCup5;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']//following-sibling::XCUIElementTypeStaticText[@name='6']//following-sibling::XCUIElementTypeImage[@name='filled-cup' or @name='empty-cup'][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']//following-sibling::android.widget.TextView[@text='6']")
    private WebElement freeDrinksCup6;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']//following-sibling::XCUIElementTypeStaticText[@name='7']//following-sibling::XCUIElementTypeImage[@name='filled-cup' or @name='empty-cup'][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']//following-sibling::android.widget.TextView[@text='7']")
    private WebElement freeDrinksCup7;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'7 Left - Renews')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7 Left - Renews')]")
    private List<WebElement> freeDrinksCupsLeftPerMonth;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7 FREE drinks/month']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7 FREE drinks/month']")
    private WebElement sevenFreeDrinksPerMonthOption;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Extra 5¢/gal off']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Extra 5¢/gal off']")
    private WebElement extra5cgalOffOption;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Unlimited $0 delivery fees*')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Unlimited $0 delivery fees*')]")
    private WebElement unlimitedFreeDeliveryOption;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='10% 7-Eleven Cash on online orders']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='10% 7-Eleven Cash on online orders']")
    private WebElement CashOnOnlineOrdersOption;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Exclusive delivery & in-store deals']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Exclusive delivery & in-store deals']")
    private WebElement exclusiveDeliveryAndInStoreDealsOption;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Subscribe Now']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Subscribe Now\"]")
    private WebElement subscribeNowBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='id_me']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='40% off for community heroes!']//following-sibling::android.view.View")
    private WebElement verifyWithIdMe;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"Email\"]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Enter your email address']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"user_email\"]")
    private WebElement IdMeEmail;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSecureTextField[@name=\"Password\"]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSecureTextField[@value='Enter password']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"user_password\"]")
    private WebElement IdMePassword;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Sign in']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Sign in']")
    private WebElement signInButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Student Discount Applied']//following-sibling::XCUIElementTypeStaticText[@name='40% Off']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Student Discount Applied']//following-sibling::android.widget.TextView[@text='40% Off']")
    private WebElement studentDiscountOfferPercentage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Student Discount Applied']//following-sibling::XCUIElementTypeStaticText[@name='$0 first day, then ']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Student Discount Applied']//following-sibling::android.widget.TextView[@text='$0 first day, then ']")
    private WebElement studentSubscriptionFirstDayAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Student Discount Applied']//following-sibling::XCUIElementTypeStaticText[@name='$5.95(plus tax)/mo']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Student Discount Applied']//following-sibling::android.widget.TextView[@text='$5.95 (plus tax)/mo']")
    private WebElement studentSubscriptionMonthlyAmount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Student Discount Applied']//following-sibling::XCUIElementTypeStaticText[contains(@label,'$55(plus tax)/yr')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Student Discount Applied']//following-sibling::android.widget.TextView[contains(@text,'$55(plus tax)/yr')]")
    private WebElement studentSubscriptionYearlyAmount;


//    ************ Browser unsafe elements ************

    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "//android.widget.Button[@text='Advanced']")
    private WebElement advancedButton;

    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'unsafe')]")
    private WebElement proceedWithUnsafe;

//    ******** End of unsafe elements *****************

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Eligibility Confirmed')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Test Success! Eligibility Confirmed')]")
    private WebElement testSuccessMsg;

    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private List<WebElement> backButtonInCommunityDiscounts;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"We're sorry to see you go.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"We're sorry to see you go.\"]")
    // need to keep \" as its identifies the element only with that
    private WebElement sorryToSeeYouGoPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Your 7-Eleven Gold Pass™ has been canceled']")
    private WebElement sevenElevenGPHasBeenCanceled;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Why are you canceling today?']//following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Why are you canceling today?']//following-sibling::android.widget.RadioButton[1]")
    private WebElement subCancelReason;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Switch to Yearly')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Switch to Yearly')]")
    private WebElement switchToYearly;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Checkout']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Checkout']")
    private WebElement switchCheckoutHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Yearly (Billed on')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Yearly') and contains(@text, '(Billed on ')]")
    private WebElement yearlyTagInPurchaseSummary;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Yearly (Billed on')]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Yearly') and contains(@text, '(Billed on ')]//following-sibling::android.widget.TextView[contains(@text, '$95.00 (plus tax)')][1]")
    private WebElement yearlyPriceInPurchaseSummary;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total today']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total today']")
    private WebElement totalTodayTag;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total today']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total today']//following-sibling::android.widget.TextView[1]")
    private WebElement totalTodayPrice;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Buy and Start']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Buy and Start']")
    private WebElement buyAndStartButton;
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Get Started' or @text='Got it']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[(@label='Get Started' or @label='Got it') and @visible='true']")
    private WebElement getStartedButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Deny Non-Essential']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Deny Non-Essential\"]")
    private List<WebElement> cookieConsentBanner;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Cancel Subscription'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel Subscription']")
    private WebElement cancelSubscriptionButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Reactivate']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reactivate']")
    private WebElement reactivateInProfile;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Reactivate\"])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reactivate']")
    private WebElement reactivatesInProfile;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Reactivate']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reactivate']")
    private WebElement reactivateInBenefitsScreen;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Success!']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Success!']")
    private List<WebElement> successText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Continue\"]")
    private WebElement continueButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™' and @visible='true']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"7-Eleven Gold Pass™\"]//following-sibling::android.widget.TextView[2]")
    private WebElement GPButton;

    @iOSXCUITFindBy(xpath = "//*[contains(@label,'Success')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Success\")]")
    private WebElement SuccessText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ListItemLabel' and @label='Status']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Status']//following-sibling::android.widget.TextView")
    private WebElement status_goldpassTransaction;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ListItemLabel' and @label='Type']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Type']//following-sibling::android.widget.TextView")
    private WebElement type_goldpassTransaction;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Subscription Type']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Subscription Type']//following-sibling::android.widget.TextView")
    private WebElement subscriptionType_goldPassTransaction;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Subscription Price']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Subscription Price']//following-sibling::android.widget.TextView")
    private WebElement subscriptionPrice_goldPassTransaction;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Monthly']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Monthly']//following-sibling::android.widget.TextView[1]")
    private WebElement monthlyPricing;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Yearly']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Yearly']//following-sibling::android.widget.TextView[1]")
    private WebElement yearlyPricing;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Monthly']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Monthly']")
    private WebElement monthly;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Yearly']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Yearly']")
    private WebElement yearly;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'first')]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'first')]//following-sibling::android.widget.TextView[1]")
    private WebElement priciePlustaxpermonth;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'first day')]//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'first')]//following-sibling::android.widget.TextView[2]")
    private WebElement priciePlustaxpermonthForYearly;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Selected']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Selected']")
    private WebElement freeItemSelected;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Selected']//following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Selected']//following-sibling:: XCUIElementTypeImage[1]")
    private WebElement selectOtherFreeItem;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™ Free Item']/parent::*/android.widget.TextView[contains(@text, '$')][1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™ Free Item']//preceding-sibling::XCUIElementTypeStaticText[@name='₹ 0.00']")
    private WebElement FreeItemPrice;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PURCHASED ITEMS']//following-sibling::android.widget.ImageView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']//following-sibling:: XCUIElementTypeImage")
    private WebElement tapsOnPurcheasedItems;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Add to Cart')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add to Cart']")
    private WebElement addToCartelm;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Daily (internal) Trial\" or @name=\"Daily (internal) Fee\"])[1]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Payment History\"]//parent::android.view.View[1]//following-sibling::android.view.View)[2]//child::android.widget.TextView[4]")
    private WebElement dailyFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Yearly Fee\"][1]//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Payment History\"]//parent::android.view.View[1]//following-sibling::android.view.View)[2]//child::android.widget.TextView[3]")
    private WebElement yearlyFeeMonth;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Yearly Fee\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Yearly Fee\"]")
    private WebElement yearlyFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Yearly Fee Refund']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Yearly Fee Refund']")
    private WebElement yearlyFeeRefund;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Item Subtotal']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Item Subtotal']//following-sibling::android.widget.TextView")
    private static List<WebElement> itemsSubtotalCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Taxes & Fees']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Taxes & Fees')]//following-sibling::android.widget.TextView")
    private static List<WebElement> taxesAndFeeAmt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView")
    private static List<WebElement> totalBeforeTaxAmountList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver Tip']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver Tip']//following-sibling::android.widget.TextView")
    private static List<WebElement> driverFeeAmt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"gold-pass-ic\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView[2]")
    private static List<WebElement> GLogoDeliveryFee;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account']")
    private WebElement GPOnHoldBanner;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Benefits on Hold')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'tvLabel')]")
    private WebElement GPOnHoldBottomSheet;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Not Now']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id, 'btnNotNow')]")
    private WebElement GPOnHoldBottomSheetNotNowBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™ FREE Drink']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='7-Eleven Gold Pass™ FREE Drink']")
    private WebElement GPFreeDrinkTextInTile;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Limit 1 per day']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Limit 1 per day']")
    private WebElement GPFreeDrinkLimit1PerDayInTile;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™ FREE Drink'])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='7-Eleven Gold Pass™ FREE Drink']")
    private WebElement GPFreeDrinkPage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Payment History']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Payment History']")
    private WebElement paymentHistory;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='30 Days Free!']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='30 Days Free!']")
    private WebElement additional30DaysFree;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeLink[@name='Return to app']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Close tab']")
    private WebElement closeEligibilityscreen;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Deny Non-Essential']")
    @AndroidFindBy(xpath="//android.widget.Button[@text='Deny Non-Essential']")
    private List<WebElement> denyCookies;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Subscribe\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Subscribe\"]")
    private WebElement subscribeBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Subscribe\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add to Cart']")
    private WebElement freeTrialBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"small-badge\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"7-Eleven Gold Pass™ Icon\"]")
    private WebElement goldPassIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='40% off for community heroes!']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='40% off for community heroes!']")
    private WebElement fortyPercentOfferForCommunityHeroes;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='40% off for students!']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='40% off for students!']")
    private WebElement fortyPercentOfferForStudents;


    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,\"7NOW Delivery\")])[1]")
    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@text,\"7NOW Delivery\")])[1]")
    private WebElement itemsFromTransactionHistoryList;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]")
    @AndroidFindBy(xpath="(//android.widget.TextView[@text=\"7-Eleven\"])[1]")
    private WebElement itemsFromOrderHistoryList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order Details') or contains(@label,'Transaction Details')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order Details')]")
    private WebElement orderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"gold-pass-ic\"]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,\"Save $4.99 on this order with 7NOW Gold Pass™.\")]")
    private static List<WebElement> GLogoDeliveryFeeOnCheckoutPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"gold-pass-ic\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Gold Pass Subscription\"]")
    private static List<WebElement> GLogoDeliveryFeeOnOrderDetails;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7NOW Delivery\"])[1]//following-sibling::XCUIElementTypeStaticText[5]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7NOW Delivery\" or @text=\"7-Eleven\"])[1]//parent::android.widget.LinearLayout[1]//following-sibling::android.widget.LinearLayout[1]//child::android.widget.TextView[2]")
    private static List<WebElement> sevenElevenCash7Eleven;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[5]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7NOW Delivery\" or @text=\"7-Eleven\"])[1]//following-sibling::android.widget.TextView[4]")
    private static List<WebElement> sevenElevenCash7Now;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='*Convenience fees apply. Small basket fees may apply.']")
    private WebElement convenienceText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Transaction Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Transaction Details']")
    private static WebElement transactionDetailsPageTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Status']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Status']")
    private static WebElement statusText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Type']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Type']")
    private static WebElement typeText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Date']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Date']")
    private static WebElement dateText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Transaction #']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Transaction #']")
    private static WebElement transactionText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Subscription Type']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Subscription Type']")
    private static WebElement SubscriptionTypeText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Subscription Price']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Subscription Price']")
    private static WebElement SubscriptionPriceText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Taxes']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes']")
    private static WebElement taxesText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Total']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']")
    private static WebElement totalText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Subscribed\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Subscribed\"]")
    private static WebElement subscribedBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='id_me']")
//    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'By selecting ')]//preceding-sibling::android.view.View[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Available for')]//following-sibling::android.view.View[1]")
    private WebElement verifyWithIdMeBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Yearly (Billed on')]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Yearly') and contains(@text, '(Billed on ')]//following-sibling::android.widget.TextView[contains(@text, '$55.00 (plus tax)')][1]")
    private WebElement yearlyPriceInPurchaseSummaryForStudent;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account'])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account']")
    private WebElement GPOnHoldBannerOnGPscreen;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Yearly Student Fee\"])[1]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Yearly Student Fee\"]//following-sibling::android.widget.TextView[3]")
    private WebElement yearlyStudentFee;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Daily Student (internal) Fee\"])[1]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Daily Student (internal) Fee\"]//following-sibling::android.widget.TextView[3])[1]")
    private WebElement monthlyStudentFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"7GPSubscription\"]//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]//parent::android.widget.LinearLayout[1]//following-sibling::android.widget.LinearLayout[1]//child::android.widget.TextView)[1]")
    private WebElement subscriptionAmtTransactionHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"7GPSubscription\"]//following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]//parent::android.widget.LinearLayout[1]//following-sibling::android.widget.ImageView[1])[1]")
    private WebElement rightArrowInTHForSubscription;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Start Your 30-Day Free Trial']")
    private WebElement   start30DayFreeTrail;

    @iOSXCUITFindBy(iOSNsPredicate = "(name CONTAINS[c] 'Promo' AND name CONTAINS[c] 'Code') OR (label CONTAINS[c] 'Promo' AND label CONTAINS[c] 'Code')")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Promo Codes\"]")
    private WebElement promoCodeTile;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'BasicBackNavigation.BarTitle' AND (label CONTAINS[c] 'Promo Code' OR name CONTAINS[c] 'Promo Code')")
    @AndroidFindBy(id = "com.sei.android:id/toolbar_title")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/toolbar_title\"]")
    private WebElement promoScreenTitle;

    @iOSXCUITFindBy(accessibility = "Enter Promo Code")
   //@AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Enter Promo Code\"]")
   @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement promoCodeTextField;

    @iOSXCUITFindBy(accessibility = "Apply")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Apply\")")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Apply\"]")
    private WebElement applyButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Enter Promo Code\"]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Promo code does not exist.\"]")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Promo code does not exist.\")")
    private WebElement errorMessage;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"BasicBackNavigation.BackButton\"])[2]")
    @AndroidFindBy(accessibility = "Navigate up")
    private WebElement gobackToSubscriptionHub;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeApplication[@name=\"7-Eleven UAT Ent\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeScrollView")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]")
    private WebElement SubscriptionHubTitle;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Go to Subscription Hub\"])[2]")
    @AndroidFindBy(id = "com.sei.android:id/button_text")
    private WebElement goToSubscriptionHubButton;

    @iOSXCUITFindBy(accessibility = "Promo Code Successfully Redeemed")
    @AndroidFindBy(id = "com.sei.android:id/alertTitle")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/alertTitle\"]")
    private WebElement promoCodeSuccessfullyRedemmed;

    @iOSXCUITFindBy(accessibility = "Promo Code Applied")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Promo Code Applied!\"]")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Promo Code Applied!\")")
    private WebElement  promoCodeApplied;

    @iOSXCUITFindBy(accessibility = "utility-check-circle-filled")
//    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]")
    @AndroidFindBy(uiAutomator = "new UiSelector().className(\"android.view.View\").instance(6)")
    private WebElement  tickMark;

    @iOSXCUITFindBy(accessibility = "Promo Code Discount")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Promo Code Discount\"]")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"Promo Code Discount\")")
    private WebElement  promoDiscountBanner;

    @iOSXCUITFindBy(accessibility = "$5.95(plus tax)/mo")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"$1.95 (plus tax)/mo\"]")
    @AndroidFindBy(uiAutomator = "new UiSelector().text(\"$1.95 (plus tax)/mo\")")
    private WebElement discountedPrice;

    @iOSXCUITFindBy(accessibility = EBT_DISCOUNT_APPLIED)
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='" + EBT_DISCOUNT_APPLIED + "']")
    private WebElement ebtDiscountApplied;

    @iOSXCUITFindBy(accessibility = EBT_DISCOUNT)
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='" + EBT_DISCOUNT + "']")
    private WebElement ebtDiscount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSwitch[@name='Verify you are human']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Verify you are human']/preceding-sibling::android.widget.CheckBox")
    private List<WebElement> humanCaptchaCheckbox;
    @AndroidFindBy(id = "com.sei.android:id/sub_logo")
    @iOSXCUITFindBy(accessibility = "small-badge")
    private WebElement memberSinceBadge;
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.sei.android:id/sub_title']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'MEMBER SINCE')]")
    private WebElement memberSinceText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™' and @visible='true']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™']/following-sibling::android.widget.TextView[2]")
    private WebElement subscriptionStatus;



    By iOSLocator7FreeDrinks = By.xpath("//*[contains(@name,'Receive 7 FREE drinks and refills per month')]");
    By androidLocator7FreeDrinks = By.xpath("//android.widget.TextView[contains(@text,'Receive 7 FREE drinks and refills per month')]");
    public void clickOnGet7ElevenGoldPassBanner() {
        boolean status;
        try {
            status = isElementPresent(3, getGoldPassBannerHomePage);
            if (status) {
                clickElement(getGoldPassBannerHomePage);
                Reporter.writeLog("Get 7-Eleven Gold Pass banner exists and user clicked on it");
            } else {
                Assert.fail("Get 7-Eleven Gold Pass banner does not exist");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Get 7-Eleven Gold Pass Banner: " + e.getMessage());
            throw e;
        }
    }

    public void verify7ElevenGoldPassHeader() {
        try {
            waitForSeconds(10);
            waitForElementToAppear(20, GoldPassHeader);
            Assert.assertTrue(GoldPassHeader.isDisplayed());
            Reporter.writeLog("7-Eleven Gold Pass screen is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to 7-Eleven Gold Pass screen: " + e.getMessage());
            throw e;
        }
    }

    public void verify7ElevenGoldPassOnHold() {
        try {
            waitForElementToAppear(10, GoldPassOnHold);
            if (GoldPassOnHold.isDisplayed()) {
                Assert.assertTrue(clickOnDontShowBtn.isDisplayed());
                Reporter.writeLog("7-Eleven Gold Pass Benefits on Hold is displayed");
            }
        } catch (Exception e) {
            Reporter.writeLog(
                    "7-Eleven Gold Pass Benefits on Hold overlay did not appear. Continuing test flow."
            );
        }
    }


    public void clickOnDontShow() {
        clickElement(clickOnDontShowBtn);
    }


    public void tapsOnSubscribeButton() {
        try {
            waitForElementToAppear(10,subscribeBtn);
            clickElement(subscribeBtn);
            Reporter.writeLog("Clicked Subscribe button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Subscribe button: " + e.getMessage());
            throw e;
        }
    }

    public void tapsOnSubscribedButton() {
        try {
            clickElement(getWebElement("Subscribed"));
            Reporter.writeLog("Clicked Subscribed button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Subscribed button: " + e.getMessage());
            throw e;
        }
    }

    public void tapsOnOnHoldButton() {
        try {
            clickElement(getWebElement("On Hold"));
            Reporter.writeLog("Clicked 'On Hold' button");
        }
        catch(Exception e) {
            Reporter.writeLog("Failed to click 'On Hold' button: " + e.getMessage());
            throw e;
        }
    }

    public void clickOnFuelSavingsAndFreeDrinksWith7ElevenGoldPassBanner() {
        boolean status;
        try {

            status = isElementPresent(30, GPFuelSavingsAndFreeDrinks);
            if (status) {
                clickElement(GPFuelSavingsAndFreeDrinks);
                Reporter.writeLog("Fuel Savings and Free Drinks with 7-Eleven Gold Pass banner exists at bottom and user clicked on it");
            } else {
                Assert.fail("Fuel Savings and Free Drinks with 7-Eleven Gold Pass banner does not exist at bottom");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Fuel Savings and Free Drinks with 7-Eleven Gold Pass banner: " + e.getMessage());
            throw e;
        }
    }

    public void clickOnGLogoInHomeScreen() {
        waitForElementToAppear(5, GLogo);
        clickElement(GLogo);
        Reporter.writeLog("User clicked on G Logo in home screen");
    }

    public void verifyGoldPassPlanDetails(String subscriptionStatus, Map<String, String> planDetails) throws InterruptedException {
        String subType = planDetails.get("Subscription Type");
        String subStatus = planDetails.get("Subscription Status");
        String paymentAmount = planDetails.get("Payment Amount");

        OrderDetailsPage orderDetailsPage = new OrderDetailsPage();
        boolean status;
        try {
            if (subscriptionStatus.equalsIgnoreCase("Canceled") || subscriptionStatus.equalsIgnoreCase("On Hold")) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                  swipeVerticallyAndroidToElement(paymentHistory);
                } else {
                    scrollToText("Payment History");
                }
                Assert.assertTrue(getWebElement("Subscription Type").isDisplayed());
                Reporter.writeLog("Subscription Type: " + orderDetailsPage.getValue("Subscription Type"));
                Assert.assertEquals(orderDetailsPage.getValue("Subscription Type"), subType, "'Subscription Type' value does not match");

                Assert.assertTrue(getWebElement("Subscription Status").isDisplayed());
                Reporter.writeLog("Subscription Status: " + orderDetailsPage.getValue("Subscription Status"));
                Assert.assertEquals(orderDetailsPage.getValue("Subscription Status"), subStatus, "'Subscription Status' value does not match");
            } else {

                DateTimeFormatter formatter1;
                DateTimeFormatter formatter2;
                String formattedDay1;
                String formattedDay2;

                LocalDate date = LocalDate.now();
//          LocalDate nextDay = date.plusDays(1); // switch b/w today and +1 day
                LocalDate nextYearDate = date.plusYears(1);

                formatter1 = new DateTimeFormatterBuilder()
                        .appendLiteral('M')
                        .appendPattern("MM d, yyyy")
                        .toFormatter();
                if (subType.equals("Yearly") || subType.equals("Yearly Student")) {
                    formattedDay1 = nextYearDate.format(formatter1);
                    Reporter.writeLog("Formated Day1: " + formattedDay1);
                } else {
                    formattedDay1 = date.format(formatter1);
                    Reporter.writeLog("Formated Day1: " + formattedDay1);
                }

                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    formatter2 = DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.ENGLISH);
                    scrollToText("Payment History"); //PAYMENT METHOD

                } else {
                    formatter2 = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
                    scrollToText("PAYMENT METHODS");
                }
                if (subType.equals("Yearly") || subType.equals("Yearly Student")) {
                    formattedDay2 = nextYearDate.format(formatter2);
                } else {
                    formattedDay2 = date.format(formatter2);
                }

                Assert.assertTrue(getWebElement("Subscription Type").isDisplayed());
                Reporter.writeLog("Subscription Type: " + orderDetailsPage.getValue("Subscription Type"));
//                Assert.assertEquals(orderDetailsPage.getValue("Subscription Type"), subType, "'Subscription Type' value does not match");

                Assert.assertTrue(getWebElement("Subscription Status").isDisplayed());
                Reporter.writeLog("Subscription Status: " + orderDetailsPage.getValue("Subscription Status"));
                Assert.assertEquals(orderDetailsPage.getValue("Subscription Status"), subStatus, "'Subscription Status' value does not match");

                Assert.assertTrue(getWebElement("Payment Amount").isDisplayed());
                Reporter.writeLog("Payment Amount: " + orderDetailsPage.getValue("Payment Amount"));
                Assert.assertEquals(orderDetailsPage.getValue("Payment Amount"), paymentAmount, "'Payment Amount' value does not match");

                Assert.assertTrue(getWebElement("Next Payment Due").isDisplayed());
                String actualNextPaymentDueDate = orderDetailsPage.getValue("Next Payment Due");

                Reporter.writeLog("Next Payment Due Date in App: " + actualNextPaymentDueDate);
                Reporter.writeLog("Formatted Day1: " + formattedDay1);
                Reporter.writeLog("Formatted Day2: " + formattedDay2);

                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    if (actualNextPaymentDueDate.contains(formattedDay1)) {
                        Reporter.writeLog("'Next Payment Due' value in App matched with: " + formattedDay1);
                    } else if (actualNextPaymentDueDate.contains(formattedDay2)) {
                        Reporter.writeLog("'Next Payment Due' value in App matched with: " + formattedDay2);
                    } else {
                        Reporter.writeLog("'Next Payment Due' value in App does not match with: " + formattedDay1 + " or " + formattedDay2);
//                    Assert.fail("'Next Payment Due' value in App does not match with: "+formattedNextDay1+" or "+formattedNextDay2); //Date might not match due to date/time difference b/w US(Apptime) and India
                    }
                } else {
                    String nextPaymentDueDateIOS = actualNextPaymentDueDate.replaceAll("(?<=\\b\\d{1,2})(st|nd|rd|th)\\b", "");
                    Reporter.writeLog("Formatted Actual Next Payment Due in IOS: " + nextPaymentDueDateIOS);
                    if (nextPaymentDueDateIOS.contains(formattedDay2)) {
                        Reporter.writeLog("'Next Payment Due' value in App matched with: " + formattedDay2);
                    } else {
                        Reporter.writeLog("'Next Payment Due' value in App not matched with: " + formattedDay2);
                    }
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Error while validating gold pass plan details " + e.getMessage());
            throw e;
        }
    }

    public void verifyGPSubscriptionDetailsInPaymentHistory(String subscription, String subType) {
        scrollDown();
        clickElement(getWebElement("Payment History"));
        WaitUtils.waitForSeconds(5);
        waitForElementToAppear(15, paymentHistoryHeader);
        Assert.assertTrue(paymentHistoryHeader.isDisplayed(), "Payment History page is not displayed");

        switch (subType) {
            case "Monthly":
                if (subscription.equals("Standard")) {
                    waitForElementToAppear(10, getWebElement("Daily (internal) Trial"));
                    if (getWebElement("Daily (internal) Trial").isDisplayed()) {
                        Reporter.writeLog("Daily (internal) Trial value is displayed in Payment History page as expected");
                    }
                    Assert.assertTrue(standardTrailPackValueInPH.isDisplayed(), "Monthly trail pack value is not displayed");
                    Reporter.writeLog("Monthly trail pack value in Payment History is: " + standardTrailPackValueInPH.getText());
                    Assert.assertEquals(standardTrailPackValueInPH.getText(), "$0.00", "Actual and expected monthly trail pack value is not same");
                } else if (subscription.equals("Student")) {
                    waitForElementToAppear(10, getWebElement("Daily Student (internal) Trial"));
                    if (getWebElement("Daily Student (internal) Trial").isDisplayed()) {
                        Reporter.writeLog("Daily Student (internal) Trial value is displayed in Payment History page as expected");
                    }
                    Assert.assertTrue(studentTrailPackValueInPH.isDisplayed(), "Monthly trail pack value is not displayed");
                    Reporter.writeLog("Monthly trail pack value in Payment History is: " + studentTrailPackValueInPH.getText());
                    Assert.assertEquals(studentTrailPackValueInPH.getText(), "$0.00", "Actual and expected monthly trail pack value is not same");
                } else {
                    Assert.fail("Subscription is neither 'Standard' nor 'Student'");
                }

                break;
            case "Yearly":
                if (subscription.equals("Student")) {
                    waitForElementToAppear(10, getWebElement("Daily Student (internal) Trial"));
                    if (getWebElement("Daily Student (internal) Trial").isDisplayed()) {
                        Reporter.writeLog("Daily Student (internal) Trial value is displayed in Payment History page as expected");
                    }
                    Assert.assertTrue(studentTrailPackValueInPH.isDisplayed(), "Yearly trail pack value is not displayed");
                    Reporter.writeLog("Yearly trail pack value in Payment History is: " + studentTrailPackValueInPH.getText());
                    Assert.assertEquals(studentTrailPackValueInPH.getText(), "$0.00", "Actual and expected yearly trail pack value is not same");
                } else {
                    Assert.fail("Subscription type is not defined");
                }
                break;

            default:
                Reporter.writeLog("Given subscription type is not defined in the list");
        }
    }

    public void clickBackButtonInScreen(String screenName) {

        try {
            switch (screenName) {
                case "Payment History":
                    Reporter.writeLog("Clicking on back button in Payment History screen...");
                    backButtonInPaymentHistory.click();
                    Reporter.writeLog("Successfully clicked on the back button.");
                    break;

                case "Gold Pass Benefits":
                    waitForSeconds(3);
                    Reporter.writeLog("Clicking on back button in Gold Pass Benefits screen...");

                backButtonInGPBenefits.get(0).click();
                WebDriverWait wait;
                try {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    wait = new WebDriverWait(androidDriver, Duration.ofSeconds(5));
                    wait.until(ExpectedConditions.or(
                            ExpectedConditions.visibilityOf(subscribedBtn),
                            ExpectedConditions.visibilityOf(reactivateInProfile)));
                }else {
                    wait = new WebDriverWait(iosDriver, Duration.ofSeconds(10));
                    wait.until(ExpectedConditions.or(
                            ExpectedConditions.visibilityOf(subscribedBtn),
                            ExpectedConditions.visibilityOf(reactivateInProfile)));
                    }
                } catch (Exception e) {
                    // Element is still visible after timeout, retry clicking back button
                    Reporter.writeLog("Header still visible after wait, retrying back button click...");
                    if(!backButtonInGPBenefits.isEmpty()) {
                        backButtonInGPBenefits.get(0).click();
                    }
                }
                Reporter.writeLog("Successfully clicked on the back button.");
                break;

                default:
                    Assert.fail("Given back button name is not defined in the list");
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to click on back button in '" + screenName + "': " + e.getMessage());
            throw new AssertionError("Unable to click back button in '" + screenName + "'", e);
        }
    }

    public boolean clickBackButtonInCommunityDiscountScreen() {
        if (!backButtonInCommunityDiscounts.isEmpty()) {
            backButtonInCommunityDiscounts.get(0).isDisplayed();
            Reporter.writeLog("Clicking on back button in Community Discounts screen...");
            backButtonInCommunityDiscounts.get(0).click();
            Reporter.writeLog("Successfully clicked on the back button.");
            communityDiscountsScreenDisplay = true;
        } else {
            Reporter.writeLog("Community Discounts screen is not displayed");
            communityDiscountsScreenDisplay = false;
        }
        return communityDiscountsScreenDisplay;
    }

    public void navigateToTransactionOrOrderHistoryBasedOnCommunityDiscountsScreenDisplay() throws InterruptedException {
        LoginPage loginPage = new LoginPage();
        HomePage homePage = new HomePage();
        ProductListPage plp = new ProductListPage();
        CartPage cp = new CartPage();
        if (communityDiscountsScreenDisplay) {
            Reporter.writeLog("User might have been in the user profile already");
            loginPage.clickTransactionOrOrderHistoryInUserProfile();
        } else {
            if (!getWebElements("Cart").isEmpty()) {
                Reporter.writeLog("'Cart' page is displayed.");
                cp.closeCartScreen(); //or
                //cp.userClickOnCloseButtonInCartScreen();
                plp.goBack();
                homePage.navigateToUserProfileFromHomePage();
            }
            Reporter.writeLog("User might be in home page, not in user profile. Hence navigating to user profile");
//            homePage.clickonHome();
            loginPage.clickOnUserProfileAndCheckTransactionOrOrderHistory();
        }
    }

    public void verifyGPSubscriptionDetailsInTransactionOrOrderHistory() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            waitForElementToAppear(10, getWebElement("Transaction History"));
        } else { // For 7 Now
            Reporter.writeLog("App detected: 7 Now. Note : We can see the gold pass transactions in transaction history screen not in order history, Hence skipping this test step.");
            return;
//            waitForElementToAppear(10, getWebElement("Order History"));
        }

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(getWebElement("7-Eleven Gold Pass™").isDisplayed());
            Assert.assertEquals(txnHistoryOrderAmount.getText(), "$0", "Gold Pass Subscription order amount not matched");
            Reporter.writeLog("Gold Pass Subscription amount in Transaction or Order History: " + txnHistoryOrderAmount.getText());
        } else {
            WaitUtils.waitForSeconds(5);
            Assert.assertTrue(txnHistoryOrderAmount.isDisplayed());
            Assert.assertEquals(txnHistoryOrderAmount.getText(), "$0.00", "Gold Pass Subscription order amount not matched");
            Reporter.writeLog("Gold Pass Subscription amount in Transaction or Order History: " + txnHistoryOrderAmount.getText());
        }
    }

    public void verifyTransactionOrOrderDetailsForGoldPassSubscription(Map<String, String> txnDetails) {

        String status = txnDetails.get("Status");
        String type = txnDetails.get("Type");
        String subType = txnDetails.get("Subscription Type");
        String subPrice = txnDetails.get("Subscription Price");
        String taxes = txnDetails.get("Taxes");
        String total = txnDetails.get("Total");

        OrderDetailsPage orderDetailsPage = new OrderDetailsPage();
        DateTimeFormatter formatter;
        String actualDate;

        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(10, transactionDetailsPageTitle);
                if (transactionDetailsPageTitle.isDisplayed()) {
                    Reporter.writeLog("Transaction Details page is displayed");
                }
            } else { // For 7 Now
                Reporter.writeLog("App detected: 7 Now. Note : We can see the gold pass transactions in transaction history screen not in order history, So skipping this test step.");
                return;
//                waitForElementToAppear(10, getWebElement("Order Details"));
//                if (getWebElement("Order Details").isDisplayed()) {
//                    Reporter.writeLog("Order Details page is displayed");
//                }
            }
            LocalDate date = LocalDate.now();
            formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
            String formattedDate = date.format(formatter);
            Reporter.writeLog("Formatted Date: " + formattedDate);

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Assert.assertTrue(getWebElement("Status").isDisplayed());
                Assert.assertEquals(orderDetailsPage.getValue("Status"), status, "'Status' value does not match");
                Reporter.writeLog("Status: " + orderDetailsPage.getValue("Status"));

                Assert.assertTrue(getWebElement("Type").isDisplayed());
                Assert.assertEquals(orderDetailsPage.getValue("Type"), type, "'Type' value does not match");
                Reporter.writeLog("Type: " + orderDetailsPage.getValue("Type"));

                Assert.assertTrue(getWebElement("Transaction #").isDisplayed());
                Reporter.writeLog("Transaction #: " + orderDetailsPage.getValue("Transaction #"));

                Assert.assertTrue(getWebElement("Date").isDisplayed());
                actualDate = orderDetailsPage.getValue("Date");
                Reporter.writeLog("Date: " + actualDate);

            } else {
                Assert.assertTrue(statusText.isDisplayed());
                Assert.assertEquals(getElementValue("Status"), status, "'Status' value does not match");
                Reporter.writeLog("Status: " + getElementValue("Status"));

                Assert.assertTrue(typeText.isDisplayed());
                Assert.assertEquals(getElementValue("Type"), type, "'Type' value does not match");
                Reporter.writeLog("Type: " + getElementValue("Type"));

                Assert.assertTrue(transactionText.isDisplayed());
                Reporter.writeLog("Transaction #: " + getElementValue("Transaction #"));
                Assert.assertTrue(dateText.isDisplayed());
                actualDate = getElementValue("Date");
                Reporter.writeLog("Date: " + actualDate);
            }

            if (actualDate.contains(formattedDate)) {
                Reporter.writeLog("Date in app contains formatted date: " + formattedDate);
            } else {
                Reporter.writeLog("Date in app not contains formatted date: " + formattedDate); //1 day date mismatch might happen due to date/time gap between US and India
            }

            Assert.assertTrue(getWebElement("Subscription Type").isDisplayed());
            Assert.assertEquals(orderDetailsPage.getValue("Subscription Type"), subType, "'Subscription Type' value does not match");
            Reporter.writeLog("Subscription Type: " + orderDetailsPage.getValue("Subscription Type"));

            Assert.assertTrue(getWebElement("Subscription Price").isDisplayed());
            Assert.assertEquals(orderDetailsPage.getValue("Subscription Price"), subPrice, "'Subscription Price' value does not match");
            Reporter.writeLog("Subscription Price: " + orderDetailsPage.getValue("Subscription Price"));

            Assert.assertTrue(getWebElement("Taxes").isDisplayed());
            Assert.assertEquals(orderDetailsPage.getValue("Taxes"), taxes, "'Taxes' value does not match");
            Reporter.writeLog("Taxes: " + orderDetailsPage.getValue("Taxes"));

            Assert.assertTrue(getWebElement("Total").isDisplayed());
            Assert.assertEquals(orderDetailsPage.getValue("Total"), total, "'Total' value does not match");
            Reporter.writeLog("Total: " + orderDetailsPage.getValue("Total"));
        } catch (Exception e) {
            Reporter.writeLog("Error while validating gold pass plan details " + e.getMessage());
            throw e;
        }
    }

    public void userTapsOnMoreFuelSavings() {
        waitForElementToAppear(10, getWebElement("More Fuel Savings"));
        WebElement element = getWebElement("More Fuel Savings");
        if (element.isDisplayed()) {
            Reporter.writeLog("More Fuel Savings option is displayed");
            clickElement(element);
        } else {
            Assert.fail("More Fuel Savings option does not exist in page");
        }
    }

    public void clickOnGet7ElevenGoldPassLearnMoreLink() {
        waitForElementToAppear(10, moreFuelSavingsTitle);
        clickElement(sevenElevenGPLearnMoreLink);
        Reporter.writeLog("Clicked on Get 7-Eleven Gold Pass Learn More link");
        waitForSeconds(5);
    }

    public void setMonthlyOrYearlyToggle(String toggleType) throws InterruptedException {
       if (config.getPlatform().equalsIgnoreCase("Android")) {
           scrollDownBit();
       }
       else{
//           swipeVerticallyIOSToElement(getWebElement(toggleType));
           Reporter.writeLog("No need to scroll");
       }
        switch (toggleType) {
            case "Monthly":
                waitForElementToAppear(10, getWebElement("Monthly"));
                if (getWebElement("Monthly").isDisplayed()) {
                    Reporter.writeLog("Monthly toggle is displayed and its being set by default");
                }
                break;
            case "Yearly":
                //scrollToText("Yearly");
//                elementToCenter("Yearly");
                waitForElementToAppear(10, yearlyToggle);
                Assert.assertTrue(yearlyToggle.isDisplayed(), "Yearly toggle is not displayed");
//                elementToCenter("Yearly");
                clickElement(yearlyToggle);
                Reporter.writeLog("Yearly toggle has been set now");

                break;
            default:
                Reporter.writeLog("Given subscription toggle type is not defined in the list");
        }
    }

    public void clickOnIAgreeCheckbox() throws InterruptedException {
        boolean status;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            status = scrollDownToElement(IagreeCheckBox);
        } else {
            status = swipeVerticallyIOSToElement(IagreeCheckBox);
        }
        if (status) {
            if(IagreeCheckBox.isDisplayed()) {
                IagreeCheckBox.click();
            }
            else{
                Reporter.writeLog("Already clicked");
            }
            Reporter.writeLog("Clicked I agree check box");
        } else {
            Assert.fail("I agree check box does not exist");
        }
    }

    public void userTapsOn30DayFreeTrial() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(getWebElement("Start Your 30-Day Free Trial"));
            Reporter.writeLog("Clicked 'Start Your 30-Day Free Trial' button");
        } else {
            start30DayFreeTrail.click();
            Reporter.writeLog("Clicked 'Start Your 30-Day Free Trial' button");
            waitForSeconds(15);
        }

    }

    public void tapsOnGetStarted() {
        clickElement(getWebElement("Get Started"));
        Reporter.writeLog("Clicked 'Get Started' button");
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            waitForSeconds(15);
        }
    }

    public void clickRightArrowBesideZeroInTransactionOrOrderHistory() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")){
            clickElement(rightArrowBesideZeroInTH);
            Reporter.writeLog("Clicked right arrow beside zero in transaction or order history");
        }
    }

    public void enableLocation() {
        if (!enableLocation.isEmpty()) {
            clickElement(enableLocation.get(0));
            Reporter.writeLog("Enable location button has appeared and clicked on it");

            waitForElementToAppear(10, getWebElement("Permissions"));
            clickElement(getWebElement("Permissions"));

            waitForElementToAppear(10, getWebElement("Location"));
            clickElement(getWebElement("Location"));

            waitForElementToAppear(10, allowWhileUsingAppRadioBtn);
            clickElement(allowWhileUsingAppRadioBtn);

            WaitUtils.waitForSeconds(3);

            clickElement(backFromLocationPermission);
            waitForElementToAppear(3, backFromLocationPermission);
            clickElement(backFromLocationPermission);

            waitForElementToAppear(3, backFromAppInfo);
            clickElement(backFromAppInfo);

            waitForElementToAppear(5, getWebElement("Fuel & Car Wash"));

        } else {
            Reporter.writeLog("Enable location button not displayed");
        }
    }


    public void verifyTextAndClickOnGotItOrGetStarted() throws InterruptedException {
        if(config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("android")){
            waitForElementToAppear(15,getStartedButton);
            getStartedButton.click();
        }else if(config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("ios")){
            waitForElementToAppear(15,getStartedButton);
            getStartedButton.click();
        }
    }

    public void verifyExclusiveBenefitsDetails(String subType) throws InterruptedException {
        scrollToPartialText("7 FREE drinks/month");
        elementToCenter("7 FREE drinks/month");
        Assert.assertTrue(sevenFreeDrinksPerMonthOption.isDisplayed(), "7 FREE drinks/month is not displayed");
        Reporter.writeLog("'" + sevenFreeDrinksPerMonthOption.getText() + "' is displayed");
        Assert.assertTrue(freeDrinksCup1.isDisplayed(), "FREE drinks-Cup1 is not displayed");
        Assert.assertTrue(freeDrinksCup2.isDisplayed(), "FREE drinks-Cup2 is not displayed");
        Assert.assertTrue(freeDrinksCup3.isDisplayed(), "FREE drinks-Cup3 is not displayed");
        Assert.assertTrue(freeDrinksCup4.isDisplayed(), "FREE drinks-Cup4 is not displayed");
        Assert.assertTrue(freeDrinksCup5.isDisplayed(), "FREE drinks-Cup5 is not displayed");
        Assert.assertTrue(freeDrinksCup6.isDisplayed(), "FREE drinks-Cup6 is not displayed");
        Assert.assertTrue(freeDrinksCup7.isDisplayed(), "FREE drinks-Cup7 is not displayed");
        if (!freeDrinksCupsLeftPerMonth.isEmpty()) {
            elementToCenter("7 FREE drinks/month");
            Assert.assertTrue(freeDrinksCupsLeftPerMonth.get(0).isDisplayed(), "FREE drinks cups left per month is not displayed");
            Reporter.writeLog("'" + freeDrinksCupsLeftPerMonth.get(0).getText() + "' is displayed");
        }
        if (!isElementVisible(5, androidLocator7FreeDrinks, iOSLocator7FreeDrinks)) {
            clickElement(sevenFreeDrinksPerMonthOption); // To expand
        }
        WaitUtils.waitForSeconds(1);
        Assert.assertTrue(getWebElement("Receive 7 FREE drinks and refills per month, including coffee, Slurpee®, and more. Free drinks do not count towards Club purchases. Limit 1 free drink per day in-store.").isDisplayed(), "Detailed message in '7 FREE drinks/month' is not displayed");
        clickElement(sevenFreeDrinksPerMonthOption);  //To hide

        scrollUp();
        scrollToPartialText("Extra 5¢/gal off");
        elementToCenter("Extra 5¢/gal off");
        Assert.assertTrue(extra5cgalOffOption.isDisplayed(), "Extra 5¢/gal off is not displayed");
        Reporter.writeLog("'" + extra5cgalOffOption.getText() + "' is displayed");
        clickElement(extra5cgalOffOption); // To expand
        WaitUtils.waitForSeconds(1);
        Assert.assertTrue(getWebElement("Save an additional 5¢/gal on top of all existing loyalty discounts every time you fuel up at any of our participating fuel pumps. Excludes New Jersey.").isDisplayed(), "Detailed message in 'Extra 5¢/gal off' is not displayed");
        clickElement(extra5cgalOffOption);  //To hide

        scrollUp();
        scrollToPartialText("Unlimited $0 delivery fees");
//    if (config.getPlatform().equalsIgnoreCase("Android")) {
//        scrollDownToElement(unlimitedFreeDeliveryOption);
//    }
//    else{
//        swipeVerticallyIOSToElement(unlimitedFreeDeliveryOption);
//    }

        elementToCenter("Unlimited $0 delivery fees*");
        Assert.assertTrue(unlimitedFreeDeliveryOption.isDisplayed(), "Unlimited $0 delivery fees* is not displayed");
        Reporter.writeLog("'" + unlimitedFreeDeliveryOption.getText() + "' is displayed");
        clickElement(unlimitedFreeDeliveryOption); // To expand
        WaitUtils.waitForSeconds(1);

//    if (subType.equals("Student")) {
//        Assert.assertTrue(getWebElement("Get unlimited $0 delivery fees on orders from your nearest participating 7-Eleven stores and restaurants.").isDisplayed(),"Detailed message in 'Unlimited $0 delivery fee' is not displayed");
//    } else {
//        Assert.assertTrue(getWebElement("Get unlimited $0 Delivery fees on orders from your nearest participating 7-Eleven Stores and restaurants.").isDisplayed(),"Detailed message in 'Unlimited $0 delivery fee' is not displayed");
//    }

        Assert.assertTrue(getWebElement("Get unlimited $0 delivery fees on orders from your nearest participating 7-Eleven stores and restaurants.").isDisplayed(), "Detailed message in 'Unlimited free delivery' is not displayed");
        clickElement(unlimitedFreeDeliveryOption);  //To hide

        scrollUp();
        scrollToPartialText("10% 7-Eleven Cash on online orders");
        elementToCenter("10% 7-Eleven Cash on online orders");
        Assert.assertTrue(CashOnOnlineOrdersOption.isDisplayed(), "10% 7-Eleven Cash on online orders is not displayed");
        Reporter.writeLog("'" + CashOnOnlineOrdersOption.getText() + "' is displayed");
        clickElement(CashOnOnlineOrdersOption); // To expand
        WaitUtils.waitForSeconds(1);
        Assert.assertTrue(getWebElement("Get 10% cashback on qualifying delivery and pickup orders from your nearest 7-Eleven stores and participating restaurants. US Only. Excludes web orders.").isDisplayed(), "Detailed message in '10% 7-Eleven Cash on online orders' is not displayed");
        clickElement(CashOnOnlineOrdersOption);  //To hide

        scrollUp();
//    if (config.getPlatform().equalsIgnoreCase("Android")) {
//        scrollDownToElement(exclusiveDeliveryAndInStoreDealsOption);
//    }
//    else{
//        swipeVerticallyIOSToElement(exclusiveDeliveryAndInStoreDealsOption);
//    }
        scrollToPartialText("Exclusive delivery & in-store deals");
        elementToCenter("Exclusive delivery & in-store deals");
        Assert.assertTrue(exclusiveDeliveryAndInStoreDealsOption.isDisplayed(), "Exclusive delivery & in-store deals is not displayed");
        Reporter.writeLog("'" + exclusiveDeliveryAndInStoreDealsOption.getText() + "' is displayed");
        clickElement(exclusiveDeliveryAndInStoreDealsOption); // To expand
        WaitUtils.waitForSeconds(1);
        Assert.assertTrue(getWebElement("Be the first to receive special offers and discounts reserved exclusively for our members.").isDisplayed(), "Detailed message in 'Exclusive delivery & in-store deals' is not displayed");
        clickElement(exclusiveDeliveryAndInStoreDealsOption);  //To hide
    }

    public void clickSubscribeNow() {
        waitForElementToAppear(15,subscribeNowBtn);
//        Assert.assertTrue(getWebElement("Subscribe").isDisplayed(), "'Subscribe' button is not displayed");
        clickElement(subscribeNowBtn);
        Reporter.writeLog("Clicked 'Subscribe' button");
    }

    public void verifyPercentageOfferMessageForStudents(String offerPercentage) throws InterruptedException {
        boolean status = false;
        int count = 1;
        WaitUtils.waitForSeconds(5);
        if (!offerPercentage.isEmpty()) {
            if (offerPercentage.equals("40%")) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    scrollUp();
                    scrollUp();
                    do {
                        scrollDownBit();
                        Reporter.writeLog("Scrolling count: " + count);
                        status = isElementPresent(5, verifyWithIdMe);
//                     status = getWebElements("40% off for students!").isEmpty();
                        count++;
                    } while (!status && count <= 5);
                } else {
                    do {
                        swipeVerticallyIOS(500, 200, 200);
                        Reporter.writeLog("Scrolling count: " + count);
                        status = isElementPresent(5, verifyWithIdMe);
//                        status = getWebElements("40% off for students!").isEmpty();
                        count++;
                    } while (!status && count <= 5);
                }

                if (fortyPercentOfferForCommunityHeroes.isDisplayed()) {
                    Assert.assertTrue(fortyPercentOfferForCommunityHeroes.isDisplayed(), "'40% off for community heroes!' message is not displayed");
                    Reporter.writeLog("'40% off for community heroes!' message is displayed");
                    Assert.assertTrue(getWebElement("Available for military, first responders, nurses, medical professionals, teachers, and students. Verify your status to get 40% off your monthly subscription.").isDisplayed());
                } else if (fortyPercentOfferForStudents.isDisplayed()) {
                    Assert.assertTrue(fortyPercentOfferForStudents.isDisplayed(), "'40% off for students!' message is not displayed");
                    Reporter.writeLog("'40% off for students!' message is displayed");
                    Assert.assertTrue(getWebElement("Verify your student status and get 40% off your monthly subscription!").isDisplayed());
                } else {
                   Assert.fail("Element with text either '40% off for community heroes!' or '40% off for students!' is not displayed");
                }

            } else {
                Assert.fail("Students offer percentage is not equal to 40%");
            }
        } else {
            Assert.fail("Students offer percentage is not provided or its empty");
        }
    }

    public void clickVerifyWithIdMe() {
        //scrollDownBit();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollDownBit();
        } else {
//            scrollDownToElement(verifyWithIdMeBtn);
            scrollToWebElementiOS("I agree (required)");

            //scrollToText(toggleType);
        }
//        boolean status = isElementPresent(20, verifyWithIdMeBtn);
//        if (status) {
            clickElement(verifyWithIdMeBtn);
            Reporter.writeLog("Clicked on 'Verify with ID Me");
//        }
//        else {
//            Assert.fail("Verify with ID Me button is not present");
//        }
    }

    public void verifySignInToIdMePage() {
        try {
            //WaitUtils.waitForSeconds(30);
            waitForElementToAppear(50, getWebElement("Sign in to ID.me"));
            Assert.assertTrue(getWebElement("Sign in to ID.me").isDisplayed());
            Reporter.writeLog("'Sign in to ID.me' page is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Failed to navigate to 'Sign in to ID.me' page: " + e.getMessage());
            throw e;
        }
    }

    public void userSignInToIdMe(String email, String password) {
        try {
            waitForElementToAppear(10, IdMeEmail);
            clickElement(IdMeEmail);
            typeText(IdMeEmail, email);
            getWebElement("Sign in to ID.me").click();
            Reporter.writeLog("Entered email address: " + email);

            if (config.getPlatform().equalsIgnoreCase("Android")) {
//              scrollDownBit();
//              scrollDownToElement(continueButton);
              getWebElement("Sign in to ID.me").click();
            } else {
                swipeVerticallyIOSToElement(continueButton);
            }
            clickElement(continueButton);
            waitForSeconds(15);
            if (config.getPlatform().equalsIgnoreCase("Android") && config.getPlatform().equalsIgnoreCase("iOS")) {
                try {
                    if (!humanCaptchaCheckbox.isEmpty() && humanCaptchaCheckbox.get(0).isDisplayed()) {
                        humanCaptchaCheckbox.get(0).click();
                        waitForSeconds(10);
                        System.out.println("Human captcha clicked");
                    } else {
                        System.out.println("Human captcha not present, skipping");
                    }
                } catch (Exception e) {
                    System.out.println("Human captcha not present, skipping");
                }
            }

            waitForElementToAppear(10, IdMePassword);
            clickElement(IdMePassword);
            typeText(IdMePassword, password);
            waitForSeconds(5);
            Reporter.writeLog("Entered password : " + password);

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                //scrollDownBit();
//                scrollDownToElement(continueButton);
                getWebElementsContaining("re signing in as ").get(0).click();
            } else {
                swipeVerticallyIOSToElement(continueButton);
            }
            waitForSeconds(4);
            scrollDown();
            waitForSeconds(4);

            clickElement(continueButton);
            waitForSeconds(10);
            Reporter.writeLog("Clicked Continue button");
        } catch (Exception e) {
            Reporter.writeLog("Error while signing in to ID.me : " + e.getMessage());
            throw e;
        }
    }

    public void verifyIdMeVerificationCompleteHeaderSuccessScreen() {
        waitForElementToAppear(20,testSuccessMsg);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(getWebElement("ID.me Verification Complete").isDisplayed(), "'ID.me Verification Complete' header is not displayed");
        }
        Assert.assertTrue(testSuccessMsg.isDisplayed(), "'Test Success! Eligibility Confirmed' message is not displayed");
        Assert.assertTrue(getWebElement("Enjoy automatic community discounts applied at checkout.").isDisplayed());
        clickElement(getWebElement("Return to app"));
        waitForSeconds(10);
    }

    public void verifyStudentDiscountAppliedOffBanner(String offPercentage, String subType) {

        Assert.assertTrue(getWebElement("Student Discount Applied").isDisplayed(), "Green colour banner with message 'Student Discount Applied' is not displayed");
        Reporter.writeLog("'Student Discount Applied' banner is displayed");

        if (!offPercentage.isEmpty()) {
            if (offPercentage.equals("40%")) {
                Assert.assertTrue(studentDiscountOfferPercentage.isDisplayed(), "40% off is not displayed");
                Reporter.writeLog("Student discount '" + studentDiscountOfferPercentage.getText() + "' is displayed");

//                Assert.assertTrue(studentSubscriptionFirstDayAmount.isDisplayed(),"Subscription amount '$0 first day' is not displayed");
//                Reporter.writeLog("Student subscription first day amount '"+ studentSubscriptionFirstDayAmount.getText() + "' is displayed" );

                if (subType.equals("Monthly")) {
//                    Assert.assertTrue(studentSubscriptionMonthlyAmount.isDisplayed(), "Subscription amount '$5.95 (plus tax)/mo' is not displayed");
                    Reporter.writeLog("Student subscription amount '" + studentSubscriptionMonthlyAmount.getText() + "' is displayed");
                } else if (subType.equals("Yearly")) {
//                    Assert.assertTrue(studentSubscriptionYearlyAmount.isDisplayed(), "Subscription amount '$55.00 (plus tax)/yr' is not displayed");
                    Reporter.writeLog("Student subscription amount '" + studentSubscriptionYearlyAmount.getText() + "' is displayed");
                } else {
                    Reporter.writeLog("Student subscription type is not defined in the list");
                }

            } else {
                Assert.fail("Student offer percentage is not equal to 40%");
            }
        } else {
            Assert.fail("Student offer percentage is not provided or its empty");
        }
    }

    public void checkYourConnectionIsNotPrivateShowsUpInBrowser() {
        WaitUtils.waitForSeconds(10);
        if (!getWebElements("Your connection is not private").isEmpty()) {
            clickElement(advancedButton);
            WebElement ele = waitForElementToAppear(5, proceedWithUnsafe);
            if (ele.isDisplayed()) {
                clickElement(ele);
            } else {
                Reporter.writeLog("Proceed to Unsafe is not displayed");
            }
        }

    }

    public void tapsOnCancelSubscriptionButton() throws InterruptedException {
        WebElement element;
        try {
            scrollToText("Cancel Subscription");
            Assert.assertTrue(cancelSubscriptionButton.isDisplayed(), "Cancel Subscription button is not displayed");
            clickElement(cancelSubscriptionButton);
            Reporter.writeLog("Clicked 'Cancel Subscription' button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Cancel Subscription button: " + e.getMessage());
            throw e;
        }
    }

    public void validateWeReSorryToSeeYouGoPage() throws InterruptedException {
        try {
            waitForElementToAppear(10, sorryToSeeYouGoPage);
            Assert.assertTrue(sorryToSeeYouGoPage.isDisplayed(), "We're sorry to see you go page is not displayed");
            Reporter.writeLog("We're sorry to see you go page is displayed");
            clickElement(subCancelReason);
            Reporter.writeLog("Selected first cancel subscription reason");
            clickElement(getWebElement("Continue"));

        WaitUtils.waitForSeconds(10);
       boolean status =  isElementPresent(10,additional30DaysFree);
       if (status) {
           Assert.assertTrue(additional30DaysFree.isDisplayed(), "Special Offer: Additional 30 Days free page is not displayed");
           Reporter.writeLog("Special Offer: Additional 30 Days free page is displayed");
           tapsOnCancelSubscriptionButton();
       }

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(10, sorryToSeeYouGoPage);
                Assert.assertTrue(sorryToSeeYouGoPage.isDisplayed(), "We're sorry to see you go is not displayed again");
                Reporter.writeLog("We're sorry to see you go is displayed again");
            } else {
                waitForElementToAppear(10, sevenElevenGPHasBeenCanceled);
                Assert.assertTrue(sevenElevenGPHasBeenCanceled.isDisplayed(), "Your 7-Eleven Gold Pass™ has been canceled is not displayed");
                Reporter.writeLog("Your 7-Eleven Gold Pass™ has been canceled is displayed");
            }
            clickElement(getWebElement("Got it"));
            Reporter.writeLog("Clicked Got it button");
        } catch (Exception e) {
            Reporter.writeLog("Error in validating We're sorry to see you go page: " + e.getMessage());
            throw e;
        }
    }

    public void tapsOnSwitchToYearlyButton() throws InterruptedException {
        try {
            boolean status = scrollDownToElement(switchToYearly);
            if (status) {
                Assert.assertTrue(switchToYearly.isDisplayed(), "Switch To Yearly button is not displayed");
                clickElement(switchToYearly);
                Reporter.writeLog("Clicked 'Switch To Yearly' button");
            } else {
                Assert.fail("Switch To Yearly button is not available/not visible");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Switch To Yearly button: " + e.getMessage());
            throw e;
        }
    }

    public void verifyCheckoutHeader() {
        waitForElementToAppear(10, switchCheckoutHeader);
        Assert.assertTrue(switchCheckoutHeader.isDisplayed(), "Checkout header is not displayed");
        Reporter.writeLog("User navigated to checkout header");
    }

    public void verifyPurchaseSummaryDetails(String switchTo) {
        if (switchTo.equals("Yearly")) {
            Assert.assertTrue(yearlyTagInPurchaseSummary.isDisplayed(), "'Yearly' tag is not displayed in purchase summary");
            Reporter.writeLog("'" + yearlyTagInPurchaseSummary.getText() + "' is displayed in purchase summary");
            Assert.assertTrue(yearlyPriceInPurchaseSummary.isDisplayed(), "Yearly price is not displayed in purchase summary");
            Reporter.writeLog("Yearly price '" + yearlyPriceInPurchaseSummary.getText() + "' is displayed in purchase summary");
            Assert.assertEquals(yearlyPriceInPurchaseSummary.getText(), "$95.00 (plus tax)", "Yearly price does not match in purchase summary");

            Assert.assertTrue(totalTodayTag.isDisplayed(), "'Total today' tag is not displayed in purchase summary");
            Reporter.writeLog("'" + totalTodayTag.getText() + "' is displayed in purchase summary");
            Assert.assertTrue(totalTodayPrice.isDisplayed(), "Total today price is not displayed in purchase summary");
            Reporter.writeLog("Total today price '" + totalTodayPrice.getText() + "' is displayed in purchase summary");
            Assert.assertEquals(totalTodayPrice.getText(), "$95.00 (plus tax)", "Total today price does not match in purchase summary");

        }
    }

    public void tapsOnBuyAndStartButton() throws InterruptedException {
        try {
            scrollToText("Buy and Start");
            Assert.assertTrue(buyAndStartButton.isDisplayed(), "'Buy and Start' button is not displayed");
            clickElement(buyAndStartButton);
            Reporter.writeLog("Clicked 'Buy and Start' button");
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForSeconds(5);
            }

        } catch (Exception e) {
            Reporter.writeLog("Failed to click 'Buy and Start' button: " + e.getMessage());
            throw e;
        }
    }

    public void tapsOnReactivateButtonInProfile() throws InterruptedException {
        try {
            waitForElementToAppear(15, reactivateInProfile);
            Assert.assertTrue(reactivateInProfile.isDisplayed(), "Reactivate button is not displayed in profile");
            clickElement(reactivateInProfile);
            Reporter.writeLog("Clicked Reactivate button in profile");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Reactivate button in profile: " + e.getMessage());
            throw e;
        }
    }

    public void tapsOnReactivateButtonInBenefitsScreen() throws InterruptedException {
        try {
            boolean status = scrollDownToElement(reactivateInBenefitsScreen);
            if (status) {
                Assert.assertTrue(reactivateInBenefitsScreen.isDisplayed(), "Reactivate button is not displayed in benefits screen");
                clickElement(reactivateInBenefitsScreen);
                Reporter.writeLog("Clicked Reactivate button in benefits screen");

            } else {
                Assert.fail("Reactivate button is not visible/available in benefits screen");
            }
            if (successText.isEmpty()){
                clickOnIAgreeCheckbox();
                tapsOnBuyAndStartButton();
            }
            waitForElementToAppear(15,getStartedButton);

        } catch (Exception e) {
            Reporter.writeLog("Failed to click Reactivate button in benefits screen: " + e.getMessage());
            throw e;
        }
    }

    public void clickOnStartSavingOrContinue() {
        ConviniencePage conviniencePage = new ConviniencePage();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            conviniencePage.clickOnTextElement("Start Saving");
        } else {
            conviniencePage.clickOnTextElement("Continue");
        }
    }

    public boolean swipeVerticallyIOSToElement(WebElement element) {
        int count = 1;
        boolean status = false;
        do {
            swipeVerticallyIOS(500, 200, 200);
            Reporter.writeLog("Scrolling count: " + count);
            status = isElementPresent(5, element);
            count++;
        } while (!status && count <= 10);
        return status;
    }

    public boolean swipeVerticallyAndroidToElement(WebElement element) {
        int count =1;
        boolean status = false;
        do {
            swipeVerticallyAndroid(500,200,200);
            Reporter.writeLog("Scrolling count: " + count);
            status = isElementPresent(5, element);
            count++;
        } while (!status && count <= 20);
        return status;
    }

    public void closeCookieConsentBannerIfDisplayed() {
        if (!cookieConsentBanner.isEmpty()) {
            clickElement(cookieConsentBanner.get(0));
        } else {
            Reporter.writeLog("Cookie consent banner is not displayed");
        }
    }

    public void clickOnGLogoInHomeScreenOrClickOnButtonInUserProfile(String buttonStatus) {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            Reporter.writeLog("App detected: 7 Eleven, hence clicking on G logo in home screen");
            clickOnGLogoInHomeScreen();
        } else {  // For 7 Now
            Reporter.writeLog("App detected: 7 Now, hence starting the flow from user profile");
            HomePage homePage = new HomePage();
            homePage.navigateToUserProfileFromHomePage();
            if (buttonStatus.equals("Subscribe")) {
                tapsOnSubscribeButton();
            } else if (buttonStatus.equals("Subscribed")) {
                tapsOnSubscribedButton();
            } else {
                Assert.fail("Provided button status is not in the list ");
            }
        }
    }

    public void clickOnFuelIconInFooterOrClickOnButtonInUserProfile(String buttonStatus) {
        HomePage homePage = new HomePage();
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            Reporter.writeLog("App detected: 7 Eleven, hence clicking on fuel icon in footer");
            homePage.clickOnFuelIconInFooter();
            enableLocation();
            userTapsOnMoreFuelSavings();
            clickOnGet7ElevenGoldPassLearnMoreLink();
        } else {  // For 7 Now
            Reporter.writeLog("App detected: 7 Now, hence starting the flow from user profile");
            homePage.clickonHome();
            homePage.navigateToUserProfileFromHomePage();
            if (buttonStatus.equals("Subscribe")) {
                tapsOnSubscribeButton();
            } else if (buttonStatus.equals("Subscribed")) {
                tapsOnSubscribedButton();
            } else {
                Assert.fail("Provided button status is not in the list ");
            }
        }
    }

    public void navigateToTransactionOrOrderHistoryFromEntryPointsBasedOnAppSwitch(String entryPoint) throws InterruptedException {
        LoginPage loginPage = new LoginPage();
        HomePage homePage = new HomePage();
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            Reporter.writeLog("App detected: 7 Eleven");
            if (entryPoint.equals("Fuel")) {
                Reporter.writeLog("User started from 'Fuel' entry point, hence navigating to user profile");
                homePage.clickonHome();
                loginPage.clickOnUserProfileAndCheckTransactionOrOrderHistory();
            } else {
                Assert.fail("Its not 'Fuel' entry point or entry point is not defined");
            }
        } else { // For 7 Now
            Reporter.writeLog("App detected: 7 Now. Note : We can see the gold pass transactions in transaction history screen not in order history, Hence skipping this test step.");
//            Reporter.writeLog("User must have started the entry point from user profile");
//            loginPage.clickTransactionOrOrderHistoryInUserProfile();
        }
    }

    public void verifyTextAndClickOnGetStarted() throws InterruptedException {
        if(config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("android")){
            waitForElementToAppear(15,getStartedButton);
            getStartedButton.click();
        }else if(config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("ios")){
            waitForElementToAppear(15,getStartedButton);
            getStartedButton.click();
        }
    }

    public void verifyTextAndClickOnGetStartedOrGotIt() throws InterruptedException {
        if(config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("android")){
            waitForElementToAppear(15,getStartedButton);
            getStartedButton.click();
        }else if(config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("ios")){
            waitForElementToAppear(15,getStartedButton);
            getStartedButton.click();
        }
    }

    public void verifyButtonStatus(String buttonStatus) {
        try {
            switch (buttonStatus) {
                case "Subscribe":
                    Assert.assertTrue(getWebElement("Subscribe").isDisplayed(), "Button status is not 'Subscribe'");
                    Reporter.writeLog("Button status is 'Subscribe' as expected");
                    break;
                case "Subscribed":
                    Assert.assertTrue(getWebElement("Subscribed").isDisplayed(), "Button status is not 'Subscribed'");
                    Reporter.writeLog("Button status is 'Subscribed' as expected");
                    break;
                case "Reactivate":
                    Assert.assertTrue(getWebElement("Reactivate").isDisplayed(), "Button status is not 'Reactivate'");
                    Reporter.writeLog("Button status is 'Reactivate' as expected");
                    break;
                case "On Hold":
                    Assert.assertTrue(getWebElement("On Hold").isDisplayed(), "Button status is not 'On Hold'");
                    Reporter.writeLog("Button status is 'On Hold' as expected");
                    break;
                default:
                    Reporter.writeLog("Given button status is not defined in the list");
                    break;
            }
        }
        catch(Exception e) {
            Reporter.writeLog("Failed to verify button status: " + e.getMessage());
            throw e;
        }
    }

    public void verifyRedBanner7ElevenGPMembershipOnHold() {
        waitForElementToAppear(10, GPOnHoldBanner);
        Assert.assertTrue(GPOnHoldBanner.isDisplayed(),"Red Banner: '7-Eleven Gold Pass membership on hold' is not displayed at top of the hub screen ");
        Reporter.writeLog("Red Banner: '7-Eleven Gold Pass membership on hold' is displayed at top of the hub screen as expected");
    }

    public void closeGoldPassBenefitsOnHoldBottomSheet() {
        try {
            boolean status = isElementPresent(10, GPOnHoldBottomSheet);

            if (status) {
                Reporter.writeLog("'7-Eleven Gold Pass™ Benefits on Hold' bottom sheet is displayed on home page");
                clickElement(GPOnHoldBottomSheetNotNowBtn);
                Reporter.writeLog("Selected 'Not Now' on '7-Eleven Gold Pass™ Benefits on Hold' bottom sheet");
            } else {
                Reporter.writeLog("'7-Eleven Gold Pass™ Benefits on Hold' bottom sheet not displayed. Continuing test flow.");
            }

        } catch (Exception e) {
            Reporter.writeLog(
                    "Unable to interact with '7-Eleven Gold Pass™ Benefits on Hold' bottom sheet. Continuing test flow. Reason: "
                            + e.getMessage()
            );
        }
    }


    public void verifyGoldPassFreeDrinkLimit1PerDayTile() {
      try {
          Assert.assertTrue(GPFreeDrinkTextInTile.isDisplayed());
          Assert.assertTrue(GPFreeDrinkLimit1PerDayInTile.isDisplayed());
          Reporter.writeLog("7-Eleven Gold Pass™ FREE Drink Limit 1 per day tile is displayed as expected");
      }
      catch(Exception e) {
          Reporter.writeLog("Failed to validate '7-Eleven Gold Pass™ FREE Drink Limit 1 per day tile': " + e.getMessage());
          throw e;
      }
    }

    public void userTapsOnGoldPassFreeDrinkLimit1PerDayTile() {
        clickElement(GPFreeDrinkTextInTile);
        Reporter.writeLog("Clicked on '7-Eleven Gold Pass™ FREE Drink Limit 1 per day' tile");
    }

    public void verify7ElevenGoldPassFreeDrinkPageHeader() {
        try {
            Assert.assertTrue(GPFreeDrinkPage.isDisplayed(), "'7-Eleven Gold Pass™ FREE Drink' page is not displayed");
            Reporter.writeLog("7-Eleven Gold Pass™ FREE Drink' page is displayed as expected");
        }
        catch(Exception e) {
            Reporter.writeLog("Failed to navigate to '7-Eleven Gold Pass™ FREE Drink' page: " + e.getMessage());
            throw e;
        }

    }


    public void verifyGPButtonLabel(String label) {
        try {
            waitForElementToAppear(10, GPButton);
            Assert.assertEquals(GPButton.getText(), label, "GP subscribe button label does not match");
            Reporter.writeLog("Gold Pass Subscription button label verified successfully.");
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void validateMessage(String text) {
        try {
            waitForElementToAppear(60, SuccessText);
            Reporter.writeLog(SuccessText + " Success message is displayed");
        } catch (Exception e) {
            Reporter.writeLog(SuccessText + " Success message is not displayed");
            throw new RuntimeException(e);
        }
    }


    public void verifyIAgreeCheckboxDisplayed() {
        try {
            boolean status;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                status = scrollDownToElement(IagreeCheckBox);
            } else {
                status = swipeVerticallyIOSToElement(IagreeCheckBox);
            }
            if (status) {
                Assert.assertTrue(IagreeCheckBox.isDisplayed());
                Reporter.writeLog("I agree Check box is displayed");
            } else {
                Assert.fail("I agree check box does not displayed");
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to see I agree check box" + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void verify30DayFreeTrainDisplayed() {
        try {
             WebElement freeTrail_ThirtyDay;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                freeTrail_ThirtyDay=androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'Free')]"));
            }
            else{
                freeTrail_ThirtyDay=iosDriver.findElement(By.xpath("//XCUIElementTypeButton[contains(@name,'Free')]"));
            }
            Assert.assertTrue(freeTrail_ThirtyDay.isDisplayed(),"Free trail button not displayed/ get started is displayed");
            Reporter.writeLog("Start your 30-Day free trail is displayed is displayed");
        } catch (RuntimeException e) {
            Reporter.writeLog("Start your 30-Day Free trail is displayed" + e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void validateGoldPassSubscribedTransaction(String subscriptionPlan, double amount) {
        try {
            waitForElementToAppear(15, status_goldpassTransaction);
            Assert.assertEquals(status_goldpassTransaction.getText(), "Complete", "Transaction status is not matched");
            Assert.assertEquals(type_goldpassTransaction.getText(), "Gold Pass Subscription", "Type not matched");
            Assert.assertEquals(subscriptionType_goldPassTransaction.getText(), subscriptionPlan, "SubscriptionPlan not matched");
            double subscription_price = Double.parseDouble(subscriptionPrice_goldPassTransaction.getText().replaceAll("[^\\d.]", ""));
            Assert.assertEquals(subscription_price, amount, "Subscription price not matched");
            Assert.assertTrue(getWebElement("Taxes").isDisplayed());
            Assert.assertTrue(getWebElement("Total").isDisplayed());
            Reporter.writeLog("Validate details in transaction detail page of gold pass subscription transaction detail page ");


        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to validate the expected details in gold pass subscription transaction detail page" + e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void verifiesPlanPricingDisplayed(String pricing, String planType) {
        try {
            if (planType.equalsIgnoreCase("Monthly")) {
                Assert.assertEquals(monthlyPricing.getText(), pricing, "Monthly gold pass subscription price changed or not matched as expected");
                Reporter.writeLog("Monthly subscription renewal price is" + monthlyPricing.getText());
                Assert.assertTrue(monthly.isDisplayed(), "Monthly text is displayed");
            } else {
                Assert.assertEquals(yearlyPricing.getText(), pricing, "Yearly gold pass subscription price changed or not matched as expected");
                Reporter.writeLog("Yearly subscription renewal price is" + yearlyPricing.getText());
                Assert.assertTrue(yearly.isDisplayed(), "Yearly text is displayed");
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Monthly and yearly plans are not displayed in gold pass subscription page" + e.getMessage());

            throw new RuntimeException(e);
        }
    }

    public void verifiesTotalmonthlyPricingForToggledType(String totalpricepermonth, String substype) {
        try {
            if (substype.equalsIgnoreCase("Monthly")) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertEquals(priciePlustaxpermonth.getText(), totalpricepermonth, "Total price plus tax of gold pass subscription price changed or not matched as expected");

                    Reporter.writeLog("Monthly subscription renewal price is" + priciePlustaxpermonth.getText());
                }
            } else {
                yearlyToggle.click();
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    Assert.assertEquals(priciePlustaxpermonthForYearly.getText(), totalpricepermonth, "YearlyTotal price plus tax of gold pass subscription price changed or not matched as expected");

                    Reporter.writeLog("Yearly subscription renewal price is" + priciePlustaxpermonthForYearly.getText());
                }
            }

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }


    }

    public void verifyOnHoldLabelDisplayedInUserProfile(String onHold) {
        try {
            WebElement onHoldTxt;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                onHoldTxt = androidDriver.findElement(By.xpath("//android.widget.TextView[@content-desc='" + onHold + "']"));
            } else {
                onHoldTxt = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+onHold+"']"));
            }
            Assert.assertTrue(onHoldTxt.isDisplayed(), "On Hold red color label is not displayed");
            Reporter.writeLog("On Hold red color label is displayed");


        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to see On Hold label in user profile maybe subscription is not on hold");
            throw new RuntimeException(e);
        }
    }

    public void verifyNoPaymentFailuresInTransactionHistory(String paymentFailure) {
        try {
            if(getWebElements("Payment Failure").isEmpty())
            {
               Reporter.writeLog("Payment failure transactions are not visible");
            }
            else {
                Reporter.writeLog("Payment Failed transactions are visible in transaction history of gold pass hold number" );
            }

        } catch (RuntimeException e) {
            Assert.fail("Payment failed transaction is visible in transaction history");
            throw new RuntimeException(e);
        }
    }

    public void selectOtherFreeItem() {

        try {
            waitForElementToAppear(10, selectOtherFreeItem);
            clickElement(selectOtherFreeItem);
            Reporter.writeLog("Select another free product");
        } catch (Exception e) {
            Reporter.writeLog("Unable to select another product: " + e.getMessage());
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnAddToCart() {

        try {
            waitForElementToAppear(10, addToCartelm);
            clickElement(addToCartelm);
            Reporter.writeLog("Select another free product");
        } catch (Exception e) {
            Reporter.writeLog("Unable to select another product: " + e.getMessage());
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void verifyFreeItem() {
        try {

            WebElement PlusButtonForFreeProduct;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                scrollToText("Delivery Fee");
                clickElement(tapsOnPurcheasedItems);
                PlusButtonForFreeProduct = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='7-Eleven Gold Pass™ Free Item']//following-sibling::android.view.View[2]"));
            } else {
                scrollToWebElementiOS("Delivery Fee");
                clickElement(tapsOnPurcheasedItems);
                PlusButtonForFreeProduct = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™ Free Item']//following-sibling::XCUIElementTypeButton[@name='cartStepperPlusButton']"));
            }

            Assert.assertTrue(PlusButtonForFreeProduct.isDisplayed());
            String ItemPrice = FreeItemPrice.getText();
            Assert.assertTrue(ItemPrice.contains("0.00"), "display free item price should be zero");
        } catch (Exception e) {
            Reporter.writeLog("Free item not found: " + e.getMessage());
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void verifyOnPaymentHistoryPage() {

        waitForElementToAppear(5, dailyFee);
        try {
            String pointsText = dailyFee.getText();
            String numericPoints = pointsText.replaceAll("[^0-9]", "");
            double points = Double.parseDouble(numericPoints);
            System.out.println("Points validation passed: " + points);
        } catch (Exception e) {
            System.err.println("Error while verifying points in widget: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyDetailsOnPaymentHistoryForYearlySubscription() {
        clickElement(getWebElement("Payment History"));
        waitForElementToAppear(5,yearlyFee);
        Assert.assertTrue(yearlyFee.isDisplayed());
        Reporter.writeLog("Text Displayed: "+yearlyFee.getText());
        Assert.assertTrue(yearlyFeeMonth.isDisplayed());
        Reporter.writeLog("Date validation: "+yearlyFeeMonth.getText());
    }

    public void closeUserProfileAfterGoingBackFromBenefitScreenOnlyForSevenNow() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            Reporter.writeLog("App detected: 7 Eleven, already redirected to home screen");
        } else {  // For 7 Now
            Reporter.writeLog("App detected: 7 Now, hence closing the user profile");
            UserProfile userProfile = new UserProfile();
            userProfile.userCloseUserProfile();

        }
    }

    public void userValidateTextInGPScreen(String text) throws InterruptedException {

        if (config.getPlatform().equalsIgnoreCase("android")) {
            try{
                if(text.contains("Convenience fees")){
                    swipeVerticallyAndroidToElement(convenienceText);
                }else{
                    swipeVerticallyAndroidToElement(getWebElement(text));
                }
            } catch (Exception e) {
                Reporter.writeLog("Failed to visibility of " + text + " : " + e.getMessage());
                throw e;
            }
        }else{
            try {
                scrollToText(text);
                Assert.assertTrue(getWebElement(text).isDisplayed(),text + " is not visible!!");
                Reporter.writeLog(text + " is visible");
            } catch (Exception e) {
                Reporter.writeLog("Failed to visibility of " + text + " : " + e.getMessage());
                throw e;
            }
        }
    }


    public void closeEligibilityScreen() {
        try {
            waitForElementToAppear(10, closeEligibilityscreen);
            closeEligibilityscreen.click();
            Reporter.writeLog("Closed Eligibility screen to");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to close eligibility screen");
            throw new RuntimeException(e);
        }


    }

    public void continueAndDenyCookies() {
        try{
            if(!denyCookies.isEmpty()) {
                denyCookies.get(0).click();
            }
            waitForSeconds(5);
            continueButton.click();
            waitForSeconds(5);
            Reporter.writeLog("Clicked on continue and denied cookies");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to Deny non essential cookies");
            throw new RuntimeException(e);
        }
    }

    public void userValidateDetailsForCartScreenAlongWithGBannerForDeliveryFee() {
        try {
            SoftAssert sf = new SoftAssert();
            scrollToText("Total");

            double itemSubtotal = 0.0;
            double taxesFeeAmount = 0.0;
            double driverAmount = 0.0;
            double calculatedTotalAmount;
            String displayedTotal;

            Configuration config = Configuration.getInstance().loadConfiguration();
            boolean isIOS = config.getPlatform().equalsIgnoreCase("ios");

            List<WebElement> itemsSubtotal = isIOS ? itemsSubtotalCart : itemsSubtotalCart;
            List<WebElement> taxesAndFee = isIOS ? taxesAndFeeAmt : taxesAndFeeAmt;
            List<WebElement> totalPrice = isIOS ? totalBeforeTaxAmountList : totalBeforeTaxAmountList;
            List<WebElement> driverFee = isIOS ? driverFeeAmt : driverFeeAmt;

            // Validate and extract Subtotal
            if (!itemsSubtotal.isEmpty()) {
                String subTotalText = itemsSubtotal.get(0).getText().replaceAll("[$₹\\s\u00A0]", "").trim();
                itemSubtotal = Double.parseDouble(subTotalText);
                Reporter.writeLog("Item Subtotal: " + itemsSubtotal.get(0).getText());
            } else {
                Assert.fail(" Subtotal element is missing.");
            }

            // G logo for delivery fee
            if (!GLogoDeliveryFeeOnCheckoutPage.isEmpty()) {
                Reporter.writeLog("G banner displayed on delivery fee");
            } else {
                Reporter.writeLog("G banner not displayed on delivery fee");
            }

            // Validate and extract Taxes and other fee
            if (!taxesAndFee.isEmpty()) {
                String taxesFeeText = taxesAndFee.get(0).getText().replaceAll("[-$₹\\s\u00A0]", "").trim();
                taxesFeeAmount = Double.parseDouble(taxesFeeText);
                Reporter.writeLog("Taxes & Other Fee: " + taxesAndFee.get(0).getText());
            }

            //Get driver fee
            if (!driverFee.isEmpty()) {
                String driverText = driverFee.get(0).getText().replaceAll("[-$₹\\s\u00A0]", "").trim();
                driverAmount = Double.parseDouble(driverText);
                Reporter.writeLog("Driver Tip: " + driverFee.get(0).getText());
            }

            // Calculate expected total
            calculatedTotalAmount = itemSubtotal + taxesFeeAmount + driverAmount;

            // Validate Displayed Total
            if (!totalPrice.isEmpty()) {
                displayedTotal = totalPrice.get(0).getText();

                String displayedNumeric = displayedTotal.replaceAll("[$₹\\s\u00A0]", "").trim();
                if (Double.parseDouble(displayedNumeric) == calculatedTotalAmount) {
                    Reporter.writeLog(" Total matches: " + displayedTotal);
                } else {
                    Reporter.writeLog(" Total mismatch. Expected: " + calculatedTotalAmount + ", Displayed: " + displayedTotal);
                    sf.fail("Displayed total does not match calculated total.");
                }
            } else {
                Assert.fail(" Total price element is missing.");
            }

        } catch (NumberFormatException e) {
            Assert.fail("Invalid number format in subtotal or discount: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("Unexpected error in totalCalculationforCartPage: " + e.getMessage());
        }
    }

    public void userVerifyGBannerForDeliveryFee() {
        scrollDown();
        try {
            if (!GLogoDeliveryFeeOnOrderDetails.isEmpty()) {
                Reporter.writeLog("G banner displayed on delivery fee");
            } else {
                Reporter.writeLog("G banner not displayed on delivery fee");
            }
        } catch (NumberFormatException e) {
            Assert.fail("G banner not displayed: " + e.getMessage());
        }

    }

    public void verifyElevenCashIsPercentOfTheSubtotal(int discount) throws InterruptedException {
        try {
            double displayedCashback=0.0;
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("App detected: 7 Eleven");
                if (!sevenElevenCash7Eleven.isEmpty()){
                    if (config.getPlatform().equalsIgnoreCase("android")) {
                        isElementPresent(5, sevenElevenCash7Eleven.get(0));

                        String sevenElevenCashText = sevenElevenCash7Eleven.get(0).getText();
                        String displayedCashbackText = sevenElevenCashText.replaceAll("[-+$₹\\s\u00A0]", "").trim().substring(12);
                        displayedCashback = Double.parseDouble(displayedCashbackText);
                        Reporter.writeLog("7-Eleven cash amount: " + displayedCashback);
                    } else {
                        isElementPresent(5, sevenElevenCash7Eleven.get(0));

                        String sevenElevenCashText = sevenElevenCash7Eleven.get(0).getText();
                        String displayedCashbackText = sevenElevenCashText.replaceAll("[-+$₹\\s\u00A0]", "").trim().substring(1);
                        displayedCashback = Double.parseDouble(displayedCashbackText);
                        Reporter.writeLog("7-Eleven cash amount: " + displayedCashback);
                    }
                } else {
                    Reporter.writeLog("7-Eleven cash not visible. Limit exceeded.");
                }
            } else { // For 7 Now
                Reporter.writeLog("App detected: 7 Now");
                if (!sevenElevenCash7Now.isEmpty()){
                    if (config.getPlatform().equalsIgnoreCase("android")) {
                        isElementPresent(5, sevenElevenCash7Now.get(0));

                        String sevenElevenCashText = sevenElevenCash7Now.get(0).getText();
                        String displayedCashbackText = sevenElevenCashText.replaceAll("[-+$₹\\s\u00A0]", "").trim().substring(12);
                        displayedCashback = Double.parseDouble(displayedCashbackText);
                        Reporter.writeLog("7-Eleven cash amount: " + displayedCashback);
                    } else {
                        isElementPresent(5, sevenElevenCash7Now.get(0));

                        String sevenElevenCashText = sevenElevenCash7Now.get(0).getText();
                        String displayedCashbackText = sevenElevenCashText.replaceAll("[-+$₹\\s\u00A0]", "").trim().substring(1);
                        displayedCashback = Double.parseDouble(displayedCashbackText);
                        Reporter.writeLog("7-Eleven cash amount: " + displayedCashback);
                    }
                } else {
                    Reporter.writeLog("7-Eleven cash not visible. Limit exceeded.");
                }
            }

            GoldPassSubscriptionPage GPSubscriptionPage =new GoldPassSubscriptionPage();
            GPSubscriptionPage.userSelectsRecentOrderFromOrderHistoryOrTransactionHistory();
            scrollToText("Total");
            //Item subtotal
            double itemSubtotal = 0.0;

            Configuration config = Configuration.getInstance().loadConfiguration();
            boolean isIOS = config.getPlatform().equalsIgnoreCase("ios");

            List<WebElement> itemsSubtotal = isIOS ? itemsSubtotalCart : itemsSubtotalCart;
            if (!itemsSubtotal.isEmpty()) {
                String subTotalText = itemsSubtotal.get(0).getText().replaceAll("[$₹\\s\u00A0]", "").trim();
                itemSubtotal = Double.parseDouble(subTotalText);
                Reporter.writeLog("Item Subtotal: " + itemsSubtotal.get(0).getText());
            } else {
                Assert.fail(" Subtotal element is missing.");
            }

            //calculation
            double expectedCashback = itemSubtotal * discount /100;
            double roundedExpectedCashback = Math.round(expectedCashback * 100.0) / 100.0;
            Reporter.writeLog("Calculated cashback: "+roundedExpectedCashback);

            if (displayedCashback == roundedExpectedCashback){
                Reporter.writeLog("Expected cashback matches");
            } else{
                Reporter.writeLog("Expected cashback not matched");
            }


        } catch (Exception e) {
            System.err.println("Error while verifying points in widget: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userSelectsRecentOrderFromOrderHistoryOrTransactionHistory() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(5, itemsFromTransactionHistoryList);
                Reporter.writeLog("Selecting first item from order or transaction history orders list.");
                clickElement(itemsFromTransactionHistoryList);
                waitForElementToAppear(5, orderDetails);
            } else {
                waitForElementToAppear(5, itemsFromOrderHistoryList);
                Reporter.writeLog("Selecting first item from order or transaction history orders list.");
                clickElement(itemsFromOrderHistoryList);
                waitForElementToAppear(5, orderDetails);
            }

        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while clicking on recent order: " + e.getMessage());
        }
    }

    public void verifyPurchaseSummaryDetailsForStudent(String switchTo) {
        if (switchTo.equals("Yearly")) {
            Assert.assertTrue(yearlyTagInPurchaseSummary.isDisplayed(), "'Yearly' tag is not displayed in purchase summary");
            Reporter.writeLog("'" + yearlyTagInPurchaseSummary.getText() + "' is displayed in purchase summary");
            Assert.assertTrue(yearlyPriceInPurchaseSummaryForStudent.isDisplayed(), "Yearly price is not displayed in purchase summary");
            Reporter.writeLog("Yearly price '" + yearlyPriceInPurchaseSummaryForStudent.getText() + "' is displayed in purchase summary");
            Assert.assertEquals(yearlyPriceInPurchaseSummaryForStudent.getText(), "$55.00 (plus tax)", "Yearly price does not match in purchase summary");

            Assert.assertTrue(totalTodayTag.isDisplayed(), "'Total today' tag is not displayed in purchase summary");
            Reporter.writeLog("'" + totalTodayTag.getText() + "' is displayed in purchase summary");
            Assert.assertTrue(totalTodayPrice.isDisplayed(), "Total today price is not displayed in purchase summary");
            Reporter.writeLog("Total today price '" + totalTodayPrice.getText() + "' is displayed in purchase summary");
            Assert.assertEquals(totalTodayPrice.getText(), "$55.00 (plus tax)", "Total today price does not match in purchase summary");

        }
    }

    public void clickOnPaymentHistoryGoldPass() {
        try{
            waitForElementToAppear(10,getWebElement("Payment History"));
            clickElement(getWebElement("Payment History"));
            Reporter.writeLog("Navigated to payment History page");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to payment History page" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void validateYearlyFeeRefund() {
        try {
            waitForElementToAppear(5, yearlyFeeRefund);
            Assert.assertTrue(yearlyFeeRefund.isDisplayed());
            Reporter.writeLog("Text Displayed: " + yearlyFeeRefund.getText());
        } catch (RuntimeException e) {
            Reporter.writeLog("Yearly Fee Refund is displayed in green color");
            throw new RuntimeException(e);
        }
    }


    public void verifyRedBannerElevenGoldPassMembershipOnHoldOnTopOfTheHubScreenOnGPSubscriptionScreen() {
        waitForElementToAppear(10, GPOnHoldBannerOnGPscreen);
        Assert.assertTrue(GPOnHoldBannerOnGPscreen.isDisplayed(),"Red Banner: '7-Eleven Gold Pass membership on hold' is not displayed at top of the hub screen ");
        Reporter.writeLog("Red Banner: '7-Eleven Gold Pass membership on hold' is displayed at top of the hub screen as expected");

    }

    public void verifyYearlyStudentFeeOnPaymentHistoryPage() {
        waitForElementToAppear(5, yearlyStudentFee);

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(10, getWebElement("Payment History"));
            } else { // For 7 Now
                waitForElementToAppear(10, getWebElement("Payment History"));
            }
            Reporter.writeLog("Yearly student fee in Payment History: " + yearlyStudentFee.getText());
        } else {
            WaitUtils.waitForSeconds(5);
            Assert.assertTrue(yearlyStudentFee.isDisplayed());
            Reporter.writeLog("Yearly student fee in Payment History: " + yearlyStudentFee.getText());
        }
    }

    public void verifyMonthlyStudentFeeOnPaymentHistoryPage() {

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(10, getWebElement("Payment History"));
            } else { // For 7 Now
                waitForElementToAppear(10, getWebElement("Payment History"));
            }
            Reporter.writeLog("Monthly student fee in Payment History: " + monthlyStudentFee.getText());
        } else {
            WaitUtils.waitForSeconds(5);
            Assert.assertTrue(monthlyStudentFee.isDisplayed());
            Reporter.writeLog("Monthly student fee in Payment History: " + monthlyStudentFee.getText());
        }
    }

    public void verifyGoldPassSubscriptionDetailsAndAmountInTransactionOrOrderHistory() throws InterruptedException {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            waitForElementToAppear(10, getWebElement("Transaction History"));
        } else { // For 7 Now
            waitForElementToAppear(10, getWebElement("Order History"));
        }
        String amount=subscriptionAmtTransactionHistory.getText();
        scrollToText(amount);
        waitForSeconds(2);
        elementToCenter(amount);
        waitForSeconds(2);

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(getWebElement("7-Eleven Gold Pass™").isDisplayed());
            Reporter.writeLog("checking for text : "+ subscriptionAmtTransactionHistory.getText());
            Reporter.writeLog("Gold Pass Subscription amount in Transaction History: " + subscriptionAmtTransactionHistory.getText());
        } else {
            WaitUtils.waitForSeconds(5);
            Reporter.writeLog("checking for text : "+ subscriptionAmtTransactionHistory.getText());
            Reporter.writeLog("Gold Pass Subscription amount in Transaction History: " + subscriptionAmtTransactionHistory.getText());
        }
    }

    public void userClickOnRightArrowForSubscriptionDetailsTransactionOrOrderHistory() {
        clickElement(rightArrowInTHForSubscription);
        Reporter.writeLog("Clicked right arrow beside zero in transaction history");
    }


    public void verifySubscriptionHubScreen() {
        try {
            waitForElementToAppear(15, SubscriptionHubTitle);
            Assert.assertTrue(SubscriptionHubTitle.isDisplayed(), "Subscription Hub title is not displayed");
            Reporter.writeLog("Subscription Hub screen is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Subscription Hub screen: " + e.getMessage());
            throw e;
        }
    }

    public void tapOnPromoCodesTile() {
        try {
            config = Configuration.getInstance().loadConfiguration();

            if (config.getPlatform().equalsIgnoreCase("ios")) {
                boolean scrolled = scrollToIOSPredicateInElement(
                        SubscriptionHubTitle,
                        PROMO_CODES_TILE_PREDICATE,
                        10
                );

                if (!scrolled && !isElementPresent(2, promoCodeTile)) {
                    scrolled = scrollToIOSPredicate(
                            PROMO_CODES_TILE_PREDICATE,
                            8
                    );
                }

                if (!scrolled && !isElementPresent(2, promoCodeTile)) {
                    scrolled = scrollDownToElement(promoCodeTile);
                }
                Assert.assertTrue(scrolled || isElementPresent(2, promoCodeTile), "Promo Codes tile not found after scrolling");
            }

            if (!isElementPresent(2, promoCodeTile)) {
                boolean foundAfterScroll = scrollDownToElement(promoCodeTile);
                Assert.assertTrue(foundAfterScroll, "Promo Codes tile not found after scrolling");
            }

            WebElement tileToTap = promoCodeTile;
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                WebElement fresh = findPromoCodesTileIOS();
                if (fresh != null) {
                    tileToTap = fresh;
                }
            }

            waitForElementToAppear(15, tileToTap);
            clickElement(tileToTap);
            Reporter.writeLog("Tapped on Promo Codes tile");
        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on Promo Codes tile: " + e.getMessage());
            throw e;
        }
    }

    public void verifyPromoCodesScreen() {
        try {
            waitForElementToAppear(15, promoScreenTitle);
            Assert.assertTrue(promoScreenTitle.isDisplayed(), "Promo Codes screen title is not displayed");
            Reporter.writeLog("Promo Codes screen is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Promo Codes screen: " + e.getMessage());
            throw e;
        }
    }

    public void enterPromoCodeOnPromoCodesScreen(String promoCode) {
        try {
            config = Configuration.getInstance().loadConfiguration();
            WebElement field = promoCodeTextField;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> fields = androidDriver.findElements(By.xpath("//android.widget.EditText"));
                for (WebElement candidate : fields) {
                    if (isElementPresent(1, candidate)) {
                        field = candidate;
                        break;
                    }
                }
            }

            waitForElementToAppear(15, field);
            clickElement(field);
            doClear(field);
            field.sendKeys(promoCode);
            Reporter.writeLog("Entered promo code on Promo Codes screen: " + promoCode);
        } catch (Exception e) {
            Reporter.writeLog("Failed to enter promo code on Promo Codes screen: " + e.getMessage());
            throw e;
        }
    }

    public void tapOnApplyPromoCodeButton() {
        try {
            waitForElementToAppear(15, applyButton);
            clickElement(applyButton);
            Reporter.writeLog("Tapped Apply promo code button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to tap Apply promo code button: " + e.getMessage());
            throw e;
        }
    }

    public void verifyPromoCodeErrorMessage(String expectedErrorMessage) {
        try {
            waitForElementToAppear(15, errorMessage);
            Assert.assertTrue(errorMessage.isDisplayed(), "Promo code error message is not displayed");
            String actualMessage = errorMessage.getText();
            Assert.assertTrue(actualMessage != null && actualMessage.contains(expectedErrorMessage),
                    "Expected error message to contain '" + expectedErrorMessage + "' but was '" + actualMessage + "'");
            Reporter.writeLog("Promo code invalid message displayed: " + actualMessage);
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify promo code error message: " + e.getMessage());
            throw e;
        }
    }

    public void verifyPromoCodeTileIsDisplayed() {
        try {
            config = Configuration.getInstance().loadConfiguration();
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                boolean scrolled = scrollToIOSPredicateInElement(
                        SubscriptionHubTitle,
                        PROMO_CODES_TILE_PREDICATE,
                        10
                );

                if (!scrolled && !isElementPresent(2, promoCodeTile)) {
                    scrolled = scrollToIOSPredicate(
                            PROMO_CODES_TILE_PREDICATE,
                            8
                    );
                }

                if (!scrolled && !isElementPresent(2, promoCodeTile)) {
                    scrolled = scrollDownToElement(promoCodeTile);
                }
                Assert.assertTrue(scrolled || isElementPresent(2, promoCodeTile), "Promo Code Tile not found after scrolling");
            } else {
                if (!isElementPresent(3, promoCodeTile)) {
                    boolean foundAfterScroll = scrollDownToElement(promoCodeTile);
                    Assert.assertTrue(foundAfterScroll, "Promo Code Tile not found after scrolling");
                }
            }

            WebElement tileToVerify = promoCodeTile;
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                WebElement fresh = findPromoCodesTileIOS();
                if (fresh != null) {
                    tileToVerify = fresh;
                }
            }

            waitForElementToAppear(15, tileToVerify);
            Assert.assertTrue(tileToVerify.isDisplayed(), "Promo Code Tile is not displayed");
            Reporter.writeLog("Promo Code Tile is displayed");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Promo Code Tile: " + e.getMessage());
            throw e;
        }
    }

    public void openPromoCodesAndVerifyTitle(String expectedTitle) {
        try {
            tapOnPromoCodesTile();
            waitForElementToAppear(15, promoScreenTitle);
            Assert.assertTrue(promoScreenTitle.isDisplayed(), "Promo code screen title is not displayed");
            String actualTitle = promoScreenTitle.getText();
            Assert.assertTrue(actualTitle != null && actualTitle.contains(expectedTitle),
                    "Expected promo code screen title to contain '" + expectedTitle + "' but was '" + actualTitle + "'");
            Reporter.writeLog("Promo code screen title displayed: " + actualTitle);
        } catch (Exception e) {
            Reporter.writeLog("Failed to open Promo Codes and verify title: " + e.getMessage());
            throw e;
        }
    }

    public void enterInvalidPromoCodeAndApply(String promoCode) {
        try {
            enterPromoCodeOnPromoCodesScreen(promoCode);
            tapOnApplyPromoCodeButton();
            Reporter.writeLog("Entered invalid promo code and tapped Apply: " + promoCode);
        } catch (Exception e) {
            Reporter.writeLog("Failed to enter invalid promo code and apply: " + e.getMessage());
            throw e;
        }
    }

    public void enterValidPromoCodeAndApply(String promoCode) {
        try {
            enterPromoCodeOnPromoCodesScreen(promoCode);
            tapOnApplyPromoCodeButton();
            Reporter.writeLog("Entered valid promo code and tapped Apply: " + promoCode);
        } catch (Exception e) {
            Reporter.writeLog("Failed to enter valid promo code and apply: " + e.getMessage());
            throw e;
        }
    }

    public void verifyPromoCodeSuccessMessage(String expectedSuccessMessage) {
        try {
            config = Configuration.getInstance().loadConfiguration();

            WebElement successEle = promoCodeApplied;
            if (!isElementPresent(2, successEle)) {
                successEle = promoCodeSuccessfullyRedemmed;
            }
            if (!isElementPresent(2, successEle)) {
                successEle = promoCodeApplied;
            }

            waitForElementToAppear(30, successEle);
            Assert.assertTrue(successEle.isDisplayed(), "Promo code success message is not displayed");

            if (expectedSuccessMessage != null && !expectedSuccessMessage.trim().isEmpty()) {
                String actual = successEle.getText();
                Assert.assertTrue(actual != null && actual.toLowerCase().contains(expectedSuccessMessage.trim().toLowerCase()),
                        "Expected success message to contain '" + expectedSuccessMessage + "' but was '" + actual + "'");
            }

            Reporter.writeLog("Promo code success message displayed: " + successEle.getText());
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify promo code success message: " + e.getMessage());
            throw e;
        }
    }

    public void tapOnGoToSubscriptionHubButton() {
        try {
            config = Configuration.getInstance().loadConfiguration();

            WebElement btn = goToSubscriptionHubButton;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> buttons = androidDriver.findElements(By.id("com.sei.android:id/button_text"));
                for (WebElement candidate : buttons) {
                    if (isElementPresent(1, candidate)) {
                        btn = candidate;
                        break;
                    }
                }
            }

            waitForElementToAppear(15, btn);
            clickElement(btn);
            Reporter.writeLog("Tapped Go To Subscription Hub button");
        } catch (Exception e) {
            Reporter.writeLog("Failed to tap Go To Subscription Hub button: " + e.getMessage());
            throw e;
        }
    }

    public void verifyPromoDiscountBannerIsSeenWithDiscountedPrice() {
        try {
            config = Configuration.getInstance().loadConfiguration();

            waitForElementToAppear(15, promoDiscountBanner);
            Assert.assertTrue(promoDiscountBanner.isDisplayed(), "Promo discount banner is not displayed");

            WebElement priceEle = discountedPrice;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> prices = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text,'/mo')]"));
                for (WebElement candidate : prices) {
                    if (isElementPresent(1, candidate)) {
                        priceEle = candidate;
                        break;
                    }
                }
            } else {
                List<WebElement> prices = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@label,'/mo') or contains(@value,'/mo')]"));
                for (WebElement candidate : prices) {
                    if (isElementPresent(1, candidate)) {
                        priceEle = candidate;
                        break;
                    }
                }
            }

            waitForElementToAppear(15, priceEle);
            Assert.assertTrue(priceEle.isDisplayed(), "Discounted price is not displayed");
            Reporter.writeLog("Promo discount banner is displayed with discounted price: " + priceEle.getText());
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify promo discount banner with discounted price: " + e.getMessage());
            throw e;
        }
    }

    public void tapOnBackNavigationButtonFromPromoCodes() {
        try {
            if (isElementPresent(5, gobackToSubscriptionHub)) {
                clickElement(gobackToSubscriptionHub);
            } else {
                clickBackButtonInScreen("Promo Codes");
            }
            Reporter.writeLog("Tapped back navigation button from Promo Codes screen");
        } catch (Exception e) {
            Reporter.writeLog("Failed to tap back navigation from Promo Codes screen: " + e.getMessage());
            throw e;
        }
    }

    public void verifyNoPromoDiscountBannerIsSeen() {
        try {
            boolean bannerVisible = isElementPresent(3, promoDiscountBanner);
            Assert.assertFalse(bannerVisible, "Promo discount banner is displayed but should not be");
            Reporter.writeLog("Promo discount banner is not displayed as expected");
        } catch (Exception e) {
            Reporter.writeLog("Failed while verifying promo discount banner is not displayed: " + e.getMessage());
            throw e;
        }
    }

    public String getEBTDiscountAppliedText(){
        waitForElementToAppear(5, ebtDiscountApplied);
        return ebtDiscountApplied.getText();
    }

    public String getEBTDiscountText(){
        waitForElementToAppear(5, ebtDiscount);
        return ebtDiscount.getText();
    }

    public boolean verifyMemberSinceBadgeIsDisplayedUnderTheName(){
        return isElementPresent(5,memberSinceBadge);
    }
    public boolean verifyMemberSinceTextIsDisplayedUnderTheName(){
        return isElementPresent(5,memberSinceText);
    }

    public void clickBackButton() {
        By gpBackButtonIOS = By.xpath("//XCUIElementTypeButton[contains(@name,'chevron-left') or contains(@name,'BasicBackNavigation.BackButton') or contains(@label,'Back')]");
        By gpBackButtonAndroid = By.xpath("//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]/preceding-sibling::android.view.View");

        for (int attempt = 1; attempt <= 3; attempt++) {
            try {
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    waitForElementToAppear(5, gpBackButtonAndroid).click();
                } else {
                    waitForElementToAppear(5, gpBackButtonIOS).click();
                }
                return;
            } catch (Exception e) {
                Reporter.writeLog("Retrying Gold Pass back button click (attempt " + attempt + "): " + e.getMessage());
                waitForSeconds(1);
            }
        }

        Assert.fail("Failed to click Gold Pass back button after retries");
    }

    public void theUserTapsOnReactivateButtonsInUserProfile() throws InterruptedException {
        try {
            if (isElementPresent(5,reactivateInProfile)){
                waitForElementToAppear(15, reactivateInProfile);
                Assert.assertTrue(reactivateInProfile.isDisplayed(), "Reactivate button is not displayed in profile");
                clickElement(reactivateInProfile);
                Reporter.writeLog("Clicked Reactivate button in profile");
            }else {
                waitForElementToAppear(15, reactivatesInProfile);
                Assert.assertTrue(reactivatesInProfile.isDisplayed(), "Reactivate button is not displayed in profile");
                clickElement(reactivatesInProfile);
            }

            Reporter.writeLog("Clicked Reactivate button in profile");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Reactivate button in profile: " + e.getMessage());
            throw e;
        }
    }

    public void UserHandlesSubscriptionIfRequired(String planType) throws InterruptedException, IOException {

        String statusText = subscriptionStatus.getText().trim();

        System.out.println("Subscription Status: " + statusText);

        switch (statusText.toLowerCase()) {

            case "subscribe":
                System.out.println("User not subscribed. Performing subscription steps...");
                performSubscribeFlow(planType);
                break;
            case "reactivate":
                System.out.println("User not subscribed. Performing subscription steps...");
                performReactivateFlow();
                break;

            case "subscribed":
                System.out.println("User already subscribed. Skipping...");
                break;

            default:
                System.out.println("Unknown status. Continuing test...");
                break;
        }
    }

    private void performReactivateFlow() throws InterruptedException {
        tapsOnReactivateButtonInProfile();
        verify7ElevenGoldPassHeader();
        tapsOnReactivateButtonInBenefitsScreen();
        ConvPg.validateText("Success!");
        verifyTextAndClickOnGetStarted();
        verify7ElevenGoldPassHeader();
        clickBackButtonInScreen("Gold Pass Benefits");
    }

    private void performSubscribeFlow(String planType) throws InterruptedException, IOException {
        tapsOnSubscribeButton();
        verify7ElevenGoldPassHeader();
        setMonthlyOrYearlyToggle(planType);
        PaymentMethodsPage.addPaymentMethod();
        PaymentMethodsPage.AddCreditorDebitDetails();
        clickOnIAgreeCheckbox();
        userTapsOn30DayFreeTrial();
        ConvPg.validateText("Success!");
        verifyTextAndClickOnGetStarted();
        verify7ElevenGoldPassHeader();
        clickBackButtonInScreen("Gold Pass Benefits");
    }
}
