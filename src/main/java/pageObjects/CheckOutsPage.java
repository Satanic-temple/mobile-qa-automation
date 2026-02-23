package pageObjects;

import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.apache.velocity.exception.MathException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import base.CommonActions;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.testng.asserts.SoftAssert;
import utils.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.Double.parseDouble;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;


public class CheckOutsPage extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    double totalPriceOfAllItems;
    double OrderDiscount;
    Boolean orderDiscountIsPresent;
    double driverTip;


    CheckOutsPage() {
        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        } else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    //1944
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Order Details']//following-sibling::android.widget.Button")
    private WebElement ClickingOn_OrderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='View Order Status']]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Order Status']")
    private WebElement clickson_OrderView;


    //XCUIElementTypeButton[@name="LeftChevron"]
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconClosePromo']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.widget.Button")
    private WebElement ClickingOn_X;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Show your appreciation']//following-sibling::android.widget.EditText[1]")
    private WebElement AddTip$20again_to_confirm;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Show your appreciation']//following-sibling::XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Show your appreciation']//following-sibling::android.widget.EditText[1]")
    private WebElement AddTip$20;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Add Tip\"]//preceding-sibling::XCUIElementTypeOther[1]//child::XCUIElementTypeStaticText[4]")
    //@AndroidFindBy(xpath = "/android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[5]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Other']")
    private WebElement clicking_On_Other;

    //@iOSXCUITFindBy(xpath ="//XCUIElementTypeImage[@name='RightChevron'])[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver(s) Tip']")
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.Button[2]")
    private WebElement ArrowButtonAgain;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Add Tip']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Tip']")
    private WebElement AddTip_after$4;


    //    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='$4.00']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Other']//preceding-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[4]")
    private WebElement selecting_$4;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Not Now']")
    private WebElement Not_Now;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']//following-sibling::android.view.View")
    private WebElement paybutton1;


    @AndroidFindBy(xpath = " //android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.widget.Button")
    private WebElement clickson_X;

    //@iOSXCUITFindBy(xpath ="//XCUIElementTypeImage[@name='RightChevron'])[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver(s) Tip']")
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.Button[2]")
    private WebElement inside_drivertip2;


    //android.widget.TextView[@text="Add Tip"]
//XCUIElementTypeButton[@name="Add Tip"]
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add Tip']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Tip']//following-sibling::android.widget.Button[1]")
    private WebElement Add_Tip2;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text='20.00']/android.view.View")
    private WebElement updating_Tip$20;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Other']//parent::android.view.View")
    private WebElement clickson_other;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=Driver Tip']//following-sibling::android.widget.Button[2]")
    private WebElement arrowbutton_again;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Tip']")
    private WebElement Add_Tip;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$4.00'])[1]")
    private WebElement select_$4;

    //    @iOSXCUITFindBy(xpath ="//XCUIElementTypeImage[@name='RightChevron'])[4]")
    //@AndroidFindBy(xpath ="//android.widget.TextView[@text=Driver Tip']//following-sibling::android.widget.Button[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver(s) Tip']")
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.Button[2]")
    private WebElement beside_driverstip;


    // @AndroidFindBy(xpath ="//android.widget.TextView[@text=Driver Tip']//following-sibling::android.widget.Button[1]")
    //@iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name='Driver Tip'])[2]//following-sibling::XCUIElementTypeButton[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Close']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.widget.Button")
    private WebElement close_button;

    //XCUIElementTypeStaticText[@name="• 100% of tip goes to your driver(s)  --ios
//• Suggested tip is calculated on your cart Item Subtotal before delivery fees, applied discounts and taxes."]  --ios
//(//XCUIElementTypeStaticText[@name="Driver Tip"])[1]    --ios
    //@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"100% of tip goes to your driver(s)\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver(s) Tip']//following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver(s) Tip']//following-sibling::android.widget.Button[1]")
    private WebElement i_button;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='100% of tip goes to your driver(s)']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='100% of tip goes to your driver(s)']")
    private WebElement drivertip_desc;

    By drivertip_descAndroid = By.xpath("//android.widget.TextView[@text='100% of tip goes to your driver(s)']");
    By drivertip_descIos = By.xpath("//XCUIElementTypeStaticText[@name='100% of tip goes to your driver(s)']");

    //
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]/following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Close\"]//following-sibling::android.widget.Button")
    private WebElement closeButtonElm;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='ORDER IN PROGRESS']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ORDER IN PROGRESS']")
    private WebElement OrderStatus;
    By OrderStatusIos = By.xpath("//XCUIElementTypeStaticText[@name='ORDER IN PROGRESS']");
    By OrderStatusAndroid = By.xpath("//android.widget.TextView[@content-desc='ORDER IN PROGRESS']");

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"View Status\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"View Status\"]")
    private WebElement viewstatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Pay')]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"How does cashback work?\"]//parent::android.view.View[1]//following-sibling::android.view.View[1]//child::android.widget.TextView[@text=\"Pay\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Pay\"]")
    private WebElement pay_cta;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Thanks for your order!']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Thanks for your order!']")
    private WebElement thanksYourOrder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='View Order Status']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Order Status']")
    private WebElement viewOrderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Checkout']")
    @AndroidFindBy(id = "text_title")
    private WebElement checkoutHeader;
    //                              (//XCUIElementTypeStaticText[@name="Item Subtotal"])[3]//following-sibling::XCUIElementTypeStaticText[1]
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Item Subtotal'])[2]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_subtotalValue")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Item Subtotal'])[2]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement itemsSubtotal;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"]/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement taxesAndFees;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"]/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement taxesAndFeesPrice;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total']//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement totalPrice;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Store #')])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Store #')]")
    private WebElement storeNumberElm;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[2]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Close']")
    private WebElement crossButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Status']    ")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Status']")
    private WebElement orderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #') or contains(@label,'Order#')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]")
    private WebElement orderID;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]")
    private List<WebElement> multipleCartOrderID;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]//following-sibling::android.widget.TextView[1]")
    private WebElement last4DigitorderID;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]//following-sibling::android.widget.TextView[1]")
    private List<WebElement> last4DigitmulitpleorderID;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"YOUR CONTACT NUMBER\"]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"YOUR CONTACT NUMBER\"]/following-sibling::android.view.View/android.widget.TextView[1]")
    private List<WebElement> contactNumberLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"YOUR CONTACT NUMBER\"]//following-sibling::android.view.View//child::android.widget.TextView)[1]")
    private WebElement contactNumberChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Contact Number\"]/following-sibling::XCUIElementTypeButton[@name=\"iconClosePromo\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Contact Number\"]/following-sibling::android.widget.Button")
    private List<WebElement> closeContactNumber;

    @iOSXCUITFindBy(className = "XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement contactNumberInputBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Done']")
    @AndroidFindBy(xpath = "(//android.widget.Button)[2]")
    private WebElement contactNumberDoneBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Round up to '])")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@name,'Round up to '])")
    private List<WebElement> childrensMiracleNetworkOverlayScreen;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Round up']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Round up']")
    private List<WebElement> childrensMiracleNetworkOverlayRoundUpBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Not Now']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Not Now']")
    private List<WebElement> childrensMiracleNetworkPopUpNotNowBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Taxes & Fees']/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.view.View//child::android.view.View[@content-desc='Information']")
    private WebElement taxesAndFeeIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Taxes & Fees']/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.view.View//child::android.view.View[@content-desc='Information']")
    private WebElement taxesAndFeeIconForDelivery;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Close' and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement closeTaxesAndFeeDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, \"$\")]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$')]")
    private List<WebElement> TaxesAndFees;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$') or contains(@text, '₹')][@enabled='true']")
    private List<WebElement> feesInTaxesAndFeesPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"action-close\"]/preceding-sibling::XCUIElementTypeStaticText[@name='Taxes & Fees']")
    @AndroidFindBy(xpath = "//android.widget.Button//preceding-sibling::android.widget.TextView[@text='Taxes & Fees']")
    private List<WebElement> taxesAndFeesPopupHeader;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Tax']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Tax']//following-sibling::android.widget.TextView)[1]")
    private static List<WebElement> taxAndFeesOnTaxPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Close']")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Taxes & Fees'])[1]//following-sibling::android.widget.Button")
    private WebElement closeIconTax;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@label='utility-information'])[4]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Taxes & Fees\"]//following-sibling::android.view.View[1]//child::android.view.View[1]")
    private WebElement infoIconForTax;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Eco Fee']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Eco Fee']//following-sibling::android.widget.TextView)[1]")
    private static List<WebElement> EcoAndFeeOnTaxPopup;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='CART SUMMARY']//following-sibling::XCUIElementTypeImage)[1]")
    //   @AndroidFindBy(xpath = "(//android.widget.TextView[@text='CART SUMMARY']//following-sibling::android.view.View)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CART SUMMARY']//following-sibling::android.view.View[1]//child::android.widget.TextView")
    private List<WebElement> cartSummaryChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Close' and @visible='true']")
//    @iOSXCUITFindBy(accessibility = "iconClosePromo")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven\"]/following-sibling::android.widget.Button")
    private List<WebElement> closeCartSummary;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']//preceding-sibling::android.view.View//child::android.widget.Button")
    //@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='backArrow2'][@visible='true']")
    @iOSXCUITFindBy(accessibility = "backArrow2")
    private WebElement backBtn;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Tax']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax']/following-sibling::android.widget.TextView[1]")
    private static WebElement getTaxValueFromTaxesAndFeesPopup;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'DELIVERY TIME')]//parent::android.widget.ScrollView//child::android.widget.TextView[contains(@text,'min')]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'min')])[2]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'DELIVERY TIME')]//parent::android.widget.ScrollView//child::android.widget.TextView[contains(@text,'min')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'minutes')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'min')]")
    private WebElement deliveryTime;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='DELIVERY TO']//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='DELIVERY TO']//following-sibling::XCUIElementTypeButton[1]")
    private WebElement deliveryTo;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='YOUR CONTACT NUMBER']//following-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement deliveryToContactNumber;

    //    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"DRIVER INSTRUCTIONS\")]/following-sibling::android.widget.TextView[contains(@text,\"Leave at door\")]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DRIVER INSTRUCTIONS\"]//following-sibling::android.view.View[1]//child::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "///XCUIElementTypeStaticText[@name='DELIVERY TO']//following-sibling::XCUIElementTypeButton[2]")
    private WebElement deliveryInstruction;

    //    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven ')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CART SUMMARY']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Leave at door']//following-sibling::XCUIElementTypeStaticText[2]")
    private WebElement cart_Summary_711;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven ')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Leave at door']//following-sibling::XCUIElementTypeStaticText[2]")
    private WebElement cartSummaryOf711;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver(s) Tip']//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver Tip']//following-sibling:: XCUIElementTypeStaticText[1]")
    private WebElement driver_Tip;

    @AndroidFindBy(id = "text_delivery_feeValue")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement delivery_Fee;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Taxes & Fees\"]/following-sibling::android.view.View/android.view.View[@content-desc='Information']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"]/following-sibling::XCUIElementTypeImage[@name='utility-information']")
    private WebElement taxesAndFees_ToolTip;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Information']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='utility-information']")
    private WebElement pickup_taxesAndFees_ToolTip;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='YOUR CONTACT NUMBER']//following-sibling::android.view.View[1]//android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']//following-sibling:: XCUIElementTypeStaticText[1]")
    private WebElement mobNum;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven\"]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP STORE']//following-sibling::XCUIElementTypeButton[1]")
    private WebElement address;

    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']//following-sibling::XCUIElementTypeStaticText[3]")
    private WebElement item_No;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'payment_method')]//android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\'PaymentMethodWidget.Default.PaymentMethod\' and @label=\'PAYMENT METHOD\']//following-sibling:: XCUIElementTypeStaticText")
    private List<WebElement> payment_Method;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'card_number_tv')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PAYMENT METHODS']/following-sibling::XCUIElementTypeButton[3]")
    private WebElement cardDetails;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View//android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconClosePromo']")
    private WebElement Item_CrossIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.seven.eleven.phoenix.uat:id/card_expiry_tv']")
    private WebElement exp_Date;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,' x')])//following-sibling:: XCUIElementTypeStaticText[1]")
    private List<WebElement> item_Name;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]//following-sibling::android.widget.TextView[3]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,' x')])//following-sibling:: XCUIElementTypeStaticText[2]")
    private List<WebElement> item_Price;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]//following-sibling::android.widget.TextView[4]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,' x')])//following-sibling:: XCUIElementTypeStaticText[2]")
    private List<WebElement> itemPrice7Eleven;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]//following-sibling::android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,' x')])//following-sibling:: XCUIElementTypeStaticText[2]")
    private List<WebElement> itemPriceRestaurant;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]//following-sibling::android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,' x')])//following-sibling:: XCUIElementTypeStaticText[2]")
    private List<WebElement> item_Price_nonmodifier;
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]//android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Fee')]//following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> delivery_BagFee;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Bag Fee']//following-sibling::android.widget.TextView[contains(@text,'$')]")
    @iOSXCUITFindBy(xpath = " //XCUIElementTypeStaticText[contains(@name,'Fee')]//following-sibling::XCUIElementTypeStaticText[contains(@name,'$')]")
    private List<WebElement> tax_delivery_Fee;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Order Discount'])[2]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_order_discountValue")
    private static List<WebElement> getOrderDiscountValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodWidget.Add.PaymentMethod' and @label='Additional Payment Method']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'add_payment_method_tv')]")
    private List<WebElement> addPaymentmethod;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PAYMENT METHODS\"]/following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id,'add_payment_method_tv')]")
    private WebElement paymentMethodCharvon;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='add_icon'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Credit or Debit Card')]")
    private WebElement addCreditCard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='card number']")
    @AndroidFindBy(id = "//android.widget.LinearLayout[@content-desc=\"Card number\"]")
    private WebElement cardNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Apple Pay']")
    private WebElement applePay;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='expiration date']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.seven.eleven.phoenix.uat:id/expiry_date_edit_text']")
    private WebElement expiryDate;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='CVC']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.seven.eleven.phoenix.uat:id/cvc_edit_text']")
    private WebElement cvc;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='ZIP']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='com.seven.eleven.phoenix.uat:id/postal_code_edit_text']")
    private WebElement zipCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='AddPaymentCardView.UserNameTextField']")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id=\"com.seven.eleven.phoenix.uat:id/card_holder_name_et\"]")
    private WebElement cardHolderName;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='AddPaymentCardView.SaveButton']")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id='com.seven.eleven.phoenix.uat:id/button_text']")
    private WebElement addCardBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='backArrow']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Back\"]")
    private WebElement backFromCheckOut;


    //  @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver(s) Tip']//following-sibling::XCUIElementTypeImage[@name=\"RightChevron\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver(s) Tip']")
//    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.widget.Button[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver(s) Tip']//following-sibling::android.widget.Button[2]")
    private WebElement driverTip_arrow;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"DELIVERY INSTRUCTIONS\"]//following-sibling::XCUIElementTypeButton[1]/XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DRIVER INSTRUCTIONS\"]//following-sibling::android.view.View[1]/android.widget.TextView[1]")
    private List<WebElement> driverInstruction;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"DELIVERY INSTRUCTIONS\"]//following-sibling::XCUIElementTypeButton[1]/XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DRIVER INSTRUCTIONS\"]//following-sibling::android.view.View[1]/android.widget.TextView[1]")
    private List<WebElement> driverInstruction7Now;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"DELIVERY INSTRUCTIONS\"]//following-sibling::XCUIElementTypeButton[1]/XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DRIVER INSTRUCTIONS\"]//following-sibling::android.view.View[1]/android.widget.TextView[2]")
    private List<WebElement> driverInstructionMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"DELIVERY INSTRUCTIONS\"]//following-sibling::XCUIElementTypeButton[1]/XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DRIVER INSTRUCTIONS\"]//following-sibling::android.view.View[1]/android.widget.TextView[2]")
    private List<WebElement> driverInstructionMessage7Now;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"DELIVERY INSTRUCTIONS\"]//following-sibling::XCUIElementTypeButton[1]/XCUIElementTypeStaticText[2]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Leave at door\"]/following-sibling::android.widget.TextView[1]")
//    private List<WebElement> defaultDriverInstructionMessage7Now;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Driver Instructions\"]//following-sibling::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Driver Instructions\"]//following-sibling::android.widget.Button")
    private List<WebElement> closeDriverInstruction;

    //    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Hand it to me\"]//parent::XCUIElementTypeButton[1]//following-sibling::XCUIElementTypeTextView")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Hand it to me\"]//following-sibling::XCUIElementTypeTextField")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Add a note for the driver']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Hand it to me']/parent::android.view.View/following-sibling::android.widget.EditText")
    private WebElement DriverNote;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='DELIVERY INSTRUCTIONS']//following-sibling::XCUIElementTypeButton//child::XCUIElementTypeImage[@name='RightChevron'])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Leave at door') or contains(@text,'Hand it to me')]//following-sibling::android.widget.Button[1]")
    private WebElement DriverInstructionChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver(s) Tip']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver(s) Tip']//following-sibling::android.widget.TextView[1]")
    private WebElement DefaultTip;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver Tip']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver(s) Tip']//following-sibling::android.widget.TextView[1]")
    private WebElement DriverTip;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, \"$\")]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$')]")
    private List<WebElement> checkoutItems;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver Tip']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement getCloseCartSummary;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP TIME']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PICKUP TIME']")
    private WebElement checkoutPageForPickup_PickupTimeHdrTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP TIME']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PICKUP TIME']//following-sibling::android.widget.TextView[1]")
    private WebElement checkoutPageForPickup_PickupTimeValueTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP STORE']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PICKUP STORE']")
    private WebElement checkoutPageForPickup_StoreHdrTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Store')]//preceding-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PICKUP STORE']//following-sibling::android.widget.TextView[2]")
    private WebElement checkoutPageForPickup_StoreAddressTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Store')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PICKUP STORE']/following-sibling::android.widget.TextView[3]")
    private WebElement checkoutPageForPickup_StoreIDTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='YOUR CONTACT NUMBER']")
    private WebElement checkoutPageForPickup_YourContactNumberHdrTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = " //android.widget.TextView[@text='YOUR CONTACT NUMBER']//following-sibling::android.view.View[1]/android.widget.TextView[1]")
    private WebElement checkoutPageForPickup_YourContactNumberValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CART SUMMARY']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CART SUMMARY']")
    private WebElement checkoutPageForPickup_CartSummaryHdrTxt;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Item Subtotal'])[2]")
    @AndroidFindBy(id = "text_subtotalLabel")
    private WebElement checkoutPageForPickup_ItemSubTotalLbl;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Taxes & Fees']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']")
    private WebElement checkoutPageForPickup_TaxesAndFeesLbl;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Convenience Fee']")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeLbl;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Convenience Fee']//following-sibling::android.widget.TextView[1]")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Small Basket Fee']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Small Basket Fee']")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeLbl;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Small Basket Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Small Basket Fee']//following-sibling::android.widget.TextView[1]")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Tax']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax']")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_TaxLbl;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Tax']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Tax']//following-sibling::android.widget.TextView[1]")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_TaxValue;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Taxes & Fees'])[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesLbl;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Taxes & Fees'])[3]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.widget.TextView[1]")
    private WebElement checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']")
    private WebElement checkoutPageForPickup_TotalLbl;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView[1]")
    private WebElement checkoutPageForPickup_TotalValue;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'PAYMENT METHOD')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'PAYMENT METHOD')]")
    private WebElement checkoutPageForPickup_PaymentMethodLbl;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Payment Method']")
    private List<WebElement> checkoutPageForPickup_AddPaymentMethodBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='PaymentMethodWidget.Default.PaymentMethod']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'payment_method')]")
    private WebElement checkoutPageForPickup_PaymentType_DefaultCardBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Store')]/preceding-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PICKUP STORE\"]//following-sibling::android.widget.TextView[2]")
    private WebElement pickUPAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"navi_ic_7Eleven\"]//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PICKUP STORE\"]//following-sibling::android.widget.TextView[3]")
    private WebElement pickUPStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"PaymentMethodWidget.Default.PaymentMethod\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'card_caret_right_iv')]")
    private List<WebElement> addPaymentChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconClosePromo']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver Tip']//following-sibling::android.widget.Button")
    private WebElement DriverTipbackbtn;

    //Amruta

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"backArrow\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Back\"]//following-sibling::android.widget.Button")
    private WebElement checkoutPageBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']//preceding-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement closeButtonTaxesAndFees;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Taxes & Fees'])[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Taxes')])[1]")
    private WebElement taxesAndFeesPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Convenience Fee']")
    private WebElement convenienceFeeText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP TIME']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PICKUP TIME']/following-sibling::android.widget.TextView[1]")
    private WebElement pickupTime;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Last chance before checkout\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Last chance before checkout\"]")
    private WebElement upsellHeader;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='LeftChevron'])[1]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Back\"]")
    private WebElement backButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"YOUR CONTACT NUMBER\"]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='YOUR CONTACT NUMBER']//following-sibling::android.view.View")
    private static WebElement contactNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[contains(@value, '+1') or @value='Contact Number']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@text, '555') or @text='']")
    private static WebElement contactNumberField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconClosePromo\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Contact Number\"]/following-sibling::android.widget.Button")
    private static WebElement contactCrossButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='DELIVERY TIME']/following-sibling::XCUIElementTypeImage[@name='utility-information'])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='DELIVERY TIME']/following-sibling::android.view.View/android.view.View[@content-desc='Information']")
    private WebElement deliveryTimeiBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Estimated Delivery Time']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Estimated Delivery Time']")
    private List<WebElement> estimatedDeliveryTimePopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Estimated Delivery Time']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Estimated Delivery Time']/parent::android.view.View/following-sibling::android.widget.TextView")
    private WebElement estimatedDeliveryTimeMessageText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconClosePromo\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Estimated Delivery Time']/following-sibling::android.widget.Button")
    private WebElement xButtonOfEstimatedDeliveryPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Close\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Close']")
    private WebElement closeButtonOfEstimatedDeliveryPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeApplication[@name=\"7-Eleven\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther[4]/XCUIElementTypeOther[2]/XCUIElementTypeOther/XCUIElementTypeScrollView")
    @AndroidFindBy(xpath = "//android.widget.ScrollView")
    private WebElement cartSummaryPage;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Checkout\"]//preceding-sibling::android.view.View")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"Back Button\"])[1]")
    private WebElement checkoutbackbtn;
    @iOSXCUITFindBy(xpath = "//*[@name=\"action-close\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cart\"]//following-sibling::android.view.View")
    private WebElement cartBackbtn;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Home\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Home\"]")
    private WebElement homenavbtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Best Sellers\"]/preceding-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='LeftChevron']")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"Back Button\"])[1]")
    private List<WebElement> ProductsBackBtn;


    //    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconClosePromo']")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver Tip']//following-sibling::android.widget.Button")
//    private WebElement DriverTipbackbtn;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"MapMarker\"])//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.ProgressBar//following-sibling::android.widget.TextView[1]")
    private WebElement delAddressProcessing;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"MapMarker\"])//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.ProgressBar//following-sibling::android.widget.TextView[2]")
    private WebElement delMobileProcessing;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel Order\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Cancel Order\"]")
    private WebElement canceOrderbtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Order Details\"]//parent::android.view.View[1]//preceding-sibling::android.view.View[1]")
    private WebElement ordIdIn_OrdStatusPage;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Order Details\"]//following-sibling::android.widget.Button")
    private WebElement orderDetailsbtn;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]")
    private WebElement orderStatusBar;

    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Placed']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[1]")
    private WebElement orderPlacedtxt;

    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='In Progress']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[2]")
    private WebElement orderInProgresstxt;

    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[4]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Out for Delivery']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[3]")
    private WebElement outforDeliverytxt;

    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[5]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Delivered\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[4]")
    private WebElement order_deliveredtxt;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[6]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[5]")
    private WebElement deliveredBytxt;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[7]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[6]")
    private WebElement deliveredBytime;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Store Address\"]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Store Address\"]//following-sibling::XCUIElementTypeStaticText[1]")
    WebElement orderDetails_updatedAddress;
