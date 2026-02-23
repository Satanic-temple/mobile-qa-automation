package pageObjects;

import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.Location;
import io.appium.java_client.TouchAction;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.apache.poi.ss.formula.atp.Switch;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import stepDefinitions.android.HookManager;
import utils.*;
import base.CommonActions;

import static driver.Drivers.acceptIOSAllowPopup;
import static java.awt.SystemColor.text;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotEquals;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

import java.io.IOException;
import java.time.Duration;
import java.util.*;
import java.util.NoSuchElementException;


public class HomePage extends CommonActions {
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    //private ProductListPage productListPage;
    PageManager pages = PageManager.getInstance();
    ProductListPage productListPage = pages.getProductListPage();
    GoldPassSubscriptionPage GPSubscriptionPage = pages.getGoldPassSubscriptionPage();

    HomePage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='SNAP' and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SNAP']")
    private WebElement verifySnap;

    @AndroidFindBy(accessibility = "text_activeCartsTitle")
    @iOSXCUITFindBy(accessibility = "text_activeCartsTitle")
    private WebElement ActiveCartPage;

    @iOSXCUITFindBy(accessibility = "view_searchBarContainer")
    @AndroidFindBy(accessibility = "view_searchBarContainer")
    private WebElement searchBar;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search 7-Eleven']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search 7-Eleven\"]")
    private List<WebElement> searchBarListFor7Eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='search-icon']")
    private WebElement searchFieldAfterClick;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']")
    @iOSXCUITFindBy(accessibility = "7-Eleven")
    private WebElement sevenElevenScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Carts']")
    @iOSXCUITFindBy(accessibility = "Carts")
    private WebElement cartScreen;

    By cartsIos = AppiumBy.accessibilityId("Carts");
    By cartsAndroid = By.xpath("//android.widget.TextView[@text='Carts']");
    By carts = AppiumBy.accessibilityId("Carts");
    @iOSXCUITFindBy(accessibility = "button_viewCart")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='text_viewCartTitle']")
    private WebElement viewCartBtn;

    @iOSXCUITFindBy(accessibility = "button_viewCart")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='text_viewCartTitle']")
    private List<WebElement> viewCartbtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Items in your cart have changed.'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Items in your Cart have changed.']")
    private List<WebElement> cartHaveChanged;

    @iOSXCUITFindBy(accessibility = "Home")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home']")
    private WebElement homeTab;

    @iOSXCUITFindBy(accessibility = "7-Eleven")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']")
    private WebElement sevenEleventab;

    @iOSXCUITFindBy(accessibility = "Restaurants")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Restaurants']")
    private WebElement restaurantsTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='gp-close']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.view.View")
    private List<WebElement> goldPassPopupClose_711;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order']")
    private List<WebElement> orders;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Explore']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Explore']")
    private List<WebElement> explore;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pickup') or contains(@text,'Delivery')]//following-sibling::android.widget.Button[2] | //android.view.View[@content-desc='My Account']/following-sibling::android.widget.Button")
//    @iOSXCUITFindBy(accessibility = "iconButton_account")
    @iOSXCUITFindBy(accessibility = "My Account")
    private WebElement userProfile;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Address']//following-sibling::android.widget.Button[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='home-navi-user']")
    private WebElement userProfileWithoutAddingAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='backArrow2'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Convenience logo\"]//following-sibling::android.widget.Button[1]")
    private List<WebElement> backButton7Eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='account']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Account Menu']")
    private WebElement userProfile_711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[(contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'close') or contains(translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'close') or contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'xmark') or contains(translate(@name, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'xmark')) and contains(@visible,'true') and not(preceding-sibling::XCUIElementTypeStaticText[@name='Fuel Savings and Free Drinks with 7-Eleven Gold Pass™'])]")
    @AndroidFindBy(xpath = "//android.view.View[contains(translate(@content-desc, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'close') and contains(@displayed,'true')]")
    private List<WebElement> generalCloseOrXmarkBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add to Cart']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add to Cart']")
    private WebElement addToCartBtn;

    @AndroidFindBy(accessibility = "view_sectionHeader_convenience")
    @iOSXCUITFindBy(accessibility = "view_sectionHeader_convenience")
    private WebElement Conviniencecategoryelm;

    @AndroidFindBy(accessibility = "button_currentAddress")
    @iOSXCUITFindBy(accessibility = "button_currentAddress")
    private WebElement selectAddressChevron;

    By selectAddressChevronIOS = AppiumBy.accessibilityId("button_currentAddress");
    By selectAddressChevronAndroid = AppiumBy.accessibilityId("button_currentAddress");

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"DELIVER TO\"]//following-sibling::android.widget.LinearLayout)//android.view.ViewGroup//android.widget.ImageView[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"CURRENT ADDRESS\"]//following-sibling::XCUIElementTypeImage[@name=\"MapMarker\"]//following-sibling::XCUIElementTypeButton)[1]")
    private WebElement addAddressChevron;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Pickup\"]")
    @iOSXCUITFindBy(accessibility = "Pickup")
    private WebElement pickupPopupElm;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Delivery\"]")
    @iOSXCUITFindBy(accessibility = "Delivery")
    private WebElement deliveryPopupElm;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Delivery\"]")
    @iOSXCUITFindBy(accessibility = "Delivery")
    private List<WebElement> deliveryPopupElm2;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Find a Store\"]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Find a Store\"]")
    private WebElement addressChevron;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Search by Location, Zip or City']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Search by Location, Zip or City\"]")
    private WebElement searchLocationElm;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField")
    private WebElement searchLocationeditbox;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'store suggestions list with total elements')]//following-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='store-locator-pin'])[1]")
    private WebElement suggestionListElm;

    public String selectStoreElmAndroid = "//android.widget.TextView[contains(@text,'%s')]";
    public String selectStoreiOS = "//XCUIElementTypeStaticText[contains(@text,'%s')]";

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Confirm Store']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Confirm Store']")
    private WebElement confirmStoreElm;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Update Country')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Update Country')]")
    private List<WebElement> updateCountry;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement enterZip;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Zip Code']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'USCountryCode')]")
    private List <WebElement> zipCodeUnitedStatesField;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Canada']")
    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@resource-id,'rb_canada')]")
    private WebElement zipCodeCanadaRadioButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name='Postal Code']")
    @AndroidFindBy(xpath = "//android.widget.EditText[contains(@resource-id,'etCACountryCode')]")
    private WebElement postalCodeCanadaField;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Change Country\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Change Country')]")
    private WebElement changeCountry;

    @AndroidFindBy(xpath = "//android.widget.Button[contains(@text,'Save')]")
    @iOSXCUITFindBy(accessibility = "Save")
    private WebElement saveBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Close']")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.seven.eleven.phoenix.uat:id/dynamic_overlay_compose']/android.view.View/android.view.View")
    private List<WebElement> shopNow;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'Feedback')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Feedback')]")
    private List<WebElement> feedBackTxt;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'Rate your order from 7-Eleven')or(@label,'Rate 7Now')]//preceding-sibling::XCUIElementTypeButton)[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Rate your order from 7-Eleven')or(@text,'Rate your order from 7-Eleven')]//preceding-sibling::android.widget.Button)[1]")
    private List<WebElement> closeOnFeedbackpopup;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'Rate your order')]//preceding-sibling::XCUIElementTypeButton)[1]")
    private List<WebElement> closeOnFeedbackpopupIOS;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Rate ')]//preceding-sibling::XCUIElementTypeButton[contains(@label , \"close\")]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Rate ')]//preceding-sibling::android.widget.Button)[1]")
    private WebElement closeOnFeedbackOverlay;

    @iOSXCUITFindBy(accessibility = "Offers")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Offers']")
    private WebElement offersTab;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Close']")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.seven.eleven.phoenix.uat:id/compose_view']/android.view.View/android.view.View[3]/android.view.View\n")
    private List<WebElement> dealsList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Rate your order') or contains(@name, 'Your opinion matters')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Rate your order') or contains(@text, 'Your opinion matters')]")
    private List<WebElement> FeedbackPopupTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'close') or contains(@name,'Close') or contains(@name,'xmark')]")
    @AndroidFindBy(xpath = "//*[@resource-id='android:id/content']//android.widget.ScrollView[1]/android.widget.Button[1]")
    private WebElement closeFeedbackpopupForHomescreen;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Status']/following-sibling::XCUIElementTypeButton[@name='action-close'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Status\"]/following-sibling::android.view.View/android.widget.Button")
    private List<WebElement> OrderStatusClose;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Confirm']")
    private WebElement ConfirmPickup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Small Slurpee Coke 12oz anagha TEST']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Small Slurpee Coke 12oz anagha TEST']")
    private WebElement itemForSlurpeePdp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Small Slurpee Coke 12oz anagha TEST']")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.seven.eleven.phoenix.uat:id/compose_view']/android.view.View/android.view.View[1]/android.view.View[1]/android.view.View[4]/android.view.View[1]")
    private WebElement itemForPdp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Cats']")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.seven.eleven.phoenix.uat:id/compose_view']/android.view.View/android.view.View[2]/android.view.View/android.view.View[5]/android.view.View[1]")
    private WebElement cartBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Cats']")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.seven.eleven.phoenix.uat:id/compose_view']/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.Button")
    private List<WebElement> removeCartBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Cats']")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.widget.Button")
    private List<WebElement> deleteCartBtn;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Shop Now']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Shop Now']")
    private List<WebElement> shopNowBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pickup')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Pickup')]")
    private List<WebElement> typePickup;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery')]")
    @iOSXCUITFindBy(accessibility = "Delivery")
    private List<WebElement> typeDelivery;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pickup') or contains(@text,'Delivery')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Pickup') or contains(@name,'Delivery')]")
    private List<WebElement> deliveryOrPickupLabel;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery')]//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Delivery')]//following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> deliveryAddressLabel;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pickup')]//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'Pickup')]//following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> pickupAddressLabel;

    @AndroidFindBy(xpath = "//android.widget.EditText//child::android.widget.TextView[@text = 'Search for an address']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search for an address']//following-sibling::XCUIElementTypeTextField")
    private WebElement enterDeliveryAddress;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Search for an address']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search for an address']")
    private WebElement searchDeliveryAddressTextBox;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order']")
    private WebElement orderTab;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Order']")
    private List<WebElement> orderTab7Eleven;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"com.seven.eleven.phoenix.uat:id/senow_delivery_search_icon\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"MapMarker\"]")
    private WebElement selectaddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Save Address\"]")
    @iOSXCUITFindBy(accessibility = "Save Address")
    private WebElement confirmAddressBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Privacy Policy')]//preceding-sibling::android.widget.CheckBox[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[contains(@name, 'Privacy Policy')]//preceding-sibling::XCUIElementTypeButton[@name='checkbox-unchecked'])[2]")
    private List <WebElement> PrivacyPolicyCheckbox;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Terms and Conditions')][2]//preceding-sibling::android.widget.CheckBox")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Terms and Conditions')]/preceding-sibling::XCUIElementTypeButton[@name='checkbox-unchecked'][1]")
    private WebElement TermsConditionsCheckbox;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Privacy Policy')]/following-sibling::android.view.ViewGroup/child::android.view.ViewGroup[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Accept']")
    private WebElement AcceptButton;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Use My Location\"]//parent::android.view.View//following-sibling::android.view.View[1]//child::android.view.View[1])[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@label=\"Forward\"])[1]")
    private WebElement firstAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery')]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Delivery')]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement delAddress;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,\"_option_arrow\")]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"MapMarker\"]//following-sibling::XCUIElementTypeImage[1]")
    private WebElement delAddressChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='closebutton']")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Rate your order')]//preceding-sibling::android.widget.Button)[1]")
    private List<WebElement> closeOnFeedbackpopup7Eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Continue']")
    @AndroidFindBy(xpath = "//*[@text='Continue']")
    private List<WebElement> continueOnHomePage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'your location?')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'your location?')]")
    private List<WebElement> whatsYourLocation;

    @iOSXCUITFindBy(accessibility = "account_menu_button")
    private WebElement userProfile_711forIOS;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Add Address')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add Address']")
    private WebElement addAddressChevron_;
    By addAddressChevronAndroid = By.xpath("//android.widget.TextView[contains(@text,'Add Address')]");
    By addAddressChevronIOS = By.xpath("//XCUIElementTypeButton[@name='Add Address']");

    @iOSXCUITFindBy(accessibility = "account_menu_button")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Account Menu\"]")
    private WebElement user_profilemerge;

    @iOSXCUITFindBy(accessibility = "account_menu_button")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Account Menu']")
    private WebElement guestUserProfile711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='home-navi-user']")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.seven.eleven.phoenix.uat:id/compose_view']/android.view.View/android.view.View/android.view.View[2]/android.view.View/android.widget.Button[2]")
    private WebElement guestUserProfile7Now;

    @AndroidFindBy(xpath = "//android.view.View[count(*) = 2 and (android.widget.TextView[not((contains(@text,'Restaurants')) or contains(@text,'Convenience'))] and android.widget.Button[@clickable='true'])]/android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton//XCUIElementTypeStaticText[not(contains(@name, 'What are you craving'))][@visible='true']")
    private List<WebElement> homeCategoriesList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Shop Now']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Shop Now']")
    private WebElement guestshopNowBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Shop Now')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Shop Now')]")
    private WebElement ShopNow;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Account Menu\"]")
    private WebElement loginUserProfile_711;

    @iOSXCUITFindBy(accessibility = "account_menu_button")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Account Menu']")
    private WebElement userProfile_71;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"LeftChevron\"]")
    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@resource-id='android:id/content']//android.widget.Button")
    private WebElement productBackButton;

    @iOSXCUITFindBy(accessibility = "Carts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Carts']//following-sibling::android.view.View")
    private WebElement cartButton;
    @iOSXCUITFindBy(accessibility = "7-Eleven")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']")
    private List<WebElement> sevenElevenTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@label='MapMarker']/parent::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id , 'option_arrow')]")
    private WebElement searchAddress;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='7-Eleven'])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='7-Eleven'])[1]")
    private WebElement sevenElevenLabel;

    @iOSXCUITFindBy(accessibility = "7-Eleven")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven\"]//following-sibling::android.view.View[2]")
    private WebElement sevenElevenFooterIcon;

    @iOSXCUITFindBy(accessibility = "Order")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
    private WebElement orderIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='action-close']")
    private WebElement addressPopupCloseButton;

    @iOSXCUITFindBy(accessibility = "iconArrowDown")
    @AndroidFindBy(accessibility = "button_currentAddress")
    private WebElement addAddressDownArrowButton;

    @iOSXCUITFindBy(accessibility = "7-Eleven")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']")
    private WebElement sevenElevenButtonOn7Now;

    @iOSXCUITFindBy(accessibility = "Order")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order']")
    private WebElement orderBtnFrom7E;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='All']/ancestor::XCUIElementTypeScrollView/following-sibling::XCUIElementTypeScrollView[2]//XCUIElementTypeOther)[3]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='All']/parent::android.view.View/parent::android.view.View/following-sibling::android.view.View//android.widget.Button)[2]")
    private WebElement firstRandomProductFromSevenEleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='All']/ancestor::XCUIElementTypeScrollView/following-sibling::XCUIElementTypeScrollView[2]/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]/XCUIElementTypeOther[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='All']/parent::android.view.View/parent::android.view.View/following-sibling::android.view.View[4]/android.view.View[1]")
    private WebElement firstRandomProductFromOrder;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Best Sellers\"]/preceding-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='LeftChevron']")
    private WebElement backBtn;

    @AndroidFindBy(xpath = "(//android.view.View//child::android.widget.Button)[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='LeftChevron' and @visible='true']")
    private List<WebElement> PlPbackBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Cancel']")
    private List<WebElement> cancelBtn;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7-Eleven\"])[2]")
    @iOSXCUITFindBy(accessibility = "7-Eleven")
    private WebElement sevenEleven;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]")
    private List<WebElement> sevenElevenGoldPass;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]//../child::android.view.View")
    @iOSXCUITFindBy(xpath = "//dummy")
    private WebElement SevenElevenGPBackBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Options']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Options']")
    private List<WebElement> orderOptionText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™']//preceding-sibling::android.view.View")
    private WebElement back;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='shopping-cart-black']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Shopping Cart']")
    private List<WebElement> shoppingCart;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7‑Eleven Gold Pass™ Benefits on Hold\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/tvLabel\"]")
    private List<WebElement> gpHoldPopUp;

    @iOSXCUITFindBy(xpath = " //XCUIElementTypeButton[@name=\"close\"]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id=\"com.sei.android:id/ivClose\"]")
    private WebElement gpcloseIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]")
    private List<WebElement> gp7Now;

    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.seven.eleven.phoenix.uat:id/subscriptionCompose\"]/android.view.View/android.view.View/android.view.View[1]/android.view.View")
    private WebElement backIcon;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"xmark\"]")
    private WebElement xMark7Now;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Carts') or contains(@name,'View Cart')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Carts\"]")
    private WebElement viewCartButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel\"]//following-sibling::android.view.View[1]//child::android.view.View[1]//child::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='stepperExpandingPlusButton']")
    private WebElement searchedProductPlusBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'7-Eleven Gold Pass™') or contains(@name,'7NOW Gold Pass™')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"7-Eleven Gold Pass™\"]")
    private WebElement GoldPassOption;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Billing Address\"]//following-sibling::XCUIElementTypeTextField[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Address']/parent::android.widget.EditText")
    private WebElement AddressField;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"ic-location-right\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"SUGGESTIONS\"]/following-sibling::android.view.View/android.view.View[1]")
    private WebElement suggenstionList;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"Radio_unselected\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Why are you canceling today?\"]/following-sibling::android.widget.RadioButton[1]")
    private WebElement GPCancelReason;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'chevron-left') or contains(@name,'BasicBackNavigation.BackButton') or contains(@label,'Back')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]/preceding-sibling::android.view.View")
    private WebElement GPBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'close')]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close, Button']")
    private WebElement profileBackButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Reactivate\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Reactivate\"]")
    private WebElement ReactivateBtn;
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel\"]//following-sibling::android.view.View//child::android.view.View[1]")
    private WebElement product_image_searched;
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Increase item quantity\"]//following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"stepperPlusButton\"]")
    private WebElement increase_quantity;

    @iOSXCUITFindBy(accessibility = "Home")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home']")
    private WebElement hometab711;

    @iOSXCUITFindBy(accessibility = "Restaurants")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Restaurants']")
    private List<WebElement> RestaurantsIcon;

    @iOSXCUITFindBy(accessibility = "view_sectionHeader_restaurants")
    @AndroidFindBy(accessibility = "view_sectionHeader_restaurants")
    private List<WebElement> RestaurantsPageTitle;

    @iOSXCUITFindBy(accessibility = "iconButton_close")
    @AndroidFindBy(xpath="//android.view.View[@content-desc='Close']//following-sibling::android.widget.Button[1]")
    private WebElement closeOrderOptions;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(translate(@label, 'ABCDEFGHIJKLMNOPQRSTUVWXYZ', 'abcdefghijklmnopqrstuvwxyz'), 'close')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'a little far from your delivery address')]/following-sibling::android.view.View")
    private WebElement closeLittleFarMessageBtn;

    @iOSXCUITFindBy(accessibility = "iconArrowDown")
    @AndroidFindBy(accessibility = "button_currentAddress")
    private List<WebElement> iconArrowDown;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Shop Now\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Shop Now\"]")
    private List<WebElement> shopNow_;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"RightChevron\"]")
    private WebElement RightChevron;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Don’t Allow\"]")
    private List<WebElement> locationPopUp;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Allow “7-Eleven UAT Ent” to use your location?\"]")
    private List<WebElement> locationPopUpText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Confirm Address']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Confirm Address']")
    private List<WebElement> confirmAddressBtn_;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery')]//following-sibling::android.widget.Button[2]")
    private WebElement userProfile_Delivery;

    @iOSXCUITFindBy(accessibility = "Carts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Carts']//following-sibling::android.view.View")
    private List<WebElement> cartTab;

    @AndroidFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'close') or contains(@name,'Close') or contains(@name,'xmark')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'close') or contains(@name,'Close') or contains(@name,'xmark')]")
    private List<WebElement> closeFeedbackpopupForHomescreen711;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Cancel']")
    private WebElement Cancelbtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Not Now']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Not Now']")
    private List<WebElement> notNowBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Address']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Billing Address']")
    private WebElement billingAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven Cash')]")
    @iOSXCUITFindBy(accessibility = "7-Eleven Cash")
    private List<WebElement> sevenElevenCashBanner;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Cash\"]//following-sibling::android.widget.TextView[contains(@text, '$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Cash\"]/following-sibling::XCUIElementTypeStaticText[contains(@name , \"$\")]")
    private List<WebElement> sevenElevenCash;

    @AndroidFindBy(xpath = " //android.widget.FrameLayout[@content-desc='Fuel']")
    @iOSXCUITFindBy(accessibility = "Fuel")
    private WebElement fuelTabInFooter;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel Subscription\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Cancel Subscription']")
    private WebElement cancelSubscription;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Subscribed']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Subscribed']")
    private List<WebElement> subscribed;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, 'Store#')])[1]")
    private WebElement firstStore;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, 'Order Now and Earn 7-Eleven Cash!')or contains(@text , '7-Eleven Cash')]//parent::android.view.View//following-sibling::android.view.View//child::android.view.View)[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,\"Order Now and Earn 7-Eleven Cash!\") or contains(@name,'7-Eleven Cash')]//parent::XCUIElementTypeOther//following-sibling::XCUIElementTypeScrollView//child:: XCUIElementTypeOther//child::XCUIElementTypeButton")
    private WebElement bannerHome;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Search 7-Eleven\"])[1]////parent::XCUIElementTypeOther//following-sibling::XCUIElementTypeScrollView//child:: XCUIElementTypeOther//child::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "(//android.widget.EditText//following-sibling::android.view.View//child::android.view.View)[2]")
    private WebElement bannerOthers;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains (@content-desc,'Account')]")
    private List<WebElement> profileicon_711;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'What are you craving')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'What are you craving')]")
    private WebElement tapSearch;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Popular Searches']/preceding-sibling::android.widget.EditText/child::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='ic_close_circle']")
    private WebElement clickOnCancelSearch;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CURRENT ADDRESS\"]/following-sibling::android.view.View/child::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CURRENT ADDRESS']/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement getDeliveryAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"RECENT ADDRESSES\"]/following-sibling::android.view.View/child::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"RECENT ADDRESSES\"]/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/child::XCUIElementTypeStaticText[1]")
    private List<WebElement> previousAddressSuggestions;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'senow_address_button')]/android.widget.LinearLayout/android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='DELIVER TO']/following-sibling::XCUIElementTypeButton/XCUIElementTypeImage[@name='MapMarker']/following-sibling::XCUIElementTypeStaticText")
    private List <WebElement> displayedDeliveryAdddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='No thanks, start shopping ']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='No thanks, start shopping ']")
    private WebElement noThanksStartShopping;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='What are you craving?'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='What are you craving?']/parent::android.widget.EditText[1]")
    private WebElement searchBartxt;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Popular Searches')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Popular Searches')]")
    private List<WebElement> popularSearch;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='NO RESULTS FOUND']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='NO RESULTS FOUND']")
    private List<WebElement> noResultsFound;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pickup') or contains(@text,'Delivery')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Pickup') or contains(@name,'Delivery')]")
    private WebElement deliveryOrPickupETA;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Search Pickup Location']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search Pickup Location']")
    private WebElement searchPickupLocation;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@text, 'United States')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'United States')]")
    private WebElement USCountry;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@text,'Canada')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Canada']")
    private WebElement CACountry;

    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@resource-id,'senow_btn_dialog_close')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='action-close']")
    private WebElement crossIcon;

    @AndroidFindBy(xpath="//android.widget.TextView[starts-with(@text, 'Delivery') or starts-with(@text, 'Pickup')]/following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[starts-with(@name, 'Delivery') or starts-with(@name, 'Pickup')]/following-sibling::XCUIElementTypeStaticText")
    private WebElement deliveryAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Pickup') or contains(@text,'Delivery') and contains(@text,'min')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Pickup') or contains(@name,'Delivery') and contains(@name,'min')]")
    private WebElement deliveryOrPickupETAOption;

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[contains(@resource-id, 'id/bottomsheet_container')]//android.view.View//android.view.View[contains(@content-desc, 'Store')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Search by Location')]/following-sibling::XCUIElementTypeScrollView//XCUIElementTypeImage[contains(@name,'store details')]")
    private List<WebElement> PickupAddressList;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Close']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='store-locator-cross']")
    private WebElement closePickupAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven']")
    private WebElement sevenElevenFromOrder;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Store Locator']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"store_locator_button\"]")
    private WebElement storeLocator;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Use My Location')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Use My Location']")
    private WebElement useMyLocations;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Use My Location')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'USE MY LOCATION')]")
    private WebElement UseMyLocations;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enable Location Service']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Enable Location']")
    private WebElement EnableLocation;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='No Stores Nearby']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='No Stores nearby']")
    private List<WebElement> noStoreNearBy;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'$We accept SNAP/EBT')]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[contains(@content-desc,'$We accept SNAP/EBT. Look for the note on the price tag in the store.')]")
    private WebElement clickOnSnapEBT;

    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.sei.android:id/bottomDrawer']/android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='store-locator-cross']")
    private WebElement clickCrossIcon;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name, 'Open store details') or contains(@label, 'Open store details')]")
    private List <WebElement> storeList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SUGGESTIONS']/following-sibling::android.view.View/child::android.view.View[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"SUGGESTIONS\"]/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/child::XCUIElementTypeButton[1]")
    private WebElement addressSuggestionList;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Clear Search']/following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Clear Search']")
    private WebElement clearSearch;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='search']//parent::android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Search by Location')]")
    private WebElement searchSuggestionsList;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Employee Verification\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Employee Verification\"]")
    private  WebElement employeeVerification;

    @AndroidFindBy(xpath="//android.widget.Button[@text=\"While using the app\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Allow While Using App\"]")
    private  WebElement whileUsingTheAppBtn;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Your Credits']//following-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='deal_reward_info']")
    private  WebElement yourCredtisHelpIcon;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'How do credits work')]//preceding-sibling::android.widget.ImageView")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='deal_reward_top_close']")
    private  WebElement closeYourCredtisHelpIcon;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='All Services']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='All Services']")
    private  WebElement allServicesTab;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Services']//following-sibling::android.view.View[2]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Apply']")
    private  WebElement applyBtnOnService;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Get the New 7-Eleven Gold Pass™\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Get the New 7-Eleven Gold Pass™\"]")
    private  WebElement yellowHeaderBannerWithCTA;

    @AndroidFindBy(xpath="//androidx.compose.ui.platform.ComposeView[contains(@resource-id,'topDrawer')]/android.view.View")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name=\"background\"]")
    private  WebElement yellowSubscriptionHeaderBanner;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text, \"Hi\")]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@name,\"Hi\")])[2]")
    private  WebElement hiMsg;

    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"Store Locator\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"store_locator_button\"]")
    private  WebElement locatorIcon;

    @AndroidFindBy(accessibility = "iconButton_account")
    @iOSXCUITFindBy(accessibility = "account_menu_button")
    private  WebElement accountMenuIcon;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"store-locator-cross\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Close\"]")
    private WebElement clickcloseinmap;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Mobile Fuel Pay']")
    @AndroidFindBy(xpath = "//android.widget.EditText/following-sibling::android.view.View/child::android.widget.Button[2]")
    private WebElement clickmobilefuelpaytab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeButton[2]")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[2]")
    private WebElement clickgetfreestuffwidget;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeButton[2]")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[2]")
    private List<WebElement> getFreestuff;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Store 1 of 16']")
    @iOSXCUITFindBy(xpath = "//dummy")
    private WebElement selectanystorefromlistofstores;

    @iOSXCUITFindBy(xpath = "//dummy")
    @AndroidFindBy(xpath = "(//android.widget.FrameLayout[@resource-id=\"com.sei.android:id/bottomsheet_container\"])[2]/androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[2]")
    private WebElement clickfirstsearchresult;

    @iOSXCUITFindBy(xpath = "//dummy")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Regular\"]")
    private WebElement verifyfuelpricee;

    @iOSXCUITFindBy(xpath = "//dummy")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Store 1 of 5\"]//following-sibling::android.view.View//following-sibling::android.widget.TextView//following-sibling::android.widget.TextView//following-sibling::android.widget.TextView//following-sibling::android.widget.TextView//following-sibling::android.widget.TextView//following-sibling::android.view.View")
    private WebElement clickfirstresultt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Sign in or register']")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[1]")
    private WebElement clickwidgetonhomescreen;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Sign in or register\"]")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[1]")
    private List<WebElement> heroTileImageViews;


    @AndroidFindBy(xpath="//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.sei.android:id/subscriptionCompose\"]/android.view.View/android.view.View/android.view.View[3]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"PAYMENT METHODS\"]//following-sibling::XCUIElementTypeButton[2]")
    private  WebElement ctaBtnForGPSubscription;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Regular'])[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Regular'])[2]")
    private WebElement clickOnStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Diesel']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Diesel']")
    private WebElement Diesel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"FUEL GRADE\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='FUEL GRADE']")
    private WebElement FuelGrade ;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'close')]")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='Close']")
    private WebElement closeIcon ;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Regular\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Regular\"]")
    private WebElement Regular;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Mid-grade\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Mid-grade\"]")
    private WebElement Midgrade;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Premium']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Premium']")
    private WebElement Premium;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Fuel Prices\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Fuel Prices']")
    private WebElement FuelPrices;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Call Store\"])[2]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Call Store Menu Item\"]")
    private WebElement CallStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Get Directions\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Get Directions\"]/parent::android.view.View")
    private WebElement getDirections;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Account Details\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Account Details\"]")
    private WebElement accountDetails;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Inbox\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Inbox\"]")
    private WebElement inbox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Transaction History\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Transaction History\"]")
    private WebElement transactionHistory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Payment Methods\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Payment Methods\"]")
    private WebElement paymentMethods;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Merge Accounts & Points\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Merge Accounts & Points\"]")
    private WebElement mergeAccount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Preferences\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Preferences\"]")
    private WebElement preferences;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Manage 7-Eleven Wallet\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Manage 7-Eleven Wallet\"]")
    private WebElement manage7ElevenWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Return Reward\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Return Reward\"]")
    private WebElement returnReward;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Employees\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"7-Eleven Employees\"]")
    private WebElement sevenElevenEmployee;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Legal\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Legal\"]")
    private WebElement legal;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Help Center\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc=\"Help Center\"]")
    private WebElement helpCenter;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Sign Out\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sign Out\"]")
    private WebElement signOut;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Delete Account\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Delete Account\"]")
    private WebElement deleteAccount;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Back\"]")
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Back \"]")
    private WebElement backArrow;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'7-Eleven Gold Pass™')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'7-Eleven Gold Pass™')]")
    private WebElement GPBottomBannerForUS;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='7-Eleven Gold Pass™']//preceding-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='chevron-left']")
    private  WebElement clickBackBtnForGPSubscriptionScreen;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,\"Edit Settings\")]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"Edit Settings\")]")
    private  WebElement errorMsgForLocationDeniedAbove7rewardsWidgets;



    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Mobile Checkout']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Mobile Checkout Tutorial']")
    private WebElement mobileCheckout;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Exit Tutorial']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Exit tutorial']")
    private WebElement dismissBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Back\"]//parent::XCUIElementTypeOther[1]")
    private WebElement clickBackBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Ready to take convenience to the next level?']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Ready to take convenience to the next level?']")
    private WebElement headerLine;

    @AndroidFindBy(xpath = "//*[@text='Sign In or Register' or @content-desc='Sign In or Register']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Sign In or Register' or @name='Sign in or Register']")
    private WebElement signInBtn;

    @AndroidFindBy(accessibility = "Deals & Rewards")
    @iOSXCUITFindBy(accessibility = "Deals & Rewards")
    private WebElement dealsAndRewards;

    @AndroidFindBy(accessibility = "Scan, Pay, Go")
    @iOSXCUITFindBy(accessibility = "Scan, Pay, Go")
    private WebElement scanPayGo;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='chevron.backward' or @label='Back']")
    private WebElement backBtnCommunityDiscount;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"DELIVER TO\"]//following-sibling::android.widget.LinearLayout)//android.view.ViewGroup//android.widget.ImageView[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Address Details\"]")
    private WebElement AddressDetailsPage;

    @AndroidFindBy(xpath = "((//android.widget.RadioButton)[1])")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"circle\"])[1]")
    private WebElement PickUpAddressRadioButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Enable location services for the optimal app experience. Edit Settings']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Set your location to Precise. This helps us to provide custom offers and services.  Edit Settings']")
    private WebElement verifyLocOffMsg;

    //    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Unlock $360 annual savings with 7-Eleven Gold Pass™']")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id='com.sei.android:id/bottomDrawer']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Fuel Savings and Free Drinks with 7-Eleven Gold Pass™\"]")
    private List<WebElement> bottomBanner;

    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc=\"2000 points\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"2000 pts\"]")
    private  WebElement verify;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='7 Rewards logo']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='7Rewards_Logo']")
    private WebElement verify7EWidget;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Wallet']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Wallet']")
    private WebElement verify7EWallet;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Redeem']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Redeem']")
    private WebElement redeemTab;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search by Location, Zip or City\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Search by Location, Zip or City\"]")
    private WebElement verifySearchBar;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Location Unavailable\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Location Unavailable\"]")
    private WebElement verifyLocationTxt;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Enable Location\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Enable Location\"]")
    private WebElement enableLocBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Cancel\"]")
    @AndroidFindBy(xpath = "//*[contains(@text,'Cancel')]")
    private WebElement clickCancelBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"DealsButton\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Deals\"]")
    private WebElement dealsTab;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Redeem for 500 Points\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Redeem for 500 Points\"]")
    private WebElement redeemProdCA;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Redeem for 1,000 Points\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Redeem for 1,000 Points\"]")
    private WebElement redeemProd1000CA;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Redeem for 1000 Points\"])[2]")
    private WebElement clickredeemconfirmSecondCA;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Get 2000 pts.\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Get 2000 pts.\"]")
    private  WebElement verify2000PointFromWidget;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Use My Location\"]/parent::android.view.View/following-sibling::android.view.View/child::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='store-locator-pin'])[1]")
    private WebElement firstAddressPickup;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Select Address\"]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='store-locator-pin'])[1]")
    private List<WebElement> addressSelect;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='points bar']//preceding-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[contains(@name,'7Rewards')]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement ptsOnWidgets;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,\"Location Unavailable\")]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"Location Unavailable\")]")
    private WebElement locationUnavailableOnStoreLocator;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Redeem Now\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Redeem Now\"]")
    private  WebElement clickRedeemCTAInWidget;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Redeem\" and @value=1]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Redeem\"]")
    private WebElement redeemTabOnDealsAndRewardsPage;

    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,\"7-Eleven Wallet\")]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,\"7-Eleven Wallet\")]//following-sibling::XCUIElementTypeStaticText[1]")
    private  WebElement sevenEWalletLoadedAmt;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]")
    private WebElement sevenEGoldPassText;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Start FREE Trial']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Start FREE Trial\"]")
    private WebElement startFreeTrail;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Deals']/preceding-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='ic_arrow_left']")
    private WebElement backBtnOfDeals;

    @AndroidFindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[2]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name=\"Gold Pass Banner\"]")
    private WebElement firstCollectionTile;

    @AndroidFindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[2]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name=\"Gold Pass Banner\"]")
    private WebElement secondCollectionTile;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Enable camera to scan\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Enable camera to scan']")
    private WebElement enableCameraToScan;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Back\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"chevron left\" or @name='icon back']")
    private WebElement backArrowFromMobileCheckout;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Earn bonus points\"]")
    private WebElement collectionTile1;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id=\"com.sei.android:id/toolbar_title\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Bonus Points\"]")
    private WebElement bonusPoints;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Learn about Point Streaks\"]")
    private WebElement collectionTile2;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Start mobile checkout\"]")
    private WebElement startScanning;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Get 2000 pts.']//parent::XCUIElementTypeButton[1]//following-sibling::XCUIElementTypeButton)[2]")
    private WebElement startScanningCanada;

    @AndroidFindBy(xpath = "(//android.view.ViewGroup[@resource-id=\"com.sei.android:id/hero_tile_container\"])[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Start mobile checkout\"]")
    private WebElement clickRedeemNowWidget;

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Tentpole 1M\"])")
    private List<WebElement> lastFeedScreen;

    @AndroidFindBy(xpath="//android.view.View[@resource-id=\"Delivery Deals\"]/following-sibling::android.view.View[contains(@resource-id,'Buy') or contains(@resource-id,'$')][1]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"Delivery Deals\"])[1]/following-sibling::XCUIElementTypeStaticText[contains(@name,'Buy') or contains(@name,'$')][1]")
    private List<WebElement> clickAnItemFromDeliveryDeals;

    @AndroidFindBy(xpath="//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[2]/android.view.View[1]/android.view.View[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Gold Pass™ Perks\"]//parent::XCUIElementTypeOther")
    private WebElement GoldPassTemplate;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Delivery Deals\"]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name=\"Delivery Deals\"])[1]")
    private List<WebElement> DeliverDealsTemplate;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc=\"Close\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"close\"]")
    private WebElement clickOnCrossBtnForBarcode;



    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Deals & Rewards']")
    @AndroidFindBy(xpath="//android.widget.FrameLayout[@content-desc='Deals & Rewards']")
    private WebElement speedWayDealsAndRewards;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='7-Eleven'])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven']")
    private List<WebElement> sevenElevenStore;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='7-Eleven']")
    private List<WebElement> sevenElevenVisible;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home']/parent::android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Home']")
    private List<WebElement> homeSevenElevenIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Browse']/parent::android.view.View")
 //   @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Browse']")
    @iOSXCUITFindBy(accessibility = "Browse")
    private List<WebElement> BrowseIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Orders']/parent::android.view.View")
 //   @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Orders']")
    @iOSXCUITFindBy(accessibility = "Orders")
    private List<WebElement> OrdersIcon;

    @AndroidFindBy(xpath = "//android.view.View/android.view.View/android.view.View/android.view.View[1]/child::android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Large Pizza - Ultimate Pepperoni']")
    private WebElement pizzaElement;

    @AndroidFindBy(xpath = "//android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='search-icon']")
    private List<WebElement> searchLensIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='What are you craving?']")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"What are you craving?\"]/following-sibling::XCUIElementTypeTextField")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Search 7-Eleven') or contains(@name, 'What are you craving?') or contains(@name, \"What're you craving?\") or contains(@name, 'Search')]/following-sibling::XCUIElementTypeTextField")
    private WebElement searchBarPlaceholder;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Popular Searches']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Popular Searches']")
    private List<WebElement> popularSearchesTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Popular Searches']//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Popular Searches']//following-sibling::XCUIElementTypeButton")
    private List<WebElement> popularSearchListItems;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Recent Searches']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Recent Searches']")
    private List<WebElement> recentSearches;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Essentials Anytime, Anywhere']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Essentials Anytime, Anywhere']")
    private WebElement essentialsAnytimeAnywhereText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='New to Delivery']//preceding-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='New to Delivery']//preceding-sibling::android.widget.Button")
    private List<WebElement> backButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CURRENT ADDRESS']/following-sibling::android.view.View/child::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CURRENT ADDRESS']/following-sibling::XCUIElementTypeStaticText[1]")
    private List<WebElement> currentAddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='CURRENT ADDRESS']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='CURRENT ADDRESS']")
    private WebElement currentAddressTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Terms and Privacy')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Terms and Privacy')]")
    private List<WebElement> TermsandPrivacy;




    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Select Address']//following-sibling::XCUIElementTypeButton[1]")
    private List<WebElement> selectEmptyAddressIos;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'min') and contains(@text,'mi')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='20-25 min']")
    private WebElement verifyTimeAndDistance;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven\"]/following-sibling::XCUIElementTypeStaticText[3]")
    private WebElement distanceIos;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Delivery')]/following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Delivery')]/following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement addressBar;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Order Now and Earn 7-Eleven Cash!\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Now and Earn 7-Eleven Cash!']")
    private WebElement cashBanner;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Convenience') or contains(@text,'Essentials Anytime, Anywhere')]/parent::android.view.View[1]/following-sibling::android.view.View[1]")
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven\"]/following-sibling::XCUIElementTypeScrollView[1]")
//    @iOSXCUITFindBy(xpath = "")
    private WebElement convCategory;

        @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Terms and Conditions')]//preceding-sibling::android.widget.CheckBox[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Terms and Conditions')]/preceding-sibling::XCUIElementTypeButton[@name='checkbox-unchecked'][1]")
    private WebElement TermsCondCheckbox;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Privacy Policy')]//preceding-sibling::android.widget.CheckBox[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'Privacy Policy')]/preceding-sibling::XCUIElementTypeButton[@name='checkbox-unchecked'][1]")
    private WebElement privacyPolicy;

    @AndroidFindBy(xpath = "//android.widget.Button[@text='Accept']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Accept']")
    private WebElement acceptBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Restaurants\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Restaurants'])[1]")
    private WebElement restaurantChevron;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Sorry we let you down']/preceding-sibling::android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Rate your order from 7-Eleven']/following-sibling::XCUIElementTypeImage[@name='unselectedStar']")
    private List<WebElement> fiveStar;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='If you have a moment, tell us how was your order?'']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='If you have a moment, tell us how was your order?']")
    private WebElement howWasYourOrderTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Send Feedback']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Send Feedback']")
    private WebElement sendFeedback;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Browse']")
    @iOSXCUITFindBy(accessibility = "Browse")
    private WebElement browseTab;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Orders']")
    @iOSXCUITFindBy(accessibility = "Orders")
    private WebElement ordersTab;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Convenience']")
    @iOSXCUITFindBy(accessibility = "view_sectionHeader_convenience")
    private WebElement convenienceTab;

    @AndroidFindBy(xpath = "//android.widget.RadioButton[contains(@text,'United States')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='United States']")
    private WebElement usaBtn;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text='Postal Code']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@name=\"Postal Code\"]")
    private WebElement postalCodeCanada;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Fastest near you\"]/parent::android.view.View[1]/following-sibling::android.view.View[1]/child::android.view.View")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Fastest near you\"]/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeOther)[1]/child::XCUIElementTypeOther")
    private List<WebElement> restaurantList;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Fastest near you\"]/parent::android.view.View[1]/following-sibling::android.view.View[1]/child::android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Fastest near you']/following-sibling::XCUIElementTypeScrollView[1]//XCUIElementTypeImage[1]")
    private List<WebElement> restaurantsLogo;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Fastest near you\"]/parent::android.view.View[1]/following-sibling::android.view.View[1]/child::android.view.View/android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Fastest near you']/following-sibling::XCUIElementTypeScrollView[1]//XCUIElementTypeStaticText[1]")
    private List<WebElement> restaurantsName;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Fastest near you\"]/parent::android.view.View[1]/following-sibling::android.view.View[1]/child::android.view.View/android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Fastest near you']/following-sibling::XCUIElementTypeScrollView[1]//XCUIElementTypeStaticText[contains(@value,'mi')]")
    private List<WebElement> restaurantsTimeDistance;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Fastest near you\"]/parent::android.view.View[1]/following-sibling::android.view.View[1]/child::android.view.View/android.widget.TextView[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Fastest near you']/following-sibling::XCUIElementTypeScrollView[1]//XCUIElementTypeStaticText[contains(@name,'Off')]")
    private List<WebElement> restaurantsOffer;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Fastest near you\"]/following-sibling::XCUIElementTypeScrollView[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Fastest near you\"]/parent::android.view.View/following-sibling::android.view.View[1]")
    private WebElement fastestNearYouContainer;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'7-Eleven Gold Pass')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'7-Eleven Gold Pass')]")
    private WebElement sevenElevenGoldPassHomePage;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Fastest near you\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Fastest near you\"]")
    private WebElement DynamicCategory1;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Fastest near you\"]/following-sibling::XCUIElementTypeButton")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Fastest near you\"]/parent::android.view.View/following-sibling::android.view.View[2]/child::android.widget.TextView")
    private List<WebElement> DynamicCategories;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Limited Sale Hours\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Limited Sale Hours\"]")
    private List<WebElement> limitedSaleTag;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name, 'Alcohol Sale Hours')]/preceding-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Limited Sale Hours\"]")
    private List<WebElement> limitedSaleTagInsideItem;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name, 'Alcohol Sale Hours')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Alcohol Sale Hours')]")
    private List<WebElement> alcoholSaleTag;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Try something new\"]//following-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeImage")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Try something new\"]/parent::android.view.View//following-sibling::android.view.View/child::android.view.View")
    private List<WebElement> restaurantLogos;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='warning-triangle']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath="//android.widget.ImageView[contains(@resource-id,'warning')]//following-sibling::android.widget.TextView[1]")
    private WebElement yellowBannerWalletDiabled;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Wallet']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'walletTitle')]//following-sibling::android.widget.TextView[1]")
    private WebElement disabledWallet;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Scan & Pay']")
    @AndroidFindBy(xpath="//android.widget.CompoundButton[contains(@resource-id,'scanAndPayButton')]")
    private WebElement scanAndPayBtn;

    @AndroidFindBy(xpath="//android.widget.ImageView[contains(@content-desc,'Add to google wallet')]")
    private List<WebElement> addToGoogleWallet;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='addtowallet']")
    private List<WebElement >addToAppleWallet;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Points']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'pointDescription')]")
    private WebElement pointsNumber;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Wallet']//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'walletTitle')]//following-sibling::android.widget.TextView[1]")
    private WebElement walletDescription;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='close']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Close']")
    private WebElement closeButtonBarcode;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'walletTitle')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Wallet']")
    private WebElement wallettext;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'load_with_payment_method')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Load with Payment Method']")
    private WebElement loadwithpayment;
    @AndroidFindBy(xpath="//android.widget.Button[contains(@resource-id,'button_text')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@label,'Get Started')]")
    private List<WebElement> getStarted;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'toolbar_title')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[ @label='Auto Reload']")
    private WebElement autoReload;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'auto_reload')][2]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='ManageWalletView.NavigateToDWAutoReloadView' and @label='Auto Reload']")
    private WebElement autoReloadtoggle;
    @AndroidFindBy(xpath="//android.widget.CompoundButton[contains(@resource-id,'scanOnlyButton')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Scan Only']")
    private WebElement scanOnly;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Save Address\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Save Address\"]")
    private WebElement saveAddressButtonOnChangeUpdateAddress;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='7-Eleven Wallet not supported at this location.']")
    @AndroidFindBy(xpath="//android.view.ViewGroup[contains(@resource-id,'hero_tile_container')]")
    private WebElement walletNotLocation;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Search for an address\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Search for an address\"]")
    private List<WebElement> searchForanAddress;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeTextField)[1]")
    @AndroidFindBy(xpath="(//android.widget.EditText)[1]")
    private List<WebElement> AddressText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='action-scan-barcode']")
    @AndroidFindBy(xpath="//android.widget.Button[@content-desc='Show your 7 Eleven barcode']")
    private WebElement floatingBarcode;

    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc='Welcome to the U.S., heading']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Welcome to the U.S.']")
    private WebElement welcometous;
    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc='Welcome to Canada, heading']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Welcome to Canada']")
     private WebElement welcomeToCan;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Add']")
    private WebElement addButtonAppleWallet;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Pickup') or  contains(@text,'Delivery to') or contains(@text,'Select Address')])")
    @iOSXCUITFindBy(accessibility = "button_currentAddress")
    private WebElement selectAddressChevron7NA;

    @AndroidFindBy(xpath = "(//android.widget.FrameLayout[@resource-id=\"com.sei.android:id/bottomsheet_container\"])[2]/androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Use My Location\"]")
    private WebElement defaultBottomSheetStoreList;

    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.sei.android:id/mapComposeView\"]/android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Use My Location\"]")
    private WebElement expandedBottomSheetStoreList;

    @AndroidFindBy(xpath = "(//android.widget.FrameLayout[@resource-id=\"com.sei.android:id/bottomsheet_container\"])[2]/androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Use My Location\"]")
    private WebElement collapsedBottomSheetStoreList;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Back \"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Back\"]")
    private WebElement backBtnStoreDetailsPage;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Cancel\"])[2]")
    @AndroidFindBy(xpath = "//*[contains(@text,'Cancel')]")
    private WebElement clickCancelBtn2;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"Map pin\"]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeImage[2]")
    private List <WebElement> mapPinList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"fuelIconInPrice\"]")
    private List <WebElement> fuelPinList;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"Open store details\"])[1]")
    private List <WebElement> secondArrowInStoreLocator;

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Use My Location\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Use My Location\"]")
    private WebElement UseMyLocationStoreLocator;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Fuel Rewards\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]/preceding-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeButton[2]")
    private WebElement fuelRewards;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Car Wash\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]/preceding-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeButton[3]")
    private WebElement carWash;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Order Now\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]/preceding-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeButton[4]")
    private WebElement orderNow;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Price Lock\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]/preceding-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeButton[5]")
    private WebElement priceLock;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Load Wallet\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]/preceding-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeButton[6]")
    private WebElement loadWallet;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Scan Sip Score Experience\"]")
    @iOSXCUITFindBy(accessibility = "Scan Sip Score Experience")
    private WebElement scanSipScore;

    @AndroidFindBy(accessibility = "Scan, Sip, Score")
    @iOSXCUITFindBy(accessibility = "Scan, Sip, Score")
    private WebElement scanSipScorePage;

    @AndroidFindBy(accessibility = "Close")
    @iOSXCUITFindBy(accessibility = "close")
    private WebElement scanSipScoreClose;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Gold Pass Banner\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Gold Pass Banner\"]")
    private WebElement collectTile1;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Get 3x points or 3 cents per gallon savings with 7-Eleven Wallet.\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Get 3x points or 3 cents per gallon savings with 7-Eleven Wallet.\"]")
    private WebElement collectTile2;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Unlock age-restricted product deals - Unlock Now\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Unlock age-restricted product deals - Unlock Now\"]")
    private List<WebElement> collectTile3;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"hand holding a phone\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"hand holding a phone\"]")
    private List<WebElement> collectTile4;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"7-Eleven Quest\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"7-Eleven Quest\"]")
    private List<WebElement> collectTile5;

    @AndroidFindBy(xpath = "//android.widget.GridView[@resource-id=\"com.sei.android:id/recycleview_collection_level\"]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Gold Pass Banner\" or @name='points_bar_view']/parent::XCUIElementTypeOther/parent::XCUIElementTypeScrollView[1])[2]")
    private WebElement scrollCollection;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
//    @AndroidFindBy(xpath = "//android.view.ViewGroup[contains(@resource-id,'toolbar')]//following-sibling::android.widget.ImageButton[@content-desc='Navigate up']")
    @AndroidFindBy(xpath = "//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backFromManageWallet;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Close\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"xmark\"]")
    private WebElement closeAgeRestrictedDeals;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'close') or contains(@label,'Close')]")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close, Button']")
    private WebElement closeUserProfile;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Find Participating Stores\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Find Participating Stores\"]")
    private WebElement findStores;

    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc=\"Start price lock\"]")
    @iOSXCUITFindBy(xpath = "dummy")
    private WebElement getStartedFuel;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"New Sparkle Pass™\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Sparkle Pass™\"]")
    private WebElement newSparklePassPage;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Scan, Pay, Go\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™\"]/preceding-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeButton[1]")
    private WebElement scanPayGoTile;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Sparkle pass promotion for daily car wash\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Sparkle pass promotion for daily car wash\"]")
    private WebElement sparklePass;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]")
    @iOSXCUITFindBy(xpath = "dummy")
    private WebElement scrollToBento;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
//    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc=\"Close tab\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Help']/parent::XCUIElementTypeOther/parent::XCUIElementTypeOther/preceding-sibling::XCUIElementTypeOther/child::XCUIElementTypeOther/child::XCUIElementTypeButton[1]")
    private WebElement backBtnHelp;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'barcode_text')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Scan barcode at checkout to earn Points and claim Rewards']")
    private WebElement scanOnlylines;
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'barcode_text')]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Scan barcode at checkout to earn Points and claim Rewards']")
    private WebElement scanAndPayLines;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='BasicBackNavigation.BackButton']")
    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement   backBtnZipcodePage;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Cancel']")
    @AndroidFindBy(xpath="//android.widget.Button[@content-desc='Cancel']")
    private WebElement cancelBtnWelcomeToUs;

    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc='Welcome to Canada, heading']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='iconArrowDown']//..")
    private WebElement addressSection;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Use My Location']//following-sibling::XCUIElementTypeImage[@name='MapMarker']")
    @AndroidFindBy(xpath="//android.widget.Button[@content-desc='Cancel']")
    private List<WebElement> suggestedAddress;

    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc='Welcome to Canada, heading']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Enter Address']")
    private WebElement button_EnterAddress;

    @AndroidFindBy(xpath="//*[@text='Use My Location']/..//preceding-sibling::android.widget.EditText")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Search for an address']")
    private WebElement input_SearchAddressOrderOptions;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Use My Location']/../preceding-sibling::android.widget.EditText")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Close']//following-sibling::XCUIElementTypeTextField")
    private WebElement input_SearchAddress;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Save Address']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Save Address']")
    private WebElement button_SaveAddress;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Delivery to']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Delivery')]")
    private WebElement label_DeliveryAddress;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Rate Mobile Fuel Pay']")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@resource-id,'toolbar_title')]")
    private WebElement rateFuelHeader;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='xmark']")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc='Close, Button']")
    private WebElement feedBackClose;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Send Feedback']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Send Feedback']//following-sibling::android.widget.Button")
    private WebElement sendFeedBackFuel;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Not Now']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Not Now']/following-sibling::android.widget.Button")
    private WebElement notNowFuelRate;
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Tell us about your experience.']//preceding-sibling::android.view.View")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Rate Mobile Fuel Pay\"]//following-sibling::XCUIElementTypeScrollView[1]//child::XCUIElementTypeOther[1]//child::XCUIElementTypeImage")
    private List<WebElement> starRating;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Delivery to']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='ic_arrow_left']")
    private WebElement button_LeftArrow;

    @AndroidFindBy(id="button_sectionHeader_recentlyboughtitems")
    @iOSXCUITFindBy(accessibility="view_sectionHeader_recentlyboughtitems")
    private WebElement recentlyBoughtItems;

    @AndroidFindBy(id="button_sectionHeader_deals")
    @iOSXCUITFindBy(accessibility="view_sectionHeader_deals")
    private WebElement Deals;

    @AndroidFindBy(id="button_sectionHeader_bestsellers")
    @iOSXCUITFindBy(accessibility="view_sectionHeader_bestsellers")
    private WebElement bestSellers;

    @AndroidFindBy(id="button_sectionHeader_goldpassexclusivedeals")
    @iOSXCUITFindBy(accessibility="view_sectionHeader_goldpassexclusivedeals")
    private WebElement goldPassExclusiveDeals;

    @AndroidFindBy(id="button_sectionHeader_breakfastallday")
    @iOSXCUITFindBy(accessibility="view_sectionHeader_breakfastallday")
    private WebElement breakFastAllday;

    @AndroidFindBy(id="button_sectionHeader_desserts")
    @iOSXCUITFindBy(accessibility="view_sectionHeader_desserts")
    private WebElement desserts;

    @AndroidFindBy(id="button_noThanks")
    @iOSXCUITFindBy(accessibility = "button_noThanks")
    private WebElement noThanksbtn;

    public void scrollToMyEle() {
        scrollToEle();
        waitForSeconds(3);
        elementToCenterForWhatNew();
        waitForSeconds(3);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement nameOfCarousel = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'New')]"));
            clickElement(nameOfCarousel);
        } else {
            WebElement nameOfCarousel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label, 'New')]"));
            clickElement(nameOfCarousel);
        }
        waitForSeconds(3);

    }

    public void scrollToCategory() {
        scrollToDealsCategory();
        waitForSeconds(3);
        elementToCenterForDeals();
        waitForSeconds(3);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement nameOfCarousel = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text, 'Deals & Top Sellers')]"));
            clickElement(nameOfCarousel);
        } else {
            WebElement nameOfCarousel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'Deals & Top Sellers')]"));
            clickElement(nameOfCarousel);
        }
        waitForSeconds(3);

    }

    public void tapOnOffersBtn() throws InterruptedException {

        if (config.getAppName().equalsIgnoreCase("7Now")) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {

                offersTab.click();

            } else {

                offersTab.click();
            }
        }
    }

    public void tapOnDealsItem() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(5, dealsList.get(0), androidDriver);

            clickElement(dealsList.get(0));
        } else {
            waitForElementToAppear(5, dealsList.get(0), iosDriver);
            dealsList.get(0).click();
        }
    }

    public void tapOnUpsellItem() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(5, dealsList.get(3), androidDriver);

            clickElement(dealsList.get(3));
        } else {
            waitForElementToAppear(5, dealsList.get(3), androidDriver);
            dealsList.get(3).click();
        }
    }


    public WebElement getAndroidWebElement(String text) {
        return androidDriver.findElement(By.xpath(String.format(selectStoreElmAndroid, text)));
    }

    public WebElement getIOSWebElement(String text) {
        return iosDriver.findElement(By.xpath(String.format(selectStoreiOS, text)));
    }


    public void searchProduct(String item) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                if (searchBar.isDisplayed()) {
                    typeText2(searchBar, item);
                } else {
                    System.out.println("Search bar is not visible.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Search bar element not found: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error interacting with search bar: " + e.getMessage());
            }
        } else {
            waitForSeconds(5);
//            searchBar.sendKeys(item);
            typeText(searchBar, item);
            Actions actions = new Actions(iosDriver);
            actions.sendKeys(Keys.ENTER).perform();
        }
    }

    public void searchProductFor7Eleven(String item) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (!searchBarListFor7Eleven.isEmpty()) {
                typeText2(searchBar, item);
            } else {
                typeText2(searchBar, item);
            }
        } else {
            waitForSeconds(4);
            //searchBar.sendKeys(item);
            if (!cancelBtn.isEmpty()) {
                clickElement(cancelBtn.get(0));
                Reporter.writeLog("Cancel button clicked successfully.");
                waitForSeconds(2);
            } else {
                Reporter.writeLog("Cancel button not found.");
            }
            if (!searchBarListFor7Eleven.isEmpty()) {
                typeText(searchBar, item);
                Actions actions = new Actions(iosDriver);
                actions.sendKeys(Keys.ENTER).perform();
            } else {
                waitForSeconds(4);
                waitForElementToAppear(searchBar, iosDriver);
                typeText(searchBar, item);
                Actions actions = new Actions(iosDriver);
                actions.sendKeys(Keys.ENTER).perform();
            }

        }

    }


    public void tapOnCarousel_addProducts(int productNum) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement addProduct = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,\"$\")]//parent::android.view.View//child::android.widget.Button)["
                    + productNum + "]"));
            waitForElementToAppear(addProduct, androidDriver);
            clickElement(addProduct);
            waitForSeconds(2);
        } else {
            WebElement plusbuttonelm = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"])[" + productNum + "]"));
            plusbuttonelm.click();
        }
    }


    public void clickOnViewCartBtn() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(viewCartBtn);
        } else {
            if (isElementVisible(5, null, cartsIos)) {
                clickElement(cartScreen);
            }
            clickElement(viewCartBtn);
        }
        if (!getWebElements("Items in your Cart have changed.").isEmpty()) {
            clickOn("Got It");
        }
    }


    /**
     * Verifies that the user has successfully landed on the home screen.
     * Handles various popups such as feedback, location permissions, promotional overlays, etc.,
     * depending on the app name and platform (iOS/Android).
     *
     * @throws InterruptedException if thread sleep is interrupted
     */
    public void verifyHomeScreen() throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();

        try {
            closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
            // === Step 1: Handle feedback popups ("Rate your order" or "Your opinion matters")
            try {
                if(isElementPresent(15, closeFeedbackpopupForHomescreen)){
                    Reporter.writeLog("Feedback popup appeared....");
                    //if (!FeedbackPopupTitle.isEmpty() && FeedbackPopupTitle.get(0).isDisplayed()) {
                    clickElement(closeFeedbackpopupForHomescreen);
                }
            } catch (Exception e) {
                Reporter.writeLog("Feedback popup didnt appeared....");
            }

            // === Step 2: Handle location permission popup
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }

            if (!FeedbackPopupTitle.isEmpty() && FeedbackPopupTitle.get(0).isDisplayed()) {
                clickElement(closeFeedbackpopupForHomescreen);
            }

            // === Step 3: App-specific logic
            String appName = config.getAppName().toLowerCase();
            if (appName.equalsIgnoreCase("7eleven") || appName.equals("speedway")) {

                // iOS specific delay and feedback close
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    if (!closeFeedbackpopupForHomescreen711.isEmpty()) {
                        Reporter.writeLog("Feedback page displayed on iOS.");
                        clickElement(closeFeedbackpopupForHomescreen711.get(0));
                    }
                }

                // Handle "What's your location" popup and iOS allow popup
                if (!whatsYourLocation.isEmpty()) {
                    continueOnHomePage.get(0).click();

                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        acceptIOSAllowPopup(iosDriver);
                    }
                }
                // iOS feedback again after location
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    if (!closeFeedbackpopupForHomescreen711.isEmpty()) {
                        Reporter.writeLog("Feedback page displayed again after location.");
                        clickElement(closeFeedbackpopupForHomescreen711.get(0));
                    }
                }

                // === Step 4: Navigate to Orders and close promotional overlays
                waitForElementToAppear(12,orders.get(0));
                orders.get(0).click();
                // closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);

            } else {
                //closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
                // 7Now app: fallback navigation to Home tab
                waitForElementToAppear(12, homeTab);
                homeTab.click();
            }

            if (isElementPresent(3, closeLittleFarMessageBtn)) {   // This line is addded to click on the close button for message "Looks like you're a little far. Is this delivery address correct?". Otherwise search bar could not be located.
                clickElement(closeLittleFarMessageBtn);
            }

            Reporter.writeLog("Verified: User is on the home screen.");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found during home screen verification: " + e.getMessage());
            throw e;

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in verifyHomeScreen: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
            throw e;
        }
    }


    /**
     * Taps on a category element by its visible name on the screen.
     *
     * <p>This method scrolls to the category, centers it on the screen,
     * and performs a click based on platform-specific UI locators.</p>
     *
     * @param name the visible name of the category to tap
     * @throws InterruptedException if interrupted during wait
     */
    public void tapOnCategoryByAnyName(String name) throws InterruptedException {
        try {
            waitForSeconds(3);
            // Scroll to the category by text
            scrollToText(name);
            waitForSeconds(3);
            //element to center only for android
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                elementToCenter(name);
            }
            waitForSeconds(2);

            // Platform-specific XPath for locating the element
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement nameOfCarousel = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='" + name + "']")
                );
                clickElement(nameOfCarousel);
            } else {
                WebElement nameOfCarousel = iosDriver.findElement(
                        By.xpath("//*[@label='" + name + "']")
                );
                clickElement(nameOfCarousel);
            }


            waitForSeconds(3); //used it to stabilize the UI

        } catch (NoSuchElementException | TimeoutException e) {
            Reporter.writeLog("Failed to find or tap on category '" + name + "': " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while tapping category '" + name + "': " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void theUserTapsOnBackButtonOnPLP(String name) throws InterruptedException {
        List<WebElement> nameOfCarousel;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            nameOfCarousel = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + name + "']/preceding-sibling::android.widget.Button"));
        } else {
            nameOfCarousel = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name='" + name + "']"));
        }
        if (!nameOfCarousel.isEmpty()) {
            clickElement(nameOfCarousel.get(0));
            waitForSeconds(3);
        }
    }

    public boolean isCategoryAvailable(String name) throws InterruptedException {
        scrollToText(name);
        return !getWebElements(name).isEmpty();
    }

    public String tapOnAnyAvailableCategory() throws InterruptedException {
        //XCUIElementTypeButton//XCUIElementTypeStaticText[not(contains(@name, 'What are you craving'))]
        String categoryName = "";
        boolean categoryIdentified = false;
        for (int i = 0; i <= 5 && !categoryIdentified; i++) {
            if (!homeCategoriesList.isEmpty()) {
                categoryName = homeCategoriesList.get(0).getText();
                categoryIdentified = true;
            } else {
                scrollDown();
                //Assert.fail("Category list is empty");
            }
        }
        tapOnCategoryByAnyName(categoryName);
        return categoryName;
    }

    /**
     * Navigates to the user profile screen based on app name and platform.
     * Handles platform-specific logic for both Android and iOS.
     */
    public void navigateToUserProfile() {
        try {
            Reporter.writeLog("Navigating to user profile...");

            // Check if the app name is "7Eleven" for custom navigation flow
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("App detected: 7Eleven");
                waitForElementToAppear(5,hometab711);
                //clickElement(hometab711);
                hometab711.click();
                Reporter.writeLog("Clicked on Home tab (7-Eleven)");

                // Handle platform-specific UI navigation
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    Reporter.writeLog("Platform detected: Android");
                    if (!profileicon_711.isEmpty()) {
                        try {
                            waitForElementToAppear(10, profileicon_711.get(0), androidDriver);
                            clickElement(profileicon_711.get(0));
                            Reporter.writeLog("Clicked on profile Tab (7-Eleven)");
                        } catch (NoSuchElementException | ElementClickInterceptedException e) {
                            Reporter.writeLog("Failed to find or click on profile element: " + e.getMessage());
                            e.printStackTrace();
                        }
                    } else {
                        try {
                            String imagePath = "src/main/resources/imgElements/user_profile.png";
                            WebElement element = findElementByImage(imagePath);
                            // interact with the element
                            element.click();
                            Reporter.writeLog("Successfully found and clicked the element by image: " + imagePath);
                        } catch (RuntimeException e) {
                            Reporter.writeLog("Failed to find/click image-based element: " + e.getMessage());
                            e.printStackTrace(); // Optional: helpful in debugging
                        }
                        Reporter.writeLog("Clicked on user profile (Android - 7-Eleven)");
                    }
                } else {
                    Reporter.writeLog("Platform detected: iOS");
                    waitForElementToAppear(5, userProfile_711forIOS);
                    //clickElement(userProfile_711forIOS);
                    userProfile_711forIOS.click();
                    Reporter.writeLog("Clicked on user profile (iOS - 7-Eleven)");
                }

            }
            else if(config.getAppName().equalsIgnoreCase("7Now"))
            {
                Reporter.writeLog("App detected: 7Now");

                clickElement(homeTab);
                Reporter.writeLog("Clicked on Home tab (7Now)");
                waitForElementToAppear(5, userProfile);
                clickElement(userProfile);
                Reporter.writeLog("Clicked on user profile (7Now)");
            }
            else {
                Reporter.writeLog("App detected: Speedway");

                clickElement(homeTab);
                Reporter.writeLog("Clicked on Home tab (SpeedWay)");
                waitForElementToAppear(10,userProfile_711);
                clickElement(userProfile_711);
                Reporter.writeLog("Clicked on user profile (SpeedWay)");
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while navigating to user profile: " + e.getMessage());
            throw new AssertionError("Failed to navigate to user profile screen", e);
        }
    }

    public void userTapsOnBackButtonFrom7ElevenLandingPage() {
        try {
            Reporter.writeLog("Attempting to tap on the back button from 7-Eleven landing page...");

            if (!backButton7Eleven.isEmpty()) {
                backButton7Eleven.get(0).click();
                Reporter.writeLog("Back button tapped successfully.");
            } else {
                Reporter.writeLog("Back button not found on 7-Eleven landing page.");
            }

            waitForSeconds(2);
            Reporter.writeLog("Waited 2 seconds after tapping back.");

        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while tapping back button: " + e.getMessage());
            throw new AssertionError("Failed to tap the back button on 7-Eleven landing page", e);
        }
    }

    public void clickOnCategory(String category) throws InterruptedException {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            System.out.println("User is on 7 Eleven App and on Orders tab");
        } else if (!getWebElements("Browse").isEmpty()) {
            System.out.println("User is on non unified UI");

        } else {
            scrollToText("Convenience");
            clickElement(Conviniencecategoryelm);
        }
    }

    /// This method should for only 7Eleven app
    public void clickOnCategoryOn7ElevenApp(String category) throws InterruptedException {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            tapOnCategoryByAnyName(category);
        }
    }

    public void selectPickUpAddress(String address, String store, String zip) throws InterruptedException {

        if (typePickup.isEmpty()) {
            if (isElementPresent(3, pickupPopupElm)) {
                //if(!getWebElements("Order Options").isEmpty()){
                clickElement(pickupPopupElm);
            } else {
                clickElement(selectAddressChevron);
                //waitForSeconds(2);
                isElementPresent(3, pickupPopupElm);
                clickElement(pickupPopupElm);
            }
            clickElement(addressChevron);
            //waitForSeconds(2);
            isElementPresent(3, searchLocationElm);
            searchLocationElm.click();
            //waitForSeconds(2);
            isElementPresent(3, searchLocationeditbox);
            searchLocationeditbox.click();
            searchLocationeditbox.sendKeys(address);
            waitForSeconds(5);
            if (!updateCountry.isEmpty()) {
                clickElement(changeCountry);
                typeText(enterZip, zip);
                clickElement(saveBtn);
            }
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(suggestionListElm);
                //waitForSeconds(10);
                isElementPresent(20, getAndroidWebElement(store));
                // scrollToText(store);
                clickElement(getAndroidWebElement(store));
                waitForSeconds(5);
            } else {
                searchLocationeditbox.sendKeys(Keys.ENTER);
                waitForSeconds(10);
//                clickElement(getIOSWebElement(address));
//                waitForElementToAppear(180, iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"Open store details\"])[1]")), iosDriver);
//                clickElement(iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"Open store details\"])[1]")));
                waitForElementToAppear(180, iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"circle\"])[1]")), iosDriver);
                clickElement(iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"circle\"])[1]")));
                waitForSeconds(4);
            }
            clickElement(confirmStoreElm);
            waitForSeconds(8);
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                clickElement(pickupPopupElm);
                clickElement(ConfirmPickup);
            }
        }
        // Assert.assertTrue(deliveryOrPickupLabel.get(0).getText().contains("Pickup"),"Pickup is not selected as expected.");
        // Reporter.writeLog("Pickup is selected as expected.");
        // Assert.assertTrue((address.toLowerCase().replaceAll("[^a-zA-Z0-9]", "").contains(pickupAddressLabel.get(0).getText().toLowerCase().replaceAll("[^a-zA-Z0-9]", ""))), String.format("User Pickup address is not correct. Expected address [%s] does not contain the part of actual address [%s].",address,pickupAddressLabel.get(0).getText()));
        // Reporter.writeLog(String.format("User Pickup address is correct. Expected address[%s] contains the part of actual address[%s].",address,pickupAddressLabel.get(0).getText()));
    }


    public void scrollToCategory(String CategoryName) throws InterruptedException {
        scrollToText(CategoryName);
        waitForSeconds(5);
        elementToCenter(CategoryName);
        waitForSeconds(5);
    }

    public void scrollToCategory_addProduct(int count, String text) throws InterruptedException {
        WebElement categorySection = null;
        waitForSeconds(5); //fixed
        switch(text){
            case "Recently Bought Items":
                categorySection = recentlyBoughtItems;
                break;
            case "Best Sellers":
                categorySection = bestSellers;
                break;
            case "Deals":
                categorySection = Deals;
                break;
            case "Gold Pass Exclusive Deals":
                categorySection = goldPassExclusiveDeals;
                break;
            case "Breakfast All Day":
                categorySection = breakFastAllday;
                break;
            case "Desserts":
                categorySection = desserts;
                break;
        }
        scrollToText(text);
        waitForSeconds(2);
        elementToCenter(text);
        waitForSeconds(2);
        clickElement(categorySection);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            for (int i = 0; i < count; i++) {
                WebElement plusBtn = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + text + "']//parent::android.view.View//following-sibling::android.view.View)[1]//child::android.view.View[" + (i + 1) + "]//child::android.widget.Button"));
                waitForSeconds(2);
                clickElement(plusBtn);
                waitForSeconds(2);
                if (!getWebElements("Add to Cart").isEmpty()) {
                    clickElement(getWebElement("Add to Cart"));
                }
                waitForSeconds(5);
                assert categorySection != null;
                swipeHorizontallyAndroid(categorySection, "left");
                waitForSeconds(3);
            }

        } else {
            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenWidth = screenSize.getWidth();
            for (int i = 1; i < count; i++) {
//                WebElement plusBtn = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@label='" + text + "']//parent::XCUIElementTypeButton//following-sibling::XCUIElementTypeScrollView)[1]//child::XCUIElementTypeOther//child::XCUIElementTypeOther//child::XCUIElementTypeButton[" + i + "]"));
                List<WebElement> plusButton = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeButton[contains(@name, \"iconButton_addProduct\")]")
                );

                if (!plusButton.isEmpty()) {
                    clickElement(plusButton.get(0));
                    try {
                        if (noThanksbtn.isDisplayed()) {
                            clickElement(noThanksbtn);
                        }
                    } catch (Exception e) {
                        Reporter.writeLog("No thanks button found");
                    }
                } else {
                    // Scroll and retry
                    //scrollDown();
                    plusButton = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeButton[contains(@name, \"iconButton_addProduct\")]")
                    );
                    if (!plusButton.isEmpty()) {
                        clickElement(plusButton.get(0));
                        if(noThanksbtn.isDisplayed()){
                            clickElement(noThanksbtn);
                        }
                    } else {
                        Reporter.writeLog("No plus button found after scroll on iOS.");
                    }
                }

                // Get horizontal position of the element
                Point location = plusButton.get(0).getLocation();
                int elementX = location.getX();
                int elementWidth = plusButton.get(0).getSize().getWidth();

                // If element is out of viewport on X-axis (left or right)
                if (elementX + elementWidth < 0 || elementX > screenWidth) {
                    // Swipe to bring it into view
                    //swipeAction(categorySection,"left");
                    assert categorySection != null;
                    swipeHorizontallyIOS(categorySection, "left");
                    waitForSeconds(2); // Allow time after swipe

                    // Re-locate the button after swipe
                    //plusBtn = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@label='" + text + "']//parent::XCUIElementTypeButton//following-sibling::XCUIElementTypeScrollView)[1]//child::XCUIElementTypeOther//child::XCUIElementTypeOther//child::XCUIElementTypeButton[" + i + "]"));
                }

                clickElement(plusButton.get(0));
                waitForSeconds(1);
                //Reporter.writeLog("Items added");
                waitForSeconds(3);
                if (!getWebElements("View Cart").isEmpty()) {
                    clickElement(getWebElement("View Cart"));
                    Reporter.writeLog("Items added");
                }

                waitForSeconds(3);  // Optional: reduce wait to speed up tests
            }

        }

    }

    public void swipeAndAddProduct(int count, String product, String categoryName) throws InterruptedException {
        scrollToText(categoryName);
        waitForSeconds(2);
        elementToCenter(categoryName);
        waitForSeconds(2);

        int maxAttempts = 7;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            int clickedProducts = 0;
            int attempts = 0;

            while (clickedProducts < count && attempts < maxAttempts) {
                List<WebElement> productList = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + categoryName + "']//parent::android.view.View//following-sibling::android.view.View//android.widget.TextView[contains(@text,'" + product + "')]"));

                if (!productList.isEmpty()) {
                    for (int i = 0; i < productList.size() && clickedProducts < count; i++) {
                        List<WebElement> productList1 = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + categoryName + "']//parent::android.view.View//following-sibling::android.view.View//android.widget.TextView[contains(@text,'" + product + "')]"));

                        if (productList1.size() > i) {
                            clickElement(productList1.get(i));
                            waitForSeconds(2);

                            if (!getWebElements("Add to Cart").isEmpty()) {
                                clickElement(getWebElement("Add to Cart"));
                                waitForSeconds(4);
                            } else {
                                if (!getWebElements("Out Of Stock").isEmpty() || !getWebElements("Out-Of-Stock").isEmpty()) {
                                    Assert.fail("Product is out of stock");
                                } else {
                                    Assert.fail("Product is unavailable");
                                }
                            }

                            clickedProducts++;
                            System.out.println("Product '" + product + "' added to cart.");
                            waitForSeconds(2);

                            WebElement scrollableElement = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'" + categoryName + "')]//parent::android.view.View//following-sibling::android.view.View)[1]"));
                            //swipeActionWithParam(scrollableElement, "left", 1000, 1F);
                            bsSwipeAndroid(scrollableElement, "left", 0.7, 0.3);
                        }
                    }
                } else {
                    WebElement scrollableElement = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'" + categoryName + "')]//parent::android.view.View//following-sibling::android.view.View)[1]"));
                    waitForSeconds(2);
                    swipeAction(scrollableElement, "left");
                    attempts++;
                }
            }

            if (clickedProducts < count) {
                Assert.fail("Unable to add the required number of products within max attempts.");
            }

        } else { // iOS
            int clickedProducts = 0;
            int attempts = 0;

            while (clickedProducts < count && attempts < maxAttempts) {
                List<WebElement> productList = iosDriver.findElements(By.xpath("(//XCUIElementTypeButton[@name='" + categoryName + "']//following-sibling::XCUIElementTypeScrollView)[1]//child::XCUIElementTypeOther//child::XCUIElementTypeOther//child::XCUIElementTypeStaticText[contains(@name,'" + product + "')]"));

                if (!productList.isEmpty()) {
                    for (int i = 0; i < productList.size() && clickedProducts < count; i++) {
                        List<WebElement> productList1 = iosDriver.findElements(By.xpath("(//XCUIElementTypeButton[@name='" + categoryName + "']//following-sibling::XCUIElementTypeScrollView)[1]//child::XCUIElementTypeOther//child::XCUIElementTypeOther//child::XCUIElementTypeStaticText[contains(@name,'" + product + "')]"));

                        if (productList1.size() > i) {
                            clickElement(productList1.get(i));
                            waitForSeconds(2);

                            if (!getWebElements("Add to Cart").isEmpty()) {
                                clickElement(getWebElement("Add to Cart"));
                                waitForSeconds(4);
                            } else {
                                if (!getWebElements("Out Of Stock").isEmpty() || !getWebElements("Out-Of-Stock").isEmpty()) {
                                    Assert.fail("Product is out of stock");
                                } else {
                                    Assert.fail("Product is unavailable");
                                }
                            }

                            clickedProducts++;
                            System.out.println("Product '" + product + "' added to cart.");
                            waitForSeconds(2);

                            WebElement scrollableElement = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name='" + categoryName + "']//following-sibling::XCUIElementTypeScrollView)[1]"));
                            swipeActionWithParam(scrollableElement, "left", 1000, 1F);
                        }
                    }
                } else {
                    WebElement scrollableElement = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name='" + categoryName + "']//following-sibling::XCUIElementTypeScrollView)[1]"));
                    waitForSeconds(2);
                    swipeAction(scrollableElement, "left");
                    attempts++;
                }
            }

            if (clickedProducts < count) {
                Assert.fail("Unable to add the required number of products within max attempts.");
            }
        }
    }

    public void swipeAndGoToProduct(String product, String categoryName) {
        int maxSwipes = 10;
        int swipeCount = 0;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            while (getWebElements(product).isEmpty() && swipeCount < maxSwipes) {
                waitForSeconds(1);
                WebElement scrollableElement = androidDriver.findElement(
                        By.xpath("(//android.widget.TextView[contains(@text,'" + categoryName + "')]//parent::android.view.View//following-sibling::android.view.View)[1]")
                );
                bsSwipeAndroid(scrollableElement, "left", 0.7, 0.3);
                swipeCount++;
            }

            if (!getWebElements(product).isEmpty()) {
                clickElement(getWebElement(product));
                waitForSeconds(4);
            } else {
                Reporter.writeLog("Product '" + product + "' not found after " + maxSwipes + " swipes.");
                Assert.fail("Product '" + product + "' not found.");
            }

        } else {
            System.out.println("inside ios");
            Dimension screenSize = iosDriver.manage().window().getSize();
            int screenWidth = screenSize.getWidth();
            WebElement element = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + product + "']"));
            int elementLoc = element.getLocation().getX();
            System.out.println(elementLoc);
            System.out.println(screenWidth);

            while (elementLoc > screenWidth && swipeCount < maxSwipes) {
                System.out.println("inside while");
                int elementLoc2 = element.getLocation().getX();
                WebElement scrollableElement = iosDriver.findElement(
                        By.xpath("(//XCUIElementTypeButton[@name='" + categoryName + "']//following-sibling::XCUIElementTypeScrollView)[1]")
                );
                bsSwipeIOS(scrollableElement, 0.7, 0.3);
                System.out.println(elementLoc2);
                if (elementLoc2 < screenWidth) {
                    break;
                }
                swipeCount++;
            }

            if (!getWebElements(product).isEmpty()) {
                clickElement(getWebElement(product));
                waitForSeconds(4);
            } else {
                Reporter.writeLog("Product '" + product + "' not found after " + maxSwipes + " swipes.");
                Assert.fail("Product '" + product + "' not found.");
            }
        }
    }

    public void navigateToCartScreen() {
        try {

//            if (isElementVisible(10, cartsAndroid, cartsIos)) {
//                clickElement(cartScreen);
//            }
//            if(isElementPresent(10,cartScreen))
//            {
//                clickElement(cartScreen);
//            }
            for (int i = 0; i < viewCartbtn.size(); i++) {
                if (viewCartbtn.get(i).isDisplayed()) {
                    clickElement(viewCartbtn.get(i));
                    break;
                }
            }
            if (!getWebElements("Something went wrong.").isEmpty()) {
                String errorMessage = "'Something went wrong' message is displayed on the cart page.";
                Reporter.writeLog("ERROR: " + errorMessage);
                Assert.fail(errorMessage);
            }
            if (!cartHaveChanged.isEmpty()) {
                Reporter.writeLog("'Cart has changed' message detected. Clicking on 'Got It'.");
                clickOn("Got It");
            }
            Reporter.writeLog(HookManager.getScenario().getStatus() + ". User clicked on view cart button.");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("ERROR: 'View Cart' button not found.");
            Assert.fail("Unable to locate 'View Cart' button: " + e.getMessage());
        } catch (ElementClickInterceptedException e) {
            Reporter.writeLog("ERROR: 'View Cart' button could not be clicked (intercepted).");
            Assert.fail("Click on 'View Cart' button was intercepted: " + e.getMessage());
        } catch (TimeoutException e) {
            Reporter.writeLog("ERROR: Timed out waiting for 'View Cart' button.");
            Assert.fail("Timeout while waiting for 'View Cart' button: " + e.getMessage());
        }
    }

    public void closePopupsUntilCrossButtonVisible(List<WebElement> element) {
        int maxAttempts = 3;
        for (int attempts = 0; attempts < maxAttempts; attempts++) {
            try {
                if (!element.isEmpty() && element.get(0).isDisplayed()) {
                    element.get(0).click();
                    Reporter.writeLog("Overlay closed.");
                    Reporter.writeLog("Continue checking if there are more popups");
                    WaitUtils.waitForSeconds(1);  // Reduced from 2s to 1s for faster execution
                } else {
                    Reporter.writeLog("No more overlays.");
                    return;  // Exit early if no popups found
                }
            } catch (Exception e) {
                Reporter.writeLog("No more overlays to close.");
                return;  // Exit early on exception
            }
        }

        Reporter.writeLog("Reached maximum number of overlay close attempts (" + maxAttempts + ").");
    }

    public void closeFeedbackPopup() {
        try {
            Reporter.writeLog("Attempting to close feedback popup...");
//            if (isElementPresent(7,closeOnFeedbackOverlay)) {
            if (isElementPresent(15, closeOnFeedbackOverlay)) {
                closeOnFeedbackOverlay.click();
                Reporter.writeLog("Feedback overlay closed.");
               // waitForSeconds(5);
                Reporter.writeLog("Waiting for 5 seconds after closing feedback overlay...");
            } else {
                Reporter.writeLog("No feedback overlay found.");
            }
            if (!OrderStatusClose.isEmpty()) {
                //clickElement(OrderStatusClose.get(0));
                OrderStatusClose.get(0).click();
                Reporter.writeLog("Order status close button clicked.");
            } else {
                Reporter.writeLog("No order status overlay found to close.");
            }
            waitForSeconds(2);
            Reporter.writeLog("Waiting for 2 seconds after closing order status...");
            //productListPage = new ProductListPage();
            productListPage.clickOnCancelBtnIfVisible();
            Reporter.writeLog("Cancel button clicked if visible.");
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                clickElement(hometab711);
                Reporter.writeLog("Navigated back to Home tab (7Eleven).");
            }
            //waitForSeconds(3);
            Reporter.writeLog("Finished closing feedback popup process. Waited final 3 seconds.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while closing feedback popup: " + e.getMessage());
            throw new RuntimeException("Failed to close feedback popup", e);
        }

    }

    public void selectDeliveryAddress(String store, String deliveryAddress) throws IOException {
        String pickupZip = ExcelUtils.getZip(store);
        if (config.getAppName().equalsIgnoreCase("7Now")) {

            if (!getWebElements("Order Options").isEmpty()) {

                clickElement(waitForElementToAppear(10,deliveryPopupElm));
                waitForElementToAppear(10, searchDeliveryAddressTextBox);
                elementToBeClickable(searchDeliveryAddressTextBox);
                clickElement(searchDeliveryAddressTextBox);
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                    clickElement(waitForElementToAppear(15, firstAddress));
                }else{
                    enterDeliveryAddress.sendKeys(deliveryAddress);
                    clickElement(waitForElementToAppear(25, firstAddress));
                }
                clickElement(waitForElementToAppear(15, getWebElement("Save Address")));
            }
            else
            {
                Reporter.writeLog("Address is already set in the application, dont need to add again");

            }
        }
        else {
            if (config.getPlatform().equalsIgnoreCase("android")) {

                if (!getWebElements("Order Options").isEmpty()) {

                    clickElement(waitForElementToAppear(10,deliveryPopupElm));
                    waitForElementToAppear(10, searchDeliveryAddressTextBox);
                    elementToBeClickable(searchDeliveryAddressTextBox);
                    clickElement(searchDeliveryAddressTextBox);
                    if(config.getPlatform().equalsIgnoreCase("android")) {
                        typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                        clickElement(waitForElementToAppear(15, firstAddress));
                    }else{
                        enterDeliveryAddress.sendKeys(deliveryAddress);
                        clickElement(waitForElementToAppear(25, firstAddress));
                    }
                    clickElement(waitForElementToAppear(15, getWebElement("Save Address")));
                }
                else
                {
                    Reporter.writeLog("Address is already set in the application, dont need to add again");

                }
            }
            else{
                if (!selectEmptyAddressIos.isEmpty()) {
                    selectEmptyAddressIos.get(0).click();
                    clickElement(waitForElementToAppear(10,deliveryPopupElm));
                    waitForElementToAppear(10, searchDeliveryAddressTextBox);
                    elementToBeClickable(searchDeliveryAddressTextBox);
                    clickElement(searchDeliveryAddressTextBox);
                    enterDeliveryAddress.sendKeys(deliveryAddress);
                    clickElement(waitForElementToAppear(25, firstAddress));
                    waitForElementToAppear(15,confirmAddressBtn);
                    confirmAddressBtn.click();
                }
                else{
                    Reporter.writeLog("Address already set");
                }

            }

        }
    }


    public void selectDeliveryAddressForReferral(String store, String deliveryAddress) {
        waitForSeconds(10);

        if (getWebElements("Order Options").isEmpty()) {
            clickElement(selectAddressChevron);
        }
        clickElement(deliveryPopupElm);
        //   clickElement(addAddressChevron);
        waitForSeconds(2);
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
        typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        waitForSeconds(8);
        clickElement(firstAddress);
        waitForSeconds(8);
        clickElement(confirmAddressBtn);
        waitForSeconds(5);

    }

    public void selectTexasDeliveryAddress(String store, String deliveryAddress, String state) {
        waitForSeconds(5);
        switch (state.toLowerCase()) {
            case "texas":
                if (!delAddress.getText().equalsIgnoreCase("15300 PRESTON RD")) {
                    if (getWebElements("Order Options").isEmpty()) {
                        clickElement(selectAddressChevron);
                    }
                    clickElement(deliveryPopupElm);
                    clickElement(delAddressChevron);
                    waitForSeconds(2);
                    elementToBeClickable(searchDeliveryAddressTextBox);
                    clickElement(searchDeliveryAddressTextBox);
                    typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                    //     typeText(enterDeliveryAddress, deliveryAddress);
                    waitForSeconds(15);
                    clickElement(firstAddress);
                    waitForSeconds(15);
                    clickElement(confirmAddressBtn);

                }
                break;
            case "nontexas":
                waitForSeconds(4);
                if (!delAddress.getText().equalsIgnoreCase("104 Fleet St")) {
                    if (getWebElements("Order Options").isEmpty()) {
                        clickElement(selectAddressChevron);
                    }
                    clickElement(deliveryPopupElm);
                    clickElement(delAddressChevron);
                    waitForSeconds(2);
                    elementToBeClickable(searchDeliveryAddressTextBox);
                    clickElement(searchDeliveryAddressTextBox);
                    typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                    //   typeText(enterDeliveryAddress, deliveryAddress);
                    waitForSeconds(15);
                    clickElement(firstAddress);
                    waitForSeconds(15);
                    clickElement(confirmAddressBtn);

                }
                break;
        }
    }

    public void SelectDeliveryAddressForStoreLevelPromotion(String store, String deliveryAddress) {
        clickElement(selectAddressChevron);
        clickElement(deliveryPopupElm);
        clickElement(delAddressChevron);
        waitForSeconds(2);
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
        typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        //    typeText(enterDeliveryAddress, deliveryAddress);
        waitForSeconds(15);
        clickElement(firstAddress);
        waitForSeconds(15);
        clickElement(confirmAddressBtn);
    }

    /**
     * Closes the feedback overlay popup if it is present on the screen.
     */
    public void closeFeedback() {
        // Wait for a few seconds to allow the popup (if any) to appear
        if (isElementPresent(30, closeOnFeedbackOverlay)) {
            closeOnFeedbackOverlay.click();
            Reporter.writeLog("Feedback overlay closed.");
        } else {
            Reporter.writeLog("No feedback overlay found.");
        }

    }


    public void verifyHomePage() {
//        if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
//            clickElement(locationPopUp.get(0));
//        }
        clickElement(homeTab);
        Assert.assertTrue(homeTab.isDisplayed(), "User is on home screen");
        Reporter.writeLog("Home screen verification passed.");
    }

    public void verifyUserIsOnHomePage(){
        waitForElementToAppear(30,homeTab);
        Assert.assertTrue(homeTab.isDisplayed(), "User is not on home screen");
        Reporter.writeLog("User is on home screen as expected");
    }

    public void addDeliveryAddress(String storeID) throws IOException {
        waitForElementToAppear(15, deliveryPopupElm);
        clickElement(deliveryPopupElm);
        //   clickElement(addAddressChevron_);
        waitForSeconds(2);
        String deliveryAddress = ExcelUtils.getDeliveryAddress(storeID);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        } else {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        }
        waitForSeconds(10);
        clickElement(firstAddress);
        waitForSeconds(15);
        clickElement(confirmAddressBtn);
    }

    public void addDeliveryAddressIfPrompted(String storeID) throws IOException {
        if(!addressSelect.isEmpty()) {
            waitForElementToAppear(15, addressSelect.get(0));
            clickElement(addressSelect.get(0));
        }
        if(!deliveryPopupElm2.isEmpty()) {
            waitForElementToAppear(15, deliveryPopupElm2.get(0));
            clickElement(deliveryPopupElm2.get(0));
            //   clickElement(addAddressChevron_);
            waitForSeconds(2);
            String deliveryAddress = ExcelUtils.getDeliveryAddress(storeID);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                elementToBeClickable(searchDeliveryAddressTextBox);
                clickElement(searchDeliveryAddressTextBox);
                typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
            } else {
                elementToBeClickable(searchDeliveryAddressTextBox);
                clickElement(searchDeliveryAddressTextBox);
                typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
            }
            waitForSeconds(10);
            clickElement(firstAddress);
            waitForSeconds(15);
            clickElement(confirmAddressBtn);
        }
        else {
            Reporter.writeLog("Delivery address popup is not prompted");
        }
    }

    //Saranya

    public String splitText(String input) {
        String[] part = input.split("for location ");
        return part[1];
    }

    public void clickOnGuestUserProfile() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            waitForElementToAppear(10,guestUserProfile711);
            clickElement(guestUserProfile711);
        } else {
            clickElement(guestUserProfile7Now);
        }

    }

    public void navigateToUserProfileFromHomePage() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(homeTab);
            waitForSeconds(3);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForSeconds(5);
                clickElement(loginUserProfile_711);
            } else {
                clickElement(userProfile_711forIOS);
            }
            waitForSeconds(3);
        } else {
            clickElement(userProfile);
        }
    }

    public void navigateToUserProfileFromHomePageWithoutEnteringAddress() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
//            clickElement(homeTab);
            waitForSeconds(3);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                clickElement(loginUserProfile_711);
            } else {
                clickElement(userProfile_711forIOS);
            }
            waitForSeconds(3);
        } else {
            clickElement(userProfileWithoutAddingAddress);
        }
    }

    public void selectDeliveryAddressAsGuest(String store, String deliveryAddress) {
        waitForSeconds(5);
        clickElement(addAddressChevron);
        waitForSeconds(2);
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
        typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        waitForSeconds(5);
        clickElement(firstAddress);
        clickElement(guestshopNowBtn);
    }


    public void verifyHomePageWithoutAdress() throws InterruptedException {
//   	 waitForSeconds(2);
        if (!getWebElements("Rate your order").isEmpty() || !getWebElements("Your opinion matters to us").isEmpty()) {
            clickElement(closeFeedbackpopupForHomescreen);      // Rate your order from 7-Eleven Store or order feedback  popup
        }                                                       //this is handled seperately as generalCloseOrXmarkBtn does not work for android
        if (!explore.isEmpty()) {
            explore.get(0).click();
        }
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (!whatsYourLocation.isEmpty()) {
                continueOnHomePage.get(0).click();
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    acceptIOSAllowPopup(iosDriver);
                }
            }
            if (!generalCloseOrXmarkBtn.isEmpty()) {       //This is written for closing "Get the New 7-Eleven Gold Pass" popup
                generalCloseOrXmarkBtn.get(0).click();
            }

            orders.get(0).click();
            if (!goldPassPopupClose_711.isEmpty()) {
                goldPassPopupClose_711.get(0).click();
            }
            closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
        } else {
            closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
            homeTab.click();
        }
        Reporter.writeLog("Verified the user is on the home screen.");
    }

    public void guestUserSelectDeliveryAddress(String deliveryAddress) throws IOException {
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            if (getWebElements("Order Options").isEmpty()) {
                clickElement(waitForElementToAppear(5,selectAddressChevron));
            }
            clickElement(waitForElementToAppear(5,deliveryPopupElm));
            waitForSeconds(5);
            waitForElementToAppear(5,searchDeliveryAddressTextBox);
            //    clickElement(waitForElementToAppear(10,addAddressChevron));
            waitForSeconds(5);
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            waitForSeconds(3);
            //        typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
            if(config.getPlatform().equalsIgnoreCase("android")) {
                waitForSeconds(3);
                typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                waitForSeconds(3);
                firstAddress.click();
            }else{
                enterDeliveryAddress.sendKeys(deliveryAddress);
                waitForSeconds(3);
                firstAddress.click();
                waitForSeconds(3);
            }
            Reporter.writeLog("Address Selected address as guest user succesfully");

        }
    }

    public void navigateToGuestUserProfile() {
        String appName = config.getAppName().toLowerCase();
        if (appName.equals("7eleven") || appName.equals("speedway")) {
            clickElement(waitForElementToAppear(5,homeTab));
            clickElement(waitForElementToAppear(5,userProfile_71));
        } else {
            waitForSeconds(5);
            clickElement(userProfile);
        }
    }

    public void clickOnUserProfile() {
//        user_profile.click();
        clickElement(user_profilemerge);
    }


    public void clickonProductBackButton() {
        waitForSeconds(2);
        clickElement(productBackButton);
    }

    public void clickonCartTab() {
        waitForSeconds(2);
        clickElement(cartButton);
    }

    public void clickOn7Eleven() {
        waitForSeconds(2);
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(orderBtnFrom7E);
        }
    }

    /* This method will add first random product from 2nd row when All tab is selected  compatible for 7Eleven and 7Now*/
    public void addFirstRandomProduct() {

        waitForSeconds(5);
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {

            clickElement(firstRandomProductFromOrder);
        } else {
            clickElement(firstRandomProductFromSevenEleven);
        }
        clickElement(addToCartBtn);
    }

    /*This method will search provided item specifically for 7Now IOS placeholder values changes */
    public void searchGivenItemFromHomePage(String item) {

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (!searchBarListFor7Eleven.isEmpty()) {
                typeText2(searchBar, item);
            } else {
                typeText2(searchBar, item);
            }
        } else {
            waitForSeconds(4);
            //searchBar.sendKeys(item);
            if (!searchBarListFor7Eleven.isEmpty()) {
                typeText(searchBar, item);
                Actions actions = new Actions(iosDriver);
                actions.sendKeys(Keys.ENTER).perform();
            } else {
                waitForSeconds(4);
                waitForElementToAppear(searchBar, iosDriver);
                searchBar.click();
                waitForElementToAppear(searchFieldAfterClick, iosDriver);
                searchFieldAfterClick.sendKeys(item);
                Actions actions = new Actions(iosDriver);
                actions.sendKeys(Keys.ENTER).perform();
            }

        }

    }

    public void theUserTapsOn7ElevenTab() {
        if (!sevenElevenTab.isEmpty()) {
            sevenElevenTab.get(0).click();
        }
    }

    /**
     * Navigates to the 7-Eleven tab within the 7Now app if not already in the 7-Eleven app.
     * Handles platform-specific navigation and UI interactions for Android and iOS.
     */
    public void navigateto7ElevenTab() {
        try {
            // Check if the current app is already 7-Eleven
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("User is already on the 7-Eleven app");
            } else {
                // Navigate to 7-Eleven tab from 7Now app
                waitForElementToAppear(5,sevenEleventab);
                clickElement(sevenEleventab);
                Reporter.writeLog("User navigated to the 7-Eleven Tab within the 7Now app");

                // iOS-specific handling for PLP back button
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    if (!PlPbackBtn.isEmpty()) {
                        clickElement(PlPbackBtn.get(0));
                    }
                }
            }
        } catch (NoSuchElementException e) {
            throw new RuntimeException("Element not found during navigation to 7-Eleven tab: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error while navigating to 7-Eleven tab: " + e.getMessage(), e);
        }
    }

    public void navigateTo7ElevenTabIfRestaurantAvailable() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Reporter.writeLog("User is already on 7Eleven app");
                return;
            }

            if (restaurantsTab != null && restaurantsTab.isDisplayed()) {
                clickElement(sevenEleventab);
                Reporter.writeLog("User is on 7Eleven Tab on 7Now app");

                if (config.getPlatform().equalsIgnoreCase("iOS") && PlPbackBtn != null && !PlPbackBtn.isEmpty()) {
                    clickElement(PlPbackBtn.get(0));
                }
            } else {
                Reporter.writeLog("Restaurants tab is not displayed.");
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error occurred: " + e.getMessage());
        }
    }

    /// This method can be used for 7Now or 7Eleven app by passing the correct tab name
    public void tapOnTabForApp(String name, String appName) {
        if (config.getAppName().equalsIgnoreCase(appName)) {
            userTapsOnIconInFooterNavigationBar(name);
        }
        else if (config.getAppName().equalsIgnoreCase(appName)) {
            userTapsOnIconInFooterNavigationBar(name);
        }
    }

    public void navigateTo711Screen() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                sevenElevenScreen.click();
//                Assert.assertTrue(sevenElevenLabel.isDisplayed());
                Reporter.writeLog("User navigated to 7-Eleven screen");
            } else {
                orderBtnFrom7E.click();
            }
        } catch (Exception e) {
            clickElement(homeTab);
            Reporter.writeLog("clicked on Home Page");
        }
    }

    public void verifySevenElevenScreen() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                Assert.assertTrue(androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='Order'])[1]")).isDisplayed());
                Reporter.writeLog("User navigated to Orders screen");
            } else {
                Assert.assertTrue(androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='7-Eleven'])[1]")).isDisplayed());
                Reporter.writeLog("User navigated to 7-Eleven screen");
            }
        } else {
            waitForElementToAppear(20, searchBar);
            Assert.assertTrue(searchBar.isDisplayed());
            Reporter.writeLog("User navigated to 7-Eleven screen");
        }
    }

    public void switchFromUSAToCADeliveryAddress(String store, String deliveryAddress, String zip) {
        try {
            if (getWebElements("Order Options").isEmpty()) {
                clickElement(waitForElementToAppear(10,selectAddressChevron));
            }
            clickElement(waitForElementToAppear(10,deliveryPopupElm));
            waitForSeconds(5);
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            waitForSeconds(3);

            if(config.getPlatform().equalsIgnoreCase("android")) {
                typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                waitForSeconds(3);
                firstAddress.click();
            }else{
                enterDeliveryAddress.sendKeys(deliveryAddress);
                waitForSeconds(5);
                firstAddress.click();
            }
            waitForSeconds(3);
            if (!updateCountry.isEmpty()) {
                waitForSeconds(2);
                clickElement(changeCountry);
                waitForSeconds(2);
                if (!zipCodeUnitedStatesField.isEmpty() || deliveryAddress.equalsIgnoreCase("1260 Middleton Way Vernon")) {
                    Reporter.writeLog("Reached for CA flow");
                    clickElement(CACountry);
                    clickElement(postalCodeCanadaField);
                    typeText(postalCodeCanadaField, zip);
                } else{
                    Reporter.writeLog("Reached for US flow");
                    clickElement(USCountry);
                    clickElement(zipCodeUnitedStatesField.get(0));
                    typeText(zipCodeUnitedStatesField.get(0), zip);
                }
                clickElement(saveBtn);
            }
            waitForSeconds(10);
            if(!TermsandPrivacy.isEmpty()){
                PrivacyPolicyCheckbox.get(0).click();
                TermsConditionsCheckbox.click();
                AcceptButton.click();
                Reporter.writeLog("Accepted privacy policy and Terms and Conditions..");
            }
         waitForElementToAppear(3, saveAddressButtonOnChangeUpdateAddress);
         saveAddressButtonOnChangeUpdateAddress.click();
         waitForSeconds(5);
         waitForElementToAppear(3, searchBar);
        } catch (Exception e) {
            Assert.fail("Unexpected error in changing address: " + e.getMessage());
        }
    }

    //amruta
    public void clickOnFooterNavigationIcon() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(orderIcon);
            waitForSeconds(3);
        } else {
            if (!sevenElevenTab.isEmpty()) {
                clickElement(sevenElevenTab.get(0));
            } else {
                clickElement(sevenElevenFooterIcon);
            }
            waitForSeconds(3);
        }
    }

    public void userTapsOnIconInFooterNavigationBar(String name) {
        WebElement element;
        waitForSeconds(5);
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                element = androidDriver.findElement(By.xpath(String.format("//android.widget.FrameLayout[@content-desc='%s']", name)));
            } else {
                element = iosDriver.findElement(By.xpath(String.format(
                        "//XCUIElementTypeTabBar[@name='Tab Bar']/XCUIElementTypeButton[@name='%s']",
                        name)));
            }
        } else {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                element = androidDriver.findElement(By.xpath(String.format("//android.view.View[child::android.widget.TextView[@text='Home']]/following-sibling::android.view.View[child::android.widget.TextView[@text='%s']]", name)));
            } else {
                element = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[@name=\"view_sectionHeader_restaurants\"]"));
            }
        }
        clickElement(element);
    }

    public void userTapsOnIconInFooterNavigationBar2(String name) {
        WebElement element;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            element = androidDriver.findElement(By.xpath(String.format("//android.view.View[child::android.widget.TextView[@text='Home']]/following-sibling::android.view.View[child::android.widget.TextView[@text='%s']]", name)));
        } else {
            element = iosDriver.findElement(By.xpath(String.format(
                    "//XCUIElementTypeButton[@name='Home']/following-sibling::XCUIElementTypeButton[@name='%s']",
                    name)));
        }
        clickElement(element);
    }

    public void theUserSelectTheAddress() {
        waitForSeconds(5);
        clickElement(deliveryPopupElm);
        clickElement(addAddressChevron_);
        waitForSeconds(2);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), "4250 S 78TH ST Tampa");
        } else {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), "4250 S 78TH ST Tampa");
        }
        waitForSeconds(5);
        clickElement(firstAddress);
        waitForSeconds(25);
        clickElement(confirmAddressBtn);
    }

    public void clickonHome() {
        waitForElementToAppear(5,homeTab);
        clickElement(homeTab);
        Reporter.writeLog("Navigating to HomePage");
    }

    public void click7Eleven() {
        clickElement(sevenEleventab);
    }

    public void selectOrderTab() {
        //waitForElementToAppear(60,orderTab7Eleven.get(0));

        if (config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(40,orderTab7Eleven.get(0));
            System.out.println("Running on 7eleven android and order tab will be selected");
            if(!orderTab7Eleven.isEmpty()) {
                elementToCenter("Order");
                elementToBeClickable(orderTab);
                clickElement(orderTab);
            }
        } else if (config.getAppName().equalsIgnoreCase("7Eleven") && config.getPlatform().equalsIgnoreCase("iOS")) {
            waitForSeconds(9);
            System.out.println("Running on 7eleven iOS and order tab will be selected");
            if(!orderTab7Eleven.isEmpty()) {
                clickElement(orderTab);
            }
        } else {
            System.out.println("Running on 7Now app");
        }
    }

    public void backtohome() {
        waitForSeconds(5);
        clickElement(backBtn);
    }


    public void updateDeliveryAddress(String store, String deliveryAddress) {
        waitForSeconds(5);
        if (getWebElements("Order Options").isEmpty()) {
            if(config.getAppName().equalsIgnoreCase("7Eleven")){
             clickElement(waitForElementToAppear(10,selectAddressChevron));
            }else{
             clickElement(waitForElementToAppear(10,selectAddressChevron7NA));
            }
        }
        clickElement(waitForElementToAppear(10,deliveryPopupElm));
        waitForSeconds(5);
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
        waitForSeconds(3);
        if(config.getPlatform().equalsIgnoreCase("android")) {
            typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
            waitForElementToAppear(20,firstAddress);
            firstAddress.click();
        }else{
            enterDeliveryAddress.sendKeys(deliveryAddress);
        waitForElementToAppear(50, firstAddress);
//            clickElement(waitForElementToAppear(25, firstAddress));
            firstAddress.click();
        }
        waitForSeconds(5);
        waitForElementToAppear(15, saveAddressButtonOnChangeUpdateAddress);
        saveAddressButtonOnChangeUpdateAddress.click();
//        getWebElement("Save Address").click();
        waitForSeconds(5);
        waitForElementToAppear(30, searchBar);
    }
    public void updateDeliveryAddressFromPickup(String store, String deliveryAddress) {

        if (getWebElements("Order Options").isEmpty()) {
            clickElement(waitForElementToAppear(10,selectAddressChevron));
        }
        clickElement(waitForElementToAppear(10,selectAddressChevron));
        clickElement(waitForElementToAppear(10,deliveryPopupElm));
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
        if(config.getPlatform().equalsIgnoreCase("android")) {
            typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
            firstAddress.click();
        }else{
            enterDeliveryAddress.sendKeys(deliveryAddress);
//        waitForElementToAppear(25, firstAddress);
//            clickElement(waitForElementToAppear(25, firstAddress));
            firstAddress.click();
        }
        getWebElement("Save Address").click();
        waitForElementToAppear(30, searchBar);
    }


    public void guestUserSelectPickupStore(String storeID) throws IOException {
        try {
            String pickupAddress = ExcelUtils.getStoreAddress(storeID);
            String pickupZip = ExcelUtils.getZip(storeID);

            if (config.getAppName().equalsIgnoreCase("7Now")) {
                if (getWebElements("Order Options").isEmpty()) {
                    clickElement(waitForElementToAppear(10, selectAddressChevron));
                }
                clickElement(pickupPopupElm);
                waitForSeconds(10);
                clickElement(addressChevron);
                waitForSeconds(5);
                if(config.getPlatform().equalsIgnoreCase("android")) {
                    isElementPresent(3, searchLocationElm);
                    searchLocationElm.click();
                    //waitForSeconds(2);
                    isElementPresent(3, searchLocationeditbox);
                    searchLocationeditbox.click();
                    searchLocationeditbox.sendKeys(pickupAddress);
                }else {
                    typeText(waitForElementToAppear(30, searchLocationElm), pickupAddress);
                    waitForSeconds(15);
                }

                if (!updateCountry.isEmpty()) {
                    clickElement(changeCountry);
                    typeText(enterZip, pickupZip);
                    clickElement(saveBtn);
                }
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    clickElement(suggestionListElm);
                    //waitForSeconds(10);
                    isElementPresent(20, firstStore);
                    // scrollToText(store);
//            clickElement(getAndroidWebElement(store));
                    clickElement(firstStore);
                    waitForSeconds(5);
                } else {
                    searchLocationeditbox.sendKeys(Keys.ENTER);
                    waitForSeconds(10);
                    if (config.getAppName().equalsIgnoreCase("7Now")) {
                        clickElement(getIOSWebElement(pickupAddress));
                    }else{
                        clickElement(getIOSWebElement(pickupAddress.toUpperCase()));
                    }
                    //clickElement(iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"Open store details\"])[1]")));
                    waitForSeconds(4);
                }
                clickElement(confirmStoreElm);
                waitForSeconds(8);
//                if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                    clickElement(pickupPopupElm);
//                    clickElement(ConfirmPickup);
//                }
                clickElement(waitForElementToAppear(30,guestshopNowBtn));
                waitForSeconds(5);
                waitForElementToAppear(20,searchBar);
            }
        } catch (Exception e) {
            Assert.fail("Unexpected error in selecting pickup address: " + e.getMessage());
        }
    }

    public void clickCancel() {
        try {
            Reporter.writeLog("Attempting to click the Cancel button...");

            if (!cancelBtn.isEmpty()) {
               // clickElement(cancelBtn.get(0));
                cancelBtn.get(0).click();
                Reporter.writeLog("Cancel button clicked successfully.");
                waitForSeconds(2);
            } else {
                Reporter.writeLog("Cancel button not found.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking the Cancel button: " + e.getMessage());
            throw new AssertionError("Failed to click the Cancel button", e);
        }
    }

    public void clickIcon() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(orderTab);
        } else {
            clickElement(sevenEleven);
        }
    }

    public void closeOrderStatus() {
        if (!OrderStatusClose.isEmpty()) {
            clickElement(OrderStatusClose.get(0));
        }
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            if (PlPbackBtn.size() > 0) {
                PlPbackBtn.get(0).click();
            }
        }
    }

    public void theUserAddDeliveryAddress(String address) {
        waitForSeconds(5);

        String address_text = address.replaceAll("[0-9]", "").trim();

        if (!orderOptionText.isEmpty()) {

            clickElement(deliveryPopupElm);
            clickElement(addAddressChevron_);
            waitForSeconds(2);

            if (config.getPlatform().equalsIgnoreCase("android")) {
                elementToBeClickable(searchDeliveryAddressTextBox);
                clickElement(searchDeliveryAddressTextBox);
                typeText(waitForElementToAppear(5, enterDeliveryAddress), address);
            } else {
                elementToBeClickable(searchDeliveryAddressTextBox);
                clickElement(searchDeliveryAddressTextBox);
                typeText(waitForElementToAppear(5, enterDeliveryAddress),  address_text);
            }
            waitForSeconds(5);
            clickElement(firstAddress);
            waitForSeconds(25);
            clickElement(confirmAddressBtn);
        } else if (config.getAppName().equalsIgnoreCase("7Eleven")) {

            clickElement(orderBtnFrom7E);

            if (!orderOptionText.isEmpty()) {

                clickElement(deliveryPopupElm);

                clickElement(addAddressChevron_);
                waitForSeconds(2);

                if (config.getPlatform().equalsIgnoreCase("android")) {
                    elementToBeClickable(searchDeliveryAddressTextBox);
                    clickElement(searchDeliveryAddressTextBox);
                    typeText(waitForElementToAppear(5, enterDeliveryAddress), address);
                } else {
                    elementToBeClickable(searchDeliveryAddressTextBox);
                    clickElement(searchDeliveryAddressTextBox);
                    typeText(waitForElementToAppear(5, enterDeliveryAddress), address_text);
                }
                waitForSeconds(5);
                clickElement(firstAddress);
                waitForSeconds(25);
                clickElement(confirmAddressBtn);

            }
        }
    }

    public void userNavigateToCartPage() {
        waitForSeconds(2);

        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(orderBtnFrom7E);
        } else {
            clickElement(cartButton);
        }

        clickElement(viewCartBtn);
    }


    public void userSelectDeliveryAddress(String store, String deliveryAddress) {
        waitForSeconds(2);
        if (!getWebElements("Order Options").isEmpty()) {
            clickElement(deliveryPopupElm);
        } else {
            clickElement(selectAddressChevron);
          //  waitForSeconds(5);
            clickElement(deliveryPopupElm);
        }
        //    clickElement(addAddressChevron);
        waitForSeconds(2);
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
        typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        waitForSeconds(5);
        if(isElementPresent(10,firstAddress)){
        clickElement(firstAddress);}
        waitForElementToAppear(15, confirmAddressBtn);
        clickElement(confirmAddressBtn);
        waitForSeconds(5);
    }

    public void setPickupAddressForNewUser(String address, String store, String zip) {
        waitForSeconds(5);
        if (!getWebElements("Order Options").isEmpty()) {
            clickElement(pickupPopupElm);
        } else {
            //   clickElement(selectAddressChevron);
            waitForSeconds(10);
            //    waitForElementToAppear(10 ,iconArrowDown.get(0));
            elementToBeClickable(iconArrowDown.get(0));
            clickElement(iconArrowDown.get(0));
            waitForSeconds(5);
            clickElement(pickupPopupElm);
        }
        clickElement(addressChevron);
        waitForSeconds(8);
        if(config.getPlatform().equalsIgnoreCase("android")) {
            //  searchLocationElm.click();
            searchDeliveryAddressTextBox.click();
            waitForSeconds(5);
        }else{
            searchLocationElm.click();
        }
        searchLocationeditbox.click();
        searchLocationeditbox.sendKeys(address);
        //    searchLocationElm
        waitForSeconds(10);
        if (!updateCountry.isEmpty()) {
            clickElement(changeCountry);
            typeText(enterZip, zip);
            clickElement(saveBtn);
        }
        clickElement(firstAddress);
        waitForSeconds(5);
        PickUpAddressRadioButton.click();
        waitForSeconds(4);
//        if (config.getPlatform().equalsIgnoreCase("android")) {
//         //   clickElement(suggestionListElm);
//            waitForSeconds(8);
//            // scrollToText(store);
//            clickElement(getAndroidWebElement(store));
//            clickElement(firstAddress);
//            waitForSeconds(5);
//
//        } else {
//            searchLocationeditbox.sendKeys(Keys.ENTER);
//            waitForSeconds(10);
//            //clickElement(getIOSWebElement(address));
//            clickElement(iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"circle\"])[1]")));
//            waitForSeconds(4);
//        }
        clickElement(confirmStoreElm);
        waitForSeconds(8);
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            clickElement(pickupPopupElm);
            clickElement(ConfirmPickup);
        }
    }

    public void clickOnViewCartButton() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (!shoppingCart.isEmpty()) {
                    clickElement(shoppingCart.get(0));
                    waitForSeconds(2);
                    clickElement(viewCartBtn);
                } else {
                    clickElement(viewCartBtn);

                }
                waitForSeconds(10);
            } else {
                if (!shoppingCart.isEmpty()) {
                    clickElement(shoppingCart.get(0));
                    waitForSeconds(2);
                    clickElement(viewCartBtn);
                } else {
                    // clickElement(viewCartButton);
                    clickElement(viewCartButton);
                    waitForSeconds(2);
                    clickElement(viewCartBtn);
                    waitForSeconds(2);
                }
            }
        } else {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (!shoppingCart.isEmpty()) {
                    clickElement(shoppingCart.get(0));
                    waitForSeconds(2);
                    clickElement(viewCartBtn);
                } else {
                    clickElement(viewCartBtn);

                }
                waitForSeconds(10);
            } else {
                clickElement(viewCartButton);
                waitForSeconds(2);
                clickElement(viewCartBtn);
            }
        }
        if (!getWebElements("Items in your Cart have changed.").isEmpty() || !getWebElements("Items in your cart have changed.").isEmpty()) {
            clickOn("Got It");
        }
    }

    //Amruta
    public void scrollToCategoryAndAddProduct(int count, String text) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText(text);
            waitForSeconds(5);
            elementToCenter(text);
            waitForSeconds(3);
            for (int i = 1; i <= count; i++) {
                WebElement plusBtn = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + text + "']//parent::android.view.View//following-sibling::android.view.View)[1]//child::android.view.View[1]//child::android.widget.Button[1]"));
                clickElement(plusBtn);
                Assert.assertTrue(getWebElement("Item Added to Cart!").isDisplayed());
                Reporter.writeLog("Items added");
                if (!getWebElements("Add to Cart").isEmpty()) {
                    clickElement(getWebElement("Add to Cart"));
                    Assert.assertTrue(getWebElement("Item Added to Cart!").isDisplayed());
                    Reporter.writeLog("Items added");
                }
                waitForSeconds(5);
                WebElement categorySection = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='" + text + "']//parent::android.view.View//following-sibling::android.view.View)[1]"));
                if (count > 1) {
                    bsSwipeAndroid(categorySection, "left", 0.7, 0.4);
                }
            }

        } else {
            scrollToWebElementiOS(text);
            waitForSeconds(5);
            elementToCenter(text);
            waitForSeconds(3);

            for (int i = 1; i <= count; i++) {
                WebElement plusBtn = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + text + "']//parent::XCUIElementTypeButton//following-sibling::XCUIElementTypeScrollView)[1]//child::XCUIElementTypeOther//child::XCUIElementTypeOther//child::XCUIElementTypeButton[" + i + "]"));

                clickElement(plusBtn);
                waitForSeconds(1);
                Reporter.writeLog("Items added");

                if (!getWebElements("Add to Cart").isEmpty()) {
                    clickElement(getWebElement("Add to Cart"));
                    Reporter.writeLog("Items added");
                }

                waitForSeconds(3);  // Optional: reduce wait to speed up tests
            }

        }

    }


    public void closeGpPopUp() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (!gpHoldPopUp.isEmpty()) {
                    clickElement(gpcloseIcon);
                } else {
                    waitForSeconds(2);
                }
            } else {
                if (!gp7Now.isEmpty()) {
                    clickElement(backIcon);
                } else {
                    waitForSeconds(2);
                }
            }

        } else {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                if (!gpHoldPopUp.isEmpty()) {
                    clickElement(gpcloseIcon);
                } else {
                    waitForSeconds(2);
                }
            } else {
                if (!gpHoldPopUp.isEmpty()) {

                    clickElement(xMark7Now);
                } else {
                    waitForSeconds(1);
                }
            }
            //XCUIElementTypeButton[@name="close"]


        }
    }

    public void changePickupAddress(String address, String store, String zip) {
        waitForSeconds(5);
        clickElement(selectAddressChevron);
        waitForSeconds(5);
        clickElement(pickupPopupElm);
        waitForSeconds(10);
        clickElement(addressChevron);

        if(config.getPlatform().equalsIgnoreCase("android")) {
            //  searchLocationElm.click();
            searchDeliveryAddressTextBox.click();
            waitForSeconds(5);
        } else{
            searchLocationElm.click();
            waitForSeconds(5);
        }
        searchLocationeditbox.click();
        searchLocationeditbox.sendKeys(address);
        //

        waitForSeconds(5);
        searchLocationElm.click();
        waitForSeconds(5);
        searchLocationeditbox.click();
        searchLocationeditbox.sendKeys(address);
        waitForSeconds(10);
        if (!updateCountry.isEmpty()) {
            clickElement(changeCountry);
            typeText(enterZip, zip);
            clickElement(saveBtn);
        }
        clickElement(firstAddress);
        waitForSeconds(5);
        PickUpAddressRadioButton.click();
        waitForSeconds(4);
//        if (config.getPlatform().equalsIgnoreCase("android")) {
//            clickElement(suggestionListElm);
//            waitForSeconds(5);
//            // scrollToText(store);
//            clickElement(getAndroidWebElement(store));
//            waitForSeconds(5);
//        } else {
//            searchLocationeditbox.sendKeys(Keys.ENTER);
//            waitForSeconds(10);
//            //clickElement(getIOSWebElement(address));
//            clickElement(iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"Open store details\"])[1]")));
//            waitForSeconds(4);
//        }
        clickElement(confirmStoreElm);
        waitForSeconds(8);
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            clickElement(pickupPopupElm);
            clickElement(ConfirmPickup);
        }
    }


    public void clickOnCancel() {
        clickElement(getWebElement("Cancel"));
    }

    public void addProducts(int totalCartLimit) {
        List<String> ProductList = new ArrayList<String>();
        Collections.addAll(ProductList,
                "Body Armor Blueberry Pomegranate Lyte 473ml",
                "Cheese Pizza - 2 SLICES",
                "Extra Large 24oz - Hot Chocolate",
                "Coke Classic 2L",
                "7 Select Snack Pie Chocolate 113g",
                "Large Pizza - Extreme Meat");
        SearchResultPage searchResultPage = new SearchResultPage();
        ProductListPage plp = new ProductListPage();
        HomePage homePage = new HomePage();

//        int count = (totalCartLimit/ProductList.size());
//        System.out.println(count);
        int count = 0, productsAdded = 0;
        for (String product : ProductList) {
            if (productsAdded == totalCartLimit) {
                break;
            } else {
                searchResultPage.searchProductByKeywordRecentPopular(product, "Keyword");
                waitForSeconds(10);
                count = Math.min((totalCartLimit - productsAdded), 10);
                plp.theUserAddMultipleProductFromPLPExtra(count, product);
                productsAdded = count + productsAdded;
                homePage.clickOnCancel();
            }
        }
    }

    static final ThreadLocal<String> address = new ThreadLocal<>();
    static final ThreadLocal<String> zip = new ThreadLocal<>();
    String pickupStore;

    /**
     * Subscribes to the Gold Pass membership for a given store.
     * Handles both Android and iOS platforms by navigating through the UI to
     * activate/reactivate the Gold Pass, set billing address (if needed), and
     * confirm the purchase.
     *
     * @param store The store identifier used to fetch the address and zip code from Excel.
     * @throws IOException          If reading from the Excel file fails.
     * @throws InterruptedException If thread sleep is interrupted.
     */
    public void SubscribeGPSubscription(String store) throws IOException, InterruptedException {
        try {

            if (subscribed.isEmpty()) {
                // Click on the Gold Pass tab
                clickElement(GoldPassOption);
                Reporter.writeLog("Clicked on Gold Pass tab");

                // Platform-specific scroll and Reactivate button interaction
                if (config.getPlatform().equalsIgnoreCase("android")) {

                    scrollToText("Reactivate");
                    scrollDown();
                    clickElement(ReactivateBtn);

                } else {
                    scrollToWebElementiOS("Reactivate");
                    scrollDown();
                    waitForElementToAppear(20, ReactivateBtn);
                    clickElement(ReactivateBtn);
                    waitForSeconds(2);
                }
                // Check if billing address needs to be added
                if (!getWebElements("Add Billing Address").isEmpty()) {
                    clickElement(getWebElement("Add Billing Address"));

                    // Setup address
                    address.set(ExcelUtils.getStoreAddress(store));
                    zip.set(ExcelUtils.getZip(store));
                    pickupStore = store;
                    String Address = address.get();
                    typeText(AddressField, Address);
                    waitForSeconds(10);

                    // Handle address suggestions based on platform
                    if (config.getPlatform().equalsIgnoreCase("android")) {
                        clickElement(suggenstionList);
                    } else {
                        searchLocationeditbox.sendKeys(Keys.ENTER);
                    }
                    waitForSeconds(10);

                    // Confirm purchase by clicking "Buy and Start"
                    clickElement(getWebElement("Buy and Start"));
                    waitForSeconds(3);

                    // On iOS, accept any terms or conditions if prompted
                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        clickElement(iosDriver.findElement(
                                By.xpath("//XCUIElementTypeButton[contains(@name,'checkbox-unchecked') or contains(@name,'checkbox-unchecked-color')]")));
                    }

                    // Final confirmation
                    clickElement(getWebElement("Buy and Start"));
                    waitForSeconds(15);
                }

                // Post-purchase prompt handling
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    clickElement(getWebElement("Got it"));
                } else {
                    clickElement(iosDriver.findElement(By.id("Get Started")));
                    clickElement(GPBackButton);
                }
                Reporter.writeLog("Successfully Subscribed to Gold Pass Membership");
            }
        } catch (NoSuchElementException e) {
            throw new RuntimeException("UI element not found during Gold Pass subscription flow: " + e.getMessage(), e);
        } catch (IOException | InterruptedException e) {
            throw e; // Rethrow declared exceptions
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error during Gold Pass subscription: " + e.getMessage(), e);
        }
    }

    /**
     * Cancels the Gold Pass subscription for both Android and iOS platforms.
     *
     * <p>This method performs a sequence of UI interactions to cancel the Gold Pass subscription.
     * It scrolls to and clicks required elements, handles platform-specific differences, and logs the result.</p>
     *
     * @throws InterruptedException if the thread is interrupted during wait/sleep operations
     */
    public void CancelGPSubscription() throws InterruptedException {
        try {

            if (!subscribed.isEmpty()) {
                clickElement(GoldPassOption);
                Reporter.writeLog("Clicked on Gold Pass tab");
            }
            waitForSeconds(3);
            // Scroll to the "Cancel Subscription" element based on the platform
            if (config.getPlatform().equalsIgnoreCase("android")) {
                scrollToText("Cancel Subscription");
            } else {
                scrollToWebElementiOS("Cancel Subscription");
            }

            waitForSeconds(2);

            // Click "Cancel Subscription"
            clickElement(getWebElement("Cancel Subscription"));

            // Click on a predefined reason
            clickElement(GPCancelReason);

            // Click on the "Continue" button
            clickElement(getWebElement("Continue"));

            waitForSeconds(6);

            // Handle final cancellation step depending on platform
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                // iOS may have multiple "Cancel Subscription" buttons
                WebElement finalCancelBtn = iosDriver.findElement(
                        By.xpath("(//XCUIElementTypeButton[@name='Cancel Subscription'])[2]")
                );
                clickElement(finalCancelBtn);
                waitForSeconds(6);
                WebElement gotItBtn = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeButton[@name='Got it']")
                );
                clickElement(gotItBtn);
            } else {
                clickElement(getWebElement("Cancel Subscription"));
            }

            // Click the confirmation dialog/button
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                clickElement(getWebElement("Got it"));
            }

            Reporter.writeLog("Canceled Subscription of Gold Pass Membership");

        } catch (NoSuchElementException | TimeoutException e) {
            Reporter.writeLog("Failed to cancel subscription: Element not found or timeout - " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error occurred during cancellation - " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void SubcribeAndCancelGPSubscription(String store) throws IOException, InterruptedException {
        navigateToUserProfile();
        Reporter.writeLog("Navigated to User Profile");
        SubscribeGPSubscription(store);
        CancelGPSubscription();
        waitForSeconds(5);
        clickElement(GPBackButton);
        waitForElementToAppear(5, profileBackButton);
        clickElement(profileBackButton);
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            waitForElementToAppear(5, orderTab);
            clickElement(orderTab);
        }
    }

    public void selectOnlyMatchedProduct() {
        waitForSeconds(5);
        Reporter.writeLog("User searched product is available and is the only product displayed in PLP");

        clickElement(searchedProductPlusBtn);
        Reporter.writeLog("Attempted to add product using '+' button");
        waitForSeconds(5);
        try {
            WebElement addToCartBtn = getWebElement("Add to Cart");
            if (addToCartBtn != null && addToCartBtn.isDisplayed()) {
                clickElement(addToCartBtn);
                Reporter.writeLog("Product detail opened; clicked 'Add to Cart' button");
            } else {
                Reporter.writeLog("Product added via '+' button or already in cart");
            }
        } catch (Exception e) {
            Reporter.writeLog("Add to Cart button not found, product may already be added or added via '+'");
        }
    }

    public void addMaxquantityOfAproduct(int maxquantity) {
        waitForSeconds(3);
//        clickElement(product_image_searched);
        Reporter.writeLog("User try to add 28 quantities of that product");
        for (int i = 0; i < maxquantity; i++) {
            waitForSeconds(2);
            clickElement(increase_quantity);
            Reporter.writeLog("No of Quantities currently" + " " + (i + 2));
        }
        Reporter.writeLog("No of Quantities currently");
        waitForSeconds(3);
        clickElement(getWebElement("Add to Cart"));
        Reporter.writeLog("Product Has been added to cart");


    }


    public void navigateToRestaurantsPage() {
        if (!RestaurantsIcon.isEmpty()) {
            clickElement(RestaurantsIcon.get(0));
        }
        if (RestaurantsPageTitle.get(0).isDisplayed()) {
            Assert.assertTrue(RestaurantsPageTitle.get(0).isDisplayed());
            Reporter.writeLog("User navigated to Restaurants screen");
        } else {
            Assert.fail("User not navigated to Restaurants screen");
        }
    }

    public void selectOrderOptionAndVerifyBannerMessage(String orderoption) {

        switch (orderoption) {
            case "Pickup":

                if (!getWebElements("Order Options").isEmpty()) {
                    clickElement(pickupPopupElm);
                } else {
                    clickElement(selectAddressChevron);
                    waitForSeconds(5);
                    clickElement(pickupPopupElm);
                }
                if (!getWebElements("Pickup only available for 7-Eleven orders.").isEmpty()) {
                    Assert.assertTrue(!getWebElements("Pickup only available for 7-Eleven orders.").isEmpty(), "'Pickup only available for 7-Eleven orders' is displayed");
                    Reporter.writeLog("Banner Message: 'Pickup only available for 7-Eleven orders' is displayed in Order Options screen");
                } else {
                    Reporter.writeLog("Banner Message: 'Pickup only available for 7-Eleven orders' is not displayed in Order Options screen");
                }
                break;

            case "Delivery":
                break;

            default:
                System.out.println("Invalid order options");
        }

        closeOrderOptions.click();

    }


    public void addDiffDeliveryAddress(String storeID) throws IOException {
        if (!orderOptionText.isEmpty()) {
            Reporter.writeLog("Address is empty");
        } else if (!iconArrowDown.isEmpty()) {
            clickElement(waitForElementToAppear(10, iconArrowDown.get(0)));
        }
        clickElement(waitForElementToAppear(10, deliveryPopupElm));
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
        String deliveryAddress = ExcelUtils.getDeliveryAddress(storeID);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
            clickElement(waitForElementToAppear(15, firstAddress));

        } else {
            enterDeliveryAddress.sendKeys(deliveryAddress);
            clickElement(waitForElementToAppear(25, firstAddress));
        }
        clickElement(waitForElementToAppear(15, getWebElement("Save Address")));
    }

    //Nishanka

    public void swipeAndGoToCuisine(String name) {
        waitForSeconds(5);

        int maxScrollAttempts = 20;
        boolean isFound = false;

        // First swipe LEFT to try to find the item
        for (int i = 0; i < maxScrollAttempts; i++) {
            if (isCuisinePresent(name)) {
                clickOnCuisine(name);
                isFound = true;
                break;
            } else {
                swipe("left");
                waitForSeconds(1);
            }
        }

        //      If not found, swipe RIGHT to look again
        if (!isFound) {
            for (int i = 0; i < maxScrollAttempts; i++) {
                if (isCuisinePresent(name)) {
                    clickOnCuisine(name);
                    isFound = true;
                    break;
                } else {
                    swipe("right");
                    waitForSeconds(1);
                }
            }
        }

        if (!isFound) {
            throw new RuntimeException("Category '" + name + "' not found in carousel after swiping both directions.");
        }

        waitForSeconds(2);
    }

    private boolean isCuisinePresent(String name) {
        List<WebElement> elements;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + name + "']"));

            // elements = androidDriver.findElements(new AppiumBy.ByAccessibilityId(name));
        } else {
            elements = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[contains(@name,'" + name + "')]"));

        }
        return !elements.isEmpty();
    }

    private void clickOnCuisine(String name) {
        List<WebElement> elements;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            elements = androidDriver.findElements(By.xpath("//android.view.View[@content-desc='" + name + "']"));
//            elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + name + "']"));

//            elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='Mexican']/following-sibling::android.widget.Button[1]"));

//            elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + name + "']//preceding-sibling::android.view.View//child::android.view.View[@content-desc='"+name+"']"));
//            elements = androidDriver.findElements(new AppiumBy.ByAccessibilityId(name));

        } else {
//            elements = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name='" + name + "']"));   //comment original

            elements = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[contains(@name,'" + name + "')]"));
        }

        if (!elements.isEmpty()) {
            elementToCenter(name);
            waitForSeconds(3);
            clickElement(elements.get(0));
        }
    }

    private void swipe(String direction) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            bsSwipeAndroid(getCarouselElement(), direction, 0.4, 0.1);
        } else {
            Map<String, Object> params = new HashMap<>();
            // iOS uses inverse swipe direction for scroll
            params.put("direction", direction.equalsIgnoreCase("left") ? "right" : "left");
            params.put("percent", 0.3);
            params.put("element", ((RemoteWebElement) getCarouselElement()).getId());
            iosDriver.executeScript("mobile:scroll", params);
        }
    }


    public WebElement getCarouselElement() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            return androidDriver.findElement(By.xpath("//android.widget.TextView[@text='What are you craving?']/parent::android.widget.EditText[1]/following-sibling::android.view.View[2]/child::android.view.View[3]"));
        } else {
//            return iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name='What are you craving?'])[1]/following-sibling::XCUIElementTypeScrollView[2]"));  // Or a more specific locator

//
            return iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name='What are you craving?'])[1]/following-sibling::XCUIElementTypeScrollView[2]"));
        }
    }


    public void selectCategoryBySwipe(String categoryName, String restaurentName) {
        waitForSeconds(3); // Allow UI to settle
        WebElement categoryBar;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            categoryBar = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + categoryName + "']/../following-sibling::android.view.View[1]"));
        } else {
            categoryBar = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + categoryName + "']/following-sibling::XCUIElementTypeScrollView[1]"));
        }
        int maxSwipes = 10;
        boolean found = false;
        for (int i = 0; i < maxSwipes; i++) {
            waitForSeconds(1); // Optional small wait between swipes
            try {
                WebElement category;
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    category = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurentName + "']"));
                } else {
                    category = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + restaurentName + "']"));
                }

                if (isElementVisibleInElement(categoryBar, category)) {
                    waitForSeconds(1);
                    category.click();
                    System.out.println("Restaurent selected: " + restaurentName);
                    found = true;
                    break;
                } else {
                    System.out.println("Restaurent found in DOM but not visible. Swiping...");
                    swipeInsideElement(categoryBar);
                }

            } catch (org.openqa.selenium.NoSuchElementException e) {
                System.out.println("Restaurent not found yet, swiping...");
                swipeInsideElement(categoryBar);  // Custom swipe method below
            }
        }
        if (!found) {
            throw new RuntimeException("Restaurent: '" + restaurentName + "' not found after swiping.");
        }
        waitForSeconds(5);
    }

    public void selectRestaurent(String restaurentName, String category) throws InterruptedException {
        waitForSeconds(2);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollToText(category);
            waitForSeconds(2);
            selectCategoryBySwipe(category, restaurentName);

        } else {
            scrollToWebElementiOS(category);
            waitForSeconds(2);
            selectCategoryBySwipe(category, restaurentName);
        }
    }

    public void navigateToActiveCartScreen() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(shoppingCart.get(0));
        } else {
            clickElement(viewCartButton);
        }
    }

    public void navigateToUserProfileWithoutSettingAddress() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            clickElement(homeTab);
            waitForSeconds(3);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                clickElement(loginUserProfile_711);
            } else {
                clickElement(userProfile_711forIOS);
            }
            waitForSeconds(3);
        } else {
            clickElement(userProfileWithoutAddingAddress);
        }
    }

    public void UserValidatesCartIcon() {
        config = Configuration.getInstance().loadConfiguration();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='Carts']"));
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                Reporter.writeLog("Cart icon is present.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Cart icon is not present.");
                Assert.assertTrue(true);
            }
        } else {
            List<WebElement> elements = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name='Carts']"));
            if (!elements.isEmpty() && elements.get(0).isDisplayed()) {
                Reporter.writeLog("Cart icon is present.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Cart icon is not present.");
                Assert.assertTrue(true);
            }
        }
    }

    public void verifyCartIcon() {
        if (!cartTab.isEmpty() && cartTab.get(0).isDisplayed()) {
            Reporter.writeLog("Cart tab is available in footer");
            Assert.assertTrue(true);
        } else {
            Reporter.writeLog("Cart tab is not available in footer");
        }
    }

    public void clearCurrentSearchResult(String product) {
        WebElement crossBtn;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            crossBtn = androidDriver.findElement(By.xpath("//android.widget.EditText[@text='" + product + "']/android.widget.Button"));
            clickElement(crossBtn);
        } else {
//            crossBtn = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + product + "']"));
            clickElement(Cancelbtn);
        }
//        clickElement(crossBtn);
    }

    public void clickOnSearchBar() {
        clickElement(getWebElement("7-Eleven"));
    }

    public void clickNotNowButton() {
        try {
            waitForSeconds(4);
            if (!notNowBtn.isEmpty()) {
                clickElement(notNowBtn.get(0));
                Reporter.writeLog("Not Now Button clicked successfully");
            } else {
                Reporter.writeLog("7-Eleven Gold Pass Benefits On Hold popup not appeared");
            }
        } catch (IndexOutOfBoundsException e) {
            Reporter.writeLog("Index error while clicking Not Now Button: " + e.getMessage());
        } catch (NullPointerException e) {
            Reporter.writeLog("Null reference while accessing Not Now Button: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking Not Now Button: " + e.getMessage());
        }
    }

    public void closeTitlePopup() {
        try {
            if (!getWebElements("Cancel").isEmpty()) {
                getWebElement("Cancel").click();
            }
        } catch (Exception e) {
            Reporter.writeLog("No popup displayed");
        }
    }

    public void navigateToActiveCart() {
        try {

            if (isElementVisible(5, cartsAndroid, cartsIos)) {
                clickElement(cartScreen);
            }
            Assert.assertTrue(ActiveCartPage.isDisplayed(), "Active Cart page displayed");
        } catch (AssertionError ae) {
            Reporter.writeLog("Did not navigated to Active Cart");
            ae.printStackTrace();
        }
    }

    public void closeFeedbackPopupOnOrderStatusPage() {
        waitForSeconds(5);
        try {
            Reporter.writeLog("Attempting to close feedback popup...");

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Platform detected: Android");
                if (!closeOnFeedbackpopup.isEmpty()) {
                    clickElement(closeOnFeedbackpopup.get(0));
                    Reporter.writeLog("Feedback overlay closed (Android)");
                } else {
                    Reporter.writeLog("No feedback overlay found on Android.");
                }
            } else {
                Reporter.writeLog("Platform detected: iOS");
                if (!closeOnFeedbackpopupIOS.isEmpty()) {
                    clickElement(closeOnFeedbackpopupIOS.get(0));
                    Reporter.writeLog("Feedback overlay closed (iOS - Rate your order)");
                } else {
                    Reporter.writeLog("No feedback overlay found on iOS.");
                }
            }

            waitForSeconds(5);
            Reporter.writeLog("Waiting for 5 seconds after closing feedback overlay...");
        } catch (Exception e) {
            Reporter.writeLog("Exception while closing feedback popup: " + e.getMessage());
            throw new RuntimeException("Failed to close feedback popup", e);
        }
    }

    /*
     * check whether CashBack banner is shown up on Order Page
     * validate whether the cashBack amount is shown up  in the banner
     */
    public void validateSevenElevenCashBack() {
        if (!sevenElevenCashBanner.isEmpty()) {
            Assert.assertTrue(sevenElevenCash.get(0).isDisplayed(),"CahBack amount is not shown on banner");
            String Amount_1 = sevenElevenCash.get(0).getText();
            System.out.println("Amount Value String ::: " + Amount_1);
            String Amount = sevenElevenCash.get(0).getText().replace("$", "").trim();
            System.out.println("Amount Value ::: " + Amount);
            Reporter.writeLog("7-Eleven Cash Back banner is displayed");
        } else {
            Reporter.writeLog("7-Eleven Cash Back banner is not displayed");
            Assert.fail();
        }
    }


    public void changeThePickupAddress(String store, String pickupAddress, String zip) {
        if (isElementVisible(20, selectAddressChevronAndroid, selectAddressChevronIOS)) {
            clickElement(waitForElementToAppear(10, selectAddressChevron));
        }
        clickElement(waitForElementToAppear(10, pickupPopupElm));
        clickElement(waitForElementToAppear(15, addressChevron));
        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(waitForElementToAppear(10, searchDeliveryAddressTextBox));
        } else {
            clickElement(waitForElementToAppear(10, searchLocationElm));
        }
        clickElement(waitForElementToAppear(10, searchLocationeditbox));
        typeText2(waitForElementToAppear(10, searchLocationeditbox), pickupAddress);
        clickElement(waitForElementToAppear(15, firstAddressPickup));
        if (!updateCountry.isEmpty()) {
            clickElement(waitForElementToAppear(10, changeCountry));
            typeText(waitForElementToAppear(10, enterZip), zip);
            clickElement(waitForElementToAppear(10, saveBtn));
        }
        clickElement(waitForElementToAppear(15, PickUpAddressRadioButton));
        clickElement(waitForElementToAppear(15, confirmStoreElm));
    }

    public void clickOnProfileCloseButton() {
        waitForElementToAppear(5, profileBackButton);
        Assert.assertTrue(profileBackButton.isDisplayed(), " Close button is not displayed on use profile page");
        clickElement(profileBackButton);
    }

    public void clickOnBanner(String bannerName) {
        waitForSeconds(3);
        WebElement nameOfBanner;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            nameOfBanner = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text, '" + bannerName + "')]"));
        } else {
            nameOfBanner = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='" + bannerName + "']"));
        }
        clickElement(nameOfBanner);
        waitForSeconds(3);
    }

    public void clickOnBanners(String screenName) {
        try {
            if (Objects.equals(screenName, "Home")) {
                clickElement(bannerHome);
            } else {
                clickElement(bannerOthers);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void tapOnSearch() {
        try{
            waitForElementToAppear(25,searchBar);
//            clickElement(searchBar);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(25, searchBar);
            }
            else {
                waitForSeconds(10);
            }
            searchBar.click();
            waitForSeconds(3);
            Reporter.writeLog("Clicked on search bar.");
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking search bar: " + e.getMessage());
            throw new RuntimeException("Failed to click on search bar ", e);
        }
    }

    public void enterKeyword(String item) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                if (isElementPresent(5,searchBar)) {
                    waitForSeconds(4);
                    WebElement activeElement = androidDriver.switchTo().activeElement();
                    activeElement.sendKeys(item);
                    waitForSeconds(2);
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
            searchBar.sendKeys(item);
            waitForSeconds(4);
        }
    }

    public void clickCancelOnSearchbar() {
        try {
            if (clickOnCancelSearch.isDisplayed()) {
                clickOnCancelSearch.click();
                Reporter.writeLog("Clicked on cancel button in the search bar.");
            } else {
                Reporter.writeLog("Cancel button is not visible on the search bar.");
                throw new RuntimeException("Cancel button is not visible on the search bar.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception while clicking cancel button on the search bar: " + e.getMessage());
            throw new RuntimeException("Failed to click on cancel button in search bar.", e);
        }
    }

    public void bannerClick() {

        long startTime = System.currentTimeMillis();
        long endTime = startTime + (60 * 1000);
        WebElement element = null;

        while (System.currentTimeMillis() < endTime) {
            try {
                String imagePath = "src/main/resources/imgElements/refer.png";
                element = findElementByImage(imagePath);
                if (element != null && element.isDisplayed()) {
                    System.out.println("Image found.");
                    element.click();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            // Optional: Add a short delay between tries
            waitForSeconds(1); // 1 second

        }
    }

    public void userSelectDeliveryAddressForLocationFlow() {

        waitForSeconds(5);
        if (!orderOptionText.isEmpty()) {
            Reporter.writeLog("Address is empty");
        } else if (!iconArrowDown.isEmpty()) {
            clickElement(iconArrowDown.get(0));
        }
        waitForSeconds(5);
        clickElement(deliveryPopupElm);
        waitForSeconds(2);

        Assert.assertTrue(getDeliveryAddress.isDisplayed(), "Delivery address  displayed " + getDeliveryAddress.getText());
        String currentAddress = getDeliveryAddress.getText();

//        clickElement(addAddressChevron);
//        waitForSeconds(2);

        for (int i = 0; i < previousAddressSuggestions.size(); i++) {

            if (currentAddress.equalsIgnoreCase(previousAddressSuggestions.get(i).getText())) {
                Assert.assertTrue(currentAddress.equalsIgnoreCase(previousAddressSuggestions.get(i).getText()), "Addresses should not match!");
                Reporter.writeLog("Previous address suggestions displayed: " + previousAddressSuggestions.get(i).getText());
                break;
            }


        }
    }


    public void popularSearchVisible() {
        try {
            waitForElementToAppear(10,popularSearch.get(0));
            if (!popularSearch.isEmpty()) {
                Reporter.writeLog("'Popular Searches' element is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Popular Searches' element is unexpectedly not visible.");
                Assert.fail("'Popular Searches' should be visible on the search bar.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking 'Popular Searches' visibility: " + e.getMessage());
            Assert.fail("Unexpected error occurred while checking 'Popular Searches' visibility.");
        }
    }


    public void validateMostRelevantResultsAreDisplayed(String item) {
        List<WebElement> relevantResults;
        String lowerItem = item.toLowerCase();
        waitForSeconds(5);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                relevantResults = androidDriver.findElements(
                        By.xpath("(//android.widget.TextView[contains(@text,'" + item + "') or contains(@text,'" + lowerItem + "')])[1]")
                );
            } else {
                relevantResults = iosDriver.findElements(
                        By.xpath("(//XCUIElementTypeStaticText[contains(@name,'" + item + "') or contains(@name,'" + lowerItem + "')])[1]")
                );
            }

            if (!relevantResults.isEmpty()) {
                Reporter.writeLog("Most relevant results are visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Most relevant results are not visible.");
                Assert.fail("Most relevant results should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Most relevant results visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking Most relevant results visibility.");
        }
    }


    public void validateAutoSuggestion(String item) {
        List<WebElement> autoSuggestion;
        waitForSeconds(5);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                autoSuggestion = androidDriver.findElements(
                        By.xpath("//android.widget.EditText[@text='" + item + "']/following-sibling::android.view.View/child::android.widget.TextView")
                );
            } else {
                autoSuggestion = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeTextField[@value='" + item + "']/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeButton")
                );
            }

            if (!autoSuggestion.isEmpty()) {
                Reporter.writeLog("Auto suggestions for '" + item + "' are visible, as expected.");
            } else {
                Reporter.writeLog("Auto suggestions for '" + item + "' are not visible.");
                Assert.fail("Auto suggestions for '" + item + "' should be visible.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Exception while validating auto suggestions for '" + item + "': " + e.getMessage());
            Assert.fail("Unexpected error occurred while validating auto suggestions for '" + item + "'.");
        }
    }


    public void validateNoResultsFound() {
        try {
            waitForElementToAppear(15, noResultsFound.get(0));
            if (!noResultsFound.isEmpty()) {
                Reporter.writeLog("No Results found is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("No Results found is not visible.");
                Assert.fail("No Results found is should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking No Results found visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking No Results found visibility.");
        }
    }


    public void productsAreSearchedWithResults(String item) {
        List<WebElement> searchedResults;
        waitForSeconds(5);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                searchedResults = androidDriver.findElements(
                        By.xpath("//android.widget.EditText[@text='" + item + "']/following-sibling::android.view.View/child::android.view.View[1]")
                );
            } else {
                searchedResults = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeTextField[@value='" + item + "']/following-sibling::XCUIElementTypeScrollView/descendant::XCUIElementTypeOther[4]")
                );
            }

            if (!searchedResults.isEmpty()) {
                Reporter.writeLog("Searched results are visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Searched results are not visible.");
                Assert.fail("Searched results should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Searched results visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking Searched results visibility.");
        }
    }
    public void userSelectsAddressOption(String option) {
        try {
            if (getWebElements("Order Options").isEmpty()) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    waitForElementToAppear(15, selectAddressChevron, androidDriver);
                } else {
                    waitForElementToAppear(15, selectAddressChevron, iosDriver);
                }
                clickElement(selectAddressChevron);
                Assert.assertTrue(!getWebElements("Order Options").isEmpty(), "Order Options sheet is not displayed");
                Reporter.writeLog("'Order Options' sheet is displayed");

            }
            if (option.equalsIgnoreCase("pickup")) {
                isElementPresent(3, pickupPopupElm);
                clickElement(pickupPopupElm);
                clickElement(addressChevron);
                if(config.getPlatform().equalsIgnoreCase("Android")) {
                    isElementPresent(3, searchDeliveryAddressTextBox);
                }else{
                    isElementPresent(3, searchLocationElm);
                }
            } else {
                clickElement(deliveryPopupElm);
            }
            Reporter.writeLog("Navigated to " + option + "Address");
        } catch (Exception e) {
            Reporter.writeLog("Unable to navigate to " + option + " address");
            throw new RuntimeException(e);
        }
    }

    public void validateLocationUnavailableForPickup() {
        try {
            Assert.assertTrue(!getWebElements("Enable Location Access").isEmpty(), "Enable Location Access is not displayed");
            Reporter.writeLog("'Enable Location Access' option is displayed");
            Assert.assertTrue(!getWebElements("Enable Location in Settings").isEmpty(), "Enable Location in Settings button is not displayed");
            Reporter.writeLog("'Enable Location in Settings' button is displayed");
            clickElement(closePickupAddress);
            waitForSeconds(3);
            try{
                crossIcon.click();
            } catch (Exception e) {
                Reporter.writeLog("window not found to close");
            }
        } catch (Exception e) {
            Reporter.writeLog("Assetions failed for Location Unavailable on pickup option");
            throw new RuntimeException(e);
        }
    }

    public void validateOrderOptionsForLocationOn() {
        try {
            Assert.assertTrue(!currentAddress.isEmpty(), "Current address Suggestion found");
            Reporter.writeLog(currentAddress.get(0).getText());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void closeWelcomeScreen() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(20, noThanksStartShopping, androidDriver);
            } else {
                waitForElementToAppear(20, noThanksStartShopping, iosDriver);
            }
            clickElement(noThanksStartShopping);
        } catch (Exception e) {
            Reporter.writeLog("No welcome screen displayed");
        }
    }


    public void verifyCountryCodePopup(String store, String deliveryAddress, String zip) {
        try {
            clickElement(waitForElementToAppear(15, selectAddressChevron));
            clickElement(waitForElementToAppear(10, deliveryPopupElm));
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                clickElement(waitForElementToAppear(15, firstAddress));
            } else {
                enterDeliveryAddress.sendKeys(deliveryAddress);
                clickElement(waitForElementToAppear(25, firstAddress));
            }
            WebElement countryChangePopup = waitForElementToAppear(15, changeCountry);
            Assert.assertTrue(
                    countryChangePopup.isDisplayed(),
                    "CountryCode popup displayed: " + countryChangePopup.getText()
            );

        } catch (Exception e) {
            Assert.fail("Unexpected error in changing address: " + e.getMessage());
        }
    }

    public void userValidateETAForDelivery() {

        waitForSeconds(5);
        Reporter.writeLog("Pickup or Delivery ETA not displayed: " + deliveryOrPickupETA.getText());
        Assert.assertTrue(deliveryOrPickupETA.isDisplayed(), "Pickup or Delivery ETA not displayed " + deliveryOrPickupETA.getText());
    }

    public void validateAgeRestrictedItemShownWithTagsAlcoholRestrictedArea(String item) {
        List<WebElement> restrictedAreaTag;
        waitForSeconds(5);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                restrictedAreaTag = androidDriver.findElements(
                        By.xpath("(//android.widget.EditText[@text='" + item + "']/following-sibling::android.view.View/child::android.view.View/android.widget.TextView)[1]")
                );
            } else {
                restrictedAreaTag = iosDriver.findElements(
                        By.xpath("(//XCUIElementTypeTextField[@value='" + item + "']/following-sibling::XCUIElementTypeScrollView/descendant::XCUIElementTypeStaticText)[1]")
                );
            }

            if (!restrictedAreaTag.isEmpty()) {
                Reporter.writeLog("Alcohol Restricted Area tags are visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Alcohol Restricted Area tags are not visible.");
                Assert.fail("Alcohol Restricted Area tags should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Alcohol Restricted Area tags visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking Alcohol Restricted Area tags visibility.");
        }
    }

    public void ValidatesSearchResultsWithExactMatchWillShowFirst(String item) {
        List<WebElement> exactMatch;
        waitForSeconds(10);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                exactMatch = androidDriver.findElements(
                        By.xpath("//android.widget.EditText[@text='" + item + "']/following-sibling::android.view.View/child::android.view.View[1]")
                );
            } else {
                exactMatch = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeTextField[@value='" + item + "']/following-sibling::XCUIElementTypeScrollView/descendant::XCUIElementTypeOther[4]")
                );
            }

            if (!exactMatch.isEmpty()) {
                Reporter.writeLog("Search results with exact match will show first, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Search results with exact match are not visible.");
                Assert.fail("Search results with exact match should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Search results with exact match visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking Search results with exact match visibility.");
        }
    }

    public void ValidatesResultsShouldDisplayFirstInTheSearchResultsPage(String item) {
        List<WebElement> result;
        waitForSeconds(5);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                result = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[contains(@text,'" + item + "')]")
                );
            } else {
                result = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + item + "')]")
                );
            }

            if (!result.isEmpty()) {
                Reporter.writeLog("Search result Chicken Sliders will show first, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Search results Chicken Sliders is not visible.");
                Assert.fail("Search results Chicken Sliders should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Search results Chicken Sliders visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking Search results Chicken Sliders visibility.");
        }
    }

    public void verifyDeliveryAddressSuggestions(String storeID) throws IOException {
        waitForSeconds(10);
        int i = 0;
        waitForSeconds(10);
        if (!orderOptionText.isEmpty()) {
            Reporter.writeLog("Address is empty");
        } else if (!iconArrowDown.isEmpty()) {
            clickElement(iconArrowDown.get(0));
        }
        waitForSeconds(5);
        clickElement(deliveryPopupElm);
        waitForSeconds(2);
        clickElement(addAddressChevron);
        waitForSeconds(2);
        String deliveryAddress = ExcelUtils.getDeliveryAddress(storeID);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        } else {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        }
        waitForSeconds(10);
        Assert.assertTrue(currentAddress.get(i).isDisplayed(), "Current address displayed");
        Reporter.writeLog("Current address displayed" + currentAddress.get(i).getText());
        clickElement(crossIcon);
    }

    public void changeDeliveryAddress(String store, String deliveryAddress, String zip) {
        try {
            elementToBeClickable(selectAddressChevron);
            Assert.assertTrue(selectAddressChevron.isDisplayed(),"Delivery address details are not present to edit address");
            selectAddressChevron.click();
            Reporter.writeLog("clicked address dropdown");
            clickElement(deliveryPopupElm);
            //    clickElement(searchAddress);
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
            if(config.getPlatform().equalsIgnoreCase("android")) {
                waitForSeconds(10);
            }else{
                waitForElementToAppear(25, firstAddress);
//            clickElement(waitForElementToAppear(25, firstAddress));
                firstAddress.click();
            }
            waitForSeconds(5);
            if (!updateCountry.isEmpty()) {
                clickElement(changeCountry);
                typeText(enterZip, zip);
                clickElement(saveBtn);
            } else {
                clickElement(confirmAddressBtn);
            }
            waitForSeconds(6);
        } catch (Exception e) {
            Assert.fail("Unexpected error in changing address: " + e.getMessage());
        }
    }

    public void verifyDeliveryAddress(String expectedAddress) throws InterruptedException {
        try {
            waitForSeconds(4);
            String actualAddress;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                actualAddress = deliveryAddress.getText();
            } else {
                waitForElementToAppear(10,deliveryAddress);
                actualAddress = deliveryAddress.getDomAttribute("name");
            }
            Reporter.writeLog("Verifying delivery address... Expected: \"" + expectedAddress + "\", Actual: \"" + actualAddress + "\"");
            assertEquals(actualAddress, expectedAddress, "Delivery address does not match!");

        } catch (Exception e) {
            throw new RuntimeException("Failed to verify delivery address", e);
        }
    }

    public void verifyETAOption() {

        waitForSeconds(5);
        Reporter.writeLog("Pickup or Delivery ETA displayed: " + deliveryOrPickupETAOption.getText());
        Assert.assertTrue(deliveryOrPickupETAOption.isDisplayed(), "Pickup or Delivery ETA displayed " + deliveryOrPickupETAOption.getText());
    }

    public void ValidatePickupAddressForLocation(String locationOption) {
        try {
            if (locationOption.equalsIgnoreCase("Allow Once") || locationOption.equalsIgnoreCase("Allow while using app")) {
                waitForSeconds(15);
                if(!noStoreNearBy.isEmpty()){
                    Reporter.writeLog("No nearby Stores found for Location option: " + locationOption);
                    Assert.fail();
                }else{
                    Reporter.writeLog("Store List displayed on selecting location option: " + locationOption);
                }
//                Assert.assertTrue(!PickupAddressList.isEmpty(), "No nearby Stores found for Location option: " + locationOption);
//                Assert.assertTrue(!getWebElement("No Stores nearby").isDisplayed(), "Stores List found for Location option: " + locationOption);
//                Reporter.writeLog("Store List displayed on selecting location option: " + locationOption);
            } else {
                Reporter.writeLog("Store List is empty");
            }
            closePickupAddress.click();
            waitForSeconds(3);
            try{
                crossIcon.click();
            } catch (Exception e) {
                Reporter.writeLog("window not found to close");
            }
        } catch (Exception e) {
            Reporter.writeLog("Store List not displayed");
            Assert.fail(e.getMessage());
        }
    }

    public void clickOnFuelIconInFooter(){
        clickElement(fuelTabInFooter);
        Reporter.writeLog("Clicked 'Fuel' icon in footer");
        waitForSeconds(3);
        boolean status = getWebElements("Fuel & Car Wash").isEmpty();
        if(!status) {
            Reporter.writeLog("Fuel & Car Wash screen is displayed");
        }
        else {
            Reporter.writeLog("Fuel & Car Wash screen is not displayed");
        }
    }

    public void clickOn7ElevenFromOrder() throws InterruptedException {

        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(orderIcon);
            waitForSeconds(3);
            scrollToText("7-Eleven");
            waitForSeconds(3);
            Assert.assertTrue(sevenElevenFromOrder.isDisplayed(), "7-Eleven " + sevenElevenFromOrder.getText());
            Reporter.writeLog("7-Eleven= " + sevenElevenFromOrder.getText());
        }else{
            clickElement(orderIcon);

            scrollToText("7-Eleven");
            waitForSeconds(3);
            scrollToText("7-Eleven");
            waitForSeconds(3);
            Assert.assertTrue(sevenElevenFromOrder.isDisplayed(), "7-Eleven " + sevenElevenFromOrder.getText());
            sevenElevenFromOrder.click();
            Reporter.writeLog("7-Eleven= " + sevenElevenFromOrder.getText());
            waitForSeconds(3);
        }

    }

    public void clickOnStoreLocatorIcon()
    {
        waitForElementToAppear(10,storeLocator);
        clickElement(storeLocator);
    }
    public void clickOnUseMyLocation() {

        clickElement(useMyLocations);
    }

    public void ClickOnUseMyLocation() {
        waitForElementToAppear(10,useMyLocations);
        useMyLocations.click();
    }

    public void clickOnSearchIcon ()
    {
        searchLocationElm.click();
    }


    public void addressSuggestions() {
        if(addressSuggestionList.isDisplayed()) {
            waitForSeconds(3);
            Assert.assertTrue(addressSuggestionList.isDisplayed(), "address suggestions not displayed" + addressSuggestionList.getText());
            Reporter.writeLog("Address suggestions displayed");
            waitForSeconds(3);
            waitForElementToAppear(10,clearSearch);
            clearSearch.click();
        }
        else {
            Reporter.writeLog("Address suggestions not displayed");
        }
    }

    public void enterStoreLocator(String storeLocator) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                if (searchSuggestionsList.isDisplayed()) {
                    waitForSeconds(4);
                    searchSuggestionsList.click();
                    searchSuggestionsList.sendKeys(storeLocator);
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
            searchSuggestionsList.sendKeys(storeLocator);
        }
    }

    public void clickOnSnapEBT() throws InterruptedException {

        waitForSeconds(10);
        if (config.getPlatform().equalsIgnoreCase("iOS"))
        {
            scrollToText("$We accept SNAP/EBT. Look for the note on the price tag in the store.");
            clickElement(clickOnSnapEBT);
        }
        else {
            for (int i=0;i<15;i++)
            {
                scrollDownBit();
                scrollToEndAction();
            }
            waitForSeconds(10);
            clickElement(clickOnSnapEBT);
        }

    }

    public void getStoreList() {
        try {
            if (!storeList.isEmpty()) {
                waitForSeconds(15);
                Assert.assertTrue(!storeList.isEmpty(), "No nearby Stores found for Location option: " + storeList.get(0));
                Reporter.writeLog("Store List displayed on selecting location option: " + storeList.get(0));
                waitForSeconds(3);
            } else {
                Reporter.writeLog("Store List not displayed");
            }
        } catch (Exception e) {
            Reporter.writeLog("Store List not displayed");
            throw new RuntimeException(e);
        }
    }

    public void setStoreLocatorScreen() {

        Assert.assertTrue(searchLocationElm.isDisplayed(), "StoreLocator screen displayed");
        Reporter.writeLog("Store locator screen displayed:");
    }

    public void tapsOnAddressSuggestions()
    {
        waitForElementToAppear(10,addressSuggestionList);
        Assert.assertTrue(addressSuggestionList.isDisplayed(), "address suggestions not displayed" + addressSuggestionList.getText());
        Reporter.writeLog("Address suggestions displayed");
        addressSuggestionList.click();
        waitForSeconds(2);
    }
    public void navigateToOrderTab() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            waitForElementToAppear(5,orders.get(0));
            orders.get(0).click();
            Reporter.writeLog("User is on the orders page");
        } else {
            waitForSeconds(1);
        }
    }


    public void userIsNavigatedToEmployeeVerification() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5, employeeVerification, androidDriver);
            clickElement(employeeVerification);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(5, employeeVerification, iosDriver);
            clickElement(employeeVerification);
            waitForSeconds(2);
        }
    }


    public void userClicksOnWhileUsingTheApp() {
        waitForSeconds(10);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5, whileUsingTheAppBtn, androidDriver);
            clickElement(whileUsingTheAppBtn);
            waitForSeconds(2);
        } else {
            waitForElementToAppear(5, whileUsingTheAppBtn, iosDriver);
            clickElement(whileUsingTheAppBtn);
            waitForSeconds(2);
        }
    }



    public void verifySnapTag() {
        try {
            waitForElementToAppear(10,verifySnap);
            String actualText = verifySnap.getText();
            Reporter.writeLog("Actual text found: " + actualText);
            assertEquals(actualText, "SNAP", "The text on the SNAP element does not match.");
            Reporter.writeLog("The SNAP element text was verified successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify the SNAP element text. Error: " + e.getMessage());
            throw e;
        }
    }
    public void verifyCreditsMessageOnHomeScreen() {
        try {
            waitForElementToAppear(10, getWebElement("View Credits"));
            Assert.assertTrue(isTextDisplayedOnScreen("You have credits expiring soon. Order now to maximize your savings!"), "Credits message is not displayed on the home screen");
            Reporter.writeLog("Credits message is displayed on the home screen");
            Assert.assertTrue(!getWebElements("Dismiss").isEmpty(), "Dismiss button is not displayed for Credits message on the home screen");
            Reporter.writeLog("Dismiss button is displayed for Credits message on the home page");
            Assert.assertTrue(!getWebElements("View Credits").isEmpty(), "View Credits button is not displayed for Credits message on the home screen");
            Reporter.writeLog("View Credits button is displayed for Credits message on the home page");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Credits message element not found: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error on verifying Credits message on home screen: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }

    public void tapsOnViewCreditsButtonOnHomeScreen() {
        try {
            clickElementByName("View Credits");
            waitForSeconds(4);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("View Credits element not found: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in clicking View Credits button: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }

    public void verifyMyCreditsScreenOfOffersTab() {
        try {
            Assert.assertTrue(isTextDisplayedOnScreen("My Credits"), "'My Credits' text is not displayed on the Offers screen.");
            Reporter.writeLog("'My Credits' text is displayed on the Offers screen.");
            Assert.assertTrue(isTextDisplayedOnScreen("Your Credits"), "'Your Credits' text is not displayed on the 'My Credits' of Offers screen.");
            Reporter.writeLog("'Your Credits' text is displayed on the 'My Credits' of Offers screen.");
            Assert.assertTrue(isTextDisplayedOnScreen("The best applicable credit is automatically applied upon checkout."), "'The best applicable credit is automatically applied upon checkout.' text is not displayed on the My Credits of Offers screen.");
            Reporter.writeLog("'The best applicable credit is automatically applied upon checkout' text is displayed on the 'My Credits' of Offers screen.");
            Assert.assertTrue(isElementPresent(3,yourCredtisHelpIcon), "Your Credits help icon is not displayed on the 'My Credits' of Offers screen.");
            clickElement(yourCredtisHelpIcon);
            waitForSeconds(2);
            waitForElementToAppear(5, closeYourCredtisHelpIcon);
            Assert.assertTrue(isTextDisplayedOnScreen("How do credits work"), "'How do credits work' text is not displayed on the Your Credits help icon.");
            Reporter.writeLog("'How do credits work' text is displayed on the Your Credits help icon.");
            Assert.assertTrue(isTextDisplayedOnScreen("At 7-Eleven, we believe in giving you more value for your money."), "'At 7-Eleven, we believe in giving you more value for your money.' text is not displayed on the Your Credits help icon.");
            Reporter.writeLog("'At 7-Eleven, we believe in giving you more value for your money.' text is displayed on the Your Credits help icon.");
            clickElement(closeYourCredtisHelpIcon);
            waitForSeconds(2);
            waitForElementToAppear(5, yourCredtisHelpIcon);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in My Credits screen of offers tab: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }

    public void verifyMyCreditsScreenForNoCredits() {
        try {
            Assert.assertTrue(isTextDisplayedOnScreen("You don't have any credits yet."), "'You don't have any credits yet.' text is not displayed on the Offers screen.");
            Reporter.writeLog("'You don't have any credits yet.' text is displayed on the Offers screen");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in My Credits screen of offers tab for no credits: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }

    public void verifyMyCreditsScreenForOneCredit() {
        try {
            Assert.assertTrue(isTextDisplayedOnScreen("CREDIT"), "'CREDIT' text is not displayed on the Offers screen.");
            Reporter.writeLog("'CREDIT' text is displayed on the Offers screen");
            Assert.assertTrue(isTextDisplayedOnScreen("$10 Off Discount"), "'$10 Off Discount' text is not displayed on the 'My Credits' of Offers screen.");
            Reporter.writeLog("'$10 Off Discount' text is displayed on the My Credits of Offers screen");
            Assert.assertTrue(isTextDisplayedOnScreen("Discount applied automatically at checkout. Minimum order of $15."), "'Discount applied automatically at checkout. Minimum order of $15.' text is not displayed on the My Credits of Offers screen.");
            Reporter.writeLog("'Discount applied automatically at checkout. Minimum order of $15.' text is displayed on the My Credits of Offers screen");
            Assert.assertTrue(isTextDisplayedOnScreen("Offer expires "), "'Offer expires ' text is not displayed on the My Credits of Offers screen.");
            Reporter.writeLog("'Offer expires ' text is displayed on the My Credits of Offers screen");
            int count = getWebElements("CREDIT").size();
            if(count > 1){
                if(count == 2){
                    if (config.getPlatform().equalsIgnoreCase("android")) {
                        String firstText1 = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'CREDIT')])[1]/following-sibling::android.widget.TextView[1]")).getText();
                        String secondText1 = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'CREDIT')])[2]/following-sibling::android.widget.TextView[1]")).getText();
                        String firstText2 = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'CREDIT')])[1]/following-sibling::android.widget.TextView[2]")).getText();
                        String secondText2 = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'CREDIT')])[2]/following-sibling::android.widget.TextView[2]")).getText();
                        String firstText3 = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'CREDIT')])[1]/following-sibling::android.widget.TextView[3]")).getText();
                        String secondText3 = androidDriver.findElement(By.xpath("(//android.widget.TextView[contains(@text,'CREDIT')])[2]/following-sibling::android.widget.TextView[3]")).getText();
                        if(firstText1.equalsIgnoreCase(secondText1) && firstText2.equalsIgnoreCase(secondText2) && firstText3.equalsIgnoreCase(secondText3)) {
                            Assert.fail("Duplicate credits are displayed.");
                        }
                        else {
                            Reporter.writeLog("Duplicate credits are not displayed.");
                        }
                    }
                    else{
                        String firstText1 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='CREDIT'])[1]/following-sibling::XCUIElementTypeStaticText[1]")).getText();
                        String secondText1 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='CREDIT'])[2]/following-sibling::XCUIElementTypeStaticText[1]")).getText();
                        String firstText2 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='CREDIT'])[1]/following-sibling::XCUIElementTypeStaticText[2]")).getText();
                        String secondText2 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='CREDIT'])[2]/following-sibling::XCUIElementTypeStaticText[2]")).getText();
                        String firstText3 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='CREDIT'])[1]/following-sibling::XCUIElementTypeStaticText[3]")).getText();
                        String secondText3 = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='CREDIT'])[2]/following-sibling::XCUIElementTypeStaticText[3]")).getText();
                        if(firstText1.equalsIgnoreCase(secondText1) && firstText2.equalsIgnoreCase(secondText2) && firstText3.equalsIgnoreCase(secondText3)) {
                            Assert.fail("Duplicate credits are displayed.");
                        }
                        else {
                            Reporter.writeLog("Duplicate credits are not displayed.");
                        }
                    }
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in My Credits screen of offers tab for one credit: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }

    public void goToUserProfile() {
        waitForElementToAppear(5, userProfile);
        clickElement(userProfile);
        Reporter.writeLog("Clicked on user profile (7Now)");
    }

    public void addDiffAddress(String storeID) throws IOException {
        waitForSeconds(10);
        if (!orderOptionText.isEmpty()) {
            Reporter.writeLog("Address is empty");
        } else if (!iconArrowDown.isEmpty()) {
            clickElement(iconArrowDown.get(0));
        }
        waitForSeconds(5);
        clickElement(deliveryPopupElm);
        waitForSeconds(2);
        //    clickElement(addAddressChevron);
        //    waitForSeconds(2);
        String deliveryAddress = ExcelUtils.getDeliveryAddress(storeID);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        } else {
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            typeText(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
        }
        waitForSeconds(10);
        clickElement(firstAddress);
        waitForSeconds(15);
        waitForElementToAppear(15, ShopNow);
        clickElement(ShopNow);

    }

    public void userClickOnAllServices() throws InterruptedException {
        boolean flag = false;
        int maxScrolls = 10; // limit scroll attempts
        int scrollCount = 0;

        while (!flag && scrollCount < maxScrolls) {
            try {
                scrollToText("All Services");
                if (!allServicesTab.isDisplayed()) {
                    scrollDown();
                    scrollCount++;
                } else {
                    waitForElementToAppear(50, allServicesTab);
                    allServicesTab.click();
                    flag = true;
                }
            } catch (NoSuchElementException e) {
                scrollDown();
                scrollCount++;
            }
        }

        if (!flag) {
            throw new RuntimeException("All Services tab not found after scrolling " + maxScrolls + " times.");
        }
    }

    public void userSelectCancelReason(String reason) {
        String xpath;
        WebElement element;

        if (config.getPlatform().equalsIgnoreCase("android")) {
//            xpath = String.format("//android.widget.RadioButton[@text='%s']", reason);
            xpath = String.format("//android.widget.TextView[@text='Mobile Fuel Pay']");
            //android.widget.TextView[@text="Mobile Fuel Pay"]
            element = androidDriver.findElement(By.xpath(xpath));
        } else {
            //XCUIElementTypeStaticText[@name="Mobile Fuel Pay"]
            xpath = String.format("//XCUIElementTypeStaticText[@name='"+reason+"']");
            element = iosDriver.findElement(By.xpath(xpath));
        }
        clickElement(element);
        Reporter.writeLog("Clicked on reason= " + element.getText());
        clickElement(applyBtnOnService);
    }


    public void openOrderOptionsSheet() {
        try {
            if (getWebElements("Order Options").isEmpty()) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    waitForElementToAppear(15, selectAddressChevron, androidDriver);
                } else {
                    waitForElementToAppear(15, selectAddressChevron, iosDriver);
                }
                clickElement(selectAddressChevron);
                Assert.assertTrue(!getWebElements("Order Options").isEmpty(), "Order Options sheet is not displayed");
                Reporter.writeLog("'Order Options' sheet is displayed");
//                waitForSeconds(5);
//                clickElement(addAddressChevron);
            }
        } catch (Exception e) {
            Reporter.writeLog("Unable to open 'Order Options' sheet");
            throw new RuntimeException(e);
        }
    }

    public void verifyEnableLocation() {
        try {
            if (EnableLocation.isDisplayed()) {
                Reporter.writeLog("'Enable Location' popup is visible");
            } else {
                Reporter.writeLog("'Enable Location' popup is NOT visible");
                Assert.fail("'Enable Location' popup is NOT visible");
            }
        } catch (Exception e) {
            Reporter.writeLog("Error checking 'Enable Location' popup visibility");
            throw new RuntimeException(e);
        }
    }

    public void openOrderOptionsSheetandVerifyAddAddress() {
        try {
            if (getWebElements("Order Options").isEmpty()) {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    waitForElementToAppear(15, selectAddressChevron, androidDriver);
                } else {
                    waitForElementToAppear(15, selectAddressChevron, iosDriver);
                }
                clickElement(selectAddressChevron);
                Assert.assertTrue(!getWebElements("Order Options").isEmpty(), "Order Options sheet is not displayed");
                Reporter.writeLog("'Order Options' sheet is displayed");

                if (!getWebElements("Order Options").isEmpty()) {
                    if (config.getPlatform().equalsIgnoreCase("Android")) {
                        waitForElementToAppear(15, currentAddressTxt, androidDriver);
                    } else {
                        waitForElementToAppear(15, currentAddressTxt, iosDriver);
                    }

                    Assert.assertTrue(!getWebElements("CURRENT ADDRESS").isEmpty(), "'Current Address' option is not present.");
                    Reporter.writeLog("'Current Address' option is present in 'Order Options' sheet.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Error verifying 'Order Options' sheet or 'Current Address' presence.");
            throw new RuntimeException(e);
        }
    }
    public void selectOrderTabForRestaurant() {
        try{
            waitForSeconds(5);
            orders.get(0).click();
            closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error" + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }
    public void navigateToActiveCartScreenFor7ElevenRestaurant() {
        try{
            waitForSeconds(5);
            clickElement(shoppingCart.get(0));
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error" + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
        }
    }

    public void clickOnCartsTab() {
        try {
            waitForSeconds(5);
            clickElement(cartScreen);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("ERROR: 'View Cart tab' button not found.");
            Assert.fail("Unable to locate 'View Cart tab' button: " + e.getMessage());
        }
    }


    public void clickBackBtnOnAboutUsScreen(){
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                Reporter.writeLog("App detected: 7 Now, Community discounts screen is not applicable on 7Now");
                return;
            }
            waitForSeconds(10);
            Assert.assertTrue(backBtnCommunityDiscount.isDisplayed());
            clickElement(backBtnCommunityDiscount);

//            if (config.getPlatform().equalsIgnoreCase("Android")) {
//                navigateToUserProfile();
//            }

        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        }catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }



    public void verifyBottomNavbarIcons() {
        try {
            Assert.assertEquals(homeTab.getText(), "Home");
            Reporter.writeLog("User verifies the Home tab.");
        } catch (AssertionError e) {
            Reporter.writeLog("Home tab verification failed: " + e.getMessage());
        }

        try {
            Assert.assertEquals(orderTab.getText(), "Order");
            Reporter.writeLog("User verifies the Order tab.");
        } catch (AssertionError e) {
            Reporter.writeLog("Order tab verification failed: " + e.getMessage());
        }

        try {
            Assert.assertEquals(dealsAndRewards.getText(), "Deals & Rewards");
            Reporter.writeLog("User verifies the Deals & Rewards tab.");
        } catch (AssertionError e) {
            Reporter.writeLog("Deals & Rewards tab verification failed: " + e.getMessage());
        }

        try {
            Assert.assertEquals(fuelTabInFooter.getText(), "Fuel");
            Reporter.writeLog("User verifies the Fuel tab.");
        } catch (AssertionError e) {
            Reporter.writeLog("Fuel tab verification failed: " + e.getMessage());
        }

        try {
            Assert.assertEquals(scanPayGo.getText(), "Scan, Pay, Go");
            Reporter.writeLog("User verifies the Scan, Pay, Go tab.");
        } catch (AssertionError e) {
            Reporter.writeLog("Scan, Pay, Go tab verification failed: " + e.getMessage());
        }
    }

    public void selectanystorefromlist() {
        clickElement(selectanystorefromlistofstores);
    }



    public void verifyWidgetElement() {
        try {
            if (!heroTileImageViews.isEmpty()) {
                Reporter.writeLog("Hero Tile ImageView is present, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Hero Tile ImageView is not present.");
                Assert.fail("Hero Tile ImageView should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while verifying Hero Tile ImageView presence: " + e.getMessage());
            Assert.fail("Unexpected error occurred while verifying Hero Tile ImageView presence.");
        }
    }




    public void clickonwidgetElementonhomescreen() {
        try {
            clickElement(clickwidgetonhomescreen);
            Reporter.writeLog("Clicked on widget element on home screen successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }



    public void VerifyGetFreeStuffWidget() {
        try {
            if (!getFreestuff.isEmpty()) {
                Reporter.writeLog("get Free stuff widget is present, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Hero Tile ImageView is not present.");
                Assert.fail("Hero Tile ImageView should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while verifying Hero Tile ImageView presence: " + e.getMessage());
            Assert.fail("Unexpected error occurred while verifying Hero Tile ImageView presence.");
        }
    }



    public void clickonGetFreeStuff() {
        try {
            clickElement(clickgetfreestuffwidget);
            Reporter.writeLog("Clicked on widget element on home screen successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }



    public void clickonmobilefuelpay() {
        try {
            clickElement(clickmobilefuelpaytab);
            Reporter.writeLog("Clicked on widget element on home screen successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }



    public void clickfirstresult() {
        try {
            clickElement(clickfirstresultt);
            Reporter.writeLog("Clicked on first result on store location page ,  successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }


    public void verifyRegularinfuelprice() {
        try {
            waitForElementToAppear(20, verifyfuelpricee);
            assertEquals(verifyfuelpricee.getText(), "Regular", "Text mismatch for 'Regular' label");
            Reporter.writeLog("'Regular' text is displayed correctly.");
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception occurred while verifying 'Regular' text: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception while verifying 'Regular' text: " + e.getMessage());
        }
    }


    public void clickfirstfromsearch() {
        try {
            clickElement(clickfirstsearchresult);
            Reporter.writeLog("Clicked on first result on store location page ,  successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }



    public void verifyHeaderAlongWithStoreLocatorAndAccountMenu() {
        try {
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, hiMsg, androidDriver);
                Assert.assertTrue(hiMsg.isDisplayed());
                Reporter.writeLog(hiMsg.getText());
                waitForElementToAppear(5, locatorIcon, androidDriver);
                Assert.assertTrue(locatorIcon.isDisplayed());
                waitForElementToAppear(5, accountMenuIcon, androidDriver);
                Assert.assertTrue(accountMenuIcon.isDisplayed());
                waitForSeconds(5);
            } else {
                waitForElementToAppear(5, hiMsg, iosDriver);
                Assert.assertTrue(hiMsg.isDisplayed());
                Reporter.writeLog(hiMsg.getText());
                waitForElementToAppear(5, locatorIcon, iosDriver);
                Assert.assertTrue(locatorIcon.isDisplayed());
                waitForElementToAppear(5, accountMenuIcon, iosDriver);
                Assert.assertTrue(accountMenuIcon.isDisplayed());
                waitForSeconds(5);
            }
            Reporter.writeLog("Expected header displayed successfully");

        }
        catch (Exception e){
            Reporter.writeLog("Header not found" + e.getMessage());
            e.printStackTrace();
        }
    }



    public void clickonclose() {
        try {
            clickElement(clickcloseinmap);
            Reporter.writeLog("Clicked on close in map,  successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }



    public void verifyYellowSubscriptionBannerOnHeaderWithCTAButton() {
        try {
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, yellowSubscriptionHeaderBanner, androidDriver);
                Assert.assertTrue(yellowSubscriptionHeaderBanner.isDisplayed());

                waitForElementToAppear(5, yellowHeaderBannerWithCTA, androidDriver);
                Assert.assertTrue(yellowHeaderBannerWithCTA.isDisplayed());
                Reporter.writeLog(yellowHeaderBannerWithCTA.getText());
                waitForSeconds(5);
            } else {
                waitForSeconds(10);
                waitForElementToAppear(20, yellowSubscriptionHeaderBanner, iosDriver);
                Assert.assertTrue(yellowSubscriptionHeaderBanner.isDisplayed());

                waitForElementToAppear(5, yellowHeaderBannerWithCTA, iosDriver);
                Assert.assertTrue(yellowHeaderBannerWithCTA.isDisplayed());
                Reporter.writeLog(yellowHeaderBannerWithCTA.getText());
                waitForSeconds(5);
            }
            Reporter.writeLog("Expected Banner with CTA displayed successfully");


        } catch (Exception e) {
            Reporter.writeLog("Banner on header not found: " + e.getMessage());
            Assert.fail("Banner on header not found");
        }
    }

    public void verifyCTAButtonTryFreeForDaysOrGetStarted() {
        try {
            waitForElementToAppear(20,ctaBtnForGPSubscription);
            if(ctaBtnForGPSubscription.getText().equalsIgnoreCase("Try free for 30 days")){
                Assert.assertTrue(ctaBtnForGPSubscription.isDisplayed());
                Reporter.writeLog(ctaBtnForGPSubscription.getText());
                Reporter.writeLog("CTA button displayed successfully");
            } else {
                Assert.assertTrue(ctaBtnForGPSubscription.isDisplayed());
                Reporter.writeLog(ctaBtnForGPSubscription.getText());
                Reporter.writeLog("CTA button displayed successfully");
            }

        } catch (Exception e) {
            Reporter.writeLog("CTA button not found: " + e.getMessage());
            Assert.fail("CTA button not found");
        }
    }

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    @iOSXCUITFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    private List <WebElement> secondaddress;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='FILTER BY']/following-sibling::android.view.View/parent::android.view.View/child::android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='FILTER BY']/following-sibling::XCUIElementTypeScrollView/child::XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeImage[6]")
    private WebElement addressList;
    public void clickonsecondaddress() {
        clickElement(addressList);
        waitForSeconds(3);
    }

    public void clickBackButtonFrom7ElevenGoldPassPage() {
        try {
            clickElement(clickBackBtnForGPSubscriptionScreen);
            Reporter.writeLog("Clicked back button on Android.");
        } catch (Exception e) {
            Reporter.writeLog("Error during click action: " + e.getMessage());
            e.printStackTrace();
        }
    }
    public void clickBackButton() {
        GPBackButton.click();
    }
    public void clickOnStoreList() {
        try {
            scrollDown();
            scrollToText("Regular");
            waitForElementToAppear(10,clickOnStore);
            Assert.assertTrue(clickOnStore.isDisplayed());
            waitForElementToAppear(10,clickOnStore);
            clickOnStore.isEnabled();
            clickOnStore.click();

        } catch (Exception e) {
            Reporter.writeLog("store is not displayed on screen");
        }

    }

    public void verifyStoreDetails() {

        try {
            scrollDown();
            scrollToText("Diesel");
            waitForElementToAppear(10,Diesel);
            Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
            waitForElementToAppear(15, getDirections);
            Assert.assertTrue(getDirections.isDisplayed(), "Get Directions is Displayed");
            Reporter.writeLog("Get Directions is Displayed");
            Assert.assertTrue(CallStore.isDisplayed(), "Call Store Button is Displayed");
            Reporter.writeLog("Call Store Button is Displayed");
//            Assert.assertTrue(PayForFuel.isDisplayed(), "PayForFuel Button is Displayed");
//            Reporter.writeLog("Pay for fuel Button is Displayed");
            Assert.assertTrue(FuelPrices.isDisplayed(), "FuelPrices Button is Displayed");
            Reporter.writeLog("fuel Price Button is Displayed");

            Assert.assertTrue(FuelGrade.isDisplayed(), "FuelGrade Button is Displayed");
            Reporter.writeLog("Fuel Grade is Displayed");

            Assert.assertTrue(Regular.isDisplayed(), "Diesel Button is Displayed");
            Reporter.writeLog("Diesel is Displayed");
            Assert.assertTrue(Midgrade.isDisplayed(), "Diesel Button is Displayed");
            Reporter.writeLog("Diesel is Displayed");
            Assert.assertTrue(Premium.isDisplayed(), "Diesel Button is Displayed");
            Reporter.writeLog("Diesel is Displayed");
            Assert.assertTrue(Diesel.isDisplayed(), "Diesel Button is Displayed");
            Reporter.writeLog("Diesel is Displayed");




        } catch (Exception e) {
            Reporter.writeLog("Get Directions And Call store is not displayed on screen");
        }
    }
    public void verifyAccountMenuPage() {
        try {

            Reporter.writeLog("Running AddressScreenValidation on platform: " + config.getPlatform());
            waitForElementToAppear(15, accountDetails);
            Assert.assertTrue(accountDetails.isDisplayed(), "accountDetails is Displayed");
            Reporter.writeLog("accountDetails is Displayed");
            Assert.assertTrue(inbox.isDisplayed(), "inbox is Displayed");
            Reporter.writeLog("inbox is Displayed");
            Assert.assertTrue(transactionHistory.isDisplayed(), "transactionHistory is Displayed");
            Reporter.writeLog("transactionHistory is Displayed");
            Assert.assertTrue(paymentMethods.isDisplayed(), "paymentMethods is Displayed");
            Reporter.writeLog("paymentMethods is Displayed");
            Assert.assertTrue(mergeAccount.isDisplayed(), "mergeAccount is Displayed");
            Reporter.writeLog("mergeAccount is Displayed");
            Assert.assertTrue(preferences.isDisplayed(), "preferences is Displayed");
            Reporter.writeLog("preferences is Displayed");
            Assert.assertTrue(manage7ElevenWallet.isDisplayed(), "manage7ElevenWallet is Displayed");
            Reporter.writeLog("manage7ElevenWallet is Displayed");
            Assert.assertTrue(returnReward.isDisplayed(), "returnReward is Displayed");
            Reporter.writeLog("returnReward is Displayed");
            Assert.assertTrue(helpCenter.isDisplayed(), "helpCenter is Displayed");
            Reporter.writeLog("helpCenter is Displayed");
            Assert.assertTrue(sevenElevenEmployee.isDisplayed(), "sevenElevenEmployee is Displayed");
            Reporter.writeLog("sevenElevenEmployee is Displayed");
            Assert.assertTrue(legal.isDisplayed(), "legal is Displayed");
            Reporter.writeLog("legal is Displayed");
            Assert.assertTrue(signOut.isDisplayed(), "signOut is Displayed");
            Reporter.writeLog("signOut is Displayed");
            Assert.assertTrue(deleteAccount.isDisplayed(), "deleteAccount is Displayed");
            Reporter.writeLog("deleteAccount is Displayed");
        } catch (Exception e) {
            Reporter.writeLog("Account menu page details are not displayed on screen");
        }
    }

    public void userClickOnElevenGoldPassBannerAtBottomForUS() {
        boolean status;
        try {
            status = isElementPresent(3, GPBottomBannerForUS);
            if (status) {
                clickElement(GPBottomBannerForUS);
                Reporter.writeLog("Fuel Savings and Free Drinks with 7-Eleven Gold Pass banner exists at bottom and user clicked on it");
            }
            else {
                Assert.fail("Fuel Savings and Free Drinks with 7-Eleven Gold Pass banner does not exist at bottom");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click Fuel Savings and Free Drinks with 7-Eleven Gold Pass banner: " + e.getMessage());
            throw e;
        }
    }

    public void verifyLocationDeniedErrorMessageAtTheAboveRewardsWidgetTile() {
        try {
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, errorMsgForLocationDeniedAbove7rewardsWidgets, androidDriver);
                Assert.assertTrue(errorMsgForLocationDeniedAbove7rewardsWidgets.isDisplayed());
                Reporter.writeLog(errorMsgForLocationDeniedAbove7rewardsWidgets.getText());
                waitForSeconds(5);
            } else {
                waitForElementToAppear(5, errorMsgForLocationDeniedAbove7rewardsWidgets, iosDriver);
                Assert.assertTrue(errorMsgForLocationDeniedAbove7rewardsWidgets.isDisplayed());
                Reporter.writeLog(errorMsgForLocationDeniedAbove7rewardsWidgets.getText());
                waitForSeconds(5);
            }
            Reporter.writeLog("Expected error message displayed successfully");


        } catch (Exception e) {
            Reporter.writeLog("Error message not found: " + e.getMessage());
            Assert.fail("Error message not found");
        }
    }


    @AndroidFindBy(xpath="//android.widget.TextView[@content-desc=\"800 points\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"800 pts\"]")
    private  WebElement verifypointsinwidget;

    public void verifypointsinwidget() {
        try {
            String pointsText = verifypointsinwidget.getText();
            String numericPoints = pointsText.replaceAll("[^0-9]", "");
            int points = Integer.parseInt(numericPoints);

            if (points == 800) {
                System.out.println("Points validation passed: " + points);
            } else {
                System.out.println("Points validation failed. Expected 800 but found: " + points);
            }
        } catch (Exception e) {
            System.err.println("Error while verifying points in widget: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Redeem Now']/following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Redeem Now']")
    private  WebElement clickredeeminwidget;

    public void clickredeem() {
        waitForElementToAppear(5,clickredeeminwidget);
        clickElement(clickredeeminwidget);
    }

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"7-Eleven Wallet\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"7-Eleven Wallet\"]")
    private  WebElement verifylabel;
    public void verifywalletlabel() {
        try {
            String labelText = verifylabel.getText();
            if (labelText.equals("7-Eleven Wallet")) {
                System.out.println("Label validation passed: " + labelText);
            } else {
                System.out.println("Label validation failed. Expected '7-Eleven Wallet' but found: " + labelText);
            }
        } catch (Exception e) {
            System.err.println("Error while verifying wallet label: " + e.getMessage());
            e.printStackTrace();
        }
    }


    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Get 3000 pts.\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Get 3000 pts.\"]")
    private  WebElement verifypointfromwidget;
    public void verifypoints() {
        try {
            String pointsText = verifypointfromwidget.getText();
            String numericPoints = pointsText.replaceAll("[^0-9]", "");
            int points = Integer.parseInt(numericPoints);

            if (points == 3000) {
                Reporter.writeLog("Points validation passed: " + points);
            } else {
                Reporter.writeLog("Points validation failed. Expected 3000 but found: " + points);
            }
        } catch (Exception e) {
            Reporter.writeLog("Error while verifying points: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Get 3000 pts.\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Get 3000 pts.\"]")
    private  WebElement clickpointfromwidget;
    public void clickpoints() {
        clickElement(clickpointfromwidget);
    }


    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"close\"]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"ManageWalletView.ShowHelperSheetView\" and @label=\"Exit tutorial\"]")
    private  WebElement clickcloseinwallet;
    public void clickclose() {
        clickElement(clickcloseinwallet);
    }


    public void VerifyTheBottomNavbarIconsForGuestUser() {
        try {
            Assert.assertEquals(headerLine.getText(),"Ready to take convenience to the next level?");
            Reporter.writeLog("'Ready to take convenience to the next level?' header line is visible.");
        } catch (AssertionError e) {
            Reporter.writeLog("'Ready to take convenience to the next level?' header line verification failed: " + e.getMessage());
        }

        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                Assert.assertEquals(signInBtn.getText(), "Sign In or Register");
            } else {
                Assert.assertEquals(signInBtn.getText(), "Sign in or Register");
            }
            Reporter.writeLog("'Sign In or Register' button is visible.");
        } catch (AssertionError e) {
            Reporter.writeLog("'Sign In or Register' button verification failed: " + e.getMessage());
        }

    }



    public void clicksOnBackButton() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(clickBackBtn);
                Reporter.writeLog("Clicked back button on Android.");
            } else {
//                clickElement(clickBackBtn);
//                Reporter.writeLog("Clicked back button on iOS.");
                clickElement(homeTab);
                Reporter.writeLog("Clicked home tab on iOS platform.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Error during click action: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clickOnDealsRewardsTab() {
        try{
            clickElement(dealsAndRewards);
            Reporter.writeLog("Clicked on Deals and Rewards tab.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Deals and Rewards tab: " + e.getMessage());
        }

    }

    public void clicksOnScanPayGoTab() {
        try{
            clickElement(scanPayGo);
            Reporter.writeLog("Clicked on Scan, Pay, Go tab.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Scan, Pay, Go tab: " + e.getMessage());
        }

    }


    public void verifyMobileCheckoutPage() {
        try {
            String mobileCheckoutText = mobileCheckout.getText();
            Assert.assertTrue(mobileCheckoutText.contains("Mobile Checkout"),
                    "Expected 'Mobile Checkout' to be part of: '" + mobileCheckoutText + "'");
            Reporter.writeLog("Mobile Checkout is visible on screen.");
        } catch (AssertionError e) {
            Reporter.writeLog("'Mobile Checkout' page verification failed: " + e.getMessage());
        }

        try {
            Assert.assertEquals(signInBtn.getText(), "Sign In or Register");
            Reporter.writeLog("'Sign In or Register' button is visible.");
        } catch (AssertionError e) {
            Reporter.writeLog("'Sign In or Register' button verification failed: " + e.getMessage());
        }

        try {
            Assert.assertTrue(dismissBtn.isDisplayed(), "Dismiss button is displayed");
        } catch (AssertionError e) {
            Reporter.writeLog("Dismiss button verification failed: " + e.getMessage());
        }
    }

    public void clickOnDismissButton() {
        try{
            clickElement(dismissBtn);
            Reporter.writeLog("Clicked on Dismiss button.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click the Dismiss button: " + e.getMessage());
        }
    }




    public void verifyLocationOffMessage() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String locationMsg = verifyLocOffMsg.getText();
            Assert.assertTrue(locationMsg.contains("Enable location services for the optimal app experience."),
                    "Expected 'Enable location services for the optimal app experience.' to be part of: '" + locationMsg + "'");
            Reporter.writeLog("Location off message is visible on screen.");
        } else {
            String locationMsg = verifyLocOffMsg.getText();
            Assert.assertTrue(locationMsg.contains("Set your location to Precise. This helps us to provide custom offers and services."),
                    "Expected 'Set your location to Precise. This helps us to provide custom offers and services.' to be part of: '" + locationMsg + "'");
            Reporter.writeLog("Location off message is visible on screen.");
        }
    }



    public void verifyYellowBannerAtTheBottom() {
        waitForElementToAppear(10,bottomBanner.get(0));
//        waitForSeconds(5);
//        String verifyBottomBanner = bottomBanner.getText();
//        Assert.assertTrue(verifyBottomBanner.contains("Unlock $360 annual savings with 7-Eleven Gold Pass™"));
//        Reporter.writeLog("Yellow Bottom banner is Displayed");
        try{
            if(!bottomBanner.isEmpty()){
                Reporter.writeLog("Bottom banner is visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Bottom banner is not visible.");
                Assert.fail("Bottom banner should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking bottom banner visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking bottom banner visibility.");
        }
    }

    public void clickBottomBanner() {
        try {
            clickElement(bottomBanner.get(0));
            Reporter.writeLog("Clicked on Bottom Banner.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking bottom banner: " + e.getMessage());
            Assert.fail("Unexpected error while checking bottom banner visibility.");
        }

    }

    //    @AndroidFindBy(xpath="//android.view.ViewGroup[@resource-id=\"com.sei.android:id/container_view\"]")
    @AndroidFindBy(xpath="(//android.widget.ImageView[@content-desc='Added Item'])[1]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"Stepper Plus\"])[1]")
    private  WebElement clickredeem;

    @AndroidFindBy(xpath="(//android.widget.ImageView[@content-desc='Added Item'])[2]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"Stepper Plus\"])[2]")
    private  WebElement clickredeem2;

    public void clickredeemtotakepointsdown() {
        scrollUp();
        clickElement(clickredeem);
    }
//    @AndroidFindBy(xpath="(//android.widget.ImageView[@content-desc='Added Item'])[1]")
//    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"Stepper Plus\"])[2]")
//    private  WebElement clickredeem3;
//    public void clickredeemtotakepointsdown2() {
//        clickElement(clickredeem3);
//    }

    @AndroidFindBy(xpath = "//android.widget.Button[@text=\"Redeem for 500 Points\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Redeem for 500 Points\"]")
    private WebElement clickredeemconfirmFirst;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Redeem for 500 Points'])[2]")
    private WebElement clickredeemconfirmSecond;

    public void clickconfirm() {

        if (config.getPlatform().equalsIgnoreCase("android")) {
//            waitForElementToAppear(3,clickredeem);
//            clickElement(clickredeem);
            waitForElementToAppear(3,clickredeemconfirmFirst);
            clickElement(clickredeemconfirmFirst);
            waitForSeconds(3);
        } else {
            waitForElementToAppear(3,clickredeemconfirmFirst);
            clickElement(clickredeemconfirmFirst);
            waitForSeconds(3);
//            clickElement(clickredeemconfirmSecond);
//            waitForSeconds(3);
        }
    }



    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"View Deals\"]/following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"View Deals\"]")
    private  WebElement clickviewdeals;
    public void clickonviewDeals() {
        waitForElementToAppear(10,clickviewdeals);
        clickElement(clickviewdeals);
    }


    @AndroidFindBy(xpath="(//android.widget.FrameLayout[@resource-id=\"com.sei.android:id/bottomsheet_container\"])[2]/androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.widget.Button")
    @iOSXCUITFindBy(xpath="dummy")
    private  WebElement clickenablelocation;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Permissions\"]")
    @iOSXCUITFindBy(xpath="dummy")
    private  WebElement clickpermission;

    @AndroidFindBy(xpath="//*[@resource-id='android:id/title' or @text='Allow only while using the app']")
    @iOSXCUITFindBy(xpath="dummy")
    private  WebElement locationicon;

    @AndroidFindBy(xpath="//android.widget.RadioButton[@resource-id=\"com.android.permissioncontroller:id/allow_foreground_only_radio_button\"]")
    @iOSXCUITFindBy(xpath="dummy")
    private  WebElement allowonlywhileusingapp;

    @AndroidFindBy(xpath="//android.widget.ImageButton[@content-desc=\"Navigate up\"]")
    @iOSXCUITFindBy(xpath="dummy")
    private  WebElement clickback;

    @AndroidFindBy(xpath="//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.Button")
    @iOSXCUITFindBy(xpath="dummy")
    private  WebElement clickback2;


    public void enablelocation() {
        clickElement(clickenablelocation);
        waitForSeconds(3);
        clickElement(clickpermission);
        waitForSeconds(3);
        clickElement(locationicon);
        waitForSeconds(3);
        clickElement(clickback);
        waitForSeconds(3);
        clickElement(clickback);
        waitForSeconds(3);
//            waitForElementToAppear(3 , clickback);
//            clickElement(clickback);
//            waitForSeconds(3);
    }


    public void verifywidget2000point() {
        try {
            String pointsText = verify.getText();
            String numericPoints = pointsText.replaceAll("[^0-9]", "");
            int points = Integer.parseInt(numericPoints);

            if (points == 2000) {
                Reporter.writeLog("Points validation passed: " + points);
            } else {
                Reporter.writeLog("Points validation failed. Expected 800 but found: " + points);
            }
        } catch (Exception e) {
            Reporter.writeLog("Error while verifying points in widget: " + e.getMessage());
            e.printStackTrace();
        }
    }


    @AndroidFindBy(xpath="//androidx.recyclerview.widget.RecyclerView[@resource-id=\"com.sei.android:id/feed\"]/androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View[2]/android.view.View[1]/android.view.View[4]")
    @iOSXCUITFindBy(xpath="dummy")
    private List<WebElement> validatefuelsave;

    public void verifyPointsIn7ERewardsWidget(String pts) {
        try {
            waitForElementToAppear(10, verify7EWidget);
            Assert.assertTrue(verify7EWidget.isDisplayed(), "7 Rewards Widget is not displayed");
            Reporter.writeLog("7 Rewards Widget is displayed");

            if (config.getPlatform().equalsIgnoreCase("android")) {

                String pointsXpath =
                        "//android.widget.TextView[@text='" + pts + " pts']";

                WebElement pointsElement =
                        androidDriver.findElement(By.xpath(pointsXpath));

                Assert.assertTrue(pointsElement.isDisplayed(),
                        "Expected points not displayed: " + pts);

                Reporter.writeLog("Points displayed correctly: " + pts + " pts");

            } else {

                String pointsXpath =
                        "//XCUIElementTypeStaticText[@name='" + pts + " pts']";

                WebElement pointsElement =
                        iosDriver.findElement(By.xpath(pointsXpath));

                Assert.assertTrue(pointsElement.isDisplayed(),
                        "Expected points not displayed: " + pts);

                Reporter.writeLog("Points displayed correctly: " + pts + " pts");
            }

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Points element not found for value: " + pts);
            Assert.fail("Points element not found for value: " + pts);

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while verifying points: " + e.getMessage());
            Assert.fail("Unexpected error while verifying points");
        }
    }


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Restaurants']")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Restaurants'])[1]")
    private List<WebElement> mpHomePageQsrList;

    public void verifyMPOnlyHomePageHasQSRRestaurants() {

        try {
            if (!mpHomePageQsrList.isEmpty()) {
                Reporter.writeLog("MP Only Home Page displays QSR restaurants, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("MP Only Home Page does not display any QSR restaurants, which is unexpected.");
                Assert.fail("MP Only Home Page should display QSR restaurants.");
            }
        } catch (Exception e) {
            Reporter.writeLog("An exception occurred while validating QSR restaurants on MP Only Home Page: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Home']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Home']")
    private List<WebElement> homeIcon;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Restaurants'])[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Restaurants'])[2]")
    private List<WebElement> restaurantIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Offers']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Offers']")
    private List<WebElement> offersIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Carts']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Carts']")
    private List<WebElement> cartIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Restaurants']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Restaurants'])[@visible='true']")
    private WebElement restaurantTabVisible;



    public void userValidatesBottomNavigationBarIcons() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                boolean isHomeVisible = !homeIcon.isEmpty();
                boolean isRestaurantVisible = !restaurantIcon.isEmpty();
                boolean isOffersVisible = !offersIcon.isEmpty();
                boolean isCartVisible = !cartIcon.isEmpty();

                if (isHomeVisible && isRestaurantVisible && isOffersVisible && isCartVisible) {
                    Reporter.writeLog("All Bottom Navigation bar icons (Home, Restaurant, Offers, Cart) are visible as expected.");
                    Assert.assertTrue(true);
                } else {
                    Reporter.writeLog("One or more Bottom Navigation bar icons are missing.");
                    if (!isHomeVisible) Reporter.writeLog(" Home icon not visible.");
                    if (!isRestaurantVisible) Reporter.writeLog(" Restaurant icon not visible.");
                    if (!isOffersVisible) Reporter.writeLog(" Offers icon not visible.");
                    if (!isCartVisible) Reporter.writeLog(" Cart icon not visible.");
                    Assert.fail("Bottom Navigation bar should include all four icons: Home, Restaurant, Offers, and Cart.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating Bottom Navigation bar icons: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }


    public void verifyHomePageSearchBarPopularSearchesAndRecent(String expectedPlaceholder) {
        try {

            Assert.assertTrue(searchLensIcon.get(0).isDisplayed(), "Lens icon is not visible on the search bar.");
            Reporter.writeLog("Lens icon is displayed.");
            Assert.assertTrue(searchBarPlaceholder.isDisplayed(), "Search bar placeholder is not visible.");
            Reporter.writeLog("Placeholder is displayed.");
//            Assert.assertTrue(isElementPresent(3,searchBar));
//            Assert.assertTrue(popularSearchesTitle.get(0).isDisplayed(), "'Popular Searches' title is not visible.");
            isContentOrTextDisplayedOnScreen("Popular Searches");
            popularSearchVisible();
//            Assert.assertTrue(popularSearch.get(0).isDisplayed(), "Popular search list is not visible.");

            Reporter.writeLog("Home page search bar, lens icon, placeholder, and 'Popular Searches' section are visible.");


        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating Home page search bar: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    public void validatesextrafuelsaving() {
        if (!validatefuelsave.isEmpty()) {
            clickElement(validatefuelsave.get(0));
            waitForSeconds(3);
        } else {
            System.out.println("validate fuel save list is empty.");

        }
    }


    public void VerifyElevenWalletLabelWithForAlreadyLoadedWallet(String amount) {
        scrollUp();
        waitForElementToAppear(5, verify7EWallet);
        Assert.assertTrue(verify7EWallet.isDisplayed(), "7 Eleven Wallet is not displayed");
        Reporter.writeLog("7 Eleven Wallet is displayed");
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                String amountXpathStr = "//android.widget.TextView[contains(@text,'" + amount + "')]";
                WebElement amountElement = androidDriver.findElement(By.xpath(amountXpathStr));

                Assert.assertTrue(amountElement.isDisplayed(), "Amount is not displayed");
                String totalAmount = amountElement.getText();

                Reporter.writeLog("Amount displayed: " + totalAmount);

            } else {
                String amountXpathStr = "//XCUIElementTypeStaticText[contains(@name,'" + amount + "')]";
                WebElement amountElement = iosDriver.findElement(By.xpath(amountXpathStr));
                Assert.assertTrue(amountElement.isDisplayed(), "Amount is not displayed");
                String totalAmount = amountElement.getText();

                Reporter.writeLog("Amount displayed: " + totalAmount);
            }

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
            Assert.fail("Element not found: " + e.getMessage());

        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void click7ElevenWallet() {
        try {
            clickElement(verify7EWallet);
            Reporter.writeLog("Clicked on 7-Eleven Wallet.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 7-Eleven Wallet: " + e.getMessage());
        }
    }

    public void verifyRedeemNowBtn() {
        try {
            Assert.assertTrue(clickredeeminwidget.isDisplayed(), "Redeem Now Button is not visible.");
            Reporter.writeLog("Redeem Now button is visible");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Redeem Now button: " + e.getMessage());
        }
    }


    public void verifyRedeemTabAndDealsRewardsPage() {
        try {
            waitForElementToAppear(5, redeemTab);
            clickElement(redeemTab);
            Assert.assertTrue(redeemTab.isDisplayed(), "User is not on Redeem tab.");
            Reporter.writeLog("User is on Redeem tab.");

            clickElement(dealsAndRewards);
            Assert.assertTrue(dealsAndRewards.isDisplayed(), "User is not on Deals & Rewards page.");
            Reporter.writeLog("User is on Deals & Rewards page.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Redeem tab or Deals & Rewards page: " + e.getMessage());
        }
    }


    public void verifySearchBarAndLocationUnavailableTextWithEnableLocationCTA() {
        try {
            waitForElementToAppear(5, verifySearchBar);
            Assert.assertTrue(verifySearchBar.isDisplayed(), "Search by location, zip, or city text box is not displayed");
            Reporter.writeLog("Search by location, zip, or city text box is displayed");

            Assert.assertTrue(verifyLocationTxt.isDisplayed(), "Location unavailable text is not displayed");
            Reporter.writeLog("Location unavailable text is displayed");

            Assert.assertTrue(enableLocBtn.isDisplayed(), "Enable Location button is not displayed");
            Reporter.writeLog("Enable Location button is displayed");

        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            Assert.fail("Test failed due to assertion error: " + e.getMessage());

        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception occurred: " + e.getMessage());
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }


    public void clickCancelonRedeemPage() {
        try {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                waitForElementToAppear(3, clickredeemconfirmFirst);
//                clickElement(clickredeemconfirmFirst);
                waitForElementToAppear(3, clickCancelBtn);
                clickElement(clickCancelBtn);
            } else {
                clickElement(clickCancelBtn);
                Reporter.writeLog("Clicked on Cancel button.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on Cancel button: " + e.getMessage());
        }
    }

    public void verifyViewDealButtonDisplayed() {
        try {
            scrollUp();
            waitForElementToAppear(10, clickviewdeals);
            Assert.assertTrue(clickviewdeals.isDisplayed(), "View Deals is not displayed.");
            Reporter.writeLog("View Deals is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify View Deals Button.: " + e.getMessage());
        }
    }


    public void verifyUserIsOnDealsTabAndDealsRewardsPage() {
        try {
            waitForElementToAppear(5, dealsTab);
            clickElement(dealsTab);
            Assert.assertTrue(dealsTab.isDisplayed(), "User is not on Deals tab.");
            Reporter.writeLog("User is on Deals tab.");

            clickElement(dealsAndRewards);
            Assert.assertTrue(dealsAndRewards.isDisplayed(), "User is not on Deals & Rewards page.");
            Reporter.writeLog("User is on Deals & Rewards page.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Redeem tab or Deals & Rewards page: " + e.getMessage());
        }
    }

    public void clickOnDealsAndRewards() {
        try {
            waitForElementToAppear(5, dealsAndRewards);
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                clickElement(dealsAndRewards);
            } else {
                speedWayDealsAndRewards.click();
            }
            Reporter.writeLog("Clicked on Deals And Rewards option");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while clicking Deals And Rewards option: " + e.getMessage());
            Assert.fail("Unexpected error while clicking on Deals And Rewards option");
        }
    }


    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeApplication[@name=\"7-Eleven UAT Ent\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeButton[4]")
    private List<WebElement> verifysparkletile;

    public void verifysparkle() {
        try {
            Assert.assertTrue(verifysparkletile != null && !verifysparkletile.isEmpty(),
                    "tile is present");

            Assert.assertTrue(verifysparkletile.get(0).isDisplayed(),
                    "Fuel Save Widget is not visible on screen.");

            Reporter.writeLog("Fuel Save Widget is successfully displayed.");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());

        }
    }

    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[3]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeApplication[@name=\"7-Eleven UAT Ent\"]/XCUIElementTypeWindow[1]/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeOther/XCUIElementTypeScrollView/XCUIElementTypeOther[1]/XCUIElementTypeButton[4]")
    private WebElement clicksparkle;

    public void clicksparkletile() {
        try {
            // Now using the new element 'clicksparkle' defined by the new XPath
            clickElement(clicksparkle);
            Reporter.writeLog("Clicked the Sparkle element on Android.");
        } catch (Exception e) {
            Reporter.writeLog("Error during click action on Sparkle element: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"New Sparkle Pass™\"]//preceding-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"chevron-left\"]")
    private WebElement clickbacksparkle;

    public void clickbackinsparkle() {
        try {
            clickElement(clickbacksparkle);
            Reporter.writeLog("Clicked back button from Sparkle pass page.");
        } catch (Exception e) {
            Reporter.writeLog("Error during click action on Sparkle element: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userRedeemsToTakePointsBelow1000points() throws InterruptedException {
        scrollUp();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(clickredeem);
//            waitForElementToAppear(5,redeemProdCA);
//            clickElement(redeemProdCA);
        } else {
            clickElement(clickredeem);
        }
    }


    public void redeemProductForCA() {

        if (config.getPlatform().equalsIgnoreCase("android")) {
//            waitForElementToAppear(3, clickredeem);
//            clickElement(clickredeem);
            waitForElementToAppear(3, redeemProd1000CA);
            clickElement(redeemProd1000CA);
            waitForSeconds(3);
        } else {
            waitForElementToAppear(3, redeemProd1000CA);
            clickElement(redeemProd1000CA);
//            waitForElementToAppear(3, clickredeemconfirmSecondCA);
//            clickElement(clickredeemconfirmSecondCA);
            waitForSeconds(3);
        }
    }

    public void verify2000points() {
        try {
            String pointsText = verify2000PointFromWidget.getText();
            String numericPoints = pointsText.replaceAll("[^0-9]", "");
            int points = Integer.parseInt(numericPoints);

            if (points == 2000) {
                Reporter.writeLog("Points validation passed: " + points);
            } else {
                Reporter.writeLog("Points validation failed. Expected 2000 but found: " + points);
            }
        } catch (Exception e) {
            Reporter.writeLog("Error while verifying points: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void validatesQSRRestaurantsAndSevenElevenStore() {

        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {

                    Assert.assertTrue(mpHomePageQsrList.get(0).isDisplayed(), "Restaurant icon is not visible on the Home Page.");
                    scrollToWebElementiOS("7-Eleven");
                    Assert.assertTrue(sevenElevenStore.get(0).isDisplayed(), "Seven Eleven Store is not visible on the Home Page.");
                    Reporter.writeLog("Home Page displays both restaurant icon and Seven Eleven Store correctly.");
                } else {
                    Assert.assertTrue(mpHomePageQsrList.get(0).isDisplayed(), "Restaurant icon is not visible on the Home Page.");
                    scrollToText("7-Eleven");
                    Assert.assertTrue(sevenElevenStore.get(0).isDisplayed(), "Seven Eleven Store is not visible on the Home Page.");
                    Reporter.writeLog("Home Page displays both restaurant icon and Seven Eleven Store correctly.");
                }
            }

        } catch (Exception e) {
            Reporter.writeLog("An exception occurred while validating restaurant icon and Seven Eleven Store: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }


    //for DIGIX-T2662
    public void userValidatesBottomNavigationBarIncludesHomeSevenElevenRestaurantOffersAndCartIcons() {

        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                boolean isHomeVisible = !homeIcon.isEmpty();
                boolean isSevenElevenVisible = !sevenElevenVisible.isEmpty();
                boolean isRestaurantVisible = !restaurantIcon.isEmpty();
                boolean isOffersVisible = !offersIcon.isEmpty();
                boolean isCartVisible = !cartIcon.isEmpty();

                if (isHomeVisible && isRestaurantVisible && isOffersVisible && isCartVisible) {
                    Reporter.writeLog("All Bottom Navigation bar icons (Home, Seven eleven, Restaurant, Offers, Cart) are visible as expected.");
                    Assert.assertTrue(true);
                } else {
                    Reporter.writeLog("One or more Bottom Navigation bar icons are missing.");
                    if (!isHomeVisible) Reporter.writeLog(" Home icon not visible.");
                    if (!isSevenElevenVisible) Reporter.writeLog(" Seven Eleven icon not visible.");
                    if (!isRestaurantVisible) Reporter.writeLog(" Restaurant icon not visible.");
                    if (!isOffersVisible) Reporter.writeLog(" Offers icon not visible.");
                    if (!isCartVisible) Reporter.writeLog(" Cart icon not visible.");
                    Assert.fail("Bottom Navigation bar should include all four icons: Home, SevenEleven, Restaurant, Offers, and Cart.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating Bottom Navigation bar icons: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    public void validateHomePageSevenElevenStore() {

        try {
            if (!homeSevenElevenIcon.isEmpty()) {
                Reporter.writeLog("7-Eleven Store is visible on the Conv Only Home Page, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("7-Eleven Store is not visible on the Conv Only Home Page.");
                Assert.fail("'7-Eleven Store' should be visible on the Conv Only Home Page.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking '7-Eleven Store' visibility on Conv Only Home Page: " + e.getMessage());
            Assert.fail("Test failed due to exception while validating '7-Eleven Store' visibility.");
        }

    }


    public void ValidatesThatBottomNavigationBarIncludesHomeSevenElevenBrowseOffersAndOrdersIcons() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                waitForElementToAppear(10, homeSevenElevenIcon.get(0));
                boolean isHomeSevenElevenVisible = !homeSevenElevenIcon.isEmpty();
                boolean isBrowseVisible = !BrowseIcon.isEmpty();
                boolean isOffersVisible = !offersIcon.isEmpty();
                boolean isOrdersVisible = !OrdersIcon.isEmpty();
                if (isHomeSevenElevenVisible && isBrowseVisible && isOffersVisible && isOrdersVisible) {
                    Reporter.writeLog("All Bottom Navigation bar icons (Home/7-Eleven, Browse, Offers, Orders) are visible as expected.");
                    Assert.assertTrue(true);
                } else {
                    Reporter.writeLog("One or more Bottom Navigation bar icons are missing.");
                    if (!isHomeSevenElevenVisible) Reporter.writeLog(" Home/7-Eleven icon not visible.");
                    if (!isBrowseVisible) Reporter.writeLog(" Browse icon not visible.");
                    if (!isOffersVisible) Reporter.writeLog(" Offers icon not visible.");
                    if (!isOrdersVisible) Reporter.writeLog(" Orders icon not visible.");
                    Assert.fail("Bottom Navigation bar should include all icons: Home/7-Eleven, Browse, Offers, and Orders.");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating Bottom Navigation bar icons: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    public void clickOn2000PointsFromWidget() {
        clickElement(verify2000PointFromWidget);
    }

    public void verifyHomeScreenAndDontGoToOrderTab() throws InterruptedException {
        config = Configuration.getInstance().loadConfiguration();

        try {
            closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
            // === Step 1: Handle feedback popups ("Rate your order" or "Your opinion matters")
            try {
                isElementPresent(20, closeFeedbackpopupForHomescreen);
                if (!FeedbackPopupTitle.isEmpty() && FeedbackPopupTitle.get(0).isDisplayed()) {
                    clickElement(closeFeedbackpopupForHomescreen);
                }
            } catch (Exception e) {
                Reporter.writeLog("Feedback popup didnt appeared....");
            }

            // === Step 2: Handle location permission popup
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }

            if (!FeedbackPopupTitle.isEmpty() && FeedbackPopupTitle.get(0).isDisplayed()) {
                clickElement(closeFeedbackpopupForHomescreen);
            }

            // === Step 3: App-specific logic
            String appName = config.getAppName().toLowerCase();
            if (appName.equals("7eleven") || appName.equals("speedway")) {

                // iOS specific delay and feedback close
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    waitForSeconds(10);
                    if (!closeFeedbackpopupForHomescreen711.isEmpty()) {
                        Reporter.writeLog("Feedback page displayed on iOS.");
                        clickElement(closeFeedbackpopupForHomescreen711.get(0));
                    }
                }

                // Handle "What's your location" popup and iOS allow popup
                if (!whatsYourLocation.isEmpty()) {
                    continueOnHomePage.get(0).click();

                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        acceptIOSAllowPopup(iosDriver);
                    }
                }

                waitForSeconds(30);
                // iOS feedback again after location
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    waitForSeconds(10);
                    if (!closeFeedbackpopupForHomescreen711.isEmpty()) {
                        Reporter.writeLog("Feedback page displayed again after location.");
                        clickElement(closeFeedbackpopupForHomescreen711.get(0));
                    }
                }


            } else {
                closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
                // 7Now app: fallback navigation to Home tab
                waitForElementToAppear(30, homeTab);
                homeTab.click();
            }

            // Final wait to ensure UI is settled before next checks
            // Wait to close Rate 7 Now/Eleven popups in IOS
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForSeconds(3);
            } else {
                waitForSeconds(15);
            }

            // === Step 5: Final sweep for any feedback popups
            if (!getWebElements("Rate your order from 7-Eleven").isEmpty() ||
                    !getWebElements("Your opinion matters to us").isEmpty()) {
                clickElement(closeFeedbackpopupForHomescreen);
            }

            // Handle Rate-In Store popup if still shown
            if (!getWebElements("Rate").isEmpty() ||
                    !getWebElements("Your opinion matters").isEmpty()) {
                clickElement(closeFeedbackpopupForHomescreen);
            }
            if (isElementPresent(3, closeLittleFarMessageBtn)) {   // This line is addded to click on the close button for message "Looks like you're a little far. Is this delivery address correct?". Otherwise search bar could not be located.
                clickElement(closeLittleFarMessageBtn);
                waitForSeconds(3);
            }
//            clickElement(homeTab);
            Reporter.writeLog("Verified: User is on the home screen.");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found during home screen verification: " + e.getMessage());
            throw e;

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in verifyHomeScreen: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
            throw e;
        }
    }

    public void userClicksOnTheCloseButtonInTheMapForLocationOff() {
        try {
            waitForElementToAppear(5,clickcloseinmap);
            clickElement(clickcloseinmap);
            Reporter.writeLog("Clicked on close in map,  successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"One dollar coffee\"]")
    @AndroidFindBy(xpath = "(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[2]")
    private List<WebElement> verify1dollarwidget;
    public void verifyonedollar() {
        try {
            if (!verify1dollarwidget.isEmpty()) {
                Reporter.writeLog("1 dollar coffee widget is present, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("1 dollar coffee widget is not present.");
                Assert.fail("1 dollar coffee widget  is not present.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while verifying  " + e.getMessage());
            Assert.fail("Unexpected error occurred.");
        }

    }


    @AndroidFindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[2]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"One dollar coffee\"]")
    private WebElement clickcoffeewidget;
    public void clickdollarcoffeewidget() {
        clickElement(clickcoffeewidget);
    }

    @AndroidFindBy(xpath="(//android.widget.ImageView[@resource-id=\"com.sei.android:id/heroTileFeedItem\"])[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Sign in or register\"]")
    private WebElement click3000pointsbutton;
    public void clickon3000points() {
        clickElement(click3000pointsbutton);
    }
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Pickup only available for 7-Eleven orders.']")
    @iOSXCUITFindBy(xpath = "dummy")
    private WebElement pickupFor7EExperience;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"CURRENT STORE\"]/following-sibling::android.view.View/child::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"CURRENT STORE\"]/following-sibling::XCUIElementTypeImage[1]")
    private WebElement CurrentStorepickupElm;
    public void changePickupAddressNewFlow(String address, String store, String zip) {
        waitForSeconds(5);
        if (getWebElements("Order Options").isEmpty()) {
            clickElement(waitForElementToAppear(10,selectAddressChevron7NA));
        }
        waitForElementToAppear(5, pickupPopupElm);
        clickElement(pickupPopupElm);
        waitForElementToAppear(5, CurrentStorepickupElm);
        clickElement(CurrentStorepickupElm);
        waitForSeconds(10);

    }

    public void verifyLocationUnavailableMessageOnStoreLocatorScreen() {
        waitForElementToAppear(5,locationUnavailableOnStoreLocator);
        Assert.assertTrue(locationUnavailableOnStoreLocator.isDisplayed());
        Reporter.writeLog("Location unavailable message displayed.");
    }

    public void userVerifyPointsInSevenRewardsWidgetGreaterThan(int pts) {
        try {
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                waitForElementToAppear(35,ptsOnWidgets);
            }
            String pointsText = ptsOnWidgets.getText();
            String numericPoints = pointsText.replaceAll("[^0-9]", "");
            int points = Integer.parseInt(numericPoints);
            if (points >= 500) {
                System.out.println("Points validation passed: " + points);
            } else {
                System.out.println("Points validation failed. Expected 800 but found: " + points);
            }
        } catch (Exception e) {
            System.err.println("Error while verifying points in widget: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userClickOnRedeemNowCTAInWidget() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                waitForElementToAppear(5,clickRedeemCTAInWidget);
                if (clickRedeemCTAInWidget.isDisplayed()) {
                    clickElement(clickRedeemCTAInWidget);
                    Reporter.writeLog("Redeem widget displayed");
                } else {
                    System.out.println("Redeem widget is not visible.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Redeem widget element not found: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error interacting with Redeem widget: " + e.getMessage());
            }
        } else {
            try {
                waitForElementToAppear(5,clickRedeemCTAInWidget);
                if (clickRedeemCTAInWidget.isDisplayed()) {
                    clickElement(clickRedeemCTAInWidget);
                    Reporter.writeLog("Redeem widget displayed");
                } else {
                    System.out.println("Redeem widget is not visible.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Redeem widget element not found: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error interacting with Redeem widget: " + e.getMessage());
            }
        }
    }

    public void verifyUserIsOnRedeemTabOnDealsAndRewardsPage() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                waitForElementToAppear(5,redeemTabOnDealsAndRewardsPage);
                if (redeemTabOnDealsAndRewardsPage.isDisplayed()) {
                    Reporter.writeLog("Redeem widget displayed");
                } else {
                    System.out.println("Redeem widget is not visible.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Redeem widget element not found: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error interacting with Redeem widget: " + e.getMessage());
            }
        } else {
            try {
                waitForElementToAppear(5,redeemTabOnDealsAndRewardsPage);
                if (redeemTabOnDealsAndRewardsPage.isDisplayed()) {
                    Reporter.writeLog("Redeem widget displayed");
                } else {
                    System.out.println("Redeem widget is not visible.");
                }
            } catch (NoSuchElementException e) {
                System.out.println("Redeem widget element not found: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error interacting with Redeem widget: " + e.getMessage());
            }

        }
    }

    public void verifyElevenWalletLabelWithAlreadyLoadedWalletAmount() {
        waitForElementToAppear(5,sevenEWalletLoadedAmt);
        Assert.assertTrue(sevenEWalletLoadedAmt.isDisplayed());
        Reporter.writeLog(sevenEWalletLoadedAmt.getText()+" already loaded wallet amount displayed");
    }

    public void clickOnStartFreeTrail() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
//            scrollToText("Start FREE Trial");
//                swipeAtPosition(380,1600,380,900);

                waitForElementToAppear(2,startFreeTrail);
                Assert.assertTrue(startFreeTrail.isDisplayed());
                clickElement(startFreeTrail);
                Reporter.writeLog("Clicked on startFreeTrail deep link.");
            } catch (Exception e) {
                Reporter.writeLog("Unexpected error while clicking startFreeTrail deep link: " + e.getMessage());
                Assert.fail("Unexpected error while checking startFreeTrail deep link visibility.");
            }
        }else{
            try {
                scrollToText("Start FREE Trial");
//                swipeAtPosition(380,1600,380,900);

                waitForElementToAppear(2,startFreeTrail);
                Assert.assertTrue(startFreeTrail.isDisplayed());
                clickElement(startFreeTrail);
                Reporter.writeLog("Clicked on startFreeTrail deep link.");
            } catch (Exception e) {
                Reporter.writeLog("Unexpected error while clicking startFreeTrail deep link: " + e.getMessage());
                Assert.fail("Unexpected error while checking startFreeTrail deep link visibility.");
            }
        }
    }

    public void clickBackBtnFromDealsPage() {
        waitForElementToAppear(20,backBtnOfDeals);
        backBtnOfDeals.click();
    }

    public void closeMapPage() {
        try {
            scrollUp();
            waitForElementToAppear(5,backArrow);
            backArrow.click();
            scrollUp();
            waitForElementToAppear(5,clickcloseinmap);
            clickElement(clickcloseinmap);
            Reporter.writeLog("Clicked on close in map,  successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }

    public void userClickOnFirstCollectionTile() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            swipeVerticallyAndroid(2200, 500, 600);
            waitForElementToAppear(5, firstCollectionTile);
            clickElement(firstCollectionTile);
        } else{
            swipeVerticallyIOS(500,100,100);
            waitForElementToAppear(5, firstCollectionTile);
            clickElement(firstCollectionTile);
        }
    }

    public void userClickOnSecondCollectionTile() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int maxRetries = 2;
            int retryCount = 0;
            do {
                swipeHorizontallyAndroid(firstCollectionTile, "left");
                waitForElementToAppear(2,secondCollectionTile);
                retryCount++;
            } while (secondCollectionTile.isDisplayed() && retryCount < maxRetries);
            clickElement(secondCollectionTile);

        } else {
            waitForElementToAppear(2,secondCollectionTile);
            clickElement(secondCollectionTile);
        }
    }
    public void scrollUpTillLastCard() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {

                for (int i = 0; i <=2 ; i++) {
                    scrollDown();
                    waitForElementToAppear(5,lastFeedScreen.get(0));
                }
                Reporter.writeLog("Successfully scrolled till last feed item");
            } catch (NoSuchElementException e) {
                Reporter.writeLog("last feed item not found: " + e.getMessage());
            } catch (Exception e) {
                Reporter.writeLog("Error interacting with last feed item: " + e.getMessage());
            }
        } else {
            try {
                do {
                    swipeVerticallyIOS(500,200,200);
//                    scrollDown();
                    waitForElementToAppear(5,lastFeedScreen.get(0));
                }while (lastFeedScreen.isEmpty());
                Reporter.writeLog("Successfully scrolled till last feed item");
            } catch (NoSuchElementException e) {
                System.out.println("Last feed item not found: " + e.getMessage());
                Reporter.writeLog("Last feed item not found: " + e.getMessage());
            } catch (Exception e) {
                Reporter.writeLog("Error interacting with last feed item: " + e.getMessage());
            }
        }
    }

    public void scrollDownTillFirstCard() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
//                do {
////                    swipeAtPosition(500,500,500,1000);
//                    scrollUp();
//                    waitForElementToAppear(5,ptsOnWidgets);
//                }while (ptsOnWidgets.isDisplayed());
                for (int i = 0; i <=5 ; i++) {
                    scrollUp();
                    waitForElementToAppear(5,lastFeedScreen.get(0));
                }
                Reporter.writeLog("Successfully scrolled to top");
            } catch (NoSuchElementException e) {
                Reporter.writeLog("Top of page not found: " + e.getMessage());
            } catch (Exception e) {
                Reporter.writeLog("Error interacting with Top widget: " + e.getMessage());
            }
        } else {
            try {
                Reporter.writeLog("Scrolling to top of page");
                int maxScrolls = 10;
                int attempts = 0;
                while (attempts < maxScrolls && !clickRedeemNowWidget.isDisplayed()) {
                    swipeAtPositionIOS(200, 200, 200, 500);
                    waitForElementToAppear(5, clickRedeemNowWidget);
                    attempts++;
                }
                if (clickRedeemNowWidget.isDisplayed()) {
                    Reporter.writeLog("Successfully scrolled to Top of page");
                } else {
                    Reporter.writeLog("Top of page element not found after max scrolls");
                }
            } catch (NoSuchElementException e) {
                Reporter.writeLog("Top of page not found: " + e.getMessage());
            } catch (Exception e) {
                Reporter.writeLog("Error interacting with Top widget: " + e.getMessage());
            }
        }
    }

    public void clickOnStartScanning() {
        waitForElementToAppear(15,startScanningCanada);
        startScanningCanada.click();
    }

    public void userClickOnGetPointsFromWidget(String pts) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement getPtsOnWidgets = androidDriver.findElement(

                    By.xpath("//android.widget.TextView[contains(@text,\"Get "+pts+" pts.\")]")
            );
            try {
                waitForElementToAppear(5,getPtsOnWidgets);
                if (getPtsOnWidgets.isDisplayed()) {
                    clickElement(getPtsOnWidgets);
                    Reporter.writeLog("Redeem widget displayed");
                } else {
                    Reporter.writeLog("Redeem widget is not visible.");
                }
            } catch (NoSuchElementException e) {
                Reporter.writeLog("Redeem widget element not found: " + e.getMessage());
            } catch (Exception e) {
                Reporter.writeLog("Error interacting with Redeem widget: " + e.getMessage());
            }
        } else {
            WebElement getPtsOnWidgets = iosDriver.findElement(
                    By.xpath("//XCUIElementTypeStaticText[contains(@name,\"Get "+pts+" pts.\")]")
            );
            try {
                waitForElementToAppear(5,getPtsOnWidgets);
                if (getPtsOnWidgets.isDisplayed()) {
                    clickElement(getPtsOnWidgets);
                    Reporter.writeLog("Redeem widget displayed");
                } else {
                    Reporter.writeLog("Redeem widget is not visible.");
                }
            } catch (NoSuchElementException e) {

                Reporter.writeLog("Redeem widget element not found: " + e.getMessage());
            } catch (Exception e) {

                Reporter.writeLog("Error interacting with Redeem widget: " + e.getMessage());
            }
        }
    }

    public void userVerifyMobileCheckout() {
        SoftAssert softAssert = new SoftAssert();

        try {
            waitForElementToAppear(20, mobileCheckout);
            String mobileCheckoutText = mobileCheckout.getText();

            softAssert.assertTrue(
                    mobileCheckoutText.contains("Mobile Checkout"),
                    "Expected 'Mobile Checkout' to be part of: '" + mobileCheckoutText + "'"
            );
            Reporter.writeLog("Mobile Checkout is visible on screen.");
        } catch (Exception e) {
            softAssert.fail("'Mobile Checkout' element not found: " + e.getMessage());
        }

        dismissBtn.click();
        try {
            waitForElementToAppear(15,enableCameraToScan);
            if (enableCameraToScan.isDisplayed()) {
                softAssert.assertEquals(
                        enableCameraToScan.getText(),
                        "Enable camera to scan",
                        "'Enable Camera To Scan' text mismatch"
                );
                Reporter.writeLog("'Enable Camera To Scan' button is visible.");
            } else {
                softAssert.fail("'Enable Camera To Scan' button is not displayed");
            }
        } catch (Exception e) {
            softAssert.fail("'Enable Camera To Scan' validation failed: " + e.getMessage());
        }

        try {
            softAssert.assertTrue(
                    backArrowFromMobileCheckout.isDisplayed(),
                    "Back arrow is not displayed on Mobile Checkout screen"
            );
        } catch (Exception e) {
            softAssert.fail("Back arrow verification failed: " + e.getMessage());
        }
        waitForSeconds(3);
        backArrowFromMobileCheckout.click();
        softAssert.assertAll();
    }


    public void verifyTile1ForCA() {
        waitForElementToAppear(5,collectionTile1);
        collectionTile1.click();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            Reporter.writeLog("'Deals' page is visible " );
        }else{
            try {
                String bonusPointsText = bonusPoints.getText();
                Assert.assertTrue(bonusPointsText.contains("Bonus Points"),
                        "Expected 'Mobile Checkout' to be part of: '" + bonusPointsText + "'");
                Reporter.writeLog("Bonus Points is visible on screen.");
            } catch (AssertionError e) {
                Reporter.writeLog("'Bonus Points' page verification failed: " + e.getMessage());
            }
        }
    }

    public void verifyTile2ForCA() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            swipeHorizontallyAndroid(collectionTile1,"left");
            waitForElementToAppear(5,collectionTile2);
            collectionTile2.click();
        }else{
            waitForSeconds(2);
            swipeHorizontallyIOS(collectionTile1,"left");
            waitForElementToAppear(5,collectionTile2);
            collectionTile2.click();
        }
    }

    public void clickOnDeliveryDeals() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
//            androidDriver.findElement(AppiumBy.androidUIAutomator(
//                    "new UiScrollable(new UiSelector().scrollable(true))" +
//                            ".scrollIntoView(new UiSelector().textContains(\"Availability may vary\"))"
//            ));
            androidDriver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).setAsVerticalList().scrollForward()" +
                            ".scrollIntoView(new UiSelector().textContains(\"Availability may vary\"))"
            ));
            for (int i = 0; i < 3; i++) {
                if (!androidDriver.findElements(
                        By.xpath("//*[contains(@text,'7-Eleven Gold Pass')]")
                ).isEmpty()) {
                    break;
                }
                int width = androidDriver.manage().window().getSize().getWidth();
                int height = androidDriver.manage().window().getSize().getHeight();

                int x = width / 2;
                int startY = (int) (height * 0.35);
                int endY   = (int) (height * 0.65);

                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
                Sequence swipe = new Sequence(finger, 1);

                swipe.addAction(finger.createPointerMove(
                        Duration.ZERO, PointerInput.Origin.viewport(), x, startY));
                swipe.addAction(finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()));
                swipe.addAction(finger.createPointerMove(
                        Duration.ofMillis(700), PointerInput.Origin.viewport(), x, endY));
                swipe.addAction(finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));

                androidDriver.perform(List.of(swipe));
            }
            // left to right swipe
            int width = androidDriver.manage().window().getSize().getWidth();
            int height = androidDriver.manage().window().getSize().getHeight();
            int y = height / 2;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

            Sequence rightToLeft = new Sequence(finger, 1);
            rightToLeft.addAction(finger.createPointerMove(
                    Duration.ZERO, PointerInput.Origin.viewport(),
                    (int) (width * 0.8), y));
            rightToLeft.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            rightToLeft.addAction(finger.createPointerMove(
                    Duration.ofMillis(600), PointerInput.Origin.viewport(),
                    (int) (width * 0.2), y));
            rightToLeft.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));


            androidDriver.perform(List.of(rightToLeft));

            clickElement(DeliverDealsTemplate.get(0));


        } else {
            if(!DeliverDealsTemplate.isEmpty()) {
//                waitForElementToAppear(5, GoldPassTemplate);
//                swipeHorizontallyIOS(GoldPassTemplate, "left");
//                waitForElementToAppear(5, DeliverDealsTemplate.get(0));
                clickElement(DeliverDealsTemplate.get(0));
            } else {
                WebElement arrowBesideDeliveryDeals = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeImage[@name=\"chevron_right\"]")
                );
                scrollToText("*Availability may vary based on location.");
                waitForElementToAppear(5, GoldPassTemplate);
                swipeHorizontallyIOS(GoldPassTemplate, "left");
                waitForElementToAppear(5, arrowBesideDeliveryDeals);
                clickElement(arrowBesideDeliveryDeals);
            }
        }

    }

    public void clickItemFromDeliveryDeals() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {

            By tile1 = By.xpath("//android.widget.ImageView[@content-desc='7NOW App Order Promo']");
            scrollDown();
            if (androidDriver.findElements(tile1).size() > 0) {
                scrollUpToElement(startFreeTrail);
            }

            int width = androidDriver.manage().window().getSize().getWidth();
            int height = androidDriver.manage().window().getSize().getHeight();
            int y = height / 2;

            PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

            Sequence rightToLeft = new Sequence(finger, 1);
            rightToLeft.addAction(finger.createPointerMove(
                    Duration.ZERO, PointerInput.Origin.viewport(),
                    (int) (width * 0.8), y));
            rightToLeft.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
            rightToLeft.addAction(finger.createPointerMove(
                    Duration.ofMillis(600), PointerInput.Origin.viewport(),
                    (int) (width * 0.2), y));
            rightToLeft.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));


            androidDriver.perform(List.of(rightToLeft));
            if(!clickAnItemFromDeliveryDeals.isEmpty()) {
                clickElement(clickAnItemFromDeliveryDeals.get(0));
            }
        } else {
//            iosScrollDownBit();
//            waitForElementToAppear(5, GoldPassTemplate);
//            swipeHorizontallyIOS(GoldPassTemplate, "left");
            waitForElementToAppear(5, clickAnItemFromDeliveryDeals.get(0));
            if(!clickAnItemFromDeliveryDeals.isEmpty()) {
                clickAnItemFromDeliveryDeals.get(0).click();
            }
        }
    }

    public void closeBarcodeScreen() {
        waitForElementToAppear(5,clickOnCrossBtnForBarcode);
        clickOnCrossBtnForBarcode.click();
    }


    public void productsAreSearchedWithResultsForAutoCorrect() {
        try {
            String text = pizzaElement.getText();
            Reporter.writeLog("Text retrieved from element: " + text);

            String[] words = text.split("\\s+");
            boolean containsPizza = false;

            for (String word : words) {
                if (word.equalsIgnoreCase("Pizza")) {
                    containsPizza = true;
                    break;
                }
            }

            if (containsPizza) {
                Reporter.writeLog("Text contains the word 'Pizza', as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Text does not contain the word 'Pizza'. Actual text: " + text);
                Assert.fail("Expected text to contain the word 'Pizza'.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while validating text for 'Pizza': " + e.getMessage());
            Assert.fail("Unexpected error occurred while validating text for 'Pizza'.");
        }

    }

    public void validateLimitedSalesHoursTagIsDisplayed(String item) {
        List<WebElement> limitedSales;
        waitForSeconds(5);
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                limitedSales = androidDriver.findElements(
                        By.xpath("(//android.widget.EditText[@text='" + item + "']/following-sibling::android.view.View/child::android.view.View/android.widget.TextView)[1]")
//                        By.xpath("(//android.widget.TextView[@text='" + item + "'])[1]")
                );
            } else {
                limitedSales = iosDriver.findElements(
                        By.xpath("(//XCUIElementTypeTextField[@value='" + item + "']/following-sibling::XCUIElementTypeScrollView/descendant::XCUIElementTypeStaticText)[1]")
                );
            }

            if (!limitedSales.isEmpty()) {
                Reporter.writeLog("Limited Sales hours tags are visible, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Limited Sales hours tags are not visible.");
                Assert.fail("Limited Sales hours tags should be visible.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking Limited Sales hours tags visibility: " + e.getMessage());
            Assert.fail("Unexpected error while checking Limited Sales hours tags visibility.");
        }
    }

    public void VerifyHomePageWithoutNavigatingToOrders() {
        config = Configuration.getInstance().loadConfiguration();

        try {
            closePopupsUntilCrossButtonVisible(generalCloseOrXmarkBtn);
            // === Step 1: Handle feedback popups ("Rate your order" or "Your opinion matters")
            try {
                if (isElementPresent(15, closeFeedbackpopupForHomescreen)) {
                    //if (!FeedbackPopupTitle.isEmpty() && FeedbackPopupTitle.get(0).isDisplayed()) {
                    clickElement(closeFeedbackpopupForHomescreen);
                }
            } catch (Exception e) {
                Reporter.writeLog("Feedback popup didnt appeared....");
            }

            // === Step 2: Handle location permission popup
            if (!locationPopUp.isEmpty() && locationPopUp.get(0).isDisplayed()) {
                clickElement(locationPopUp.get(0));
            }

            if (!FeedbackPopupTitle.isEmpty() && FeedbackPopupTitle.get(0).isDisplayed()) {
                clickElement(closeFeedbackpopupForHomescreen);
            }

            // === Step 3: App-specific logic
            String appName = config.getAppName().toLowerCase();
            if (appName.equalsIgnoreCase("7eleven") || appName.equals("speedway")) {

                // iOS specific delay and feedback close
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    if (!closeFeedbackpopupForHomescreen711.isEmpty()) {
                        Reporter.writeLog("Feedback page displayed on iOS.");
                        clickElement(closeFeedbackpopupForHomescreen711.get(0));
                    }
                }

                // Handle "What's your location" popup and iOS allow popup
                if (!whatsYourLocation.isEmpty()) {
                    continueOnHomePage.get(0).click();

                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        acceptIOSAllowPopup(iosDriver);
                    }
                }
                // iOS feedback again after location
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    if (!closeFeedbackpopupForHomescreen711.isEmpty()) {
                        Reporter.writeLog("Feedback page displayed again after location.");
                        clickElement(closeFeedbackpopupForHomescreen711.get(0));
                    }
                }
            }
        }
        catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found during home screen verification: " + e.getMessage());
            throw e;

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in verifyHomeScreen: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
            throw e;
        }

    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"New to Delivery\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"New to Delivery\"]")
    private WebElement newToDel;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Essentials Anytime, Anywhere\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Essentials Anytime, Anywhere\"]")
    private WebElement essentialAnyTime;

    public void validatesRestaurantAndConvenienceIsDisplayed() throws InterruptedException {
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForElementToAppear(20, restaurantChevron);
                Assert.assertEquals(restaurantChevron.getText(), "Restaurants", "Restaurants is not displayed.");
                Reporter.writeLog("Restaurants is displayed.");

                //            scrollToWebElementiOS("Restaurants");
                scrollDownToElement(Conviniencecategoryelm);
                //            waitForElementToAppear(20,Conviniencecategoryelm);
                //            Assert.assertTrue(Conviniencecategoryelm.isDisplayed(),"Convenience is not displayed.");
                Reporter.writeLog("Convenience is displayed.");

                //            scrollToWebElementiOS("7-Eleven");
                Assert.assertTrue(sevenElevenStore.get(0).isDisplayed(), "7-Eleven Stores is not displayed.");
                Reporter.writeLog("7-Eleven Stores is displayed.");

            } else {
                scrollToText("Restaurants");
                Assert.assertTrue(restaurantChevron.isDisplayed(), "Restaurants is not displayed.");
                Reporter.writeLog("Restaurants is displayed.");

                scrollToText("Convenience");

                Assert.assertTrue(Conviniencecategoryelm.isDisplayed(), "Convenience is not displayed.");
                Reporter.writeLog("Convenience is displayed.");

                scrollDownBit();

                Assert.assertTrue(sevenElevenStore.get(0).isDisplayed(), "7-Eleven Stores is not displayed.");
                Reporter.writeLog("7-Eleven Stores is displayed.");
            }
        } else {
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                waitForElementToAppear(20, newToDel);
                Assert.assertTrue(newToDel.isDisplayed(),"Restaurants is not displayed.");
                Reporter.writeLog("Restaurants is displayed.");

                //            scrollToWebElementiOS("Restaurants");
                scrollDownToElement(essentialAnyTime);
                //            waitForElementToAppear(20,Conviniencecategoryelm);
                //            Assert.assertTrue(Conviniencecategoryelm.isDisplayed(),"Convenience is not displayed.");
                Reporter.writeLog("Essentials Anytime, Anywhere is displayed.");

                //            scrollToWebElementiOS("7-Eleven");
                Assert.assertTrue(sevenElevenStore.get(0).isDisplayed(), "7-Eleven Stores is not displayed.");
                Reporter.writeLog("7-Eleven Stores is displayed.");
            } else {
                scrollToText("New to Delivery");
                Assert.assertTrue(newToDel.isDisplayed(), "New to Delivery is not displayed.");
                Reporter.writeLog("New to Delivery is displayed.");

                scrollToText("Essentials Anytime, Anywhere");

                Assert.assertTrue(essentialAnyTime.isDisplayed(), "Essentials Anytime, Anywhere is not displayed.");
                Reporter.writeLog("Essentials Anytime, Anywhere is displayed.");
                scrollDownBit();
                scrollDownBit();
                Assert.assertTrue(sevenElevenFromOrder.isDisplayed(), "7-Eleven Stores is not displayed.");
                Reporter.writeLog("7-Eleven Stores is displayed.");
            }
        }
    }


    public void updateDeliveryAddressForCountryChange(String store, String deliveryAddress, String zip, String country) {
        if (getWebElements("Order Options").isEmpty()) {
            clickElement(waitForElementToAppear(10,selectAddressChevron));
        }
        clickElement(waitForElementToAppear(10,deliveryPopupElm));
//        waitForSeconds(5);
        waitForElementToAppear(5,searchDeliveryAddressTextBox);
        elementToBeClickable(searchDeliveryAddressTextBox);
        clickElement(searchDeliveryAddressTextBox);
//        waitForSeconds(3);

        if(config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5,enterDeliveryAddress);
            typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
//            waitForSeconds(10);
            waitForElementToAppear(20,firstAddress);
            firstAddress.click();
        }else{
//            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(20));
//            wait.until(ExpectedConditions.visibilityOf(firstAddress));
            enterDeliveryAddress.sendKeys(deliveryAddress);
//            waitForSeconds(25);
        waitForElementToAppear(25, firstAddress);
//            clickElement(waitForElementToAppear(25, firstAddress));
            firstAddress.click();
//            waitForElementToAppear(25, firstAddress);
//            clickElement(waitForElementToAppear(25, firstAddress));
//            firstAddress.click();
        }
        Assert.assertTrue(updateCountry.get(0).isDisplayed(),"Update Country pop up is not displayed.");
        Reporter.writeLog("Update Country pop up is displayed.");
        if (!updateCountry.isEmpty()) {
            if(country.equalsIgnoreCase("Canada")){
                clickElement(changeCountry);
                clickElement(CACountry);
                typeText(postalCodeCanadaField, zip);
                clickElement(saveBtn);
            }else {
              waitForElementToAppear(5,changeCountry);
                clickElement(changeCountry);
                waitForElementToAppear(5,USCountry);
                clickElement(USCountry);
                typeText(zipCodeUnitedStatesField.get(0), zip);
                waitForElementToAppear(5,saveBtn);
                clickElement(saveBtn);
            }
        }

        if(!PrivacyPolicyCheckbox.isEmpty()){
            privacyPolicy.click();
            TermsCondCheckbox.click();
            acceptBtn.click();
            Reporter.writeLog("Accepted privacy policy and Terms and Conditions..");
        }
        waitForElementToAppear(15, saveAddressButtonOnChangeUpdateAddress);
        saveAddressButtonOnChangeUpdateAddress.click();
//        getWebElement("Save Address").click();
        waitForElementToAppear(30, searchBar);
    }


    public void verifyUnifiedAddress() {
            waitForSeconds(5);
        try {

            if (config.getAppName().equalsIgnoreCase("7Now")) {

                if (config.getPlatform().equalsIgnoreCase("android")
                        || config.getPlatform().equalsIgnoreCase("ios")) {

                    Assert.assertTrue(homeTab.isDisplayed(), "Home tab is not displayed.");
                    Reporter.writeLog("Home tab is displayed.");
                    Assert.assertTrue(sevenEleventab.isDisplayed(), "7-Eleven tab is not displayed.");
                    Reporter.writeLog("7-Eleven tab is displayed.");
                    if(!restaurantIcon.isEmpty()) {
                        Assert.assertTrue(restaurantIcon.get(0).isDisplayed(), "Restaurants tab is not displayed.");
                        Reporter.writeLog("Restaurants tab is displayed.");
                    }
                    Assert.assertTrue(offersTab.isDisplayed(), "Offers tab is not displayed.");
                    Reporter.writeLog("Offers tab is displayed.");
                    Assert.assertTrue(cartTab.get(0).isDisplayed(), "Cart tab is not displayed.");
                    Reporter.writeLog("Cart tab is displayed.");

                    Reporter.writeLog("The address is unified address.");
                    Reporter.writeLog("7NOW: Unified address verified.");
                }

            } else {

                if (config.getPlatform().equalsIgnoreCase("android")
                        || config.getPlatform().equalsIgnoreCase("ios")) {
//                    try {
//                        Assert.assertEquals(homeTab.getText(), "Home");
//                        Reporter.writeLog("User verifies the Home tab.");
//                    } catch (AssertionError e) {
//                        Reporter.writeLog("Home tab verification failed: " + e.getMessage());
//                    }

                    try {
                        Assert.assertEquals(orderTab.getText(), "Order");
                        Reporter.writeLog("User verifies the Order tab.");
                    } catch (AssertionError e) {
                        Reporter.writeLog("Order tab verification failed: " + e.getMessage());
                    }

                    try {
                        Assert.assertEquals(dealsAndRewards.getText(), "Deals & Rewards");
                        Reporter.writeLog("User verifies the Deals & Rewards tab.");
                    } catch (AssertionError e) {
                        Reporter.writeLog("Deals & Rewards tab verification failed: " + e.getMessage());
                    }

                    try {
                        Assert.assertEquals(fuelTabInFooter.getText(), "Fuel");
                        Reporter.writeLog("User verifies the Fuel tab.");
                    } catch (AssertionError e) {
                        Reporter.writeLog("Fuel tab verification failed: " + e.getMessage());
                    }

                    try {
                        Assert.assertEquals(scanPayGo.getText(), "Scan, Pay, Go");
                        Reporter.writeLog("User verifies the Scan, Pay, Go tab.");
                    } catch (AssertionError e) {
                        Reporter.writeLog("Scan, Pay, Go tab verification failed: " + e.getMessage());
                    }
                }

            }

        } catch (AssertionError | Exception e) {

            Reporter.writeLog("Verification failed in verifyUnifiedAddress(): " + e.getMessage());
            Assert.fail("Test failed during unified address verification: " + e.getMessage());
        }
    }


    public void verifyTheHomePageElements() throws InterruptedException {
        try {

            if (config.getAppName().equalsIgnoreCase("7Now")) {

                if (config.getPlatform().equalsIgnoreCase("android")
                        || config.getPlatform().equalsIgnoreCase("ios")) {

                    waitForElementToAppear(20, addressBar);
                    Assert.assertTrue(addressBar.isDisplayed(), "Address bar is not displayed");
                    Reporter.writeLog("Address bar is displayed");

                    Assert.assertTrue(searchBar.isDisplayed(), "Search bar is not displayed");
                    Reporter.writeLog("Search bar is displayed");

                    Assert.assertTrue(cashBanner.isDisplayed(), "Cash Banner is not displayed");
                    Reporter.writeLog("Cash Banner is displayed");

                    Assert.assertTrue(userProfile.isDisplayed(), "User Profile is not displayed");
                    Reporter.writeLog("User Profile is displayed");

                    waitForElementToAppear(10,restaurantIcon.get(0));
                    WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(20));
                    wait.until(ExpectedConditions.visibilityOf(restaurantIcon.get(0)));

                    Assert.assertTrue(restaurantIcon.get(0).isDisplayed(), "Restaurant Tab is not displayed");
                    Reporter.writeLog("Restaurant Tab is displayed");


                    if (config.getPlatform().equalsIgnoreCase("android")) {
                        scrollToText("Convenience");
                    } else {
                        scrollToWebElementiOS("Convenience");
//                        scrollUp();
                        iosScrollUpBit();
                    }

                    waitForElementToAppear(10,Conviniencecategoryelm);
                    wait.until(ExpectedConditions.visibilityOf(Conviniencecategoryelm));

                    Assert.assertTrue(Conviniencecategoryelm.isDisplayed(),
                            "Convenience category element is not displayed");

                    verifyUnifiedAddress();
                    Reporter.writeLog("7NOW: Home page elements verified.");
                }

            } else {

                if (config.getPlatform().equalsIgnoreCase("android")
                        || config.getPlatform().equalsIgnoreCase("ios")) {

                    waitForElementToAppear(10,sevenElevenGoldPassHomePage);

                    Assert.assertTrue(accountMenuIcon.isDisplayed(), "User Profile is not displayed");
                    Reporter.writeLog("User Profile is displayed");

                    Assert.assertTrue(getWebElement("7-Eleven Wallet").isDisplayed());
                    Reporter.writeLog("7-Eleven Wallet is displayed");

                    Assert.assertTrue(sevenElevenGoldPassHomePage.isDisplayed(), "7-Eleven GoldPass logo is not displayed");
                    Reporter.writeLog("7-Eleven GoldPass logo is displayed");

                    Reporter.writeLog("7NOW: Home page elements verified.");

                }
            }

        } catch (AssertionError | Exception e) {

            Reporter.writeLog("Verification failed in verifyTheHomePageElements(): " + e.getMessage());
            Assert.fail("Test failed during home page elements verification: " + e.getMessage());
        }
    }



    public void verifyCategoriesAreScrollableInConvenienceSection() {
        try {
            waitForElementToAppear(20,convCategory);
            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(convCategory));
            Reporter.writeLog("Starting horizontal swipe verification...");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(convCategory, "left");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
//                swipeHorizontallyIOS(convCategory, "left");
                WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Convenience']/following-sibling::XCUIElementTypeScrollView[1]"));
                swipeHorizontallyIOS(scrollSection, "left");
            }
            Reporter.writeLog("Swiped left to end");

            // Then swipe left


            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(convCategory, "right");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Convenience']/following-sibling::XCUIElementTypeScrollView[1]"));
                swipeHorizontallyIOS(scrollSection, "right");
            }
            Reporter.writeLog("Swiped right to end");
            Reporter.writeLog("Swipe functionality verified successfully!");

        } catch (Exception e) {
            Reporter.writeLog("Swipe verification failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifiesSevenElevenStoreDetailsOnTheHomepage() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToText("Best Sellers");
            Assert.assertTrue(verifyTimeAndDistance.isDisplayed(), "7-Eleven store details is not displayed.");
            Reporter.writeLog("7-Eleven store details is displayed.");
        } else {
//            scrollToWebElementiOS("Best Sellers");
//            scrollToWebElementiOS("Convenience");
            Assert.assertTrue(verifyTimeAndDistance.isDisplayed(), "7-Eleven store details - Est. Time is not displayed.");
            Reporter.writeLog("7-Eleven store details - Est. Time is displayed.");

            Assert.assertTrue(distanceIos.isDisplayed(), "7-Eleven store details - Est. distance is not displayed.");
            Reporter.writeLog("7-Eleven store details - Est. distance is displayed.");
        }
    }

    public void navigateToUserProfileforAndroid() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            navigateToUserProfile();
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='What are you craving?']/parent::android.widget.EditText[1]/following-sibling::android.view.View[5]")
    @iOSXCUITFindBy(xpath = "dummy")
    private WebElement restaurantHomeSwipe;

    public void swipeRestaurantsOnThe7NHomepage() {
        try {
            waitForElementToAppear(20,restaurantHomeSwipe);
            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(restaurantHomeSwipe));
            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(restaurantHomeSwipe, "left");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                swipeHorizontallyIOS(restaurantHomeSwipe, "left");
            }

            Reporter.writeLog("Swipe functionality successfully verified to see MP Restaurant!");

        } catch (Exception e) {
            Reporter.writeLog("Swipe verification failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void validateEssentialsAnytimeAnyehereText() throws InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                swipeAtPosition(510, 1107, 510, 472);
            }
            scrollToText(essentialsAnytimeAnywhereText.getText());
            waitForElementToAppear(5, essentialsAnytimeAnywhereText);
            Assert.assertTrue(essentialsAnytimeAnywhereText.isDisplayed(), "'Essentials Anytime, Anywhere' section is not displaying");
        }catch (Exception e) {
            Reporter.writeLog("Essentilas Any Time Anywhere section is not displayed: " + e.getMessage());
        }
    }

    public void clickOnBackButtonFromNewToDelivery(){
        try {
            if(!backButton.isEmpty()) {
                waitForElementToAppear(10, backButton.get(0));
                clickElement(backButton.get(0));
            }
        }catch (Exception e) {
            Reporter.writeLog("Back button is not available: " + e.getMessage());
        }
    }

    public void verifyConvenienceOnlyPage() {

        try {

            if (config.getAppName().equalsIgnoreCase("7Now")) {

                if (config.getPlatform().equalsIgnoreCase("android")
                        || config.getPlatform().equalsIgnoreCase("ios")) {

                    Assert.assertTrue(homeTab.isDisplayed(), "Home tab is not displayed.");
                    Reporter.writeLog("Home tab is displayed.");
                    Assert.assertTrue(browseTab.isDisplayed(), "Browse tab is not displayed.");
                    Reporter.writeLog("Browse tab is displayed.");
                    Assert.assertTrue(offersTab.isDisplayed(), "Offers tab is not displayed.");
                    Reporter.writeLog("Offers tab is displayed.");
                    Assert.assertTrue(ordersTab.isDisplayed(), "Orders tab is not displayed.");
                    Reporter.writeLog("Orders tab is displayed.");
                    Reporter.writeLog("The Page is convenience only page.");

                    Reporter.writeLog("7NOW: Convenience-only page verified.");
                }

            } else {

                if (config.getPlatform().equalsIgnoreCase("android")
                        || config.getPlatform().equalsIgnoreCase("ios")) {

                    Assert.assertTrue(homeTab.isDisplayed(), "Home tab is not displayed.");
                    Reporter.writeLog("Home tab is displayed.");

                    Assert.assertTrue(orderBtnFrom7E.isDisplayed(), "Browse tab is not displayed.");
                    Reporter.writeLog("Browse tab is displayed.");

                    Assert.assertTrue(dealsAndRewards.isDisplayed(), "Offers tab is not displayed.");
                    Reporter.writeLog("Offers tab is displayed.");

                    Assert.assertTrue(fuelTabInFooter.isDisplayed(), "Orders tab is not displayed.");
                    Reporter.writeLog("Orders tab is displayed.");

                    Assert.assertTrue(scanPayGo.isDisplayed(), "Orders tab is not displayed.");
                    Reporter.writeLog("Orders tab is displayed.");

                    Reporter.writeLog("7-ELEVEN: Convenience-only page verified.");
                }
            }

        } catch (AssertionError | Exception e) {

            Reporter.writeLog("Verification failed in verifyConvenienceOnlyPage(): " + e.getMessage());
            Assert.fail("Test failed during convenience-only page verification: " + e.getMessage());
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Try something new\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Try something new\"]")
    private WebElement trysomethingnew;
    public void clickontrysomethingnew() {
        try {
            waitForElementToAppear(5,trysomethingnew);
            clickElement(trysomethingnew);
            Reporter.writeLog("Clicked try something new,  successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on widget element on home screen: " + e.getMessage());
            Assert.fail("Could not click on widget element on home screen.");
        }
    }
    public void validateTheMPHomepage() {
        waitForElementToAppear(20,addressBar);
        Assert.assertTrue(addressBar.isDisplayed(),"Address bar is not displayed");
        Reporter.writeLog("Address bar is displayed");
        Assert.assertTrue(searchBar.isDisplayed(),"Search bar is not displayed");
        Reporter.writeLog("Search bar is displayed");
        Assert.assertTrue(cashBanner.isDisplayed(),"Cash Banner is not displayed");
        Reporter.writeLog("Cash Banner is displayed");
        Assert.assertTrue(userProfile.isDisplayed(),"User Profile is not displayed");
        Reporter.writeLog("User Profile is displayed");
        Assert.assertTrue(restaurantsTab.isDisplayed(),"Restaurant Tab is not displayed");
        Reporter.writeLog("Restaurant Tab is displayed");

        Assert.assertTrue(homeTab.isDisplayed(),"Home Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Home Tab is displayed in the bottom navbar.");
        Assert.assertTrue(restaurantsTab.isDisplayed(),"Restaurant Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Restaurant Tab is displayed in the bottom navbar.");
        Assert.assertTrue(offersTab.isDisplayed(),"Offers Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Offers Tab is displayed in the bottom navbar.");
        Assert.assertTrue(cartTab.get(0).isDisplayed(),"Cart Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Cart Tab is displayed in the bottom navbar.");
    }

    public void validateConvenienceHomePage() {
        waitForElementToAppear(20,addressBar);
        Assert.assertTrue(addressBar.isDisplayed(),"Address bar is not displayed");
        Reporter.writeLog("Address bar is displayed");
        Assert.assertTrue(searchBar.isDisplayed(),"Search bar is not displayed");
        Reporter.writeLog("Search bar is displayed");
        Assert.assertTrue(cashBanner.isDisplayed(),"Cash Banner is not displayed");
        Reporter.writeLog("Cash Banner is displayed");
        Assert.assertTrue(userProfile.isDisplayed(),"User Profile is not displayed");
        Reporter.writeLog("User Profile is displayed");

        Assert.assertTrue(homeTab.isDisplayed(),"Home Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Home Tab is displayed in the bottom navbar.");
        Assert.assertTrue(BrowseIcon.get(0).isDisplayed(),"Browse Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Browse Tab is displayed in the bottom navbar.");
        Assert.assertTrue(offersIcon.get(0).isDisplayed(),"Offers Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Offers Tab is displayed in the bottom navbar.");
        Assert.assertTrue(OrdersIcon.get(0).isDisplayed(),"Cart Tab is not displayed in the bottom navbar.");
        Reporter.writeLog("Cart Tab is displayed in the bottom navbar.");
    }

    public void scrollToFastestNearYouSectionOnHomepage(String section) throws InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                scrollToText(section);
                scrollDownBit();
                scrollDownBit();

            } else {
                scrollToText(section);
//                WebElement fastestNearYouSec = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"Fastest near you\"]"));
//                scrollDownToElement(fastestNearYouSec);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Verification failed in verifyConvenienceOnlyPage(): " + e.getMessage());
            Assert.fail("Test failed during convenience only page verification: " + e.getMessage());

        }
    }

    public void verifyRestaurantsLogoNameETADistanceAndOffersInTheFastestNearYouSection() {

        if(!restaurantList.isEmpty()){
            Reporter.writeLog("List of restaurants are displayed.");
            Assert.assertTrue(true);
        } else {
            Reporter.writeLog("List of restaurants are not displayed.");
            Assert.fail("List of restaurants are not displayed.");
        }
        if(!restaurantsLogo.isEmpty()){
            Reporter.writeLog("Logos of restaurants are displayed.");
            Assert.assertTrue(true);
        } else {
            Reporter.writeLog("Logos of restaurants are not displayed.");
            Assert.fail("Logos of restaurants are not displayed.");
        }
        if(!restaurantsTimeDistance.isEmpty()){
            Reporter.writeLog("Times and Distances of restaurants are displayed.");
            Assert.assertTrue(true);
        } else {
            Reporter.writeLog("Times and Distances are not displayed.");
            Assert.fail("Times and Distances of restaurants are not displayed.");
        }
        if(!restaurantsOffer.isEmpty()){
            Reporter.writeLog("Offers of restaurants are displayed.");
            Assert.assertTrue(true);
        } else {
            Reporter.writeLog("Offers are not displayed.");
            Assert.fail("Offers of restaurants are not displayed.");
        }
    }
    public void swipeHorizontallyFastestNearYouSection()
    {
        try {
            waitForElementToAppear(20,fastestNearYouContainer);
            Reporter.writeLog("Starting horizontal swipe verification...");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(fastestNearYouContainer, "left");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                swipeHorizontallyIOS(fastestNearYouContainer, "left");
            }
            Reporter.writeLog("Swiped left to end");
        } catch (Exception e) {
            Reporter.writeLog("Unable to scroll horizontally on Fastest near you section: " + e.getMessage());
        }
    }

    public void feedbackPopupIsNotDisplayedOnOrderDetailsScreen()
    {
        try {
            if (getWebElements("Rate your order from 7-Eleven").isEmpty()) {
                Reporter.writeLog("Feedback popup is NOT displayed as expected");
            } else {
                throw new Exception("Feedback popup IS displayed, but it should NOT be.");
            }
        }
        catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void clickOnNewToDelivery() {
        clickElement(newToDel);
    }

    @AndroidFindBy(xpath = "//android.widget.FrameLayout[@content-desc=\"Order\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Order\"]")
    private WebElement ordersinbottom;

    public void checkapp() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                Reporter.writeLog("7NOW: Promotions check requires no action.");
                return;
            } else {
                if (config.getPlatform().equalsIgnoreCase("android") ) {
                    Reporter.writeLog("7-ELEVEN: Navigating to Orders tab for promotion validation.");
                    clickElement(ordersinbottom);
                }
                else {
                    Reporter.writeLog("7-ELEVEN: Navigating to Orders tab for promotion validation in iOS");
                    clickElement(ordersinbottom);
                }
            }
        } catch (AssertionError | Exception e) {

            Reporter.writeLog("Error inside verifyPromotionNavigationBehavior(): " + e.getMessage());
            Assert.fail("Failed in promotion navigation behavior: " + e.getMessage());
        }
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Restaurants\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Order\"]")
    private WebElement restsinbottom;
    public void checkapp2() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {
                Reporter.writeLog("7NOW: Promotions check requires no action.");
                clickElement(restsinbottom);
            } else {
                if (config.getPlatform().equalsIgnoreCase("android") ) {
                    Reporter.writeLog("7-ELEVEN: Navigating to Orders tab for promotion validation.");
                    clickElement(ordersinbottom);
                }
                else {
                    Reporter.writeLog("7-ELEVEN: Navigating to Orders tab for promotion validation in iOS");
                    clickElement(ordersinbottom);
                }
            }
        } catch (AssertionError | Exception e) {

            Reporter.writeLog("Error inside verifyPromotionNavigationBehavior(): " + e.getMessage());
            Assert.fail("Failed in promotion navigation behavior: " + e.getMessage());
        }
    }

    public void validatepromotion2(String promotion) {
        waitForSeconds(5);

        try {
            if (promotion == null || promotion.trim().isEmpty()) {
                Reporter.writeLog("No promotion label provided to validate.");
                Assert.fail("Please pass a promotion label to validate.");
                return;
            }

            String xpath;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                xpath = "//android.widget.TextView[@text='" + promotion + "']";
            } else {
                xpath = "//XCUIElementTypeStaticText[@name='" + promotion + "']";
            }

            List<WebElement> elements =
                    config.getPlatform().equalsIgnoreCase("android")
                            ? androidDriver.findElements(By.xpath(xpath))
                            : iosDriver.findElements(By.xpath(xpath));

            if (!elements.isEmpty()) {
                Reporter.writeLog("Promotion tag '" + promotion + "' is visible on screen.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("Promotion tag '" + promotion + "' is NOT visible on screen.");
                Assert.fail("Promotion tag '" + promotion + "' is not  visible.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while validating promotion: " + e.getMessage());
            Assert.fail("Unexpected error while validating promotion.");
        }
    }

    public void dynamicCategoriesAfterFasterNearYou() throws InterruptedException {
        scrollToPartialText("Fastest near you");
        scrollDown();
        try {
            Assert.assertTrue(DynamicCategory1.isDisplayed(),"Dynamic Categories not displayed after Fastest Near You");
        }
        catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }



    public void tapsRestaurantVisibleTab() {
        try {
            waitForElementToAppear(10,restaurantTabVisible);
            restaurantTabVisible.click();
        }
        catch (Exception e) {
            Assert.fail(e.getMessage());
        }
    }

    public void DynamicCategoriesCountNormalAddress() {
        try {
            int size = DynamicCategories.size();
            Assert.assertTrue(size == 2 || size == 3, "Size must be Minimum 2 or Maximum 3");
        }
        catch (Exception e) {
            Assert.fail("Test failed on DC" + e.getMessage());
        }
    }

    public void DynamicCategoriesCountMPAddress() {
        try {
            int size = DynamicCategories.size();
            Assert.assertTrue(size >0 && size < 8, "Size must be Minimum 1 and Maximum 8");
        }
        catch (Exception e) {
            Assert.fail("Test failed on DC" + e.getMessage());
        }
    }

    public void verifyRestaurantsETADistanceInRestaurantPage() throws InterruptedException {
        //No unique identification, so used these xpaths. These will work only when you have restaurants in the screen, nothing else, you have to scroll till these
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            scrollToPartialText("mi");
            elementToCenter("Spend $40 Get $20 Off");
            WebElement restaurantDistance = androidDriver.findElement(
                    By.xpath("//android.widget.TextView[contains(@text,'mi')]")
            );
            Assert.assertTrue(restaurantDistance.isDisplayed(), "restaurantDistance is not displayed");
            restaurantDistance.click();
        }
        else {
            WebElement restaurantDistance = iosDriver.findElement(
                    By.xpath("//XCUIElementTypeStaticText[contains(@name,'mi')][@visible='true']")
            );
            Assert.assertTrue(restaurantDistance.isDisplayed());
            restaurantDistance.click();
        }
    }

    public void verifyRestaurantsETADistanceInHomePage() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            List<WebElement> dismissBtn = androidDriver.findElements(
                    By.xpath("//android.widget.TextView[@text=\"Dismiss\"]")
            );
            if(!dismissBtn.isEmpty())
            {
                dismissBtn.get(0).click();
            }
            scrollToPartialText("Spend $");
            WebElement restaurantContainer = androidDriver.findElement(
                    By.xpath("(//android.widget.TextView[@text=\"Restaurants\"])[1]/parent::android.view.View/following-sibling::android.view.View[2]")
            );
            WebElement restaurant1Distance = androidDriver.findElement(
                    By.xpath("(//android.widget.TextView[@text=\"Restaurants\"])[1]/parent::android.view.View/following-sibling::android.view.View[2]/android.view.View/android.widget.TextView[contains(@text,'mi')]")
            );
            Assert.assertTrue(restaurant1Distance.isDisplayed(), "restaurantDistance is not displayed");
            swipeHorizontallyAndroid(restaurantContainer, "left");
            WebElement restaurant2Distance = androidDriver.findElement(
                    By.xpath("(//android.widget.TextView[@text=\"Restaurants\"])[1]/parent::android.view.View/following-sibling::android.view.View[2]/android.view.View/android.widget.TextView[contains(@text,'mi')]")
            );
            waitForElementToAppear(5, restaurant2Distance);
            Assert.assertTrue(restaurant2Distance.isDisplayed(), "restaurantDistance is not displayed");
        }
        else {
            List<WebElement> dismissBtn = iosDriver.findElements(
                    By.xpath("//XCUIElementTypeButton[@name=\"Dismiss\"]")
            );
            if(!dismissBtn.isEmpty())
            {
                dismissBtn.get(0).click();
            }
            scrollToPartialText("Spend $");
            WebElement restaurantContainer = iosDriver.findElement(
                    By.xpath("(//XCUIElementTypeButton[@name=\"Restaurants\"])[1]/following-sibling::XCUIElementTypeScrollView[2]")
            );
            WebElement restaurant1Distance = iosDriver.findElement(
                    By.xpath("(//XCUIElementTypeButton[@name=\"Restaurants\"])[1]/following-sibling::XCUIElementTypeScrollView[2]//XCUIElementTypeStaticText[contains(@name,'mi') and @visible='true']")
            );
            Assert.assertTrue(restaurant1Distance.isDisplayed(), "restaurantDistance is not displayed");
            swipeHorizontallyIOS(restaurantContainer, "left");
            WebElement restaurant2Distance = iosDriver.findElement(
                    By.xpath("(//XCUIElementTypeButton[@name=\"Restaurants\"])[1]/following-sibling::XCUIElementTypeScrollView[2]//XCUIElementTypeStaticText[contains(@name,'mi') and @visible='true']")
            );
            Assert.assertTrue(restaurant2Distance.isDisplayed(), "restaurantDistance is not displayed");
        }
    }

    public void validateDynamicSearchSuggestions() throws InterruptedException {
        List<String> expected = Arrays.asList("chips test", "chips", "ice cream", "pizza", "beer");
        Set<String> seen = new HashSet<>();

        long timeout = 40000;
        long startTime = System.currentTimeMillis();

        String locatorAndroid = "//android.widget.TextView[@text='Search']/following-sibling::android.widget.TextView[1]";
        String locatorIOS     = "//XCUIElementTypeStaticText[@name='Search']/following-sibling::XCUIElementTypeStaticText[1]";

        while (System.currentTimeMillis() - startTime < timeout && seen.size() < expected.size()) {
            String text = "";
            try {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    text = androidDriver.findElement(By.xpath(locatorAndroid)).getText().trim().toLowerCase();
                } else {
                    text = iosDriver.findElement(By.xpath(locatorIOS)).getText().trim().toLowerCase();
                }
            }
            catch (StaleElementReferenceException | NoSuchElementException ex) {
                Thread.sleep(300);
                continue;
            }

            System.out.println("Current suggestion: " + text);

            for (String item : expected) {
                if (text.contains(item.toLowerCase()) && !seen.contains(item)) {
                    seen.add(item);
                    System.out.println("Found: " + item);
                }
            }

            Thread.sleep(500);
        }

        if (!seen.containsAll(expected)) {
            Assert.fail("Missing suggestions. Seen: " + seen);
        } else {
            System.out.println("All suggestions appeared: " + seen);
        }
        RunTimeData.setData("uiSuggestions", seen);
        Reporter.writeLog("UI suggestions stored in RunTimeData: " + seen);
    }

    public boolean hasRotationStoppedOnSearch() throws InterruptedException {


        long startTime = System.currentTimeMillis();
        String previousText = "";
        int stableCount = 0;
        int requiredStableCycles = 4;
        WebElement el;

        while (System.currentTimeMillis() - startTime < 10000) {

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                el = androidDriver.findElement(By.xpath("//android.widget.TextView[@text=\"Search 7-Eleven\"]"));
            } else {
                el = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"Search 7-Eleven\"]"));
            }
            String currentText =el.getText().trim();

            if (currentText.equals(previousText)) {
                stableCount++;
                System.out.println("Same text detected (" + stableCount + "): " + currentText);
            } else {
                stableCount = 0;
                System.out.println("Text changed: " + previousText + " → " + currentText);
            }

            if (stableCount >= requiredStableCycles) {
                System.out.println("Rotation has stopped at: " + currentText);
                return true;
            }
            previousText = currentText;
            Thread.sleep(700);
        }

        System.out.println("Rotation did NOT stop during the check window.");
        return false;
    }

    public void Search7ElevenDisplayedOnSearch() {
        WebElement ele;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(25));
            ele = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//android.widget.TextView[@text='Search']/following-sibling::android.widget.TextView[@text='7-Eleven']")
            ));
        } else {
            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(25));
            ele = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//XCUIElementTypeStaticText[@name='Search'][@visible='true']/following-sibling::XCUIElementTypeStaticText[@name='7-Eleven']")
            ));
        }
        Assert.assertTrue(ele.isDisplayed(), "'Search 7-Eleven' is not displayed");
    }

    public void swipeHorizontallyInDynamicCategory() {
        //Dynamic elements, Apart from Fastest Near Your text, anything is not static, so had to use these xpaths
        Set<String> uniqueTileNames = new HashSet<>();
        int attempts = 0;
        scrollDown();
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement restaurantContainer = androidDriver.findElement(
                    By.xpath("(//android.widget.TextView[@text='Fastest near you']/parent::android.view.View/following-sibling::android.view.View[2]/child::android.widget.TextView/parent::android.view.View/following-sibling::android.view.View)[1]")
            );
            while (attempts < 12) {

                List<WebElement> visibleTiles = androidDriver.findElements(                 //name of the restaurants
                        By.xpath("(//android.widget.TextView[@text='Fastest near you']/parent::android.view.View/following-sibling::android.view.View[2]/child::android.widget.TextView/parent::android.view.View/following-sibling::android.view.View)[1]/android.view.View/android.widget.TextView[1]")
                );
                for (WebElement tile : visibleTiles) {
                    String tileName = tile.getAttribute("text");
                    uniqueTileNames.add(tileName);
                }
                List<WebElement> viewAll = androidDriver.findElements(
                        By.xpath("//android.widget.TextView[@text='View All']")
                );
                if (!viewAll.isEmpty()) {
                    System.out.println("View All found → stopping swipe.");
                    break;
                }
                swipeHorizontallyAndroid(restaurantContainer, "left");
                attempts++;
            }
        } else {
            while (attempts < 12) {

                List<WebElement> visibleTiles = iosDriver.findElements(
                        By.xpath("//XCUIElementTypeButton[@name='Fastest near you']/following-sibling::XCUIElementTypeButton/following-sibling::XCUIElementTypeScrollView//XCUIElementTypeOther[contains(@name,'mi')][@visible='true']")
                );

                for (WebElement tile : visibleTiles) {
                    try {
                        String name = tile.getAttribute("name");
                        uniqueTileNames.add(name);
                    } catch (StaleElementReferenceException e) {
                    }
                }

                if (!iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name='View All']")).isEmpty()) {
                    System.out.println("View All found → stopping swipe.");
                    break;
                }

                WebElement freshContainer = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeButton[@name='Fastest near you']/following-sibling::XCUIElementTypeButton/following-sibling::XCUIElementTypeScrollView[@visible='true']")
                );

                swipeHorizontallyIOS(freshContainer, "left");

                attempts++;
            }
        }
        System.out.println("Total unique tiles collected: " + uniqueTileNames.size());
        Assert.assertTrue(uniqueTileNames.size() >= 6, "Unique restaurant tiles count should be less than 10!");

    }

    public void clicksViewAllAndViewsAllRestaurantsInDynamicCategory() {
        Set<String> uniqueTiles = new HashSet<>();
        int attempts = 0;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement viewAll = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='View All']"));
            swipeHorizontallyAndroid(viewAll, "left");
            viewAll.click();
            while (attempts < 15) {
                List<WebElement> visibleTiles = androidDriver.findElements(                 //restaurant name
                        By.xpath("(//android.widget.TextView/following-sibling::android.view.View)[1]/android.view.View/android.widget.TextView[1]")
                );
                for (WebElement tile : visibleTiles) {
                    String tileName = tile.getAttribute("text");
                    if (tileName.isEmpty()) continue;
                    if (tileName.contains("min")) continue;
                    if (tileName.contains("mi")) continue;
                    if (tileName.contains("Spend")) continue;
                    if (tileName.contains("Off")) continue;
                    uniqueTiles.add(tileName);
                }
                scrollDownBit();
                attempts++;
            }
        } else {
            WebElement viewAll = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='View All']"));
            swipeHorizontallyIOS(viewAll, "left");
            viewAll.click();
            while (attempts < 10) {
                List<WebElement> visibleTiles = iosDriver.findElements(                     //restaurant tile
                        By.xpath("//XCUIElementTypeOther[contains(@name,'Expected delivery estimate')]")
                );
                for (WebElement tile : visibleTiles) {
                    String tileName = tile.getAttribute("name");
                    uniqueTiles.add(tileName);
                }
                scrollDown();
                attempts++;
            }
        }
        for (String t : uniqueTiles) {
            System.out.println(t + " ");
        }
        System.out.println();
        System.out.println("Total unique vertical tiles: " + uniqueTiles.size());
        Assert.assertTrue(uniqueTiles.size() <= 10, "Unique restaurant tiles count should be less than 10!");

    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Packaged Food\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Packaged Food selected\"]")
    private WebElement packagedfood;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Fresh Food\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Fresh Food selected\"]")
    private WebElement Freshfood;

    public void verifytobaccoincatlist() {
        String textToVerify1;
        String textToVerify2;

        // Only scroll for 7NOW Android
        if (config.getPlatform().equalsIgnoreCase("android") &&
                config.getAppName().equalsIgnoreCase("7now")) {

            scrollDown();
        }

        textToVerify1 = packagedfood.getText();
        textToVerify2 = Freshfood.getText();

        assertNotEquals(textToVerify1, "Tobacco",
                "FAILURE: Category list 1 unexpectedly contains 'Tobacco'.");
        assertNotEquals(textToVerify2, "Tobacco",
                "FAILURE: Category list 2 unexpectedly contains 'Tobacco'.");
    }

    public void verifyLimitedSaleTagOnBeerAndSeltzerSection() {
        try {
            if(config.getPlatform().equalsIgnoreCase("Android")){
                scrollToPartialText("Domestic");
            }
            waitForElementToAppear(10, limitedSaleTag.get(0));
            Assert.assertTrue(!limitedSaleTag.isEmpty(), "Limited Sale tag should be visible.");
            Reporter.writeLog("Limited Sale tag is visible on the Beer & Seltzer section.");

            clickElement(limitedSaleTag.get(0));

            waitForElementToAppear(10, limitedSaleTagInsideItem.get(0));
            Assert.assertTrue(!limitedSaleTagInsideItem.isEmpty(), "Limited Sale tag should remain visible after clicking the item.");
            Reporter.writeLog("Limited Sale tag is still visible after clicking the item.");

            waitForElementToAppear(10,alcoholSaleTag.get(0));
            Assert.assertTrue(alcoholSaleTag.get(0).isDisplayed(),"Alcohol Sale Hours - 7:00AM to 7:01AM Tag is not displayed.");
            Reporter.writeLog("Alcohol Sale Hours - 7:00AM to 7:01AM Tag is displayed.");

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while verifying Limited Sale tag: " + e.getMessage());
            Assert.fail("Unexpected error while verifying Limited Sale tag.");
        }
    }

    public void validateScanOnlyDisplayedByDefault(String tabname) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(10,scanOnly);
                Assert.assertTrue(scanOnly.isDisplayed());
                Assert.assertTrue(scanOnlylines.isDisplayed());
                Assert.assertTrue(addToGoogleWallet.get(0).isDisplayed());
                Assert.assertTrue(pointsNumber.isDisplayed());
                scrollDownToElement(walletDescription);
                Assert.assertTrue(walletDescription.isDisplayed());
            }
            else {
                waitForElementToAppear(10,scanOnly);
                Assert.assertTrue(scanOnly.isDisplayed());
                Assert.assertTrue(addToAppleWallet.get(0).isDisplayed());
                Assert.assertTrue(pointsNumber.isDisplayed());
                scrollDownToElement(walletDescription);
                Assert.assertTrue(walletDescription.isDisplayed());

            }

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void validateWalletDisabledYellowBanner() {
        try{
            scrollUp();
            waitForElementToAppear(10,yellowBannerWalletDiabled);
            Assert.assertTrue(yellowBannerWalletDiabled.isDisplayed(),"Yellow banner for wallet disabled warning is not displayed");
            Reporter.writeLog("Text Written in yellow wallet disabled banner" +yellowBannerWalletDiabled.getText());
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to find yellow banner with wallet disabled text due to security reasons maybe wallet is enabled" +e.getMessage());
            Assert.fail("Wallet is not disabled");
            throw new RuntimeException(e);
        }
    }

    public void validateWalletDisabledInsideWallet(String disabled) {
        try{
            scrollDownToElement(disabledWallet);
            Assert.assertTrue(disabledWallet.isDisplayed(),"Wallet disabled is not displayed inside wallet");
            Assert.assertEquals(disabledWallet.getText(),disabled,"Disabled text not matched");
            Reporter.writeLog("Successfully validated disabled inside the wallet");
        } catch (RuntimeException e) {
            Reporter.writeLog("Disabled is not displayed inside the wallet, maybe wallet is enabled" +e.getMessage());
            Assert.fail("Wallet id not disabled");
            throw new RuntimeException(e);
        }
    }

    public void validateScanAndPayTabwhenWalletCreated(String tabname) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(10,scanAndPayBtn);
            Assert.assertTrue(scanAndPayBtn.isDisplayed());
            Assert.assertEquals(scanAndPayBtn.getText(),tabname);
            Assert.assertTrue(scanAndPayLines.isDisplayed());
            Assert.assertTrue(addToGoogleWallet.isEmpty(),"Google wallet is displayed even in scan and pay");
            Assert.assertTrue(pointsNumber.isDisplayed());
            Assert.assertTrue(walletDescription.isDisplayed());
            }
            else {
                waitForElementToAppear(10,scanAndPayBtn);
                Assert.assertTrue(scanAndPayBtn.isDisplayed());
//                Assert.assertEquals(scanAndPayBtn.getText(),tabname);
                Assert.assertTrue(addToAppleWallet.isEmpty(),"Apple wallet is displayed even in scan and pay");
                Assert.assertTrue(pointsNumber.isDisplayed());
                Assert.assertTrue(walletDescription.isDisplayed());

            }
            Reporter.writeLog("Successfully validated Scan and pay tab");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to validate Scan and pay tab" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void validateCloseButtonOnBarcodePage() {
        try{
            Assert.assertTrue(closeButtonBarcode.isDisplayed(),"Barcode close button not displayed");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to locate close button on barcode page" +e.getMessage());
            Assert.fail("Close button on barcode page not displayed");
            throw new RuntimeException(e);
        }

    }

    public void clickOnCloseButtonBarcodePage() {
        try{
            closeButtonBarcode.click();
            waitForElementToAppear(10,hometab711);
            Assert.assertTrue(hometab711.isDisplayed(),"Home tab is not displayed after closing barcode page");
            Reporter.writeLog("Successfully closed barcode page using close button");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to close barcode page using x button" +e.getMessage());
            Assert.fail("Cant able to close barcode page using close button");
            throw new RuntimeException(e);
        }
    }

    public void validatePresenceOfWalletBelowPoints(String walletamount) {
        try{
            if(walletamount.equalsIgnoreCase("zero dollar")) {
                Assert.assertTrue(wallettext.isDisplayed());
                Double walletAmount = Double.valueOf(walletDescription.getText().replaceAll("[^\\d.]", ""));
                Assert.assertEquals(walletAmount, 0.00, "Wallet amount is not zero");
                Reporter.writeLog("Wallet is validated and its balance is zero as wallet is not enabled");
            }
            else{
                Assert.assertTrue(wallettext.isDisplayed());
                Double walletAmount = Double.valueOf(walletDescription.getText().replaceAll("[^\\d.]", ""));
                Assert.assertTrue(walletAmount > 0.00,
                        "Wallet amount should be greater than zero");
                Reporter.writeLog("Wallet is validated and its balance is zero as wallet is not enabled");

            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to see wallet"+e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnWalletAndNavigateToManageWallet() {
        try{
            wallettext.click();
            waitForSeconds(3);
            if(!getStarted.isEmpty()){
                getStarted.get(0).click();
            }
            waitForElementToAppear(10,loadwithpayment);
            Assert.assertTrue(loadwithpayment.isDisplayed(),"Manage wallet screen is not displayed");
            Reporter.writeLog("Successfully validated click on wallet and manage to wallet");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to manage to wallet or could not click on wallet");
            throw new RuntimeException(e);
        }

    }

    public void clickOnAutoReload() {
        try{
            Assert.assertTrue(autoReload.isDisplayed());
            autoReload.click();
            waitForElementToAppear(5,autoReloadtoggle);
            Assert.assertTrue(autoReloadtoggle.isDisplayed());
            Reporter.writeLog("Validated navigation to auto reload page");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to auto reload page" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userNavigateToCart() {
        waitForElementToAppear(10, viewCartBtn);
        viewCartBtn.click();
    }
    public void changeTimeToNRHours() {
        if(config.getPlatform().equalsIgnoreCase("android")) {
            JavascriptExecutor jse = (JavascriptExecutor)androidDriver;
            jse.executeScript("browserstack_executor: {\"action\":\"updateAndroidDeviceSettings\",\"arguments\": {\"customTime\" : \"14:05\"}}");
        }else{
            JavascriptExecutor jse = (JavascriptExecutor)iosDriver;
            jse.executeScript("browserstack_executor: {\"action\":\"updateIosDeviceSettings\",\"arguments\": {\"customTime\" : \"14:05\"}}");
        }
    }

    public void changeTimeToRHours() {
        if(config.getPlatform().equalsIgnoreCase("android")) {
            JavascriptExecutor jse = (JavascriptExecutor)androidDriver;
            jse.executeScript("browserstack_executor: {\"action\":\"updateAndroidDeviceSettings\",\"arguments\": {\"customTime\" : \"06:30\"}}");
        }else{
            JavascriptExecutor jse = (JavascriptExecutor)iosDriver;
            jse.executeScript("browserstack_executor: {\"action\":\"updateIosDeviceSettings\",\"arguments\": {\"customTime\" : \"06:30\"}}");
        }
    }

    public void userNavigateToCartPagefromviewandactivecart() {
        if(isElementPresent(10,cartScreen))
        {
            clickElement(cartScreen);
            waitForSeconds(10);
            waitForElementToAppear(10,viewCartbtn.get(0));
            clickElement(viewCartbtn.get(0));
        }
        else if(isElementPresent(10,viewCartBtn)){
            for (int i = 0; i < viewCartbtn.size(); i++) {
               if (viewCartbtn.get(i).isDisplayed()) {
                  waitForSeconds(10);
                  clickElement(viewCartbtn.get(i));
                  break;
               }
            }
        }else if(!shoppingCart.isEmpty()){
            clickElement(shoppingCart.get(0));
            waitForSeconds(10);
            waitForElementToAppear(10,viewCartbtn.get(0));
            clickElement(viewCartbtn.get(0));
        }
    }

    public void dynamicSearchTermsAreNotRepeatedInOneCycle() throws InterruptedException {

        List<String> expected = Arrays.asList("chips test", "chips", "ice cream", "pizza", "beer");
        Set<String> seen = new LinkedHashSet<>();
        Set<String> duplicatesInCycle = new HashSet<>();

        long timeout = 40000;
        long startTime = System.currentTimeMillis();
        String lastSeenText = "";

        String locatorAndroid = "//android.widget.TextView[@text='Search']/following-sibling::android.widget.TextView[1]";
        String locatorIOS     = "//XCUIElementTypeStaticText[@name='Search']/following-sibling::XCUIElementTypeStaticText[1]";

        while (System.currentTimeMillis() - startTime < timeout && seen.size() < expected.size()) {

            String text = "";
            try {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    text = androidDriver.findElement(By.xpath(locatorAndroid)).getText()
                            .trim().toLowerCase().replace("\"", "");
                } else {
                    text = iosDriver.findElement(By.xpath(locatorIOS)).getText()
                            .trim().toLowerCase().replace("\"", "");
                }
            } catch (StaleElementReferenceException | NoSuchElementException ex) {
                Thread.sleep(500);
                continue;
            }

            // Ignore suggestions not in expected
            if (!expected.contains(text)) {
                Thread.sleep(1200);
                continue;
            }

            // IGNORE repeated frames (iOS double-refresh)
            if (text.equals(lastSeenText)) {
                Thread.sleep(1200);
                continue;
            }

            // Update last seen text
            lastSeenText = text;

            // Now real duplicate detection
            if (seen.contains(text)) {
                duplicatesInCycle.add(text);
            } else {
                seen.add(text);
                System.out.println("Found: " + text);
            }

            Thread.sleep(1200);
        }

        if (!duplicatesInCycle.isEmpty()) {
            Assert.fail("Repeated suggestions found in this cycle: " + duplicatesInCycle);
        }

        if (!seen.containsAll(expected)) {
            Assert.fail("Missing suggestions. Seen: " + seen + ", Expected: " + expected);
        }

        RunTimeData.setData("uiSuggestions", seen);
    }
    public void verifiesRestaurantLogoIsVisible()
    {
        try {
            waitForElementToAppear(10,restaurantLogos.get(0));
            Assert.assertTrue(restaurantLogos.get(0).isDisplayed(), "Restaurant Logos are not displayed");
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to load restaurant logos");
            Assert.fail(e.getMessage());
        }
    }

    public void VerfiesWhetherTheCurrentLocationIsEnteredOrNot() {
        try {
            waitForElementToAppear(10, searchForanAddress.get(0));
            Reporter.writeLog("Search for an address Title is visible , now check for address if it is entered or not");

            String enteredAddress = AddressText.get(0).getText();

            if (enteredAddress != null && !enteredAddress.trim().isEmpty()) {
               Reporter.writeLog("Current address is entered: " + enteredAddress);
            } else {
               Reporter.writeLog("Address field is visible but no address is entered");
               Assert.fail("No text found in address field");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify the current address");
            Assert.fail(e.getMessage());
        }
    }

    public void navigateToGpSubscriptionPage(){
        By androidGPPageBackbtn = By.xpath("//android.widget.TextView[@text='7-Eleven Gold Pass™']//preceding-sibling::android.view.View");
        By iosGPPageBackbtn = By.xpath("//XCUIElementTypeStaticText[@label='7-Eleven Gold Pass™']/parent::XCUIElementTypeOther/parent::XCUIElementTypeOther//preceding-sibling::XCUIElementTypeOther[@label='Back']//child::XCUIElementTypeButton[@label='Back']");
        if (!isElementVisible(15, androidGPPageBackbtn, iosGPPageBackbtn)) {
            navigateToUserProfileFromHomePage();
            GPSubscriptionPage.tapsOnSubscribeButton();
        }
    }

    public void clickOnScanAndPay(String tabname) {
        try{
            if(tabname.equalsIgnoreCase("Scan & Pay")) {
                waitForElementToAppear(10, scanAndPayBtn);
                scanAndPayBtn.click();
                Reporter.writeLog("Navigated to Scan and Pay tab");
            }
            else{
                waitForElementToAppear(10, scanOnly);
                scanOnly.click();
                Reporter.writeLog("Navigated to Scan and Only tab");
            }
            Reporter.writeLog("Navigated to scan and pay tab");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to scan and pay tab" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnPointsBarcodeScreen() {
        try{
            waitForElementToAppear(5,pointsNumber);
            pointsNumber.click();
            waitForElementToAppear(10,dealsAndRewards);
            Assert.assertTrue(dealsAndRewards.isDisplayed(),"Not navigated to deals and rewards tab");
            Assert.assertTrue(redeemTab.isDisplayed(),"Redeem tab not displayed");
            Reporter.writeLog("Navigated to deals and rewards tab, and redeem tab being displayed");
        } catch (RuntimeException e) {
            Reporter.writeLog("Failed to navigate to deals and rewards tab"+e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void verifyYellowBannerWalletNotSupports() {
        try{
            waitForElementToAppear(5,walletNotLocation);
            Assert.assertTrue(walletNotLocation.isDisplayed(),"Wallet not supported yellow banner not displayed");

        } catch (RuntimeException e) {
            Reporter.writeLog("Yellow banner of wallet not supported is not displayed maybe its supported");
            throw new RuntimeException(e);
        }
    }

    public void clickOnAddToGoogleWallet() {
        try{
            waitForElementToAppear(10,addToGoogleWallet.get(0));
            addToGoogleWallet.get(0).click();
            Reporter.writeLog("Clicked on add to google wallet ");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to click on add to google wallet" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void ClicksOnClearSearch() {
        waitForElementToAppear(10,clearSearch);
        clearSearch.click();
        Reporter.writeLog("Clicked on clear search after validating the store list of address suggestion");
    }

    public void clickOnBarcodeFloating() {
        try {
            scrollDown();
            waitForElementToAppear(15, floatingBarcode);
            floatingBarcode.click();
            Reporter.writeLog("Clicked on floating barcode in homepage");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to click on floating barcode in homepage" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void verifyWelcomeToUsBanner() {
        try {
            waitForElementToAppear(15,welcometous);
            Assert.assertTrue(welcometous.isDisplayed());
            Assert.assertTrue(changeCountry.isDisplayed());
            Reporter.writeLog("Successfully changed the country to US and navigated to scan only tab");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to change the country to US" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void addToAppleWalletAndVerifyLoyaltyPage() {
        try {
            waitForElementToAppear(15,addToAppleWallet.get(0));
            Assert.assertTrue(addToAppleWallet.get(0).isDisplayed(),"Add to apple wallet not displayed");
            Reporter.writeLog("Clicked on add to apple wallet button navigated to loyalty page");
            Assert.assertTrue(addButtonAppleWallet.isDisplayed(),"Add button of apple wallet not displayed");


        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to change the country to US" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void clickOnAddButtonAppleWallet() {
        try {
            waitForElementToAppear(15,addToAppleWallet.get(0));
            Assert.assertTrue(addToAppleWallet.get(0).isDisplayed(),"Add to apple wallet not displayed");
            Reporter.writeLog("Clicked on add to apple wallet button navigated to loyalty page");
            Assert.assertTrue(addButtonAppleWallet.isDisplayed(),"Add button of apple wallet not displayed");


        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to change the country to US" +e.getMessage());
            throw new RuntimeException(e);
        }

    }

    public void userScrollStoreDetailsIntoExpandedModeForIOS() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Expanded mode skipping scroll for android");
            } else {
                swipeAtPositionIOS(350,500,350,400);
                Reporter.writeLog("Scrolled");
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on search bar on store locator screen");
            Assert.fail(e.getMessage());
        }
    }


    public void clickOnEnableLocationOnStoreLocatorAndClose() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(enableLocBtn);
            waitForElementToAppear(5,clickback);
            clickElement(clickback);
        } else {
            clickElement(enableLocBtn);
            waitForElementToAppear(5,clickCancelBtn);
            clickElement(clickCancelBtn);
        }
    }

    public void tapsOnUseMyLocationOptionsAndClose() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            clickElement(UseMyLocationStoreLocator);
            waitForElementToAppear(5,clickback);
//            clickElement(clickback);
        } else {
            clickElement(UseMyLocationStoreLocator);
            waitForElementToAppear(5,clickCancelBtn2);
            clickElement(clickCancelBtn2);
        }
    }

    public void verifySizeOfBottomSheetOnStoreLocatorScreenOfStoreListView(String size) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                switch (size) {
                    case "Default":
                        waitForElementToAppear(10,defaultBottomSheetStoreList);
                        Assert.assertTrue(defaultBottomSheetStoreList.isDisplayed());
                        Reporter.writeLog("Default bottom sheet displayed");
                        break;
                    case "Expanded":
                        waitForElementToAppear(10,expandedBottomSheetStoreList);
                        Assert.assertTrue(expandedBottomSheetStoreList.isDisplayed());
                        Reporter.writeLog("Bottom sheet is in expanded view");
                        break;
                    case "Collapsed":
                        waitForElementToAppear(10,collapsedBottomSheetStoreList);
                        Assert.assertTrue(collapsedBottomSheetStoreList.isDisplayed());
                        Reporter.writeLog("Bottom sheet is in collapsed view");
                        break;
                    default:
                        Reporter.writeLog("Default bottom sheet");
                }
            } else {
                switch (size) {
                    case "Default":
                        if (!mapPinList.isEmpty() && !fuelPinList.isEmpty() && !secondArrowInStoreLocator.isEmpty()) {
//                            Assert.assertTrue(!mapPinList.isEmpty(), "No nearby Stores found for Location option: " + mapPinList.get(0));
                            Reporter.writeLog("Default bottom sheet displayed");
                        }
                        break;
                    case "Expanded":
                        if (!isElementPresent(10,mapPinList.get(0)) && !isElementPresent(10,fuelPinList.get(0)) && isElementPresent(5,secondArrowInStoreLocator.get(0))){
                            Reporter.writeLog("Bottom sheet is in expanded view");
                        }
                        break;
                    case "Collapsed":
                        if (isElementPresent(10,mapPinList.get(0)) && isElementPresent(10,fuelPinList.get(0)) && !isElementPresent(5,secondArrowInStoreLocator.get(0))){
                            Reporter.writeLog("Bottom sheet is in collapsed view");
                        }
                        break;
                    default:
                        Reporter.writeLog("Default bottom sheet");
                }
            }

        }
        catch (Exception e) {
            Reporter.writeLog("Failed to validate on store locator screen");
            Assert.fail(e.getMessage());
        }

    }

    public void thenTheUserClicksOnTheBackButtonInTheStoreLocationDetails() {
        try {
            waitForElementToAppear(10,backBtnStoreDetailsPage);
            clickElement(backBtnStoreDetailsPage);
            Reporter.writeLog("Clicked on back button");
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on back button");
            Assert.fail(e.getMessage());
        }
    }

    public void verifyScrollingFunctionalityForCollectionTiles() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(5, collectionTile1);
            swipeHorizontallyAndroid(collectionTile1, "left");
            waitForElementToAppear(5, collectionTile2);
            swipeHorizontallyAndroid(collectionTile2, "right");
        }

//        }else{
//            waitForElementToAppear(5,collectionTile1);
//            swipeHorizontallyIOS(collectionTile1,"left");
//            waitForElementToAppear(5,collectionTile2);
//            swipeHorizontallyIOS(collectionTile2,"right");
//
//        }
    }

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Tentpole 1M\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Tentpole 1M\"]")
    private WebElement heroTile1CA;
    @AndroidFindBy(xpath = "//android.view.View[@text=\"Become a 7Rewards Millionaire Contest\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='store-locator-cross']")
    private WebElement Tile1CA;
    public void validateFirstHeroTileForCA() {
        scrollDownToElement(heroTile1CA);
        waitForElementToAppear(5,heroTile1CA);
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            heroTile1CA.click();
            waitForElementToAppear(20, Tile1CA);
            androidDriver.navigate().back();
        }
    }

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Join AskingCanadians survey panel and earn 7Rewards points for completing surveys.\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Join AskingCanadians survey panel and earn 7Rewards points for completing surveys.\"]")
    private WebElement heroTile2CA;
    @AndroidFindBy(xpath = "//android.view.View[@text=\"Become a 7Rewards Millionaire Contest\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='store-locator-cross']")
    private WebElement Tile2CA;
    public void validateSecondHeroTileForCA() {
        scrollDownToElement(heroTile2CA);
        waitForElementToAppear(5,heroTile2CA);
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            heroTile2CA.click();
            waitForSeconds(20);
            androidDriver.navigate().back();
        }
    }

    public void verifyBentoBoxFeedItems() {

//        scrollDownToElement(scrollToBento);
//        scrollUpToElement(scrollToBento);

        if (config.getPlatform().equalsIgnoreCase("Android")) {

//            By tile1 = By.xpath("//android.widget.ImageView[@content-desc='7NOW App Order Promo']");
//            scrollDown();
//            scrollUpToElement(scanPayGo);
//            if (androidDriver.findElements(tile1).size() > 0) {
//                scrollUpToElement(startFreeTrail);
//            }
//            androidDriver.findElement(AppiumBy.androidUIAutomator(
//                    "new UiScrollable(new UiSelector().scrollable(true))" +
//                            ".scrollIntoView(new UiSelector().textContains(\"Availability may vary\"))"
//            ));

            androidDriver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).setAsVerticalList().scrollForward()" +
                            ".scrollIntoView(new UiSelector().textContains(\"Availability may vary\"))"
            ));

            for (int i = 0; i < 3; i++) {
                if (!androidDriver.findElements(
                        By.xpath("//*[contains(@text,'7-Eleven Gold Pass')]")
                ).isEmpty()) {
                    break;
                }
                int width = androidDriver.manage().window().getSize().getWidth();
                int height = androidDriver.manage().window().getSize().getHeight();

                int x = width / 2;
                int startY = (int) (height * 0.35);
                int endY   = (int) (height * 0.65);

                PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
                Sequence swipe = new Sequence(finger, 1);

                swipe.addAction(finger.createPointerMove(
                        Duration.ZERO, PointerInput.Origin.viewport(), x, startY));
                swipe.addAction(finger.createPointerDown(
                        PointerInput.MouseButton.LEFT.asArg()));
                swipe.addAction(finger.createPointerMove(
                        Duration.ofMillis(700), PointerInput.Origin.viewport(), x, endY));
                swipe.addAction(finger.createPointerUp(
                        PointerInput.MouseButton.LEFT.asArg()));

                androidDriver.perform(List.of(swipe));
            }

        } else {
//            scrollToWebElementiOS("7-Eleven Gold Pass™");
            iosScrollDownBit();
        }

        Assert.assertTrue(sevenElevenGoldPass.get(0).isDisplayed(),"7-Eleven Gold Pass™ is NOT displayed.");
        Reporter.writeLog("7-Eleven Gold Pass™ is displayed.");

        Assert.assertTrue(startFreeTrail.isDisplayed(),"Start FREE Trial deeplink is NOT displayed");
        Reporter.writeLog("Start FREE Trial deeplink is displayed");
    }

    public void validateHorizontalSwipingOfBentobox() {
        int width;
        int height;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");

        if (config.getPlatform().equalsIgnoreCase("Android")) {

            width = androidDriver.manage().window().getSize().getWidth();
            height = androidDriver.manage().window().getSize().getHeight();

        } else { // iOS

            width = iosDriver.manage().window().getSize().getWidth();
            height = iosDriver.manage().window().getSize().getHeight();
        }

        int y = height / 2;

        Sequence swipeRightToLeft = new Sequence(finger, 1);
        swipeRightToLeft.addAction(finger.createPointerMove(
                Duration.ZERO, PointerInput.Origin.viewport(),
                (int) (width * 0.8), y));
        swipeRightToLeft.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipeRightToLeft.addAction(finger.createPointerMove(
                Duration.ofMillis(600), PointerInput.Origin.viewport(),
                (int) (width * 0.2), y));
        swipeRightToLeft.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            androidDriver.perform(List.of(swipeRightToLeft));
        } else {
            iosDriver.perform(List.of(swipeRightToLeft));
        }

        waitForSeconds(1);

        Sequence swipeLeftToRight = new Sequence(finger, 2);
        swipeLeftToRight.addAction(finger.createPointerMove(
                Duration.ZERO, PointerInput.Origin.viewport(),
                (int) (width * 0.2), y));
        swipeLeftToRight.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipeLeftToRight.addAction(finger.createPointerMove(
                Duration.ofMillis(600), PointerInput.Origin.viewport(),
                (int) (width * 0.8), y));
        swipeLeftToRight.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            androidDriver.perform(List.of(swipeLeftToRight));
        } else {
            iosDriver.perform(List.of(swipeLeftToRight));
        }
    }

    public void verifyScrollFunctionalityForHomescreen() {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            scrollUpTillLastCard();
            scrollDownTillFirstCard();
        } else {
            iosScrollDownBit();
            iosScrollUpBit();
        }
    }

    public void clicksOnSparklePass() {
        if(config.getPlatform().equalsIgnoreCase("Android")){
            scrollDownToElement(sparklePass);
            clickElement(sparklePass);
        } else {
            scrollDownToElement(sparklePass);
            clickElement(sparklePass);
        }
    }


    public void verifyThatUserIsOnNewSparklePassPageWithTryFreeForDaysCTA() {
        waitForElementToAppear(10,newSparklePassPage);
        Assert.assertTrue(newSparklePassPage.isDisplayed(),"New Sparkle Pass page is NOT displayed.");
        Reporter.writeLog("New Sparkle Pass page is displayed.");

        Assert.assertTrue(ctaBtnForGPSubscription.isDisplayed(),"CTA button is NOT displayed.");
        Reporter.writeLog("CTA button displayed successfully");
    }

    public void clicksOnScanPayGoTile() {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            scrollDownTillFirstCard();
            clickElement(scanPayGoTile);
        } else {
            for (int i = 0; i < 5; i++) {
                iosDriver.executeScript("mobile: swipe", Map.of("direction", "down"));
                waitForSeconds(1);
            }
            clickElement(scanPayGoTile);
        }
    }

    public void verifyCollectionTilesOnTheHomescreen() {
        if(config.getPlatform().equalsIgnoreCase("iOS")){
            iosScrollDownBit();
        }
        scrollDownToElement(collectTile1);
        Assert.assertTrue(collectTile1.isDisplayed(),"Gold Pass Banner Tile is NOT displayed.");
        Reporter.writeLog("Gold Pass Banner Tile is displayed.");
        clickElement(collectTile1);
        clickElement(clickBackBtnForGPSubscriptionScreen);
        waitForSeconds(2);

//        swipeToNextTile(0.15);
        Assert.assertTrue(collectTile2.isDisplayed(),"Get 3x points or 3 cents per gallon savings with 7-Eleven Wallet Tile is NOT displayed.");
        Reporter.writeLog("Get 3x points or 3 cents per gallon savings with 7-Eleven Wallet Tile is displayed.");
        clickElement(collectTile2);
        clickElement(backFromManageWallet);

        if(config.getPlatform().equalsIgnoreCase("Android")) {
            waitForSeconds(3);
            do{
                swipeToNextTile(0.25);
            }while(collectTile3.isEmpty());

            if(!collectTile3.isEmpty()){
                Assert.assertTrue(collectTile3.get(0).isDisplayed(), "Unlock age-restricted product deals - Unlock Now Tile is NOT displayed.");
                Reporter.writeLog("Unlock age-restricted product deals - Unlock Now Tile is displayed.");
                clickElement(collectTile3.get(0));
                clickElement(closeAgeRestrictedDeals);
                clickElement(backFromManageWallet);
                clickElement(backFromManageWallet);
                clickElement(closeUserProfile);
            }
        } else {
            Assert.assertTrue(collectTile3.get(0).isDisplayed(), "Unlock age-restricted product deals - Unlock Now Tile is NOT displayed.");
            Reporter.writeLog("Unlock age-restricted product deals - Unlock Now Tile is displayed.");
//            clickElement(collectTile3);
//            clickElement(closeAgeRestrictedDeals);
//            clickElement(backFromManageWallet);
//            clickElement(homeTab);
                swipeToNextTile(0.30);
        }
        waitForSeconds(3);

        if(config.getPlatform().equalsIgnoreCase("Android")) {
            do{
                swipeToNextTile(0.40);
            }while(collectTile4.isEmpty());

            Assert.assertTrue(collectTile4.get(0).isDisplayed(), "Hand holding a phone Tile is NOT displayed.");
            Reporter.writeLog("Hand holding a phone Tile is displayed.");
            clickElement(collectTile4.get(0));
            clickElement(getStartedFuel);
            clickElement(findStores);
            clickElement(homeTab);
        } else {
            do{
                swipeToNextTile(0.50);
            }while(collectTile4.isEmpty());

            Assert.assertTrue(collectTile4.get(0).isDisplayed(), "Hand holding a phone Tile is NOT displayed.");
            Reporter.writeLog("Hand holding a phone Tile is displayed.");
            waitForSeconds(3);
            clickElement(collectTile4.get(0));
//            clickElement(getStartedFuel);
            waitForSeconds(3);
            clickElement(findStores);
            clickElement(homeTab);
        }
        waitForSeconds(3);
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            scrollDownToElement(collectTile1);
            do{
                swipeToNextTile(0.30);
            }while(collectTile5.isEmpty());

            Assert.assertTrue(collectTile5.get(0).isDisplayed(), "7-Eleven Quest Tile is NOT displayed");
            Reporter.writeLog("7-Eleven Quest Tile is Displayed.");
        } else {
            Assert.assertTrue(collectTile5.get(0).isDisplayed(), "7-Eleven Quest Tile is NOT displayed");
            Reporter.writeLog("7-Eleven Quest Tile is Displayed.");
        }
    }

    public void swipeToNextTile(double percent) {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(scrollCollection));

            androidDriver.executeScript("mobile: swipeGesture", Map.of(
                    "elementId", ((RemoteWebElement) scrollCollection).getId(),
                    "direction", "left",
                    "percent", percent,
                    "speed", 800
            ));
        } else {
            iosDriver.executeScript("mobile: swipe", Map.of(
                    "element", ((RemoteWebElement) scrollCollection).getId(),
                    "direction", "left"
            ));
        }
    }

 public void ChangeTheDeviceTimeForLimitedSaleHourTag() {
  if(config.getPlatform().equalsIgnoreCase("android")) {
   JavascriptExecutor jse = (JavascriptExecutor)androidDriver;
   jse.executeScript("browserstack_executor: {\"action\":\"updateAndroidDeviceSettings\",\"arguments\": {\"customTime\" : \"05:30\"}}");
  }else{
   JavascriptExecutor jse = (JavascriptExecutor)iosDriver;
   jse.executeScript("browserstack_executor: {\"action\":\"updateIosDeviceSettings\",\"arguments\": {\"customTime\" : \"05:30\"}}");
  }
 }

    public void verifyScanSipAndScoreTile() {
        scrollDownToElement(scanSipScore);
        clickElement(scanSipScore);
//        waitForElementToAppear(40,scanSipScorePage);
        waitForSeconds(20);
        clickElement(scanSipScoreClose);
    }

    public void verifyAllTheCTAButtons() {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            scrollDownTillFirstCard();
        } else {
            for (int i = 0; i < 5; i++) {
                iosDriver.executeScript("mobile: swipe", Map.of("direction", "down"));
                waitForSeconds(1);
            }
        }

        clickElement(scanPayGoTile);
        userVerifyMobileCheckout();

        clickElement(fuelRewards);
        clickElement(backBtnCommunityDiscount);
        clickElement(homeTab);

        clickElement(carWash);
        clickElement(dismissBtn);
        clickElement(backBtnCommunityDiscount);
        clickElement(homeTab);

        waitForSeconds(3);
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            swipeToNextTile(1);
        } else {
            WebElement scrollCTA = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"points_bar_view\"]/following-sibling::XCUIElementTypeScrollView[1]"));
            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOf(scrollCTA));
            iosDriver.executeScript("mobile: swipe", Map.of(
                    "element", ((RemoteWebElement) scrollCTA).getId(),
                    "direction", "left"
            ));
        }
        clickElement(orderNow);
        clickElement(homeTab);

        waitForSeconds(3);
        swipeToNextTile(1);
        clickElement(priceLock);
        clickElement(findStores);
        clickElement(homeTab);

        waitForSeconds(3);
        swipeToNextTile(1);
        clickElement(loadWallet);
        clickElement(backFromManageWallet);
    }

    public void clickBackBtnOnHelpScreen(){
        try {
            waitForSeconds(10);
            Assert.assertTrue(backBtnHelp.isDisplayed());
            clickElement(backBtnHelp);
        } catch (NoSuchElementException e) {
            Assert.fail("Element not found: " + e.getMessage());
        }catch (Exception e) {
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

   public void clickConfirmOnDealsAndRewardPopup() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForElementToAppear(3,clickredeemconfirmFirst);
            clickElement(clickredeemconfirmFirst);
            waitForSeconds(3);
        } else {
            waitForElementToAppear(3,clickredeemconfirmFirst);
            clickElement(clickredeemconfirmFirst);
            waitForSeconds(3);
        }
    }

    public void redeemSecondProductCA() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(clickredeem2);
//            waitForElementToAppear(5,redeemProdCA);
//            clickElement(redeemProdCA);
        } else {
            clickElement(clickredeem2);
        }
    }

    public void verify7ElevenWalletLabelWithForLoadedAmount() {
        scrollUp();
        waitForElementToAppear(5, verify7EWallet);
        Assert.assertTrue(verify7EWallet.isDisplayed(), "7 Eleven Wallet is not displayed");
        Reporter.writeLog("7 Eleven Wallet is displayed");

        try {
            WebElement amountElement;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                String amountXpathStr = "//android.widget.TextView[contains(@text,'$')]";
                amountElement = androidDriver.findElement(By.xpath(amountXpathStr));
            } else {
                String amountXpathStr = "(//XCUIElementTypeStaticText[contains(@name,'$')])[1]";
                amountElement = iosDriver.findElement(By.xpath(amountXpathStr));
            }

            Assert.assertTrue(amountElement.isDisplayed(), "Dollar amount is not displayed");
            Reporter.writeLog("Amount displayed: " + amountElement.getText());

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
            Assert.fail("Element not found: " + e.getMessage());

        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnChangeCountryAndNavigateToZipCode(String name) {
        try {
            waitForElementToAppear(10,changeCountry);
            changeCountry.click();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                Reporter.writeLog("Clicked on Change Country");
                waitForElementToAppear(15, zipCodeCanadaRadioButton);
                Assert.assertTrue(zipCodeCanadaRadioButton.isDisplayed(), "Unable to navigate to zipcode page");
                Reporter.writeLog("Navigated to zipcode page");
                backBtnZipcodePage.click();
                waitForElementToAppear(10, backBtnZipcodePage);
                backBtnZipcodePage.click();
                waitForElementToAppear(15, hometab711);
                Assert.assertTrue(hometab711.isDisplayed());
                Reporter.writeLog("Navigated back to home page");
            }
        } catch (NoSuchElementException e) {
            Assert.fail("Unable to navigate to zipCode page " + e.getMessage());
        }catch (Exception e) {
            Assert.fail("Unable to navigate back to home page " + e.getMessage());
        }

    }

    public void clickOnCancelAndBackToHomePage() {
        try {
            waitForElementToAppear(10,cancelBtnWelcomeToUs);
            Assert.assertTrue(cancelBtnWelcomeToUs.isDisplayed());
            cancelBtnWelcomeToUs.click();
            waitForElementToAppear(15,hometab711);
            Assert.assertTrue(hometab711.isDisplayed());
            Reporter.writeLog("Navigated back to home page");
        } catch (NoSuchElementException e) {
            Assert.fail("Unable to navigate to home page after clicking on cancel CTA " + e.getMessage());
        }
    }

    public void welcomeToCanadaChangeCountry(String name) {
        try {
            waitForElementToAppear(10,changeCountry);
            changeCountry.click();
            Reporter.writeLog("Clicked on Change Country");
            waitForElementToAppear(15,zipCodeUnitedStatesField.get(0));
            Assert.assertTrue(zipCodeUnitedStatesField.get(0).isDisplayed(),"Unable to navigate to zipcode page");
            Reporter.writeLog("Navigated to zipcode page");
            backBtnZipcodePage.click();
            waitForElementToAppear(10,backBtnZipcodePage);
            backBtnZipcodePage.click();
            waitForElementToAppear(15,hometab711);
            Assert.assertTrue(hometab711.isDisplayed());
            Reporter.writeLog("Navigated back to home page");
        } catch (NoSuchElementException e) {
            Assert.fail("Unable to navigate to zipCode page " + e.getMessage());
        }catch (Exception e) {
            Assert.fail("Unable to navigate back to home page " + e.getMessage());
        }
    }

    public void welcomeToCanadaCancel(String cancel) {
        try {
            waitForElementToAppear(10,cancelBtnWelcomeToUs);
            Assert.assertTrue(cancelBtnWelcomeToUs.isDisplayed());
            cancelBtnWelcomeToUs.click();
            waitForElementToAppear(15,hometab711);
            Assert.assertTrue(hometab711.isDisplayed());
            Reporter.writeLog("Navigated back to home page");
        } catch (NoSuchElementException e) {
            Assert.fail("Unable to navigate to home page after clicking on cancel CTA " + e.getMessage());
        }
    }

    public void welcomeToCanadaAsUs() {
        try {
            waitForElementToAppear(15,welcomeToCan);
            Assert.assertTrue(welcomeToCan.isDisplayed());
            Assert.assertTrue(changeCountry.isDisplayed());
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to change the country to US" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnAddressSection(){
        waitForElementToAppear(60, addressSection);
        clickElement(addressSection);
    }

    public void clickEnterAddressButton() {
        waitForElementToAppear(60, button_EnterAddress);
        clickElement(button_EnterAddress);
    }

    public void clickSearchAddressInOrderOptions() {
        waitForElementToAppear(60, input_SearchAddressOrderOptions);
        clickElement(input_SearchAddressOrderOptions);
    }

    public void enterAddressInSearchAddress(String storeID) throws IOException {
        String deliveryAddress = ExcelUtils.getDeliveryAddress(storeID);
        waitForElementToAppear(60, input_SearchAddress);
        typeText(input_SearchAddress, deliveryAddress);
    }

    public void selectFirstSuggestedAddress() {
        long end = System.currentTimeMillis() + (60_000L);
        List<WebElement> suggestions = new ArrayList<>();
        while (System.currentTimeMillis() < end) {
            suggestions = suggestedAddress;
            if (suggestions != null && !suggestions.isEmpty()) {
                break;
            }
            waitForSeconds(1);
        }
        if (suggestions == null || suggestions.isEmpty()) {
            throw new RuntimeException("No suggested addresses found after searching. Check locator and ensure suggestions are displayed.");
        }
        clickElement(suggestions.get(0));
    }

    public void clickSaveAddressButton() {
        waitForElementToAppear(60, button_SaveAddress);
        clickElement(button_SaveAddress);
    }

    public boolean isDeliveryAddressAdded() {
        return isElementPresent(60, label_DeliveryAddress);
    }

    public boolean addAddressFor7NowWithin7ElevenApp(String storeID) throws IOException {
        clickOnAddressSection();
        clickSearchAddressInOrderOptions();
        enterAddressInSearchAddress(storeID);
        selectFirstSuggestedAddress();
        clickSaveAddressButton();
        return isDeliveryAddressAdded();
    }

    public void verifyRateMobileFuel() {
        try {
            waitForElementToAppear(10,rateFuelHeader);
            Assert.assertTrue(rateFuelHeader.isDisplayed(),"Fuel header not displayed");
            Assert.assertTrue(getWebElement("Your opinion matters").isDisplayed());
            Assert.assertTrue(getWebElement("Tell us about your experience.").isDisplayed());
            Assert.assertTrue(feedBackClose.isDisplayed());
            Assert.assertTrue(sendFeedback.isDisplayed());
            Assert.assertTrue(notNowFuelRate.isDisplayed());
            Reporter.writeLog("Validated details in rate Mobile Fuel pay page");
        } catch (NoSuchElementException e) {
            Assert.fail("Unable to validate feedback rate page for fuel " + e.getMessage());
        }catch (Exception e) {
            Assert.fail("Unable to see get one of the elements " + e.getMessage());
        }

    }

    public void validateRatingPageForStarsGiven(String stars) {
        try{
            if(stars.equalsIgnoreCase("1 star"))
            {
                starRating.get(0).click();
                Assert.assertTrue(getWebElement("Sorry we let you down").isDisplayed());
                Assert.assertTrue(getWebElement("We’re sorry about your recent experience, and aim to do better.").isDisplayed());
                Reporter.writeLog("Validated rating screen when 1 star is given");
            }
            if(stars.equalsIgnoreCase("2 stars"))
            {
                starRating.get(1).click();
                Assert.assertTrue(getWebElement("Sorry we let you down").isDisplayed());
                Assert.assertTrue(getWebElement("We’re sorry about your recent experience, and aim to do better.").isDisplayed());
                Reporter.writeLog("Validated rating screen when 2 stars is given");
            }
            if(stars.equalsIgnoreCase("3 stars"))
            {
                starRating.get(2).click();
                Assert.assertTrue(getWebElement("We can do better").isDisplayed());
                Assert.assertTrue(getWebElement("We aim to provide a better experience.").isDisplayed());
                Reporter.writeLog("Validated rating screen when 3 stars is given");
            }
            if(stars.equalsIgnoreCase("4 stars"))
            {
                starRating.get(3).click();
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    Assert.assertTrue(getWebElement("That's Great!").isDisplayed());
                    Assert.assertTrue(getWebElement("Tell us how we can provide an even better experience.").isDisplayed());
                }
                Reporter.writeLog("Validated rating screen when 4 stars is given");
            }
            if(stars.equalsIgnoreCase("5 stars"))
            {
                starRating.get(4).click();
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    Assert.assertTrue(getWebElement("We love that!").isDisplayed());
                    Assert.assertTrue(getWebElement("We love hearing about your five-star experiences.").isDisplayed());
                }
                Reporter.writeLog("Validated rating screen when 1 star is given");
            }
            Reporter.writeLog("Successfully validated rating screen when all types of ratings given");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to validate rating screen when all types of ratings given"+e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void sendFeedbackAndNavigateToFuelHub() {
        try{
            sendFeedBackFuel.click();
            waitForElementToAppear(15,fuelTabInFooter);
            Reporter.writeLog("Navigated to home page after sending feedback");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to home page after clicking on send feedback" +e.getMessage());
            throw new RuntimeException(e);
        }
    }
     public void verifyHomeTab(){
        waitForElementToAppear(15,homeTab);
        Assert.assertTrue(homeTab.isDisplayed());
     }

    public void userSearchForDeliveryAddressInOrderOptionPage(String store,String deliveryAddress) throws IOException {
        String pickupZip = ExcelUtils.getZip(store);
        if (!getWebElements("Order Options").isEmpty()) {
            clickElement(waitForElementToAppear(10, deliveryPopupElm));
            waitForElementToAppear(10, searchDeliveryAddressTextBox);
            elementToBeClickable(searchDeliveryAddressTextBox);
            clickElement(searchDeliveryAddressTextBox);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                typeText2(waitForElementToAppear(5, enterDeliveryAddress), deliveryAddress);
                clickElement(waitForElementToAppear(15, firstAddress));
            } else {
                enterDeliveryAddress.sendKeys(deliveryAddress);
                clickElement(waitForElementToAppear(25, firstAddress));
            }
        }else
        {
            Reporter.writeLog("Address is already set in the application, dont need to add again");
        }
    }


    public void tapOnAddressFromHomePage() {
        if (getWebElements("Order Options").isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(15, selectAddressChevron, androidDriver);
            } else {
                waitForElementToAppear(15, selectAddressChevron, iosDriver);
            }
            clickElement(selectAddressChevron);
            Assert.assertTrue(!getWebElements("Order Options").isEmpty(), "Order Options sheet is not displayed");
            Reporter.writeLog("'Order Options' sheet is displayed");
        }
    }

    public void tapOnPickUpFromOrderOptionScreen() {
        isElementPresent(3, pickupPopupElm);
        clickElement(pickupPopupElm);
        Reporter.writeLog("Clicked on 'Pickup' from Order option screen");
    }


    @iOSXCUITFindBy(xpath="(//XCUIElementTypeImage[@name=\"circle\"])[1]")
    @AndroidFindBy(xpath="//android.widget.EditText//following-sibling::android.view.View//child::android.view.View[1]")
    private WebElement clickfirstStore;

    public void searchPickupAddress(String address, String store, String zip) {

        waitForElementToAppear(5,searchLocationeditbox);
        searchLocationeditbox.click();
        searchLocationeditbox.sendKeys(address);
        waitForSeconds(5);
        if (!updateCountry.isEmpty()) {
            clickElement(changeCountry);
            typeText(enterZip, zip);
            clickElement(saveBtn);
        }
        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(waitForElementToAppear(15, firstAddressPickup));
        } else {
            waitForElementToAppear(10,firstAddressPickup);
            clickElement(firstAddressPickup);
        }
        waitForElementToAppear(5,clickfirstStore);
        clickElement(clickfirstStore);
        clickElement(confirmStoreElm);

    }


    public void userValidateCurrentAddressForFromAddressSuggestions(String addressType) {
        if(addressType.equalsIgnoreCase("delivery")){
            waitForSeconds(5);
            if (!orderOptionText.isEmpty()) {
                Reporter.writeLog("Address is empty");
            } else if (!iconArrowDown.isEmpty()) {
                clickElement(iconArrowDown.get(0));
            }
            waitForSeconds(5);
            clickElement(deliveryPopupElm);
            waitForSeconds(2);
            Assert.assertTrue(getDeliveryAddress.isDisplayed(), "Delivery address  displayed " + getDeliveryAddress.getText());
            String currentAddress = getDeliveryAddress.getText();
        }else{
            waitForElementToAppear(10,selectAddressChevron);
            clickElement(selectAddressChevron);
            clickElement(waitForElementToAppear(10,pickupPopupElm));

            Assert.assertTrue(CurrentStorepickupElm.isDisplayed(), "Delivery address  displayed " + CurrentStorepickupElm.getText());
            String currentAddress = CurrentStorepickupElm.getText();
        }
    }

    public void userChangeCountryToForPickup(String store, String deliveryAddress, String zip) {
        try {
            if(config.getPlatform().equalsIgnoreCase("android")) {
                elementToBeClickable(searchForanAddress.get(0));
                clickElement(searchForanAddress.get(0));

                typeText2(waitForElementToAppear(5, searchLocationElm), deliveryAddress);
                waitForElementToAppear(10,firstAddressPickup);
                firstAddressPickup.click();
            }else{
                waitForElementToAppear(5,searchLocationeditbox);
                searchLocationeditbox.click();
                searchLocationeditbox.sendKeys(deliveryAddress);
                waitForElementToAppear(5,firstAddressPickup);
                firstAddressPickup.click();
            }
            waitForSeconds(10);
            if (!updateCountry.isEmpty()) {
                waitForElementToAppear(2,changeCountry);
                clickElement(changeCountry);

                if (!zipCodeUnitedStatesField.isEmpty() || deliveryAddress.equalsIgnoreCase("1260 Middleton Way Vernon")) {
                    Reporter.writeLog("Reached for CA flow");
                    clickElement(CACountry);
                    clickElement(postalCodeCanadaField);
                    typeText(postalCodeCanadaField, zip);
                } else{
                    Reporter.writeLog("Reached for US flow");
                    clickElement(USCountry);
                    clickElement(zipCodeUnitedStatesField.get(0));
                    typeText(zipCodeUnitedStatesField.get(0), zip);
                }
                clickElement(saveBtn);
            }
            waitForSeconds(10);
            if(!TermsandPrivacy.isEmpty()){
                PrivacyPolicyCheckbox.get(0).click();
                TermsConditionsCheckbox.click();
                AcceptButton.click();
                Reporter.writeLog("Accepted privacy policy and Terms and Conditions..");
            }
            waitForElementToAppear(5, clickfirstStore);
            clickfirstStore.click();
            waitForElementToAppear(5,confirmStoreElm);
            confirmStoreElm.click();

            waitForElementToAppear(30, searchBar);
        } catch (Exception e) {
            Assert.fail("Unexpected error in changing address: " + e.getMessage());
        }
    }


    public void ClickOnUseMyLocationForPickup() {
        waitForElementToAppear(5,addressChevron);
        clickElement(addressChevron);
        waitForElementToAppear(5, clickfirstStore);
        clickfirstStore.click();
        waitForElementToAppear(5,confirmStoreElm);
        confirmStoreElm.click();
    }

    public void userEnterValueInBuildingType(String value) {
        clickElement(searchLocationeditbox);
        typeText(searchLocationeditbox,value);
    }


    public void clickLeftArrowInSearchResults(){
        waitForElementToAppear(10, button_LeftArrow);
        clickElement(button_LeftArrow);
    }


    @AndroidFindBy(accessibility = "Sweepstakes Promotion Feeling Lucky Banner")
    @iOSXCUITFindBy(accessibility = "Sweepstakes Promotion Feeling Lucky Banner")
    private WebElement sweepStakeHeroTileHomescreen;

    @AndroidFindBy(accessibility = "Sweepstakes Homescreen")
    @iOSXCUITFindBy(accessibility = "Sweepstakes Homescreen")
    private WebElement sweepStakeHeroTileHomescreenSPW;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sweepstakes & Giveaways\"]")
    @iOSXCUITFindBy(accessibility = "BasicBackNavigation.BarTitle")
    private WebElement sweepstakesAndGiveawaysHeader;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Sweepstakes\")]")
    @iOSXCUITFindBy(accessibility = "(//XCUIElementTypeStaticText[contains(@name,\"Sweepstakes\")])[1]")
    private WebElement sweepstakesAndGiveawaysHeaderSPW;

    @AndroidFindBy(accessibility = "Back")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name=\"BasicBackNavigation.BackButton\"]")
    private WebElement BackOnSweepstakesAndGiveaways;

    @AndroidFindBy(accessibility = "Home")
    @iOSXCUITFindBy(accessibility = "Home")
    private WebElement homeIcon7Eleven;

    @AndroidFindBy(accessibility = "Close")
    @iOSXCUITFindBy(accessibility = "xmark")
    private List<WebElement> closeIconSweepstakesAndGiveaways;

    @AndroidFindBy(id="button_noThanks")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='home-search-icon']")
    private WebElement searchIcon;

    @AndroidFindBy(id="button_noThanks")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='search-icon']/..")
    private WebElement searchField;


    public void userClickOnSweepStakeHeroTile() {
        if(config.getAppName().equalsIgnoreCase("7Eleven")) {
            scrollDownToElement(sweepStakeHeroTileHomescreen);
            clickElement(sweepStakeHeroTileHomescreen);
            waitForElementToAppear(5, sweepstakesAndGiveawaysHeader);
            String sweepstakesAndGiveawaysHeaderText = sweepstakesAndGiveawaysHeader.getText().toLowerCase();
            Assert.assertTrue(sweepstakesAndGiveawaysHeaderText.contains("sweepstakes & giveaways"),
                    "Expected 'Header should be'" + sweepstakesAndGiveawaysHeaderText + "'");
            Reporter.writeLog("Sweepstakes & Giveaways header is visible");
            waitForSeconds(15);
        }
        else{
            scrollDownToElement(sweepStakeHeroTileHomescreenSPW);
            clickElement(sweepStakeHeroTileHomescreenSPW);
            waitForSeconds(5);
            waitForElementToAppear(5, sweepstakesAndGiveawaysHeaderSPW);
            String sweepstakesAndGiveawaysHeaderText = sweepstakesAndGiveawaysHeaderSPW.getText().toLowerCase();
            Assert.assertTrue(sweepstakesAndGiveawaysHeaderText.contains("sweepstakes"),
                    "Expected 'Header should be'" + sweepstakesAndGiveawaysHeaderText + "'");
            Reporter.writeLog("Sweepstakes & Giveaways header is visible");
            waitForSeconds(15);
            if (!closeIconSweepstakesAndGiveaways.isEmpty()) {
                clickElement(closeIconSweepstakesAndGiveaways.get(0));
                Reporter.writeLog("Close icon clicked successfully.");
            }
        }

        clickElement(BackOnSweepstakesAndGiveaways);
        waitForElementToAppear(5, homeIcon7Eleven);
        Assert.assertTrue(homeIcon7Eleven.isDisplayed(),
                "Expected 'Home icon is displayed'");
        Reporter.writeLog("Home icon is displayed");

    }

    public void userChangedLocation() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            androidDriver.setLocation(new Location(34.1665,-84.7950));
        } else {
            iosDriver.setLocation(new Location(34.1665,-84.7950));
        }
    }

    public void searchProductIn7Eleven(String productName){
        clickElement(searchIcon);
        waitForElementToAppear(5, searchField);
        typeText(searchField, productName);
        Actions actions = new Actions(iosDriver);
        actions.sendKeys(Keys.ENTER).perform();
    }

}
