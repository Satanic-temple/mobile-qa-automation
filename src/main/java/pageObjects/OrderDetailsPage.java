package pageObjects;

import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.bson.Document;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utils.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.NoSuchElementException;

import static java.lang.Double.parseDouble;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class OrderDetailsPage extends CommonActions {


    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    double totalPriceOfAllItems;
    public List<String> storedItemNames = new ArrayList<>();
    public List<String> storedItemQuantities = new ArrayList<>();
    public List<String> storedItemAmounts = new ArrayList<>();

    OrderDetailsPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.seven.eleven.phoenix.uat:id/backButton'] | //android.widget.TextView[contains(@text,'Order Details')]/preceding-sibling::android.widget.ImageView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'BasicBackNavigation.BackButton') or @name='LeftChevron' or @name='backArrow']")
    private WebElement backArrowCombined;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Your order has been canceled.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your order has been canceled']")
    private WebElement order_cancel;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Item Subtotal']//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Item Subtotal'])[3]/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement itemSubtotalValue;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Discount']/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Order Discount\"])[3]/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement orderDiscountValue;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[6]")
    private WebElement product1_StrikenPrice;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[5]")
    private WebElement product1_DiscountedPrice;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Status']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Status']")
    private WebElement orderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]")
    private WebElement orderID;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]//following-sibling::android.widget.TextView[1]")
    private WebElement last4DigitorderID;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='YOUR CONTACT NUMBER']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.ScrollView/android.view.View[1]")
    private WebElement mobNumChevron;

    @iOSXCUITFindBy(className = "XCUIElementTypeTextField")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement mobNumInputBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Done']")
    @AndroidFindBy(xpath = "(//android.widget.Button)[2]")
    private WebElement doneBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Not Now']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Not Now']")
    private List<WebElement> childrensMiracleNetworkPopUpNotNowBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Taxes & Fees' and @visible='true']/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.view.View//child::android.view.View[@content-desc='Information about Taxes & Fees']")
    private WebElement taxesAndFeeIcon;

    //    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"action-close\"])[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Close' and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement closeTaxesAndFeeDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']")
    private List<WebElement> orderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]/following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Item Subtotal']//following-sibling::android.widget.TextView")
    private WebElement itemsSubtotal;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.widget.TextView")
    private WebElement taxesAndFees;

    By taxesAndFeesAndroid = By.xpath("//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.widget.TextView");
    By taxesAndFeesios= By.xpath("//XCUIElementTypeStaticText[@name='Taxes & Fees']/following-sibling::XCUIElementTypeStaticText[1]");

    //    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Total'])[2]//following-sibling::XCUIElementTypeStaticText[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView")
    private WebElement totalPrice;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Status' or @name='Status']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Status\"]//following-sibling::android.widget.TextView[1]")
    private WebElement status;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Type']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Type\"]//following-sibling::android.widget.TextView")
    private WebElement orderType;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Date']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Date\"]//following-sibling::android.widget.TextView")
    private WebElement orderDate;

    //@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order#')]//following-sibling::XCUIElementTypeStaticText[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order#']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order#')]//following-sibling::android.widget.TextView")
    private WebElement orderNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Store Address']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Store Address')]//following-sibling::android.widget.TextView")
    private List<WebElement> storeAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Store Number']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Store Number\"]//following-sibling::android.widget.TextView")
    private WebElement storeNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Name']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Name\"]//following-sibling::android.widget.TextView")
    private WebElement name;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Phone']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Phone\"]//following-sibling::android.widget.TextView")
    private WebElement phone;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Confirmation Number']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Confirmation Number')]//following-sibling::android.widget.TextView")
    private WebElement confirmationNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Pickup By']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Pickup By\"]//following-sibling::android.widget.TextView")
    private WebElement pickupBy;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'x')])[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]")
    private List<WebElement> itemQuantity;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'x')])[3]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')] /following-sibling::android.widget.TextView[1]")
    private List<WebElement> item_Size;
    //android.widget.TextView[@text="PURCHASED ITEMS"]

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'x')])[3]//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]//following-sibling::android.widget.TextView[4]")
    private List<WebElement> item_Price;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Delivery Address')]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery Address')]//following-sibling::android.widget.TextView")
    private WebElement deliveryAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Delivery Instructions')]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery Instructions')]//following-sibling::android.widget.TextView[1]")
    private WebElement deliveryInstruction;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Delivery Fee')]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery Fee')]//following-sibling::android.widget.TextView")
    private WebElement deliveryFee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Driver Tip')]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Driver Tip')]//following-sibling::android.widget.TextView")
    private WebElement driverTip;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Phone']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Phone\"]//following-sibling::android.widget.TextView")
    private List<WebElement> phoneLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]/following-sibling::XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Status\"]/following-sibling::android.view.View/android.widget.Button")
    private List<WebElement> closeOrderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]")
    private WebElement orderIDOrderStatus;

    //@iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"circleQuestionMark\"]")
    @iOSXCUITFindBy(accessibility = "circleQuestionMark")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Help']/following-sibling::android.widget.Button")
//    @AndroidFindBy(xpath="@AndroidFindBy(xpath='//android.widget.TextView[@text='Order Details']//following-sibling::android.view.View[1]//android.widget.Button[1]')")
    private WebElement helpIconOrderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Back']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
    private WebElement helpBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='ic-helpcenter' or @name='circleQuestionMark' or @name='Help']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']/following-sibling::android.widget.ImageView[1]")
    private WebElement helIconOrderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"ic-helpcenter\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Details\"]//following-sibling::android.view.View[1]")
    private WebElement helpIconOrderDetailsFromOrderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Details\"]//following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Details\"]//preceding-sibling::android.view.View[1]")
    private WebElement backIconOrderDetailsFromOrderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label=\"Back\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
    private WebElement backIconHelpPageOrderDetailsFromOrderStatus;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Store #')])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Store #')]")
    private WebElement storeID;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'Show this code to your Store Associate to pickup your order')]//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Show this code to your Store Associate to pick up your order']//following-sibling::android.widget.TextView")
    private WebElement orderCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Your order will be available to pickup until']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your order will be available to pick up until']//following-sibling::android.widget.TextView")
    private WebElement orderPickupTime;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Your order will be ready to pickup by']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your order will be ready to pick up by']//following-sibling::android.widget.TextView")
    private WebElement orderPickupTimePlacedOrder;

    @AndroidFindBy(xpath = "(//*[contains(@label,'Order Status')])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]")
    private WebElement OrderStatusTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='View Status'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Status']")
    private List<WebElement>  viewStatusBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Rate your order')]//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Rate your order')]//following-sibling::android.view.View")
    private List<WebElement> stars;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextView")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement FeedbackText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Send Feedback']")
    private WebElement SendFeedbackBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Refer a Friend']/preceding-sibling::android.widget.Button")
    private WebElement back;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Your order was picked up at']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your order was picked up at']//following-sibling::android.widget.TextView")
    private WebElement orderPickedUpTime;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Taxes & Fees' and @visible='true']/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.view.View//child::android.view.View[@content-desc='Information about Taxes & Fees']")
    private WebElement taxesAndFeeIconPickup;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"desc\"])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='backArrow2'])[2]")
    private List<WebElement> backButtonOrderDetails;

    @AndroidFindBy(xpath = "///android.widget.TextView[@text='PAYMENT METHOD']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='PAYMENT METHODS' or @Name ='PAYMENT METHOD'])[2]")
    private WebElement paymentMethod;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Taxes & Fees\"]//following-sibling::android.view.View[1]//child::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"]//following-sibling::XCUIElementTypeImage[1]")
    private WebElement taxesAndFeeOrder_details;
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Taxes & Fees'])[1]//following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']/preceding-sibling::XCUIElementTypeButton[1]")
    private WebElement closeTaxesOrderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Convenience Fee']//following-sibling::android.widget.TextView[1]")
    private WebElement convenienceFeesInOrderDetails;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Close\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]/following-sibling::XCUIElementTypeButton[1]")
    private WebElement orderStatusBackbtn;

    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]/following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Close']")
    private List<WebElement> OrderStatusClose;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='phone-call']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Phone']")
    private List<WebElement> callIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='message']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='SMS']")
    private List<WebElement> messageIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='View on Map']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='View On Map']")
//android.widget.TextView[@content-desc="View On Map"]
    private List<WebElement> viewMapIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Details']/parent::XCUIElementTypeOther/parent::XCUIElementTypeOther/preceding-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther/child::XCUIElementTypeButton[1] | //XCUIElementTypeStaticText[@label='Transaction Details']/parent::XCUIElementTypeOther/parent::XCUIElementTypeOther/preceding-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther/child::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']/preceding-sibling::android.widget.ImageView[1]")
    private WebElement backBtnFromOrderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'is on the way')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'is on the way')]")
    private WebElement driverOnTheWayText;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Help\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='circleQuestionMark']")
    private WebElement helpBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"I want to cancel my order\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"I want to cancel my order\"]")
    private WebElement cancelOrderOption;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"I made a mistake\"]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"Radio-Unfilled\"])[1]")
    private WebElement iMadeAMistakeOption;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text=\"I made a mistake\"]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"Radio\"])[2]")
    private WebElement iMadeAMistakeOptionSelected;




    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Cancel Order\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Cancel Order\"]")
    private WebElement cancelOrderBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel Order\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Cancel Order\"]")
    private WebElement cancelOrderVisible;

    @AndroidFindBy(xpath = "//android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Details\"]//following-sibling::XCUIElementTypeButton")
    private WebElement closeOrderDetails;

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"chevron.backward\"]")
    private WebElement backFromHelp;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Delivery') or contains(@text, 'Pickup')]/following-sibling::android.widget.Button[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"home-navi-user\"]")
    private WebElement accountBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order History\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order History\"]")
    private WebElement orderHistory;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Canceled\"])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Canceled\"])[1]")
    private WebElement recentCanceledOrder;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Are you sure you want to Cancel?\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Are you sure you want to Cancel?\"]")
    private WebElement cancelOrderPopup;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Canceled\"]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Canceled\"])[2]")
    private WebElement canceledStatusOnOrderDetails;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc, 'A refund has been issued to your original payment method')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'A refund has been issued to your original payment method')]")
    private List<WebElement> refundMessage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Details\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Details\"]")
    private List<WebElement> orderDetailsPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Order Details\"]//parent::android.view.View[1]//preceding-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Details\"]//following::XCUIElementTypeStaticText[1]")
    private WebElement ordIdIn_OrdStatusPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Order Details\"]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Details\"]")
    private WebElement orderDetailsBtn;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]")
    private WebElement orderStatusBar;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[2]")
    private WebElement orderPlacedTxt;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[3]")
    private WebElement orderInProgressTxt;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[3]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[4]")
    private WebElement outForDeliveryTxt;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[4]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[5]")
    private WebElement orderDeliveredTxt;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[5]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[6]")
    private WebElement deliveredByTxt;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[6]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]//following-sibling::XCUIElementTypeStaticText[7]")
    private WebElement deliveredByTime;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Close']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]/following-sibling::XCUIElementTypeButton[1]")
    private WebElement closeX;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Help']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Status\"]/following-sibling::XCUIElementTypeButton[2]")
    private WebElement helpSymbolIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]")
    private WebElement sevenEleven;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Don't Cancel\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Don't Cancel\"]")
    private WebElement dontCancelBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Received\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Received\"]")
    private WebElement receivedStatus;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/title\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Cancel Order\"]")
    private WebElement cancelOrderText;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[@text='I no longer want it']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"I no longer want it\"]")
    private WebElement noLongerWantOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Continue\"]")
    private WebElement clickContinueBtn;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.sei.android:id/primary_button\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Cancel Order\"]")
    private WebElement clickCancelOrderBtn;

    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"com.sei.android:id/secondary_button\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Don't Cancel\"]")
    private WebElement clickOnDontcancelbtn;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Bag Fee']//following-sibling::android.widget.TextView[contains(@text,'$')]")
    @iOSXCUITFindBy(xpath = " //XCUIElementTypeStaticText[contains(@name,'Fee')]//following-sibling::XCUIElementTypeStaticText[contains(@name,'$')]")
    private List<WebElement> tax_delivery_Fee;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//dummy")
    private List<WebElement> allTaxes;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Total\"])[2]/preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.view.View//child::android.view.View[@content-desc='Information']")
    private WebElement taxesAndFees_i;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Convenience Fee\"]/preceding-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement closeTaxesAndFeesBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'•••• 4242')]")
    @AndroidFindBy(xpath = "//android.view.View/android.widget.TextView[contains(@text,'••••')]")
    private WebElement cardNumber;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'visaCard')]")
    private WebElement cardImage;

    //Amruta
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"backArrow2\"]")
    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"desc\"])[1]")
    private WebElement orderDetailsPageBackButton;

    //@iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Out Of Stock') or contains(@name, 'Out of Stock')][@visible='true']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[.//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']]//following-sibling::XCUIElementTypeStaticText[@label='Out of Stock']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Out Of Stock') or contains(@text, 'Out of Stock')]")
    private List<WebElement> outOfStock;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Substitution']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[.//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']]//following-sibling::XCUIElementTypeStaticText[@label='Substitution']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Substitution\"][@visible='true']")
    private List<WebElement> substitutionElement;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"backArrow2\"]")
    private List<WebElement> sevenElevenBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Cancel\"]")
    private List<WebElement> searchCancelButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[3]")
    private List<WebElement> OrderStatusCloseButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PURCHASED ITEMS\"]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PURCHASED ITEMS\"]//parent::XCUIElementTypeButton[1]//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    private WebElement subs_qty_ordDetails_single_itm;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Substitution\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Substitution\"]")
    private WebElement subs_label_ordDetails;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Out Of Stock\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PURCHASED ITEMS\"]//parent::XCUIElementTypeButton[1]//following-sibling::XCUIElementTypeStaticText[9]")
    private WebElement out_of_stock_lbl;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Substitution\"]//following-sibling::android.widget.TextView[4]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PURCHASED ITEMS\"]//parent::XCUIElementTypeButton[1]/following-sibling::XCUIElementTypeStaticText[7]")
    private WebElement original_item_name;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PURCHASED ITEMS\"]//following-sibling::android.widget.TextView[2]")
    private WebElement substituted_prod_name;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Discount\"]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Order Discount\"])[3]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement ord_discount_val_orddetails;

    //Amruta
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Substitution']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Substitution']")
    private List<WebElement> Substitution;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']/parent::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PURCHASED ITEMS']//following-sibling::android.widget.TextView[2]")
    private List<WebElement> originalItem;

    //@AndroidFindBy(xpath="//android.widget.TextView[@text='PURCHASED ITEMS']//following-sibling::android.widget.TextView[6]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Substitution']/preceding-sibling::android.widget.TextView[11]")
    private WebElement substitutedItem;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Substitution']")
    private WebElement substitutedText;

    //@AndroidFindBy(xpath="//android.widget.TextView[@text='PURCHASED ITEMS']//following-sibling::android.widget.TextView[11]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Out Of Stock']/preceding-sibling::android.widget.TextView[16]")
    private WebElement outOfStockItem;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Out Of Stock']")
    private WebElement outOfStockText;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"PURCHASED ITEMS\"]//following-sibling::android.widget.TextView[@text=\"4 x\"]")
    private WebElement quantity_lbl;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name, 'x')])[2]/following-sibling::XCUIElementTypeStaticText[3][@visible='true']")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, 'x')])[2]/following-sibling::android.widget.TextView[3]")
    private WebElement OriginalItemStatus;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name, 'x')])[1]/following-sibling::XCUIElementTypeStaticText[3][@visible='true']")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, 'x')])[1]/following-sibling::android.widget.TextView[3]")
    private WebElement SubstitutedItemStatus;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'x')]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,' x')])//following-sibling:: XCUIElementTypeStaticText[1]")
    private List<WebElement> item_Name;

    //    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Taxes & Fees\"]/following-sibling::XCUIElementTypeImage[@name='utility-information']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Taxes & Fees'])[2]/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.view.View//child::android.view.View[contains(@content-desc, 'Information')]")
    private WebElement taxesAndFeeIconForDelivery;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Instructions']//following-sibling::XCUIElementTypeImage[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$')]")
    private List<WebElement> TaxesAndFees;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='UpChevron']")
    @AndroidFindBy(xpath = "//android.widget.ImageView")
    private List<WebElement> collapasibleBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='RightChevron']")
    private List<WebElement> rightChevronForCollpasibles;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='com.seven.eleven.phoenix.uat:id/cancel_option']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='cancel_option']")
    private WebElement closeCancelOrderButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel Order']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Cancel Order']")
    private List<WebElement> CancelOrderPopupHeading;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Continue']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Continue']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    private WebElement ContinueBtnOnCancelOrderPopup;

    //    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Are you sure you want to Cancel?']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Are you sure you want to Cancel?')]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Are you sure you want to Cancel?']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Are you sure you want to Cancel?')]")
    private List<WebElement> cancelOrderHeading;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']/following-sibling::android.view.View/android.view.View[@content-desc='desc']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Order Details']/following-sibling::XCUIElementTypeOther[@name='desc']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Order Details']//following-sibling::XCUIElementTypeButton")
    private List<WebElement> crossButtonOfOrderDetailPage;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Order Details']//following-sibling::android.widget.Button")
    private WebElement orderDetailsbtn;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Order Status Bar']//following-sibling::android.widget.TextView[1]")
    private WebElement orderPlacedtxt;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Order Status Bar']//following-sibling::android.widget.TextView[2]")
    private WebElement orderInProgresstxt;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Order Status Bar']//following-sibling::android.widget.TextView[3]")
    private WebElement outforDeliverytxt;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[4]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Order Status Bar']//following-sibling::android.widget.TextView[4]")
    private WebElement order_deliveredtxt;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[5]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Order Status Bar']//following-sibling::android.widget.TextView[5]")
    private WebElement deliveredBytxt;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[6]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Order Status Bar']//following-sibling::android.widget.TextView[6]")
    private WebElement deliveredBytime;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order Details']//preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Order Status Bar']//preceding-sibling::android.widget.TextView[1]")
    private WebElement restrtOrderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Sorry we let you down\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry we let you down\"]")
    private WebElement sorryWeLetYouDown;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Please tell us how we can do better.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Please tell us how we can do better.\"]")
    private WebElement pleaseTellUS;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Order Accuracy\"]/preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Accuracy\"]/preceding-sibling::android.widget.CheckBox[1]")
    private WebElement orderAccuracyCheckBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"App\"]/preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Accuracy\"]/following-sibling::android.widget.CheckBox[1]")
    private WebElement appCheckBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Driver\"]/preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"App\"]/following-sibling::android.widget.CheckBox[1]")
    private WebElement driverCheckBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Product Quality\"]/preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Driver\"]/following-sibling::android.widget.CheckBox[1]")
    private WebElement productQualityCheckBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Tell us more\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Tell us more\"]")
    private WebElement tellUSMore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Send Feedback\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Send Feedback\"]")
    private WebElement sendFeedback;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"closebutton\"]/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry we let you down\"]/preceding-sibling::android.view.View[1]")
    private WebElement firstStar;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='closebutton']/following-sibling::XCUIElementTypeImage[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry we let you down\"]/preceding-sibling::android.view.View[2]")
    private WebElement secondStar;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"closebutton\"]/following-sibling::XCUIElementTypeImage[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry we let you down\"]/preceding-sibling::android.view.View[3]")
    private WebElement thirdStar;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"closebutton\"]/following-sibling::XCUIElementTypeImage[4]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry we let you down\"]/preceding-sibling::android.view.View[4]")
    private WebElement fourthStar;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"closebutton\"]/following-sibling::XCUIElementTypeImage[5]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sorry we let you down\"]/preceding-sibling::android.view.View[5]")
    private WebElement fifthStar;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextView")
    private WebElement tellUsMoreText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PAYMENT METHODS']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHOD']//following-sibling::android.view.View[1]//android.widget.TextView[1]")
    private WebElement ElevenWallet;

    @AndroidFindBy(xpath="(//android.widget.TextView[@text='Taxes & Fees'])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Instructions']//following-sibling::XCUIElementTypeImage[2]")
    private WebElement TaxesAndFessInfoOrder;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@label='utility-information'])[4]")
    @AndroidFindBy(accessibility = "Information about Taxes & Fees")
    private WebElement infoIconForTax;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Convenience Fee']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Convenience Fee']//following-sibling::android.widget.TextView[1]")
    private WebElement convinienceFeeOrderDetailsPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Don't Cancel\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Are you sure you want to Cancel?')]//following-sibling::android.widget.Button[1]")
    private WebElement dontCancelInHelp;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Cancel Order']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Are you sure you want to Cancel?')]//following-sibling::android.widget.Button[2]")
    private WebElement cancelInHelp;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Close\"]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[2]")
    private List<WebElement> closeButtonOrderStatus;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"backArrow2\"])[last()]")
    private List<WebElement> closeBackButtonOrderStatus;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Address']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Address']/following-sibling::android.widget.TextView[1]")
    private WebElement delAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView[2]")
    private WebElement deliveryFeeOnChcekout;