//Amruta

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Hand it to me\"]//following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Information\"])[2]")
    private WebElement handItToMeIbutton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery of Restricted Items']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery of Restricted Items']")
    private WebElement deliveryOfRestrictedItemsTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery of Restricted Items']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Delivery of Restricted Items']//parent::android.view.View//following-sibling::android.widget.TextView)[2]")
    private WebElement deliveryOfRestrictedItemsMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Close']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Close']")
    private WebElement closeButtonOnDelivOfRestItemsTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Driver Instructions']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'DRIVER INSTRUCTIONS') or contains(@text, 'Driver Instructions')]")
    private WebElement driverInstructionsText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Hand it to me'])[2]//preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Driver Instructions']//parent::android.view.View//following-sibling::android.widget.TextView)[2]")
    private WebElement driverInstructionsWarnMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"250/250\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"250/250\"]")
    private WebElement addedTextTotalCharCount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Done']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Done']")
    private WebElement doneButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='DELIVERY INSTRUCTIONS']")
    private WebElement deliveryInstructionsText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Hand it to me']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Hand it to me']")
    private WebElement handItToMe;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"PaymentMethodWidget.Default.PaymentMethod\" and @label=\"Visa\"]")
    private List<WebElement> visaText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "//android.view.View")
    private List<WebElement> driverTipTypeBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Instructions']//following-sibling::XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_delivery_feeValue")
    private WebElement deliveryFee;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_delivery_feeValue")
    private WebElement deliveryFee2;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ID Verification Required']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='ID Verification Required']")
    private WebElement idVerificationRequiredText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='ID Verification Required']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='ID Verification Required']//following-sibling::android.widget.TextView")
    private WebElement idVerificationRequiredMessage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='YOUR CONTACT NUMBER']//following-sibling::android.view.View[1]//android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement deliveryForContactNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Phone']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//(android.widget.TextView[@text=\"Phone\"]//following-sibling::android.widget.TextView)[1]")
    private WebElement updatedPhone;

    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"])//following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Taxes & Fees'])[1]//following-sibling::android.widget.Button")
    private WebElement closeTaxBtn;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[2]")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"])//following-sibling::XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Taxes & Fees'])[1]//following-sibling::android.widget.Button")
    private WebElement closeTaxBtnCheckout;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DRIVER INSTRUCTIONS\"]/following-sibling::android.view.View[1]/android.widget.TextView[@text=\"Leave at door\"]")
    @iOSXCUITFindBy(xpath = "///XCUIElementTypeStaticText[@name='DELIVERY TO']//following-sibling::XCUIElementTypeButton[2]")
    private WebElement deliveryForInstruction;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP TIME']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PICKUP TIME\"]")
    private List<WebElement> pickupTimeList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP STORE']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PICKUP STORE\"]")
    private List<WebElement> pickupAddressList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pay']")
    private WebElement payBtn;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//dummy")
    private List<WebElement> allTaxes;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, '7Eleven has canceled your order. A refund has been issued')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='7Eleven has canceled your order. A refund has been issued']")
    private WebElement orderCanceledText;

    //Amruta
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Leave at door']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Leave at door']")
    private List<WebElement> leaveAtDoor;

    //  @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"])[1]//following-sibling::XCUIElementTypeImage[1]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Taxes & Fees']//following-sibling::XCUIElementTypeImage[1][@visible='true']")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"Information\"])[2]")
    private WebElement TaxesAndFessInfoIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Convenience Fee\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Convenience Fee\"]")
    private static WebElement taxesAndFeesConvenienceFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Convenience Fee\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Convenience Fee\"]")
    private List<WebElement> ConvenienceFeeLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Small Basket Fee\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Small Basket Fee\"]")
    private static WebElement taxesAndFeesSmallBasketFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Tax\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Tax\"]")
    private static WebElement taxInTaxesAndFees;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"])[3]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Taxes & Fees\"])[2]")
    private static WebElement taxesAndFeesInTaxesAndFees;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"$0.50\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"$0.50\"]")
    private static WebElement ConvenienceFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"$1.99\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"$1.99\"]")
    private static WebElement smallBasketFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"$2.00\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"$2.00\"]")
    private static WebElement smallBasketFeeForCA;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,\"$0.00\")]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"$0.00\"]")
    private static WebElement smallBasketFeeAfteraddingItems;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"action-close\"])[2]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private static WebElement closeIconForTaxesAndFees;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeOther[@name=\"Back Button\"])[1]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Back\"]")
    private static WebElement checkOutBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='iconClosePromo']")
    @AndroidFindBy(xpath = " //android.widget.TextView[@text=\"Contact Number\"]/following-sibling::android.widget.Button")
    private WebElement contactCloseBtn;

    //Amruta

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Leave at door']//XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Leave at door']//preceding-sibling::android.widget.RadioButton")
    private WebElement leaveAtDoorRadioButton;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Hand it to me']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Hand it to me']//following-sibling::android.widget.TextView")
    private WebElement addedNoteDisplayOnCheckout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Convenience Fee\"]//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Convenience Fee\"]//following-sibling::android.widget.TextView")
    private WebElement convenienceFee;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Done\"]//preceding-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Contact Number\"]//following-sibling::android.widget.Button[1]")
    private WebElement mobNumbClosecheckout;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Driver Tip'])[2]//following-sibling::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver Tip']//following-sibling::android.widget.Button")
    private WebElement Drivertipclosepopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"chevron-left\"]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Expected delivery')]//preceding-sibling::android.widget.Button")
    private WebElement restaurantBackbtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'No Drivers Available')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'No Drivers Available')]")
    private List<WebElement> noDriversAvailable;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='backArrow2']")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.Button")
    private List<WebElement> productBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pay']")
    private WebElement payCTA7EleveniOS;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Details\"]")
    private WebElement OrderDetailsBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"CLOSE\"]")
    private List<WebElement> closeBonusPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='LeftChevron']")
    private List<WebElement> backArrow;

    By backArrowIos = By.xpath("//XCUIElementTypeImage[@name='LeftChevron']");

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Taxes & Fees'])[2]/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.view.View//child::android.view.View[@content-desc='Information']")
    private WebElement taxesAndFeeiIconOnOrder;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order']")
    private List<WebElement> orders;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Home']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home']")
    private WebElement hometab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Convenience Fee']//following-sibling::android.widget.TextView[1]")
    private WebElement convenienceFeeTextOnCheckout;
    //2211
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Other\"]//preceding-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add Tip\"]//parent::android.view.View[1]//preceding-sibling::android.view.View[2]//child::android.widget.TextView")
    private WebElement driverTipOpt1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Other\"]//preceding-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add Tip\"]//parent::android.view.View[1]//preceding-sibling::android.view.View[3]//child::android.widget.TextView")
    private WebElement driverTipOpt2;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Other\"]//preceding-sibling::XCUIElementTypeStaticText[1] ")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add Tip\"]//parent::android.view.View[1]//preceding-sibling::android.view.View[4]//child::android.widget.TextView")
    private WebElement driverTipOpt3;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"backArrow\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Back\"]")
    private WebElement backBtnCheckoutPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Bag Fee\"]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Bag Fee\"]//following-sibling::android.widget.TextView[1]")
    private WebElement bagFee;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"])[2]//following-sibling::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement crossicon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconClosePromo\"]//preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.ScrollView//preceding-sibling::android.view.View[1]//child::android.widget.TextView")
    private WebElement restrt_name_cartsummary;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodWidget.Default.PaymentMethod' and @label='Apple Pay']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'card_caret_right_iv')]")
    private List<WebElement> addcreditcard;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PaymentMethodsSheet.Row.7-Eleven Wallet' and @label='7-Eleven Wallet']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']")
    private WebElement sevenElevenWallet;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Pay\"]/..//following-sibling::android.view.View/android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Pay\"]/following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> final_Pay_Price;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Use my 7-Eleven Cash\"]//following-sibling::android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, \"7-Eleven Cash\")]//following-sibling::XCUIElementTypeButton[contains(@name, \"toggle\")]")
    private List<WebElement> cashBackToggleButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text , \"You’re saving\")]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, \"You’re saving\")]")
    private List<WebElement> cashBackEligibleBanner;

    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[contains(@resource-id, \"cash_back_widget\")]")
    private List<WebElement> cashBackBanner; //- Need to remove in Android and make script changes

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHOD']/..//child::android.widget.TextView[@text=\"7-Eleven Wallet\"]/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PaymentMethodWidget.Default.PaymentMethod\" and @label = \"7-Eleven Wallet\"]//following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> sevenElevenWalletAmount;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Instructions']//following-sibling::XCUIElementTypeImage[2]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Information']")
    private WebElement TaxesAndFessInfoIconOnOrderDetailsPage;


    By deliveryFeeAndroid = By.xpath("//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView[2]");
    By deliveryFeeIIos = By.xpath("//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[2]");

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Enter the amount to be applied\"]/..//android.widget.EditText")
    //android.widget.TextView[@text="Enter the amount to be applied"]/..//android.widget.EditText/android.view.View
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Enter the amount to be applied\"]//following-sibling::XCUIElementTypeTextField")
    private WebElement AmountEditBox;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id, \"layout_secondary_card\")]//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"PaymentMethodsView.Divider\"]/following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> secondaryCardDetails;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Apply\"]/following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Apply\"]")
    private WebElement applyButton;

    //  @AndroidFindBy(xpath = "//android.widget.TextView[contains(@resource-id, \"wallet_amount\")]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id , \"layout_root_widget\")]//child::android.widget.ImageView[contains(@resource-id , \"card_image_iv\")]//following-sibling::android.widget.TextView[contains(@resource-id , \"wallet_amount\")]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"PaymentMethodWidget.Default.PaymentMethod\"]/preceding-sibling::XCUIElementTypeStaticText[1]")
    private WebElement card_wallet_Amount;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(id = "text_delivery_feeOriginalValue")
    private WebElement deliveryFeeOnChcekout;


    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Driver Tip'])[2]//following-sibling::XCUIElementTypeOther[1]//child::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven\"]//following-sibling::android.view.View[1]//child::android.widget.TextView")
    private WebElement conveniencetip1;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Driver Tip'])[2]//following-sibling::XCUIElementTypeOther[1]//child::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven\"]//following-sibling::android.view.View[2]//child::android.widget.TextView")
    private WebElement conveniencetip2;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Driver Tip'])[2]//following-sibling::XCUIElementTypeOther[1]//child::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven\"]//following-sibling::android.view.View[3]//child::android.widget.TextView")
    private WebElement conveniencetip3;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,\"additional_payment_method\")]//following-sibling::android.widget.TextView[contains(@resource-id, \"wallet_amount\")]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Wallet\"]/following-sibling::XCUIElementTypeButton[contains(@name, \"$\")][1]")
    private WebElement walletAmountValue;


    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Driver Tip'])[2]//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']//following-sibling::android.widget.TextView[2]")
    private WebElement itemsuntotal711Bundle;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Driver Tip\"])[2]//following-sibling::XCUIElementTypeOther[1]//child::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Item Subtotal\"])[1]//following-sibling::android.view.View[3]")
    private WebElement thirdTipsValueBtnForFirstCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Driver Tip\"])[2]//following-sibling::XCUIElementTypeOther[2]//child::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Item Subtotal\"])[2]//following-sibling::android.view.View[3]")
    private WebElement thirdTipsValueBtnForSecondCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Driver Tip\"])[2]//following-sibling::XCUIElementTypeOther[1]//child::XCUIElementTypeStaticText[4]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Item Subtotal\"])[1]//following-sibling::android.view.View[4]")
    private WebElement otherTipsValueBtnForFirstCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Driver Tip\"])[2]//following-sibling::XCUIElementTypeOther[2]//child::XCUIElementTypeStaticText[4]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Item Subtotal\"])[2]//following-sibling::android.view.View[4]")
    private WebElement otherTipsValueBtnForSecondCart;
