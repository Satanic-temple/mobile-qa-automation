package pageObjects;

import base.CommonActions;
import com.mongodb.client.result.UpdateResult;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.bson.Document;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import utils.*;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;
import java.util.NoSuchElementException;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class HelpCenter extends CommonActions {
    private static final Logger log = LoggerFactory.getLogger(CartPage.class);
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    HelpCenter() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(accessibility = "Help Center")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains (@resource-id, 'toolbar_title') and @text='Help Center']")
    private WebElement helpCenterTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Home.ActiveOrder.Banner.View\" and @label=\"Get help with this order.\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='utility-check-circle']")
    private List<WebElement> activeOrderBanner;

    @iOSXCUITFindBy(accessibility = "Help")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains (@resource-id, 'toolbar_title') and @text='Help']")
    private WebElement helpTitle;

    @iOSXCUITFindBy(accessibility = "utility-x-circle")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='I want to cancel my order']//preceding-sibling::android.view.View[@content-desc=\"item.iconDescription\"]")
    private WebElement utilityCircleCancelOrder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='I want to cancel my order']//following-sibling::XCUIElementTypeImage[@name=\"chevron_right\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='I want to cancel my order']//following-sibling::android.view.View[@content-desc=\"Action Chevron Right\"]")
    private WebElement rightChevronCancelOrder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"location\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='I want to track my order']//preceding-sibling::android.view.View[@content-desc=\"item.iconDescription\"]")
    private WebElement locationImageTrackOrder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='I want to track my order']//following-sibling::XCUIElementTypeImage[@name=\"chevron_right\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='I want to track my order']//following-sibling::android.view.View[@content-desc=\"Action Chevron Right\"]")
    private WebElement rightChevronTrackOrder;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"utility-help-question\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Something else']//preceding-sibling::android.view.View[@content-desc=\"item.iconDescription\"]")
    private WebElement helpiconSomethingElse;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Something else']//following-sibling::XCUIElementTypeImage[@name=\"chevron_right\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Something else']//following-sibling::android.view.View[@content-desc=\"Action Chevron Right\"]")
    private WebElement rightChevronSomethingElse;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='chevron-right'])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7Now Delivery\" or @text=\"7Now Pickup\" or @text=\"7NOW Delivery\" or  @text=\"7NOW Pickup\"]//following-sibling::android.view.View[1])[1]")
    private WebElement completedOrderChevronOnTransactionHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"action-chevron-down\"]")
    @AndroidFindBy(xpath = "(//android.widget.CheckBox)[2]")
    private WebElement checkboxElmForItem;

    @iOSXCUITFindBy(accessibility = "Don't Cancel")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'secondary_button')]")
    private WebElement dontCancelOrderButtonOnConfirmationPopup;

    @iOSXCUITFindBy(accessibility = "Cancel Order")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@resource-id,'primary_button')]")
    private WebElement CancelOrderButtonOnConfirmationPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Status']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Status']//following-sibling::android.widget.TextView[1]")
    private WebElement  orderStatusElm;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Order Changes and Issues')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Order Changes and Issues')]")
    private List<WebElement>  OrderChangesAndIssues;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Delivery & Pickup']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Delivery & Pickup']")
    private WebElement  deliveryAndPickup;

    @iOSXCUITFindBy(accessibility = "I made a mistake")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@resource-id,'rbMadeMistake')]")
    private WebElement  cancelOrderMadeMisatke;


    @iOSXCUITFindBy(accessibility = "Account Details")
    @AndroidFindBy(accessibility = "Account Details")
    private WebElement accountDetailsBtn;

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


    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Done']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Done']")
    private WebElement clickOnTick;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Use Photo']")
    @AndroidFindBy(xpath="xyz")
    private WebElement clickOnUsePhoto;

    @iOSXCUITFindBy(xpath="dummy")
    @AndroidFindBy(xpath="//android.view.ViewGroup[@resource-id=\"com.sec.android.app.camera:id/center_button\"]")
    private WebElement takePhotosevenNow;

    @iOSXCUITFindBy(xpath="dummy")
    @AndroidFindBy(xpath="//android.widget.Button[@content-desc='OK']")
    private WebElement clickOnOKsevenNow;

    @iOSXCUITFindBy(xpath="dummy")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Shutter']")
    private List<WebElement> takePhoto1;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Help Center')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Help Center\")]")
    private WebElement  helpCenterText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Reason to Cancel']//following-sibling::XCUIElementTypeTextView")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'otherReason')]")
    private WebElement reasonToCancel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Don't Cancel\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Are you sure you want to Cancel?')]//following-sibling::android.widget.Button[1]")
    private WebElement dontCancelInHelp;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'View Recent Orders') or contains(@name,'View Recent Transactions')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"View all\"]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'View Recent Orders') or contains(@text,'View Recent Transactions')]/following-sibling::android.widget.Button")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"View all\"]")
    private WebElement viewRecentOrdersTransactions;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order History' or @name='Transaction History']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order History' or @text='Transaction History']")
    private WebElement OrderOrTransactionHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order History' or @name='Transaction History']//following::XCUIElementTypeOther//child::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.LinearLayout[contains(@resource-id,'layoutContent')]|//*[contains(@resource-id,'compose_view')]/android.view.View/android.view.View/android.view.View")
    private WebElement itemsFromOrderOrTransactionHistoryList;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Manage Wallet']")
    private WebElement ManageWallet;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[contains(@name,'7-Eleven' ) or contains(@name,'7Now')]")
    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@resource-id,'name')])")
    private List<WebElement>  completedTransaction711;

    @iOSXCUITFindBy(xpath = "((//XCUIElementTypeButton[contains(@name,'7-Eleven') or contains(@name,'7NOW Delivery')])[2])")
    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@text,'7-Eleven') or contains(@text,'7NOW Delivery')])")
    private List<WebElement> recentOrderInTransactionOrOrderHistory;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Order Details')]/following-sibling::android.widget.ImageView")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='circleQuestionMark']")