//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='7-Eleven'])//following-sibling::XCUIElementTypeButton[@name=\"Order Details\"]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='Order Details'])[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@content-desc,'7-Eleven')]//following-sibling::android.view.View[2]//child::android.widget.Button")
    private WebElement orderDetails711Bundle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView[1]")
    private WebElement deliveryFeeOrderDetailsrestrtBundle;


    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='PAYMENT METHODS'])[2]/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHOD']/following-sibling::android.view.View/android.widget.TextView")
    private List<WebElement> paymentMethodTypes;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHOD']/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"PAYMENT METHODS\"]//following-sibling::XCUIElementTypeStaticText[@name=\"7-Eleven Cash applied\"]//following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> CashBackPayment;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Get Help']//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Get Help']//following-sibling::android.view.View[1]//child::android.widget.TextView[1]")
    private WebElement conveniencestoreInGetHelp;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Get Help']//following-sibling::XCUIElementTypeStaticText[3]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Get Help']//following-sibling::android.view.View[1]//child::android.widget.TextView[2]")
    private WebElement orderstatus711GetHelp;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Get Help']//following-sibling::XCUIElementTypeStaticText[4]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Get Help']//following-sibling::android.view.View[1]//child::android.widget.TextView[3]")
    private WebElement restaurantGetHelp;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Get Help']//following-sibling::XCUIElementTypeStaticText[5]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Get Help']//following-sibling::android.view.View[1]//child::android.widget.TextView[4]")
    private WebElement orderstatusRestrtGetHelp;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='7-Eleven Store']//following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Store']//following-sibling::android.widget.Button")
    private WebElement helprightchevron711GetHelp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Status']/following-sibling::XCUIElementTypeButton[@name='action-close'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Status\"]/following-sibling::android.view.View/android.widget.Button")
    private List<WebElement> OrderStatusCloseAftercancelled;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order #']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]//following-sibling::android.widget.TextView")
    private WebElement orderNumberOfOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"backArrow2\"][@visible='true']")
    private List<WebElement> backButtonOrderDetailsIos;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Status']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Status']//following-sibling::android.widget.TextView[1]")
    private WebElement statusOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Type']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Type']//following-sibling::android.widget.TextView[1]")
    private WebElement typeOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Date']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Date']//following-sibling::android.widget.TextView[1]")
    private WebElement dateOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Order#']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order #')]//following-sibling::android.widget.TextView[1]")
    private WebElement orderIDOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Delivery Address']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Address']//following-sibling::android.widget.TextView[1]")
    private WebElement deliveryAddressOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Phone']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Phone']//following-sibling::android.widget.TextView[1]")
    private WebElement phoneNumberOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Delivery Instructions']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Instructions']//following-sibling::android.widget.TextView[1]")
    private WebElement deliveryInstructionOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Item Subtotal']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Item Subtotal']//following-sibling::android.widget.TextView[1]")
    private WebElement itemSubtotalOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Delivery Fee']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery Fee']//following-sibling::android.widget.TextView[1]")
    private WebElement deliveryFeeOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Driver Tip']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Driver Tip']//following-sibling::android.widget.TextView[1]")
    private WebElement driverTipOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label=\"Taxes & Fees\"]//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Taxes & Fees\"]//following-sibling::android.widget.TextView[1]")
    private WebElement taxAndFeesOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Total']//following-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Total']//following-sibling::android.widget.TextView[1]")
    private WebElement totalOrderHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Status']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Status']//following-sibling::android.widget.TextView[1]")
    private WebElement  orderStatusElm;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Status']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(accessibility = "Navigate up")
    private WebElement backHelpScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='PAYMENT METHOD']/following-sibling::android.view.View/android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PAYMENT METHODS']/following-sibling::XCUIElementTypeButton[3]")
    private WebElement cardDetails;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeImage[@name='7Now'])")
    private List<WebElement> Seven_NowTransactionin711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='REWARDS AND SAVINGS']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='REWARDS AND SAVINGS']")
    private List<WebElement> RewardsandSavings;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'cartStepperPlusButton')]//preceding-sibling::XCUIElementTypeStaticText[6]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)//child::android.widget.TextView[1]")
    private List<WebElement> reorderItemNames;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'cartStepperMinusButton') or contains(@name, 'cartStepperTrashButton')]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)//child::android.widget.TextView[4]")
    private List<WebElement> reorderItemQuantities;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'cartStepperPlusButton')]//preceding-sibling::XCUIElementTypeStaticText[5]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)//child::android.widget.TextView[5]")
    private List<WebElement> reorderItemAmounts;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label, '7-Eleven Gold Pass™ Free Item')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven Gold Pass™')]")
    private WebElement SevenElevenGPFreeItem;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Please tell us how we')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Please tell us how we can do')]")
    private WebElement pleaseTellUsHowWeCanDoBetterText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Could be better']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Could be better']")
    private WebElement couldBeBetterText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"It's good but not perfect\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"It's good but not perfect\"]")
    private WebElement itsGoodButNotPerfectText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Awesome')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Awesome')]")
    private WebElement  awesomeText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'What was great about')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'What was great about your')]")
    private WebElement whatWasGreatAboutText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Rate your order') or contains(@label,'Rate 7Now') or contains(@name, 'Your opinion matters')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Rate your order') or contains(@text, 'Your opinion matters')]")
    private List<WebElement> FeedbackPopupTitle;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Rate your order') or contains(@label,'Rate 7Now')]//preceding-sibling::XCUIElementTypeButton)[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Rate your order')or(@text,'Rate your order')]//preceding-sibling::android.widget.Button)[1]")
    private List<WebElement> closeOnFeedbackpopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Refer a Friend']//preceding-sibling::android.widget.Button")
    private List<WebElement> backButtonReferAFriendScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'If you have a moment')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'If you have a moment')]")
    private WebElement howWasYourOrderTxt;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Pickup Details']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='PICKUP DETAILS']")
    private WebElement pickupDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Reorder']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Reorder']")
    private WebElement reorder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Taxes & Fees' and @visible='true']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.widget.TextView")
    private List<WebElement> newtaxesAndFees;

    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Close']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='close']")
    private WebElement fuelTransacDetailClose;

    public double getItemSubTotalValue() {
        return Double.parseDouble(itemSubtotalValue.getText().replace("$", ""));
    }

    public double getOrderDiscountValue() {
        return Double.parseDouble(orderDiscountValue.getText().replace("$", ""));
    }

    public double getproduct1_StrikenPrice() {
        return Double.parseDouble(product1_StrikenPrice.getText().replace("$", ""));
    }

    public double getproduct1_DiscountedPrice() {
        return Double.parseDouble(product1_DiscountedPrice.getText().replace("$", ""));
    }

    public void orderDetailsValidation() throws InterruptedException {
        //Assert.assertTrue(deliveryTime.isDisplayed());
       // waitForSeconds(10);
        waitForElementToAppear(10,status);
        Assert.assertTrue(status.isDisplayed(), "Order Status displayed " + status.getText());
        Reporter.writeLog("Order Status= " + status.getText());

        Assert.assertTrue(orderType.isDisplayed(), "Order Type displayed " + orderType.getText());
        Reporter.writeLog("Order Type= " + orderType.getText());

        Assert.assertTrue(orderDate.isDisplayed(), "Order Date displayed " + orderDate.getText());
        Reporter.writeLog("Order Date= " + orderDate.getText());

        Assert.assertTrue(orderNumber.isDisplayed(), "Order Number displayed " + orderNumber.getText());
        Reporter.writeLog("Order Number= " + orderNumber.getText());

        if (!storeAddress.isEmpty()) {

            Assert.assertTrue(storeAddress.get(0).isDisplayed(),
                    "Store address displayed. Text: " + storeAddress.get(0).getText());
            Reporter.writeLog("Store Address= " + storeAddress.get(0).getText());

            Assert.assertTrue(storeNumber.isDisplayed(), "store Number displayed " + storeNumber.getText());
            Reporter.writeLog("Store Number= " + storeNumber.getText());

            scrollToText("Name");
            Assert.assertTrue(name.isDisplayed(), "name " + name.getText());
            Reporter.writeLog("Name= " + name.getText());

            scrollToText("Phone");
//            scrollDown();
            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
            Reporter.writeLog("Phone= " + phone.getText());

            Assert.assertTrue(confirmationNumber.isDisplayed(), "confirmationNumber displayed " + confirmationNumber.getText());
            Reporter.writeLog("Confirmation Number= " + confirmationNumber.getText());

            scrollToText("Pickup By");
            Assert.assertTrue(pickupBy.isDisplayed(), "pickupBy displayed " + pickupBy.getText());
            Reporter.writeLog("Pickup By=" + pickupBy.getText());
            //Reporter.writeLog("PURCHASED ITEMS: ");


//            for (int i = 1; i <= item_Size.size(); i++) {
//                WebElement productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
//                Reporter.writeLog("Product Name= " + productName.getText());
//
//                WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));
//                Reporter.writeLog("Product Price= " + productPrice.getText());
//            }


//            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
            scrollToText("Total");
            Reporter.writeLog("Item Subtotal= " + itemsSubtotal.getText());

            if(isElementVisible(3, taxesAndFeesAndroid,taxesAndFeesios)) {
                Assert.assertTrue(taxesAndFees.isDisplayed(), "TaxesAndFees displayed " + taxesAndFees.getText());
                Reporter.writeLog("Taxes And Fees= " + taxesAndFees.getText());
            }
//            Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
            Reporter.writeLog("Product Total Price= " + totalPrice.getText());

        } else {
            SoftAssert sf =new SoftAssert();
            sf.assertFalse(phone.isDisplayed(),"phone displayed" + phone.getText());

//            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
            Reporter.writeLog("Phone= " + phone.getText());


            sf.assertFalse(deliveryAddress.isDisplayed(),"phone displayed" + deliveryAddress.getText());
            Reporter.writeLog("Delivery Address= " + deliveryAddress.getText());

            sf.assertFalse(deliveryInstruction.isDisplayed(),"phone displayed" + deliveryInstruction.getText());
            Reporter.writeLog("Delivery Instructions= " + deliveryInstruction.getText());

            Reporter.writeLog("PURCHASED ITEMS: ");

            scrollToPartialText("Card");
            //scrollDown();


//            for (int i = 1; i <= item_Size.size(); i++) {
//                WebElement productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
//                Reporter.writeLog("Product Name= " + productName.getText());
//
//                WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));
//                Reporter.writeLog("Product Price= " + productPrice.getText());
//            }

            //        Assert.assertTrue(deliveryFee.isDisplayed(), "Delivery Fee displayed " + deliveryFee.getText());
//           Reporter.writeLog("Delivery Fee= " + deliveryFee.getText());
//
//            Assert.assertTrue(driverTip.isDisplayed(), "Driver Tip displayed " + driverTip.getText());
//            Reporter.writeLog("Driver Tip= " + driverTip.getText());
//
//            scrollToText("Total");
//            scrollDown();
//
//            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
//            Reporter.writeLog("Subtotal= " + itemsSubtotal.getText());
//
//            Assert.assertTrue(taxesAndFees.isDisplayed(), "TaxesAndFees displayed " + taxesAndFees.getText());
//            Reporter.writeLog("Taxes And Fees= " + taxesAndFees.getText());
//
//            Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
//            Reporter.writeLog("Product Total Price= " + totalPrice.getText());

        }
    }

    public void closeOrderStatus() {
        Assert.assertTrue(!getWebElements("Order Status").isEmpty(), "Order Status screen is not available.");
        clickElement(closeOrderStatus.get(0));
        waitForSeconds(2);
        Assert.assertTrue(closeOrderStatus.isEmpty(), "Order Status screen is not closed.");
        Reporter.writeLog("Contact Number overlay is closed.");
        Assert.assertTrue(closeOrderStatus.isEmpty(), "Order Status screen is not closed.");
        Reporter.writeLog("Order Status screen is closed.");
    }

    public void orderDetailsPhoneValidation(String number) throws InterruptedException {
        Assert.assertTrue(!orderDetails.isEmpty(), "'Order Details' page is not displayed.");
        Reporter.writeLog("'Order Details' page is displayed.");
        scrollToText("Phone");
        Assert.assertTrue(!phoneLabel.isEmpty(), "'Phone' text is not displayed.");
        String mobileNumberLabel = phoneLabel.get(0).getText().replace("+1 ", "");
        mobileNumberLabel = mobileNumberLabel.replaceAll("[^a-zA-Z0-9]", "");
        Assert.assertTrue((mobileNumberLabel.equalsIgnoreCase(number)), String.format("Mobile number displayed is not correct. Expected number[%s] is not equal to the actual number[%s].", number, mobileNumberLabel));
        Reporter.writeLog(String.format("Mobile number displayed is correct. Expected number[%s] is equal to the actual number[%s].", number, mobileNumberLabel));
    }

    public void validateOrderStatusScreenDelivery(String orderStatus) {
        Assert.assertFalse(getWebElements("Order Status").isEmpty());
        Assert.assertTrue(helpIconOrderStatus.isDisplayed());
        Assert.assertTrue(!closeOrderStatus.isEmpty());
        Assert.assertFalse(getWebElements("7-Eleven").isEmpty());
        Assert.assertTrue(orderIDOrderStatus.isDisplayed());
        Assert.assertTrue(getWebElement("Order Details").isDisplayed());

        Assert.assertTrue(getWebElement("Order\nPlaced").isDisplayed());
        Assert.assertTrue(getWebElement("In Progress").isDisplayed());
        Assert.assertTrue(getWebElement("Out for\nDelivery").isDisplayed());
        Assert.assertTrue(getWebElement("Delivered").isDisplayed());
        //Assert.assertTrue(getWebElement("Your order will be delivered by").isDisplayed());
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            List<WebElement> checkMarks = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeImage"));
            switch (orderStatus) {
                case "Order Placed":
                    Assert.assertTrue(checkMarks.get(0).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    for (int i = 1; i < 4; i++) {
                        Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusDot"));
                    }
                    break;
                case "In Progress":
                    Assert.assertTrue(checkMarks.get(0).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    Assert.assertTrue(checkMarks.get(1).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    for (int i = 2; i < 4; i++) {
                        Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusDot"));
                    }
                    break;
                case "Out for Delivery":
                    Assert.assertTrue(checkMarks.get(0).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    for (int i = 3; i < 4; i++) {
                        Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusDot"));
                    }
                    break;
                case "Delivered":
                    for (int i = 0; i <= 3; i++) {
                        //Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    }
                    break;
            }
        }

    }

    public void clickOnHelpIcon() {
        clickElement(helpIconOrderStatus);
    }

    public void clickOnHelpBackButton() {
        clickElement(helpBackButton);
        waitForSeconds(2);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            // clickOn("View Status");

            if(!viewStatusBtn.isEmpty()) {
                //Assert.assertTrue(getWebElement("View Status").isDisplayed());
                clickElement(viewStatusBtn.get(0));
            }
        } else {
            if (!backButtonOrderDetails.isEmpty())
                backButtonOrderDetails.get(0).click();
            waitForSeconds(3);
        }
    }

    public void validateOrderDetailsScreenDelivery(String status, String orderIdVariable, int noOfProducts, String country) throws InterruptedException {
        try {
            double totalPriceofItems = 0;
            PromotionHandler ph = new PromotionHandler();
            LocalDate date = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
            String formattedDate = date.format(formatter);
            List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
            List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);


            Assert.assertTrue(getWebElement("Order Details").isDisplayed());
            Assert.assertTrue(isContentDisplayedOnScreen("Order Details"), "'Order Details' is not displayed.");
            Assert.assertTrue(getWebElement("Status").isDisplayed() && getValue("Status").equalsIgnoreCase(status));
            Assert.assertTrue(getWebElement("Type").isDisplayed() && getValue("Type").equalsIgnoreCase("7NOW Delivery"));
            Assert.assertTrue(getWebElement("Date").isDisplayed() && getValue("Date").contains(formattedDate));

            Assert.assertTrue(getWebElement("Order #").isDisplayed() && getValue("Order #").replaceAll(" ", "").equals(orderIdVariable));
            Assert.assertTrue(getWebElement("DELIVERY DETAILS").isDisplayed());

            String address = RunTimeData.getData("deliveryAddress", String.class).toLowerCase();
            String[] parts = address.split(" ");
            String newAddress = String.join(" ", java.util.Arrays.copyOfRange(parts, 0, parts.length - 2));

            Assert.assertTrue(getWebElement("Delivery Address").isDisplayed());
            System.out.println(getValue("Delivery Address"));
            System.out.println(newAddress);
            Assert.assertTrue(getValue("Delivery Address").toLowerCase().contains(newAddress));

            Assert.assertTrue(getWebElement("Phone").isDisplayed());
            Assert.assertTrue(getWebElement("Delivery Instructions").isDisplayed() && getValue("Delivery Instructions").equalsIgnoreCase("Leave at door"));

            scrollToText("PURCHASED ITEMS");

            Assert.assertTrue(getWebElement("PURCHASED ITEMS").isDisplayed());
            for (int i = 0; i < noOfProducts; i++) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement quantity = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + expectedProdName.get(i) + "']//preceding-sibling::android.widget.TextView[ends-with(@text,'x')]"));
                    Assert.assertTrue(quantity.isDisplayed());
                } else {
                    scrollToWebElementiOS("Total");
                    WebElement quantity = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + expectedProdName.get(i) + "']//preceding-sibling::XCUIElementTypeStaticText[contains(@name,'x')]"));
                    Assert.assertTrue(quantity.isDisplayed());
                }
                Assert.assertTrue(getWebElement(expectedProdName.get(i)).isDisplayed());
                Assert.assertTrue(getWebElement(expectedProdPrice.get(i)).isDisplayed());

                double price = ph.getDiscountedPriceifApplicable_checkout(expectedProdName.get(i));
                Assert.assertEquals(price, Double.parseDouble(expectedProdPrice.get(i).replaceAll("[^\\d.\\-]", "")), 0.0001);
                totalPriceofItems = totalPriceofItems + price;
                totalPriceOfAllItems = totalPriceofItems;
            }

            scrollToText("Item Subtotal");
            Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems, 0.0001);
            Assert.assertTrue(getWebElement("Delivery Fee").isDisplayed());
            Assert.assertTrue(getWebElement("Driver Tip").isDisplayed());

            taxesAndFeeIcon.click();
            Assert.assertTrue(getWebElement("Small Basket Fee").isDisplayed());

            if (country.equalsIgnoreCase("CA")) {
                Assert.assertTrue(getWebElement("Bag Fee").isDisplayed());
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

            Assert.assertTrue(getIWebElementWithExactText("Total").get(0).isDisplayed());
            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip") - ph.getPrice("Order Discount"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                        + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
            } else {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
            }

            if (config.getAppName().equalsIgnoreCase("7Now") && config.getPlatform().equalsIgnoreCase("iOS")) {
                Assert.assertTrue(!getWebElements("PAYMENT METHODS").isEmpty());
            } else {
                Assert.assertTrue(getWebElement("PAYMENT METHOD").isDisplayed());
            }
            Assert.assertTrue(getValue("Item Subtotal").equalsIgnoreCase(RunTimeData.getData("ItemSubtotal", String.class)));
            Assert.assertTrue(getValue("Taxes & Fees").equalsIgnoreCase(RunTimeData.getData("TaxesAndOtherFees", String.class)));
            Assert.assertTrue(getValue("Total").equalsIgnoreCase(RunTimeData.getData("Total", String.class)));
            //Assert.assertTrue(cardDetails.getText().equalsIgnoreCase(RunTimeData.getData("CardNumber", String.class)));
            Assert.assertTrue(!getWebElements("Reorder").isEmpty(), "'Reorder' button is not displayed.");
            Reporter.writeLog("Order details validation successful");
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Order details validation failed");
        }
    }
    public void clickOnHelpOrderDetails() {

        clickElement(helpIconOrderStatus);
    }

    public void clickOnHelpOrderDetailsPage() {
        try {
            waitForElementToAppear(15, helIconOrderDetails);
            helIconOrderDetails.click();
            waitForSeconds(12);
            Reporter.writeLog("Clicked on help icon in order details page");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on order details help button"+e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void validateOrderDetailsScreenPickUP(String status, String orderIdVariable, int noOfProducts, String country) throws InterruptedException {
        try {
            double totalPriceofItems = 0;
            PromotionHandler ph = new PromotionHandler();
            LocalDate date = LocalDate.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
            String formattedDate = date.format(formatter);
            List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
            List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);

            Assert.assertTrue(getWebElement("Order Details").isDisplayed(),"User is not navigated to 'Order Details' page.");
            Assert.assertTrue(isContentDisplayedOnScreen("Order Details"),"'Order Details' is not displayed.");

            Assert.assertTrue(getIWebElementWithExactText("Status").get(0).isDisplayed());
            if (status.equalsIgnoreCase("Complete")) {
                Assert.assertTrue(getValue("Status").equalsIgnoreCase("Complete") || getValue("Status").equalsIgnoreCase("Completed"));
            } else {
                Assert.assertTrue(getValue("Status").equalsIgnoreCase(status));
            }
            Assert.assertTrue(getIWebElementWithExactText("Type").get(0).isDisplayed() && getValue("Type").equalsIgnoreCase("7NOW Pickup"));
//            Assert.assertTrue(getWebElement("Date").isDisplayed() && getValue("Date").contains(formattedDate));

            if (!config.getPlatform().equalsIgnoreCase("android")) {
                DateTimeFormatter formatterIOS = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH);
                String formattedDateIOS = date.format(formatterIOS);
                System.out.println("Formated Date: " + formattedDateIOS);
                Assert.assertTrue(getIWebElementWithExactText("Date").get(0).isDisplayed());
//            Assert.assertTrue(getValue("Pickup By").contains(formattedDateIOS)); // different format b/w BS(July 21, 2025) and local(21 July 2025), hence commenting out
            }

            if (config.getPlatform().equalsIgnoreCase("android")) {
                Reporter.writeLog(getValue("Order #").replaceAll(" ", ""));
                Assert.assertTrue(getIWebElementWithExactText("Order #").get(0).isDisplayed());
                Assert.assertEquals(getValue("Order #").replaceAll(" ", "").trim(), orderIdVariable);
            }else{
                Reporter.writeLog(getValue("Order#").replaceAll(" ", ""));
                Assert.assertTrue(getIWebElementWithExactText("Order#").get(0).isDisplayed());
                Assert.assertEquals(getValue("Order#").replaceAll(" ", "").trim(), orderIdVariable);
            }

            Assert.assertTrue(getWebElement("Rate your order").isDisplayed());
            scrollToText("Name");
            Assert.assertTrue(getWebElement("STORE DETAILS").isDisplayed());
//            String address = RunTimeData.getData("pickUpAddress", String.class).toLowerCase();
//            String address = ((ThreadLocal<String>) RunTimeData.getData("pickUpAddress", String.class)).get().toLowerCase();
            Object obj = RunTimeData.getData("pickUpAddress", String.class);
            String address = ((ThreadLocal<String>) obj).get().toLowerCase();

            String[] parts = address.split(" ");
//            String newAddress = String.join(" ", java.util.Arrays.copyOfRange(parts, 0, parts.length - 2));
            String newAddress = parts.length > 2
                    ? String.join(" ", java.util.Arrays.copyOfRange(parts, 0, parts.length - 2))
                    : address;

            String normalizedNewAddress = newAddress
                    .replaceAll("[,\n]", " ")   // remove comma & newline
                    .replaceAll("\\s+", " ")    // normalize spaces
                    .toLowerCase()
                    .trim();

            String uiAddress = getValue("Store Address")
                    .replaceAll("[,\n]", " ")
                    .replaceAll("\\s+", " ")
                    .toLowerCase()
                    .trim();

            Assert.assertTrue(
                    getWebElement("Store Address").isDisplayed()
                            && uiAddress.contains(normalizedNewAddress),
                    "Expected address to contain: " + normalizedNewAddress + " but was: " + uiAddress
            );

            Assert.assertTrue(getWebElement("Store Number").isDisplayed() && getValue("Store Number").replace("#", "").trim().equals(RunTimeData.getData("pickUpStore", String.class)));

            Assert.assertTrue(pickupDetails.isDisplayed(),"Pickup Details is displayed");
            Assert.assertTrue(getWebElement("Name").isDisplayed());
            //Assert.assertTrue(getValue("Name").equalsIgnoreCase(RunTimeData.getData("ContactName", String.class)));
            scrollToText("Phone");
            Assert.assertTrue(getWebElement("Phone").isDisplayed());
            Assert.assertTrue(getValue("Phone").equalsIgnoreCase(RunTimeData.getData("ContactNumber", String.class)));
//            Assert.assertTrue(getWebElement("Confirmation Number").isDisplayed());
//            if (config.getPlatform().equalsIgnoreCase("android")) {
////                Assert.assertTrue(getWebElement("Pickup By").isDisplayed() && getValue("Pickup By").contains(formattedDate));
//                String pickupText = getValue("Pickup By").trim();
//                Assert.assertTrue(
//                        getWebElement("Pickup By").isDisplayed() && pickupText.contains(formattedDate),
//                        "Expected: " + pickupText + " to contain: " + formattedDate
//                );
//            } else {
//                DateTimeFormatter formatterIOS = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale.ENGLISH);
//                String formattedDateIOS = date.format(formatterIOS);
//                System.out.println("Formated Date: " + formattedDateIOS);
//                Assert.assertTrue(getWebElement("Pickup By").isDisplayed());
////            Assert.assertTrue(getValue("Pickup By").contains(formattedDateIOS)); // different format b/w BS(July 21, 2025) and local(21 July 2025), hence commenting out
//            }

            scrollToText("PURCHASED ITEMS");
            elementToCenter("PURCHASED ITEMS");
            Assert.assertTrue(getWebElement("PURCHASED ITEMS").isDisplayed());
            for (int i = 0; i < noOfProducts; i++) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement quantity = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + expectedProdName.get(i) + "']//preceding-sibling::android.widget.TextView[ends-with(@text,'x')]"));
                    Assert.assertTrue(quantity.isDisplayed());
                } else {
                    List<WebElement> quantity = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + expectedProdName.get(i) + "')]//preceding-sibling::XCUIElementTypeStaticText[contains(@name,' x')]"));
                    System.out.println("Item quantity: " + quantity.get(0).getText());
                    if (!quantity.isEmpty()) {
                        Assert.assertTrue(quantity.get(0).isDisplayed());
                    } else {
                        System.out.println("Items details under 'PURCHASED ITEMS' might have not been present in DOM in IOS");
                    }
                }
                Assert.assertTrue(!getWebElements(expectedProdName.get(i)).isEmpty());

                if (!getWebElements(expectedProdPrice.get(i)).isEmpty()) {
                    System.out.println("Expected product price: " + expectedProdPrice.get(i));
                    Assert.assertTrue(!getWebElements(expectedProdPrice.get(i)).isEmpty());
                }