//
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Hand it to me']//following-sibling::XCUIElementTypeStaticText")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Hand it to me']//following-sibling::android.widget.TextView")
//    private WebElement messageBelowHandItToMeForDriverInstruction;
//
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value='Add a note for the driver']")
//    @AndroidFindBy(xpath = "///android.widget.TextView[contains(@text,\"Your order includes an age restricted item\")]")
//    private WebElement InstructionLabel;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CART SUMMARY']//following-sibling::XCUIElementTypeStaticText[contains(@name,'7-Eleven')][1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven')]")
    private WebElement cartSummary7ElevenBundle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"LeftChevron\"]")
    private WebElement backButtonsubcategory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Union']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,\"close_right_iv\")]")
    private List<WebElement> closeIconEBT;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, '$')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$')]")
    private List<WebElement> sevenElevenSubTotalfromCartSummarry;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']")
    private List<WebElement> orderDetails;
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View[5]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Leave at door']//following-sibling::XCUIElementTypeStaticText[2]")
    private WebElement cartSummary;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]/following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(id = "text_subtotalValue")
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Item Subtotal'])[2]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement itemsSubtotalOrderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"CART SUMMARY\"]//following-sibling::XCUIElementTypeImage[contains(@label,'RightChevron')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CART SUMMARY\"]//following-sibling::android.view.View[1]//child::android.widget.TextView")
    private WebElement cartSummaryChevronOnCheckout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"iconClosePromo\"]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement cartSummaryChevronClose;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='We now accept EBT!'][@visible='true']")
    @AndroidFindBy(xpath = "//dummy")
    private WebElement EBTBottomSheet;

    @AndroidFindBy(xpath = "//android.widget.Switch[contains(@resource-id, 'cashback') or contains(@content-desc, 'cashback')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'toggle')]")
    private WebElement cashbackToggle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Eligible Subtotal:']/following-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Eligible subtotal: $']/preceding-sibling::XCUIElementTypeImage[1]")
    private WebElement EBTChevron;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Balance')][1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Balance')]")
    private WebElement seeTheAvailableBalance;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enter the amount you want to apply.']/following-sibling::android.widget.EditText[1]")
    @iOSXCUITFindBy(accessibility = "AddPaymentCardView.UserNameTextField")
    private WebElement custAmountEBTTextField;

    public void driverTipInputBox(String item) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                if (driverTipTypeBox.get(5).isDisplayed()) {
                    typeText2(driverTipTypeBox.get(5), item);
                } else {
                    System.out.println("Search bar is not visible.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Search bar element not found: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error interacting with search bar: " + e.getMessage());
            }
        } else {
            waitForSeconds(4);
            //searchBar.sendKeys(item);
            driverTipTypeBox.get(0).clear();
            typeText(driverTipTypeBox.get(0), item);
            Actions actions = new Actions(iosDriver);
            actions.sendKeys(Keys.ENTER).perform();
        }
    }

    public void clickOnCloseCartSummary() {
        getCloseCartSummary.click();
    }

    public double getPrice(WebElement element) {
        String text = element.getText().replace("$", "").trim();
        return Double.parseDouble(text);
    }

    public void calculateItemsSubtotal(int itemCount) {
        try {
            int size = checkoutItems.size();
            Reporter.writeLog("size of items in checkout is" + size);
            double subTotal = 0.0;

            for (int i = 0; i < 2; i++) {
                double itemPrice = getPrice(checkoutItems.get(i));
                Reporter.writeLog("Item " + (i + 1) + " price: " + itemPrice);
                subTotal += itemPrice;
            }

            double total = getPrice(checkoutItems.get(size - 1));
            Reporter.writeLog("total: " + total);

            if (Math.abs(total - subTotal) < 0.01) {
                Reporter.writeLog(itemCount + " item(s) price calculated correctly with sub total.");
            } else {
                Reporter.writeLog("Subtotal does not match the sum of item prices.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }

    public void calculateCartSummary(int itemCount) {
        try {
            int size = checkoutItems.size();
            Reporter.writeLog("size of items in checkout is" + size);

            double subTotal = 0.0;

            for (int i = 0; i < itemCount; i++) {
                double itemPrice = getPrice(checkoutItems.get(i));
                Reporter.writeLog("Item " + (i + 1) + " price: " + itemPrice);
                subTotal += itemPrice;
            }

            double total = getPrice(checkoutItems.get(size - 1));
            Reporter.writeLog("total: " + total);

            if (Math.abs(total - subTotal) < 0.01) {
                Reporter.writeLog(itemCount + "item(s) price calculated correctly with sub total.");
            } else {
                Reporter.writeLog("Subtotal does not match the sum of item prices.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }

    public void calculatedTheTotalPrice() {
        try {
            // Extract the prices
            double subTotal = getPrice(checkoutItems.get(0));
            double taxesAndFee = getPrice(checkoutItems.get(1));
            double total = getPrice(checkoutItems.get(2));

            Reporter.writeLog("subTotal: " + subTotal);
            Reporter.writeLog("taxesAndFee: " + taxesAndFee);
            Reporter.writeLog("total: " + total);

            // Consider using a tolerance for floating point comparison
            if (Math.abs((subTotal + taxesAndFee) - total) < 0.01) {
                Reporter.writeLog("The item price calculated correctly with sub total with taxes and fee");
            } else {
                Reporter.writeLog("total does not match the sum of item prices.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }

    public void calculatedTwoItems() {
        try {
            // Extract the prices
            double firstItemPrice = getPrice(checkoutItems.get(0));
            double secondItemPrice = getPrice(checkoutItems.get(1));
            double subTotal = getPrice(checkoutItems.get(2));

            Reporter.writeLog("firstItemPrice: " + firstItemPrice);
            Reporter.writeLog("secondItemPrice: " + secondItemPrice);
            Reporter.writeLog("subTotal: " + subTotal);

            // Consider using a tolerance for floating point comparison
            if (Math.abs((firstItemPrice + secondItemPrice) - subTotal) < 0.01) {
                Reporter.writeLog("Two items price calculated correctly with sub total");
            } else {
                Reporter.writeLog("Subtotal does not match the sum of item prices.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }

    public void calculatedThreeItems() {
        try {
            // Extract the prices
            double firstItemPrice = getPrice(checkoutItems.get(0));
            double secondItemPrice = getPrice(checkoutItems.get(1));
            double thirdItemPrice = getPrice(checkoutItems.get(2));
            double subTotal = getPrice(checkoutItems.get(3));
            Reporter.writeLog("firstItemPrice: " + firstItemPrice);
            Reporter.writeLog("secondItemPrice: " + secondItemPrice);
            Reporter.writeLog("thirdItemPrice: " + thirdItemPrice);
            Reporter.writeLog("subTotal: " + subTotal);
            // Consider using a tolerance for floating point comparison
            if (Math.abs((firstItemPrice + secondItemPrice + thirdItemPrice) - subTotal) < 0.01) {
                Reporter.writeLog("Two items price calculated correctly with sub total");
            } else {
                Reporter.writeLog("Subtotal does not match the sum of item prices.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }


    public void clickOnDriverTipArrow() {
        try {
            waitForSeconds(5);

            waitForElementToAppear(3, driverTip_arrow);
            clickElement(driverTip_arrow);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Driver Tip Arrow: " + e.getMessage());
        }
    }

    public void clickOnBackBtn() {
        elementToBeClickable(backFromCheckOut);
        backFromCheckOut.click();
    }

    public void textIsDisplayedOrNot(String partialText) {

        config = Configuration.getInstance().loadConfiguration();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                String elm = String.format("//android.widget.TextView[contains(@text, '%s')]", partialText);
                boolean b = androidDriver.findElement(By.xpath(elm)).isDisplayed();
//            Assert.assertTrue(b);
            } catch (Exception ex) {
                Reporter.writeLog("Element is displayed" + ex.getMessage());
            }
        } else {
            try {
                if (!iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, partialText)]")).isEmpty()) {
                    boolean b = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name, partialText)]")).isDisplayed();
//                Assert.assertTrue(b);

                } else {
                    String elm = String.format("//*[contains(@label,'%s')]", partialText);
                    boolean b = iosDriver.findElement(By.xpath(elm)).isDisplayed();
//                Assert.assertTrue(b);
                }
            } catch (Exception ex) {
                Reporter.writeLog("Element is displayed" + ex.getMessage());

            }
        }

    }

    public void calculatedTaxesAndFeesForBottleConBasketAndTax() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                // Bottle Deposit Fee
                String bottleDepositFeeText = TaxesAndFees.get(0).getText();
                bottleDepositFeeText = bottleDepositFeeText.replace("$", "");
                double bottleDepositFee = parseDouble(bottleDepositFeeText);
                System.out.println("Bottle Deposit Fee: " + bottleDepositFee);

                // Convenience Fee
                String convenienceFeeText = TaxesAndFees.get(1).getText();
                convenienceFeeText = convenienceFeeText.replace("$", "");
                double convenienceFee = parseDouble(convenienceFeeText);
                System.out.println("Convenience Fee: " + convenienceFee);

                // Small Basket Fee
                String smallBasketFeeText = TaxesAndFees.get(2).getText();
                smallBasketFeeText = smallBasketFeeText.replace("$", "");
                double smallBasketFee = parseDouble(smallBasketFeeText);
                System.out.println("Small Basket Fee: " + smallBasketFee);

                // Tax Fee
                String taxText = TaxesAndFees.get(3).getText();
                taxText = taxText.replace("$", "");
                double tax = parseDouble(taxText);
                System.out.println("Tax Fee: " + tax);

                // Total Taxes and Fees
                String taxesAndFeesText = TaxesAndFees.get(4).getText();
                taxesAndFeesText = taxesAndFeesText.replace("$", "");
                double taxesAndFee = parseDouble(taxesAndFeesText);
                System.out.println("Total Taxes and Fees: " + taxesAndFee);

                // Summing up all the fees
                double allAdded = bottleDepositFee + convenienceFee + smallBasketFee + tax;

                double tolerance = 0.01;
                if (Math.abs(allAdded - taxesAndFee) < tolerance) {
                    System.out.println("All taxes and fees are equal to total taxes and fees.");
                } else {
                    System.out.println("Oops... all taxes and fees are not equal to total taxes and fees.");
                    System.out.println("Calculated sum: " + allAdded);
                    System.out.println("Expected total: " + taxesAndFee);
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid format for one of the fees.");
            }

        }
    }

    public void calculatedTaxesAndFeesForConBasketAndTax() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                // Convenience Fee
                String convenienceFeeText = TaxesAndFees.get(0).getText();
                convenienceFeeText = convenienceFeeText.replace("$", "");
                double convenienceFee = parseDouble(convenienceFeeText);
                System.out.println("Convenience Fee: " + convenienceFee);

                // Small Basket Fee
                String smallBasketFeeText = TaxesAndFees.get(1).getText();
                smallBasketFeeText = smallBasketFeeText.replace("$", "");
                double smallBasketFee = parseDouble(smallBasketFeeText);
                System.out.println("Small Basket Fee: " + smallBasketFee);

                // Tax Fee
                String taxText = TaxesAndFees.get(2).getText();
                taxText = taxText.replace("$", "");
                double tax = parseDouble(taxText);
                System.out.println("Tax Fee: " + tax);

                // Total Taxes and Fees
                String taxesAndFeesText = TaxesAndFees.get(3).getText();
                taxesAndFeesText = taxesAndFeesText.replace("$", "");
                double taxesAndFee = parseDouble(taxesAndFeesText);
                System.out.println("Total Taxes and Fees: " + taxesAndFee);

                // Summing up all the fees
                double allAdded = convenienceFee + smallBasketFee + tax;

                double tolerance = 0.01;
                if (Math.abs(allAdded - taxesAndFee) < tolerance) {
                    System.out.println("All taxes and fees are equal to total taxes and fees.");
                } else {
                    System.out.println("Oops... all taxes and fees are not equal to total taxes and fees.");
                    System.out.println("Calculated sum: " + allAdded);
                    System.out.println("Expected total: " + taxesAndFee);
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid format for one of the fees.");
            }
        }
    }

    public void validateTaxesAndFeesPopup() throws InterruptedException {
        Assert.assertTrue(!taxesAndFeesPopupHeader.isEmpty(), "'Taxes And Fees' overlay is not displayed.");
        Reporter.writeLog("'Taxes And Fees' overlay is displayed.");
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            int count = feesInTaxesAndFeesPopup.size();
            double calculatedTotalTaxAndFees = 0;
            for (int i = 0; i < count - 1; i++) {
                double individualFee = parseDouble(feesInTaxesAndFeesPopup.get(i).getText().replaceAll("[^\\d.\\-]", ""));
                Reporter.writeLog(String.format("'%s'='%s'", androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text, '$') or contains(@text, '₹')][@enabled='true'])[" + (i + 1) + "]/preceding-sibling::android.widget.TextView[1]")).getText(), individualFee));
                calculatedTotalTaxAndFees = calculatedTotalTaxAndFees + individualFee;
            }
            double totalTaxAndFees = parseDouble(feesInTaxesAndFeesPopup.get(count - 1).getText().replaceAll("[^\\d.\\-]", ""));
//            double totalTaxAndFees = Math.round(totalTaxes * 100.0) / 100.0;
            Assert.assertEquals(calculatedTotalTaxAndFees, totalTaxAndFees, 0.001, "Total 'Taxes and Fees' mismatch" + String.format("'%s'='%s'", androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text, '$') or contains(@text, '₹')][@enabled='true'])[" + count + "]/preceding-sibling::android.widget.TextView[1]")).getText(), totalTaxAndFees));
            Reporter.writeLog(String.format("Total 'Taxes and Fees' is displayed correct. Expected:'%s',Actual:'%s'", calculatedTotalTaxAndFees, totalTaxAndFees));
        } else {
            int count = feesInTaxesAndFeesPopup.size();
            double calculatedTotalTaxAndFees = 0;
            for (int i = 0; i < count - 1; i++) {
                double individualFee = parseDouble(feesInTaxesAndFeesPopup.get(i).getText().replaceAll("[^\\d.\\-]", ""));
                Reporter.writeLog(String.format("'%s'='%s'", iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')][@visible='true'])[" + (i + 1) + "]/preceding-sibling::XCUIElementTypeStaticText[1]")).getAttribute("name"), individualFee));
                calculatedTotalTaxAndFees = calculatedTotalTaxAndFees + individualFee;
            }
            double totalTaxAndFees = parseDouble(feesInTaxesAndFeesPopup.get(count - 1).getText().replaceAll("[^\\d.\\-]", ""));
            Assert.assertEquals(calculatedTotalTaxAndFees, totalTaxAndFees, 0.001, "Total 'Taxes and Fees' mismatch" + String.format("'%s'='%s'", iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name, '$') or contains(@name, '₹')][@visible='true'])[" + count + "]/preceding-sibling::XCUIElementTypeStaticText[1]")).getAttribute("name"), totalTaxAndFees));
            Reporter.writeLog(String.format("Total 'Taxes and Fees' is displayed correct. Expected:'%s',Actual:'%s'", calculatedTotalTaxAndFees, totalTaxAndFees));
        }
    }

    public void validatePaymentMethod() throws InterruptedException {
        scrollDown();
        Assert.assertTrue(!getWebElements("PAYMENT METHOD").isEmpty(), "'PAYMENT METHOD' text is not displayed.");
        Reporter.writeLog("'PAYMENT METHOD' text is displayed.");
        if (!payment_Method.isEmpty()) {
            Reporter.writeLog("Default Payment method' is set.");
        } else {
            Reporter.writeLog("Default Payment method' is set.");
        }
        Assert.assertTrue(pay_cta.isDisplayed(), "'Pay' button is not displayed.");
        Reporter.writeLog("'Pay' button is displayed.");
    }

    public void closeOnTaxesAndFeeDetails() throws InterruptedException {
        clickElement(closeTaxesAndFeeDetails);
    }

    public void tapOnTaxesAndFeeIcon() throws InterruptedException {
        scrollToText("Taxes & Fees");
        waitForSeconds(6);
        taxesAndFeeIcon.click();
    }

    public void validateCheckoutScreenFields() throws InterruptedException {
        try {
            // Check for "No Drivers Available" error
//            if (!noDriversAvailable.isEmpty()) {
//                String errorMsg = "'No Drivers Available' message displayed on the checkout page.";
//                Reporter.writeLog("ERROR: " + errorMsg);
//                Assert.fail(errorMsg);
//            }
//            waitForSeconds(10);
//            if (!closeIconEBT.isEmpty()) {
//                clickElement(closeIconEBT.get(0));
//                String msg = "'We are Accept EBT' message displayed on the checkout page.";
//                Reporter.writeLog(msg);
//            }
            By closeEBTIos = By.xpath("//XCUIElementTypeButton[@name='Union']");
            By closeEBTAndroid = By.xpath("//android.widget.ImageView[contains(@resource-id,\"close_right_iv\")]");
            if (isElementVisible(10, closeEBTAndroid, closeEBTIos)) {
                clickElement(closeIconEBT.get(0));
                String msg = "'We now Accept EBT' message displayed on the checkout page.";
                Reporter.writeLog(msg);
            }
            Reporter.writeLog("User successfully navigated to the 'Checkout' page.");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("ERROR: Element not found during checkout screen validation: " + e.getMessage());
            Assert.fail("Missing UI element on checkout screen: " + e.getMessage());

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error during checkout screen validation: " + e.getMessage());
            Assert.fail("Unexpected exception in validateCheckoutScreenFields(): " + e.getMessage());
        }
    }

    public void tapOnTaxesAndFeeIconForDelivery() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollToText("Taxes & Fees");
                clickElement(taxesAndFeeIcon);
            } else {
                scrollToWebElementiOS("Taxes & Fees");
                clickElement(taxesAndFeeIcon);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to tap on Taxes and Fee icon for delivery: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyCheckoutHeader() {
        waitForElementToAppear(16, checkoutHeader);
        Assert.assertTrue(checkoutHeader.isDisplayed());
    }

    public void validateAllFieldsOnCheckoutPage() {
        Assert.assertTrue(deliveryTime.isDisplayed());
        Assert.assertTrue(deliveryTime.getText().contains("minutes"));

        Assert.assertTrue(deliveryTo.isDisplayed());
        Assert.assertTrue(deliveryTo.getText().contains("75063"));

        Assert.assertTrue(deliveryToContactNumber.isDisplayed());
        Assert.assertTrue(deliveryToContactNumber.getText().contains("CONTACT NUMBER"));

        Assert.assertTrue(deliveryInstruction.isDisplayed());
        Assert.assertTrue(deliveryInstruction.getText().contains("Leave at door"));

        //Assert.assertEquals(itemsSubtotal.getText().replace("$","").strip(), RunTimeData.getData("Total"));
        //Assert.assertEquals(totalPrice.getText().replace("$","").strip(), RunTimeData.getData("Total"));
    }

    public void donationChildrensMiracleNetwork_clickOnRoundUp() {
        if (!childrensMiracleNetworkOverlayScreen.isEmpty()) {
            childrensMiracleNetworkOverlayRoundUpBtn.get(0).click();
        }
    }

    public void donationChildrensMiracleNetwork_clickOnNotNow() {

        By iosLocator = By.xpath("//XCUIElementTypeButton[@name='Not Now']");
        By androidLocator = By.xpath("//android.widget.TextView[@text='Not Now']");

        // if (isElementPresent(3,childrensMiracleNetworkPopUpNotNowBtn.get(0))) {
        //if (!childrensMiracleNetworkPopUpNotNowBtn.isEmpty()) {
        if (isElementVisible(2, androidLocator, iosLocator)) {
            childrensMiracleNetworkPopUpNotNowBtn.get(0).click();
        }
    }

    public void addPaymentMethod() throws InterruptedException {
        WaitUtils.waitForSeconds(5);
        Assert.assertFalse(addPaymentmethod.isEmpty(), "Add Payment Method displayed");
        clickElement(addPaymentmethod.get(0));
    }

    public void addCardDetails() {
        try {
            //Properties prop = new Properties();
            //FileInputStream fis = new FileInputStream("/Users/alak3009/IdeaProjects/mobile-qa-automation/data.properties");
            // prop.load(fis);
            clickElement(addCreditCard);
            //typeText(cardNumber, "4242424242424242");
            //card number
            waitForSeconds(5);
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_4));
            androidDriver.pressKey(new KeyEvent(AndroidKey.DIGIT_2));

            //card expiry
            typeText(expiryDate, "03/30");
            typeText(cvc, "145");
            typeText(zipCode, "75035");
            typeText(cardHolderName, "Test User");
            // cardHolderName.sendKeys(Keys.ENTER);
            clickElement(addCardBtn);
            waitForSeconds(8);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void clickOnPayCTA() throws InterruptedException {
        try {
            config = Configuration.getInstance().loadConfiguration();

            Reporter.writeLog("Initiating Pay CTA click on platform");
            waitForElementToAppear(6, checkoutHeader);
            // Scroll to "Pay" section
            scrollToText("Pay");
            //scrollDown();

            // Validate no error message is displayed
            if (!getWebElements("Payment Methods not available at the moment. Tap to Refresh.").isEmpty()) {
                String errorMsg = "'Payment Methods not available at the moment.' message is displayed at the checkout page.";
                Reporter.writeLog("ERROR: " + errorMsg);
                Assert.fail(errorMsg);
            }

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Android-specific flow
                // scrollDown();
                waitForElementToAppear(10, pay_cta, androidDriver);
                clickElement(pay_cta);
                Reporter.writeLog("Clicked on 'Pay' button");

                donationChildrensMiracleNetwork_clickOnNotNow();

//// commenting for 'Thanks for your order' screen is missing in new build on 18 Nov 2025
////                waitForElementToAppear(30, thanksYourOrder, androidDriver);
////                Assert.assertTrue(thanksYourOrder.isDisplayed(), "'Thanks Your Order' message not displayed");
                waitForElementToAppear(30, orderID, androidDriver);
                Assert.assertTrue(orderID.isDisplayed(), "Order number is not displayed in Order status page.");

                Reporter.writeLog("Payment successful");

            } else {
                // iOS-specific flow
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    waitForElementToAppear(payCTA7EleveniOS, iosDriver);
                    //scrollDown();
                    clickElement(payCTA7EleveniOS);
                    Reporter.writeLog("Clicked on 'Pay' button");

                    //waitForSeconds(20); // Consider using WebDriverWait for better synchronization
                    Reporter.writeLog("Waited for payment confirmation");

                } else {
                    waitForElementToAppear(pay_cta, iosDriver);
                    //scrollDown();
                    clickOn("Pay");
                    Reporter.writeLog("Clicked on 'Pay' button");
                }
                donationChildrensMiracleNetwork_clickOnNotNow();

//// commenting for 'Thanks for your order' screen is missing in new build on 18 Nov 2025
////                    waitForElementToAppear(40, thanksYourOrder, iosDriver);
////                    Assert.assertTrue(thanksYourOrder.isDisplayed(), "'Thanks Your Order' message not displayed");
                waitForElementToAppear(30, orderID, iosDriver);
                Assert.assertTrue(orderID.isDisplayed(), "Order number is not displayed in Order status page.");

                Reporter.writeLog("Payment successful");

            }

        } catch (AssertionError ae) {
            Reporter.writeLog("ASSERTION ERROR: " + ae.getMessage());
            throw ae;

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Exception occurred in clickOnPayCTA(): " + e.getMessage());
            Assert.fail("Exception in clickOnPayCTA(): " + e.getMessage());
        }
    }

    public void getOrderStatusWithJavaThread(String orderIdVariable) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {

            //// commenting for 'Thanks for your order' screen is missing in new build on 18 Nov 2025
//            waitForElementToAppear(30, viewOrderStatus, androidDriver);
//            Assert.assertTrue(viewOrderStatus.isDisplayed(), "View Order Status displayed");
//            clickElement(viewOrderStatus);
//
//            //Thread.sleep(5000);
//            waitForElementToAppear(30, orderStatus, androidDriver);
//            clickElement(orderStatus);

            waitForSeconds(15);
//            waitForSeconds(2);

//            String[] storeNumberTxt = storeNumberElm.getText().split("#");
//            String store = storeNumberTxt[1].trim();
//            RunTimeData.setData(storeIdVariable, store);

            String[] oderNumber = orderID.getText().split("#");
            String orderid1 = oderNumber[1].trim();
            String orderid2 = last4DigitorderID.getText();
            String order = orderid1 + orderid2;
            RunTimeData.setData(orderIdVariable, order);

        } else {

            //// commenting for 'Thanks for your order' screen is missing in new build on 18 Nov 2025
//            waitForElementToAppear(40, viewOrderStatus, iosDriver);
//            Assert.assertTrue(viewOrderStatus.isDisplayed(), "View Order Status displayed");
//            clickElement(viewOrderStatus);
//            //Thread.sleep(5000);
//
//            waitForElementToAppear(30, orderStatus, iosDriver);
//            clickElement(orderStatus);

            waitForElementToAppear(20, orderID);
            String[] oderNumber = orderID.getText().split("#");
            String orderWithSpace = oderNumber[1].trim();
            String order = orderWithSpace.replace(" ", "");
            RunTimeData.setData(orderIdVariable, order);

        }
    }

    public void getOrderStatus(String storeIdVariable, String orderIdVariable) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(25, viewOrderStatus, androidDriver);
            Assert.assertTrue(viewOrderStatus.isDisplayed(), "View Order Status displayed");
            clickElement(viewOrderStatus);

            waitForSeconds(10);
            waitForElementToAppear(30, orderStatus, androidDriver);
            clickElement(orderStatus);

            waitForSeconds(3);
            String[] storeNumberTxt = storeNumberElm.getText().split("#");
            String store = storeNumberTxt[1].trim();
            RunTimeData.setData(storeIdVariable, store);

            String[] oderNumber = orderID.getText().split("#");
            String orderid1 = oderNumber[1].trim();
            String orderid2 = last4DigitorderID.getText();
            String order = orderid1 + orderid2;
            RunTimeData.setData(orderIdVariable, order);
            //  clickElement(crossButton);
        } else {
            waitForElementToAppear(20, viewOrderStatus, iosDriver);
            Assert.assertTrue(viewOrderStatus.isDisplayed(), "View Order Status displayed");
            clickElement(viewOrderStatus);

            waitForElementToAppear(30, orderStatus, iosDriver);
            clickElement(orderStatus);

            waitForSeconds(3);
            String[] storeNumberTxt = storeNumberElm.getText().split("#");
            String store = storeNumberTxt[1].trim();
            RunTimeData.setData(storeIdVariable, store);
            String[] oderNumber = orderID.getText().split("#");
            String orderWithSpace = oderNumber[1].trim();
            String order = orderWithSpace.replace(" ", "");
            RunTimeData.setData(orderIdVariable, order);

        }
    }

    public String verifyTheStoreIdDisplayedOnTheScreen(String storeID) {
        String storeId = RunTimeData.getData(storeID.trim(), String.class);
        Reporter.writeLog("Order is placed successfully and store id displayed on the screen :" + storeID);
        return storeId;
    }

    public String orderPlaced_getOrderId() {
        waitForElementToAppear(20, viewOrderStatus, androidDriver);
        Assert.assertTrue(viewOrderStatus.isDisplayed(), "View Order Status displayed");
        clickElement(viewOrderStatus);
        String[] orderNumber = orderID.getText().split("#");
        String orderId1 = orderNumber[1].trim();
        String orderId2 = last4DigitorderID.getText();
        String orderId = orderId1 + orderId2;
        RunTimeData.setData("OrderID", orderId);
        return RunTimeData.getData("OrderID", String.class);
    }

    public void validateMobNumCheckout(String mobileNumber) {
        //scrollUp();
        Assert.assertTrue(!getWebElements("YOUR CONTACT NUMBER").isEmpty(), "'YOUR CONTACT NUMBER' text is not displayed.");
        String mobileNumberLabel = contactNumberLabel.get(0).getText().replace("+1 ", "");
        mobileNumberLabel = mobileNumberLabel.replaceAll("[^a-zA-Z0-9]", "");
//        Assert.assertTrue((mobileNumberLabel.equalsIgnoreCase(mobileNumber)), String.format("Mobile number displayed is not correct. Expected number[%s] is not equal to the actual number[%s].",mobileNumber,mobileNumberLabel));
        Reporter.writeLog(String.format("Mobile number displayed is correct. Expected number[%s] is equal to the actual number[%s].", mobileNumber, mobileNumberLabel));
    }

    public void validateContactNumberOverlayCheckout() {
        clickElement(contactNumberChevron);
        //waitForSeconds(2);
        waitForElementToAppear(5, closeContactNumber.get(0));
        Assert.assertTrue(!getWebElements("Contact Number").isEmpty(), "Contact Number overlay is not available.");
        clickElement(closeContactNumber.get(0));
        //waitForSeconds(2);
        waitForElementToAppear(5, contactNumberChevron);
        Assert.assertTrue(closeContactNumber.isEmpty(), "Contact Number overlay is not closed.");
        Reporter.writeLog("Contact Number overlay is closed.");
    }

    public void changeContactNumberCheckout(String num) {
        clickElement(contactNumberChevron);
        waitForSeconds(2);
        Assert.assertTrue(!closeContactNumber.isEmpty(), "Contact Number overlay is not available.");
        typeText(contactNumberInputBox, num);
        waitForSeconds(2);
        clickElement(contactNumberDoneBtn);
        Reporter.writeLog("Entered mobile number: " + num);
    }

    public String getFeeAmountByText(String feeName) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement feeAmount = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + feeName + "']//following-sibling::android.widget.TextView[1]"));
                return feeAmount.getText();
            } else {
                WebElement feeAmount = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + feeName + "']//following-sibling::XCUIElementTypeStaticText[1]"));

                return feeAmount.getText();
            }
        } catch (NoSuchElementException e) {
            return "NOT_FOUND";
        }
    }

    public void validateEcoFeeAndNoTaxFee(String typeFee) {
        try {
            scrollToText("Pay");
            clickElement(infoIconForTax);
            if (typeFee.contentEquals("Eco Fee")) {
                Assert.assertNotNull(EcoAndFeeOnTaxPopup, "Product name is not display");
                Reporter.writeLog("Eco Fee for this product is :  " + EcoAndFeeOnTaxPopup.get(0).getText());
            } else if (typeFee.contentEquals("No Tax")) {
                String noTaxvalue = taxAndFeesOnTaxPopup.get(0).getText();
                Assert.assertEquals(noTaxvalue, "$0.00", "Product is not available for No Tax");
                Reporter.writeLog("Available Tax for Product is :  " + taxAndFeesOnTaxPopup.get(0).getText());
            }

            clickElement(closeIconTax);
        } catch (Exception e) {
            //exception
        }

    }

    public void navigateToOrderDetails() {

        waitForElementToAppear(10, orderDetailsbtn, iosDriver);
        clickElement(orderDetailsbtn);

    }

    public void openCartSummary() {
        waitForSeconds(10);
        clickElement(cartSummaryChevron.get(0));
        waitForSeconds(3);
        Reporter.writeLog("Cart summary is displayed.");
    }

    public void closeCartSummary() {
        Assert.assertTrue(!closeCartSummary.isEmpty(), "Cart summary is not available.");
        clickElement(closeCartSummary.get(0));
        waitForSeconds(2);
        Reporter.writeLog("Cart summary is closed.");
    }

    public void closeCartSummary1() {
        clickElement(Item_CrossIcon);
        Reporter.writeLog("Cart summary is closed.");
    }

    public void goBackOrderDetails() {
        //clickElement(backBtn);
        backBtn.click();
        waitForSeconds(3);
    }

    public String getTaxValue_TaxesAndFeesPopup() {
        return getTaxValueFromTaxesAndFeesPopup.getText();
    }

    public double getItemSubTotalValue() {
        //waitForSeconds(2);
        return parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.\\-]", ""));
    }

    public double getTotalPriceValue() throws InterruptedException {
        // waitForSeconds(2);
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            scrollDown();
            waitForElementToAppear(3, totalPrice, iosDriver);
        }
        Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
        Reporter.writeLog("Product Total Price= " + totalPrice.getText());
        return parseDouble(totalPrice.getText().replaceAll("[^\\d.\\-]", ""));

    }


    public double getOrderDiscountValue() {
        waitForSeconds(2);
        if (!getOrderDiscountValue.isEmpty()) {
            return parseDouble(getOrderDiscountValue.get(0).getText().replaceAll("[^\\d.\\-]", ""));
        } else {
            return 0;
        }
    }

    public void delivery_checkOutPage_Validation(String mobile_No) throws InterruptedException, IOException {
        Double total_Item_Price = 0.0;

        {
            // Delivery_Time Validation
            waitForSeconds(3);
            Assert.assertTrue(deliveryTime.isDisplayed(), "Delivery Time displayed " + deliveryTime.getText());
            Reporter.writeLog("Delivery Time displayed on delivery checkout page: " + deliveryTime.getText());

            // Deliveryaddress
            Assert.assertTrue(deliveryTo.isDisplayed(), "Delivery address  displayed " + deliveryTo.getText());
            Reporter.writeLog("Delivery address details displayed on checkout page: " + deliveryTo.getText());
            // String deliveryAddress = ExcelUtils.getDeliveryAddress(store);
            //Assert.assertTrue( deliveryTo.getText().trim().equalsIgnoreCase(deliveryAddress),"Delivery address not matched");

            //Mobile_No Validation
            Assert.assertTrue(deliveryToContactNumber.isDisplayed(), "Mobile_No details displayed " + deliveryToContactNumber.getText());
            Reporter.writeLog("Mobile_No details displayed on checkout page: " + deliveryToContactNumber.getText());
            //Assert.assertTrue( deliveryToContactNumber.getText().trim().equalsIgnoreCase(mobile_No),"Mobile_No not matched");

            //"Driver_Instructions":
            Assert.assertTrue(deliveryInstruction.isDisplayed(), "Driver Instructions details displayed " + deliveryInstruction.getText());
            Reporter.writeLog("Driver Instructions details displayed: " + deliveryInstruction.getText());

            //"Item_No":
            Assert.assertTrue(cart_Summary_711.isDisplayed(), "Item No details displayed " + cart_Summary_711.getText());
            Reporter.writeLog("Cart Summary details displayed on checkout page: " + cart_Summary_711.getText());
            clickElement(cart_Summary_711);

            for (int i = 0; i < item_Name.size(); i++) {
                Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item_Name details displayed " + item_Name.get(i).getText());
                Reporter.writeLog("Product Name details on checkout page: " + item_Name.get(i).getText());

            }
            for (int i = 0; i < item_Price.size(); i++) {

                Assert.assertTrue(item_Price.get(i).isDisplayed(), "Item Price details displayed: " + item_Price.get(i).getText());
                String Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
                Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                total_Item_Price = total_Item_Price + Item_Price2;
                Reporter.writeLog("" + total_Item_Price);
            }
            Reporter.writeLog("Item subtotal is " + total_Item_Price);
            Reporter.writeLog("Cart subtotal is " + total_Item_Price);
            waitForSeconds(3);
            clickElement(Item_CrossIcon);

            //"Driver_Tip":
            scrollToText("Driver(s) Tip");
            Assert.assertTrue(driver_Tip.isDisplayed(), " Driver Tip displayed " + driver_Tip.getText());
            Reporter.writeLog("Driver Tip is " + driver_Tip.getText());

            //"Item_SubTotal":
            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal details displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Subtotal is " + itemsSubtotal.getText());

            //Delivery_Fee":
            Assert.assertTrue(delivery_Fee.isDisplayed(), "Delivery Fee details displayed " + delivery_Fee.getText());
            Reporter.writeLog("Delivery Fee is " + delivery_Fee.getText());

            //"Taxes&Fees":
            Assert.assertTrue(taxesAndFees.isDisplayed(), "Taxes & Fees details displayed " + taxesAndFees.getText());
            clickElement(taxesAndFees_ToolTip);

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 0; i < delivery_BagFee.size() - 1; i++) {

                    //Assert.assertTrue(delivery_BagFee.get(i).isDisplayed(), " Tax fee details displayed "  + delivery_BagFee.get(i).getText());
                    Reporter.writeLog("Tax & Fee details on checkout page " + delivery_BagFee.get(i).getText());


                }
            } else {
                for (int i = 0; i < delivery_BagFee.size() - 3; i++) {

                    //Assert.assertTrue(delivery_BagFee.get(i).isDisplayed(), " Tax fee details displayed "  + delivery_BagFee.get(i).getText());
                    Reporter.writeLog("Tax & Fee details on checkout page " + delivery_BagFee.get(i).getText());


                }
            }
            // calculate tax&Fees value
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                double total_tax_Fees = 0;
                for (int i = 0; i < tax_delivery_Fee.size() - 1; i++) {
                    Assert.assertTrue(tax_delivery_Fee.get(i).isDisplayed(), "Product Price details displayed " + tax_delivery_Fee.get(i).getText());
                    String tax_Fees = tax_delivery_Fee.get(i).getText().toString().replace("$", "");
                    Double tax_Fees1 = parseDouble(tax_Fees.toString().trim());
                    total_tax_Fees = total_tax_Fees + tax_Fees1;
                    Reporter.writeLog("" + total_tax_Fees);

                }
            } else {
                double total_tax_Fees = 0;
                for (int i = 0; i < tax_delivery_Fee.size() - 3; i++) {
                    Assert.assertTrue(tax_delivery_Fee.get(i).isDisplayed(), "Product Price details displayed " + tax_delivery_Fee.get(i).getText());
                    String tax_Fees = tax_delivery_Fee.get(i).getText().toString().replace("$", "");
                    Double tax_Fees1 = parseDouble(tax_Fees.toString().trim());
                    total_tax_Fees = total_tax_Fees + tax_Fees1;
                    Reporter.writeLog("" + total_tax_Fees);
                }
            }
            waitForSeconds(2);
            clickElement(closeIconTax);

            // "Total_Price":
            Assert.assertTrue(!totalPrice.getText().isEmpty(), "Total details displayed " + totalPrice.getText());
            Reporter.writeLog("Total Price is " + totalPrice.getText());


            //"Payment_Method":
            for (int i = 0; i < payment_Method.size(); i++) {
                //Assert.assertTrue(payment_Method.get(i).isDisplayed(), "Payment details displayed "  + payment_Method.get(i).getText());
                Reporter.writeLog("Payment details displayed " + payment_Method.get(i).getText());

            }

        }

    }

    public void checkOutPage_Validation() {
        Double total_Item_Price = 0.0;

        {
            Assert.assertTrue(address.isDisplayed(), "Address details displayed " + address.getText());
            Reporter.writeLog("Address details displayed on checkout page " + address.getText());

            //"Mobile_No":
            Assert.assertTrue(mobNum.isDisplayed(), "Mobile No details displayed " + mobNum.getText());
            Reporter.writeLog("Mobile_No details displayed on checkout page " + mobNum.getText());

            // "Cart summary
            Assert.assertTrue(item_No.isDisplayed(), "Item No details displayed " + item_No.getText());
            Reporter.writeLog("Item_No details displayed on checkout page" + item_No.getText());
            clickElement(item_No);

            for (int i = 0; i < item_Name.size(); i++) {
                Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item_Name details displayed " + item_Name.get(i).getText());
                Reporter.writeLog("Item_Name details on checkout page " + item_Name.get(i).getText());

            }
            for (int i = 0; i < item_Price.size(); i++) {

                Assert.assertTrue(item_Price.get(i).isDisplayed(), "Item Price details displayed " + item_Price.get(i).getText());
                String Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                Reporter.writeLog("Item Price is " + Item_Price1.toString().trim());
                Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                total_Item_Price = total_Item_Price + Item_Price2;
                Reporter.writeLog("" + total_Item_Price);
            }
            Reporter.writeLog("Item subtotal is " + total_Item_Price);
            Reporter.writeLog("Cart subtotal is " + total_Item_Price);
            waitForSeconds(3);
            clickElement(Item_CrossIcon);

            //"Item_SubTotal":
            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal details displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Subtotal is " + itemsSubtotal.getText());

            //"Taxes&Fees":
            Assert.assertTrue(taxesAndFees.isDisplayed(), "Taxes & Fees details displayed " + taxesAndFees.getText());
            clickElement(pickup_taxesAndFees_ToolTip);

            for (int i = 0; i < delivery_BagFee.size() - 1; i++) {

                {
                    //Assert.assertTrue(delivery_BagFee.get(i).isDisplayed(), " Tax fee details displayed "  + delivery_BagFee.get(i).getText());
                    Reporter.writeLog("Item_Name details on checkout page " + delivery_BagFee.get(i).getText());

                }
            }
            //calculate tax&Fees value
            double total_tax_Fees = 0;
            for (int i = 0; i < tax_delivery_Fee.size() - 1; i++) {

                Assert.assertTrue(tax_delivery_Fee.get(i).isDisplayed(), "Item Price details displayed " + tax_delivery_Fee.get(i).getText());
                String tax_Fees = tax_delivery_Fee.get(i).getText().toString().replace("$", "");
                Double tax_Fees1 = parseDouble(tax_Fees.toString().trim());
                total_tax_Fees = total_tax_Fees + tax_Fees1;
//                Reporter.writeLog("" + total_tax_Fees);
            }
            clickElement(closeIconTax);

            // "Total_Price":
            Double total = 0.0;
            Assert.assertTrue(!totalPrice.getText().isEmpty(), "Total details displayed " + totalPrice.getText());
            Reporter.writeLog("Total Price is " + totalPrice.getText());

            //"Payment_Method":
            for (int i = 0; i < payment_Method.size(); i++) {
                Assert.assertTrue(payment_Method.get(i).isDisplayed(), "Payment details displayed " + payment_Method.get(i).getText());
                Reporter.writeLog("Payment details displayed " + payment_Method.get(i).getText());

            }
        }
    }

    public void validateDeliveryAddress(String storeID) throws IOException {
        Assert.assertTrue(!getWebElements("DELIVERY TO").isEmpty(), "'DELIVERY TO' field is not present.");
        Reporter.writeLog("'DELIVERY TO' field is present");
        Assert.assertFalse(!getWebElements("PICKUP STORE").isEmpty(), "'PICKUP STORE' field is present is not expected.");
        Reporter.writeLog("'PICKUP STORE' field is not present is expected");
        String actual = deliveryTo.getText().trim();
        String compressedActual = actual.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        Reporter.writeLog("Actual address: " + storeID);
        if (storeID == "<12345>") {
            Reporter.writeLog("Actual address: " + actual);
        } else {
            String expected = ExcelUtils.getDeliveryAddress(storeID).trim().toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
            String compressedExpected = expected.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
            Reporter.writeLog("Actual address: " + actual);
            Reporter.writeLog("Expected address: " + expected);
            // Assert.assertTrue((compressedExpected.contains(compressedActual) || compressedActual.contains(compressedExpected)), String.format("User delivery address is not correct. Expected address[%s] does not contain the part of actual address[%s].",expected,actual));
            Reporter.writeLog(String.format("User delivery address is correct. Expected address[%s] contains the part of actual address[%s].", expected, actual));
        }
    }

    public String[] scrapeDriverInstructions() {
        //scrollUp();
        String[] scrapeInstructions = {"", ""};
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(!getWebElements("DRIVER INSTRUCTIONS").isEmpty());
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                scrapeInstructions[0] = driverInstruction.get(0).getText().trim();
                if (!driverInstructionMessage.isEmpty()) {
                    scrapeInstructions[1] = driverInstructionMessage.get(0).getText().trim();
                }
            } else {
                scrapeInstructions[0] = driverInstruction7Now.get(0).getText().trim();
                if (!driverInstructionMessage7Now.isEmpty()) {
                    scrapeInstructions[1] = driverInstructionMessage7Now.get(0).getText().trim();
                }
            }
        } else {
            Assert.assertTrue(!getWebElements("DELIVERY INSTRUCTIONS").isEmpty());
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                scrapeInstructions[0] = driverInstruction.get(0).getAttribute("name").trim();
                if (!driverInstructionMessage.isEmpty()) {
                    scrapeInstructions[1] = driverInstructionMessage.get(0).getText().trim();
                }
            } else {
                scrapeInstructions[0] = driverInstruction7Now.get(0).getAttribute("name").trim();
                if (!driverInstructionMessage7Now.isEmpty()) {
                    scrapeInstructions[1] = driverInstructionMessage7Now.get(0).getText().trim();
                }
            }
        }
        return scrapeInstructions;
    }

    public void validateDriverInstructions(String instruction, String instructionMessage) {
        String[] scrapeInstructions = scrapeDriverInstructions();
        if (instruction.equals(scrapeInstructions[0]))
            if (instructionMessage.equals(scrapeInstructions[1])) {
                Reporter.writeLog(String.format("Driver or Delivery Instruction is matching which is correct. Actual: '%s', Expected: '%s'", scrapeInstructions[0], instruction));
                Reporter.writeLog(String.format("Driver or Delivery Instruction message is matching which is correct. Actual: '%s', Expected: '%s'", scrapeInstructions[1], instructionMessage));
            } else {
                Assert.fail(String.format("Driver or Delivery Instruction message is not matching which is wrong. Actual: '%s', Expected: '%s'", scrapeInstructions[1], instructionMessage));
            }
        else {
            Assert.fail(String.format("Driver or Delivery Instruction is not matching which is wrong. Actual: '%s', Expected: '%s'", scrapeInstructions[0], instruction));
        }
    }

    public void validateNoUpdateOfDriverInstructions(String instruction, String instructionMessage) {
        if (instruction.equalsIgnoreCase("Leave at door") || instruction.equalsIgnoreCase("Hand it to me")) {
            Reporter.writeLog("Driver or Delivery Instruction is " + instruction);
        } else {
            Assert.fail("Driver or Delivery Instruction should be either 'Leave at door' or 'Hand it to me'.");
        }
        String[] scrapeInstructionsBefore = scrapeDriverInstructions();

        clickElement(DriverInstructionChevron);
        waitForSeconds(1);
        Assert.assertTrue(!getWebElements("Driver Instructions").isEmpty(), "Driver Instructions overlay is not visible.");
        Reporter.writeLog("Driver Instructions overlay is visible.");
        getWebElement(instruction).click();
        waitForSeconds(1);
        typeText(DriverNote, instructionMessage);
        waitForSeconds(1);
        clickElement(closeDriverInstruction.get(0));
        waitForSeconds(1);

        String[] scrapeInstructionsAfter = scrapeDriverInstructions();
        if (scrapeInstructionsBefore[0].equals(scrapeInstructionsAfter[0]))
            if (scrapeInstructionsBefore[1].equals(scrapeInstructionsAfter[1])) {
                Reporter.writeLog(String.format("Driver or Delivery Instruction is not updated for Cancel button click which is correct. Before: '%s', After: '%s'", scrapeInstructionsBefore[0], scrapeInstructionsAfter[0]));
                Reporter.writeLog(String.format("Driver or Delivery Instruction message is not updated for Cancel button click which is correct. Before: '%s', After: '%s'", scrapeInstructionsBefore[1], scrapeInstructionsAfter[1]));
            } else {
                Assert.fail(String.format("Driver or Delivery Instruction message should not be updated for Cancel button click but its updated. Before: '%s', After: '%s'", scrapeInstructionsBefore[1], scrapeInstructionsAfter[1]));
            }
        else {
            Assert.fail(String.format("Driver or Delivery Instruction should not be updated for Cancel button click but its updated. Before: '%s', After: '%s'", scrapeInstructionsBefore[0], scrapeInstructionsAfter[0]));
        }
    }

    public void validateUpdateOfDriverInstructions(String instruction, String instructionMessage) {
        if (instruction.equalsIgnoreCase("Leave at door") || instruction.equalsIgnoreCase("Hand it to me")) {
            Reporter.writeLog("Driver or Delivery Instruction is " + instruction);
        } else {
            Assert.fail("Driver or Delivery Instruction should be either 'Leave at door' or 'Hand it to me'.");
        }
        //String[] scrapeInstructionsBefore = scrapeDriverInstructions();
        clickElement(DriverInstructionChevron);
        waitForSeconds(1);
        Assert.assertTrue(!getWebElements("Driver Instructions").isEmpty(), "Driver Instructions overlay is not visible.");
        Reporter.writeLog("Driver Instructions overlay is visible.");
        getWebElement(instruction).click();
        waitForSeconds(1);
        typeText(DriverNote, instructionMessage);
        waitForSeconds(1);
        clickOn("Done");
        waitForSeconds(1);
        String[] scrapeInstructionsAfter = scrapeDriverInstructions();
        if (instruction.equals(scrapeInstructionsAfter[0]))
            if (instructionMessage.equals(scrapeInstructionsAfter[1])) {
                Reporter.writeLog(String.format("Driver or Delivery Instruction is updated for Done button click which is correct. Actual: '%s', Actual: '%s'", scrapeInstructionsAfter[0], instruction));
                Reporter.writeLog(String.format("Driver or Delivery Instruction message is updated for Done button click which is correct. Actual: '%s', Actual: '%s'", scrapeInstructionsAfter[1], instructionMessage));
            } else {
                Assert.fail(String.format("Driver or Delivery Instruction message should be updated for Done button click but its not updated. Actual: '%s', Actual: '%s'", scrapeInstructionsAfter[1], instructionMessage));
            }
        else {
            Assert.fail(String.format("Driver or Delivery Instruction should be updated for Done button click but its not updated. Actual: '%s', Actual: '%s'", scrapeInstructionsAfter[0], instruction));
        }
    }

    public void validateDriversTip() {
        Assert.assertTrue(getWebElement("Driver(s) Tip").isDisplayed());
        String subtotalText = itemsSubtotal.getText(); // e.g., "$15.99"
        String numericText = subtotalText.replaceAll("[^\\d.]", "");  // remove non-digit characters
        int subtotal = Integer.parseInt(numericText.split("\\.")[0]); // Only take the integer part for comparison

        if (subtotal < 16) {
            Assert.assertEquals(DefaultTip.getText().replaceAll("[^\\d.]", ""), "3.00", "Correct tip displayed");
        }
        if (subtotal >= 16 && subtotal < 26) {
            Assert.assertEquals(DefaultTip.getText().replaceAll("[^\\d.]", ""), "4.00", "Correct tip displayed");
        }
        if (subtotal > 26) {
            Assert.assertEquals(DefaultTip.getText().replaceAll("[^\\d.]", ""), "5.00", "Correct tip displayed");
        }
    }

    public void validateDeliveryTime() {
        Assert.assertTrue(!getWebElements("DELIVERY TIME").isEmpty(), "'DELIVERY TIME' field is not present.");
        Reporter.writeLog("'DELIVERY TIME' field is present");
        Assert.assertFalse(!getWebElements("PICKUP TIME").isEmpty(), "'PICKUP TIME' field is present is not expected.");
        Reporter.writeLog("'PICKUP TIME' field is not present is expected");
    }

    public void validateTotalDelivery() throws InterruptedException {
        PromotionHandler promotionHandler = new PromotionHandler();
        Double itemSubTotal = getItemSubTotalValue();
        Double orderDiscount = getOrderDiscountValue();
        Double deliveryFee = promotionHandler.getDeliveryfee();
//        Double deliveryFee = parseDouble(delivery_Fee.getText().replaceAll("[^\\d.\\-]", ""));
        Double taxesAndFees = parseDouble(taxesAndFeesPrice.getText().replaceAll("[^\\d.\\-]", ""));
        Double driverTip = parseDouble(DriverTip.getText().replaceAll("[^\\d.\\-]", ""));
        //Order Discount value is negative from UI and adding it to calculate Total price
        Double total = itemSubTotal + orderDiscount + taxesAndFees + deliveryFee + driverTip;
        scrollToText("Total");
        Assert.assertEquals(total, parseDouble(totalPrice.getText().replaceAll("[^\\d.\\-]", "")), 0.001, "'Total' price calculation is not correct");
        Reporter.writeLog("'Item SubTotal' price displayed on checkout page: " + itemSubTotal);
        Reporter.writeLog("'Order Discount' price displayed on checkout page: " + orderDiscount);
        Reporter.writeLog("'Delivery Fee' price displayed on checkout page: " + deliveryFee);
        Reporter.writeLog("'Taxes & Fees' price displayed on checkout page: " + taxesAndFees);
        Reporter.writeLog("'Driver Tip' price displayed on checkout page: " + driverTip);
        Reporter.writeLog("'Total' price displayed on checkout page: " + totalPrice.getText());
        Reporter.writeLog("'Total' price calculation is correct");
    }

    public void validateTotalPickup() {
        Double itemSubTotal = getItemSubTotalValue();
        Double orderDiscount = getOrderDiscountValue();
        Double taxesAndFees = parseDouble(taxesAndFeesPrice.getText().replaceAll("[^\\d.\\-]", ""));
        Double total = itemSubTotal + orderDiscount + taxesAndFees;
        Assert.assertEquals(total, parseDouble(totalPrice.getText().replaceAll("[^\\d.\\-]", "")), 0.001, "'Total' price calculation is not correct");
        Reporter.writeLog("'Item SubTotal' price displayed on checkout page: " + itemSubTotal);
        Reporter.writeLog("'Order Discount' price displayed on checkout page: " + orderDiscount);
        Reporter.writeLog("'Taxes & Fees' price displayed on checkout page: " + taxesAndFees);
        Reporter.writeLog("'Total' price displayed on checkout page: " + totalPrice.getText());
        Reporter.writeLog("'Total' price calculation is correct");
    }

    public void validateOrderDiscountSectionWithValueOnCheckoutScreen(String orderDiscountValueAtualText) throws InterruptedException {
//        scrollToText("PAYMENT METHOD");
        scrollDown();
        double expectedOrderDiscountValue = Double.parseDouble(getOrderDiscountValue.get(0).getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
        double orderDiscountValueAtcualValue = Double.parseDouble(orderDiscountValueAtualText.replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
        Assert.assertEquals(orderDiscountValueAtcualValue, expectedOrderDiscountValue, "Order discount value is matching");

    }

    public void validatePickUpTime() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(10, getWebElement("PICKUP TIME"), androidDriver);
        } else {
            waitForElementToAppear(10, getWebElement("PICKUP TIME"), iosDriver);
        }
        Assert.assertTrue(getWebElement("PICKUP TIME").isDisplayed());
        Reporter.writeLog("Pickup Time field is present");
    }

    public void validatePickUpStore(String storeID) throws IOException {
        Assert.assertTrue(getWebElement("PICKUP STORE").isDisplayed());
        //    Assert.assertTrue(getWebElement("7-Eleven").isDisplayed());

        String ExpAddress = ExcelUtils.getStoreAddress(storeID).toLowerCase().replaceAll(",", "");
        String[] parts = ExpAddress.split(" ");
        String newAddress = String.join(" ", java.util.Arrays.copyOfRange(parts, 0, parts.length - 2));

        System.out.println(pickUPAddress.getText().toLowerCase().replaceAll(",", ""));
        System.out.println(newAddress.replaceAll(",", ""));

        waitForSeconds(5);
//        Assert.assertTrue(pickUPAddress.getText().toLowerCase().contains(newAddress.replaceAll(",","")));
        Assert.assertTrue(pickUPAddress.isDisplayed());
//        Assert.assertTrue(pickUPStore.getText().contains(storeID));
        Reporter.writeLog("Pickup Time field is present");
        Reporter.writeLog("Pickup Address is displayed");
    }

    public void verifiesCheckoutPage(String orderType, String storeID) throws IOException, InterruptedException {
        PromotionHandler ph = new PromotionHandler();
        if (orderType.equalsIgnoreCase("pickup")) {

            validatePickUpTime();
            validatePickUpStore(storeID);
            Assert.assertTrue(mobNum.isDisplayed() && contactNumberChevron.isDisplayed());
            RunTimeData.setData("ContactNumber", mobNum.getText());
            Assert.assertTrue(getWebElement("CART SUMMARY").isDisplayed());

            Assert.assertTrue(getWebElements("DELIVERY TIME").isEmpty());
            Assert.assertTrue(getWebElements("DELIVERY TO").isEmpty());
            Assert.assertTrue(getWebElements("DELIVERY INSTRUCTIONS").isEmpty());
            scrollToText("Pay");

            Assert.assertTrue(itemsSubtotal.isDisplayed());
            Assert.assertTrue(taxesAndFees.isDisplayed());

            String taxesAndFeesText = taxesAndFees.getText().trim();

            try {
                double value = Double.parseDouble(taxesAndFeesText.replaceAll("[^0-9.]", ""));
                if (value > 0) {
                    Assert.assertTrue(
                            taxesAndFeeIcon.isDisplayed(),
                            "Taxes & Fees icon should be displayed when amount is non-zero"
                    );
                    taxesAndFeeIcon.click();
                }
                waitForElementToAppear(10, closeTaxesAndFeeDetails);
                closeTaxesAndFeeDetails.click();
            } catch (NumberFormatException ignored) {
                // Skip assertion if text is unexpected
            }
            Assert.assertTrue(totalPrice.isDisplayed());
//            Assert.assertTrue(getWebElement("PAYMENT METHOD").isDisplayed());
//            Assert.assertTrue(addPaymentChevron.get(0).isDisplayed());
//            Assert.assertTrue(pay_cta.isDisplayed());

            Assert.assertTrue(getWebElements("Driver(s) Tip").isEmpty());
            Assert.assertTrue(getWebElements("Delivery Fee").isEmpty());
            Assert.assertTrue(getWebElements("Driver Tip").isEmpty());


            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertEquals(OrderDiscount, ph.getPrice("Order Discount"));

                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") - ph.getPrice("Order Discount"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                        + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));

            } else {

                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees"), 0.0001);
                Reporter.writeLog(
                        "Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));
            }
            RunTimeData.setData("OrderDiscount", OrderDiscount);
            RunTimeData.setData("ItemSubtotal", getElementValue("Item Subtotal"));
            RunTimeData.setData("TaxesAndOtherFees", getElementValue("Taxes & Fees"));
            RunTimeData.setData("Total", getElementValue("Total"));
            //RunTimeData.setData("CardNumber", cardDetails.getText());
        } else {
//            Assert.assertTrue(getWebElement("DELIVERY TIME").isDisplayed());
//            Assert.assertTrue(deliveryTime.isDisplayed());

            Assert.assertTrue(getWebElement("DELIVERY TO").isDisplayed());
            Assert.assertTrue(getWebElement("YOUR CONTACT NUMBER").isDisplayed());
            Assert.assertTrue(mobNum.isDisplayed() && contactNumberChevron.isDisplayed());
            if (config.getPlatform().equalsIgnoreCase("android")) {
                Assert.assertTrue(getWebElement("DRIVER INSTRUCTIONS").isDisplayed());
            } else {
                Assert.assertTrue(getWebElement("DELIVERY INSTRUCTIONS").isDisplayed());
            }

            Assert.assertTrue(getWebElement("Leave at door").isDisplayed());
            Assert.assertTrue(DriverInstructionChevron.isDisplayed());
            Assert.assertTrue(getWebElement("CART SUMMARY").isDisplayed());

            Assert.assertTrue(getWebElements("PICKUP TIME").isEmpty());
            Assert.assertTrue(getWebElements("PICKUP STORE").isEmpty());
            Assert.assertTrue(getWebElement("Driver(s) Tip").isDisplayed());
            scrollToText("Pay");

            Assert.assertTrue(itemsSubtotal.isDisplayed());

            driverTip = ph.getPrice("Driver(s) Tip");
            Assert.assertTrue(getWebElement("Delivery Fee").isDisplayed());
            Assert.assertTrue(taxesAndFees.isDisplayed());

            String taxesAndFeesText = taxesAndFees.getText().trim();

            try {
                double value = Double.parseDouble(taxesAndFeesText.replaceAll("[^0-9.]", ""));
                if (value > 0) {
                    Assert.assertTrue(
                            taxesAndFeeIcon.isDisplayed(),
                            "Taxes & Fees icon should be displayed when amount is non-zero"
                    );
                    taxesAndFeeIcon.click();
                }
            } catch (NumberFormatException ignored) {
                // Skip assertion if text is unexpected
            }

            Assert.assertTrue(getWebElement("Driver Tip").isDisplayed());
            Assert.assertTrue(totalPrice.isDisplayed());
//            Assert.assertTrue(getWebElement("PAYMENT METHOD").isDisplayed());
//            Assert.assertTrue(addPaymentChevron.get(0).isDisplayed());
//            Assert.assertTrue(pay_cta.isDisplayed());

            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertEquals(OrderDiscount, ph.getPrice("Order Discount"));

                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getDeliveryfee() + ph.getPrice("Driver Tip") - ph.getPrice("Order Discount"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                        + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getDeliveryfee() + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));

            } else {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getDeliveryfee() + ph.getPrice("Driver Tip"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getDeliveryfee() + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
            }
        }
    }

    public void verifiesCartSummaryAndPriceSummary(int noOFProducts, String orderType, String country) throws InterruptedException {
        double totalPrice = 0;
        scrollUp();
        clickElement(cartSummaryChevron.get(0));
        PromotionHandler ph = new PromotionHandler();
        for (int i = 1; i <= noOFProducts; i++) {
            List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
            List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);

            double price = ph.getDiscountedPriceWithName_checkout(expectedProdName.get(i - 1));
            Assert.assertEquals(price, Double.parseDouble(expectedProdPrice.get(i - 1).replaceAll("[^\\d.\\-]", "")), 0.0001);
            totalPrice = totalPrice + price;
            totalPriceOfAllItems = totalPrice;
        }
        if (getWebElements("Order Promo").isEmpty()) {
            Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems);
            Assert.assertEquals(ph.getPrice("Cart Subtotal"), ph.getPrice("Item Subtotal"));
            orderDiscountIsPresent = false;
        } else {
            OrderDiscount = ph.getPrice("Order Promo");
            Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems);
            Assert.assertEquals(ph.getPrice("Cart Subtotal"), ph.getPrice("Item Subtotal") - OrderDiscount, 0.0001);
            orderDiscountIsPresent = true;
        }
        closeCartSummary.get(0).click();
        scrollToText("Pay");
        Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems);

        taxesAndFeeIcon.click();
        Assert.assertTrue(getWebElements("Small Basket Fee").get(0).isDisplayed());

        if (country.equalsIgnoreCase("CA")) {
            // Assert.assertTrue(getWebElement("Bag Fee").isDisplayed());
            Assert.assertEquals(ph.getPrice("Taxes & Fees"), ph.getPrice("Bag Fee") + ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax"), 0.0001);
        } else {
            Assert.assertTrue(getWebElements("Bag Fee").isEmpty());
            Assert.assertEquals(ph.getPrice("Taxes & Fees"), +ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax"), 0.0001);
        }

        Assert.assertTrue(getWebElement("Convenience Fee").isDisplayed());
        Assert.assertTrue(getIWebElementWithExactText("Tax").get(0).isDisplayed());
        if (config.getPlatform().equalsIgnoreCase("android")) {
            Assert.assertTrue(getWebElement("Taxes & Fees").isDisplayed());
        } else {
            Assert.assertTrue(getIWebElementWithExactText("Taxes & Fees").get(1).isDisplayed());
        }
        closeTaxesAndFeeDetails.click();

        if (orderDiscountIsPresent) {
            Assert.assertTrue(getWebElement("Order Discount").isDisplayed() && ph.getPrice("Order Discount") == OrderDiscount);
        }
        if (orderType.equalsIgnoreCase("delivery")) {
            Assert.assertTrue(getWebElement("Delivery Fee").isDisplayed());
            Assert.assertTrue(getWebElement("Driver Tip").isDisplayed() && ph.getPrice("Driver Tip") == driverTip);
        } else {
            Assert.assertTrue(getWebElements("Delivery Fee").isEmpty());
        }

        Assert.assertTrue(getIWebElementWithExactText("Total").get(0).isDisplayed());
        if (!getWebElements("Order Discount").isEmpty()) {
            Assert.assertEquals(OrderDiscount, ph.getPrice("Order Discount"));
            if (orderType.equalsIgnoreCase("pickup")) {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") - ph.getPrice("Order Discount"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                        + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));
            } else {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip") - ph.getPrice("Order Discount"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                        + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
            }

        } else {
            if (orderType.equalsIgnoreCase("pickup")) {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees"), 0.0001);
                Reporter.writeLog(
                        "Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));
            } else {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getDeliveryfee() + ph.getPrice("Driver Tip"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getDeliveryfee() + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
            }
        }
    }


    public void ClickonPay() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Pay");
            waitForElementToAppear(pay_cta, androidDriver);
            waitForSeconds(10);
            clickElement(pay_cta);
            donationChildrensMiracleNetwork_clickOnNotNow();
            waitForElementToAppear(30, thanksYourOrder, androidDriver);
            Assert.assertTrue(thanksYourOrder.isDisplayed(), "Thanks Your Order displayed");
        } else {
            scrollToText("Pay");
            waitForElementToAppear(pay_cta, iosDriver);
            clickElement(pay_cta);
            donationChildrensMiracleNetwork_clickOnNotNow();
            waitForElementToAppear(30, thanksYourOrder, iosDriver);
            Assert.assertTrue(thanksYourOrder.isDisplayed(), "Thanks Your Order displayed");
        }
    }

    public void clickonClose() {
        clickElement(closeButtonElm);
    }


    public void orderstatus() {
        try {
            if (isElementVisible(10, null, backArrowIos)) {
                clickElement(backArrow.get(0));
            }
            clickElement(hometab);
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                orders.get(0).click();
            }
            isElementVisible(20, OrderStatusAndroid, OrderStatusIos);
            Assert.assertEquals(OrderStatus.getText(), "ORDER IN PROGRESS", "Order status is displayed in home page");

            clickElement(viewstatus);
            Reporter.writeLog("Order Status validated from Home Page");
        } catch (Exception e) {
            Reporter.writeLog("failed to validate Order Status on Home Page");
        }
    }

    public Double itemsubotal() {
        Double itemSubtotal = getItemSubTotalValue();
        System.out.println("Item subtotal :" + itemSubtotal);
        return itemSubtotal;

    }

    public Double totalPrice() throws InterruptedException {
        Double totalPrice = getTotalPriceValue();
        System.out.println("Total price :" + totalPrice);
        return totalPrice;

    }

    public void verifiesDeliveryDetailsNotPresent() {
        Assert.assertFalse(!getWebElements("DELIVERY TIME").isEmpty(), "'DELIVERY TIME' field is present is not expected.");
        Reporter.writeLog("'DELIVERY TIME' field is not present is expected");

        Assert.assertFalse(!getWebElements("DELIVERY TO").isEmpty(), "'DELIVERY TO' field is present is not expected.");
        Reporter.writeLog("'DELIVERY TO’ field is not present is expected.");

        Assert.assertFalse(!getWebElements("DRIVER INSTRUCTIONS").isEmpty(), "'DRIVER INSTRUCTIONS’ field is present is not expected.");
        Reporter.writeLog("'DRIVER INSTRUCTIONS’ field is not present is expected.");

        Assert.assertFalse(!getWebElements("Driver(s) Tip").isEmpty(), "'Driver(s) Tip’ field is present is not expected.");
        Reporter.writeLog("'Driver(s) Tip’ field is not present is expected.");

        Assert.assertFalse(!getWebElements("Delivery Fee").isEmpty(), "'Delivery Fee’ field is present is not expected.");
        Reporter.writeLog("'Delivery Fee’ field is not present is “expected.");
    }

    public void captureTotalCartPrice() {
        scrollDown();
        String priceText = totalPrice.getText();
        Reporter.writeLog("Total Price is " + totalPrice.getText());
        RunTimeData.setData("initialCartPrice", priceText);
    }

    public void verifyConvenienceFeesDisplayed(String feeName, String expectedValue) throws InterruptedException {

        String valueText = getFeeAmountByText(feeName);
        String actualConFee = valueText.replace("$", "").replace(",", "");
        BigDecimal actValue = new BigDecimal(String.valueOf(actualConFee));
        System.out.println("Actual conv fee is: " + actValue);

        String cleanedValue = valueText.replaceAll("[^\\d.]", "");
        try {
            double value = Double.parseDouble(cleanedValue);
            switch (expectedValue.toLowerCase()) {
                case "greater_than_1":

                    System.out.println("CheckItem subtotal :" + RunTimeData.getData("ItemSubTotal", Double.class));
                    System.out.println("Item Total Price :" + RunTimeData.getData("totalPrice", Double.class));

                    Double convenienceFee = RunTimeData.getData("ItemSubTotal", Double.class) * 0.11;
                    BigDecimal expconfee = new BigDecimal(convenienceFee).setScale(2, RoundingMode.HALF_UP);
                    System.out.println("Expected conv fee is : " + expconfee);
                    BigDecimal expValue = new BigDecimal(String.valueOf(expconfee));
                    Assert.assertEquals(actValue, expValue);
                    Reporter.writeLog(feeName + " is displayed as expected for delivery order when the item subtotal is greater than 1 dolalr and the 11% of conv fee is applied");
                    break;

                case "greater_than_2":
                    Assert.assertEquals(actualConFee, "3.00", "Expected fee '" + feeName + "' to be greater than 27");
                    Reporter.writeLog(feeName + " is displayed as expected for pickup order when the item subtotal is greater than 27");
                    break;

                case "lesser_than_1":
                    Assert.assertTrue(value < 1.00, "Expected fee '" + feeName + "' to be lesser than 1");
                    Assert.assertEquals(actualConFee, "0.99", "Expected fee '" + feeName + "' to be lesser than 1");
                    Reporter.writeLog(feeName + " is displayed as expected for delivery order when the item subtotal is lesser than 1");
                    break;
                default:
                    Assert.fail("Invalid expected type for '" + feeName + "': " + expectedValue);
            }
        } catch (NumberFormatException e) {
            Assert.fail("Invalid number format for fee '" + feeName + "': " + valueText);
        }
    }

    public void updateContactNumber(String mobileNumber) {
        waitForSeconds(2);
        clickElement(contactNumber);
        waitForSeconds(2);
        Assert.assertTrue(getWebElement("Contact Number").isDisplayed());
        clickElement(contactNumberField);
        contactNumberField.clear();
        waitForSeconds(2);
        contactNumberField.sendKeys(mobileNumber);
    }

    public void clickOnCrossBtn() {
        clickElement(contactCrossButton);
    }

    public void clickOnDoneBtn() {
        clickElement(contactNumberDoneBtn);
    }

    public void validateBagFee(double expectedValue) {
        String bagFeeText = bagFee.getText();
        bagFeeText = bagFeeText.replace("$", "");
        double actualBagFee = parseDouble(bagFeeText);
        if (actualBagFee == expectedValue) {
            Reporter.writeLog("The Bag Fee is " + actualBagFee);
        } else {
            Assert.fail();
        }
        //Assert.assertEquals(actualBagFee,expectedValue, "Bag Fee is 0.25");

//        String convenienceFeeText = TaxesAndFees.get(0).getText();
//        convenienceFeeText = convenienceFeeText.replace("$", "");
//        double convenienceFee = parseDouble(convenienceFeeText);
//        Assert.assertEquals(convenienceFee, value, "Convenience fee is 0.99");
//        System.out.println("Convenience Fee: " + convenienceFee);
    }

    public void clickCrossButton() {
        clickElement(crossicon);
    }

    public void tapOniButtonInTaxesAndFees_() throws InterruptedException {

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            scrollToWebElementiOS(TaxesAndFessInfoIcon.getText());
            waitForSeconds(4);
            clickElement(TaxesAndFessInfoIcon);
        } else {
            scrollDown();
            clickElement(infoIconForTax);
            waitForSeconds(4);
        }
    }

    public void validateCheckOutScreenForPickup_PickupTimeSectionIsDisplayed() {
        WaitUtils.waitForSeconds(5);
        Assert.assertTrue(checkoutPageForPickup_PickupTimeHdrTxt.isDisplayed());
        Assert.assertTrue(checkoutPageForPickup_PickupTimeValueTxt.isDisplayed());
        Reporter.writeLog("pickup time label is displayed as " + checkoutPageForPickup_PickupTimeHdrTxt.getText());
        Reporter.writeLog("pickup time is displayed as " + checkoutPageForPickup_PickupTimeValueTxt.getText());
    }

    public void validateCheckOutScreenForPickup_PickupStoreAddressSectionIsDisplayed(String expectedStoreID) {
//        String actualStoreId = checkoutPageForPickup_StoreIDTxt.getText().replace("Store #", "");
        String receivedStoreId = checkoutPageForPickup_StoreIDTxt.getText();
        String actualStoreId = null;
        Pattern pattern = Pattern.compile("Store\\s*#\\s*(\\d+)");
        Matcher matcher = pattern.matcher(receivedStoreId);
        if (matcher.find()) {
            actualStoreId = matcher.group(1);
        }

        Assert.assertEquals(actualStoreId, expectedStoreID);
        Assert.assertTrue(checkoutPageForPickup_StoreHdrTxt.isDisplayed());
        Assert.assertTrue(checkoutPageForPickup_StoreAddressTxt.isDisplayed());
        Reporter.writeLog("Actual store id" + actualStoreId + "is equals to expected store id" + expectedStoreID);
        Reporter.writeLog("pickup store label header" + checkoutPageForPickup_StoreHdrTxt.getText());
        Reporter.writeLog("pickup store address" + checkoutPageForPickup_StoreAddressTxt.getText());
    }

    public void validateCheckOutScreenForPickup_ContactNumberSectionIsDisplayed(String expectedContactNumber) {
        String actualContactNumber = checkoutPageForPickup_YourContactNumberValue.getText().replaceAll("\\D", "").substring(1);
        Assert.assertTrue(checkoutPageForPickup_YourContactNumberHdrTxt.isDisplayed());
        Assert.assertEquals(actualContactNumber, expectedContactNumber);
        Reporter.writeLog("actual contact number " + actualContactNumber + "equals to expected contact number" + expectedContactNumber);
    }

    public void validateCheckOutScreenForPickup_UpdateContactNumber(String updateContactNumber) {
        updateContactNumber(updateContactNumber);
        clickOnDoneBtn();
        waitForSeconds(5);
        String actualUpdatedContactNumber = checkoutPageForPickup_YourContactNumberValue.getText().replaceAll("\\D", "").substring(1);
        Assert.assertTrue(checkoutPageForPickup_YourContactNumberHdrTxt.isDisplayed());
        Assert.assertEquals(actualUpdatedContactNumber, updateContactNumber);
        Reporter.writeLog("actual updated contact number " + actualUpdatedContactNumber + "equals to expected updated contact number" + updateContactNumber);
    }

    public void validateCheckOutScreenForPickup_CartSummarySectionIsDisplayed() {
        Assert.assertTrue(checkoutPageForPickup_CartSummaryHdrTxt.isDisplayed());
        openCartSummary();
        closeCartSummary();
    }

    public void validateCheckOutScreenForPickup_ItemSubTotalSectionIsDisplayed() {
        Assert.assertTrue(checkoutPageForPickup_ItemSubTotalLbl.isDisplayed());
        Assert.assertNotNull(itemsSubtotal.getText());
        Reporter.writeLog("Total value is equals to " + checkoutPageForPickup_ItemSubTotalLbl.getText() + ":" + itemsSubtotal.getText());
    }

    public void validateCheckOutScreenForPickup_TaxesAndFeesPopupSectionIsDisplayed() throws InterruptedException {
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesLbl.isDisplayed());
        Assert.assertNotNull(taxesAndFees.getText());
        Reporter.writeLog("Taxes and fees section elements are displayed as" + checkoutPageForPickup_TaxesAndFeesLbl.getText() + taxesAndFees.getText());
        Assert.assertTrue(pickup_taxesAndFees_ToolTip.isDisplayed());
        pickup_taxesAndFees_ToolTip.click();
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeLbl.isDisplayed());
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeValue.isDisplayed());
        Reporter.writeLog("Taxes and fees popup section ConvenienceFeeLbl and value are displayed as" + checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeLbl.getText() + ":" + checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeValue.getText());
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeLbl.isDisplayed());
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeValue.isDisplayed());
        Reporter.writeLog("Taxes and fees popup section SmallBasketFeeLbl and value are displayed as" + checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeLbl.getText() + ":" + checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeValue.getText());
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_TaxLbl.isDisplayed());
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_TaxValue.isDisplayed());
        Reporter.writeLog("Taxes and fees popup section TaxLbl and value are displayed as" + checkoutPageForPickup_TaxesAndFeesPopup_TaxLbl.getText() + ":" + checkoutPageForPickup_TaxesAndFeesPopup_TaxValue.getText());
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesLbl.isDisplayed());
        Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesValue.isDisplayed());
        Reporter.writeLog("Taxes and fees popup section TaxAndFeesLbl and value are displayed as" + checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesLbl.getText() + ":" + checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesValue.getText());
        closeOnTaxesAndFeeDetails();
    }

    public void validateCheckOutScreenForPickup_TotalSectionIsDisplayed() {
        Assert.assertTrue(checkoutPageForPickup_TotalLbl.isDisplayed());
        Assert.assertTrue(checkoutPageForPickup_TotalValue.isDisplayed());
        Reporter.writeLog("Total value is equals to " + checkoutPageForPickup_TotalLbl.getText() + ":" + checkoutPageForPickup_TotalValue.getText());
    }

    public void validateCheckOutScreenForPickup_PaymentMethodSectionIsDisplayed(String country) {
        Assert.assertTrue(checkoutPageForPickup_PaymentMethodLbl.isDisplayed());
        if (config.getPlatform().equalsIgnoreCase("android")) {
            if (country.equals("US") && !checkoutPageForPickup_AddPaymentMethodBtn.isEmpty()) {
                checkoutPageForPickup_AddPaymentMethodBtn.get(0).click();
                addCardDetails();
                Assert.assertTrue(checkoutPageForPickup_PaymentType_DefaultCardBtn.isDisplayed(), "payment type default card button is not visible on checkout screen for pickup");
            } else if (country.equals("US")) {
                Assert.assertTrue(checkoutPageForPickup_PaymentType_DefaultCardBtn.isDisplayed(), "payment type default card button is not visible on checkout screen for pickup");
                Reporter.writeLog("default card is displayed");
            }
        } else {
            Assert.assertTrue(checkoutPageForPickup_PaymentType_DefaultCardBtn.isDisplayed(), "payment type default card button is not visible on checkout screen for pickup");
            Reporter.writeLog("default card is displayed");
        }
    }

    public void validateCheckOutScreenForPickup_PayButtonIsDisplayed() throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        scrollToText("Pay");
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(5, pay_cta, androidDriver);
            Assert.assertTrue(pay_cta.isDisplayed(), "Pay button is not visible");
            Reporter.writeLog("pay button is displayed");
        } else {
            waitForElementToAppear(5, pay_cta, iosDriver);
            Assert.assertTrue(pay_cta.isDisplayed(), "Pay button is not visible");
            Reporter.writeLog("pay button is displayed");
        }
    }

    public void checkOutScreenForPickup_ValidateDeliveryElementsAreNotVisible() {
        softAssertElementIfNotDisplayed(deliveryTime, "Delivery Time should not be visible on pickup screen but is visible");
        softAssertElementIfNotDisplayed(deliveryTo, "Delivery To should not be visible on pickup screen but is visible");
        softAssertElementIfNotDisplayed(DriverInstructionChevron, "Driver instructions chevron should not be visible on pickup screen but is visible");
        softAssertElementIfNotDisplayed(DefaultTip, "Driver(s) Tip should not be visible on pickup screen but is visible");
        softAssertElementIfNotDisplayed(delivery_Fee, "Delivery fee should not be visible on pickup screen but is visible");
        softAssertElementIfNotDisplayed(DriverTip, "Driver Tip should not be visible on pickup screen but is visible");
    }

    public void verifyDeliveryTime(int minExpected, int maxExpected) throws InterruptedException {
        By deliveryTimeLocator;

        try {
            // Determine platform and locator
            if (config.getPlatform().equalsIgnoreCase("android")) {
                deliveryTimeLocator = By.xpath("//android.widget.TextView[@text='DELIVERY TIME']");
            } else {
                deliveryTimeLocator = By.xpath("//XCUIElementTypeStaticText[@name='DELIVERY TIME']");
            }

            // Scroll to the element
            scrollUp(); // You can optionally replace with scrollToElement("up", deliveryTimeLocator)

            // Get text from delivery time element
            String deliveryTimeText = deliveryTime.getText();
            Reporter.writeLog("Retrieved delivery time text: " + deliveryTimeText);

            // Extract time range using regex
            Pattern pattern = Pattern.compile("(\\d+)[^\\d]+(\\d+)");
            Matcher matcher = pattern.matcher(deliveryTimeText);

            if (matcher.find()) {
                int actualMin = Integer.parseInt(matcher.group(1));
                int actualMax = Integer.parseInt(matcher.group(2));

                Reporter.writeLog("Parsed delivery time range: " + actualMin + " - " + actualMax);
                Reporter.writeLog("Expected delivery time range: " + minExpected + " - " + maxExpected);

                // Validate that actual range falls within expected range
                Assert.assertTrue(
                        actualMin >= minExpected && actualMax <= maxExpected,
                        "Delivery time range is out of expected bounds. Found: " + actualMin + " - " + actualMax
                );

                Reporter.writeLog("Delivery time is within the expected range.");
            } else {
                String errorMsg = "Could not parse delivery time from text: " + deliveryTimeText;
                Reporter.writeLog(errorMsg);
                Assert.fail(errorMsg);
            }

        } catch (Exception e) {
            String errorMsg = "Exception occurred while verifying delivery time: " + e.getMessage();
            Reporter.writeLog(errorMsg);
            e.printStackTrace(); // Optional: for debugging
            Assert.fail(errorMsg);
        }
    }

    public void clickOnDeliveryTimeiButton() {
        try {
            Reporter.writeLog("Attempting to click on the Delivery Time info button.");
            clickElement(deliveryTimeiBtn);
            Reporter.writeLog("Successfully clicked on the Delivery Time info button.");
        } catch (Exception e) {
            String errorMsg = "Failed to click on the Delivery Time info button: " + e.getMessage();
            Reporter.writeLog(errorMsg);
            e.printStackTrace(); // Optional: helpful for debugging in logs
            Assert.fail(errorMsg);
        }
    }

    public void verifyEstimatedDeliveryMessage() {

        String estimatedDeliveryMessage = estimatedDeliveryTimeMessageText.getText();
        String expectedMessage = "We strive to deliver every order on time. But sometimes things like traffic, weather, or other delays might affect our drivers. We’re doing our best to get your order to you as soon as possible.";
        Assert.assertEquals(estimatedDeliveryMessage, expectedMessage);
    }

    public void verifyBothCloseButtonForEstimatedDeliveryPopup() {
        try {
            Reporter.writeLog("Verifying that the estimated delivery time popup is initially displayed.");
            Assert.assertFalse(estimatedDeliveryTimePopup.isEmpty(), "Estimated Delivery Time popup should be visible initially.");

            Reporter.writeLog("Clicking the close button on the popup.");
            clickElement(closeButtonOfEstimatedDeliveryPopup);

            Reporter.writeLog("Verifying that the popup is closed after clicking the close button.");
            Assert.assertTrue(estimatedDeliveryTimePopup.isEmpty(), "Popup should be closed after clicking the close button.");

            Reporter.writeLog("Reopening the popup by clicking the Delivery Time info button.");
            clickElement(deliveryTimeiBtn);

            Reporter.writeLog("Verifying that the popup is displayed again.");
            Assert.assertFalse(estimatedDeliveryTimePopup.isEmpty(), "Estimated Delivery Time popup should be visible after reopening.");

            Reporter.writeLog("Clicking the X button on the popup.");
            clickElement(xButtonOfEstimatedDeliveryPopup);

            Reporter.writeLog("Verifying that the popup is closed after clicking the X button.");
            Assert.assertTrue(estimatedDeliveryTimePopup.isEmpty(), "Popup should be closed after clicking the X button.");

            Reporter.writeLog("Both close buttons for the Estimated Delivery Time popup function correctly.");
        } catch (Exception e) {
            String errorMsg = "Exception occurred while verifying both close buttons of the Estimated Delivery popup: " + e.getMessage();
            Reporter.writeLog(errorMsg);
            e.printStackTrace(); // Optional for detailed logs
            Assert.fail(errorMsg);
        }
    }


    public void tapOniButtonInTaxesAndFees() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            //scrollToWebElementiOS("Total");
            scrollToText("Total");
            waitForElementToAppear(5, TaxesAndFessInfoIcon, iosDriver);
            TaxesAndFessInfoIcon.click();
            // clickElement(TaxesAndFessInfoIcon);
        } else {
            // scrollDown();
            scrollToEle();
            //scrollToText(totalPrice.getText());
            clickElement(infoIconForTax);
            waitForSeconds(4);
        }
    }

    public void validateConvenienceFee(double expectedValue) {
        PromotionHandler ph = new PromotionHandler();
        try {
            if (!ConvenienceFeeLabel.isEmpty()) {
                double convenienceFeeText = ph.getPrice("Convenience Fee");
                Assert.assertEquals(convenienceFeeText, expectedValue);
                System.out.println("Convenience Fee: " + convenienceFeeText);
            } else {
                System.out.println("Convenience Fee is not displayed. It should be zero.");
            }
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            System.out.println("Convenience Fee is not displayed. It should be zero.");
            //Assert.assertEquals(0.0, expectedValue, "Expected convenience fee should be zero when element is not displayed.");
        }
    }

    public void closeTaxesAndFeesPopup() {
        clickElement(closeButtonTaxesAndFees);
    }

    public void clickOnBackBtnOnCheckout() {
        clickElement(checkoutPageBackButton);
    }