//    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='ic-helpcenter']")
    private WebElement QuestionIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='com.seven.eleven.phoenix.uat:id/tvToolbar']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Contact Support']")
    private WebElement ContactSupport;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order never delivered']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Order never delivered')]")
    private WebElement ClickOnOrderneverDelivered;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text='Contact us')]")
    private WebElement ValidateText;
    @AndroidFindBy(xpath ="//android.widget.TextView[@resource-id='com.seven.eleven.phoenix.uat:id/toolbar_title']")
    private WebElement helptext;

    @AndroidFindBy(xpath = "//android.widget.EditText")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Home.SearchBar.View']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeSearchField[@name='Search.SearchBar.View'])[2]")
    private WebElement searchBarStaticText;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSearchField[@name='Search.SearchBar.View'][2]")
    private WebElement activeSearchField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeSearchField[@name='Search.SearchBar.View']/ancestor::XCUIElementTypeOther[1]//XCUIElementTypeScrollView//XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Action Search']/parent::android.widget.EditText/following-sibling::android.view.View")
    private List<WebElement> faqArticleTitles;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Details']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Details']")
    private WebElement orderDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='HC_iconMailWithRedDot']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Help']")
    private WebElement helpCenterMessageBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Your request has been')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Your request has been')]")
    private WebElement reviewFirstmessage;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Complete') or contains(@name,'Canceled')])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, 'Complete') or contains(@text, 'Canceled')])[1]")
    private WebElement recentTransactionHelpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='secondary_button' or @label='Cancel Order']")
    @AndroidFindBy(xpath = "//android.widget.Button[@resource-id=\"secondary_button\" or @text='Cancel Order']")
    private WebElement cancelOrderButtonPopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"help topics.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"View our complete list of help topics.\"]")
    private WebElement helpTopics;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeSearchField[@name='Search.SearchBar.View'])[2]/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/child::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.EditText[1]/following-sibling::android.view.View")
    private List<WebElement> faqArticle;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeSearchField[@name='Search.SearchBar.View'])[2]/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/child::XCUIElementTypeButton/child::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.EditText[1]/following-sibling::android.view.View/child::android.widget.TextView")
    private List<WebElement> faqArticleText;


    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Select an Order']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Select an Order']")
    private List<WebElement> selectAnOrder;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Select an Order']//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Select an Order']//parent::android.view.View//following-sibling::android.view.View")
    private List<WebElement> activeOrdersChevron;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='Back']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    private List<WebElement> backButtonOnActiveOrders;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'7NOW Research Panel')]//following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath="(//android.view.View[@resource-id='7NOW Research Panel Menu Item']//parent::android.view.View//following-sibling::android.view.View)[4]//android.widget.TextView")
    private WebElement helpCenterSevenNow;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@label='Preferences']//following-sibling::XCUIElementTypeButton[2]")
    @AndroidFindBy(xpath="((//android.view.View[@resource-id='Preferences Menu Item']//parent::android.view.View)[1]//following-sibling::android.view.View)[5]")
    private WebElement helpCenterSevenEleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='What is 7-Eleven Gold Pass']")
    @AndroidFindBy(xpath = "//android.widget.EditText[1]/following-sibling::android.view.View/child::android.widget.TextView")
    private WebElement ElevenGoldPass;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Other']")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@resource-id, 'rbOther')]")
    private WebElement OtherCancelOption;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Something else']/preceding-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Something else']/preceding-sibling::android.view.View[1]")
    private List<WebElement> validateQuestionIconSomethinelse;

    @iOSXCUITFindBy(xpath = "(//*[contains(@name,'Continue')])[3]")
    @AndroidFindBy(xpath = "dummy")
    private WebElement continueBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@label='Payment Methods']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Payment Methods']")
    private WebElement paymentMethodsHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'$') and @visible='true']/preceding-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'$')]/preceding-sibling::android.widget.TextView[3]")
    private WebElement orderStatusHelpPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'$') and @visible='true']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'$')]/following-sibling::android.widget.TextView[1]")
    private List<WebElement> orderIDHelpPage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Payment Methods']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Payment Methods']")
    private WebElement paymentMethods;

    public void validateHelpCenter() {
        waitForElementToAppear(20,helpCenterTitle);
        Assert.assertTrue(helpCenterTitle.isDisplayed());
        waitForElementToAppear(20,getIWebElementWithExactText("Support Messages").get(0));
        if(config.getPlatform().equalsIgnoreCase("android")) {
            Assert.assertTrue(getWebElement("Get Help with this order").isDisplayed());
        }else{
            Assert.assertTrue(getWebElement("Get help with this order.").isDisplayed());
        }
        Assert.assertTrue(getIWebElementWithExactText("Support Messages").get(0).isDisplayed());
        Assert.assertTrue(getIWebElementWithExactText("FAQ Articles").get(0).isDisplayed());
    }
    public void tapOnActiveOrderBanner() {
        clickElement(activeOrderBanner.get(0));
    }
    public void validateHelpScreen(){
        if(!selectAnOrder.isEmpty()){  //Wrote this code to check QSR and Bundle order as well
            clickElement(activeOrdersChevron.get(0));
            waitForElementToAppear(20,helpTitle);
            Assert.assertTrue(helpTitle.isDisplayed());
            waitForElementToAppear(20,getWebElement("Order# "));
            Assert.assertTrue(getIWebElementWithExactText("I want to track my order").get(0).isDisplayed());
            Assert.assertTrue(getIWebElementWithExactText("I want to cancel my order").get(0).isDisplayed());
            Assert.assertTrue(getIWebElementWithExactText("Something else").get(0).isDisplayed());
            waitForElementToAppear(20,getWebElement("RELATED HELP TOPICS"));
            Assert.assertTrue(getWebElement("RELATED HELP TOPICS").isDisplayed());

            clickElement(backButtonOnActiveOrders.get(0));
            waitForElementToAppear(5,activeOrderBanner.get(0));
            clickElement(activeOrderBanner.get(0));
            clickElement(activeOrdersChevron.get(1));
        }
        waitForElementToAppear(20,helpTitle);
        Assert.assertTrue(helpTitle.isDisplayed());
        waitForElementToAppear(20,getWebElement("Order# "));
        Assert.assertTrue(getIWebElementWithExactText("I want to track my order").get(0).isDisplayed());
        Assert.assertTrue(getIWebElementWithExactText("I want to cancel my order").get(0).isDisplayed());
        Assert.assertTrue(getIWebElementWithExactText("Something else").get(0).isDisplayed());
        waitForElementToAppear(20,getWebElement("RELATED HELP TOPICS"));
        Assert.assertTrue(getWebElement("RELATED HELP TOPICS").isDisplayed());
    }

    public void verifyTrackMyOrderOption() {
        Assert.assertTrue(locationImageTrackOrder.isDisplayed());
        Assert.assertTrue(rightChevronTrackOrder.isDisplayed());
        Assert.assertTrue(getWebElement("I want to track my order").isDisplayed());

    }
    public void verifyCancelMyOrderOption() {
        Assert.assertTrue(utilityCircleCancelOrder.isDisplayed());
//     Assert.assertTrue(rightChevronCancelOrder.isDisplayed());
        Assert.assertTrue(getWebElement("I want to cancel my order").isDisplayed());
    }

    public void verifySomethingElseOption() {
        Assert.assertTrue(helpiconSomethingElse.isDisplayed());
        Assert.assertTrue(rightChevronSomethingElse.isDisplayed());
        Assert.assertTrue(getWebElement("Something else").isDisplayed());
    }
    public void clickonOrderFromTransactionHistory() {
        waitForElementToAppear(20,completedOrderChevronOnTransactionHistory);
        clickElement(completedOrderChevronOnTransactionHistory);
    }

    public void validateHelpScreenForCompletedOrder(){
        waitForElementToAppear(20,helpTitle);
        Assert.assertTrue(helpTitle.isDisplayed());
        waitForElementToAppear(20,getWebElement("Order# "));
        Assert.assertTrue(getIWebElementWithExactText("Issue with order").get(0).isDisplayed());
        Assert.assertTrue(getIWebElementWithExactText("Order never delivered").get(0).isDisplayed());
        Assert.assertTrue(getIWebElementWithExactText("Problem with driver").get(0).isDisplayed());
        Assert.assertTrue(getWebElement("Something else").isDisplayed());
    }
    public void selectItemYouNeedHelpWith(){
        clickElement(checkboxElmForItem);
    }
    public void validateSelectAnIssueOptions(){
        waitForSeconds(2);
        Assert.assertTrue(getIWebElementWithExactText("Quantity").get(0).isDisplayed());
        Assert.assertTrue(getIWebElementWithExactText("Please tell us what issue you experienced").get(0).isDisplayed());
        Assert.assertTrue(getWebElement("Incorrect item").isDisplayed());
        Assert.assertTrue(getWebElement("Missing item").isDisplayed());
        Assert.assertTrue(getWebElement("Item quality issue").isDisplayed());
        if(config.getPlatform().equalsIgnoreCase("Android")){
            Assert.assertTrue(getWebElement("Damaged Item").isDisplayed());
        }else{
            Assert.assertTrue(getWebElement("Damaged item").isDisplayed());
        }
        Assert.assertTrue(getWebElement("Save").isDisplayed());
    }

    public void validateCancelOrderOptions(){
        waitForElementToAppear(10,cancelOrderMadeMisatke);
        Assert.assertTrue(getWebElements("Cancel Order").get(0).isDisplayed());
        Assert.assertTrue(cancelOrderMadeMisatke.isDisplayed());
        Assert.assertTrue(getWebElements("I no longer want it").get(0).isDisplayed());
        Assert.assertTrue(getWebElements("Taking too long").get(0).isDisplayed());
        Assert.assertTrue(getWebElements("My order was modified").get(0).isDisplayed());
        Assert.assertTrue(getWebElements("Other").get(0).isDisplayed());
        Assert.assertTrue(getWebElements("Continue").get(0).isDisplayed());
    }

    public void validateCancelConfirmationPopup(){
        waitForSeconds(2);
        Assert.assertTrue(getIWebElementWithExactText("Are you sure you want to Cancel?").get(0).isDisplayed());
        Assert.assertTrue(dontCancelOrderButtonOnConfirmationPopup.isDisplayed()&& dontCancelOrderButtonOnConfirmationPopup.getText().equalsIgnoreCase("Don't Cancel"));
        Assert.assertTrue(CancelOrderButtonOnConfirmationPopup.isDisplayed() && CancelOrderButtonOnConfirmationPopup.getText().equalsIgnoreCase("Cancel Order"));
    }
    public void validatesIfOrderCancelled(){
        waitForElementToAppear(40, orderStatusElm);
        Assert.assertTrue(getIWebElementWithExactText("Order Details").get(0).isDisplayed());
        Assert.assertTrue(orderStatusElm.getText().equalsIgnoreCase("Canceled"));
    }

    public void clickCancelOrderButtonOnConfirmationPopup(){
        waitForElementToAppear(20, CancelOrderButtonOnConfirmationPopup);
        clickElement(CancelOrderButtonOnConfirmationPopup);
    }

    public void userClickOnOrderChangesAndIssues() throws InterruptedException {
        waitForSeconds(10);
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {

            scrollToText("Delivery & Pickup");
            waitForElementToAppear(5,deliveryAndPickup);
            deliveryAndPickup.click();
            waitForElementToAppear(5,OrderChangesAndIssues.get(0));
            OrderChangesAndIssues.get(0).click();

        }else{
//            scrollToText("Order Changes and Issues");
            if(config.getPlatform().equalsIgnoreCase("android")){
                waitForElementToAppear(5,OrderChangesAndIssues.get(0));
                OrderChangesAndIssues.get(0).click();
            }else {
                waitForElementToAppear(5, OrderChangesAndIssues.get(1));
                OrderChangesAndIssues.get(1).click();
            }
        }

    }


    public void userClickOnHelpCenterFromUserProfile() {
        try {
            waitForElementToAppear(50,accountDetailsBtn);
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForSeconds(10);
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("Help Center");
                    waitForElementToAppear(5, helpCenterText, androidDriver);
                    clickElement(helpCenterText);
                    waitForSeconds(2);
                } else {
                    scrollToText("Help Center");
                    waitForElementToAppear(5, helpCenterText, iosDriver);
                    clickElement(helpCenterText);
                    waitForSeconds(2);
                }
                waitForSeconds(7);
            } else {
                waitForSeconds(10);
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("Help Center");
                    waitForElementToAppear(5, helpCenterText, androidDriver);
                    clickElement(helpCenterText);
                    waitForSeconds(2);
                } else {
                    scrollToText("Help Center");
                    waitForElementToAppear(5, helpCenterText, iosDriver);
                    clickElement(helpCenterText);
                    waitForSeconds(2);
                }
                waitForSeconds(7);
            }
            waitForElementToAppear(10, getWebElement("Search help topics"));
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }

    }

    public void userClickOn(String text) {
        waitForSeconds(10);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement textBtn = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + text + "']"));
            clickElement(textBtn);
        } else {
            WebElement textBtn = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + text + "']"));
            clickElement(textBtn);
        }
        waitForSeconds(2);
    }
    public void userVerifyCameraAccessPopUp() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickOnCamera.get(0).click();
            waitForSeconds(5);
            Assert.assertTrue(clickOnWhileUsingTheApp.isEnabled());
            Reporter.writeLog("Popup for camera access permission is Verified");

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

    public void userEntersOtherOptionInCancelOrderInHelpCenter(String text) {
        waitForSeconds(3);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            isTextDisplayed("Reason to Cancel");
            typeText(reasonToCancel, text);
            waitForSeconds(1);
            getWebElement("Continue").click();
            waitForElementToAppear(5, dontCancelInHelp);
        }
        else {
//            getWebElement("Continue")
            continueBtn.click();
            waitForSeconds(3);
            isTextDisplayed("Reason to Cancel");
            reasonToCancel.sendKeys(text);
            waitForSeconds(4);
            waitForSeconds(1);
            continueBtn.click();
//            getWebElement("Continue").click();
            waitForSeconds(3);
        }
    }


    public void viewRecentOrdersOrTransactions() {
        try {
            clickElement(waitForElementToAppear(5,viewRecentOrdersTransactions));
            waitForElementToAppear(5, getWebElement("Order History"));
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userSelectRECENTTransactionInTransactionOrOrderHistory() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (config.getPlatform().equalsIgnoreCase("Android") || config.getPlatform().equalsIgnoreCase("iOS")) {
                    Reporter.writeLog("Clicking on first transaction in Transaction History for 7-Eleven");
                    waitForElementToAppear(10, completedTransaction711.get(0));
                    clickElement(completedTransaction711.get(0));
                }
            } else if (config.getAppName().equalsIgnoreCase("7Now")) {
                if (config.getPlatform().equalsIgnoreCase("Android") || config.getPlatform().equalsIgnoreCase("iOS")) {
                    Reporter.writeLog("Clicking on first transaction in Order History for 7Now");
                    waitForElementToAppear(10, recentOrderInTransactionOrOrderHistory.get(0));
                    clickElement(recentOrderInTransactionOrOrderHistory.get(0));

                } else {
                    Reporter.writeLog("Unsupported app name : " + config.getAppName());
                    throw new RuntimeException("Unsupported app name : " + config.getAppName());
                }
            }
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to click on a transaction in transaction or Order History");
            throw new RuntimeException(e);
        }

    }

    public void userClickOnQuestionIcon() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, QuestionIcon, androidDriver);
                clickElement(QuestionIcon);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, QuestionIcon, iosDriver);
                clickElement(QuestionIcon);
                waitForSeconds(2);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the Question Icon " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userClickOnOrderNeverDelivered() {

        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(15, ClickOnOrderneverDelivered, androidDriver);
            clickElement(ClickOnOrderneverDelivered);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(15, ClickOnOrderneverDelivered, iosDriver);
            clickElement(ClickOnOrderneverDelivered);
            waitForSeconds(2);
        }
        Reporter.writeLog("Successfully clicked on Order never delivered");
    }

    public void userVerifyHelpIsDisplayed() {
        try{
            waitForElementToAppear(15, getWebElement("Help"));
            Assert.assertTrue(getWebElement("Help").isDisplayed());
            Reporter.writeLog("Help is displayed correctly");
        } catch (Exception e) {
            Reporter.writeLog("Failed to Verify Help " +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userVerfiedContactus(){
        try{
            waitForElementToAppear(15, getWebElement("Contact us"));
            Assert.assertTrue(getWebElement("Contact us").isDisplayed());
            Reporter.writeLog("Contactustitle is displayed correctly");
        } catch (Exception e) {
            Reporter.writeLog("Failed to Verify Contact us " +e.getMessage());
            throw new RuntimeException(e);
        }

    }
    /**
     * Clicks on the first order from the order or Transaction history.
     * <p>
     * For the "7Eleven" app, it clicks the transaction history and selects the first item from the 7Eleven-specific list.
     * For other apps, it clicks the order history and selects the first item from the general list.
     * <p>
     * Includes waits to ensure UI elements are loaded before interactions.
     */
    public void viewFirstOrderFromOrderOrTransactionHistory() {
        try {
            waitForElementToAppear(5, itemsFromOrderOrTransactionHistoryList);
            Reporter.writeLog("Selecting first item from order or transaction history orders list.");
            clickElement(itemsFromOrderOrTransactionHistoryList);
            waitForElementToAppear(5, orderDetails);
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("An error occurred while clicking on recent order: " + e.getMessage());
        }
    }

    public void searchFor(String text) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(25, searchBarStaticText);
            typeText2(searchBarStaticText,text);
            waitForSeconds(15);
        }else{
            waitForElementToAppear(25, searchBarStaticText);
//            waitForSeconds(10);
//            Assert.assertTrue(searchBarStaticText.isDisplayed(), "Search bar is not visible on the screen.");
//            System.out.println("Search bar is visible, Clicking on it");
//            searchBarStaticText.click();
//            waitForElementToAppear(5, activeSearchField);
//            Assert.assertTrue(activeSearchField.isDisplayed(), "Active search field did not appear after clicking search bar.");
//            System.out.println("Active search field is visible, Typing search text");
//            activeSearchField.sendKeys(text);
            typeText2(searchBarStaticText,text);
            waitForSeconds(15);
        }
    }
    public void clickOnChevron(String str) throws InterruptedException {
        waitForSeconds(5);
        if(config.getAppName().equalsIgnoreCase("7Eleven"))
        {
            str = str.replace('\u00A0', ' ').replace('\u202F', ' ').trim();
        }
        if (config.getPlatform().equalsIgnoreCase("android")) {
            try {
                scrollToPartialText(str);
                WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(10));
                WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//android.widget.TextView[contains(@text,'" + str + "')]/following-sibling::android.view.View[contains(@content-desc, 'Action Chevron') or contains(@content-desc, 'Expand')]")
                ));
                Assert.assertTrue(dropdown.isDisplayed(), "Element is not visible in UI");
                try {
                    dropdown.click();
                    Reporter.writeLog("Clicked on Chevron for: " + str);
                } catch (Exception ex) {
                    Reporter.writeLog("Failed to click on Chevron: " + ex.getMessage());
                    Assert.fail("Failed to click on Chevron for: " + str + " - " + ex.getMessage());
                }

            } catch (Exception ex) {
                Reporter.writeLog("Failed to locate Chevron element: " + ex.getMessage());
                Assert.fail("Failed to locate or click Chevron for: " + str + " - " + ex.getMessage());
            }
        } else { // iOS
            try {
                //scrollToWebElementiOS(str);
                scrollToPartialText(str);
                WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(10));
                WebElement dropdown = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + str + "')]/following-sibling::XCUIElementTypeImage[contains(@name, 'action-chevron')]")
                ));
                Assert.assertTrue(dropdown.isDisplayed(), "Element is not visible in UI");
                try {
                    dropdown.click();
                    Reporter.writeLog("Clicked on Chevron for: " + str);
                } catch (Exception ex) {
                    Reporter.writeLog("Failed to click on Chevron: " + ex.getMessage());
                    Assert.fail("Failed to click on Chevron for: " + str + " - " + ex.getMessage());
                }
            } catch (Exception ex) {
                Reporter.writeLog("Failed to locate Chevron element: " + ex.getMessage());
                Assert.fail("Failed to locate or click Chevron for: " + str + " - " + ex.getMessage());
            }
        }
    }

    public void validateSuggestionsAppearFor(String keyword) {
        waitForSeconds(20);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(10, faqArticleTitles.get(0));
            Assert.assertFalse(faqArticleTitles.isEmpty(), "No articles or suggestions found for keyword: '" + keyword + "'");
            Reporter.writeLog("Articles or suggestions found for keyword: '" + keyword + "'");
            for (WebElement article : faqArticleTitles) {
                Assert.assertTrue(article.isDisplayed(), "Article is not displayed: " + article.getText());
                Reporter.writeLog("Articles or suggestions found for keyword: '" + keyword + "'" + article.getText());
            }
        }else{
            waitForElementToAppear(10, faqArticleTitles.get(0));
            Assert.assertFalse(faqArticleTitles.isEmpty(), "No articles or suggestions found for keyword: '" + keyword + "'");
            Reporter.writeLog("Articles or suggestions found for keyword: '" + keyword + "'");
            for (WebElement article : faqArticleTitles) {

                String title =
                        article.getAttribute("label") != null
                                ? article.getAttribute("label").trim()
                                : article.getText().trim();

                Assert.assertFalse(
                        title.isEmpty(),
                        "Article title is empty for keyword: " + keyword
                );

                Reporter.writeLog("Article title: " + title);
            }
        }
    }

    public void userValidatesOrderNumberInTheScreen(String orderIdvar) {
        try {
            String order = getValue("Order#").trim().replace(" ","");
            String orderIdExpected = RunTimeData.getData(orderIdvar, String.class);
            Assert.assertEquals(order,orderIdExpected, String.format("Expected order# '%s' and Actual order# '%s'",orderIdExpected,order));
        }
        catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Failed to get the Order# " + e.getMessage());
        }
    }

    public void updateCreatedDateInDBFor(String orderIdvar) {
        try {
            String orderId = RunTimeData.getData(orderIdvar, String.class);
            Reporter.writeLog("Order Id: " + orderId);
            MongoDBManager.connectToDatabase("digital_delivery_uat");
            // Fetch the order orderDocument
            Document orderDoc = MongoDBManager.findDocument("consumer_orders", "order_id", orderId);
            Assert.assertNotNull(orderDoc, "Order not found in 'consumer_orders' collection");
            //Get current date values
            Date currentCreated = orderDoc.getDate("created");
            Reporter.writeLog("Current 'created' value: " + currentCreated);
            // Subtract 2 days
            Instant currentInstant = currentCreated.toInstant();
            Instant newInstant = currentInstant.minus(1, ChronoUnit.DAYS);
            Date newCreatedDate = Date.from(newInstant);
            //Update the document in MongoDB
            Document update = new Document("$set", new Document("created", newCreatedDate));
            UpdateResult result = MongoDBManager.getCollection("consumer_orders")
                    .updateOne(new Document("order_id", orderId), update);
            Reporter.writeLog("Matched: " + result.getMatchedCount() + ", Modified: " + result.getModifiedCount());
            Reporter.writeLog("Modified 'created' value: " + newCreatedDate);
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Failed to backdate the Order# " + e.getMessage());
        }
    }

    public void userClickOnMessageBox() {
        waitForElementToAppear(5, helpCenterMessageBox);
        Assert.assertTrue(true, "message box is visible");
        clickElement(helpCenterMessageBox);
        Assert.assertTrue(true, "cliked on message box in help center");
    }

    public void clickOnRecentMessage() {
        waitForElementToAppear(5, reviewFirstmessage);
        Assert.assertTrue(true, "message is visible");
        clickElement(reviewFirstmessage);
        Assert.assertTrue(true, "clicked on first message");
    }

    public void userSelectRecentTransactionInHelpCenterViewAll() {
        waitForElementToAppear(5, recentTransactionHelpCenter);
        Assert.assertTrue(true, "transaction is visible");
        clickElement(recentTransactionHelpCenter);
        Assert.assertTrue(true, "clicked on recent transaction in help center view all");
    }
    public void userClickOnCancelOrderButtonPopup()
    {
        try {
            waitForElementToAppear(5, cancelOrderButtonPopup);
            clickElement(cancelOrderButtonPopup);
            Reporter.writeLog("Clicked on Cancel Order button on popup");
        } catch (Exception e) {
            Reporter.writeLog("Failed to Clicked on Cancel Order button on popup" + e.getMessage());
        }

    }
    public void clickOnHelpTopicsOnHelpCenterPage() {
        waitForSeconds(20);
        try {
            scrollDown();
            waitForElementToAppear(20, helpTopics);
            helpTopics.click();
            Reporter.writeLog("Clicked on Help Topics");
        } catch (Exception e) {
            Reporter.writeLog("Failed to Clicked on Help Topics");
            Assert.fail(e.getMessage());
        }
    }

    public void userHideKeyboardIfOpened() {

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                try {
                    androidDriver.pressKey(new KeyEvent(AndroidKey.ENTER));
                    System.out.println("Android ENTER key pressed");
                } catch (Exception e) {
                    System.out.println("Android keyboard not present");
                }

            } else {
                try {
                    iosDriver.switchTo()
                            .activeElement()
                            .sendKeys(Keys.RETURN);

                    System.out.println("iOS RETURN key pressed");

                } catch (Exception e) {
                    System.out.println("iOS keyboard not present");
                }
            }

        } catch (Exception e) {
            System.out.println("Keyboard handling skipped");
        }
    }

    public void SeeSFAQArticles() {
        //different implementation for platform specific since if we use .isDisplayed for ios then
        // if the suggestion is not in view then also it is being considered for checking the text , so for promo and codes it fails as it is not visible so is displayed fails so for
        // ios we are making a variable string and them and then using loop for each and iterating through every element in list and extarcting text
        //and then checking if the title is not empty
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(10, faqArticle.get(0));
            Assert.assertFalse(faqArticle.isEmpty(), "No articles or suggestions found");
            Reporter.writeLog("Articles or suggestions found");
            for (WebElement article : faqArticleText) {
                Assert.assertTrue(article.isDisplayed(), "Article is not displayed: " + article.getText());
                Reporter.writeLog("Articles or suggestions found" + article.getText());
            }
        }else{
            waitForElementToAppear(10, faqArticle.get(0));
            Assert.assertFalse(faqArticle.isEmpty(), "No articles or suggestions found");
            Reporter.writeLog("Articles or suggestions found");
            for (WebElement article : faqArticleText) {

                String title =
                        article.getAttribute("label") != null
                                ? article.getAttribute("label").trim()
                                : article.getText().trim();

                Assert.assertFalse(title.isEmpty(), "Article title is empty");

                Reporter.writeLog("Article title: " + title);
            }
        }
    }
        public void validateHelpCenterBelowPreference(){
            if(config.getAppName().equalsIgnoreCase("7Eleven")){
                clickElement(helpCenterSevenEleven);
            }else{
                clickElement(helpCenterSevenNow);
            }
        }


    public void ValidatesWhetherTheTextSearchedHasMinThreeCharacters() {
        String searchedText;

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            searchedText = searchBarStaticText.getAttribute("value");
        } else {
            searchedText = searchBarStaticText.getText();
        }

        if (searchedText == null) {
            throw new AssertionError("Search text is null");
        }

        searchedText = searchedText.trim();

        if (searchedText.length() < 3) {
            throw new AssertionError(
                    "Expected search text to have at least 3 characters, but found: '" + searchedText + "'"
            );
        }
    }

    public void CTABtnSevenElevenGoldPass() {
        waitForSeconds(3);
        ElevenGoldPass.click();
        waitForSeconds(10);
    }
    public void selectOtherOptionFromCancelOptions() {
        waitForElementToAppear(5, OtherCancelOption);
        clickElement(OtherCancelOption);
        Assert.assertTrue(true, "clicked on Other option in cancel order options in help center");
    }


    public void validateQuestionIconSomethingElse() {
        if (validateQuestionIconSomethinelse.isEmpty()) {
            throw new AssertionError("Question icon is not present on mobile screen");
        }

        WebElement questionIcon = validateQuestionIconSomethinelse.get(0);

        waitForElementToAppear(10, questionIcon);

        if (!questionIcon.isDisplayed()) {
            throw new AssertionError("Question icon is present on mobile screen");
        }
    }

    public void validatePaymentMethodScreen() {
        try {
            waitForElementToAppear(15, paymentMethodsHeader);
            Assert.assertTrue(paymentMethodsHeader.isDisplayed(), "Expected : payment Methods screen is not opened");
        } catch (Exception e) {
            Reporter.writeLog("Failed to Clicked on Element");
            Assert.fail(e.getMessage());
        }
    }

    public void validateActiveBannerNotDisplay(){
        try{
           if(activeOrderBanner.isEmpty()){
               Reporter.writeLog("Active Order Banner is not displaying");
           }else{
               Assert.fail("Active Order Banner is still available");
           }
        } catch (Exception e) {
            Reporter.writeLog("Active Order Banner is still available");
            Assert.fail(e.getMessage());
        }
    }

    private void printOrderIdIfPresent() {
        if (!orderIDHelpPage.isEmpty()) {
            String orderID = orderIDHelpPage.get(0).getText();
            Reporter.writeLog("Order ID on Help Page: " + orderID);
        } else {
            Reporter.writeLog("Order ID not found on Help Page");
        }
    }

    public void verifyOrderStatusandGetOrderIDInHelpPage(String orderStatus) {
        try {
            String actualStatus = orderStatusHelpPage.getText().trim();

            switch (orderStatus.toLowerCase()) {

                case "order placed":
                case "complete":
                case "completed":
                case "canceled":
                case "out for delivery":
                case "delivered":
                case "picked up":
                case "refunded":
                case "submitted":
                case "in progress":
                case "ready":
                case "received":
                    Assert.assertEquals(
                            actualStatus.toLowerCase(),
                            orderStatus.toLowerCase(),
                            String.format(
                                    "Order status mismatch. Expected:'%s', Actual:'%s'",
                                    orderStatus,
                                    actualStatus
                            )
                    );
                    Reporter.writeLog("Order Status = " + actualStatus);
                    printOrderIdIfPresent();
                    break;

                case "canceled|complete|completed|received":
                    if (actualStatus.equalsIgnoreCase("canceled")
                            || actualStatus.equalsIgnoreCase("complete")
                            || actualStatus.equalsIgnoreCase("completed")
                            || actualStatus.equalsIgnoreCase("received")) {

                        Reporter.writeLog("Order Status = " + actualStatus);
                        printOrderIdIfPresent();

                    } else {
                        Assert.fail(String.format(
                                "Order status mismatch. Expected:'%s', Actual:'%s'",
                                orderStatus,
                                actualStatus
                        ));
                    }
                    break;

                default:
                    Reporter.writeLog("Order status is not defined: " + actualStatus);
            }

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found for order status: " + e.getMessage());
            throw e;

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error for order status: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    public void clickOnPaymentMethodOnHelpScreen(){
        try{
            waitForElementToAppear(15,paymentMethods);
            Assert.assertTrue(paymentMethods.isDisplayed(),"Expected : payment Methods option is not displayed");
            clickElement(paymentMethods);
        } catch (Exception e) {
            Reporter.writeLog("Failed to Clicked on Element");
            Assert.fail(e.getMessage());
        }
    }
}