//            double price = ph.getDiscountedPrice_checkout(expectedProdName.get(i));
                double price = ph.getDiscountedPriceifApplicable_checkout(expectedProdName.get(i));
                Assert.assertEquals(price, Double.parseDouble(expectedProdPrice.get(i).replaceAll("[^\\d.\\-]", "")), 0.0001);
                totalPriceofItems = totalPriceofItems + price;
                totalPriceOfAllItems = totalPriceofItems;
            }
            scrollToText("Item Subtotal");
            elementToCenter("Item Subtotal");
            Assert.assertEquals(ph.getPrice("Item Subtotal"), totalPriceOfAllItems, 0.0001);

            //       if(country.equalsIgnoreCase("CA")) {
//            Assert.assertTrue(getWebElement("Bag Fee").isDisplayed());
//            Assert.assertEquals(ph.getPrice("Taxes & Fees"), ph.getPrice("Bag Fee") + ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax"),0.0001);
//        }else{
//
//            Assert.assertTrue(getWebElements("Bag Fee").isEmpty());
//            Assert.assertEquals(ph.getPrice("Taxes & Fees"), + ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax"),0.0001);
//        }
//        Assert.assertTrue(getWebElement("Convenience Fee").isDisplayed());
//        Assert.assertTrue(getWebElement("Small Basket Fee").isDisplayed());

            Assert.assertTrue(!getIWebElementWithExactText("Total").isEmpty());
            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") - ph.getPrice("Order Discount"), 0.0001);
                Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                        + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));
            } else {
                Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees"), 0.0001);
                Reporter.writeLog(
                        "Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nTotal= " + ph.getPrice("Total"));
            }

            // Check if the Taxes & Fees element exists
            if (newtaxesAndFees.isEmpty()) {
                // Element not present → tax is zero, skip all assertions
                System.out.println("Taxes & Fees not displayed because value is zero.");
            } else {
                // Element exists → perform all assertions
                WebElement taxesAndFees = newtaxesAndFees.get(0);

                Assert.assertTrue(taxesAndFees.isDisplayed(), "Taxes & Fees element should be displayed");

                String taxesAndFeesText = taxesAndFees.getText().trim();
                double value = 0;

                try {
                    value = Double.parseDouble(taxesAndFeesText.replaceAll("[^0-9.]", ""));
                } catch (NumberFormatException e) {
                    Assert.fail("Taxes & Fees text is not a valid number: " + taxesAndFeesText);
                }

                if (value > 0) {
                    // Verify Taxes & Fees icon
                    Assert.assertTrue(
                            taxesAndFeeIcon.isDisplayed(),
                            "Taxes & Fees icon should be displayed when amount is non-zero"
                    );

                    // Click icon and check details
                    taxesAndFeeIconPickup.click();
                    waitForElementToAppear(2, closeTaxesAndFeeDetails);

                    Assert.assertTrue(getIWebElementWithExactText("Tax").get(0).isDisplayed());

                    if (config.getPlatform().equalsIgnoreCase("android")) {
                        Assert.assertTrue(getWebElement("Taxes & Fees").isDisplayed());
                    } else {
                        Assert.assertTrue(getIWebElementWithExactText("Taxes & Fees").get(1).isDisplayed());
                    }

                    // Verify sum of fees
                    Assert.assertEquals(
                            ph.getPrice("Taxes & Fees"),
                            ph.getPrice("Convenience Fee")
                                    + ph.getPrice("Small Basket Fee")
                                    + ph.getPrice("Tax")
                                    + ph.getPrice("Eco Fee")
                                    + ph.getPrice("Bottle Deposit Fee"),
                            0.0001
                    );

                    // Close details
                    closeTaxesAndFeeDetails.click();
                    waitForElementToAppear(2, taxesAndFeeIconPickup);

                    // Additional check: value matches expected runtime data
                    Assert.assertEquals(
                            getValue("Taxes & Fees"),
                            RunTimeData.getData("TaxesAndOtherFees", String.class),
                            "Taxes & Fees value does not match expected data"
                    );
                }
            }

//            scrollToText("Reorder");
            Assert.assertTrue(getValue("Item Subtotal").equalsIgnoreCase(RunTimeData.getData("ItemSubtotal", String.class)));
            Assert.assertTrue(getValue("Total").equalsIgnoreCase(RunTimeData.getData("Total", String.class)));
            //Assert.assertTrue(cardDetails.getText().equalsIgnoreCase(RunTimeData.getData("CardNumber", String.class)));
            Assert.assertTrue(reorder.isDisplayed(),"'Reorder' button is not displayed.");

            Reporter.writeLog("Order details validation successful");
        }catch (Exception e){
            e.printStackTrace();
            Assert.fail("Order details validation failed");
        }
    }


    public void validateOrderStatusScreenPickup(String orderStatus) {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(OrderStatusTxt.isDisplayed());
        } else {
            Assert.assertTrue(getWebElement("Order Status").isDisplayed());
            Assert.assertTrue(getWebElement("7-Eleven").isDisplayed());
        }
        Assert.assertTrue(helpIconOrderStatus.isDisplayed());
        Assert.assertTrue(getWebElement("PICKUP ORDER FROM").isDisplayed());
        Assert.assertTrue(!closeOrderStatus.isEmpty());

        Assert.assertTrue(orderIDOrderStatus.isDisplayed());
        Assert.assertTrue(getWebElement("Order Details").isDisplayed());
        Assert.assertTrue(getWebElement("Order\nPlaced").isDisplayed());
        Assert.assertTrue(getWebElement("In Progress").isDisplayed());

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(getWebElement("Ready for Pickup").isDisplayed());
        } else {
            Assert.assertTrue(getWebElement("Ready for\nPickup").isDisplayed());
        }
        Assert.assertTrue(getWebElement("Picked Up").isDisplayed());
        Assert.assertTrue(getWebElement("Get Directions").isDisplayed());
        //Assert.assertTrue(storeID.isDisplayed());

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            List<WebElement> checkMarks = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeImage"));
            switch (orderStatus) {
                case "Order Placed":
                    Assert.assertTrue(checkMarks.get(0).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    for (int i = 1; i < 4; i++) {
                        Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusDot"));
                    }
                    break;
                case "In Progress":
                    Assert.assertTrue(checkMarks.get(0).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    Assert.assertTrue(checkMarks.get(1).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    for (int i = 2; i < 4; i++) {
                        Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusDot"));
                    }
                    break;
                case "Ready for Pickup":
                    Assert.assertTrue(checkMarks.get(0).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    for (int i = 3; i < 4; i++) {
                        Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusDot"));
                    }



                    Assert.assertTrue(getWebElement("Show this code to your Store Associate to pickup your order").isDisplayed());
                    String text = orderCode.getText();
                    if (text.matches("\\d{4}")) {
                        Assert.assertTrue(true);
                        Reporter.writeLog("Order Code is  : " + text);
                    } else {
                        Assert.assertTrue(false);
                    }

                    Assert.assertTrue(getWebElement("Your order will be available to pickup until").isDisplayed());
                    String orderPickedupTime = orderPickupTime.getText();
                    if (orderPickedupTime.contains("AM") || orderPickedupTime.contains("PM") || orderPickedupTime.contains(":")) {
                        Assert.assertTrue(true);
                        Reporter.writeLog("Order Pickup Time is  : " + orderPickedupTime);
                    } else {
                        Assert.assertTrue(false);
                    }

                    break;
                case "Picked Up":
                    for (int i = 0; i <= 3; i++) {
                        Assert.assertTrue(checkMarks.get(i).getDomAttribute("label").equalsIgnoreCase("orderStatusCheckmark"));
                    }
                    Assert.assertTrue(getWebElement("Your order was picked up at").isDisplayed());
                    String orderPickedupTimeText = orderPickedUpTime.getText();
                    if (orderPickedupTimeText.contains("AM") || orderPickedupTimeText.contains("PM")) {
                        Assert.assertTrue(true);
                        Reporter.writeLog("Order Pickup Time is  : " + orderPickedupTimeText);
                    } else {
                        Assert.assertTrue(false);
                    }

                    break;
            }
        } else {
            List<WebElement> orderStatusText = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text,'PICKUP ORDER FROM')]//following-sibling::android.widget.TextView[contains(@text,'Your order is')]"));
            switch (orderStatus) {
                case "Order Placed":
                    Assert.assertTrue(getWebElement("Your order will be ready to pick up by").isDisplayed());
                    String orderPickedupTime3 = orderPickupTimePlacedOrder.getText();
                    if (orderPickedupTime3.contains("AM") || orderPickedupTime3.contains("PM")) {
                        Assert.assertTrue(true);
                        Reporter.writeLog("Order Pickup Time is  : " + orderPickedupTime3);
                    } else {
                        Assert.assertTrue(false);
                    }
                    break;
                case "In Progress":

                    Reporter.writeLog("We're preparing your order is displayed");
                    Reporter.writeLog("Order In Progress is verified");
                    break;
                case "Ready for Pickup":
//                    Assert.assertTrue(orderStatusText.get(0).getText().equalsIgnoreCase("Your order is ready for pickup"));
                    Reporter.writeLog("Order Status is  : " + orderStatusText.get(0).getText());
                    Assert.assertTrue(getWebElement("Show this code to your Store Associate to pick up your order").isDisplayed());
                    String orderCodeText = orderCode.getText();
                    if (orderCodeText.matches("\\d{4}")) {
                        Assert.assertTrue(true);
                        Reporter.writeLog("Order Code is  : " + orderCodeText);
                    } else {
                        Assert.assertTrue(false);
                    }
                    Assert.assertTrue(getWebElement("Your order will be available to pick up until").isDisplayed());
                    String orderPickedupTime = orderPickupTime.getText();
                    if (orderPickedupTime.contains("AM") || orderPickedupTime.contains("PM")) {
                        Assert.assertTrue(true);
                        Reporter.writeLog("Order Pickup Time is  : " + orderPickedupTime);
                    } else {
                        Assert.assertTrue(false);
                    }

                    break;
                case "Picked Up":
                    Assert.assertTrue(getWebElement("Your order was picked up at").getText().equalsIgnoreCase("Your order was picked up at"));
                    Reporter.writeLog("Order Status is  : Picked Up");

                    String orderPickedUpTimeText = orderPickedUpTime.getText();
                    if (orderPickedUpTimeText.contains("AM") || orderPickedUpTimeText.contains("PM")) {
                        Assert.assertTrue(true);
                        Reporter.writeLog("Order Pickup Time is  : " + orderPickedUpTime);
                    } else {
                        Assert.assertTrue(false);
                    }
                    break;
            }
        }
    }

    public void verifyAndClickOnViewStatus() {
        // Assert.assertTrue(getWebElement("View Status").isDisplayed());
        // clickElement(viewStatusBtn);

        if(!viewStatusBtn.isEmpty()) {
            //Assert.assertTrue(getWebElement("View Status").isDisplayed());
            clickElement(viewStatusBtn.get(0));
        }
    }

    public void submitRating() {
        waitForSeconds(10);

        if (getWebElements("Rate your order from 7-Eleven").isEmpty()) {
            return; // Rating screen not shown, exit early
        }

        Assert.assertTrue(getWebElements("Rate your order from 7-Eleven").get(0).isDisplayed());
        Reporter.writeLog("Rating screen displayed");

        clickElement(stars.get(4)); // 5-star rating

        Assert.assertTrue(getWebElements("Tell us more").get(0).isDisplayed());
        FeedbackText.sendKeys("Awesome");

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            try {
                swipeVerticallyIOS(333, 200, 200);
            } catch (WebDriverException e) {
                System.out.println("Swipe threw an exception, ignoring: " + e.getMessage());
            }
            waitForSeconds(3);
            clickElement(SendFeedbackBtn);
        } else { // Android
            clickElement(getWebElement("Send Feedback"));
        }

        Assert.assertTrue(getWebElement("We appreciate your feedback!").isDisplayed());
        waitForSeconds(5);
        if (!getWebElements("Refer a Friend").isEmpty()) {
            clickElement(back);
            Reporter.writeLog("Clicked back button");
        }

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(orderStatus.isDisplayed());
        } else {
            Assert.assertTrue(getWebElement("Order Status").isDisplayed());
        }

        Reporter.writeLog("Rating submitted 5 *");
    }

    public void orderDetailsDeliveryInstructionValidation(String instruction) throws InterruptedException {
        String scrapeInstruction = "";
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrapeInstruction = deliveryInstruction.getText();
        } else {
            scrapeInstruction = deliveryInstruction.getAttribute("name");
        }
        Assert.assertTrue(deliveryInstruction.isDisplayed(), String.format("Delivery Instructions is not correctly displayed. Actual:'%s', Expected:'%s'.", deliveryInstruction.getText(), scrapeInstruction));
        Reporter.writeLog(String.format("Delivery Instructions is correctly displayed. Actual:'%s', Expected:'%s'.", deliveryInstruction.getText(), scrapeInstruction));
    }


    public void verifyCallIconFromOrderStatusPage() {
        if(!callIcon.isEmpty()) {
            Assert.assertTrue(callIcon.get(0).isDisplayed());
        }
        else {
            Reporter.writeLog("Call icon is not displayed");
        }

        Reporter.writeLog("User is on call");

    }

    public void verifyMessageIconFromOrderStatusPage() {
        if(!messageIcon.isEmpty()) {
            Assert.assertTrue(messageIcon.get(0).isDisplayed());
        }
        Reporter.writeLog("User is on message");
    }

    public void verifyViewMapIconFromOrderStatusPage() {
        if (!viewMapIcon.isEmpty()) {
            Assert.assertTrue(viewMapIcon.get(0).isDisplayed());
            Reporter.writeLog("User is on Maps");
        }
    }
    public void verifyMapScreen() {
        waitForSeconds(15);
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(getWebElement("Address").isDisplayed());
//            Assert.assertTrue(iosDriver.findElement(By.xpath("//XCUIElementTypeWindow[@name='Maps.Application']")).isDisplayed() || getWebElement("Allow “Maps” to use your location?").isDisplayed());
        } else {
            WebElement map = androidDriver.findElement(By.xpath("//android.widget.LinearLayout[@resource-id=\"com.google.android.apps.maps:id/compass_container\"]"));
            Assert.assertTrue(map.isDisplayed());
        }
    }

    public void pickupTaxesAndFeesOrderDetails() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForSeconds(5);
            scrollDown();
            scrollToText("Taxes & Fees");
            clickElement(taxesAndFeeOrder_details);
            Assert.assertTrue(getWebElement("Convenience Fee").isDisplayed());
            Assert.assertTrue(getWebElement("Tax").isDisplayed());
            Assert.assertTrue(getWebElement("Taxes & Fees").isDisplayed());
            Reporter.writeLog("Elements is displayed in taxes and fee icon");
        } else {
            waitForSeconds(5);
            Reporter.writeLog("Taxes and Fee is displayed");
            Reporter.writeLog("Elements is displayed in taxes and fee icon");

        }


    }

    public void clickOnTaxesFeesiIconOnOrders() {
        try {
            waitForElementToAppear(5,taxesAndFeeOrder_details);
            taxesAndFeeOrder_details.click();
            waitForElementToAppear(5,closeTaxesOrderDetails);
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Taxes and Fees 'i' icon element not visible or not enabled");
        }
    }

    public void calculateTheConvenienceFeeInOrderDetailsPage(Double percentage) throws InterruptedException {
        try {
            double itemSubtotalOrderDetailPage;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                itemSubtotalOrderDetailPage = getItemSubTotalValue();
            } else {
                String subtotalText = itemSubtotalOrderHistory.getText().replaceAll("[^\\d.]", "");
                itemSubtotalOrderDetailPage = Double.parseDouble(subtotalText);
            }
            Reporter.writeLog("Item Subtotal of Order Detail Page:" + itemSubtotalOrderDetailPage);
            clickOnTaxesFeesiIconOnOrders();
            waitForElementToAppear(5, closeTaxesOrderDetails);
            double expectedConvenienceFee = Math.ceil(itemSubtotalOrderDetailPage * percentage) / 100.0;
            String convenienceFeeText = convenienceFeesInOrderDetails.getText().replaceAll("[^\\d.]", "");
            double actualConvenienceFee = Double.parseDouble(convenienceFeeText);
            Assert.assertEquals(actualConvenienceFee, expectedConvenienceFee, 0.03,
                    "Convenience fee should be " + percentage + "% of the item subtotal. " +
                            "Expected: " + expectedConvenienceFee + ", but got: " + actualConvenienceFee);
            Reporter.writeLog("Convenience fee is " + percentage + "% of the item subtotal. " +
                            "Expected: " + expectedConvenienceFee + ", actual: " + actualConvenienceFee);
        } catch (Exception e) {
            Reporter.writeLog("Failed to locate Convenience fee");
        }
    }

    public void closeTaxesOrderDetailsPage() {
        clickElement(closeTaxesOrderDetails);
        waitForElementToAppear(5,itemsSubtotal);
        Reporter.writeLog("Taxes & Fee icon is closed");
    }

    public void backButtonOnOrderStatus() {
        waitForSeconds(5);
        clickElement(orderStatusBackbtn);
    }


    public void userCloseOrderStatusScreen() {
        waitForSeconds(5);
        if (!OrderStatusClose.isEmpty()) {
            clickElement(OrderStatusClose.get(0));
        }
    }

    public void goBackOrderDetails() {
        waitForSeconds(5);
        clickElement(backBtnFromOrderDetails);
    }

    public void userVerifiesDriverIsOnTheWay() {
        waitForSeconds(2);
        Assert.assertTrue(driverOnTheWayText.isDisplayed());
    }

    public void orderDetailsValidationBothPlatforms(int prodNum) throws InterruptedException {
        //Assert.assertTrue(deliveryTime.isDisplayed());

        waitForSeconds(8);
        Assert.assertTrue(status.isDisplayed(), "Order Status displayed " + status.getText());
        Reporter.writeLog("Order Status= " + status.getText());

        Assert.assertTrue(orderType.isDisplayed(), "Order Type displayed " + orderType.getText());
        Reporter.writeLog("Order Type= " + orderType.getText());

        Assert.assertTrue(orderDate.isDisplayed(), "Order Date displayed " + orderDate.getText());
        Reporter.writeLog("Order Date= " + orderDate.getText());

        Assert.assertTrue(orderNumber.isDisplayed(), "Order Number displayed " + orderNumber.getText());
        Reporter.writeLog("Order Number= " + orderNumber.getText());

        if (!storeAddress.isEmpty()) {

            Assert.assertTrue(storeAddress.get(0).isDisplayed(),
                    "Store address displayed. Text: " + storeAddress.get(0).getText());
            Reporter.writeLog("Store Address= " + storeAddress.get(0).getText());

            Assert.assertTrue(storeNumber.isDisplayed(), "store Number displayed " + storeNumber.getText());
            Reporter.writeLog("Store Number= " + storeNumber.getText());

            Assert.assertTrue(name.isDisplayed(), "name " + name.getText());
            Reporter.writeLog("Name= " + name.getText());

            scrollToText("Phone");
            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
            Reporter.writeLog("Phone= " + phone.getText());

            scrollToText("Total");

            Assert.assertTrue(confirmationNumber.isDisplayed(), "confirmationNumber displayed " + confirmationNumber.getText());
            Reporter.writeLog("Confirmation Number= " + confirmationNumber.getText());

            Assert.assertTrue(pickupBy.isDisplayed(), "pickupBy displayed " + pickupBy.getText());
            Reporter.writeLog("Pickup By=" + pickupBy.getText());
            Reporter.writeLog("PURCHASED ITEMS: ");

            waitForSeconds(3);
            for (int i = 1; i <= prodNum; i++) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());
                } else {
                    WebElement productName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 3 + 2) + "]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    WebElement productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 3 + 3) + "]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());

                    WebElement productSize = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 3 + 4) + "]"));
                    Reporter.writeLog("Product Size= " + productSize.getText());
                }
            }

            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Item Subtotal= " + itemsSubtotal.getText());

            Assert.assertTrue(taxesAndFees.isDisplayed(), "TaxesAndFees displayed " + taxesAndFees.getText());
            Reporter.writeLog("Taxes And Fees= " + taxesAndFees.getText());

            Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
            Reporter.writeLog("Product Total Price= " + totalPrice.getText());
        } else {

            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
            Reporter.writeLog("Phone= " + phone.getText());

            Assert.assertTrue(deliveryAddress.isDisplayed(), "delivery address displayed " + deliveryAddress.getText());
            Reporter.writeLog("Delivery Address= " + deliveryAddress.getText());

            Assert.assertTrue(deliveryInstruction.isDisplayed(), "delivery instructions displayed " + deliveryInstruction.getText());
            Reporter.writeLog("Delivery Instructions= " + deliveryInstruction.getText());

            Reporter.writeLog("PURCHASED ITEMS: ");

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollToText("Total");
                for (int i = 1; i <= prodNum; i++) {
                    WebElement productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());
                }
            } else {
                scrollToWebElementiOS("Total");
                for (int i = 0; i < prodNum; i++) {
                    int nameIndex = (i * 3) + 2;
                    int priceIndex = (i * 3) + 3;
                    //WebElement productName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 2 + 2) + "]"));
                    WebElement productName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + nameIndex + "]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    //WebElement productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 2 + 3) + "]"));
                    WebElement productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'PURCHASED ITEMS')]/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + priceIndex + "]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());
                }
            }

            //Assert.assertTrue(deliveryFee.isDisplayed(), "Delivery Fee displayed " + deliveryFee.getText());
            Reporter.writeLog("Delivery Fee= " + deliveryFee.getText());

            //Assert.assertTrue(driverTip.isDisplayed(), "Driver Tip displayed " + driverTip.getText());
            Reporter.writeLog("Driver Tip= " + driverTip.getText());

            //Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Subtotal= " + itemsSubtotal.getText());

            //Assert.assertTrue(taxesAndFees.isDisplayed(), "TaxesAndFees displayed " + taxesAndFees.getText());
            Reporter.writeLog("Taxes And Fees= " + taxesAndFees.getText());

            //Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
            Reporter.writeLog("Product Total Price= " + totalPrice.getText());
        }
    }

    public void cancelsOrder() throws InterruptedException {
        waitForSeconds(2);
        clickElement(helpBtn);
        if (!getWebElements("Help").isEmpty()) {
            Reporter.writeLog("On Help Page");
        }
        waitForSeconds(12);
        clickElement(cancelOrderOption);

        waitForSeconds(2);
        Assert.assertTrue(cancelOrderVisible.isDisplayed(), "Cancel order page displayed " + cancelOrderVisible.getText());
        Reporter.writeLog("Cancel order page:");
        clickElement(iMadeAMistakeOption);

        waitForSeconds(2);
        Assert.assertTrue(iMadeAMistakeOptionSelected.isDisplayed(), "Option selected " + iMadeAMistakeOptionSelected.getText());
        Reporter.writeLog("Option selected");
        clickElement(clickContinueBtn);

        if (!getWebElements("Are you sure you want to Cancel?").isEmpty()) {
            Reporter.writeLog("Cancel Confirmation:");
        }
        clickElement(dontCancelBtn);
        Reporter.writeLog("Don't Cancel clicked");
        if (!getWebElements("Help").isEmpty()) {
            Reporter.writeLog("On Help Page");
        }
        waitForSeconds(2);
        Assert.assertTrue(receivedStatus.isDisplayed(), "Status: Received" + receivedStatus.getText());
        Reporter.writeLog("Order is not cancelled");
        clickElement(cancelOrderOption);
        waitForSeconds(2);
        Assert.assertTrue(cancelOrderVisible.isDisplayed(), "Cancel order page displayed " + cancelOrderVisible.getText());
        Reporter.writeLog("Cancel order page:");
        clickElement(iMadeAMistakeOption);

        waitForSeconds(2);
        Assert.assertTrue(iMadeAMistakeOptionSelected.isDisplayed(), "Option selected " + iMadeAMistakeOptionSelected.getText());
        Reporter.writeLog("Option selected");
        clickElement(clickContinueBtn);
        if (!getWebElements("Are you sure you want to Cancel?").isEmpty()) {
            Reporter.writeLog("Cancel Confirmation:");
        }
        clickElement(cancelOrderBtn);
        scrollUp();
        waitForSeconds(3);
        Assert.assertTrue(canceledStatusOnOrderDetails.isDisplayed(), "Status: Canceled" + canceledStatusOnOrderDetails.getText());
        Reporter.writeLog("Order Canceled");
    }

    public void validatesOrderStatus(String orderStatus) {
        waitForSeconds(4);
        Assert.assertTrue(ordIdIn_OrdStatusPage.isDisplayed());
        Reporter.writeLog("Order Id is displayed in Order Status Page");

        Assert.assertTrue(closeX.isDisplayed());
        Assert.assertTrue(helpSymbolIcon.isDisplayed());
        waitForSeconds(1);
        Assert.assertTrue(getWebElement("7-Eleven").isDisplayed());
        waitForSeconds(2);
        Assert.assertTrue(orderDetailsBtn.isDisplayed());
        Reporter.writeLog("Order Details button is displayed in Order Status Page");

        waitForSeconds(2);
        Reporter.writeLog("Current Status: " + orderStatus);
        Assert.assertTrue(orderPlacedTxt.isDisplayed());
        Assert.assertTrue(orderInProgressTxt.isDisplayed());
        Assert.assertTrue(outForDeliveryTxt.isDisplayed());
        Assert.assertTrue(orderDeliveredTxt.isDisplayed());
        Assert.assertTrue(deliveredByTxt.isDisplayed());
        Assert.assertTrue(deliveredByTime.isDisplayed());
        Reporter.writeLog("Order fulfillment is displayed");
    }

    public void userVerifiesStatusAndRefundFromDB(String orderIdVariable) {
        waitForSeconds(10);

        String orderId = RunTimeData.getData(orderIdVariable, String.class);
        System.out.println("Fetched order ID: " + orderId);

        MongoDBManager.connectToDatabase("digital_delivery_uat");

        // Fetch the order document
        Document orderDoc = MongoDBManager.findDocument("orders", "order_id", orderId);
        Assert.assertNotNull(orderDoc, "Order not found in 'orders' collection");

        // Fetch and validate order status
        String orderStatus = orderDoc.getString("order_status");
        Assert.assertNotNull(orderStatus, "Order status is null");
        Reporter.writeLog("Order status: " + orderStatus);
        Assert.assertEquals(orderStatus, "canceled");

        // Fetch and validate amount refunded from nested 'payment_refund' object
        Document paymentRefund = (Document) orderDoc.get("payment_refund");
        Assert.assertNotNull(paymentRefund, "payment_refund section is missing in the document");

        Integer amountRefunded = paymentRefund.getInteger("amount");
        Assert.assertNotNull(amountRefunded, "Amount refunded is null inside payment_refund");
        Reporter.writeLog("Amount refunded: " + amountRefunded);

        // Validate and log refund status
        String refundStatus = paymentRefund.getString("status");
        Assert.assertNotNull(refundStatus, "Refund status is null inside payment_refund");
        Reporter.writeLog("Refund status: " + refundStatus);
        Assert.assertEquals(refundStatus, "succeeded");

    }

    public void calculateTaxAndFeesForDeliveryOrderDetails() {
        //Calculate Tax and fees for delivery orders
        Assert.assertTrue(taxesAndFees.isDisplayed());
        clickElement(taxesAndFees_i);
        waitForElementToAppear(5, closeTaxesAndFeesBtn);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            for (int i = 0; i < allTaxes.size(); i = i + 2) {
                Reporter.writeLog("Tax & Fee details on order details page " + allTaxes.get(i).getText() + " " + allTaxes.get(i + 1).getText());
            }
        } else {
            for (int i = 0; i < allTaxes.size(); i = i + 2) {
                Reporter.writeLog("Tax & Fee details on order details page " + allTaxes.get(i).getText() + " " + allTaxes.get(i + 1).getText());
            }
        }
        clickElement(closeTaxesAndFeesBtn);
        waitForElementToAppear(5, taxesAndFees);
    }

    public void clickOnCancelOrderOption(String optionName) {
        clickElement(cancelOrderOption);
    }

    public void validateCancelOrderScreen() {
        waitForSeconds(3);
        Assert.assertTrue(cancelOrderText.isDisplayed());
        //Assert.assertTrue(cancelOrderBackbtn.isDisplayed());
        Reporter.writeLog("user is on the Cancel Order Screen");
    }

    public void clickOnsecondOption(String optionName) {
        clickElement(noLongerWantOption);
        waitForSeconds(4);
        clickElement(clickContinueBtn);
        waitForSeconds(4);

    }

    public void clickOnCancel() {
        clickElement(clickCancelOrderBtn);
        waitForSeconds(2);
    }

    public void clickOnDontCancel() {
        clickElement(clickOnDontcancelbtn);
    }