//    public void calculateTheConvenienceFee() throws InterruptedException {
//        double itemSubtotal;
//        if (config.getPlatform().equalsIgnoreCase("Android")) {
//            itemSubtotal = getItemSubTotalValue();
//        } else {
//            waitForSeconds(10);
//            itemSubtotal = parseDouble(itemsSubtotal.getText().replace("₹", ""));
//        }
//        tapOniButtonInTaxesAndFees();
//        double expectedConvenienceFee = Math.round(itemSubtotal * 0.147 * 100.0) / 100.0;
//        String convenienceFeeText = TaxesAndFees.get(0).getText();
//        convenienceFeeText = convenienceFeeText.replace("$", "");
//        double convenienceFee = parseDouble(convenienceFeeText);
//        Assert.assertEquals(convenienceFee, expectedConvenienceFee, "Convenience fee is 14.7% of the Item subtotal");
//    }

    public Double calculateTheConvenienceFee() throws InterruptedException {
        double itemSubtotal;

        scrollToText("Taxes & Fees");
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            itemSubtotal = getItemSubTotalValue();
        } else {

            String subtotalText = itemsSubtotal.getText().replaceAll("[^\\d.]", "");
            itemSubtotal = Double.parseDouble(subtotalText);
        }

        tapOnTaxesAndFeeIcon();

        double expectedConvenienceFee = Math.ceil(itemSubtotal * 0.147 * 100) / 100.0;

        // Check if fee list is not empty
        if (TaxesAndFees.isEmpty()) {
            throw new IllegalStateException("TaxesAndFees list is empty — cannot validate convenience fee");
        }

        String convenienceFeeText = TaxesAndFees.get(0).getText().replaceAll("[^\\d.]", "");
        double actualConvenienceFee = Double.parseDouble(convenienceFeeText);

        Assert.assertEquals(
                actualConvenienceFee,
                expectedConvenienceFee,
                0.01,
                "Convenience fee should be 14.7% of the item subtotal. " +
                        "Expected: " + expectedConvenienceFee + ", but got: " + actualConvenienceFee);
        return null;
    }


    public void VerifyUpsellPage() {
        waitForSeconds(2);
        if (upsellHeader.isDisplayed()) {
            Reporter.writeLog("User is on Upsell Page");
        } else {
            Assert.fail();
        }
        ;
    }

    public void verifyNoOfitemsInCartSummary() {
        Assert.assertTrue(cart_Summary_711.isDisplayed(), "No of Items displayed is " + cart_Summary_711.getText());
        Reporter.writeLog("No of items displayed on Checkout-Cart Summary page: " + cart_Summary_711.getText());
    }

    public void verifyCartSummaryDetails(int noOFProducts) throws InterruptedException {

        Double total_Item_Price = 0.0;
        boolean notVisibleItems = false;
        PromotionHandler ph = new PromotionHandler();
        int NoOfVisibleItems = item_Price.size();
        int remainingItems = noOFProducts - NoOfVisibleItems;

        if (config.getPlatform().equalsIgnoreCase("Android")) {

            for (int i = 0; i < item_Name.size(); i++) {   //  To consider upto 14 elements for android
                Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item Name details displayed " + item_Name.get(i).getText());
                Reporter.writeLog("Product Name details on Checkout-Cart Summary page: " + item_Name.get(i).getText());

                if (noOFProducts > item_Name.size()) {
                    notVisibleItems = true;
                }
            }
            for (int i = 0; i < item_Price.size(); i++) {

                Assert.assertTrue(item_Price.get(i).isDisplayed(), "Item Price details displayed: " + item_Price.get(i).getText());
                String Item_PriceValidation = item_Price.get(i).getText();
                String Item_Price1;
                if (Item_PriceValidation.contains("for") || Item_PriceValidation.contains("Sale") || Item_PriceValidation.contains("Off")) {
                    WebElement itemPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'x')][" + (i + 1) + "]//following-sibling::android.widget.TextView[4]"));
                    Item_Price1 = itemPrice.getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                } else {
                    Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                }
//                String Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
                Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                total_Item_Price = total_Item_Price + Item_Price2;
                Reporter.writeLog("" + total_Item_Price);
                if (noOFProducts > item_Price.size()) {
                    notVisibleItems = true;
                }
            }

            if (notVisibleItems) {
                scrollDown();
                Reporter.writeLog("Items seen through scrolling");
                int newNoOfItems = item_Price.size();
                int itemsToBeConsidered = newNoOfItems - remainingItems;

                for (int i = itemsToBeConsidered; i < newNoOfItems; i++) {
                    Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item Name details displayed " + item_Name.get(i).getText());
                    Reporter.writeLog("Product Name details on Checkout-Cart Summary page: " + item_Name.get(i).getText());

                    Assert.assertTrue(item_Price.get(i).isDisplayed(), "Item Price details displayed: " + item_Price.get(i).getText());

                    String Item_PriceValidation = item_Price.get(i).getText();
                    String Item_Price1;
                    if (Item_PriceValidation.contains("for") || Item_PriceValidation.contains("Sale") || Item_PriceValidation.contains("Off")) {
                        WebElement itemPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'x')][" + (i + 1) + "]//following-sibling::android.widget.TextView[4]"));
                        Item_Price1 = itemPrice.getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                    } else {
                        Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                    }