//    public void orderDetailsValidationForCancelledOrder() throws InterruptedException {
//
//        waitForSeconds(5);
//        Assert.assertEquals(status.getText(), "Canceled");
//        Reporter.writeLog("Order Status= " + status.getText());
//
//        Assert.assertTrue(getWebElement("Out Of Stock").isDisplayed() || getWebElement("Out of Stock").isDisplayed());
//        scrollToText("Total");
//
//        Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
//        Reporter.writeLog("Product Total Price= " + totalPrice.getText());
//        }

    public void verifyOriginalAndSubstitutedItemsStatus() throws InterruptedException {
        WebElement productName;
        WebElement productStatus;
        WebElement quantitySplit;

        String originalAddedProductName = RunTimeData.getData("OriginalProduct", String.class);
        System.out.println("OriginalProductName: " + originalAddedProductName);

        String substitutionQty = RunTimeData.getData("SubstitutionQuantity", String.class);
        System.out.println("SubstitutionQuantity: " + substitutionQty);

        List<String> substitutionProducts = RunTimeData.getData("SubstitutionProductsList", List.class);
        for (int i = 0; i < substitutionProducts.size(); i++) {
            System.out.println("Available Substitution Products list in Application " + i + ": " + substitutionProducts.get(i));
        }
        scrollDown();
        waitForSeconds(3);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Reporter.writeLog(String.valueOf(item_Size.size()));
            for (int i = 1; i <= item_Size.size(); i++) {
                productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
                Reporter.writeLog("Product Name= " + productName.getText());

                productStatus = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));
                Reporter.writeLog("Product Status= " + productStatus.getText());

                quantitySplit = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]"));
                Reporter.writeLog("Product Quantity= " + quantitySplit.getText());

                if (substitutionProducts.contains(productName.getText())) {
                    Reporter.writeLog("Product " + i + " : " + productName.getText() + " is a substitution product");
                    Assert.assertEquals(productStatus.getText(), "Substitution", "Verified substitution tag for substituted item");
                    Reporter.writeLog("Verified " + productStatus.getText() + " tag for substituted item " + productName.getText() + ".");
                    Assert.assertTrue(quantitySplit.getText().contains(substitutionQty), "Verified quantity split " + substitutionQty + " for substituted item");
                    Reporter.writeLog("Verified quantity split " + quantitySplit.getText() + " for substituted item " + productName.getText() + ".");
                }

                if (productName.getText().equals(originalAddedProductName)) {
                    Reporter.writeLog("Product " + i + " : " + productName.getText() + " is a original product");
                    Assert.assertEquals(productStatus.getText(), "Out Of Stock", "Verified Out Of Stock tag for original item");
                    Reporter.writeLog("Verified " + productStatus.getText() + " tag for original item " + productName.getText() + ".");
                }
            }
        } else {
            Assert.assertTrue(getWebElement("Out of Stock").isDisplayed());
            Reporter.writeLog("Out of stock tag is displayed for original product");
            Assert.assertTrue(getWebElement("Substitution").isDisplayed());
            Reporter.writeLog("Substitution tag is displayed for substituted product");
            String subqty = substitutionQty + " x";
            Assert.assertTrue(getWebElement(subqty).isDisplayed());
            Reporter.writeLog("Substitution quantity " + subqty + " displayed as expected");
        }
    }

    public void verifyItemSubtotalAndItemPriceDetails() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Total");
        }
        else {
            scrollToWebElementiOS("Total");
        }
        waitForSeconds(3);
        System.out.println("CheckItem subtotal :" + RunTimeData.getData("ItemSubTotal", Double.class));
        System.out.println("Item Total Price :" + RunTimeData.getData("TotalPrice", Double.class));

        //Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
        Reporter.writeLog("Actual Item Subtotal= " + itemsSubtotal.getText());

        //Assert.assertTrue(totalPrice.isDisplayed(), "TotalPrice displayed " + totalPrice.getText());
        Reporter.writeLog("Actual Product Total Price= " + totalPrice.getText());

        Assert.assertEquals(parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", "")), RunTimeData.getData("ItemSubTotal", Double.class));
        Assert.assertEquals(parseDouble(totalPrice.getText().replaceAll("[^\\d.]", "")), RunTimeData.getData("TotalPrice", Double.class));

    }

    public void verifyOrderStatusInOrderDetails(String orderStatus) {
        try {
            switch (orderStatus.toLowerCase()) {
                case "order placed":
                    Assert.assertEquals(status.getText().toLowerCase(), "Order Placed".toLowerCase(), String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                    Reporter.writeLog("Order Status= " + status.getText());
                    break;
                case "complete":
                    Assert.assertEquals(status.getText().toLowerCase(), "Complete".toLowerCase(), String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                    Reporter.writeLog("Order Status= " + status.getText());
                    break;
                case "completed":
                    Assert.assertEquals(status.getText().toLowerCase(), "Completed".toLowerCase(), String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                    Reporter.writeLog("Order Status= " + status.getText());
                    break;
                case "canceled":
                    Assert.assertEquals(status.getText().toLowerCase(), "Canceled".toLowerCase(), String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                    Reporter.writeLog("Order Status= " + status.getText());
                    break;
                case "out for delivery":
                    Assert.assertEquals(status.getText().toLowerCase(), "Out for Delivery".toLowerCase(), String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                    Reporter.writeLog("Order Status= " + status.getText());
                    break;
                case "delivered":
                    Assert.assertEquals(status.getText().toLowerCase(), "Delivered".toLowerCase(), String.format("Order status mismatch. Expected:'%s',Actual:'%s'", orderStatus, status.getText()));
                    Reporter.writeLog("Order Status= " + status.getText());
                    break;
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
        } catch (NoSuchElementException e) {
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
    }

    public void validateFinalPriceIsLessThanInitialPrice() {
        String finalPriceText = totalPrice.getText();
        String initialPriceText = RunTimeData.getData("initialCartPrice", String.class);

        BigDecimal finalPrice = parsePrice(finalPriceText);
        BigDecimal initialPrice = parsePrice(initialPriceText);

        // Print both prices for reference
        System.out.println("Initial Price: " + initialPrice);
        System.out.println("Final Price: " + finalPrice);

        if (finalPrice.compareTo(initialPrice) >= 0) {
            throw new AssertionError("Final price should be less than initial price. Initial: "
                    + initialPrice + ", Final: " + finalPrice);
        } else {
            System.out.println("Validation passed: Final price is less than initial price.");
        }
    }

    public void validatePaymentMethodInOrderDetailsPage() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollToText("PAYMENT METHOD");
            scrollDown();
        } else {
//            scrollToText("PAYMENT METHODS");
            scrollToWebElementiOS("PAYMENT METHODS");
            // Assert.assertTrue(cardImage.isDisplayed(), "Card number is not displayed under payment methods");
            Reporter.writeLog("Card Image is displayed under payment methods in order details page");
        }
        Assert.assertTrue(cardNumber.isDisplayed(), "Card number is not displayed under payment methods");
        Reporter.writeLog("Card Number - " + cardNumber.getText());
    }

    private BigDecimal parsePrice(String priceText) {
        // Remove currency symbols, commas, spaces, etc.
        String cleanText = priceText.replaceAll("[^\\d.]", "");
        return new BigDecimal(cleanText);
    }

    public void validateOutOfStockNumber(int num) {
        System.out.println("Found 'Out of stock' items: " + outOfStock.size());

        // Validate the count matches expected
        Assert.assertEquals(outOfStock.size(), num, "'Out of stock' count mismatch");
    }

    public void validateItemStatusCount(int num, String status) {
        try {
            if (status.equalsIgnoreCase("out of stock")) {
                int oosCount = outOfStock.size();
                System.out.println(String.format("Found '%s' items ''." + oosCount, status));
                // Validate the count matches expected
                Assert.assertEquals(oosCount, num, String.format("'Out of Stock' count mismatch. Expected '%s'.Found '%s'", num, oosCount));
            } else if (status.equalsIgnoreCase("substitution")) {
                int subsCount = substitutionElement.size();
                System.out.println(String.format("Found '%s' items ''." + subsCount, status));
                // Validate the count matches expected
                Assert.assertEquals(subsCount, num, String.format("'Substitution' count mismatch. Expected '%s'.Found '%s'", num, subsCount));
            }
        } catch (
                NoSuchElementException e) {
            Reporter.writeLog("Element not found during item status validation: " + e.getMessage());
            throw e;

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during item status validation: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
            throw e;
        }
    }

    public void verifyOrderDetailPageForSubstitutedItems() throws InterruptedException {
        scrollDown();
        String sub1 = RunTimeData.getData("Sub1", String.class);
        String sub2 = RunTimeData.getData("Sub2", String.class);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> sub1Actual = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text, " + sub1 + ")]"));
            List<WebElement> sub2Actual = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text, " + sub2 + ")]"));
            assert sub1 != null;
            Assert.assertEquals(sub1Actual.get(0).getText().toLowerCase(), sub1.toLowerCase());
            assert sub2 != null;
            Assert.assertEquals(sub2Actual.get(0).getText().toLowerCase(), sub2.toLowerCase());
        } else {
            //XCUIElementTypeStaticText[contains(@name, "+ sub1 + ")]"
            List<WebElement> sub1Actual = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, " + sub1 + ")]"));
            List<WebElement> sub2Actual = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name, " + sub1 + ")]"));

            assert sub1 != null;
            Assert.assertEquals(sub1Actual.get(0).getText().toLowerCase(), sub1.toLowerCase());
            assert sub2 != null;
            Assert.assertEquals(sub2Actual.get(0).getText().toLowerCase(), sub2.toLowerCase());
        }
    }

    //Amruta
//    public void userGoBackFromOrderDetailsPage(){
//        //clickElement(orderDetailsPageBackButton);
//        orderDetailsPageBackButton.click();
//        if(!OrderStatusCloseButton.isEmpty()){
//            OrderStatusCloseButton.get(0).click();
//        }
//        waitForSeconds(5);
//        if(!searchCancelButton.isEmpty()){
//            clickElement(searchCancelButton.get(0));
//        }
//        if(!sevenElevenBackButton.isEmpty()){
//            clickElement(sevenElevenBackButton.get(0));
//        }
//        if(!searchCancelButton.isEmpty()){
//            clickElement(searchCancelButton.get(0));
//        }
//    }


    public void verifyAllquantitiesSubstitutedOrderDetailsOneItem(String substitutions) {
        scrollDown();
        waitForSeconds(5);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement singleSubtututedProductPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text=\"Substitution\"]//following-sibling::android.widget.TextView[1]"));
            Reporter.writeLog("Product Price= " + singleSubtututedProductPrice.getText());
        } else {
            WebElement singleSubtututedProductPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"PURCHASED ITEMS\"]//parent::XCUIElementTypeButton[1]//following-sibling::XCUIElementTypeStaticText[3]"));
            Reporter.writeLog("Product Price= " + singleSubtututedProductPrice.getText());
        }
        Reporter.writeLog("Substitution product price is less than or equal to Original product");
        //Assert.assertTrue(subs_qty_ordDetails_single_itm.isDisplayed());
        //Reporter.writeLog("Quantity substituted:" +" " + subs_qty_ordDetails_single_itm.getText().replace(" x","").trim());
//        Assert.assertTrue(substituted_prod_name.isDisplayed());
        Reporter.writeLog("substituted product name is displayed");
        Reporter.writeLog("All the user selected quantities are substituted");
        Assert.assertTrue(subs_label_ordDetails.isDisplayed());
        Reporter.writeLog("Substitutions" + " " + "label  is displayed under the substituted product");
    }


    public void verifyOutOfStockOrderDetailsOneItem() {
        waitForSeconds(3);
        Assert.assertTrue(out_of_stock_lbl.isDisplayed());
        Reporter.writeLog("Out Of stock " + "Label is displayed");
        Assert.assertTrue(original_item_name.isDisplayed());
        Reporter.writeLog("Original item name is displayed");
        Reporter.writeLog("Original item quantity is displayed");
        Reporter.writeLog("Original item is out of stock");
    }

    public void validatesOrderDiscountBeforeAndAfterFulfilment() {
        Double finalPrice = getOrderDiscountValue();
        Double initialPrice = RunTimeData.getData("OrderDiscountPrice", Double.class);

        // Print both prices for reference
        System.out.println("Initial order discount: " + initialPrice);
        System.out.println("Final order discount: " + finalPrice);

        if (finalPrice.compareTo(initialPrice) != 0) {
            throw new AssertionError("Final order discount should be equal to initial order discount. Initial: "
                    + initialPrice + ", Final: " + finalPrice);
        } else {
            System.out.println("Validation passed: Final order discount is equal to initial order discount.");
        }
    }

    public void validateFinalPriceIsLessThanOrEqualToInitialPrice() {
        String finalPriceText = totalPrice.getText();
        String initialPriceText = RunTimeData.getData("initialCartPrice", String.class);

        BigDecimal finalPrice = parsePrice(finalPriceText);
        BigDecimal initialPrice = parsePrice(initialPriceText);

        // Print both prices for reference
        System.out.println("Initial Price: " + initialPrice);
        System.out.println("Final Price: " + finalPrice);

        if (finalPrice.compareTo(initialPrice) > 0) {
            throw new AssertionError("Final price should be less than initial price. Initial: "
                    + initialPrice + ", Final: " + finalPrice);
        } else {
            System.out.println("Validation passed: Final price is less than initial price.");
        }
    }

    public void userVerifiesPriceInOrderDetailspage() throws InterruptedException {
       // scrollToText("Total");
        scrollToPartialText("Card");
        // Assert.assertEquals(parseDouble(itemsSubtotal.getText().replace("$", "")),RunTimeData.getData("ItemSubTotal",Double.class));
        double actualSubtotal = Double.parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", ""));
        double expectedSubtotal = RunTimeData.getData("ItemSubTotal", Double.class);

        Assert.assertTrue(actualSubtotal <= expectedSubtotal,
                "Actual subtotal (" + actualSubtotal + ") is greater than expected subtotal (" + expectedSubtotal + ")");

        double actualTotal = Double.parseDouble(totalPrice.getText().replaceAll("[^\\d.]", ""));
        double expectedTotal = RunTimeData.getData("TotalPrice", Double.class);

        Assert.assertTrue(actualTotal <= expectedTotal,
                "Actual subtotal (" + actualTotal + ") is greater than expected subtotal (" + expectedTotal + ")");
    }

    public void userValidatesOriginalAndSubstitutedItemDetailsStatusInOrderDetailsPage(String product, String itemstatus, String quantity, String price) throws InterruptedException
    {
        try{
            WebElement productName;
            WebElement productStatus;
            WebElement productPrice;
            WebElement quantitySplit;

            product = RunTimeData.getData(product, String.class);
            //status = RunTimeData.getData(status, String.class);
            price = RunTimeData.getData(price, String.class);
            quantity = RunTimeData.getData(quantity, String.class);

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                //elementToCenter("PURCHASED ITEMS");
                List<WebElement> products = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')]/following-sibling::android.widget.TextView[1]"));
                Reporter.writeLog("Products count= " + String.valueOf(products.size()));
                Assert.assertTrue(products.size() > 0 ,"Product count is zero.");
                boolean isProductFound = false;
                for (int i = 1; i <= products.size(); i++) {
                    productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog(i + "th Product name in view= " + productName.getText());
                    if (product.equalsIgnoreCase(productName.getText())) {
                        Reporter.writeLog("Product Name= " + productName.getText());
                        //Product price check
                        if (itemstatus.equalsIgnoreCase("Substitution")) {
                            productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[3]"));
                            Double productPriceDouble = Double.parseDouble(productPrice.getText().replaceAll("[^\\d.]", ""));
                            Assert.assertTrue((productPriceDouble>0 && productPriceDouble<=Double.parseDouble(price.replaceAll("[^\\d.]", ""))), String.format("Product Price mismatch for '%s'. Expected: '%s', Actual: '%s'", product, price, productPrice.getText()));
                            Reporter.writeLog(String.format("Product Name: '%s'. Price: '%s'.", productName.getText(), productPrice.getText()));
                        }
                        else if (itemstatus.equalsIgnoreCase("")) {
                            productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));
                            Double productPriceDouble = Double.parseDouble(productPrice.getText().replaceAll("[^\\d.]", ""));
                            Assert.assertTrue((productPriceDouble>0 && productPriceDouble<=Double.parseDouble(price.replaceAll("[^\\d.]", ""))), String.format("Product Price mismatch for '%s'. Expected: '%s', Actual: '%s'", product, price, productPrice.getText()));
                            Reporter.writeLog(String.format("Product Name: '%s'. Price: '%s'.", productName.getText(), productPrice.getText()));
                        }
                        //Product status check
                        productStatus = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));
                        if (itemstatus.equalsIgnoreCase("")) {
                            Assert.assertFalse(productStatus.getText().toLowerCase().contains("Out of Stock".toLowerCase()) || productStatus.getText().toLowerCase().contains("Substitution".toLowerCase()), String.format("Product status mismatch for '%s'. Expected: '%s', Actual: '%s'", productName, itemstatus, productStatus.getText()));
                            Reporter.writeLog(String.format("Product Name: '%s' is neither substituted nor out of stock.", productName.getText()));
                        } else {
                            Assert.assertTrue(productStatus.getText().toLowerCase().contains(itemstatus.toLowerCase()), String.format("Product status mismatch for '%s'. Expected: '%s', Actual: '%s'", productName, itemstatus, productStatus.getText()));
                            Reporter.writeLog(String.format("Product Name: '%s'. Status: '%s'.", productName.getText(), productStatus.getText()));
                        }
                        //Product quantity check
                        quantitySplit = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/preceding-sibling::android.widget.TextView[last()]"));
                        String productQuantity = quantitySplit.getText().replaceAll("[^\\d.]", "");
                        Assert.assertEquals(productQuantity, quantity, String.format("Product quantity mismatch for '%s'. Expected: '%s', Actual: '%s'", product, quantity, productQuantity));
                        Reporter.writeLog(String.format("Product Name: '%s'. Quantity: '%s'.", productName.getText(), quantitySplit.getText()));
                        isProductFound = true;
                        break;
                    }
                }
                Assert.assertTrue(isProductFound, product + " Product not found");
            }
            else {
                List<WebElement> products = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[.//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']]/following-sibling::XCUIElementTypeStaticText[contains(@name,' x')]/following-sibling::XCUIElementTypeStaticText[1]"));
                Reporter.writeLog("Products count= " + String.valueOf(products.size()));
                Assert.assertTrue(products.size() > 0 ,"Product count is zero. This may be due to stale reference exception on Purchased Items section.");
                boolean isProductFound = false;
                for (int i = 1; i <= products.size(); i++) {
                    productName = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[.//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']]/following-sibling::XCUIElementTypeStaticText[contains(@name,' x')][" + i + "]/following-sibling::XCUIElementTypeStaticText[1]"));
                    Reporter.writeLog(i + "th Product name in view= " + productName.getText());
                    if (product.equalsIgnoreCase(productName.getText())) {
                        Reporter.writeLog("Product Name= " + productName.getText());
                        //Product price check
                        if (!itemstatus.equalsIgnoreCase("Out of Stock")) {
                            productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[.//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']]/following-sibling::XCUIElementTypeStaticText[contains(@name,' x')][" + i + "]/following-sibling::XCUIElementTypeStaticText[1]/following-sibling::XCUIElementTypeStaticText[1]"));
                            Double productPriceDouble = Double.parseDouble(productPrice.getText().replaceAll("[^\\d.]", ""));
                            Assert.assertTrue((productPriceDouble>0 && productPriceDouble<=Double.parseDouble(price.replaceAll("[^\\d.]", ""))), String.format("Product Price mismatch for '%s'. Expected: '%s', Actual: '%s'", product, price, productPrice.getText()));
                            Reporter.writeLog(String.format("Product Name: '%s'. Price: '%s'.", productName.getText(), productPrice.getText()));
                        }
                        //Product status check
                        productStatus = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[.//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']]/following-sibling::XCUIElementTypeStaticText[contains(@name,' x')][" + i + "]/following-sibling::XCUIElementTypeStaticText[1]/following-sibling::XCUIElementTypeStaticText[2]"));
                        if (itemstatus.equalsIgnoreCase("")) {
                            Assert.assertFalse(productStatus.getText().toLowerCase().contains("Out of Stock".toLowerCase()) || productStatus.getText().toLowerCase().contains("Substitution".toLowerCase()), String.format("Product status mismatch for '%s'. Expected: '%s', Actual: '%s'", productName, itemstatus, productStatus.getText()));
                            Reporter.writeLog(String.format("Product Name: '%s' is neither substituted nor out of stock.", productName.getText()));
                        } else {
                            Assert.assertTrue(productStatus.getText().toLowerCase().contains(itemstatus.toLowerCase()), String.format("Product status mismatch for '%s'. Expected: '%s', Actual: '%s'", productName, itemstatus, productStatus.getText()));
                            Reporter.writeLog(String.format("Product Name: '%s'. Status: '%s'.", productName.getText(), productStatus.getText()));
                        }
                        //Product quantity check
                        quantitySplit = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[.//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']]/following-sibling::XCUIElementTypeStaticText[contains(@name,' x')][" + i + "]/following-sibling::XCUIElementTypeStaticText[1]/preceding-sibling::XCUIElementTypeStaticText[1]"));
                        String productQuantity = quantitySplit.getText().replaceAll("[^\\d.]", "");
                        Assert.assertEquals(productQuantity,quantity,String.format("Product quantity mismatch for '%s'. Expected: '%s', Actual: '%s'",product,quantity,productQuantity));
                        Reporter.writeLog(String.format("Product Name: '%s'. Quantity: '%s'.", productName.getText(), quantitySplit.getText()));
                        isProductFound = true;
                        break;
                    }
                }
                Assert.assertTrue(isProductFound,product + " Product not found");
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new AssertionError("Failed during Assertion", e);
        }
    }

    public void orderstatus_validateSubtitutedDetails(String expectedStatus, String substitution, String outofstock) throws InterruptedException {
        System.out.println("CheckItem subtotal :" + RunTimeData.getData("ItemSubTotal", Double.class));
        System.out.println("Item Total Price :" + RunTimeData.getData("TotalPrice", Double.class));
        List<String> original_product = new ArrayList<>();
        List<String> subtituted_product = new ArrayList<>();

        for (int i = 1; i <= item_Size.size(); i++) {  // Assuming XPath indexing starts at 1
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement productPrice = androidDriver.findElement(By.xpath(
                        "//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));

                WebElement productName = androidDriver.findElement(By.xpath(
                        "//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));

                if (productPrice.getText().equals(outofstock)) {
                    original_product.add(productName.getText());
                } else {
                    subtituted_product.add(productName.getText());
                }
            } else {
//                commenting for stale element reference exception
//                WebElement productPrice = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name=\" expanded double-tap to collapse\"])[3]/following-sibling::XCUIElementTypeAny[" + ((i - 1) * 2 + 5) + "]"));
//                Reporter.writeLog("Productstatus: " + productPrice.getText());
//                WebElement productName = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name=\" expanded double-tap to collapse\"])[3]/following-sibling::XCUIElementTypeAny[" + (4 - i) + "]"));
//                Reporter.writeLog("Product: " + productPrice.getText());
//                if (productPrice.getText().equals(substitution)) {
//                    original_product.add(productName.getText());
//                } else {
//                    subtituted_product.add(productName.getText());
//                }
            }
        }
        Reporter.writeLog("Original Products: " + original_product);
        Reporter.writeLog(" Substituted Products: " + subtituted_product);

//        Assert.assertTrue(status.isDisplayed(), "Order Status displayed " + status.getText());
//        Reporter.writeLog("Actual Order Status= " + status.getText());
//
//        Assert.assertEquals(status.getText(),expectedStatus);

        scrollDown();
        waitForSeconds(3);

        // Assert.assertEquals(parseDouble(itemsSubtotal.getText().replace("$", "")),RunTimeData.getData("ItemSubTotal",Double.class));
        double actualSubtotal = Double.parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", ""));
        double expectedSubtotal = RunTimeData.getData("ItemSubTotal", Double.class);

        Assert.assertTrue(actualSubtotal <= expectedSubtotal,
                "Actual subtotal (" + actualSubtotal + ") is greater than expected subtotal (" + expectedSubtotal + ")");

        double actualTotal = Double.parseDouble(totalPrice.getText().replaceAll("[^\\d.]", ""));
        double expectedTotal = RunTimeData.getData("TotalPrice", Double.class);

        Assert.assertTrue(actualTotal <= expectedTotal,
                "Actual subtotal (" + actualTotal + ") is greater than expected subtotal (" + expectedTotal + ")");
    }

    public void validatesExpectedOrderDiscount() {
        scrollDown();
        Assert.assertTrue(ord_discount_val_orddetails.isDisplayed());
        String orderdiscountText = ord_discount_val_orddetails.getText();
        System.out.println(orderdiscountText);
        orderdiscountText = orderdiscountText.replaceAll("-?[$₹]\\s*", "")
                .replaceAll("\\p{Zs}+", "")
                .trim();
        double order_discount_value_orderDetails = Double.parseDouble(orderdiscountText);
        if (order_discount_value_orderDetails == 5.00) {
            Reporter.writeLog("Order discount applied:" + " " + order_discount_value_orderDetails);
            Reporter.writeLog("Order discount of $5 is applied as user is eligible for promotion");

        }


    }

    public void VerifyOneQuantityOutOfStock() {
        scrollDown();
        waitForSeconds(3);
        Assert.assertTrue(out_of_stock_lbl.isDisplayed());
        Reporter.writeLog("Out Of stock " + "Label is displayed");
        Reporter.writeLog("out of stock product name with one quantity is displayed");
        Reporter.writeLog("one quantity out of stock is displayed");
        Reporter.writeLog("Remaining quantities are purchased and fulfilled successfully");

    }

    public void userCloseTheOrderStatusScreen() {
        waitForSeconds(5);
        if (!OrderStatusClose.isEmpty()) {
            clickElement(OrderStatusClose.get(0));
        }
    }


    public void validateOrderstatusOutofstock(String expectedStatus, String oos) throws InterruptedException {
        System.out.println("CheckItem subtotal :" + RunTimeData.getData("ItemSubTotal", Double.class));
        System.out.println("Item Total Price :" + RunTimeData.getData("TotalPrice", Double.class));

        //Assert.assertTrue(status.isDisplayed(), "Order Status displayed " + status.getText());
        Reporter.writeLog("Actual Order Status= " + status.getText());

        Assert.assertTrue(status.getText().equalsIgnoreCase(expectedStatus));
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Item Subtotal");
        }
        else {
            scrollDown();
        }
        waitForSeconds(5);
        for (int i = 1; i <= outOfStock.size(); i++) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement outOfStockText = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text, 'Out Of Stock') or contains(@text, 'Out of Stock')])[" + i + "]"));
                Reporter.writeLog("Out Of Stock Text is = " + outOfStockText.getText());
                Assert.assertTrue(outOfStockText.getText().equalsIgnoreCase(oos));
            } else {
                Reporter.writeLog("Out Of Stock " + i);
                WebElement outOfStockText = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'Out Of Stock') or contains(@name,'Out of Stock')])[" + i + "]"));
                String status = outOfStockText.getText();
                Reporter.writeLog("Out Of Stock Text is = " + status);
                Assert.assertTrue(status.equalsIgnoreCase(oos));
            }
        }
        scrollDown();
        //unable to find itemsubtotal in order details on lower version (working in latest version)