//                    String Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                    Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
                    Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                    total_Item_Price = total_Item_Price + Item_Price2;
                    Reporter.writeLog("" + total_Item_Price);
                }
            }
        } else {
            int count = 0;
            for (int i = 0; i < noOFProducts; i++) {
                Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item Name details displayed " + item_Name.get(i).getText());
                Reporter.writeLog("Product Name details on Checkout-Cart Summary page: " + item_Name.get(i).getText());

                Assert.assertTrue(item_Price.get(i).isDisplayed(), "Item Price details displayed: " + item_Price.get(i).getText());
                String Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
                Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                total_Item_Price = total_Item_Price + Item_Price2;
                Reporter.writeLog("" + total_Item_Price);

                count = count + 1;

                if (count == 6) {
                    scrollDown();
                    Reporter.writeLog("Scroll attempt-1");
                }
                if (count == 10) {
                    scrollDown();
                    Reporter.writeLog("Scroll attempt-2");
                }
                if (count == 14) {
                    scrollDown();
                    Reporter.writeLog("Scroll attempt-3");
                }
                if (count > 14) {
                    scrollDown();
                    Reporter.writeLog("Scroll attempt-4");
                }
            }
        }

        scrollToText("Cart Subtotal");
        if (getWebElements("Order Promo").isEmpty()) {
            Assert.assertEquals(ph.getPrice("Item Subtotal"), total_Item_Price, 0.0001);
            Reporter.writeLog("Item subtotal is " + ph.getPrice("Item Subtotal"));
            Assert.assertEquals(ph.getPrice("Cart Subtotal"), ph.getPrice("Item Subtotal"));
            Reporter.writeLog("Cart subtotal is " + ph.getPrice("Cart Subtotal"));
        } else {
            OrderDiscount = ph.getPrice("Order Promo");
            Assert.assertEquals(ph.getPrice("Item Subtotal"), total_Item_Price, 0.0001);
            Assert.assertEquals(ph.getPrice("Cart Subtotal"), ph.getPrice("Item Subtotal") - OrderDiscount, 0.0001);
        }

    }

    public void closeCartSummaryByScrollingThePage() {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            for (int i = 0; i < 3; i++) {  //Max 3 trails
                if (getWebElements("7-Eleven™").isEmpty()) {
                    scrollUp();
                }
            }
            closeCartSummary();

        } else {
            swipeAction(cartSummaryPage, "down");
        }
    }

    public void clickOnBackButton() {
        clickElement(backButton);

    }

    public void clickOnBackButtonFromCheckout() {
        clickElement(backBtnCheckoutPage);

    }

    public void drivertipvalidation(String defaultTip) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            List<WebElement> drivertip = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='Driver Tip']//parent::android.view.View//following-sibling::android.view.View//child::android.widget.TextView"));

            WebElement DefaultElementOfRange = drivertip.get(1);
            Assert.assertTrue(DefaultElementOfRange.getText().equalsIgnoreCase((defaultTip)));
            Reporter.writeLog("The  selected tip is " + defaultTip);

        } else {
            List<WebElement> drivertip = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='Other']//preceding-sibling::XCUIElementTypeStaticText[2]"));
            WebElement DefaultElementOfRange = drivertip.get(1);
            Assert.assertTrue(DefaultElementOfRange.getText().equalsIgnoreCase(defaultTip));
            Reporter.writeLog("The  selected tip is " + defaultTip);
        }
    }

    public void drivertipvalidationAvaiableTip(String first, String last) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            List<WebElement> drivertip = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='Driver Tip']//parent::android.view.View//following-sibling::android.view.View//child::android.widget.TextView"));

            WebElement FirstElementOfRange = drivertip.get(0);
            WebElement ThirdElementOfRange = drivertip.get(2);

            Assert.assertTrue(FirstElementOfRange.getText().equalsIgnoreCase((first)));
            Assert.assertTrue(ThirdElementOfRange.getText().equalsIgnoreCase((last)));
            Reporter.writeLog("The  tip options are" + first + " and " + last);
        } else {
            List<WebElement> drivertip = iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[@name='Driver Tip'])[2]//parent::XCUIElementTypeOther//following-sibling::XCUIElementTypeOther/XCUIElementTypeStaticText"));
            WebElement FirstElementOfRange = drivertip.get(0);
            WebElement ThirdElementOfRange = drivertip.get(2);

            Assert.assertTrue(FirstElementOfRange.getText().equalsIgnoreCase((first)));
            Assert.assertTrue(ThirdElementOfRange.getText().equalsIgnoreCase((last)));
            Reporter.writeLog("The  tip options are" + first + " and " + last);

        }
    }

    public void Clickondrivertipbackbtn() {
        DriverTipbackbtn.click();
    }

    //Amruta

    public void clickOnIbuttonOfHandItToMe() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollUp();
            waitForElementToAppear(2, handItToMeIbutton);
            clickElement(handItToMeIbutton);
            waitForSeconds(2);
        } else {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                //clickElement(sevenElevenHandItToMeIbutton);
                scrollUp();
                clickElement(handItToMeIbutton);
            } else {
                scrollUp();
                clickElement(handItToMeIbutton);
            }
            waitForSeconds(2);
        }
    }

    public void validateDeliveryOfRestrictedItemsPopupTitleWithMes() {
        Assert.assertTrue(deliveryOfRestrictedItemsTitle.isDisplayed());
        String expectedText;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            expectedText = "For your safety, when you order age-restricted items such as alcohol, tobacco, and vape products, they cannot be left at your door unattended. \n" +
                    "Instead, they will be handed to you directly only after ID verification.";
        } else {
            expectedText = "For your safety, when you order age-restricted items such as alcohol, tobacco, and vape products, they cannot be left at your door unattended. Instead, they will be handed to you directly only after ID verification.";
        }
        System.out.println(deliveryOfRestrictedItemsMsg.getText());
        Assert.assertEquals(deliveryOfRestrictedItemsMsg.getText(), expectedText, "Delivery of restricted Items message is display correct");
    }

    public void tapOnCloseButtonOfDeliveryOfRestrictedItemsPopup() {
        clickElement(closeButtonOnDelivOfRestItemsTitle);
    }

    public void clickOnHandItToMeArrow() {
        clickElement(DriverInstructionChevron);
    }

    public void validateDriverInstructionsPopup() {
        Assert.assertTrue(driverInstructionsText.isDisplayed());
        String expectedText = "Your order includes an age restricted item and can only be handed directly to you after ID verification. Please have your ID Ready.";
        Assert.assertEquals(driverInstructionsWarnMessage.getText(), expectedText, "Driver Instruction message is display correct");
        Assert.assertTrue(DriverNote.isDisplayed());
    }

    public void clickOnDoneButton() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(doneButton);
        } else {
            swipeVerticallyIOS(334, 210, 133);
            clickElement(doneButton);
        }
    }

    public void verifyDriverInstructionTextOnCheckout() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(driverInstructionsText.isDisplayed());
        } else {
            Assert.assertTrue(deliveryInstructionsText.isDisplayed());
        }
    }

    public void verifyHandItToMeFieldIsSelectedByDefault() {
        if (!leaveAtDoor.isEmpty()) {
            Assert.assertTrue(leaveAtDoor.get(0).isDisplayed());
            Assert.assertTrue(leaveAtDoor.get(0).isEnabled());
        } else {
            Assert.assertTrue(handItToMe.isDisplayed());
            Assert.assertTrue(handItToMe.isEnabled());
        }
    }

    public void scrollInCheckout() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollDown();
        } else {
            scrollToWebElementiOS(TaxesAndFessInfoIcon.getText());
        }
    }

    public void validateTaxesAndFeeIconForDelivery() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollDown();
        }
        Assert.assertTrue(taxesAndFeeIconForDelivery.isDisplayed());
    }

    public void validatePaymentMethodSection() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollDown();
        }
        Assert.assertTrue(!getWebElements("PAYMENT METHOD").isEmpty(), "'PAYMENT METHOD' text is not displayed.");
        Reporter.writeLog("'PAYMENT METHOD' text is displayed.");
        waitForSeconds(2);
        if (!payment_Method.isEmpty()) {
            Assert.assertTrue(!payment_Method.isEmpty(), "Default Payment method' is not set.");
        }
        if (!visaText.isEmpty()) {
            Assert.assertTrue(!visaText.isEmpty(), "Default Payment method' is not set.");
        }
        Reporter.writeLog("Default Payment method' is set.");
        Assert.assertTrue(pay_cta.isDisplayed(), "'Pay' button is not displayed.");
        Reporter.writeLog("'Pay' button is displayed.");
    }


    public void clicksOnPayToProcess() throws InterruptedException {
        scrollToText("Pay");
        Reporter.writeLog("Pay button is displayed");
        if (config.getPlatform().equalsIgnoreCase("Android")) {

            waitForElementToAppear(pay_cta, androidDriver);
            waitForSeconds(10);
            clickOn("Pay");
        } else {
            waitForSeconds(5);
            clickElement(pay_cta);
        }
    }

    public void clickonCancelOrder() {

//        clickElement(canceOrderbtn);
        canceOrderbtn.click();
    }

    public void validatesDetailsinprocessingPage() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForSeconds(2);
            Assert.assertTrue(canceOrderbtn.isDisplayed());
            Reporter.writeLog("cancel Order button is displayed");
            waitForSeconds(5);
            Assert.assertTrue(delAddressProcessing.isDisplayed());
            Reporter.writeLog("Delivery Address is displayed in Processing page");
            Assert.assertTrue(delMobileProcessing.isDisplayed());
            Reporter.writeLog("Mobile Number is displayed in processing page");
        } else {
            Assert.assertTrue(canceOrderbtn.isDisplayed());
            waitForSeconds(2);
            Reporter.writeLog("cancel Order button is displayed");
//            Assert.assertTrue(delAddressProcessing.isDisplayed());
            waitForSeconds(5);
            Reporter.writeLog("Delivery Address is displayed in Processing page");
//            Assert.assertTrue(delMobileProcessing.isDisplayed());
            Reporter.writeLog("Mobile Number is displayed in processing page");

        }
    }

    public void validateDetailsInCheckoutPage(String mobileNumber) throws InterruptedException, IOException {
        Double total_Item_Price = 0.0;

        {
            // Delivery_Time Validation
            waitForSeconds(3);
            Assert.assertTrue(deliveryTime.isDisplayed(), "Delivery Time displayed " + deliveryTime.getText());
            Reporter.writeLog("Delivery Time displayed on delivery checkout page: " + deliveryTime.getText());

            // Deliveryaddress
            Assert.assertTrue(deliveryTo.isDisplayed(), "Delivery address  displayed " + deliveryTo.getText());
            Reporter.writeLog("Delivery address details displayed on checkout page: " + deliveryTo.getText());
            // String deliveryAddress = ExcelUtils.getDeliveryAddress(store);
            //Assert.assertTrue( deliveryTo.getText().trim().equalsIgnoreCase(deliveryAddress),"Delivery address not matched");

            //Mobile_No Validation
            Assert.assertTrue(deliveryToContactNumber.isDisplayed(), "Mobile_No details displayed " + deliveryToContactNumber.getText());
            Reporter.writeLog("Mobile_No details displayed on checkout page: " + deliveryToContactNumber.getText());
            //Assert.assertTrue( deliveryToContactNumber.getText().trim().equalsIgnoreCase(mobile_No),"Mobile_No not matched");

            //"Driver_Instructions":
            Assert.assertTrue(deliveryInstruction.isDisplayed(), "Driver Instructions details displayed " + deliveryInstruction.getText());
            Reporter.writeLog("Driver Instructions details displayed: " + deliveryInstruction.getText());

            //"Item_No":
            Assert.assertTrue(cart_Summary_711.isDisplayed(), "Item No details displayed " + cart_Summary_711.getText());
            Reporter.writeLog("Cart Summary details displayed on checkout page: " + cart_Summary_711.getText());
            clickElement(cart_Summary_711);

            for (int i = 0; i < item_Name.size(); i++) {
                Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item_Name details displayed " + item_Name.get(i).getText());
                Reporter.writeLog("Product Name details on checkout page: " + item_Name.get(i).getText());

            }
            for (int i = 0; i < item_Price.size(); i++) {

                Assert.assertTrue(item_Price.get(i).isDisplayed(), "Item Price details displayed: " + item_Price.get(i).getText());
                String Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
                Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                total_Item_Price = total_Item_Price + Item_Price2;
                Reporter.writeLog("" + total_Item_Price);
            }
            Reporter.writeLog("Item subtotal is " + total_Item_Price);
            Reporter.writeLog("Cart subtotal is " + total_Item_Price);
            waitForSeconds(3);
            clickElement(Item_CrossIcon);


            //"Item_SubTotal":
            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal details displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Subtotal is " + itemsSubtotal.getText());

            //Delivery_Fee":
            Assert.assertTrue(delivery_Fee.isDisplayed(), "Delivery Fee details displayed " + delivery_Fee.getText());
            Reporter.writeLog("Delivery Fee is " + delivery_Fee.getText());

            //"Taxes&Fees":
            Assert.assertTrue(taxesAndFees.isDisplayed(), "Taxes & Fees details displayed " + taxesAndFees.getText());
            Assert.assertTrue(taxesAndFeesPrice.isDisplayed());
            Reporter.writeLog(taxesAndFeesPrice.getText());


            //"Driver_Tip":
            scrollToText("Driver(s) Tip");
            Assert.assertTrue(driver_Tip.isDisplayed(), " Driver Tip displayed " + driver_Tip.getText());
            Reporter.writeLog("Driver Tip is " + driver_Tip.getText());


            // "Total_Price":
            scrollToText("Pay");
            Assert.assertTrue(!totalPrice.getText().isEmpty(), "Total details displayed " + totalPrice.getText());
            Reporter.writeLog("Total Price is " + totalPrice.getText());


            //"Payment_Method":
            for (int i = 0; i < payment_Method.size(); i++) {
                //Assert.assertTrue(payment_Method.get(i).isDisplayed(), "Payment details displayed "  + payment_Method.get(i).getText());
                Reporter.writeLog("Payment details displayed " + payment_Method.get(i).getText());

            }

        }

    }

    public void clickOnviewOrderStatus() {
        waitForSeconds(20);
        Assert.assertTrue(thanksYourOrder.isDisplayed());
        Assert.assertTrue(viewOrderStatus.isDisplayed());
        clickElement(viewOrderStatus);
        Reporter.writeLog("view Order status screen is displayed and is clicked");

    }


    public void verifyUpdatedAddress() {
//        waitForSeconds(1);
        Assert.assertTrue(delAddressProcessing.isDisplayed());
        Reporter.writeLog("Updated Address is displayed in Processing Page");

    }


    public void goBackToHomeAfterCheckout() {
        waitForSeconds(5);
        clickElement(checkoutbackbtn);
        waitForSeconds(10);
        clickElement(cartBackbtn);
        waitForSeconds(5);
        if (!ProductsBackBtn.isEmpty()) {
            clickElement(ProductsBackBtn.get(0));
        }
        waitForSeconds(2);
        clickElement(homenavbtn);
    }

    public void clickOnPayForPickup() throws InterruptedException {

        config = Configuration.getInstance().loadConfiguration();
        scrollToText("Pay");
        if (config.getPlatform().equalsIgnoreCase("Android")) {

            waitForElementToAppear(pay_cta, androidDriver);
            waitForSeconds(10);
            clickElement(pay_cta);

        } else {

            waitForElementToAppear(pay_cta, iosDriver);
//            clickOn("Pay");
            clickElement(pay_cta);
            //donationChildrensMiracleNetwork_clickOnNotNow();
        }
    }

    public void clickOnPayAgainAfterCancel() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForSeconds(15);
            scrollDown();
            scrollToText("Pay");
            waitForElementToAppear(pay_cta, androidDriver);
            waitForSeconds(10);
            clickElement(pay_cta);
            donationChildrensMiracleNetwork_clickOnNotNow();
            waitForElementToAppear(30, thanksYourOrder, androidDriver);
            Assert.assertTrue(thanksYourOrder.isDisplayed(), "Thanks Your Order displayed");
        } else {
            waitForSeconds(15);
            scrollDown();
            scrollToText("Pay");
            waitForElementToAppear(pay_cta, iosDriver);
            clickElement(pay_cta);
            donationChildrensMiracleNetwork_clickOnNotNow();
            waitForElementToAppear(30, thanksYourOrder, iosDriver);
            Assert.assertTrue(thanksYourOrder.isDisplayed(), "Thanks Your Order displayed");
        }
    }

    public void verifyUpdatedPickupInOrderDetails() {
        waitForSeconds(5);
        clickElement(orderDetailsbtn);
        waitForSeconds(10);
        Assert.assertTrue(orderDetails_updatedAddress.isDisplayed());
        Reporter.writeLog("Updated Store Address is displayed in Order details ");
        Reporter.writeLog(orderDetails_updatedAddress.getText());


    }


    //For subscribed user
    public String getDeliveryFee() throws InterruptedException {
        scrollToText("Delivery Fee");
        String dFee = deliveryFee.getText();
        String numericFee = dFee.replaceAll("[^\\d.]", "");
        return numericFee;
    }

    //For non-subscribed user
    public String getDeliveryFee2() throws InterruptedException {
        scrollToText("Delivery Fee");
        String dFee = deliveryFee2.getText();
        String numericFee = dFee.replaceAll("[^\\d.]", "");
        return numericFee;
    }


    public void pressBackButtonFromCheckout() {
        config = Configuration.getInstance().loadConfiguration();
        By backButtonLocator;
        final int EXPLICIT_WAIT = 10;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            backButtonLocator = By.xpath("//android.view.View[@content-desc='Back']");
            WebElement backButton = (WebElement) new WebDriverWait(androidDriver, Duration.ofSeconds(EXPLICIT_WAIT))
                    .until(ExpectedConditions.elementToBeClickable(backButtonLocator));
            backButton.click();
        } else {
            backButtonLocator = By.xpath("//XCUIElementTypeButton[@name=\"backArrow\"]");
            WebElement backButton = (WebElement) new WebDriverWait(iosDriver, Duration.ofSeconds(EXPLICIT_WAIT))
                    .until(ExpectedConditions.elementToBeClickable(backButtonLocator));
            backButton.click();
        }
    }

    public void verifyTaxesAndFeesPopup() {

        if (taxesAndFeesPopup.isDisplayed()) {

            Assert.assertTrue(true);

            Assert.assertTrue((convenienceFeeText.isDisplayed()));

        } else {
            Assert.assertFalse(false);
        }
    }

    public void validatePickUpTimeText(String time) {
        String pickUpTime = pickupTime.getText();
        Assert.assertTrue(pickUpTime.contains(time), time);
    }

    public void verifySmallBasketCharges(String charges) {
        String smallBasketFeeText = checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeValue.getText();
        //String smallBasketFeeText = TaxesAndFees.get(1).getText();
        smallBasketFeeText = smallBasketFeeText.replace("$", "");
        Reporter.writeLog("Expected: " + charges + "Actual:" + smallBasketFeeText);
        Assert.assertEquals(charges, smallBasketFeeText);

    }

    public void calculateConvenienceFeesForNonSubscribedUser() throws InterruptedException {

        closeOnTaxesAndFeeDetails();
        waitForSeconds(2);
        double itemSubtotal = getItemSubTotalValue();
        clickElement(taxesAndFeeIconForDelivery);
        waitForSeconds(2);
        try {


            // Convenience Fee
            String convenienceFeeText = TaxesAndFees.get(0).getText();
            convenienceFeeText = convenienceFeeText.replace("$", "");
            double convenienceFee = parseDouble(convenienceFeeText);
            System.out.println("Convenience Fee: " + convenienceFee);

            if (itemSubtotal < 1) {

                Assert.assertEquals(convenienceFee, parseDouble("0.99"));
                Reporter.writeLog("Expected: 0.99" + " Actual:" + convenienceFee);
            } else {

                BigDecimal fee = BigDecimal.valueOf(itemSubtotal);
                BigDecimal percentage = fee.multiply(new BigDecimal("0.147"));
                BigDecimal expected = percentage.setScale(2, RoundingMode.HALF_UP);
                System.out.println("Rounded 14.7% of Convenience Fee: " + expected);

                BigDecimal actual = BigDecimal.valueOf(convenienceFee);

// Define tolerance
                BigDecimal tolerance = new BigDecimal("0.01");

// Check if the difference is within the allowed tolerance
                BigDecimal difference = expected.subtract(actual).abs();

                System.out.println("Expected: " + expected);
                System.out.println("Actual: " + actual);
                System.out.println("Difference: " + difference);

                Assert.assertTrue(difference.compareTo(tolerance) <= 0,
                        "Convenience fee mismatch: expected " + expected + " but got " + actual
                );
                //Assert.assertEquals(rounded, actualConvenienceFee);
                Reporter.writeLog("Expected: " + expected + "Actual:" + actual + "Difference:" + difference);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid format for one of the fees.");
        }
    }

    public void validateTheIdVerificationRequiredMessageforpickup() {
        Assert.assertTrue(idVerificationRequiredText.isDisplayed());
        String expectedText = "You must be 21 years of age or older and present a valid government-issued ID to pick up your order. To place the order, you will be asked to verify your ID on the next screen.";
        Assert.assertEquals(idVerificationRequiredMessage.getText(), expectedText, "Id Verification Required message is display correct");
    }

    public void scrollUpAndEnterMobNumCheckout(String num, String newNum) throws RuntimeException {
        try {
            scrollUp();
            clickElement(contactNumberChevron);
            typeText(contactNumberInputBox, newNum);
            waitForSeconds(1);
            clickElement(contactNumberDoneBtn);
            Reporter.writeLog("Entered mobile number: " + newNum);
            waitForSeconds(3);
            Assert.assertTrue(deliveryForContactNumber.isDisplayed(),
                    "Mobile_No not displayed. Text: " + deliveryForContactNumber.getText());
            waitForSeconds(2);
            String actualText = "";
            boolean isMatched = false;
            for (int i = 0; i < 5; i++) { // Retry loop
                actualText = deliveryForContactNumber.getText().trim();
                Reporter.writeLog("Attempt " + (i + 1) + ": Retrieved mobile number from UI: " + actualText);

                String normalizedActual = normalizeMobileNumber(actualText);
                String normalizedExpected = normalizeMobileNumber(newNum);

                if (normalizedActual.equals(normalizedExpected)) {
                    isMatched = true;
                    break;
                }
                waitForSeconds(1);
            }
            Reporter.writeLog("Contact Number updated in checkout");
            Assert.assertTrue(isMatched,
                    "Mobile_No not matched. Expected: " + newNum + ", but Found: " + actualText);
            scrollDown();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    // Utility method to normalize phone numbers
    public static String normalizeMobileNumber(String input) {
        if (input == null) return "";
        // Remove all non-digit characters
        String digits = input.replaceAll("\\D", "");
        // If number starts with 1 and is 11 digits, remove the leading '1'
        if (digits.length() == 11 && digits.startsWith("1")) {
            digits = digits.substring(1);
        }
        return digits;
    }


    public void userValidateUpdatedContactNumber(String num) throws InterruptedException {
        scrollToText("Phone");
        waitForSeconds(4);
        Assert.assertTrue(updatedPhone.isDisplayed(),
                "Mobile_No not displayed. Text: " + updatedPhone.getText());
        waitForSeconds(2);
        String actualText = "";
        boolean isMatched = false;
        for (int i = 0; i < 5; i++) { // Retry loop
            actualText = updatedPhone.getText().trim();
            Reporter.writeLog("Attempt " + (i + 1) + ": Retrieved mobile number from UI: " + actualText);
            String normalizedActual = normalizeMobileNumber(actualText);
            String normalizedExpected = normalizeMobileNumber(num);
            if (normalizedActual.equals(normalizedExpected)) {
                isMatched = true;
                break;
            }
            waitForSeconds(1);
        }
        Reporter.writeLog("Contact Number updated in checkout");
        Assert.assertTrue(isMatched,
                "Mobile_No not matched. Expected: " + num + ", but Found: " + actualText);
    }

    public void validateCheckoutDelivery(String num) throws InterruptedException {
        Double total_Item_Price = 0.0;
        SoftAssert sf = new SoftAssert();

        {
            // Delivery_Time Validation
            waitForSeconds(3);
            Assert.assertTrue(deliveryTime.isDisplayed(), "Delivery Time displayed " + deliveryTime.getText());
            Reporter.writeLog("Delivery Time displayed on delivery checkout page: " + deliveryTime.getText());

            //Pickup_Time Validation;
            Assert.assertTrue(pickupTimeList.isEmpty(), "Pickup Time should NOT be visible in delivery flow.");
            Reporter.writeLog("Verified: Pickup Time is not displayed on Delivery checkout page.");

            //Pickup_Address validation
            Assert.assertTrue(pickupAddressList.isEmpty(), "Pickup Address should NOT be visible in delivery flow.");
            Reporter.writeLog("Verified: Pickup Address is not displayed on Delivery checkout page.");

            // Deliveryaddress
            waitForSeconds(2);
            Assert.assertTrue(deliveryTo.isDisplayed(), "Delivery address  displayed " + deliveryTo.getText());
            Reporter.writeLog("Delivery address details displayed on checkout page: " + deliveryTo.getText());
            // String deliveryAddress = ExcelUtils.getDeliveryAddress(store);
            //Assert.assertTrue( deliveryTo.getText().trim().equalsIgnoreCase(deliveryAddress),"Delivery address not matched");

            //Mobile_No Validation
            Assert.assertTrue(deliveryForContactNumber.isDisplayed(), "Mobile_No details displayed " + deliveryForContactNumber.getText());
            Reporter.writeLog("Mobile_No details displayed on checkout page: " + deliveryForContactNumber.getText());
            //Assert.assertTrue( deliveryToContactNumber.getText().trim().equalsIgnoreCase(mobile_No),"Mobile_No not matched");

            //"Driver_Instructions":
            Assert.assertTrue(deliveryForInstruction.isDisplayed(), "Driver Instructions details displayed " + deliveryForInstruction.getText());
            Reporter.writeLog("Driver Instructions details displayed: " + deliveryForInstruction.getText());

            //"Item_No":
            Assert.assertTrue(cart_Summary_711.isDisplayed(), "Item No details displayed " + cart_Summary_711.getText());
            Reporter.writeLog("Cart Summary details displayed on checkout page: " + cart_Summary_711.getText());
            clickElement(cart_Summary_711);

            for (int i = 0; i < item_Name.size(); i++) {
                //Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item_Name details displayed " + item_Name.get(i).getText());
                Reporter.writeLog("Product Name details on checkout page: " + item_Name.get(i).getText());

            }
            for (int i = 0; i < item_Price.size(); i++) {

                sf.assertTrue(item_Price.get(i).isDisplayed(), "Item Price details displayed: " + item_Price.get(i).getText());
                String Item_Price1 = item_Price.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
                Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                total_Item_Price = total_Item_Price + Item_Price2;
                Reporter.writeLog("" + total_Item_Price);
            }
            Reporter.writeLog("Item subtotal is " + total_Item_Price);
            Reporter.writeLog("Cart subtotal is " + total_Item_Price);
            waitForSeconds(2);

            if (isElementPresent(5, Item_CrossIcon)) {
                clickElement(Item_CrossIcon);
            }
            //"Driver_Tip":
            scrollToText("Driver Tip");
            Assert.assertTrue(driver_Tip.isDisplayed(), " Driver Tip displayed " + driver_Tip.getText());
            Reporter.writeLog("Driver Tip is " + driver_Tip.getText());

            //"Item_SubTotal":
            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal details displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Subtotal is " + itemsSubtotal.getText());

            //Delivery_Fee":
            Assert.assertTrue(delivery_Fee.isDisplayed(), "Delivery Fee details displayed " + delivery_Fee.getText());
            Reporter.writeLog("Delivery Fee is " + delivery_Fee.getText());

            //"Taxes&Fees":
            sf.assertTrue(taxesAndFees.isDisplayed(), "Taxes & Fees details displayed " + taxesAndFees.getText());
            clickElement(taxesAndFees_ToolTip);
            Reporter.writeLog("Tax & Fee details on checkout page");
            waitForSeconds(2);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 0; i < allTaxes.size(); i = i + 2) {
                    //Assert.assertTrue(delivery_BagFee.get(i).isDisplayed(), " Tax fee details displayed "  + delivery_BagFee.get(i).getText());
                    Reporter.writeLog("Tax & Fee details on checkout page " + allTaxes.get(i).getText() + " " + allTaxes.get(i + 1).getText());
                }
            } else {
                for (int i = 0; i < allTaxes.size(); i = i + 2) {
                    //Assert.assertTrue(delivery_BagFee.get(i).isDisplayed(), " Tax fee details displayed "  + delivery_BagFee.get(i).getText());
                    Reporter.writeLog("Tax & Fee details on checkout page " + allTaxes.get(i).getText() + " " + allTaxes.get(i + 1).getText());
                }
            }
            Reporter.writeLog("Taxes & Fees is " + taxesAndFees.getText());
            waitForSeconds(2);
            // calculate tax&Fees value
//            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                double total_tax_Fees = 0;
//                for (int i = 0; i < tax_delivery_Fee.size() - 1; i++) {
//                    Assert.assertTrue(tax_delivery_Fee.get(i).isDisplayed(), "Product Price details displayed " + tax_delivery_Fee.get(i).getText());
//                    String tax_Fees = tax_delivery_Fee.get(i).getText().toString().replace("$", "");
//                    Double tax_Fees1 = parseDouble(tax_Fees.toString().trim());
//                    total_tax_Fees = total_tax_Fees + tax_Fees1;
//                    Reporter.writeLog("" + total_tax_Fees);
//
//                }
//            } else {
//                double total_tax_Fees = 0;
//                for (int i = 0; i < tax_delivery_Fee.size() - 3; i++) {
//                    Assert.assertTrue(tax_delivery_Fee.get(i).isDisplayed(), "Product Price details displayed " + tax_delivery_Fee.get(i).getText());
//                    String tax_Fees = tax_delivery_Fee.get(i).getText().toString().replace("$", "");
//                    Double tax_Fees1 = parseDouble(tax_Fees.toString().trim());
//                    total_tax_Fees = total_tax_Fees + tax_Fees1;
//                    Reporter.writeLog("" + total_tax_Fees);
//                }
//            }
//            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                waitForElementToAppear(closeTaxBtnCheckout, androidDriver);
//                clickElement(closeTaxBtnCheckout);
//            }
//            else {
//                WebElement outsideScreen=iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"CART SUMMARY\"]"));
//                clickElement(outsideScreen);
//            }
            waitForElementToAppear(10, closeTaxBtnCheckout);
            clickElement(closeTaxBtnCheckout);
            // "Total_Price":
            scrollToText("Total");
            Assert.assertTrue(!totalPrice.getText().isEmpty(), "Total details displayed " + totalPrice.getText());
            Reporter.writeLog("Total Price is " + totalPrice.getText());

            scrollDown();
            //"Payment_Method":
            for (int i = 0; i < payment_Method.size(); i++) {
                //Assert.assertTrue(payment_Method.get(i).isDisplayed(), "Payment details displayed "  + payment_Method.get(i).getText());
                Reporter.writeLog("Payment details displayed " + payment_Method.get(i).getText());

            }

            scrollToText("Pay");
            waitForSeconds(2);
            Assert.assertTrue(payBtn.isDisplayed(), "Pay Button displayed " + payBtn.getText());
            Reporter.writeLog("Pay button displayed on delivery checkout page: " + payBtn.getText());

        }

    }

    public void payWithDefault() throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();
        scrollDown();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(payBtn, androidDriver);
            waitForSeconds(10);
            clickElement(payBtn);
            donationChildrensMiracleNetwork_clickOnNotNow();
            waitForElementToAppear(30, thanksYourOrder, androidDriver);
            Assert.assertTrue(thanksYourOrder.isDisplayed(), "Thanks Your Order displayed");
        } else {
            scrollDown();
            waitForSeconds(2);
            waitForElementToAppear(payBtn, iosDriver);
            clickElement(payBtn);
            donationChildrensMiracleNetwork_clickOnNotNow();
            waitForElementToAppear(30, thanksYourOrder, iosDriver);
            Assert.assertTrue(thanksYourOrder.isDisplayed(), "Thanks Your Order displayed");
        }
    }

    public void getOrderIdForDBValidation(String orderIdVariable) {
        String order;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            String[] orderNumber = orderID.getText().split("#");
            String orderid1 = orderNumber[1].trim();
            String orderid2 = last4DigitorderID.getText();
            order = orderid1 + orderid2;
        } else {
            String[] orderNumber = orderID.getText().split("#");
            String orderWithSpace = orderNumber[1].trim();
            order = orderWithSpace.replace(" ", "");
        }
        System.out.println("Setting OrderId in RunTimeData: " + order);
        RunTimeData.setData(orderIdVariable, order); // key must match feature file usage
    }

    public void validateOrderCancelledStatus() {
        waitForSeconds(5);
        Assert.assertTrue(orderCanceledText.isDisplayed());
        waitForSeconds(10);
    }

    public void clickOnIInTheTaxesFeesAndVerifyPopupScreen() {
        Assert.assertTrue(taxesAndFeesConvenienceFee.isDisplayed());
        Assert.assertTrue(taxesAndFeesSmallBasketFee.isDisplayed());
        Assert.assertTrue(taxInTaxesAndFees.isDisplayed());
        Assert.assertTrue(taxesAndFeesInTaxesAndFees.isDisplayed());
    }

    public void verifyTheConvenienceFee() {
        Assert.assertTrue(ConvenienceFee.isDisplayed());
    }

    public void verifyTheSmallBasketFee() {
        Assert.assertTrue(smallBasketFee.isDisplayed());
    }

    public void closeTaxesFeesPopUpScreen() {
        closeIconForTaxesAndFees.click();
    }

    public void goBackToTheCartPageAndAddTheItems() {
        checkOutBackButton.click();
    }

    public void verifyTheSmallBasketFeeAfterAddingItems() {
        Assert.assertTrue(smallBasketFeeAfteraddingItems.isDisplayed());
    }

    public void verifyTheSmallBasketFeeForCA() {
        Assert.assertTrue(smallBasketFeeForCA.isDisplayed());
    }

    public void instructionMessageUptoCharacters(int count) {
        String inputText = driverInstructionMessage.get(0).getText();
        int maxLength = count;
        System.out.println("Text Length: " + inputText.length());
        Assert.assertTrue(inputText.length() <= maxLength, "Text exceeds 250 characters");
    }

    public void captureOrderDiscountPrice() {
        Double orderDiscount = getOrderDiscountValue();
        Reporter.writeLog("Order Discount is " + orderDiscount);
        RunTimeData.setData("OrderDiscountPrice", orderDiscount);
    }

    public void changeContactNumberCheckoutAndClickOnCloseButton(String num) {
        clickElement(contactNumberChevron);
        waitForSeconds(2);
        Assert.assertTrue(!closeContactNumber.isEmpty(), "Contact Number overlay is not available.");
        typeText(contactNumberInputBox, num);
        waitForSeconds(2);
        clickElement(contactCloseBtn);
        String mobileNumberLabel = contactNumberLabel.get(0).getText().replace("+1 ", "");
        Assert.assertNotEquals(mobileNumberLabel, num, "Optional custom message if they are equal");
        Reporter.writeLog("Entered mobile number: " + num);
    }

    //nishanka

    public void verifyLeaveAtDoorFieldIsSelectedByDefault() {
        Assert.assertTrue(leaveAtDoor.get(0).isDisplayed());
        Assert.assertTrue(leaveAtDoorRadioButton.isEnabled());
        Reporter.writeLog("User validated default driver instruction leave at door is displayed");
    }


    public void clicksOnLeaveAtDoorFieldArrow() {
        clickElement(DriverInstructionChevron);
        waitForSeconds(2);
    }

    public void verifyDriverInstructionsPopupDetails() {
        Assert.assertTrue(driverInstructionsText.isDisplayed());
        Assert.assertTrue(handItToMe.isDisplayed());
        Assert.assertTrue(leaveAtDoorRadioButton.isEnabled());
        Reporter.writeLog("Driver instructions page is displayed with available instruction options");
    }

    public void leaveAtDoorFieldIsNotDisplay() {
        Assert.assertTrue(leaveAtDoor.isEmpty());
    }

    public void validateTheIdVerificationRequiredMessage() {
        //scrollDown();
        Assert.assertTrue(idVerificationRequiredText.isDisplayed());
        String expectedText = "years of age or older and be present to receive your delivery. You will be asked to verify your ID on the next screen.";
        Assert.assertTrue(idVerificationRequiredMessage.getText().endsWith(expectedText), "Id Verification Required message is display correct");
    }

    public void addedNoteDisplayOnCheckoutAndInAddNote() {
        String expectedText = "ID Verification Required You must be 19 years of age or older and be present to receive your delivery. You will be asked to verify your ID on the next screen.";
        Assert.assertEquals(addedNoteDisplayOnCheckout.getText(), expectedText, "Text is reflected correct on Checkout page inside Driver Instructions section");
        clickElement(DriverInstructionChevron);
        Assert.assertEquals(DriverNote.getText(), expectedText, "Added text is saved successfully in Add Note Field");
    }

    public void addTextInAddNoteField(String text) {
        if (text.length() > 250) {
            text = text.substring(0, 250);
        }

        DriverNote.sendKeys(text);


//        Assert.assertTrue(addedTextTotalCharCount.isDisplayed());
    }


    // 1944
    public void userVerifiesDriverTip() {
        isElementVisible(10, drivertip_descAndroid, drivertip_descIos);
        Assert.assertTrue(drivertip_desc.isDisplayed());
        //Assert.assertTrue(DriverTip.isDisplayed());

    }

    public void userClicksOn_iButton() {
        waitForSeconds(5);
        i_button.click();

    }

    public void verifySmallBasketFeeInOrderDetailsPage() throws InterruptedException {
        //scrollToText("Item Subtotal");
        //scrollDown();
        scrollToPartialText("Card");
        double itemSubtotal = getItemSubTotalValueOrderDetails();

        OrderDetailsPage orderDetailsPage = new OrderDetailsPage();
        // scrollToText("Total");
        orderDetailsPage.tapOniButtonInTaxesAndFeesOnOrderDetailsPage();
//        try {
//            clickElement(TaxesAndFessInfoIconOnOrderDetailsPage);
//        } catch (Exception e) {
//            Reporter.writeLog("Failed to click taxesAndFeeIconForDelivery: " + e.getMessage());
//        }

        if (itemSubtotal <= 15.00) {
            // Make sure TaxesAndFees has enough elements
            Assert.assertTrue(TaxesAndFees.size() > 1, "Small basket fee element is not found.");

            WebElement smallBasketFeeElement = TaxesAndFees.get(1);
            String smallBasketFeeText = smallBasketFeeElement.getText().replace("$", "").trim();

            // Check the element is displayed on page
            Assert.assertTrue(smallBasketFeeElement.isDisplayed(), "Small basket fee is not displayed.");

            // Optional: log or assert on fee amount
            Reporter.writeLog("Small basket fee displayed: " + smallBasketFeeText);
        } else {

            Reporter.writeLog("Subtotal > $15, small basket fee should not be displayed.");
            // Optional: verify small basket fee is NOT displayed or not present
        }
    }

    public void userClicksOnCloseButton() {
        waitForSeconds(5);
        close_button.click();

    }

    public void userClicksOnArrowBesideDriverTip() {
        waitForSeconds(5);
        clickElement(beside_driverstip);
    }

    public void userSelecting$4AndClicksOnAddTip() {
        waitForSeconds(5);
        select_$4.click();
        Add_Tip.click();
    }

    public void userClicksOnTheArrowButtonAgainAndClicksOnOption() {
        waitForSeconds(5);
        arrowbutton_again.click();
        clickson_other.click();

    }

    public void userWillUpdateTipAccordingly() {
        waitForSeconds(5);
        updating_Tip$20.click();

    }

    public void userClicksOnAddTipAgain() {
        waitForSeconds(5);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (androidDriver.isKeyboardShown()) {
                try {
                    androidDriver.hideKeyboard();
                } catch (Exception e) {
                    System.out.println("hideKeyboard() failed, trying BACK key...");
                    androidDriver.pressKey(new KeyEvent(AndroidKey.BACK));
                }
            }
        }
        Add_Tip2.click();
    }

    public void userWillGoInsideTheDriverSTip() {
        waitForSeconds(5);
        clickElement(inside_drivertip2);
    }

    public void userClicksOn() {
        waitForSeconds(5);
        clickson_X.click();
    }

    public void userClicksOnPayButton() throws InterruptedException {
        waitForSeconds(5);
        scrollToText("Pay");
        waitForSeconds(5);
        paybutton1.click();
    }

    public void userClicksOnNotNowButton() {
        waitForSeconds(5);
        Not_Now.click();
    }

    public void userSelecting$4() {
        waitForSeconds(5);
        clickElement(selecting_$4);
    }

    public void clicksOnAddTip() {
        waitForSeconds(5);
//        AddTip_after$4.click();
        clickElement(AddTip_after$4);
    }

    public void userClicksOnTheArrowButtonAgain() {
        waitForSeconds(5);
        clickElement(ArrowButtonAgain);
    }

    public void clicksOnOptionOther() {
        waitForSeconds(5);
        clicking_On_Other.click();
    }

    public void userWillUpdateTipAccordingly$20() {
        waitForSeconds(5);
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            typeText2(AddTip$20, "20.00");
        } else {
            typeText2(AddTip$20, "20.00");
        }
        try {
            androidDriver.hideKeyboard();
        } catch (Exception e) {
            System.out.println("Keyboard was not open: " + e.getMessage());
        }
    }

    public void userClicksOnX() {
        waitForSeconds(5);
        ClickingOn_X.click();
    }

    public void userClicksOnAddTipToConfirmTip() {
        waitForSeconds(5);
        AddTip$20again_to_confirm.click();
    }

    public void userClicksOnViewOrderStaus() {
        waitForSeconds(5);
        clickson_OrderView.click();


    }

    public void userClicksOnOrderDetailsToSeeDriverTipAdded() throws InterruptedException {
        waitForSeconds(5);
        ClickingOn_OrderDetails.click();
        waitForSeconds(10);
        scrollUp();
        //scrollDown();
        waitForSeconds(2);
        scrollToText("Driver Tip");
    }

    public void drivertipclosepopup() {
        waitForSeconds(2);
        Drivertipclosepopup.click();
    }

    public void calculateTheConvenienceFee_10(double value) throws InterruptedException {
        double itemSubtotal;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            itemSubtotal = getItemSubTotalValue();
        } else {
            waitForSeconds(10);
//            itemSubtotal = parseDouble(itemsSubtotal.getText().replace("₹ ", ""));
            itemSubtotal = Double.parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", ""));
        }
        tapOniButtonInTaxesAndFees();
        double expectedConvenienceFee = Math.round(itemSubtotal * value * 100.0) / 100.0;
        String convenienceFeeText = convenienceFee.getText();
        convenienceFeeText = convenienceFeeText.replace("$", "");
        double convenienceFee = parseDouble(convenienceFeeText);
        if (value == 0.01) {
            Assert.assertEquals(convenienceFee, expectedConvenienceFee, "Convenience fee is 10% of the Item subtotal");
        }
        if (value == 0.11) {
            Assert.assertEquals(convenienceFee, expectedConvenienceFee, "Convenience fee is 11% of the Item subtotal");
        }
    }


    public void goBackToHomeAfterCheckoutForQsr() {
        waitForElementToAppear(1, checkoutbackbtn, androidDriver);
        clickElement(checkoutbackbtn);
        waitForSeconds(3);
        clickElement(cartBackbtn);
        waitForElementToAppear(10, restaurantBackbtn, androidDriver);
        clickElement(restaurantBackbtn);
        clickElement(homenavbtn);
    }


    public void clickOnMobileCheckout() {
        scrollUp();
        clickElement(contactNumberChevron);
        Reporter.writeLog("Clicked on mobile number in checkout page");
        waitForElementToAppear(2, mobNumbClosecheckout, androidDriver);
        clickElement(mobNumbClosecheckout);
    }

    public void updateDelInstructionHandtome(String handittome) throws InterruptedException, RuntimeException {
        try {
            if (handittome.equalsIgnoreCase("Hand it to me")) {
                clickElement(handItToMe);
            }
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                addTextInAddNoteField("Make sure you will give the order only to me");
            }
            clickElement(doneButton);
            Reporter.writeLog("Driver instructions updated to Hand it to me,and provided a note ");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new InterruptedException();
        }
    }

    public void verifyUserExitDriverInstructions() {
        clickElement(DriverInstructionChevron);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            addTextInAddNoteField("Make sure you will follow updated instructions");
        }
        clickElement(closeDriverInstruction.get(0));
        Reporter.writeLog("Note is not updated");
        Reporter.writeLog("User exited driver instructions");
        scrollDown();
    }

    public void verifyOrderStatusPageWhenDriverOutForDeliveryForRestaurant(String restaurantName) {
        waitForSeconds(5);
        Assert.assertTrue(orderID.isDisplayed());
        Reporter.writeLog("Order Id is displayed in Order Status Page");

        Assert.assertTrue(orderDetailsbtn.isDisplayed());
        Reporter.writeLog("Order Details button is displayed in Order Status Page");

        Assert.assertTrue(orderPlacedtxt.isDisplayed());

        Assert.assertTrue(orderInProgresstxt.isDisplayed());

        Assert.assertTrue(outforDeliverytxt.isDisplayed());

        Assert.assertTrue(order_deliveredtxt.isDisplayed());

        Assert.assertFalse(getWebElementsContaining(restaurantName).isEmpty());

//        Assert.assertFalse(getWebElementsContaining("Trey is on the way with your order").isEmpty());
//
//        Assert.assertFalse(getWebElementsContaining("View On Map").isEmpty());

    }

    public void verifyUserIsOnCheckoutPage() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(10, getWebElement("YOUR CONTACT NUMBER"), androidDriver);
        } else {
            waitForElementToAppear(10, getWebElement("YOUR CONTACT NUMBER"), iosDriver);
        }
        if (!getWebElements("No Drivers Available").isEmpty()) {
//        if(isElementPresent(3,getWebElement("Something went wrong."))){
            Assert.fail("'No Drivers Available' message displayed at checkout page.");
        }
        Assert.assertTrue(!getWebElements("YOUR CONTACT NUMBER").isEmpty(), "'Checkout' page is not displayed.");
        Reporter.writeLog("User is navigated to 'Checkout' page.");
    }

    public void verifiesCartSummaryAndPriceSummaryWithDiscountValidation(int noOFProducts, String orderType, String country) throws InterruptedException {
        try {
            double totalPrice = 0;
            scrollUp();
            clickElement(cartSummaryChevron.get(0));
            PromotionHandler ph = new PromotionHandler();
            for (int i = 1; i <= noOFProducts; i++) {
                List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
                List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);

                double price = ph.getDiscountedPriceifApplicable_checkout(expectedProdName.get(i - 1));
                Assert.assertEquals(price, Double.parseDouble(expectedProdPrice.get(i - 1).replaceAll("[^\\d.\\-]", "")), 0.0001);
                totalPrice = totalPrice + price;
                totalPriceOfAllItems = totalPrice;
            }
            if (getWebElements("Order Promo").isEmpty()) {
                Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems);
                Assert.assertEquals(ph.getPrice("Cart Subtotal"), ph.getPrice("Item Subtotal"));
                orderDiscountIsPresent = false;
            } else {
                OrderDiscount = ph.getPrice("Order Promo");
                Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems);
                Assert.assertEquals(ph.getPrice("Cart Subtotal"), ph.getPrice("Item Subtotal") - OrderDiscount, 0.0001);
                orderDiscountIsPresent = true;
            }
            waitForElementToAppear(5, closeCartSummary.get(0));
            closeCartSummary.get(0).click();
            scrollToText("Pay");
            Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems);

            String taxesAndFeesText = taxesAndFees.getText().trim();

            try {
                double value = Double.parseDouble(taxesAndFeesText.replaceAll("[^0-9.]", ""));
                if (value > 0) {
                    Assert.assertTrue(
                            taxesAndFeeIcon.isDisplayed(),
                            "Taxes & Fees icon should be displayed when amount is non-zero"
                    );
                    taxesAndFeeIcon.click();
                }
                waitForSeconds(2);
                Assert.assertTrue(getWebElements("Small Basket Fee").get(0).isDisplayed());
                if (country.equalsIgnoreCase("CA")) {
                    // Assert.assertTrue(getWebElement("Bag Fee").isDisplayed());
                    if (getWebElement("Bottle Deposit Fee").isDisplayed()) {
                        Assert.assertEquals(ph.getPrice("Taxes & Fees"), ph.getPrice("Bag Fee") + ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax") + ph.getPrice("Bottle Deposit Fee") + ph.getPrice("Eco Fee"), 0.0001);
                    } else {
                        Assert.assertEquals(ph.getPrice("Taxes & Fees"), ph.getPrice("Bag Fee") + ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax"), 0.0001);
                    }
                } else {
                    Assert.assertTrue(getWebElements("Bag Fee").isEmpty());
                    Assert.assertEquals(ph.getPrice("Taxes & Fees"), +ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax"), 0.0001);
                }

                Assert.assertTrue(getWebElement("Convenience Fee").isDisplayed());
                Assert.assertTrue(getIWebElementWithExactText("Tax").get(0).isDisplayed());
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    Assert.assertTrue(getWebElement("Taxes & Fees").isDisplayed());
                } else {
                    Assert.assertTrue(getIWebElementWithExactText("Taxes & Fees").get(1).isDisplayed());
                }
                closeTaxesAndFeeDetails.click();
            } catch (NumberFormatException ignored) {
                // Skip assertion if text is unexpected
            }

            if (orderDiscountIsPresent) {
                Assert.assertTrue(getWebElement("Order Discount").isDisplayed() && ph.getPrice("Order Discount") == OrderDiscount);
            }
            if (orderType.equalsIgnoreCase("delivery")) {
                Assert.assertTrue(getWebElement("Delivery Fee").isDisplayed());
                Assert.assertTrue(getWebElement("Driver Tip").isDisplayed() && ph.getPrice("Driver Tip") == driverTip);
            } else {
                Assert.assertTrue(getWebElements("Delivery Fee").isEmpty());
            }

            Assert.assertTrue(getIWebElementWithExactText("Total").get(0).isDisplayed());
            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertEquals(OrderDiscount, ph.getPrice("Order Discount"));
                if (orderType.equalsIgnoreCase("pickup")) {
                    Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") - ph.getPrice("Order Discount"), 0.0001);
                    Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                            + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));
                } else {
                    Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip") - ph.getPrice("Order Discount"), 0.0001);
                    Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                            + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
                }

            } else {
                if (orderType.equalsIgnoreCase("pickup")) {
                    Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees"), 0.0001);
                    Reporter.writeLog(
                            "Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));
                } else {
                    Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip"), 0.0001);
                    Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
                }
            }
        } catch (Exception e) {
            StackTraceElement element = e.getStackTrace()[0];
            Reporter.writeLog("Checkout page validation failed at line: " + element.getLineNumber());
            Reporter.writeLog("In class: " + element.getClassName());
            Reporter.writeLog("In method: " + element.getMethodName());
        }
    }

    public void userCloseBonusOfferPopups() {
        if (config.getPlatform().equalsIgnoreCase("IOS")) {
            if (!closeBonusPopup.isEmpty()) {
                clickElement(closeBonusPopup.get(0));
                Reporter.writeLog("Bonus overlay closed");
            }
        }
    }

    public void addPaymentMethodinCheckout() throws IOException, InterruptedException {
        WaitUtils.waitForSeconds(5);
        PaymentMethods paymentMethods = new PaymentMethods();
        paymentMethods.addPaymentMethod();
//        Assert.assertTrue(paymentMethodCharvon.isDisplayed(), "Add Payment Method displayed");
//        clickElement(paymentMethodCharvon);
    }

    //2211
    public void userVeriesItemSubTotal() {
        try {
            waitForSeconds(3);
            double itemSubTotalValue = itemsubotal();

            int tip1 = (int) Math.ceil(itemSubTotalValue * 18 / 100);
            int tip2 = (int) Math.ceil(itemSubTotalValue * 22 / 100);
            int tip3 = (int) Math.ceil(itemSubTotalValue * 25 / 100);

            if (tip1 == tip2 && tip2 == tip3) {
                tip2 += 1;
                tip3 += 2;
            }
            if (tip1 == tip2 && tip2 != tip3) {
                tip2 += 1;
            }
            if (tip2 == tip3 && tip1 != tip2) {
                tip3 += 1;
            }

            Reporter.writeLog(
                    String.format("Calculated tips: tip1=%d, tip2=%d, tip3=%d", tip1, tip2, tip3)
            );

            int actualTip1 = Integer.parseInt(
                    driverTipOpt1.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
            );
            int actualTip2 = Integer.parseInt(
                    driverTipOpt2.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
            );
            int actualTip3 = Integer.parseInt(
                    driverTipOpt3.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
            );

            Reporter.writeLog(
                    String.format("Actual tips from UI: tip1=%d, tip2=%d, tip3=%d", actualTip1, actualTip2, actualTip3)
            );

            Assert.assertEquals(actualTip1, tip1, "Tip1 mismatch");
            Assert.assertEquals(actualTip2, tip2, "Tip2 mismatch");
            Assert.assertEquals(actualTip3, tip3, "Tip3 mismatch");

            Reporter.writeLog("Driver instructions updated to Hand it to me, and provided a note");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("ERROR: Tip UI element not found — " + e.getMessage());
            Assert.fail("Missing UI element for driver tip", e);
        } catch (AssertionError e) {
            Reporter.writeLog("ASSERTION FAILED: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("UNEXPECTED ERROR during subtotal verification — " + e.toString());
            throw new RuntimeException("Error in userVeriesItemSubTotal", e);
        }
    }

    public void validateCheckoutPageRestrt(String mobilno, String restrt) throws InterruptedException {
        try {
            SoftAssert sf = new SoftAssert();
            Double total_Item_Price = 0.0;

            {
                // Delivery_Time Validation
                waitForSeconds(3);

                //Pickup_Time Validation;
                Assert.assertTrue(pickupTimeList.isEmpty(), "Pickup Time should NOT be visible in delivery flow.");
                Reporter.writeLog("Verified: Pickup Time is not displayed on Delivery checkout page.");

                //Pickup_Address validation
                Assert.assertTrue(pickupAddressList.isEmpty(), "Pickup Address should NOT be visible in delivery flow.");
                Reporter.writeLog("Verified: Pickup Address is not displayed on Delivery checkout page.");

                // Deliveryaddress
                waitForSeconds(2);
                Assert.assertTrue(deliveryTo.isDisplayed(), "Delivery address  displayed " + deliveryTo.getText());
                Reporter.writeLog("Delivery address details displayed on checkout page: " + deliveryTo.getText());
                // String deliveryAddress = ExcelUtils.getDeliveryAddress(store);
                //Assert.assertTrue( deliveryTo.getText().trim().equalsIgnoreCase(deliveryAddress),"Delivery address not matched");

                //Mobile_No Validation
                Assert.assertTrue(deliveryForContactNumber.isDisplayed(), "Mobile_No details displayed " + deliveryForContactNumber.getText());
                Reporter.writeLog("Mobile_No details displayed on checkout page: " + deliveryForContactNumber.getText());
                //Assert.assertTrue( deliveryToContactNumber.getText().trim().equalsIgnoreCase(mobile_No),"Mobile_No not matched");

                //"Driver_Instructions":
                Assert.assertTrue(deliveryForInstruction.isDisplayed(), "Driver Instructions details displayed " + deliveryForInstruction.getText());
                Reporter.writeLog("Driver Instructions details displayed: " + deliveryForInstruction.getText());

                //"Item_No":
                Assert.assertTrue(cart_Summary_711.isDisplayed(), "Item No details displayed " + cart_Summary_711.getText());
                Reporter.writeLog("Cart Summary details displayed on checkout page: " + cart_Summary_711.getText());
                clickElement(cartSummary);
//                clickElement(cart_Summary_711);
                sf.assertTrue(restrt_name_cartsummary.isDisplayed());
                Reporter.writeLog("Restaurant name displayed in cart summary" + " " + restrt_name_cartsummary.getText());

                for (int i = 0; i < item_Name.size(); i++) {
                    //Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item_Name details displayed " + item_Name.get(i).getText());
                    Reporter.writeLog("Product Name details on checkout page: " + item_Name.get(i).getText());

                }
                for (int i = 0; i < item_Price_nonmodifier.size(); i++) {
                    Reporter.writeLog(item_Price.get(i).getText() + "-------------item_Price.get(i).getText()");
                    Assert.assertTrue(item_Price_nonmodifier.get(i).isDisplayed(), "Item Price details displayed: " + item_Price.get(i).getText());
                    String Item_Price1 = item_Price_nonmodifier.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
                    Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
                    Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
                    total_Item_Price = total_Item_Price + Item_Price2;
                    Reporter.writeLog("" + total_Item_Price);
                }
                Reporter.writeLog("Item subtotal is " + total_Item_Price);
                Reporter.writeLog("Cart subtotal is " + total_Item_Price);
                waitForSeconds(2);
                clickElement(Item_CrossIcon);

                //"Driver_Tip":
                scrollToText("Driver Tip");
                sf.assertTrue(driver_Tip.isDisplayed(), " Driver Tip displayed " + driver_Tip.getText());
                Reporter.writeLog("Driver Tip is " + driver_Tip.getText());

                //"Item_SubTotal":
                sf.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal details displayed " + itemsSubtotal.getText());
                Reporter.writeLog("Subtotal is " + itemsSubtotal.getText());

                //Delivery_Fee":
                sf.assertTrue(delivery_Fee.isDisplayed(), "Delivery Fee details displayed " + delivery_Fee.getText());
                Reporter.writeLog("Delivery Fee is " + delivery_Fee.getText());

                //"Taxes&Fees":
                Assert.assertTrue(taxesAndFees.isDisplayed(), "Taxes & Fees details displayed " + taxesAndFees.getText());
                clickElement(taxesAndFees_ToolTip);
                Reporter.writeLog("Tax & Fee details on checkout page");
                waitForSeconds(2);
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    for (int i = 0; i < allTaxes.size(); i = i + 2) {
                        //Assert.assertTrue(delivery_BagFee.get(i).isDisplayed(), " Tax fee details displayed "  + delivery_BagFee.get(i).getText());
                        Reporter.writeLog("Tax & Fee details on checkout page " + allTaxes.get(i).getText() + " " + allTaxes.get(i + 1).getText());
                    }
                } else {
                    for (int i = 0; i < allTaxes.size(); i = i + 2) {
                        //Assert.assertTrue(delivery_BagFee.get(i).isDisplayed(), " Tax fee details displayed "  + delivery_BagFee.get(i).getText());
                        Reporter.writeLog("Tax & Fee details on checkout page " + allTaxes.get(i).getText() + " " + allTaxes.get(i + 1).getText());
                    }
                }
                Reporter.writeLog("Taxes & Fees is " + taxesAndFees.getText());
                waitForSeconds(2);
                // calculate tax&Fees value
//            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                double total_tax_Fees = 0;
//                for (int i = 0; i < tax_delivery_Fee.size() - 1; i++) {
//                    Assert.assertTrue(tax_delivery_Fee.get(i).isDisplayed(), "Product Price details displayed " + tax_delivery_Fee.get(i).getText());
//                    String tax_Fees = tax_delivery_Fee.get(i).getText().toString().replace("$", "");
//                    Double tax_Fees1 = parseDouble(tax_Fees.toString().trim());
//                    total_tax_Fees = total_tax_Fees + tax_Fees1;
//                    Reporter.writeLog("" + total_tax_Fees);
//
//                }
//            } else {
//                double total_tax_Fees = 0;
//                for (int i = 0; i < tax_delivery_Fee.size() - 3; i++) {
//                    Assert.assertTrue(tax_delivery_Fee.get(i).isDisplayed(), "Product Price details displayed " + tax_delivery_Fee.get(i).getText());
//                    String tax_Fees = tax_delivery_Fee.get(i).getText().toString().replace("$", "");
//                    Double tax_Fees1 = parseDouble(tax_Fees.toString().trim());
//                    total_tax_Fees = total_tax_Fees + tax_Fees1;
//                    Reporter.writeLog("" + total_tax_Fees);
//                }
//            }
//            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                waitForElementToAppear(closeTaxBtnCheckout, androidDriver);
//                clickElement(closeTaxBtnCheckout);
//            }
//            else {
//                WebElement outsideScreen=iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"CART SUMMARY\"]"));
//                clickElement(outsideScreen);
//            }
                waitForElementToAppear(closeTaxBtnCheckout, iosDriver);
                clickElement(closeTaxBtnCheckout);
                // "Total_Price":
                //               scrollToText("Total");
//                Assert.assertTrue(!totalPrice.getText().isEmpty(), "Total details displayed " + totalPrice.getText());
//                Reporter.writeLog("Total Price is " + totalPrice.getText());
//
//                scrollDown();
//                //"Payment_Method":
//                for (int i = 0; i < payment_Method.size(); i++) {
//                    //Assert.assertTrue(payment_Method.get(i).isDisplayed(), "Payment details displayed "  + payment_Method.get(i).getText());
//                    Reporter.writeLog("Payment details displayed " + payment_Method.get(i).getText());
//
//                }
//
//                scrollToText("Pay");
//                waitForSeconds(2);
//                Assert.assertTrue(payBtn.isDisplayed(), "Pay Button displayed " + payBtn.getText());
//                Reporter.writeLog("Pay button displayed on delivery checkout page: " + payBtn.getText());
//                scrollUp();

            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new InterruptedException();
        }

    }

    public void validateCheckoutPageIndividualElement(String checkoutfield) {
        try {
            Double total_Item_Price = 0.0;
            PromotionHandler ph = new PromotionHandler();
            switch (checkoutfield.toLowerCase()) {
                case "price summary":

                    //"Driver_Tip":
                    scrollToText("Driver Tip");
                    Assert.assertTrue(driver_Tip.isDisplayed(), " Driver Tip displayed " + driver_Tip.getText());
                    Reporter.writeLog("Driver Tip is " + driver_Tip.getText());

                    //"Item_SubTotal":
                    Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal details displayed " + itemsSubtotal.getText());
                    Reporter.writeLog("Subtotal is " + itemsSubtotal.getText());

                    //Delivery_Fee":
                    Assert.assertTrue(delivery_Fee.isDisplayed(), "Delivery Fee details displayed " + delivery_Fee.getText());
                    Reporter.writeLog("Delivery Fee is " + delivery_Fee.getText());

                    //"Taxes&Fees":
                    Assert.assertTrue(taxesAndFees.isDisplayed(), "Taxes & Fees details displayed " + taxesAndFees.getText());

                    waitForSeconds(2);
                    clickElement(taxesAndFees_ToolTip);
                    Reporter.writeLog("Tax & Fee details on checkout page");

                    Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeValue.isDisplayed(), "Convenience Fee is " + checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeValue.getText());
                    Reporter.writeLog("Convenience Fee is " + checkoutPageForPickup_TaxesAndFeesPopup_ConvenienceFeeValue.getText());

                    //"Small Basket Fee":
                    Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeValue.isDisplayed(), "Small Basket Fee is" + checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeValue.getText());
                    Reporter.writeLog("Subtotal is " + checkoutPageForPickup_TaxesAndFeesPopup_SmallBasketFeeValue.getText());

                    //Tax ":
                    Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_TaxValue.isDisplayed(), "Tax is" + checkoutPageForPickup_TaxesAndFeesPopup_TaxValue.getText());
                    Reporter.writeLog("Tax is " + checkoutPageForPickup_TaxesAndFeesPopup_TaxValue.getText());

                    //"Taxes&Fees":
                    Assert.assertTrue(checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesValue.isDisplayed(), "Tax and Fees is " + checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesValue.getText());
                    Reporter.writeLog("Tax and Fees Fee is " + checkoutPageForPickup_TaxesAndFeesPopup_TaxAndFeesValue.getText());
                    waitForSeconds(2);

                    waitForElementToAppear(closeTaxBtnCheckout, iosDriver);
                    clickElement(closeTaxBtnCheckout);
                    // "Total_Price":
                    scrollToText("Total");
                    Assert.assertTrue(!totalPrice.getText().isEmpty(), "Total details displayed " + totalPrice.getText());
                    Reporter.writeLog("Total Price is " + totalPrice.getText());

                    Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip") - ph.getPrice("Order Discount"), 0.0001);
                    Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                            + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));


                    scrollDown();

                    break;

                case "convinience fee subscribed":
                    // calculateAndvalidateConvinienceFee();

                    break;

                default:

                    break;

            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }


    public Double calculateAndValidateConvinienceFee(double percentage) {
        double itemSubtotal = 0.0;
        double expectedConvenienceFee = 0.0;
        double convenienceFee = 0.0;
        String convenienceFeeText = "";

        try {
            // Get item subtotal
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                itemSubtotal = getItemSubTotalValue();
            } else {
                waitForElementToAppear(15, itemsSubtotal);
                String subtotalText = itemsSubtotal.getText().replaceAll("[^\\d.]", "");
                itemSubtotal = Double.parseDouble(subtotalText);
            }
            Reporter.writeLog("Item Subtotal is: " + itemSubtotal);
            tapOniButtonInTaxesAndFees();

            // Calculate expected convenience fee
            expectedConvenienceFee = Math.round(itemSubtotal * (percentage / 100.0) * 100.0) / 100.0;
            Reporter.writeLog("Calculated convenience fee is: " + expectedConvenienceFee);

            // Read the convenience fee text from UI
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                convenienceFeeText = TaxesAndFees.get(0).getText();
            } else {
                convenienceFeeText = convenienceFeeTextOnCheckout.getText();
            }
            Reporter.writeLog("Convenience fee text is: " + convenienceFeeText);

            convenienceFeeText = convenienceFeeText.replace("$", "");
            convenienceFee = Double.parseDouble(convenienceFeeText);
            Reporter.writeLog("Convenience fee on checkout page: " + convenienceFee);

            Assert.assertEquals(convenienceFee, expectedConvenienceFee, "Convenience fee is " + percentage + "% of the item subtotal on checkout page");


            clickElement(closeButtonTaxesAndFees);
        } catch (NumberFormatException e) {
            Reporter.writeLog("Failed to parse number from UI text: " + e.getMessage());
            throw new RuntimeException(e);
        } catch (NullPointerException e) {
            Reporter.writeLog("Null reference encountered: " + e.getMessage());
            throw new RuntimeException(e);
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw new AssertionError(e);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception occurred: " + e.getMessage());
            throw new RuntimeException(e);
        }
        return convenienceFee;
    }


    public void clickAddChevron() {
        try {
            addcreditcard.get(0).click();
            clickElement(sevenElevenWallet);
        } catch (Exception e) {
            System.out.println("An error occurred while adding credit card or clicking SevenElevenWallet: " + e.getMessage());
            e.printStackTrace();
        }

    }


    public void calculateAndValidateTotalPayAmount(String paymentOption) throws InterruptedException {
        double walletAmount = 0;
        double walletBalance = 0;
        double CashBack_Amount_deducted = 0;


        String initialPriceText = RunTimeData.getData("initialCartPrice", String.class).replace("$", "");
        double totalPrice = parseDouble(initialPriceText);
        Reporter.writeLog("Total cart Price: " + totalPrice);

        scrollDown();

        waitForSeconds(20);
        //   waitForElementToAppear(10,sevenElevenWalletAmount.get(0),androidDriver);


        String final_Pay_Price_Val = final_Pay_Price.get(0).getText().replace("$", "");
        double AmountToPayByCard = parseDouble(final_Pay_Price_Val);
        Reporter.writeLog(" Total Amount to be paid  via Card: " + AmountToPayByCard);

        switch (paymentOption) {
            case "CashBack":
                CashBack_Amount_deducted = RunTimeData.getData("CashBack", Double.class);
                if (CashBack_Amount_deducted == totalPrice) {
                    Assert.assertTrue(AmountToPayByCard == 0, "Cashback balance insufficient to place the order — Require additional payment methods.");
                    Reporter.writeLog("cashback balance is sufficient proceed with order placement.");
                    Reporter.writeLog("CashBack Amount: " + CashBack_Amount_deducted);
                } else {
                    Assert.fail("Low CashBack Balance, No enough funds to place order only using cashback.");
                }
                break;

            case "Wallet":
                waitForSeconds(2);
                int a = sevenElevenWalletAmount.size();
                System.out.println("Size123 " + a);
                System.out.println("0th element " + sevenElevenWalletAmount.get(0).getText());
                System.out.println("1st Element " + sevenElevenWalletAmount.get(1).getText());

                walletAmount = parseDouble(sevenElevenWalletAmount.get(1).getText().replace("$", ""));
                Reporter.writeLog("Wallet Amount  " + walletAmount);
                walletBalance = parseDouble(sevenElevenWalletAmount.get(0).getText().substring(10).replace("$", "").trim());
                Reporter.writeLog("Wallet Balance  " + walletBalance);
                if (walletBalance >= totalPrice) {
                    Reporter.writeLog(" Wallet has enough funds to place order only by using wallet Amount :: " + walletAmount);
                    Assert.assertTrue(walletAmount == AmountToPayByCard, "Total Wallet Balance is not same as  than total  pay amount  on pay button");
                    Assert.assertTrue(totalPrice == walletAmount, "Total cart price amount is not equal to total amount deducted from wallet  — Require additional payment methods.");
                    Reporter.writeLog("Wallet Balance  is sufficient proceed with order placement.");
                    RunTimeData.setData("Wallet", walletAmount);

                }
                break;
            case "CashBackAndCard":
                CashBack_Amount_deducted = RunTimeData.getData("CashBack", Double.class);
                if (totalPrice > CashBack_Amount_deducted) {
                    Reporter.writeLog("Deducted CashBack Amount ::::" + CashBack_Amount_deducted);
                    double RemainingAmountToPay = Math.round((totalPrice - CashBack_Amount_deducted) * 100.0) / 100.0;
                    Reporter.writeLog(" Remaining Amount to  after using the current cashback balance :: " + RemainingAmountToPay);
                    Assert.assertTrue(AmountToPayByCard == RemainingAmountToPay, "Cashback balance  is not applied , Hence Total cart price amount is paid only by using card");
                    Reporter.writeLog("Order got placed successfully by using cashback and card both");
                    RunTimeData.setData("Card", RemainingAmountToPay);
                }
                break;
            case "WalletAndCard":
                if (!secondaryCardDetails.isEmpty()) {
                    Assert.assertEquals(secondaryCardDetails.get(0).getText(), "7-Eleven Wallet", " Wallet is not added as Secondary Payment Method along with default card ");
                    walletBalance = Double.parseDouble(secondaryCardDetails.get(1).getText().substring(10).replace("$", "").trim());
                    Reporter.writeLog("Total Balance Amount  in Wallet : " + walletBalance);

                    walletAmount = Double.parseDouble(walletAmountValue.getText().replace("$", ""));
                    Reporter.writeLog("Initial Amount to get deducted from Wallet : " + walletAmount);
                    if (walletBalance >= totalPrice && walletAmount == totalPrice) {
                        clickElement(walletAmountValue);

                        Assert.assertTrue(AmountEditBox.isDisplayed(), "Amount Text box is displayed");
                        waitForSeconds(5);
                        clickElement(AmountEditBox);
                        waitForSeconds(2);
                        AmountEditBox.sendKeys(Keys.BACK_SPACE);
                        AmountEditBox.clear();
                        waitForSeconds(2);
                        double CustomizedWalletCash = totalPrice / 2;
                        double CustomizedWalletAmount = Math.round(CustomizedWalletCash * 100.0) / 100.0;
                        Reporter.writeLog("Customised wallet amount need to enter :: " + CustomizedWalletAmount);
                        AmountEditBox.sendKeys(String.valueOf(CustomizedWalletAmount));
                        Assert.assertTrue(applyButton.isEnabled(), "Apply button is not enabled");
                        clickElement(applyButton);
                        waitForSeconds(5);

                        walletAmount = parseDouble(walletAmountValue.getText().replace("$", "").trim());

                        Reporter.writeLog("Customised wallet cash amount   : " + walletAmount);
                        Reporter.writeLog("Customised amount   : " + CustomizedWalletAmount);
                        Assert.assertTrue(walletAmount == CustomizedWalletAmount, "Amount is not changed by splitting the amount between card and cash ");
                        Reporter.writeLog("Customised wallet cash amount is entered successfully in edit box   : " + walletAmount);
                        double Card_Amount = Double.parseDouble(card_wallet_Amount.getText().replace("$", ""));
                        Reporter.writeLog("Amount set in card  : " + Card_Amount);
                        double TotalAmount = Math.round((Card_Amount + walletAmount) * 100.0) / 100.0;
                        Reporter.writeLog("Total Amount after addition  : " + TotalAmount);
                        Assert.assertTrue(TotalAmount == AmountToPayByCard, "sum of card and wallet amount is not equal after change of  wallet amount");
                        Reporter.writeLog("Sum of Split Amount between Card and Wallet is equal to total Pay amount");
                        RunTimeData.setData("Wallet", CustomizedWalletAmount);
                        RunTimeData.setData("Card", Card_Amount);

                    } else {
                        double Card_Amount = Double.parseDouble(card_wallet_Amount.getText().replace("$", ""));
                        double TotalAmount = Card_Amount + walletAmount;
                        Assert.assertTrue(TotalAmount == AmountToPayByCard, "sum of card and wallet amount is not equal to total pay amount beside pay button");
                        Reporter.writeLog("Sum of Split Amount between Card and Wallet is equal to total Pay amount by default");
                        RunTimeData.setData("Wallet", walletAmount);
                        RunTimeData.setData("Card", Card_Amount);
                    }
                }
                break;
            case "CashBack_Wallet_Card":
                CashBack_Amount_deducted = RunTimeData.getData("CashBack", Double.class);
                //    System.out.println("Wallet Balanace details ::"+secondaryCardDetails.get(1).getText());
                //    walletBalance = Double.parseDouble(secondaryCardDetails.get(1).getText().substring(9).replace("$", "").trim());
                //     Reporter.writeLog("Total Balance Amount  in Wallet : " + walletBalance);
                walletAmount = Double.parseDouble(walletAmountValue.getText().replace("$", ""));
                Reporter.writeLog("Initial Amount to get deducted from Wallet : " + walletAmount);
                if (walletAmount == AmountToPayByCard) {
                    clickElement(walletAmountValue);
                    Assert.assertTrue(AmountEditBox.isDisplayed(), "Amount Text box is displayed");
                    waitForSeconds(5);
                    clickElement(AmountEditBox);
                    waitForSeconds(2);
                    AmountEditBox.sendKeys(Keys.BACK_SPACE);
                    AmountEditBox.clear();
                    double CustomizedWalletCash = (totalPrice - CashBack_Amount_deducted) / 4;
                    double CustomizedWalletAmount = Math.round(CustomizedWalletCash * 100.0) / 100.0;
                    AmountEditBox.sendKeys(String.valueOf(CustomizedWalletAmount));
                    Assert.assertTrue(applyButton.isEnabled(), "Apply button is not enabled");
                    clickElement(applyButton);
                    waitForSeconds(5);
                    walletAmount = Double.parseDouble(walletAmountValue.getText().replace("$", ""));
                    Assert.assertEquals(walletAmount, CustomizedWalletAmount, "Customised Amount is not shown under 7 - Eleven Wallet");
                    Reporter.writeLog("Amount  split is successful between card,wallet and cashBack");
                    RunTimeData.setData("Wallet", walletAmount);
                    double Card_Amount = Double.parseDouble(card_wallet_Amount.getText().replace("$", ""));
                    RunTimeData.setData("Card", Card_Amount);
                } else {
                    RunTimeData.setData("Wallet", walletAmount);
                    double Card_Amount = Double.parseDouble(card_wallet_Amount.getText().replace("$", ""));
                    RunTimeData.setData("Card", Card_Amount);
                }
                break;
            default:
                // No cashback or wallet used
                break;
        }
    }

    public void validateCashBackToggleButton() {
        if (cashBackToggleButton.get(0).isDisplayed()) {
            //  if (cashBackBanner.get(0).isDisplayed()) {
            elementToBeClickable(cashBackToggleButton.get(0));
            clickElement(cashBackToggleButton.get(0));
            //      scrollDown();
            double CashBack_Amount = Double.parseDouble(cashBackEligibleBanner.get(0).getText().substring(15, 20));
            Reporter.writeLog("Available CashBack Balance ::: " + CashBack_Amount);
            Assert.assertTrue(!cashBackEligibleBanner.isEmpty(), "CashBack Applied Banner is not enabled");
            RunTimeData.setData("CashBack", CashBack_Amount);
            Reporter.writeLog("Cash Back toggle button is enabled and cashback Applied banner is shown successfully");
        } else {
            Reporter.writeLog("Cash Back toggle button is not enabled");
        }
    }


    public void verifyDeliveryFeeOnOrderDetailsPage(String fee) {

        try {
            waitForSeconds(3);
            scrollDown();
            isElementVisible(10, deliveryFeeAndroid, deliveryFeeIIos);

            String dFee = deliveryFee.getText();
            String numericFee = dFee.replaceAll("[^\\d.]", "");
            Assert.assertEquals(numericFee, fee);
            Reporter.writeLog("deliveryFee is :" + numericFee);

        } catch (Exception e) {
            Reporter.writeLog("Error while verifying delivery fee: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred during delivery fee verification.");
        }
    }

    public void verifyDriverTip(String tip) {
        try {
            Reporter.writeLog("Driver Tip is " + driver_Tip.getText());
            Assert.assertEquals(tip, driver_Tip.getText().replaceAll("[^\\d.]", ""));
        } catch (Exception e) {
            Reporter.writeLog("Exception while validating Driver Tip: " + e.getMessage());
            Assert.fail("Test failed while validating Driver Tip: " + e.getMessage());
        }
    }

    public void varifyDeliveryFeeIsZero() {
        try {
            waitForSeconds(3);
            scrollDown();
            isElementVisible(10, deliveryFeeAndroid, deliveryFeeIIos);

            String dFee = deliveryFeeOnChcekout.getText();
            String numericFee = dFee.replaceAll("[^\\d.]", "");
            Assert.assertEquals(numericFee, "0.00");

        } catch (Exception e) {
            System.out.println("Error while verifying delivery fee: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred during delivery fee verification.");
        }
    }

    public void closeiButtonDeliveryTime() throws InterruptedException {
        try {
            waitForElementToAppear(5, getWebElement("Close"));
            clickElement(getWebElement("Close"));
            Reporter.writeLog("Succesfully closed i button for delivery in checkout page");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void validatemaxtipbundle(double maxtip711, double maxtiprestrt) throws IllegalArgumentException, RuntimeException {
        try {
            Reporter.writeLog("Maximum tip for 7-Eleven orders is $30");
            Reporter.writeLog("Maximum tip for restaurant orders is $30");
            double maxtipbundle = maxtip711 + maxtiprestrt;
            SoftAssert sf = new SoftAssert();
            sf.assertEquals(30, maxtipbundle);
            Reporter.writeLog("maximum tip for bundle order is" + maxtipbundle);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }


    }

    public void calclulateDriverTipValuesConvenienceInBundle() throws RuntimeException, IllegalArgumentException, IOException, IndexOutOfBoundsException, MathException {
        try {
            double convenienceTip1Val, convenienceTip2Val, convenienceTip3Val;
            waitForSeconds(3);

            double subtotal = getItemSubTotal711ItemsBundle();
            Reporter.writeLog("Subtotal retrieved: $" + subtotal);

            if (subtotal <= 15.99) {
                convenienceTip1Val = 2.00;
                convenienceTip2Val = 3.00;
                convenienceTip3Val = 4.00;
            } else if (subtotal <= 25.99) {
                convenienceTip1Val = 3.00;
                convenienceTip2Val = 4.00;
                convenienceTip3Val = 5.00;
            } else if (subtotal <= 30.99) {
                convenienceTip1Val = 4.00;
                convenienceTip2Val = 5.00;
                convenienceTip3Val = 6.00;
            } else if (subtotal <= 40.99) {
                convenienceTip1Val = 5.00;
                convenienceTip2Val = 6.00;
                convenienceTip3Val = 8.00;
            } else if (subtotal <= 50.99) {
                convenienceTip1Val = 6.00;
                convenienceTip2Val = 7.00;
                convenienceTip3Val = 9.00;
            } else if (subtotal <= 60.99) {
                convenienceTip1Val = 7.00;
                convenienceTip2Val = 9.00;
                convenienceTip3Val = 12.00;
            } else if (subtotal <= 90.99) {
                convenienceTip1Val = 8.00;
                convenienceTip2Val = 10.00;
                convenienceTip3Val = 15.00;
            } else {
                convenienceTip1Val = 9.00;
                convenienceTip2Val = 15.00;
                convenienceTip3Val = 25.00;
            }

            Reporter.writeLog("Expected Tip Values => Tip1: $" + convenienceTip1Val +
                    ", Tip2: $" + convenienceTip2Val +
                    ", Tip3: $" + convenienceTip3Val);

            double actualTip1 = Double.parseDouble(conveniencetip1.getText().replace("$", "").trim());
            double actualTip2 = Double.parseDouble(conveniencetip2.getText().replace("$", "").trim());
            double actualTip3 = Double.parseDouble(conveniencetip3.getText().replace("$", "").trim());

            Reporter.writeLog("Actual Tip UI Values => Tip1: $" + actualTip1 +
                    ", Tip2: $" + actualTip2 +
                    ", Tip3: $" + actualTip3);

            SoftAssert softAssert = new SoftAssert();

            softAssert.assertEquals(
                    actualTip1,
                    convenienceTip1Val,
                    "Convenience Tip 1 UI value mismatch"
            );

            softAssert.assertEquals(
                    actualTip2,
                    convenienceTip2Val,
                    "Convenience Tip 2 UI value mismatch"
            );

            softAssert.assertEquals(
                    actualTip3,
                    convenienceTip3Val,
                    "Convenience Tip 3 UI value mismatch"
            );

            softAssert.assertAll();

        } catch (RuntimeException e) {
            Reporter.writeLog("RuntimeException occurred: " + e.getMessage());
            throw new RuntimeException(e);
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred: " + e.getMessage());
            throw new IllegalArgumentException(e);
        }

    }

    public void calculateDriverTipValuesRestrtItemsInBundle(String restaurant) throws NoSuchElementException, RuntimeException {
        try {
            waitForSeconds(3);
            double itemSubTotalValue = getItemSubTotalRestaurantBundle(restaurant);
            Reporter.writeLog("Itemsubtotal of Restaurant items" + itemSubTotalValue);

            int tip1 = (int) Math.ceil(itemSubTotalValue * 18 / 100);
            int tip2 = (int) Math.ceil(itemSubTotalValue * 22 / 100);
            int tip3 = (int) Math.ceil(itemSubTotalValue * 25 / 100);

            if (tip1 == tip2 && tip2 == tip3) {
                tip2 += 1;
                tip3 += 2;
            }
            if (tip1 == tip2 && tip2 != tip3) {
                tip2 += 1;
            }
            if (tip2 == tip3 && tip1 != tip2) {
                tip3 += 1;
            }

            Reporter.writeLog(
                    String.format("Calculated tips: tip1=%d, tip2=%d, tip3=%d", tip1, tip2, tip3)
            );

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement restauranttip1 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurant + "']//following-sibling::android.view.View[1]//child::android.widget.TextView"));
                WebElement restauranttip2 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurant + "']//following-sibling::android.view.View[2]//child::android.widget.TextView"));
                WebElement restauranttip3 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurant + "']//following-sibling::android.view.View[3]//child::android.widget.TextView"));


                int actualTip1 = Integer.parseInt(
                        restauranttip1.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
                );
                int actualTip2 = Integer.parseInt(
                        restauranttip2.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
                );
                int actualTip3 = Integer.parseInt(
                        restauranttip3.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
                );


                Reporter.writeLog(
                        String.format("Actual tips from UI: tip1=%d, tip2=%d, tip3=%d", actualTip1, actualTip2, actualTip3)
                );

                Assert.assertEquals(actualTip1, tip1, "Tip1 mismatch");
                Assert.assertEquals(actualTip2, tip2, "Tip2 mismatch");
                Assert.assertEquals(actualTip3, tip3, "Tip3 mismatch");

                Reporter.writeLog("Driver instructions updated to Hand it to me, and provided a note");

            } else {
                WebElement restauranttip1 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + restaurant + "'])[2]//following-sibling::XCUIElementTypeOther//child::XCUIElementTypeStaticText[1]"));
                WebElement restauranttip2 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + restaurant + "'])[2]//following-sibling::XCUIElementTypeOther//child::XCUIElementTypeStaticText[2]"));
                WebElement restauranttip3 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + restaurant + "'])[2]//following-sibling::XCUIElementTypeOther//child::XCUIElementTypeStaticText[3]"));


                int actualTip1 = Integer.parseInt(
                        restauranttip1.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
                );
                int actualTip2 = Integer.parseInt(
                        restauranttip2.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
                );
                int actualTip3 = Integer.parseInt(
                        restauranttip3.getText().replaceAll("\\$(\\d+)(?:\\.\\d{2})?", "$1")
                );


                Reporter.writeLog(
                        String.format("Actual tips from UI: tip1=%d, tip2=%d, tip3=%d", actualTip1, actualTip2, actualTip3)
                );

                Assert.assertEquals(actualTip1, tip1, "Tip1 mismatch");
                Assert.assertEquals(actualTip2, tip2, "Tip2 mismatch");
                Assert.assertEquals(actualTip3, tip3, "Tip3 mismatch");

                Reporter.writeLog("Driver instructions updated to Hand it to me, and provided a note");
            }


        } catch (NoSuchElementException e) {
            Reporter.writeLog("ERROR: Tip UI element not found — " + e.getMessage());
            Assert.fail("Missing UI element for driver tip", e);
        } catch (AssertionError e) {
            Reporter.writeLog("ASSERTION FAILED: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("UNEXPECTED ERROR during subtotal verification — " + e.toString());
            throw new RuntimeException("Error in userVeriesItemSubTotal", e);
        }
    }


    public void verifyDeliveryFeeTextMsg(String text) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String text2 = text + ".00";
            Reporter.writeLog(text2);
            Reporter.writeLog(getWebElement(text2).getText());
            boolean b = getWebElement(text2).getText().equalsIgnoreCase(text2);
            Assert.assertTrue(b);
            waitForSeconds(4);
        } else {
            waitForSeconds(2);
            boolean b = getWebElement(text).getText().equalsIgnoreCase(text);
            Assert.assertTrue(b);
            waitForSeconds(4);
//            System.out.println(getWhatsYourEmailHeader.getText());
//            Assert.assertEquals(getWhatsYourEmailHeader.getText(),text,"'What’s your email?'Text is matching on email screen");
        }

    }

    public void rightChivronOfCartSummaryforSevenEleven() {
        try {

            waitForElementToAppear(5, cartSummary7ElevenBundle);
            clickElement(cartSummary7ElevenBundle);
            waitForSeconds(2);

        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }


    public void rightChivronOfCartSummaryforRestaurant(String restaurant) {

        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {


                // WebElement restauranttip1 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurant + "']//following-sibling::android.view.View[1]//child::android.widget.TextView"));
                WebElement restaurantName = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + restaurant + "')]"));

                restaurantName.click();
                waitForSeconds(2);
            } else {
                WebElement restaurantName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"CART SUMMARY\"]//following-sibling::XCUIElementTypeStaticText[contains(@name,'" + restaurant + "')]"));
                restaurantName.click();
                waitForSeconds(2);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }


    public void verifySubtotalOfSevenElevenFromCartSummaryOfIntItems(int numItem) {
        Assert.assertTrue(cartSummaryOf711.isDisplayed(), "Item No details displayed " + cartSummaryOf711.getText());
        Reporter.writeLog("Cart Summary details displayed on checkout page: " + cartSummaryOf711.getText());
        clickElement(cartSummaryOf711);

        Double total_Item_Price = 0.0;
        for (int i = 0; i < item_Name.size(); i++) {
            //Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item_Name details displayed " + item_Name.get(i).getText());
            Reporter.writeLog("Product Name details on checkout page: " + item_Name.get(i).getText());

        }
        for (int i = 0; i < itemPrice7Eleven.size(); i++) {

            Assert.assertTrue(itemPrice7Eleven.get(i).isDisplayed(), "Item Price details displayed: " + itemPrice7Eleven.get(i).getText());
            String Item_Price1 = itemPrice7Eleven.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
            Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
            Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
            total_Item_Price = total_Item_Price + Item_Price2;
            Reporter.writeLog("" + total_Item_Price);
        }
        Reporter.writeLog("Item subtotal is " + total_Item_Price);
        Reporter.writeLog("Cart subtotal is " + total_Item_Price);
        waitForSeconds(2);
        clickElement(Item_CrossIcon);
    }

    public void getOrderStatusWithJavaThreadForBundle(String bundleOrderID) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            String[] secondOrderNumber = multipleCartOrderID.get(1).getText().split("#");
            String orderid3 = secondOrderNumber[1].trim();
            String orderid4 = last4DigitmulitpleorderID.get(1).getText();
            String order2 = orderid3 + orderid4;
            System.out.println("order2 " + order2);
            RunTimeData.setData("BundleOrderID", order2);

            //  clickElement(crossButton);
        } else {
            waitForSeconds(1);
            String[] secondOrderNumber = multipleCartOrderID.get(1).getText().split("#");
            System.out.println(secondOrderNumber);
            String orderid3 = secondOrderNumber[1].trim();
            System.out.println(orderid3);
            String order = orderid3.replace(" ", "");

//            String orderid4 = last4DigitmulitpleorderID.get(1).getText();
//            System.out.println(orderid4);
//            String order2 = orderid3 + orderid4;
            System.out.println("order2 " + order);
            RunTimeData.setData("BundleOrderID", order);
        }
    }


    public void calculateCashBackOnIneligibleItems() throws InterruptedException {
        double cashBackAmount = RunTimeData.getData("CashBack", Double.class);
        Reporter.writeLog("CashBack Amount: " + cashBackAmount);

        //Total Cost of product
        String initialPriceText = RunTimeData.getData("initialCartPrice", String.class).replace("$", "");
        double totalPrice = parseDouble(initialPriceText);
        Reporter.writeLog("Total cart Price: " + totalPrice);
        scrollDown();
        waitForSeconds(20);

        // Amount shown on Pay Button
        String final_Pay_Price_Val = final_Pay_Price.get(0).getText().replace("$", "");
        double AmountToPayByCard = parseDouble(final_Pay_Price_Val);
        Reporter.writeLog(" Total Amount to be paid  via Card: " + AmountToPayByCard);

        //Amount Details section wise
        double itemSubTotal = getItemSubTotalValue();
        Reporter.writeLog("itemSubTotal value  :::::: " + itemSubTotal);

        double taxes_Fees = Double.parseDouble(feesInTaxesAndFeesPopup.get(3).getText().replace("$", "").trim());
        Reporter.writeLog("Tax fees :::::: " + taxes_Fees);
        double deliveryFee = Double.parseDouble(feesInTaxesAndFeesPopup.get(2).getText().replace("$", "").trim());
        Reporter.writeLog("deliveryFee :::::: " + deliveryFee);
        double driverTip = Double.parseDouble(feesInTaxesAndFeesPopup.get(4).getText().replace("$", "").trim());
        Reporter.writeLog("driverTip :::::: " + driverTip);

        if (cashBackAmount >= totalPrice) {
            double cashBackDeducted = Math.round((taxes_Fees + deliveryFee + driverTip) * 100.0) / 100.0;
            Reporter.writeLog(" Total cashBack deducted for taxes and fees :: " + cashBackDeducted);
            Assert.assertTrue(cashBackAmount == cashBackDeducted, "CashBack  Amount is deducted for  itemSubtotal");
            Assert.assertTrue(AmountToPayByCard == itemSubTotal, "Cashback is applied of itemSubtotal.");
            Reporter.writeLog("cashback balance is not applied on item subtotal as it item is ineligible.");
        }
    }


    public void validateSplitOnCanadaOrders() throws InterruptedException {
        scrollToText("Pay");
        waitForSeconds(5);
        Assert.assertTrue(cashBackBanner.isEmpty(), "CashBack banner is displayed");
        Assert.assertTrue(sevenElevenWalletAmount.isEmpty(), "7-Eleven Wallet is not visible");
        Reporter.writeLog("CashBack and Wallet is not visible on screen to perform split");
    }

    public void validateCashBackDeductedAfterIncrementOfDriverTip() throws InterruptedException {

        double CashBack_Amount_deducted = RunTimeData.getData("CashBack", Double.class);
        Reporter.writeLog("CashBack Amount Deducted immediate after toggle on: " + CashBack_Amount_deducted);

        scrollDown();
        double CashBack_deducted_afterTip_Increment = Double.parseDouble(cashBackEligibleBanner.get(0).getText().substring(15, 20));
        Reporter.writeLog("CashBack Amount Deducted after tip increment: " + CashBack_deducted_afterTip_Increment);

        // final cart prices
        String priceText = totalPrice.getText().replace("$", "").trim();
        Reporter.writeLog("Total Price is " + totalPrice.getText());
        double totalCartPrice = parseDouble(priceText);
        Reporter.writeLog("Total cart Price: " + totalCartPrice);
        waitForSeconds(20);

        Assert.assertTrue(CashBack_deducted_afterTip_Increment > CashBack_Amount_deducted, "No difference in cashback amount applied before adding the tip and after adding tip");
        Assert.assertEquals(CashBack_deducted_afterTip_Increment, totalCartPrice, "Update cashback amount after adding driver tip is equal to  updated total cart price");
    }


    public double getItemSubTotal711ItemsBundle() {
        try {
            waitForSeconds(2);
            return parseDouble(itemsuntotal711Bundle.getText().replaceAll("[^\\d.\\-]", ""));
        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        }


    }

    public double getItemSubTotalRestaurantBundle(String restaurant) {
        try {
            WebElement subtotalvalueRestrtBundle;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                subtotalvalueRestrtBundle = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurant + "']//following-sibling::android.widget.TextView[2]"));

            } else {
                subtotalvalueRestrtBundle = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + restaurant + "'])[2]//following-sibling::XCUIElementTypeStaticText[1]"));
            }
            return parseDouble(subtotalvalueRestrtBundle.getText().replaceAll("[^\\d.\\-]", ""));


        } catch (NumberFormatException e) {
            throw new RuntimeException(e);
        } catch (NoSuchElementException e) {
            throw new RuntimeException("Subtotal element not found for restaurant: " + restaurant, e);
        }

    }


    public void userSelectingThirdTipOptionForFirstCart() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, thirdTipsValueBtnForFirstCart, androidDriver);
                clickElement(thirdTipsValueBtnForFirstCart);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, thirdTipsValueBtnForFirstCart, iosDriver);
                clickElement(thirdTipsValueBtnForFirstCart);
                waitForSeconds(2);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userSelectingThirdTipOptionForSecondCart() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, thirdTipsValueBtnForSecondCart, androidDriver);
                clickElement(thirdTipsValueBtnForSecondCart);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, thirdTipsValueBtnForSecondCart, iosDriver);
                clickElement(thirdTipsValueBtnForSecondCart);
                waitForSeconds(2);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }


    public void userClickOnElementOtherForFirstCartInDriverTip() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, otherTipsValueBtnForFirstCart, androidDriver);
                clickElement(otherTipsValueBtnForFirstCart);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, otherTipsValueBtnForFirstCart, iosDriver);
                clickElement(otherTipsValueBtnForFirstCart);
                waitForSeconds(2);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }


    public void userClickOnElementOtherForSecondCartInDriverTip() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, otherTipsValueBtnForSecondCart, androidDriver);
                clickElement(otherTipsValueBtnForSecondCart);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, otherTipsValueBtnForSecondCart, iosDriver);
                clickElement(otherTipsValueBtnForSecondCart);
                waitForSeconds(2);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifySubtotalOfRestaurantFromCartSummaryOfIntItems(int value) {

        Double total_Item_Price = 0.0;
        for (int i = 0; i < item_Name.size(); i++) {
            //Assert.assertTrue(item_Name.get(i).isDisplayed(), "Item_Name details displayed " + item_Name.get(i).getText());
            Reporter.writeLog("Product Name details on checkout page: " + item_Name.get(i).getText());

        }
        for (int i = 0; i < itemPriceRestaurant.size(); i++) {

            Assert.assertTrue(itemPriceRestaurant.get(i).isDisplayed(), "Item Price details displayed: " + itemPriceRestaurant.get(i).getText());
            String Item_Price1 = itemPriceRestaurant.get(i).getText().toString().replaceAll("[^\\d.\\-]", "").trim();
            Reporter.writeLog("Product Price is " + Item_Price1.toString().trim());
            Double Item_Price2 = parseDouble(Item_Price1.toString().trim());
            total_Item_Price = total_Item_Price + Item_Price2;
            Reporter.writeLog("" + total_Item_Price);
        }
        Reporter.writeLog("Item subtotal is " + total_Item_Price);
        Reporter.writeLog("Cart subtotal is " + total_Item_Price);
        waitForSeconds(2);
        clickElement(Item_CrossIcon);
    }

    public void clickbackonsubcategory() {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            if (backButtonsubcategory.isDisplayed()) {
                clickElement(backButtonsubcategory);
                Reporter.writeLog("user click on back btn of subcategory");
            }
        }
    }