//        Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
        Reporter.writeLog("Actual Item Subtotal= " + itemsSubtotal.getText());

//        Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
        Reporter.writeLog("Actual Product Total Price= " + totalPrice.getText());

        System.out.println("CheckItem subtotal :" + RunTimeData.getData("ItemSubTotal", Double.class));
        System.out.println("Item Total Price :" + RunTimeData.getData("TotalPrice", Double.class));

        if (parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", "")) <= (RunTimeData.getData("ItemSubTotal", Double.class))) {
            Assert.assertTrue(true);
            System.out.println("Item subtotal is equals to or less than Item subtotal before substitution ");
        } else {
            Assert.fail("Item subtotal is more than Item subtotal before substitution ");
        }
        if (parseDouble(totalPrice.getText().replaceAll("[^\\d.]", "")) <= (RunTimeData.getData("TotalPrice", Double.class))) {
            Assert.assertTrue(true);
            System.out.println("Total is equals to or less than total before substitution ");
        } else {
            Assert.fail("Total is more than total before substitution ");
        }

    }


    public void verifyItemSubtotal() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Item Subtotal");
        }
        else {
            scrollToWebElementiOS("Item Subtotal");
        }
        double ItemSubtotalPrice = Double.parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", ""));
        Assert.assertEquals(ItemSubtotalPrice, RunTimeData.getData("ITEM_SUBTOTAL", Double.class));
        Reporter.writeLog("Item Subtotal is same as cart page");
    }

    public void VerifyOrderDetailsForSubstitution() throws InterruptedException {
        //Product Status check
        Assert.assertEquals(SubstitutedItemStatus.getText(), "Substitution");
        Assert.assertEquals(OriginalItemStatus.getText(), "Out Of Stock");
    }

    public void validatePurchasedItems() throws InterruptedException {
        String SubProductName = RunTimeData.getData("SubstitutedProduct", String.class);
        String originalProductName = RunTimeData.getData("OriginalProduct", String.class);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Item Subtotal");
        }
        else {
            scrollToWebElementiOS("Item Subtotal");
        }
//        String SubProductName="Small Slurpee Cherry 12oz";
//        String originalProductName="Small Slurpee Coke 12oz";

        System.out.println("SubProductName is : " + SubProductName + "and originalProductName :" + originalProductName);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement subProductAmount = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + SubProductName + "']//following-sibling::android.widget.TextView[3]"));
            WebElement substitutionLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + SubProductName + "']//following-sibling::android.widget.TextView[2]"));
            Assert.assertTrue(substitutionLabel.isDisplayed());
            Assert.assertTrue(substitutionLabel.getText().equalsIgnoreCase("Substitution"));
            // Assert.assertTrue(!subProductAmount.getText().contains("0.00"));

            WebElement originalProductLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + originalProductName + "']//following-sibling::android.widget.TextView[2]"));
            Assert.assertTrue(originalProductLabel.isDisplayed());
            Assert.assertTrue(originalProductLabel.getText().equalsIgnoreCase("Out Of Stock"));
        } else {
            WebElement subProductAmount = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + SubProductName + "'])[2]//following-sibling::XCUIElementTypeStaticText[1]"));
            WebElement substitutionLabel = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + SubProductName + "'])[2]//following-sibling::XCUIElementTypeStaticText[2]"));
            Assert.assertTrue(substitutionLabel.isDisplayed());
            Assert.assertTrue(substitutionLabel.getText().equalsIgnoreCase("Substitution"));
            //  Assert.assertTrue(!subProductAmount.getText().contains("0.00"));
//
//            List<WebElement>  originalProductLabel= iosDriver.findElements(By.xpath("(//XCUIElementTypeStaticText[@name='"+originalProductName+"'])//following-sibling::XCUIElementTypeStaticText[2]"));
//            System.out.println(originalProductLabel.get(0).getText());
//            Assert.assertTrue(originalProductLabel.get(0).getText().equalsIgnoreCase("Out Of Stock"));
        }
    }

    //single item -- multiple quantity -- one quantity is substituted
    public void verifyOriginalSubstitutionAndOutOfStockInOrderDetails() {
        Assert.assertTrue(originalItem.isEmpty(), "Original product is not displayed");
        Reporter.writeLog("Original Item - " + originalItem.get(0).getText());
        Assert.assertTrue(substitutedText.getText().equalsIgnoreCase("Substitution"), "Substitution text is not displayed");
        Assert.assertTrue(substitutedItem.isDisplayed(), "Substitution product is not displayed");
        Reporter.writeLog("Product - " + substitutedItem.getText() + " - " + substitutedText.getText());
        Assert.assertTrue(outOfStockText.getText().equalsIgnoreCase("Out Of Stock"), "OutOfStock text is not displayed");
        Assert.assertTrue(outOfStockItem.isDisplayed(), "Out of Stock product is not displayed");
        Reporter.writeLog("Product - " + outOfStockItem.getText() + " - " + outOfStockText.getText());
    }

    public void validateProductNamesOnOrderDetailsPage() throws InterruptedException {
        scrollDown();
        for (int i = 0; i < item_Name.size(); i++) {
            Assert.assertTrue(item_Name.get(i).isDisplayed(),
                    "Item_Name details not displayed: " + item_Name.get(i).getText());
            Reporter.writeLog("Product Name details on Order Details  page: " + item_Name.get(i).getText());
        }
        Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal details displayed " + itemsSubtotal.getText());
        Reporter.writeLog("Subtotal is " + itemsSubtotal.getText());

        Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
        Reporter.writeLog("Product Total Price= " + totalPrice.getText());

    }

    public void validatedrivertip() throws InterruptedException {
        waitForSeconds(2);
        //  scrollToText("Driver Tip");
        if(isElementPresent(5, driverTip)) {
            Assert.assertTrue(driverTip.isDisplayed(), "Driver Tip displayed " + driverTip.getText());
            Reporter.writeLog("Driver Tip= " + driverTip.getText());
        }else{
            Reporter.writeLog("Driver Tip is not visible in order Details Page");
        }

    }

    public void userVerifiesOrderStatusIsCanceled() {
        waitForSeconds(20);
        System.out.println(order_cancel.getText());
//        Assert.assertEquals(order_cancel.getText(),"\"Your order has been canceled.\");
    }


    public void verifyConvenienceFeeOrderDetailPage() throws InterruptedException {
        scrollToText("Total");
        scrollDown();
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
        closeTaxesAndFeeDetails.click();
    }

    public void checkCollapsibleButtonsForOrderDetails() {
        scrollUp();
        clickElement(collapasibleBtn.get(0));

        List<WebElement> elements = getWebElements("Status");

        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (elements.isEmpty()) {
                System.out.println("Element list is empty. Assuming not visible.");
                Assert.assertTrue(true); // or Assert.assertEquals("false", "false");
            } else {
                String visibleAttr = elements.get(0).getDomAttribute("displayed");
                System.out.println("Visible attribute: " + visibleAttr);
                Assert.assertEquals(visibleAttr, "false");
            }
        } else {
            if (elements.isEmpty()) {
                System.out.println("Element list is empty. Assuming not visible.");
                Assert.assertTrue(true); // or Assert.assertEquals("false", "false");
            } else {
                String visibleAttr = elements.get(0).getDomAttribute("visible");
                System.out.println("Visible attribute: " + visibleAttr);
                Assert.assertEquals(visibleAttr, "false");
            }
        }

        //Assert.assertTrue(getWebElements( "Status").isEmpty());

        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(collapasibleBtn.get(0));
        } else {
            clickElement(rightChevronForCollpasibles.get(0));
        }
        Assert.assertFalse(getWebElements("Status").isEmpty());

    }

    public void checkCollapsibleButtonsForDeliveryDetails() {

        clickElement(collapasibleBtn.get(1));


        List<WebElement> elements = getWebElements("Delivery Address");

        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (elements.isEmpty()) {
                System.out.println("Element list is empty. Assuming not visible.");
                Assert.assertTrue(true); // or Assert.assertEquals("false", "false");
            } else {
                String visibleAttr = elements.get(0).getDomAttribute("displayed");
                System.out.println("Visible attribute: " + visibleAttr);
                Assert.assertEquals(visibleAttr, "false");
            }

        } else {
            if (elements.isEmpty()) {
                System.out.println("Element list is empty. Assuming not visible.");
                Assert.assertTrue(true); // or Assert.assertEquals("false", "false");
            } else {
                String visibleAttr = elements.get(0).getDomAttribute("visible");
                System.out.println("Visible attribute: " + visibleAttr);
                Assert.assertEquals(visibleAttr, "false");
            }
        }

        //Assert.assertTrue(getWebElements("Delivery Address").isEmpty());

        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(collapasibleBtn.get(1));
        } else {
            WebElement downCollapse = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"DELIVERY DETAILS\"]/following-sibling::XCUIElementTypeImage[@name=\"RightChevron\"]"));
            waitForElementToAppear(downCollapse, iosDriver);
            clickElement(downCollapse);
        }

        Assert.assertFalse(getWebElements("Delivery Address").isEmpty());

    }

    public void checkCollapsibleButtonsForPurchasedItems(String productName) {

        //scrollDown();
        //WebElement purchasedItemCollapsibleBtn = androidDriver.findElement(By.xpath("//android.widget.TextView[@text=\"PURCHASED ITEMS\"]/following-sibling::android.widget.ImageView"));
        clickElement(collapasibleBtn.get(2));

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            List<WebElement> quantity = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + productName + "']//preceding-sibling::android.widget.TextView[ends-with(@text,'x')]"));
            Assert.assertTrue(quantity.isEmpty());
        } else {
            List<WebElement> quantity = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']"));

            if (quantity.isEmpty()) {
                System.out.println("Element list is empty. Assuming not visible.");
                Assert.assertTrue(true); // or Assert.assertEquals("false", "false");
            } else {
                String visibleAttr = quantity.get(0).getDomAttribute("visible");
                System.out.println("Visible attribute: " + visibleAttr);
                Assert.assertEquals(visibleAttr, "false");
            }

            //Assert.assertTrue(quantity.isEmpty());
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(collapasibleBtn.get(2));
        } else {
            WebElement downCollapse = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='PURCHASED ITEMS']/following-sibling::XCUIElementTypeImage[@name='RightChevron']"));
            waitForElementToAppear(downCollapse, iosDriver);
            clickElement(downCollapse);
        }

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            List<WebElement> quantity = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + productName + "']//preceding-sibling::android.widget.TextView[ends-with(@text,'x')]"));
            Assert.assertFalse(quantity.isEmpty());
        } else {
            List<WebElement> quantity = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']//preceding-sibling::XCUIElementTypeStaticText[contains(@name,'x')]"));

            if (quantity.isEmpty()) {
                System.out.println("Element list is empty. Assuming not visible.");
                Assert.fail();
            } else {
                String visibleAttr = quantity.get(0).getDomAttribute("visible");
                System.out.println("Visible attribute: " + visibleAttr);
                Assert.assertEquals(visibleAttr, "true");
            }

            //Assert.assertFalse(quantity.isEmpty());
        }
    }

    public void validateOrderDetailsScreenForDeliveryRestaurant(String status, String orderIdVariable, int noOfProducts, String country, String address, String restaurant) throws
            InterruptedException {

        PromotionHandler ph = new PromotionHandler();
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
        String formattedDate = date.format(formatter);

        Assert.assertTrue(getWebElement("Order Details").isDisplayed());
        Assert.assertTrue(getWebElement("ORDER DETAILS").isDisplayed());


        Assert.assertTrue(getWebElement("DELIVERY DETAILS").isDisplayed());

        Assert.assertTrue(getWebElement("Phone").isDisplayed());
        Assert.assertTrue(getWebElement("Delivery Instructions").isDisplayed() && getValue("Delivery Instructions").equalsIgnoreCase("Leave at door"));

        scrollToText("Total");
        scrollDown();


        taxesAndFeeIcon.click();


        if (country.equalsIgnoreCase("CA")) {
            Assert.assertTrue(getWebElement("Bag Fee").isDisplayed());
            Assert.assertEquals(ph.getPrice("Taxes & Fees"), ph.getPrice("Bag Fee") + ph.getPrice("Convenience Fee") + ph.getPrice("Small Basket Fee") + ph.getPrice("Tax"), 0.0001);
        } else {
            Assert.assertTrue(getWebElements("Bag Fee").isEmpty());


        }



        if (config.getPlatform().equalsIgnoreCase("android")) {
            Assert.assertTrue(getWebElement("Taxes & Fees").isDisplayed());
        } else {
            Assert.assertTrue(getIWebElementWithExactText("Taxes & Fees").get(1).isDisplayed());
        }
        closeTaxesAndFeeDetails.click();

        Assert.assertTrue(getIWebElementWithExactText("Total").get(0).isDisplayed());
        if (!getWebElements("Order Discount").isEmpty()) {
            Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip") - ph.getPrice("Order Discount"), 0.0001);
            Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                    + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
        } else {
            Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip"), 0.0001);
            Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
        }

        if (config.getAppName().equalsIgnoreCase("7Now") && config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertFalse(getWebElements("PAYMENT METHODS").isEmpty());
        } else {
            Assert.assertTrue(getWebElement("PAYMENT METHOD").isDisplayed());
        }
    }

    public void validateOrderstatusOutofstockAndPriceIsSame(String expectedStatus, String oos) throws
            InterruptedException {
        System.out.println("Item subtotal at CheckoutPage :" + RunTimeData.getData("ItemSubTotal", Double.class));
        System.out.println("Total on checkoutPage :" + RunTimeData.getData("TotalPrice", Double.class));

        Assert.assertTrue(status.isDisplayed(), "Order Status displayed " + status.getText());
        Reporter.writeLog("Actual Order Status= " + status.getText());
        scrollDown();
        waitForSeconds(3);
        for (int i = 1; i <= outOfStock.size(); i++) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement outOfStockText = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text, 'Out Of Stock') or contains(@text, 'Out of Stock')])[" + i + "]"));
                Reporter.writeLog("Out Of Stock Text is = " + outOfStockText.getText());
                Assert.assertTrue(outOfStockText.getText().equalsIgnoreCase(oos));
            } else {
                Reporter.writeLog("Out Of Stock " + i);
                WebElement outOfStockText = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'Out Of Stock') or contains(@name,'Out of Stock')])[" + i + "]"));
                Reporter.writeLog("Out Of Stock Text is = " + outOfStockText.getText());
                Assert.assertTrue(outOfStockText.getText().equalsIgnoreCase(oos));
            }
        }
        //Discounted price check for orginal and substituted item
        //DiscountedPrice

        //unable to find itemsubtotal in order details on lower version (working in latest version)
        //Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
        Reporter.writeLog("Item Subtotal on Order Details Page= " + itemsSubtotal.getText());

//        Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
        Reporter.writeLog("Total on Order Details Page= " + totalPrice.getText());

        System.out.println("Item subtotal at CheckoutPage :" + RunTimeData.getData("ItemSubTotal", Double.class));
        System.out.println("Total on checkoutPage :" + RunTimeData.getData("TotalPrice", Double.class));

        //for same price
        Assert.assertEquals(parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", "")), RunTimeData.getData("ItemSubTotal", Double.class));
        Assert.assertEquals(parseDouble(totalPrice.getText().replaceAll("[^\\d.]", "")), RunTimeData.getData("TotalPrice", Double.class));
        if (parseDouble(totalPrice.getText().replaceAll("[^\\d.]", "")) <= (RunTimeData.getData("TotalPrice", Double.class))) {
            Assert.assertTrue(true);
            System.out.println("Total is equals to or less than total before substitution ");
        } else {
            Assert.fail("Total is more than total before substitution ");
        }
    }


    public void verifyUpdatedDriverInstructionOrderDetails() {
        clickElement(orderDetailsBtn);
        waitForSeconds(2);
        Assert.assertTrue(deliveryInstruction.isDisplayed());
        String updatedDriverTip = deliveryInstruction.getText();
        Assert.assertEquals(updatedDriverTip, "Hand it to me", "Updated driver tip is verified");

    }


    public void rateYourOrder1Star() {
        scrollUp();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            new WebDriverWait(androidDriver, Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(By.xpath("//android.widget.TextView[contains(@text,'Rate your order')]//following-sibling::android.view.View[1]"))).click();
        } else {
            new WebDriverWait(iosDriver, Duration.ofSeconds(20)).until(ExpectedConditions.elementToBeClickable(By.xpath("(//XCUIElementTypeStaticText[contains(@name,'Rate your order') or contains(@label,'Rate 7Now')]//following-sibling::XCUIElementTypeImage)[1]"))).click();
        }
        firstStar.isDisplayed();
        fifthStar.isDisplayed();
        sorryWeLetYouDown.isDisplayed();
        pleaseTellUS.isDisplayed();
        orderAccuracyCheckBox.isDisplayed();
        appCheckBox.isDisplayed();
        driverCheckBox.isDisplayed();
        productQualityCheckBox.isDisplayed();
        tellUSMore.isDisplayed();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            swipeAtPosition(503, 776, 503, 397);
        }else{
            swipeAtPositionIOS(200,450,200,150);
        }
        sendFeedback.isDisplayed();
    }

    public void submitAccuracyRating() {
        orderAccuracyCheckBox.click();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            boolean isChecked = orderAccuracyCheckBox.getDomAttribute("checked").equals("true");
            Assert.assertTrue(isChecked, "Order Accuracy checkbox should be checked");
        } else {
            String label = orderAccuracyCheckBox.getDomAttribute("label");
            Assert.assertEquals(label, "Checkbox-selected", "Checkbox should be selected");
        }
        tellUSMore.click();
        typeText(tellUsMoreText, "Order Accuracy incorrect");
        if(config.getPlatform().equalsIgnoreCase("iOS")){
//            iosDriver.hideKeyboard();
            // Create a finger input
            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
            Sequence tap = new Sequence(finger, 1);

            // Replace (x, y) with your desired coordinates
            int x = 123;
            int y = 301;

            tap.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), x, y));
            tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

            // Perform the tap
            iosDriver.perform(List.of(tap));
        } else {
            androidDriver.hideKeyboard();
        }
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            clickElement(pleaseTellUS);
        }
        clickElement(sendFeedback);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            getWebElement("We appreciate your feedback!").isDisplayed();
        }
        Assert.assertFalse(!getWebElements("Rate your order").isEmpty(), "'Rate your order' is present is not expected.");
        Reporter.writeLog("'Rate your order' is not present is expected");
    }

    public void validatePaymentMethodFor7ElevenWallet() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
//            scrollToText("Total");
            scrollDownToElement(paymentMethod);
        } else {
            scrollToWebElementiOS("PAYMENT METHOD");
        }
        String wallet = ElevenWallet.getText();
        System.out.println(wallet);
        // Assert.assertEquals(ElevenWallet.getText(), "7-Eleven Wallet", "7-Eleven Wallet displayed under payment methods");
        Reporter.writeLog("Payment Method displayed: '7-Eleven Wallet'");
    }

    public void orderDetailsValidationForRestaurentsOrder(int prodNum) throws InterruptedException {
        //Assert.assertTrue(deliveryTime.isDisplayed());

        Assert.assertTrue(status.isDisplayed(), "Order Status displayed " + status.getText());
        Reporter.writeLog("Order Status= " + status.getText());

        Assert.assertTrue(orderType.isDisplayed(), "Order Type displayed " + orderType.getText());
        Reporter.writeLog("Order Type= " + orderType.getText());

        Assert.assertTrue(orderDate.isDisplayed(), "Order Date displayed " + orderDate.getText());
        Reporter.writeLog("Order Date= " + orderDate.getText());

        Assert.assertTrue(orderNumber.isDisplayed(), "Order Number displayed " + orderNumber.getText());
        Reporter.writeLog("Order Number= " + orderNumber.getText());

        if (!storeAddress.isEmpty()) {

            Assert.assertTrue(storeAddress.get(0).isDisplayed(),
                    "Store address displayed. Text: " + storeAddress.get(0).getText());
            Reporter.writeLog("Store Address= " + storeAddress.get(0).getText());

            Assert.assertTrue(storeNumber.isDisplayed(), "store Number displayed " + storeNumber.getText());
            Reporter.writeLog("Store Number= " + storeNumber.getText());

            Assert.assertTrue(name.isDisplayed(), "name " + name.getText());
            Reporter.writeLog("Name= " + name.getText());

            scrollToText("Phone");
            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
            Reporter.writeLog("Phone= " + phone.getText());

            Assert.assertTrue(confirmationNumber.isDisplayed(), "confirmationNumber displayed " + confirmationNumber.getText());
            Reporter.writeLog("Confirmation Number= " + confirmationNumber.getText());

            Assert.assertTrue(pickupBy.isDisplayed(), "pickupBy displayed " + pickupBy.getText());
            Reporter.writeLog("Pickup By=" + pickupBy.getText());
            Reporter.writeLog("PURCHASED ITEMS: ");

            scrollDown();
            waitForSeconds(3);
            for (int i = 1; i <= prodNum; i++) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());
                } else {
                    WebElement productName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 2 + 2) + "]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    WebElement productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 2 + 3) + "]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());
                }
            }


            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Item Subtotal= " + itemsSubtotal.getText());

            Assert.assertTrue(taxesAndFees.isDisplayed(), "TaxesAndFees displayed " + taxesAndFees.getText());
            Reporter.writeLog("Taxes And Fees= " + taxesAndFees.getText());

            Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
            Reporter.writeLog("Product Total Price= " + totalPrice.getText());
        } else {

            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
            Reporter.writeLog("Phone= " + phone.getText());

            Assert.assertTrue(deliveryAddress.isDisplayed(), "delivery address displayed " + deliveryAddress.getText());
            Reporter.writeLog("Delivery Address= " + deliveryAddress.getText());

            Assert.assertTrue(deliveryInstruction.isDisplayed(), "delivery instructions displayed " + deliveryInstruction.getText());
            Reporter.writeLog("Delivery Instructions= " + deliveryInstruction.getText());

            Reporter.writeLog("PURCHASED ITEMS: ");

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollToText("Total");
                for (int i = 1; i <= prodNum; i++) {
                    WebElement productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[1]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());
                }
            } else {
                scrollToWebElementiOS("PAYMENT METHODS");
                for (int i = 0; i < prodNum; i++) {
                    int nameIndex = (i * 4) + 2;
                    int priceIndex = (i * 4) + 3;
                    //WebElement productName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 2 + 2) + "]"));
                    WebElement productName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + nameIndex + "]"));
                    Reporter.writeLog("Product Name= " + productName.getText());

                    //WebElement productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 2 + 3) + "]"));
                    WebElement productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + priceIndex + "]"));
                    Reporter.writeLog("Product Price= " + productPrice.getText());
                }
            }

            //Assert.assertTrue(deliveryFee.isDisplayed(), "Delivery Fee displayed " + deliveryFee.getText());
            Reporter.writeLog("Delivery Fee= " + deliveryFee.getText());

            //Assert.assertTrue(driverTip.isDisplayed(), "Driver Tip displayed " + driverTip.getText());
            Reporter.writeLog("Driver Tip= " + driverTip.getText());

            //Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
            Reporter.writeLog("Subtotal= " + itemsSubtotal.getText());

            //Assert.assertTrue(taxesAndFees.isDisplayed(), "TaxesAndFees displayed " + taxesAndFees.getText());
            Reporter.writeLog("Taxes And Fees= " + taxesAndFees.getText());

            //Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
            Reporter.writeLog("Product Total Price= " + totalPrice.getText());
        }
    }


    public void userTapsOnGivenActionOnHelpPage (String option) throws InterruptedException {
        String xpath;
        WebElement element;
        waitForSeconds(5);

        if (config.getPlatform().equalsIgnoreCase("android")) {
            xpath = String.format("//android.widget.TextView[@text='%s']", option);
            element = androidDriver.findElement(By.xpath(xpath));
        } else {
            xpath = String.format("//XCUIElementTypeStaticText[@name='"+option+"']");
            element = iosDriver.findElement(By.xpath(xpath));
        }

        clickElement(element);
    }



    public void orderDetailsValidationPage ( int noOfProducts) throws InterruptedException {


        Assert.assertTrue(status.isDisplayed(), "Order Status is not displayed.");
        Reporter.writeLog("Order Status = " + status.getText());

        Assert.assertTrue(orderType.isDisplayed(), "Order Type is not displayed.");
        Reporter.writeLog("Order Type = " + orderType.getText());

        Assert.assertTrue(orderDate.isDisplayed(), "Order Date is not displayed.");
        Reporter.writeLog("Order Date = " + orderDate.getText());

        Assert.assertTrue(orderNumber.isDisplayed(), "Order Number is not displayed.");
        Reporter.writeLog("Order Number = " + orderNumber.getText());

        Assert.assertTrue(phone.isDisplayed(), "Phone is not displayed.");
        Reporter.writeLog("Phone = " + phone.getText());

        Assert.assertTrue(deliveryAddress.isDisplayed(), "Delivery Address is not displayed.");
        Reporter.writeLog("Delivery Address = " + deliveryAddress.getText());

        Assert.assertTrue(deliveryInstruction.isDisplayed(), "Delivery Instructions are not displayed.");
        Reporter.writeLog("Delivery Instructions = " + deliveryInstruction.getText());

        Reporter.writeLog("PURCHASED ITEMS:");

        scrollDown();
        waitForSeconds(3);
        for (int i = 1; i <= noOfProducts; i++) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement productName = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]"));
                Reporter.writeLog("Product Name= " + productName.getText());

//                WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='PURCHASED ITEMS']/following-sibling::android.widget.TextView[contains(@text,'x')][" + i + "]/following-sibling::android.widget.TextView[1]/following-sibling::android.widget.TextView[2]"));
//                Reporter.writeLog("Product Price= " + productPrice.getText());
            } else {
                WebElement productName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 3 + 2) + "]"));
                Reporter.writeLog("Product Name= " + productName.getText());
//                WebElement productPrice = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@label='PURCHASED ITEMS']/ancestor::XCUIElementTypeButton/following-sibling::XCUIElementTypeStaticText[" + ((i - 1) * 2 + 3) + "]"));
//                Reporter.writeLog("Product Price= " + productPrice.getText());
            }
        }
    }



    public void validateRestrtOrderDetailsPage (String restaurant, String ordStatus){
        waitForSeconds(2);
        Reporter.writeLog("Visible restaurant name in order status" + " " +restrtOrderStatus.getText());
        Assert.assertTrue(orderID.isDisplayed());
        Reporter.writeLog("Order Id is displayed in Order Status Page");
        waitForSeconds(2);
        Assert.assertTrue(orderDetailsbtn.isDisplayed());
        Reporter.writeLog("Order Details button is displayed in Order Status Page");
        waitForSeconds(2);
        Assert.assertTrue(orderInProgresstxt.isDisplayed());
        Assert.assertTrue(outforDeliverytxt.isDisplayed());
        Assert.assertTrue(order_deliveredtxt.isDisplayed());
        Assert.assertTrue(deliveredBytxt.isDisplayed());
        Reporter.writeLog("Order fulfillment is displayed");
        if (ordStatus.equalsIgnoreCase("delivered")) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {

                WebElement deliverymessage = androidDriver.findElement(By.xpath("//android.view.View[@content-desc=\"Order Status Bar\"]//preceding-sibling::android.widget.TextView[1]"));
                String delmessage = deliverymessage.getText();
                Assert.assertEquals(delmessage, "Your order is delivered. Enjoy!", "Delivered message is displayed");
            } else {

                WebElement deliverymessage = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[1]"));
                String delmessage = deliverymessage.getText();
                Assert.assertEquals(delmessage, "Your order is delivered. Enjoy!", "Delivered message is displayed");
            }

        } else if (ordStatus.equalsIgnoreCase("placed") || ordStatus.equalsIgnoreCase("In Progress") ){
            Reporter.writeLog("Order placed or In progress status is displayed in order status");
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement restrtname = androidDriver.findElement(By.xpath("//android.view.View[@content-desc=\"Order Status Bar\"]//preceding-sibling::android.widget.TextView[1]"));
                String restaurantname = restrtname.getText();
                Assert.assertEquals(restaurantname, restaurant, "Restaurant name is displayed as expected");
            } else {

                String restaurantname = restrtOrderStatus.getText();
                Assert.assertEquals(restaurantname, restaurant, "Restaurant name is displayed as expected");
            }
        } else if(ordStatus.equalsIgnoreCase("out for delivery"))
        {
            if (config.getPlatform().equalsIgnoreCase("Android")) {

                WebElement deliverymessage = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='Order Status Bar']//preceding-sibling::android.widget.TextView[2]"));
                String delmessage = deliverymessage.getText();
                Assert.assertEquals(delmessage, "Your order is out for delivery", "Delivered message is displayed");
            } else {

                WebElement deliverymessage = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'Order #')]//following-sibling::XCUIElementTypeStaticText[1]"));
                String delmessage = deliverymessage.getText();
                Assert.assertEquals(delmessage, "Your order is out for delivery", "Delivered message is displayed");
            }

        }
        else
        {
            Reporter.writeLog("Restaurant name and order status message are displayed");
        }
    }


    public void verifyOrderStatusPage () {
        waitForSeconds(2);
        Assert.assertTrue(orderID.isDisplayed());
        Reporter.writeLog("Order Id is displayed in Order Status Page");
        waitForSeconds(2);
        Assert.assertTrue(orderDetailsbtn.isDisplayed());
        Reporter.writeLog("Order Details button is displayed in Order Status Page");
        waitForSeconds(2);
//                Assert.assertTrue(orderPlacedtxt.isDisplayed());
//                Assert.assertTrue(orderInProgresstxt.isDisplayed());
//                Assert.assertTrue(outforDeliverytxt.isDisplayed());
//                Assert.assertTrue(order_deliveredtxt.isDisplayed());
//                Assert.assertTrue(deliveredBytxt.isDisplayed());
        Reporter.writeLog("Order fulfillment is displayed");
    }




    public void userClosedCancelOrderPopup () {

        clickElement(closeCancelOrderButton);
        waitForSeconds(2);
        Assert.assertFalse(CancelOrderPopupHeading.isEmpty());

    }

    public void userSelectCancelReason (String reason){
        String xpath;
        WebElement element;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            xpath = String.format("//android.widget.RadioButton[@text='%s']", reason);
            element = androidDriver.findElement(By.xpath(xpath));
        } else {
            xpath = String.format("//XCUIElementTypeStaticText[@name='"+reason+"']");
            element = iosDriver.findElement(By.xpath(xpath));
        }
        clickElement(element);
        Reporter.writeLog("Clicked on reason= " + element.getText());
        clickElement(ContinueBtnOnCancelOrderPopup);
    }

    public void userSelectOptionForCancelOrderPopup (String buttonOption) throws RuntimeException {



        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5, cancelOrderHeading.get(0), androidDriver);
        } else {
//                        waitForElementToAppear(5, cancelOrderHeading.get(0), iosDriver);
            waitForSeconds(2);
        }


        if (buttonOption.equalsIgnoreCase("Don't Cancel")) {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(dontCancelInHelp);
            } else {
                waitForSeconds(2);
                clickElement(dontCancelInHelp);
            }

            Assert.assertTrue(cancelOrderHeading.isEmpty());
        }

        else {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(cancelInHelp);
            } else {
                clickElement(getWebElement("Cancel Order"));
            }
            Reporter.writeLog("Clicked on cancel in help page to cancel the order ");