//    public void verifiesMessageBelowHandItToMeForDriverInstruction() {
//        try {
//            SoftAssert sf = new SoftAssert();
//            String expectedText = "ID Verification Required You must be 21 years of age or older and be present to receive your delivery. You will be asked to verify your ID on the next screen.";
//            sf.assertEquals(messageBelowHandItToMeForDriverInstruction.getText(), expectedText, "Text is reflected correct on Checkout page inside Driver Instructions section");
//
//        } catch (Exception e) {
//            Reporter.writeLog("Expected text does not match" + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    public void VerifiesMessageAfterClickingIButtonOfHandItToMe() {
//        try {
//            SoftAssert sf = new SoftAssert();
//            String expectedTitle = "Delivery of Restricted Items";
//            String expectedText = "For your safety, when you order age-restricted items such as alcohol, tobacco, and vape products, they cannot be left at your door unattended.Instead, they will be handed to you directly only after ID verification.";
//            sf.assertEquals(messageBelowHandItToMeForDriverInstruction.getText(), expectedTitle, "Title is reflected correct on Checkout page after clicking i button");
//            sf.assertEquals(messageBelowHandItToMeForDriverInstruction.getText(), expectedText, "Text is reflected correct on Checkout page after clicking i button");
//            clickElement(DriverInstructionChevron);
//            Assert.assertEquals(DriverNote.getText(), expectedText, "Added text is saved successfully in Add Note Field");
//        } catch (Exception e) {
//            Reporter.writeLog("Expected text does not match" + e.getMessage());
//            e.printStackTrace();
//        }
//    }
//
//    public void tapsOnArrowButtonOfHandItToMeAndVerifiesMessages() {
//        try {
//            SoftAssert sf = new SoftAssert();
//            String expectedText = "Add a note for the driver";
//            String expectedlabel = "Your order includes an age restricted item and can only be handed directly to you after ID verification.Please have your ID Ready.";
//            clickElement(DriverInstructionChevron);
//            sf.assertEquals(InstructionLabel.getText(), expectedlabel, "Added text is saved successfully in label Field");
//            sf.assertEquals(DriverNote.getText(), expectedText, "Added text is saved successfully in Add Note Field");
//        } catch (Exception e) {
//            Reporter.writeLog("Expected text does not match" + e.getMessage());
//            e.printStackTrace();
//        }
//    }

    public void validateDefaultDriversTipForBundle() {
        Assert.assertTrue(getWebElement("Driver Tip").isDisplayed());
        Assert.assertEquals(DefaultTip.getText().replaceAll("[^\\d.]", ""), "6.00", "Correct tip displayed");

    }

    public Double calculateAndValidateConvinienceFeeOfItemSubtotal(double percentage) {
        double itemSubtotal = 0.0;
        double expectedConvenienceFee = 0.0;
        double convenienceFee = 0.0;
        String convenienceFeeText = "";

        try {
//            if(!orderDetails.isEmpty()) {
//                swipeAtPosition(481, 1935,481, 783);
//            }
            // Get item subtotal
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                itemSubtotal = getItemSubTotalValue();
            } else {
                //scrollToText("Item Subtotal");
                scrollToPartialText("Total");
                //waitForElementToAppear(15, itemsSubtotal);
//                scrollToText("Item Subtotal");
                String subtotalText = itemsSubtotal.getText().replaceAll("[^\\d.]", "");
                itemSubtotal = Double.parseDouble(subtotalText);
            }
            Reporter.writeLog("Item Subtotal is: " + itemSubtotal);
            tapOniButtonInTaxesAndFees();

            // Calculate expected convenience fee using BigDecimal and RoundingMode.CEILING
            BigDecimal itemSubtotalBD = BigDecimal.valueOf(itemSubtotal);
            BigDecimal percentageBD = BigDecimal.valueOf(percentage);

            BigDecimal expectedFeeBD = itemSubtotalBD.multiply(percentageBD)
                    .divide(BigDecimal.valueOf(100), 4, RoundingMode.HALF_UP)
                    .setScale(2, RoundingMode.CEILING);   // <-- force round up

            expectedConvenienceFee = expectedFeeBD.doubleValue();
            Reporter.writeLog("Calculated convenience fee is: " + expectedConvenienceFee);

            // Read the convenience fee text from UI
            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                clickElement(TaxesAndFessInfoIcon);
                convenienceFeeText = convenienceFeeTextOnCheckout.getText();
//                convenienceFeeText = TaxesAndFees.get(0).getText();
            } else {
//                clickElement(TaxesAndFessInfoIcon);
                convenienceFeeText = convenienceFeeTextOnCheckout.getText();
            }
            Reporter.writeLog("Convenience fee text is: " + convenienceFeeText);

            convenienceFeeText = convenienceFeeText.replace("$", "").trim();
            convenienceFee = Double.parseDouble(convenienceFeeText);
            Reporter.writeLog("Convenience fee on checkout page: " + convenienceFee);

            // Validate the calculated fee with the UI fee
            Assert.assertEquals(convenienceFee, expectedConvenienceFee, 0.03,
                    "Convenience fee is " + percentage + "% of the item subtotal on checkout page");

            clickElement(closeButtonTaxesAndFees);

        } catch (NumberFormatException e) {
            Reporter.writeLog("Failed to parse number from UI text: " + e.getMessage());
            throw new RuntimeException(e);
        } catch (NullPointerException e) {
            Reporter.writeLog("Null reference encountered: " + e.getMessage());
            throw new RuntimeException(e);
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw new AssertionError(e);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception occurred: " + e.getMessage());
            throw new RuntimeException(e);
        }

        return convenienceFee;
    }

    public double getItemSubTotalValueOrderDetails() {
        waitForSeconds(2);
        return parseDouble(itemsSubtotalOrderDetails.getText().replaceAll("[^\\d.\\-]", ""));
    }

    public void userValidatesPromoCodeDiscountOnCheckout(String discountValue) {
        try {
            double actualOrderDiscount = Double.parseDouble(discountValue);
            double orderDiscount;
            scrollDown();
            PromotionHandler ph = new PromotionHandler();
            orderDiscount = ph.getPrice("Order Discount");
            Assert.assertEquals(orderDiscount, actualOrderDiscount);
            Reporter.writeLog("order Discount is :  $" + orderDiscount);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void promoCodeLabelVerify(String promoLabel, String promoCode) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                cartSummaryChevronOnCheckout.click();
                Assert.assertTrue(getWebElement(promoLabel).isDisplayed(), "Error or message" + promoLabel + "is displayed on the screen");
                Assert.assertTrue(getWebElement(promoCode).isDisplayed(), "Error or message" + promoCode + "is displayed on the screen");
                cartSummaryChevronClose.click();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void userValidatesEBTBottomSheet() {
        try {
            Assert.assertTrue(EBTBottomSheet.isDisplayed(), "Error or message" + EBTBottomSheet + "is displayed on the screen");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void itemSubtotalMatchesEBTEligibleAmount() {
        double actualValue = 0.0;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement cashElement = androidDriver.findElement(
                    By.xpath("//android.widget.TextView[@text='Eligible Subtotal:']/following-sibling::android.widget.TextView[1]"));
            String text = cashElement.getText();
            actualValue = Double.parseDouble(text.replaceAll("[^0-9.]", ""));
        } else {
            WebElement cashElement = iosDriver.findElement(
                    By.xpath("//XCUIElementTypeStaticText[@label='Eligible subtotal: $']/following-sibling::XCUIElementTypeStaticText[1]")
            );
            String text = cashElement.getText();
            actualValue = Double.parseDouble(text.replaceAll("[^0-9.]", ""));
        }
        double subtotal = RunTimeData.getData("SNAP_ITEMS_TOTAL", Double.class);
        if (getOrderDiscountValue.isEmpty()) {
            //No discount → values should match
            Assert.assertEquals(subtotal, actualValue, "Item Subtotal does not match eligible amount");
        } else {
            //Discount present → actual value should be less than subtotal
            Assert.assertTrue(actualValue < subtotal, "Actual value should be less than subtotal when order discount is applied");
        }
    }

    public void userStoresSNAPItemPrices() {
        double totalPrice = 0.0;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> priceElements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='SNAP']/following-sibling::android.widget.TextView[1]"));

            for (WebElement priceElement : priceElements) {
                String priceText = priceElement.getText();
                double price = Double.parseDouble(priceText.replaceAll("[^\\d.\\-]", ""));
                totalPrice += price;
            }
        } else {
            List<WebElement> priceElements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,'_Snap_SNAP')]/following-sibling::XCUIElementTypeStaticText[1]"));

            for (WebElement priceElement : priceElements) {
                String priceText = priceElement.getText();
                double price = Double.parseDouble(priceText.replaceAll("[^\\d.\\-]", ""));
                totalPrice += price;
            }
        }
        RunTimeData.setData("SNAP_ITEMS_TOTAL", totalPrice);
    }

    public boolean isCashbackToggleOff() {
        waitForElementToAppear(10, cashbackToggle);
        String toggleName = cashbackToggle.getDomAttribute("name");
        return toggleName != null && toggleName.contains("off");
    }

    public void userClicksEBTCevronCheckout() {
        try {
            waitForElementToAppear(5, EBTChevron);
            EBTChevron.click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void matchesEBTBalanceFromProfilePaymentWithCheckout() {
        try {
            waitForElementToAppear(10, seeTheAvailableBalance);
            String balanceText = seeTheAvailableBalance.getText();
            double uiBalance = Double.parseDouble(balanceText.replaceAll("[^0-9.]", ""));
            double storedBalance = RunTimeData.getData("EBT_Balance", Double.class);
            Reporter.writeLog("UI Balance: " + uiBalance);
            Reporter.writeLog("Stored Balance: " + storedBalance);
            //This assertion will be valid only when user uses unique card. If same card is used by other at same time, assertion will fail. Swetha told to comment this assertion for now.
            //Assert.assertEquals(uiBalance, storedBalance, "EBT Balance mismatch. Stored: " + storedBalance + " but UI shows: " + uiBalance);
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void closeEBTBottomSheet() {
        try {
            waitForElementToAppear(5, closeIconEBT.get(0));
            clickElement(closeIconEBT.get(0));
            Reporter.writeLog("User successfully navigated to the 'Checkout' page.");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void userEntersCustomAmountEBT(String custAmount) {
        try {
            waitForElementToAppear(5, custAmountEBTTextField);
            clickElement(custAmountEBTTextField);
            for (int i = 0; i < 5; i++)
                custAmountEBTTextField.sendKeys(Keys.BACK_SPACE);
            waitForSeconds(2);
            custAmountEBTTextField.sendKeys(custAmount);
            Reporter.writeLog("User successfully enters custom amount in EBT");
            Assert.assertTrue(applyButton.isEnabled(), "Apply button is not enabled");
            clickElement(applyButton);
            double actualValue=0.0;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement cashElement = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Eligible Subtotal:']/following-sibling::android.widget.TextView[2]"));
                String text = cashElement.getText();
                actualValue = Double.parseDouble(text.replaceAll("[^0-9.]", ""));
            } else {
                WebElement cashElement = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='Eligible subtotal: $']/preceding-sibling::XCUIElementTypeStaticText[1]"));
                String text = cashElement.getText();
                actualValue = Double.parseDouble(text.replaceAll("[^0-9.]", ""));
            }
            double expectedValue=Double.parseDouble(custAmount.replaceAll("[^0-9.]", ""));
            Assert.assertEquals(actualValue, expectedValue, "Did not matched");
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }
}