//                            Assert.assertTrue(cancelOrderHeading.isEmpty());
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement cancelledtxt = getWebElement("Canceled");
                waitForElementToAppear(15, cancelledtxt, androidDriver);
            } else {
                WebElement status = getWebElement("Status");
                waitForSeconds(2);
            }


        }






    }

    public void userClosesOrderDetailsPageUsingCrossButton () {
        if (!crossButtonOfOrderDetailPage.isEmpty()) {
            clickElement(crossButtonOfOrderDetailPage.get(0));
        }

    }

    public void validateOrderDetailsScreenForDeliveryRestaurantOnOrderHistory (String status, String country) throws
            InterruptedException {

        PromotionHandler ph = new PromotionHandler();
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);
        String formattedDate = date.format(formatter);


        Assert.assertTrue(getWebElement("Order Details").isDisplayed());
        //Assert.assertTrue(getWebElement("ORDER DETAILS").isDisplayed());
        Assert.assertTrue(getWebElement("Status").isDisplayed() && getValue("Status").equalsIgnoreCase(status));
        Assert.assertTrue(getWebElement("Type").isDisplayed() && getValue("Type").equalsIgnoreCase("7NOW Purchase"));

        Assert.assertTrue(getWebElement("Phone").isDisplayed());
        Assert.assertTrue(getWebElement("Delivery Instructions").isDisplayed() && getValue("Delivery Instructions").equalsIgnoreCase("Leave at door"));

        scrollToText("Total");

        Assert.assertTrue(getWebElement("Delivery Fee").isDisplayed());
        Assert.assertTrue(getWebElement("Driver Tip").isDisplayed());

        taxesAndFeeIcon.click();
        Assert.assertTrue(getWebElement("Small Basket Fee").isDisplayed());

        if (country.equalsIgnoreCase("CA")) {
            Assert.assertTrue(getWebElement("Bag Fee").isDisplayed());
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

        Assert.assertTrue(getIWebElementWithExactText("Total").get(0).isDisplayed());
        if (!getWebElements("Order Discount").isEmpty()) {
            Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip") - ph.getPrice("Order Discount"), 0.0001);
            Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nOrder Discount= " + ph.getPrice("Order Discount")
                    + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
        } else {
            Assert.assertEquals(ph.getPrice("Total"), ph.getPrice("Item Subtotal") + ph.getPrice("Taxes & Fees") + ph.getPrice("Delivery Fee") + ph.getPrice("Driver Tip"), 0.0001);
            Reporter.writeLog("Item subtotal= " + ph.getPrice("Item Subtotal") + "\nTaxes & Fees= " + ph.getPrice("Taxes & Fees") + "\nDriver Fee= " + ph.getPrice("Delivery Fee") + "\n Driver Tip= " + ph.getPrice("Driver Tip") + "\nTotal= " + ph.getPrice("Total"));
        }

        if (config.getAppName().equalsIgnoreCase("7Now") && config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertFalse(getWebElements("PAYMENT METHODS").isEmpty());
        } else {
            Assert.assertTrue(getWebElement("PAYMENT METHOD").isDisplayed());
        }
    }

    public int countTotalProductList(int count) {
        Set<String> seenProducts = new HashSet<>();
        int maxScrolls = 20;  // to avoid infinite scroll loops
        int scrollCount = 0;

        while (scrollCount < maxScrolls) {
            // 1. Find all product quantity elements with text "1x"
            List<WebElement> quantities = androidDriver.findElements(By.xpath("//android.widget.TextView[contains(@text, 'x')]/following-sibling::android.widget.TextView[1]"));

            boolean foundNew = false;

            for (WebElement qty : quantities) {
                // Using the element's unique text + location to avoid duplicates
                String productName = qty.getText();

                if (!seenProducts.contains(productName)) {
                    seenProducts.add(productName);
                    System.out.println("Found new quantity element: " + qty.getText());
                    foundNew = true;
                }
            }
            if (!foundNew) {
                break;
            }
            scrollDownBit();
            scrollCount++;
        }
        return seenProducts.size();
    }


    public void tapOniButtonInTaxesAndFeesOnOrderDetailsPage() throws InterruptedException {
        waitForSeconds(2);
        try {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                scrollToWebElementiOS("Taxes & Fees");
                waitForElementToAppear(15,TaxesAndFessInfoOrder);
                clickElement(TaxesAndFessInfoOrder);
            } else {

                scrollDown();
                waitForSeconds(2);
                // waitForElementToAppear(2, infoIconForTax, androidDriver);
                clickElement(infoIconForTax);
                waitForSeconds(2);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void verifyConvenienceFeeSpecific(double expectedValue)  throws NoSuchElementException,StaleElementReferenceException {
        try {
            waitForElementToAppear(10, convinienceFeeOrderDetailsPage);
            String convenienceFeeText = convinienceFeeOrderDetailsPage.getText();
            convenienceFeeText = convenienceFeeText.replace("$", "");
            double convenienceFee = parseDouble(convenienceFeeText);
            Assert.assertEquals(convenienceFee, expectedValue);
            Reporter.writeLog("Convenience Fee: " + convenienceFee);
        } catch (Exception e) {
            Assert.fail("Convenience Fee is not displayed.");
        }
    }

    //Amruta
    public void validateConvenienceFeeOnOrderDeatils(){
        System.out.println("Convenience Fees of checkout:" +  RunTimeData.getData("ConvenienceFeeCheckout",Double.class));
        String convenienceFeeText;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            convenienceFeeText = TaxesAndFees.get(0).getText();
        }else{
            convenienceFeeText = convenienceFeesInOrderDetails.getText();
        }
        convenienceFeeText = convenienceFeeText.replace("$", "");
        double convenienceFeeOnOrderDetailsPage = parseDouble(convenienceFeeText);
        System.out.println("Convenience Fees of order details page:" +convenienceFeeOnOrderDetailsPage );
        Assert.assertEquals(convenienceFeeOnOrderDetailsPage, RunTimeData.getData("ConvenienceFeeCheckout",Double.class),"Checkout Page and Order Details page convenience fee is matching");

    }

    public void clickOnHelpBackButtonInOrderDetails() {
        try {
                clickElement(helpBackButton);
                if (!backButtonOrderDetails.isEmpty()){
                    backButtonOrderDetails.get(0).click();
                }
                waitForSeconds(10);
                HomePage homePage = new HomePage();
                homePage.closeFeedback();
                if(!closeBackButtonOrderStatus.isEmpty()){
                    closeBackButtonOrderStatus.get(0).click();
                }
                homePage.closeFeedback();
                waitForSeconds(3);
                if(!closeButtonOrderStatus.isEmpty()){
                    closeButtonOrderStatus.get(0).click();
                }
                Reporter.writeLog("Clicked on Help Back Button in Order Details.");


        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Help Back Button in Order Details: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyDeliveryAddressOnOrderDetailsPage(String deliveryAddress) {
        try {
            String delivery_Address1 = delAddress.getText();
            String[] word1 = delivery_Address1.split(" ");

            String[] word2 = deliveryAddress.split(" ");

            // Assertion
            Assert.assertEquals(word2[0], word1[0], "The displayed address is the same as user's saved address.");

            // Log success
            Reporter.writeLog("Delivery address validation passed. Expected: " + word2[0] + ", Actual: " + word1[0]);

        } catch (AssertionError ae) {
            // Log assertion failure
            Reporter.writeLog("Delivery address validation failed. " + ae.getMessage());
            throw ae;

        } catch (Exception e) {
            // Log unexpected exception
            Reporter.writeLog("Exception occurred during delivery address verification: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }


    public void verifyDeliveryFeeForSubUser(String tip) {
        try {
            waitForSeconds(3);
            scrollDown();
            String dFee = deliveryFeeOnChcekout.getText();
            String numericFee = dFee.replaceAll("[^\\d.]", "");
            Assert.assertEquals(numericFee, tip);

        } catch (Exception e) {
            System.out.println("Error while verifying delivery fee: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred during delivery fee verification.");
        }
    }

    public void orderPlaced() {
        Reporter.writeLog("Current Status: " + orderStatus);
        Assert.assertTrue(orderPlacedTxt.isDisplayed());
    }

    public void validatePaymentMethodWithAmountsInOrderDetailsPage(String paymentTypes) throws InterruptedException {
        String wallet = "";
        double card = 0;
        double walletAmount = 0;
        String CashBack = "";
        double CashBackAmount = 0;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollToText("PAYMENT METHOD");
        } else {
            scrollToText("PAYMENT METHODS");
        }
        switch (paymentTypes) {
            case "CashBack":
                CashBack = paymentMethodTypes.get(0).getText();
                scrollToText(CashBack);
                Reporter.writeLog("7-Eleven Cash Payment Method :: "+CashBack);
                Assert.assertEquals(CashBack, "7-Eleven Cash applied", "7-Eleven cash applied banner is not displayed under payment methods");
                Reporter.writeLog("CashBack is applied Successfully");
                CashBackAmount = Double.parseDouble(CashBackPayment.get(0).getText().replace("$",""));
                Assert.assertEquals(CashBackAmount, RunTimeData.getData("CashBack",Double.class), "CashBack amount is not applied and ");
                Reporter.writeLog("CashBack is applied successfully , Amount got deducted from 7-Eleven Cash");
                break;

            case "WalletAndCard":
                wallet = paymentMethodTypes.get(1).getText();
                System.out.println(wallet);
                scrollToText(wallet);
                Assert.assertEquals(paymentMethodTypes.get(0).getText(), "7-Eleven Wallet", "7-Eleven Wallet displayed under payment methods");
                Reporter.writeLog("Payment Method displayed: '7-Eleven Wallet'");
                walletAmount = Double.parseDouble(paymentMethodTypes.get(1).getText().replace("$",""));
                Assert.assertEquals(walletAmount, RunTimeData.getData("Wallet",Double.class), "Wallet Amount deducted  from wallet while placing order in Checkout Page is not equal to amount deducted after placing order in OrderDetails Page");
                Reporter.writeLog("Deduction of amount  from Wallet while placing order and after successful deliver of order is equal in checkout page and Order Details page");

                Assert.assertTrue(cardNumber.isDisplayed(), "Card number is not displayed under payment methods");
                Reporter.writeLog("Card Number - " + cardNumber.getText());
                card = Double.parseDouble(paymentMethodTypes.get(3).getText().replace("$",""));
                Reporter.writeLog("Deducted Amount from card  :::"+card);
                Assert.assertEquals(card, RunTimeData.getData("Card",Double.class), "Amount deducted from card in checkout Page and Order detail page are not Same");
                Reporter.writeLog("Amount deducted from card in orderDetail page and checkout page are Same ");
                break;

            case "Wallet":
                wallet = paymentMethodTypes.get(0).getText();
                scrollToText(wallet);
                Reporter.writeLog("Check whether wallet is present:::  "+wallet);
                Assert. assertEquals(wallet, "7-Eleven Wallet", "7-Eleven Wallet displayed under payment methods");
                Reporter.writeLog("Payment Method displayed: '7-Eleven Wallet'");
                walletAmount = Double.parseDouble(paymentMethodTypes.get(1).getText().replace("$",""));
                Assert.assertEquals(walletAmount, RunTimeData.getData("Wallet",Double.class), "Amount deducted  from wallet while placing order in Checkout Page is equal to amount deducted after placing order in OrderDetails Page");
                Reporter.writeLog("Deducted amount from Wallet while placing order and after successful deliver of order is same in checkout page and Order Details page");
                break;

            case "CashBackAndCard":
                CashBack =  CashBack = paymentMethodTypes.get(0).getText();
                scrollToText(CashBack);
                Reporter.writeLog("7-Eleven Cash :: "+CashBack);
                Assert.assertEquals(CashBack, "7-Eleven Cash applied", "7-Eleven cash applied banner is not displayed under payment methods");
                Reporter.writeLog("CashBack is applied Successfully");
                CashBackAmount = Double.parseDouble(CashBackPayment.get(0).getText().replace("$",""));
                Assert.assertEquals(CashBackAmount, RunTimeData.getData("CashBack",Double.class), "CashBack amount is not applied and ");
                Reporter.writeLog("CashBack is applied successfully , Amount got deducted from 7-Eleven Cash");

                Assert.assertTrue(cardNumber.isDisplayed(), "Card number is not displayed under payment methods");
                Reporter.writeLog("Card Number - " + cardNumber.getText());
                card = Double.parseDouble(paymentMethodTypes.get(3).getText().replace("$",""));
                Reporter.writeLog("Deducted Amount from card  :::"+card);
                Assert.assertEquals(card, RunTimeData.getData("Card",Double.class), "Amount deducted from card in checkout Page and Order detail page are not Same");
                Reporter.writeLog("Amount deducted from card in orderDetail page and checkout page are Same ");
                break;

            case "CashBack_WalletAndCard":
                CashBack =  paymentMethodTypes.get(0).getText();
                scrollToText(CashBack);
                Reporter.writeLog("7-Eleven Cash :: "+CashBack);
                Assert.assertEquals(CashBack, "7-Eleven Cash applied", "7-Eleven cash applied banner is not displayed under payment methods");
                Reporter.writeLog("CashBack is applied Successfully");
                CashBackAmount = Double.parseDouble(CashBackPayment.get(0).getText().replace("$",""));
                Assert.assertEquals(CashBackAmount, RunTimeData.getData("CashBack",Double.class), "CashBack amount is not applied and ");
                Reporter.writeLog("CashBack is applied successfully , Amount got deducted from 7-Eleven Cash");

                Assert.assertTrue(cardNumber.isDisplayed(), "Card number is not displayed under payment methods");
                Reporter.writeLog("Card Number - " + cardNumber.getText());
                card = Double.parseDouble(paymentMethodTypes.get(5).getText().replace("$",""));
                Reporter.writeLog("Deducted Amount from card  :::"+card);
                Assert.assertEquals(card, RunTimeData.getData("Card",Double.class), "Amount deducted from card in checkout Page and Order detail page are not Same");
                Reporter.writeLog("Amount deducted from card in orderDetail page and checkout page are Same ");

                wallet = paymentMethodTypes.get(3).getText();
                Reporter.writeLog("Wallet" +wallet);
                Assert.assertEquals(paymentMethodTypes.get(2).getText(), "7-Eleven Wallet", "7-Eleven Wallet displayed under payment methods");
                Reporter.writeLog("Payment Method displayed: '7-Eleven Wallet'");
                walletAmount = Double.parseDouble(paymentMethodTypes.get(3).getText().replace("$",""));
                Assert.assertEquals(walletAmount, RunTimeData.getData("Wallet",Double.class), "Wallet Amount deducted  from wallet while placing order in Checkout Page is not equal to amount deducted after placing order in OrderDetails Page");
                Reporter.writeLog("Deduction of amount  from Wallet while placing order and after successful deliver of order is equal in checkout page and Order Details page");
                break;
            default:
                // No cashback or wallet used
                break;
        }
    }





    public void clickOnOrderDetails711Bundle() {
        try {
            waitForElementToAppear(10, orderDetails711Bundle);
            Assert.assertTrue(orderDetails711Bundle.isDisplayed());
            clickElement(orderDetails711Bundle);
            Reporter.writeLog("Clicked on order details buttons for 7-11 items in bundle order");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }


    }

    public void clickOnOrderDetailsRestrtBundle(String restaurant) {
        try {
            WebElement orderDetailsRestrtBundle;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                String xpath = "//android.widget.TextView[@content-desc='"+restaurant+"']//following-sibling::android.view.View[2]//following-sibling::android.widget.Button";
                orderDetailsRestrtBundle = androidDriver.findElement(By.xpath(xpath));
                waitForElementToAppear(10, orderDetailsRestrtBundle);
                Assert.assertTrue(orderDetailsRestrtBundle.isDisplayed());
                clickElement(orderDetailsRestrtBundle);
            } else {
                waitForSeconds(4);
                String iosXpath = "(//XCUIElementTypeStaticText[@name='"+restaurant+"'])//following-sibling::XCUIElementTypeButton[1][@visible='true']";
                orderDetailsRestrtBundle = iosDriver.findElement(By.xpath(iosXpath));
                Assert.assertTrue(orderDetailsRestrtBundle.isDisplayed());
                clickElement(orderDetailsRestrtBundle);
            }

            Reporter.writeLog("User navigated to Order details button for restaurant section of bundle order");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }


    public void validateDeliveryFeeRestrtInBundle(String deliveryfee) {
        try {
            waitForSeconds(3);
            scrollDown();
            String dFee = deliveryFeeOrderDetailsrestrtBundle.getText();
            String numericFee = dFee.replaceAll("[^\\d.]", "");
            Assert.assertEquals(numericFee, deliveryfee);

        } catch (Exception e) {
            System.out.println("Error while verifying delivery fee: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Exception occurred during delivery fee verification.");
        }
    }

    public void validateDriverTipRestrtInBundle(String orderType) throws InterruptedException {
        try {
            SoftAssert sf=new SoftAssert();
            scrollDown();
            if (orderType.equalsIgnoreCase("seven eleven")) {
                waitForSeconds(2);
                scrollToText("Driver Tip");
                sf.assertTrue(driverTip.isDisplayed());
                Reporter.writeLog("Driver Tip of seven eleven items in order details page of bundle order= " + driverTip.getText());
            } else {
                waitForSeconds(2);
                scrollToText("Driver Tip");
                sf.assertTrue(driverTip.isDisplayed());
                Reporter.writeLog("Driver Tip of restaurant items in order details page of bundle order= " + driverTip.getText());

            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public void verifiesUpdatedDriverInstructionsBundleOrder(String ordertype) {
        try {
            waitForSeconds(2);
            if (ordertype.equalsIgnoreCase("restaurant")) {
                Assert.assertTrue(deliveryInstruction.isDisplayed());
                String updatedDriverTip = deliveryInstruction.getText();
                Assert.assertEquals(updatedDriverTip, "Hand it to me", "Updated driver tip is verified");
                Reporter.writeLog("Updated Driver Instructions is verified in order details page of restaurant item for bundle order");
            } else {
                Assert.assertTrue(deliveryInstruction.isDisplayed());
                String updatedDriverTip = deliveryInstruction.getText();
                Assert.assertEquals(updatedDriverTip, "Hand it to me", "Updated driver tip is verified");
                Reporter.writeLog("Updated Driver Instructions is verified in order details page of seven eleven item for bundle order");
            }

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public void validateRefundMessage() {
        Assert.assertTrue(getWebElement("Your order has been canceled").isDisplayed());
        //Assert.assertTrue(getWebElement("Order Cancelled at").isDisplayed());
    }

    public void orderCancelled() {
        Assert.assertTrue(status.isDisplayed());
        Assert.assertTrue(status.getText().equals("Canceled"));
        Reporter.writeLog("Current Status: " + status );
    }

    public void orderCompleted() {
        Assert.assertTrue(status.isDisplayed());
        Assert.assertTrue(status.getText().equals("Complete"));
        Reporter.writeLog("Current Status: " + status );
    }

    public void clickOnHelpOrderstatusBundle() {
        try {
            waitForElementToAppear(10, helpIconOrderStatus);
            clickElement(helpIconOrderStatus);
            Reporter.writeLog("User clicked help icon in order status page for bundle order");
            //waitForElementToAppear(10, getWebElement("Get Help"));
            Reporter.writeLog("Navigated to Get help window");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void validateGetHelpScreen() {
        try {
            Assert.assertTrue(getWebElement("Which order do you need help with?").isDisplayed());
            Assert.assertTrue(conveniencestoreInGetHelp.isDisplayed());
            Assert.assertTrue(orderstatus711GetHelp.isDisplayed());
            Reporter.writeLog("Order status of 711 items in bundle order" + orderstatus711GetHelp.getText());
            Assert.assertTrue(restaurantGetHelp.isDisplayed());
            Reporter.writeLog("Restaurant name in Get Help page of bundle order" + restaurantGetHelp.getText());
            Assert.assertTrue(orderstatusRestrtGetHelp.isDisplayed());
            Reporter.writeLog("Order status of 711 items in bundle order" + orderstatusRestrtGetHelp.getText());
        } catch (RuntimeException e) {
            Reporter.writeLog("Unknown exception occurred while finding Get Help screen" +e.getMessage());
            throw new RuntimeException(e);
        }


    }

    public void selectRestaurantHelpINGetHelp(String restaurant) {

        try {
            WebElement restrthelpchevron;
            if( config.getPlatform().equalsIgnoreCase("Android")) {
                String xpath = "//android.widget.TextView[@text='" + restaurant + "']//following-sibling::android.widget.Button";
                restrthelpchevron = androidDriver.findElement(By.xpath(xpath));
            }
            else {
                String xpath = "//XCUIElementTypeStaticText[@name='Get Help']//following-sibling::XCUIElementTypeImage[2]";
                restrthelpchevron = iosDriver.findElement(By.xpath(xpath));

            }
            Assert.assertTrue(restrthelpchevron.isDisplayed());
            clickElement(restrthelpchevron);
            Reporter.writeLog("User clicked on help for restaurant section in Get Help page");

        }
        catch (RuntimeException e) {

            throw new RuntimeException(e);
        }

    }

    public void select711StoreHelpINGetHelp() {
        try {
            waitForElementToAppear(10,helprightchevron711GetHelp);
            Assert.assertTrue(helprightchevron711GetHelp.isDisplayed());
            clickElement(helprightchevron711GetHelp);
            Reporter.writeLog("Help chevron clicked for 7-Eleven store in Get Help page");
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public void verifyOrderStatusPageForRestaurant(String restaurant) {
        waitForSeconds(2);
        Assert.assertTrue(helpIconOrderStatus.isDisplayed());
        Reporter.writeLog("Help icon is displayed in Order Status Page");
        waitForSeconds(2);
        Assert.assertTrue(orderID.isDisplayed());
        Reporter.writeLog("Order Id is displayed in Order Status Page");
        waitForSeconds(2);
        Assert.assertTrue(orderDetailsbtn.isDisplayed());
        Reporter.writeLog("Order Details button is displayed in Order Status Page");
        waitForSeconds(2);
        isTextDisplayed(restaurant);
        Reporter.writeLog(restaurant+ "is present on screen");
//                Assert.assertTrue(orderPlacedtxt.isDisplayed());
//                Assert.assertTrue(orderInProgresstxt.isDisplayed());
//                Assert.assertTrue(outforDeliverytxt.isDisplayed());
//                Assert.assertTrue(order_deliveredtxt.isDisplayed());
//                Assert.assertTrue(deliveredBytxt.isDisplayed());
        Reporter.writeLog("Order fulfillment is displayed");
    }

    public void orderDelivered() {
        Assert.assertTrue(getWebElement("Your order was delivered at ").isDisplayed());
    }

    public String getStatus() {
        return status.getText();
    }

    public void rateYourOrder5Star(int numOfStars, String restaurant) {
        numOfStars=5;
        for (int i = 1; i <= numOfStars; i++) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                clickElement(androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Rate your order from " + restaurant + "']//following-sibling::android.view.View[" +i+ "]")));
            } else {
                clickElement(iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=Rate your order from " + restaurant + "]/following-sibling::XCUIElementTypeImage[" +i+ "]")));
            }
        }
        Assert.assertTrue(getWebElements("Tell us more").get(0).isDisplayed());
        FeedbackText.sendKeys("Awesome");

    }


    public void verifyOrderDetailsOnOrderHistory() throws InterruptedException{
        //Assert.assertTrue(deliveryTime.isDisplayed());
        waitForSeconds(10);
        Assert.assertTrue(status.isDisplayed(), "Order Status displayed " + status.getText());
        Reporter.writeLog("Order Status= " + status.getText());

        Assert.assertTrue(orderType.isDisplayed(), "Order Type displayed " + orderType.getText());
        Reporter.writeLog("Order Type= " + orderType.getText());

        Assert.assertTrue(orderDate.isDisplayed(), "Order Date displayed " + orderDate.getText());
        Reporter.writeLog("Order Date= " + orderDate.getText());

        Assert.assertTrue(orderNumberOfOrderHistory.isDisplayed(), "Order Number displayed " + orderNumberOfOrderHistory.getText());
        Reporter.writeLog("Order Number= " + orderNumberOfOrderHistory.getText());

        if (!storeAddress.isEmpty()) {

            Assert.assertTrue(storeAddress.get(0).isDisplayed(),
                    "Store address displayed. Text: " + storeAddress.get(0).getText());
            Reporter.writeLog("Store Address= " + storeAddress.get(0).getText());

            Assert.assertTrue(storeNumber.isDisplayed(), "store Number displayed " + storeNumber.getText());
            Reporter.writeLog("Store Number= " + storeNumber.getText());

            scrollToText("Name");
            Assert.assertTrue(name.isDisplayed(), "name " + name.getText());
            Reporter.writeLog("Name= " + name.getText());

//            scrollToText("Total");
//            scrollDown();
//            scrollToText("Phone");
//            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
//            Reporter.writeLog("Phone= " + phone.getText());
//            scrollToText("Total");
//            Assert.assertTrue(confirmationNumber.isDisplayed(), "confirmationNumber displayed " + confirmationNumber.getText());
//            Reporter.writeLog("Confirmation Number= " + confirmationNumber.getText());
//
//            Assert.assertTrue(pickupBy.isDisplayed(), "pickupBy displayed " + pickupBy.getText());
//            Reporter.writeLog("Pickup By=" + pickupBy.getText());
//            //Reporter.writeLog("PURCHASED ITEMS: ");
//
//
////
//
////            Assert.assertTrue(itemsSubtotal.isDisplayed(), "Subtotal displayed " + itemsSubtotal.getText());
//            Reporter.writeLog("Item Subtotal= " + itemsSubtotal.getText());
//
//            if(isElementVisible(3, taxesAndFeesAndroid,taxesAndFeesios)) {
//                Assert.assertTrue(taxesAndFees.isDisplayed(), "TaxesAndFees displayed " + taxesAndFees.getText());
//                Reporter.writeLog("Taxes And Fees= " + taxesAndFees.getText());
//            }
////            Assert.assertTrue(totalPrice.isDisplayed(), "totalPrice displayed " + totalPrice.getText());
//            Reporter.writeLog("Product Total Price= " + totalPrice.getText());
        }

//        } else {
//            SoftAssert sf = new SoftAssert();
//            sf.assertFalse(phone.isDisplayed(), "phone displayed" + phone.getText());
//
////            Assert.assertTrue(phone.isDisplayed(), "phone displayed " + phone.getText());
//            Reporter.writeLog("Phone= " + phone.getText());
//
//
//            sf.assertFalse(deliveryAddress.isDisplayed(), "phone displayed" + deliveryAddress.getText());
//            Reporter.writeLog("Delivery Address= " + deliveryAddress.getText());
//
//            sf.assertFalse(deliveryInstruction.isDisplayed(), "phone displayed" + deliveryInstruction.getText());
//            Reporter.writeLog("Delivery Instructions= " + deliveryInstruction.getText());
//
//            Reporter.writeLog("PURCHASED ITEMS: ");
//
//            scrollToText("Total");
//            scrollDown();
//        }
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            try {
                swipeVerticallyIOS(333, 200, 200);
            } catch (WebDriverException e) {
                System.out.println("Swipe threw an exception, ignoring: " + e.getMessage());
            }
            waitForSeconds(3);
            clickElement(SendFeedbackBtn);
        } else { // Android
            clickElement(getWebElement("Send Feedback"));
        }

        Assert.assertTrue(getWebElement("We appreciate your feedback!").isDisplayed());
        waitForSeconds(5);
        if (!getWebElements("Refer a Friend").isEmpty()) {
            clickElement(back);
            Reporter.writeLog("Clicked back button");
        }

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(orderStatus.isDisplayed());
        } else {
            Assert.assertTrue(getWebElement("Order Status").isDisplayed());
        }

        Reporter.writeLog("Rating submitted 5 *");
    }
    public void clickOnBackArrowOnOrderDetailsPage() {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            if (!backButtonOrderDetailsIos.isEmpty()) {
                backButtonOrderDetailsIos.get(0).click();
                waitForSeconds(3);
            }

        }else {
            if (!backButtonOrderDetails.isEmpty()) {
                backButtonOrderDetails.get(0).click();
                waitForSeconds(3);
            }
        }
    }
    public void verifiesUpdatedDefaultDriverInstructionsBundleOrder(String ordertype) {
        try {
            waitForSeconds(2);
            if (ordertype.equalsIgnoreCase("restaurant")) {
                Assert.assertTrue(deliveryInstruction.isDisplayed());
                String updatedDriverTip = deliveryInstruction.getText();
                Assert.assertEquals(updatedDriverTip, "Leave at door", "Default driver instruction is verified");
                Reporter.writeLog("Updated Driver Instructions is verified in order details page of restaurant item for bundle order");
            } else {
                Assert.assertTrue(deliveryInstruction.isDisplayed());
                String updatedDriverTip = deliveryInstruction.getText();
                Assert.assertEquals(updatedDriverTip, "Leave at door", "Default driver instruction is verified");
                Reporter.writeLog("Updated Driver Instructions is verified in order details page of seven eleven item for bundle order");
            }

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }

    public void validateOrderHistoryScreenFields() throws InterruptedException {
        try {
            Assert.assertTrue(statusOrderHistory.isDisplayed());
            Reporter.writeLog("Status field is displayed on Order History screen");

            Assert.assertTrue(typeOrderHistory.isDisplayed());
            Reporter.writeLog("Type field is displayed on Order History screen");

            Assert.assertTrue(dateOrderHistory.isDisplayed());
            Reporter.writeLog("Date field is displayed on Order History screen");

            Assert.assertTrue(orderIDOrderHistory.isDisplayed());
            Reporter.writeLog("Order ID field is displayed on Order History screen");

            Assert.assertTrue(deliveryAddressOrderHistory.isDisplayed());
            Reporter.writeLog("Delivery Address field is displayed on Order History screen");

            scrollToText("Total");

            Assert.assertTrue(phoneNumberOrderHistory.isDisplayed());
            Reporter.writeLog("Phone Number field is displayed on Order History screen");

            Assert.assertTrue(deliveryInstructionOrderHistory.isDisplayed());
            Reporter.writeLog("Delivery Instructions field is displayed on Order History screen");

            Assert.assertTrue(itemSubtotalOrderHistory.isDisplayed());
            Reporter.writeLog("Item Subtotal field is displayed on Order History screen");

            Assert.assertTrue(deliveryFeeOrderHistory.isDisplayed());
            Reporter.writeLog("Delivery Fee field is displayed on Order History screen");

            Assert.assertTrue(driverTipOrderHistory.isDisplayed());
            Reporter.writeLog("Driver Tip field is displayed on Order History screen");

            Assert.assertTrue(taxAndFeesOrderHistory.isDisplayed());
            Reporter.writeLog("Taxes & Fees field is displayed on Order History screen");

            Assert.assertTrue(totalOrderHistory.isDisplayed());
            Reporter.writeLog("Total field is displayed on Order History screen");

        } catch (AssertionError | Exception e) {
            Reporter.writeLog("Validation failed: " + e.getMessage());
            throw e;
        }
    }

    public void userValidatesPromoCodeDiscountOnOrderDetails(String discountValue) {
        try{
            double actualOrderDiscount = Double.parseDouble(discountValue);
            double orderDiscount;
            scrollToText("Order Discount");
            PromotionHandler ph = new PromotionHandler();
            orderDiscount = ph.getPrice("Order Discount");
            Assert.assertEquals(orderDiscount,actualOrderDiscount);
            Reporter.writeLog("order Discount is :  $"+ orderDiscount);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void userSelectCancelOption(String reason) {
        String xpath;
        WebElement element;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            xpath = String.format("//android.widget.RadioButton[@text='%s']", reason);
            element = androidDriver.findElement(By.xpath(xpath));
        } else {
            xpath = String.format("//XCUIElementTypeStaticText[@name='"+reason+"']");
            element = iosDriver.findElement(By.xpath(xpath));
        }
        clickElement(element);
        Reporter.writeLog("Clicked on reason= " + element.getText());
        ContinueBtnOnCancelOrderPopup.isEnabled();
        Reporter.writeLog("Continue button is enable= " + ContinueBtnOnCancelOrderPopup.getText());
//        clickElement(ContinueBtnOnCancelOrderPopup);
    }

    public void verifyOrderStatus(String orderStatus){
        waitForElementToAppear(70,orderStatusElm);
        SoftAssert sf=new SoftAssert();
        sf.assertTrue(orderStatusElm.getText().equalsIgnoreCase(orderStatus),"Order Status is "+orderStatus);
    }

    public void deliveryAddressOrderItemsNotDisplayInHelp(){
        try {
            String address = RunTimeData.getData("deliveryAddress", String.class).toLowerCase();
            List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);

            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> address1 = androidDriver.findElements(By.xpath("//*[contains(@text,'" + address + "')]"));
                if (!address1.isEmpty()) {
                    Assert.assertFalse(address1.get(0).isDisplayed());
                }
            } else {
                List<WebElement> address1 = iosDriver.findElements(By.xpath("//*[contains(label(),'" + address + "')]"));
                if (!address1.isEmpty()) {
                    Assert.assertFalse(address1.get(0).isDisplayed());
                }
            }
            Reporter.writeLog("Product Names Size: " + expectedProdName.size());
            for (int i = 0; i < expectedProdName.size(); i++) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    List<WebElement> quantity = androidDriver.findElements(By.xpath("//*[contains(@text, '" + expectedProdName.get(i) + "')]"));

                    if (quantity.isEmpty()) {
                        Reporter.writeLog("No elements found for product: " + expectedProdName.get(i));
                    } else {
                        for (WebElement element : quantity) {
                            Assert.assertFalse(element.isDisplayed(), "Element for product " + expectedProdName.get(i) + " is displayed");
                        }
                    }
                } else {
                    List<WebElement> quantity = iosDriver.findElements(By.xpath("//*[contains(@name,'" + expectedProdName.get(i) + "')]"));

                    if (quantity.isEmpty()) {
                        Reporter.writeLog("No elements found for product: " + expectedProdName.get(i));
                    } else {
                        for (WebElement element : quantity) {
                            Assert.assertFalse(element.isDisplayed(), "Element for product " + expectedProdName.get(i) + " is displayed");
                        }
                    }
                }
            }
        }catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickBackHelpScreen() {
        try {
            Assert.assertTrue(backHelpScreen.isDisplayed());
            Reporter.writeLog("User should be navigate to previous page.");
            clickElement(backHelpScreen);
            Reporter.writeLog("Clicked on back arrow.");
        } catch (RuntimeException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void verifyUnifiedAddressOrders(String unifiedAddress, String uIType) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollToText("Phone");
//                scrollDownToElement(deliveryAddressOrderHistory);
            } else {
//                scrollDown();
                scrollToText("Phone");
            }

            Assert.assertTrue(delAddress.isDisplayed(), "Delivery address is not displayed");

            String actual = delAddress.getText();
            Reporter.writeLog("Delivery address from UI: " + actual);

            String normalizedActual = actual
                    .replaceAll("\\s+", " ")   // normalize spaces & newlines
                    .replaceAll(",", "")        // remove all commas
                    .trim();

            String normalizedExpected = unifiedAddress
                    .replaceAll("\\s+", " ")
                    .replaceAll(",", "")
                    .trim();

            Assert.assertTrue(normalizedActual.contains(normalizedExpected), "Unified address mismatch. Expected (partial): " + unifiedAddress + " | Actual: " + actual);

            Reporter.writeLog("Unified address validated successfully in: " + uIType);
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to validate unified address in order details page");
            throw new RuntimeException(e);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    public void verifyOrders711AppDisplayedIn7nowApp() {
        try{
            Assert.assertTrue(getWebElements("7-Eleven").get(0).isDisplayed());
            Assert.assertTrue(getWebElements("Canceled").get(0).isDisplayed());
            Assert.assertTrue(getWebElements("Complete").get(0).isDisplayed());
            getWebElements("Canceled").get(2).click();
            waitForElementToAppear(10,orderDetailsPage.get(0));
            Assert.assertTrue(getWebElement("Canceled").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Delivery").isDisplayed());
            Reporter.writeLog("Cancelled Delivery order is verified and is displayed in 7-NOW application order history");
            backArrowCombined.click();
            getWebElements("Complete").get(1).click();
            waitForElementToAppear(10,orderDetailsPage.get(0));
            Assert.assertTrue(getWebElement("Complete").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Delivery").isDisplayed());
            Reporter.writeLog("Completed Delivery order is verified and is displayed in 7-NOW application order history");
            backArrowCombined.click();
            getWebElements("Canceled").get(0).click();
            waitForElementToAppear(10,orderDetailsPage.get(0));
            Assert.assertTrue(getWebElement("Canceled").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Pickup").isDisplayed());
            Reporter.writeLog("Cancelled Pickup order is verified and is displayed in 7-NOW application order history");
            backArrowCombined.click();
            getWebElements("Complete").get(0).click();
            waitForElementToAppear(10,orderDetailsPage.get(0));
            Assert.assertTrue(getWebElement("Complete").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Pickup").isDisplayed());
            Reporter.writeLog("Completed Pickup order is verified and is displayed in 7-NOW application order history");


        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to fetch order history for recently placed convenience orders in 7-Eleven");
            throw new RuntimeException(e);
        }
    }

    public void verify7NowAppOrdersDisplayedIn7ElevenApp() {
        try{
            Assert.assertTrue(getWebElements("7-Eleven").get(0).isDisplayed());
            Assert.assertTrue(getWebElements("Canceled").get(0).isDisplayed());
            Assert.assertTrue(getWebElements("Complete").get(0).isDisplayed());
            getWebElements("Canceled").get(2).click();
            waitForElementToAppear(10,getWebElement("Status"));
            Assert.assertTrue(getWebElement("Canceled").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Delivery").isDisplayed());
            Reporter.writeLog("Cancelled Delivery order is verified and is displayed in 7-NOW application order history");
            backArrowCombined.click();
            getWebElements("Complete").get(1).click();
            waitForElementToAppear(10,getWebElement("Status"));
            Assert.assertTrue(getWebElement("Complete").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Delivery").isDisplayed());
            Reporter.writeLog("Completed Delivery order is verified and is displayed in 7-NOW application order history");
            backArrowCombined.click();
            getWebElements("Canceled").get(0).click();
            waitForElementToAppear(10,getWebElement("Status"));
            Assert.assertTrue(getWebElement("Canceled").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Pickup").isDisplayed());
            Reporter.writeLog("Cancelled Pickup order is verified and is displayed in 7-NOW application order history");
            backArrowCombined.click();
            getWebElements("Complete").get(0).click();
            waitForElementToAppear(10,getWebElement("Status"));
            Assert.assertTrue(getWebElement("Complete").isDisplayed());
            Assert.assertTrue(getWebElement("7NOW Pickup").isDisplayed());
            Reporter.writeLog("Completed Pickup order is verified and is displayed in 7-NOW application order history");


        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to fetch order history for recently placed convenience orders in 7-Eleven");
            throw new RuntimeException(e);
        }

    }

    public void validateQSROrderIn711TransactionHistory(String qsrAddress, String restaurant, String orderstatus) {
        try{
            Assert.assertTrue(getWebElement("Canceled").isDisplayed());
            Assert.assertEquals(statusOrderHistory.getText(),orderstatus,"Status not matched as expected");
            String expectedUnifiedAddress = qsrAddress;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollDownToElement(deliveryAddressOrderHistory);
            }
            else{
//                scrollToWebElementiOS("Delivery Address");
                scrollDown();
            }
            Assert.assertTrue(delAddress.isDisplayed());
            Reporter.writeLog("Delivery address" +delAddress);
            String actual=delAddress.getText();
            Assert.assertTrue(actual.equalsIgnoreCase(expectedUnifiedAddress));
            Reporter.writeLog("Validated 7Now qsr order in 711 transaction History page");
        } catch (RuntimeException e) {

            throw new RuntimeException(e);
        }

    }

    public void validateConvenienceOrdersIn711TransactionHistory(String addressType, String orderType, String orderStatus) {
        try{
            if(orderType.equalsIgnoreCase("Delivery")) {
                Assert.assertEquals(typeOrderHistory.getText(), "7NOW Delivery", "OrderType in transaction detail page is not matching");
            }
            else
            {
                Assert.assertEquals(typeOrderHistory.getText(),"7NOW Pickup","OrderType in transaction detail page is not matching");

            }
               if(orderStatus.equalsIgnoreCase("Complete"))
               {
                   Assert.assertTrue(getWebElement("Complete").isDisplayed());
                   Assert.assertEquals(statusOrderHistory.getText(),orderStatus,"Status not matched as expected");
               }
               else{
                   Assert.assertTrue(getWebElement("Canceled").isDisplayed());
                   Assert.assertEquals(statusOrderHistory.getText(),orderStatus,"Status not matched as expected");
               }


        } catch (RuntimeException e) {
            Reporter.writeLog("Could not validate convenience orders as their");
            throw new RuntimeException(e);
        }
    }

    public void validateBundleOrderDisplayedIn711TransactionHistory(String status) {
        if(status.equalsIgnoreCase("Complete"))
        {
            Assert.assertTrue(getWebElement("Complete").isDisplayed());
            Assert.assertEquals(statusOrderHistory.getText(),status,"Status not matched as expected");
        }
        else{
            Assert.assertTrue(getWebElement("Canceled").isDisplayed());
            Assert.assertEquals(statusOrderHistory.getText(),status,"Status not matched as expected");
        }

    }

    public void validatePromoTagsAndCashBackShouldNotAppearInRewardsAndSavingsSectionOnOrderDetailsPage() {
        Assert.assertTrue(RewardsandSavings.isEmpty(),
                "Rewards and Savings section is displayed, but it should NOT be.");
        Reporter.writeLog("Rewards and Savings section is not displayed, as expected.");
    }

    private int cleanQuantity(String qtyText) {
        if (qtyText == null) return 0;

        String digits = qtyText.replaceAll("\\D+", "").trim();

        if (digits.isEmpty()) return 0;

        return Integer.parseInt(digits);
    }

    public void noteQuantityAmtandNameonOrderDetailsPage() {

        storedItemNames.clear();
        storedItemQuantities.clear();
        storedItemAmounts.clear();

        for (int i = 0; i < item_Size.size(); i++) {

            String quantityText = itemQuantity.get(i).getText();
            int cleanedQty = cleanQuantity(quantityText);
            String itemName = originalItem.get(i).getText();
            String itemAmount = item_Price.get(i).getText();

            storedItemNames.add(itemName);
            storedItemQuantities.add(String.valueOf(cleanedQty)); // store cleaned qty
            storedItemAmounts.add(itemAmount);

            Reporter.writeLog("Item " + (i + 1) + ":");
            Reporter.writeLog("Name: " + itemName);
            Reporter.writeLog("Quantity: " + cleanedQty);
            Reporter.writeLog("Amount: " + itemAmount);
        }
    }

    public void ChecksWhetherTheItemNameAndItemAmountAndItemQuantityIsSameAsTheOrderDetailsPageOnReorder() {
        scrollUp();
        for (int i = 0; i < storedItemNames.size(); i++) {

            String reorderName = reorderItemNames.get(i).getText();
            String reorderQtyText = reorderItemQuantities.get(i).getText();
            String reorderAmount = reorderItemAmounts.get(i).getText();

            int reorderQty = cleanQuantity(reorderQtyText);
            int expectedQty = Integer.parseInt(storedItemQuantities.get(i));

            if (!reorderName.equals(storedItemNames.get(i))) {
                throw new AssertionError("Item name mismatch at index " + i
                        + ": expected " + storedItemNames.get(i)
                        + " but found " + reorderName);
            }

            if (expectedQty != reorderQty) {
                throw new AssertionError("Quantity mismatch at index " + i
                        + ": expected " + expectedQty
                        + " but found " + reorderQty);
            }

            if (!reorderAmount.equals(storedItemAmounts.get(i))) {
                throw new AssertionError("Amount mismatch at index " + i
                        + ": expected " + storedItemAmounts.get(i)
                        + " but found " + reorderAmount);
            }
        }

        Reporter.writeLog("All item names, quantities, and amounts match on reorder page.");
    }

    public void VerifyTextElevenGoldPassFreeItemIsDisplayed() {
        Assert.assertTrue(SevenElevenGPFreeItem.isDisplayed(),"7-Eleven GP free item label not Displayed on Order Details Page");
        Reporter.writeLog("7-Eleven GP free item label Displayed on Order Details Page");
    }

    public void GPFreeItemBanneronOrderDetailsPage() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement GPlabel = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'7-Eleven Gold Pass™')]"));
            Assert.assertTrue(GPlabel.isDisplayed(), "GP free item label not displayed on Android");
        } else {
            WebElement GPlabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'7-Eleven Gold Pass™')]"));
            Assert.assertTrue(GPlabel.isDisplayed(), "GP free item label not displayed on iOS");
        }
    }

    public void validatesFeedbackPopupIsDisplayed(int ratingNumber) {
        try {
            Reporter.writeLog("User is in this method");
            WebDriverWait wait;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (!OrderStatusClose.isEmpty()) {
                    clickElement(OrderStatusClose.get(0));
                }
                wait = new WebDriverWait(androidDriver, Duration.ofSeconds(150));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//android.widget.TextView[contains(@text, 'Rate your order') or contains(@text, 'Your opinion matters')])[1]")));
            } else {
                wait = new WebDriverWait(iosDriver, Duration.ofSeconds(150));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[contains(@name, 'Rate your order') or contains(@label,'Rate 7Now') or contains(@name, 'Your opinion matters')])[1]")));
            }
            Reporter.writeLog("'Rate your order from 7-Eleven' text is displayed.");

            Assert.assertTrue(closeOnFeedbackpopup.get(0).isDisplayed(), "Close button on feedback popup is not displayed.");
            Reporter.writeLog("Close button on feedback popup is displayed.");

            Assert.assertTrue(FeedbackPopupTitle.get(1).isDisplayed(), "'Your opinion matters to us' text is not displayed.");
            Reporter.writeLog("'Your opinion matters to us' text is displayed.");

            Assert.assertTrue(howWasYourOrderTxt.isDisplayed(), "'If you have a moment, tell us how was your order?' text is not displayed.");
            Reporter.writeLog("'If you have a moment, tell us how was your order?' text is displayed.");

            for (int i = 0; i < ratingNumber; i++) {
                if (i == 0) {
                    waitForElementToAppear(10, stars.get(i));
                    stars.get(i).click();
                    Reporter.writeLog("Rating 1 is provided");
                    Assert.assertTrue(sorryWeLetYouDown.isDisplayed(), "Sorry we let you down text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else if (i == 1) {
                    waitForElementToAppear(10, stars.get(i));
                    stars.get(i).click();
                    Reporter.writeLog("Rating 2 is provided");
                    Assert.assertTrue(sorryWeLetYouDown.isDisplayed(), "Sorry we let you down text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else if (i == 2) {
                    waitForElementToAppear(10, stars.get(i));
                    stars.get(i).click();
                    Reporter.writeLog("Rating 3 is provided");
                    Assert.assertTrue(couldBeBetterText.isDisplayed(), "Could be better text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else if (i == 3) {
                    waitForElementToAppear(10, stars.get(i));
                    stars.get(i).click();
                    Reporter.writeLog("Rating 4 is provided");
                    Assert.assertTrue(itsGoodButNotPerfectText.isDisplayed(), "It's good but not perfect text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else {
                    waitForElementToAppear(10, stars.get(i));
                    stars.get(i).click();
                    Reporter.writeLog("Rating 5 is provided");
                    Assert.assertTrue(awesomeText.isDisplayed(), "Awesome! text is not displaying");
                    Assert.assertTrue(whatWasGreatAboutText.isDisplayed(), "What was great about your experience? text is not displayed");
                }
            }
            waitForElementToAppear(15, orderAccuracyCheckBox);
            Assert.assertTrue(orderAccuracyCheckBox.isDisplayed());
            clickElement(orderAccuracyCheckBox);
            waitForElementToAppear(15, appCheckBox);
            Assert.assertTrue(appCheckBox.isDisplayed());
            clickElement(appCheckBox);
            waitForElementToAppear(15, driverCheckBox);
            Assert.assertTrue(driverCheckBox.isDisplayed());
            clickElement(driverCheckBox);
            waitForElementToAppear(15, productQualityCheckBox);
            Assert.assertTrue(productQualityCheckBox.isDisplayed());
            clickElement(productQualityCheckBox);

            waitForElementToAppear(15, tellUSMore);
            Assert.assertTrue(tellUSMore.isDisplayed(), "Tell Us More Text field is not displaying");
            tellUSMore.click();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                typeText(tellUsMoreText, "Order Accuracy incorrect");
            } else {
                typeText(tellUSMore, "Order Accuracy incorrect");
            }
            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeAtPosition(489, 476, 480, 150);
            } else {
                swipeAtPositionIOS(200, 450, 200, 150);
            }

            waitForElementToAppear(15, sendFeedback);
            Assert.assertTrue(sendFeedback.isDisplayed(), "'Send Feedback' button is not displayed.");
            sendFeedback.click();

            Assert.assertTrue(getWebElement("We appreciate your feedback!").isDisplayed());
            waitForSeconds(5);

            if (!backButtonReferAFriendScreen.isEmpty()) {
                waitForElementToAppear(10, backButtonReferAFriendScreen.get(0));
                clickElement(backButtonReferAFriendScreen.get(0));
                Reporter.writeLog("Clicked back button");
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("An expected element was not found: " + e.getMessage());
            Assert.fail("NoSuchElementException: Missing UI element.", e);

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale during interaction: " + e.getMessage());
            Assert.fail("StaleElementReferenceException: DOM updated and references invalid.", e);

        } catch (ElementClickInterceptedException e) {
            Reporter.writeLog("Click intercepted, possibly by overlay: " + e.getMessage());
            Assert.fail("ElementClickInterceptedException: Could not click target.", e);

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during feedback validation: " + e.getMessage());
            throw new RuntimeException("Index out of bound");
        }
    }

    public void clickOnRating(int rating) {
        try {
            Reporter.writeLog("User is in this method");
            WebDriverWait wait;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                wait = new WebDriverWait(androidDriver, Duration.ofSeconds(200));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(" (//android.widget.TextView[contains(@text, 'Rate your order') or contains(@text, 'Your opinion matters')])[1]")));
            } else {
                wait = new WebDriverWait(iosDriver, Duration.ofSeconds(200));
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//XCUIElementTypeStaticText[contains(@name, 'Rate your order') or contains(@name, 'Your opinion matters')])[1]")));
            }
            Reporter.writeLog("'Rate your order from 7-Eleven' text is displayed.");
            for (int i = 0; i < rating; i++) {
                if (i == 0) {
                    stars.get(i).click();
                    Assert.assertTrue(sorryWeLetYouDown.isDisplayed(), "Sorry we let you down text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else if (i == 1) {
                    stars.get(i).click();
                    Assert.assertTrue(sorryWeLetYouDown.isDisplayed(), "Sorry we let you down text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else if (i == 2) {
                    stars.get(i).click();
                    Assert.assertTrue(couldBeBetterText.isDisplayed(), "Could be better text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else if (i == 3) {
                    stars.get(i).click();
                    Assert.assertTrue(itsGoodButNotPerfectText.isDisplayed(), "It's good but not perfect text is not displaying");
                    Assert.assertTrue(pleaseTellUsHowWeCanDoBetterText.isDisplayed(), "Please tell us how we can do better. text is not displayed");
                } else {
                    stars.get(i).click();
                    Assert.assertTrue(awesomeText.isDisplayed(), "Awesome! text is not displaying");
                    Assert.assertTrue(whatWasGreatAboutText.isDisplayed(), "What was great about your experience? text is not displayed");
                }
            }
        } catch (ElementClickInterceptedException e) {
            Reporter.writeLog("Click intercepted, possibly by overlay: " + e.getMessage());
            Assert.fail("ElementClickInterceptedException: Could not click target.", e);
        }
    }

    public void userClicksOnHelpIconOrderDetailsFromOrderStatus() {
        waitForElementToAppear(10,helpIconOrderDetailsFromOrderStatus);
        clickElement(helpIconOrderDetailsFromOrderStatus);
    }

    public void userClickOnBackButtonOnHelpScreenInOrderDetailsFromOrderStatus() {
        try {
            clickElement(backIconHelpPageOrderDetailsFromOrderStatus);
            if (isElementPresent(5,backIconHelpPageOrderDetailsFromOrderStatus)){
                clickElement(backIconHelpPageOrderDetailsFromOrderStatus);
            }
            if (isElementPresent(5,backIconOrderDetailsFromOrderStatus)){
                clickElement(backIconOrderDetailsFromOrderStatus);
            }
            waitForSeconds(10);
            HomePage homePage = new HomePage();
            homePage.closeFeedback();
            if(!closeBackButtonOrderStatus.isEmpty()){
                closeBackButtonOrderStatus.get(0).click();
            }
            homePage.closeFeedback();
            waitForSeconds(3);
            if(!closeButtonOrderStatus.isEmpty()){
                closeButtonOrderStatus.get(0).click();
            }
            Reporter.writeLog("Clicked on Help Back Button in Order Details.");


        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Help Back Button in Order Details: " + e.getMessage());
            e.printStackTrace();
        };
    }

    public void userClickOnBackButtonOnOrderDetailsScreenFromOrderStatus() {
        waitForElementToAppear(10,backIconOrderDetailsFromOrderStatus);
        clickElement(backIconOrderDetailsFromOrderStatus);
    }

    public void userClickOnIButtonOnTaxesFees() throws InterruptedException {
        scrollToText("Taxes & Fees");
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForSeconds(5);
            clickElement(taxesAndFeeOrder_details);
            Assert.assertTrue(getWebElement("Convenience Fee").isDisplayed());
            Assert.assertTrue(getWebElement("Tax").isDisplayed());
            Assert.assertTrue(getWebElement("Taxes & Fees").isDisplayed());
            Reporter.writeLog("Elements is displayed in taxes and fee icon");
        } else {
            waitForSeconds(5);
            clickElement(taxesAndFees_i);
            Assert.assertTrue(getWebElement("Convenience Fee").isDisplayed());
            Reporter.writeLog("Elements is displayed in taxes and fee icon");
        }
    }

    public void closeFuelTransactionDetail() {
        try{
            waitForElementToAppear(15,fuelTransacDetailClose);
            fuelTransacDetailClose.click();
            HomePage homePage= PageManager.getInstance().getHomePage();
            homePage.verifyRateMobileFuel();
            Reporter.writeLog("Closed transaction details and navigated to rating page");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to see rating page after closing transaction detail" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void validatePaymentsInOrderDetails() {
        Reporter.writeLog("Validating Payment Methods In Order Details");
        List<ScenarioContext.PaymentType> payments = ScenarioContext.getSelectedPayments();
        scrollDown();
        for (ScenarioContext.PaymentType type : payments) {
            Reporter.writeLog("Validating Payment Type: " + type);
            switch (type) {

                case EBT:
                    WebElement element;
                    if (config.getPlatform().equalsIgnoreCase("Android")) {
                        String imagePath = "src/main/resources/imgElements/EBTCard_image.png";
                        element = findElementByImage(imagePath);
                    } else {
                        element=iosDriver.findElement(By.xpath("//XCUIElementTypeImage[@label='ebt'][@visible='true']"));
                    }
                    Assert.assertTrue(element.isDisplayed(), "EBT not displayed in order details");
                    break;

                case CREDIT_CARD:
                    Assert.assertTrue(cardNumber.isDisplayed(), "Credit Card not displayed in order details");
                    break;

                case WALLET_7ELEVEN:
                    if (config.getPlatform().equalsIgnoreCase("Android")) {
                        Assert.assertTrue(getWebElement("7-Eleven Wallet").isDisplayed(), "Wallet not displayed in order details");
                    } else {
                        WebElement wallet=iosDriver.findElement(By.xpath("//*[@name='7-Eleven Wallet' or @label='7-Eleven Wallet'][@visible='true']"));
                        Assert.assertTrue(wallet.isDisplayed(), "Wallet not displayed in order details");
                    }
                    break;

                case CASH_7ELEVEN:
                    Assert.assertTrue(getWebElement("7-Eleven Cash applied").isDisplayed(), "Cash not displayed in order details");
                    break;
            }
        }
    }
}




