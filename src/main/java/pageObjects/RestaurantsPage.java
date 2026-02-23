package pageObjects;

import base.CommonActions;
import com.aventstack.extentreports.model.Report;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.restassured.response.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import utils.Reporter;
import utils.RunTimeData;
import utils.ThreadLocalFieldDecorator;

import java.io.IOException;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.Instant;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static APIUtils.consumerAppAPIHandler.getConsumerApiRequestSpecification;
import static org.testng.Assert.assertEquals;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;

public class RestaurantsPage extends CommonActions {
    private JSONObject testData;
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    private int orderagainflag = 0;
    static final ThreadLocal<String> finalAccessToken = new ThreadLocal<String>();

    RestaurantsPage() throws IOException {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='This restaurant is currently closed.'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"This restaurant is currently closed\"]")
    private WebElement restaurantClosed;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='iconButton_optionChevron']//android.widget.Button)[2]")
    private List<WebElement> rightArrowModifier;

    @AndroidFindBy(id = "iconButton_stepperIncrease")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='stepperExpandingPlusButton']/preceding-sibling::XCUIElementTypeButton[contains(@name,'Add')]")
    private WebElement plusButtonAddToCart;

    @AndroidFindBy(id = "button_addToCart")
    @iOSXCUITFindBy(accessibility = "Add to Cart")
    private List<WebElement> addItemToCart;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='iconButton_stepperIncrease'])[2]//android.widget.Button")
    @iOSXCUITFindBy(accessibility = "stepperExpandingPlusButton")
    private WebElement plusButton;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='iconButton_optionChevron']//android.widget.Button)[1]")
    @iOSXCUITFindBy(accessibility = "chevron.right")
    private WebElement rightArrowFirstModifier;

    @AndroidFindBy(xpath = "(//android.view.View[@resource-id='iconButton_optionChevron']//android.widget.Button)[2]")
    @iOSXCUITFindBy(accessibility = "chevron.right")
    private List<WebElement> rightArrowSecondModifier;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='view_optionCheckmark']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='circle'][@visible='true']")
    private List<WebElement> radioBtnModifier;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='view_requiredBadge']")
    private List<WebElement> requiredEle;

    @AndroidFindBy(id = "button_addToCart")
    @iOSXCUITFindBy(accessibility = "Save Selections")
    private List<WebElement> saveSelectionBtn;


    @iOSXCUITFindBy(accessibility = "chevron-left")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Back'] \n" +
            " | //android.widget.ImageButton[@content-desc='Navigate up'] \n" +
            " | //android.widget.ImageView[@resource-id='com.seven.eleven.phoenix.uat:id/backButton']")
    private List<WebElement> backArrow;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Oops!\n" +
            "Restaurants are not available for pickup.\n" +
            "Please choose Delivery to see restaurants near you.\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Oops!\n" +
            "Restaurants are not available\n" +
            "for pickup.\n" +
            "Please choose Delivery to\n" +
            "see restaurants near you.\"]")
    private List<WebElement> restaurantsNotAvailableForPickupMsg;


    //    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Cancel\"]//following-sibling::android.view.View[1]//child::android.view.View[1]")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='listItem_merchant'][1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='listItem_merchant'][1]")
    private WebElement searchResultedRestrnt;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='This restaurant is currently closed']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='This restaurant is currently closed.'][@visible='true']")
    private List<WebElement> closedMsgInRestaurantPage;

    @AndroidFindBy(id = "iconButton_back")
    @iOSXCUITFindBy(accessibility = "chevron-left")
    private WebElement backFromRestaurant;

    @iOSXCUITFindBy(accessibility = "backArrow2")
    private WebElement backFromRestaurant2;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='text_merchantEstimateDelivery']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Expected delivery estimate')][@visible='true']")
    private WebElement restaurantMenuListPage;


    //    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name=\"home-search-icon\"]")
    @iOSXCUITFindBy(accessibility = "button_searchBar")
    @AndroidFindBy(id = "view_searchBarContainer")
    private WebElement searchRestFoodItem;

    @iOSXCUITFindBy(accessibility = "search-icon")
    private WebElement searchFieldAfterClick;

    @iOSXCUITFindBy(accessibility = "Cancel")
//    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Cancel\"]") #cancel button has been removed in latest build
    @AndroidFindBy(id = "view_searchBarContainer")
    private WebElement cancelbtnSearch;

    @iOSXCUITFindBy(accessibility = "backArrow2")
    @AndroidFindBy(id = "iconButton_back")
    private WebElement backbtn_restrt;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Please try again later.\"]//preceding-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "dummy")
    private WebElement notacceptingord;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='image_merchantHeroImage'][@visible='true']")
    private WebElement resImageIOS;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Expected delivery estimate is')]//android.widget.TextView[@resource-id='text_merchantEstimateDelivery']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Expected delivery estimate is')][@visible='true']")
    private WebElement expectedDeliveryTime;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Closing time is')]//android.widget.TextView[@resource-id='text_merchantOpenClosingTime']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[contains(@name,'Closing time is')]")
    private WebElement closingTime;

    @AndroidFindBy(id = "text_merchantName")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='text_merchantName'][@visible='true']")
    private WebElement restaurantNameEle;

    @AndroidFindBy(id = "text_merchantCuisine")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='text_merchantCuisine'][@visible='true'][1]")
    private WebElement cuisineType;

    @AndroidFindBy(id = "view_searchBarContainer")
    @iOSXCUITFindBy(accessibility = "button_searchBar")
    private WebElement resSearchBar;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='view_filterList']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[1]")
    private WebElement resMenuCategories;

    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='view_searchBarContainer']/following-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[2]")
    private WebElement resMenuItems;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']")
    @iOSXCUITFindBy(accessibility = "View Cart")
    private List<WebElement> resViewCart;

    @AndroidFindBy(xpath = " //android.widget.TextView[@text='View Cart']//following-sibling::android.view.View//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='View Cart']/following-sibling::XCUIElementTypeStaticText[2]")
    private WebElement itemsCountOnViewCart;

    @iOSXCUITFindBy(accessibility = "View Cart")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']")
    private List<WebElement> viewCartBtn;

    @AndroidFindBy(xpath = "//android.view.View[4]")
    @iOSXCUITFindBy(accessibility = "convenienceBundle")
    private WebElement addItemsNowBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Bundle']/following-sibling::android.widget.Button")
    //@iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Bundle'][@visible='true'])")
    @iOSXCUITFindBy(accessibility = "bundleIcon")
    private WebElement bundleBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='DELIVERY TO']/following-sibling::XCUIElementTypeButton[1]/child::XCUIElementTypeStaticText[1]")
//    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"DELIVERY TO\"]/following-sibling::android.widget.TextView[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='DELIVERY TO']//following-sibling::android.view.View[1]//android.widget.TextView[1]")
    private WebElement deliveryAddressQsr;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[2]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='view_searchBarContainer']/following-sibling::android.view.View[1]")
    private WebElement categorylistHorizontalElm7ElevenTab;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'out of delivery range.')][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'out of delivery range.')]")
    private List<WebElement> outOfDeliveryRangeText;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Active Carts')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Active Carts')][@visible='true']")
    private List<WebElement> ActiveCartPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Bundle your order with no extra delivery fee:']/following-sibling::android.view.View//child::android.view.View[@content-desc='Information']")
    @iOSXCUITFindBy(accessibility = "merchant-Info")
    private WebElement bundleInfoIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Got It']/following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "Got It")
    private WebElement gotItBtnBundle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Bundle your 7-Eleven and restaurant orders.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Bundle your 7-Eleven and restaurant orders']")
    private WebElement BundleOrderMsg;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Only one delivery fee for both orders.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Only one delivery fee for both orders.']")
    private WebElement deliveryFeeBundleOrderMsg;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your items may be delivered by different drivers.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Your items may be delivered by different drivers.']")
    private WebElement deliveryTypeBundleOrderMsg;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Regular']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Regular']")
    private WebElement chooseSize;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Regular Ranch']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Regular Ranch']")
    private WebElement extraDip;


    @iOSXCUITFindBy(accessibility = "button_searchBar")
    @AndroidFindBy(id = "view_searchBarContainer")
    private WebElement clickSearch;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Recent Searches']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Recent Searches']")
    private List<WebElement> visibleRecentSearch;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Large Soft Drink']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Large Soft Drink']")
    private WebElement chooseDrinkType;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Bundle']/following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "bundleIcon")
    private WebElement bundleBtnAfterIncreasingQty;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Store']/parent::android.view.View")
    private WebElement restaurantEle;


    private WebElement searchBar;
    By searchBarAndroid = By.xpath("(//android.view.View[@content-desc='Order Status Bar'])[2]");
    By searchBarIos = By.xpath("(//XCUIElementTypeStaticText[@name='Order Placed'])[2]");
//    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Order Placed'])[2]")
//    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Order Status Bar\"]//following-sibling::android.widget.TextView[1]")

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[2]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='view_searchBarContainer']/following-sibling::android.view.View[2]")
    private WebElement categorylistHorizontalElm7ElevenTabForRestaurant;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[1]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='view_searchBarContainer']/following-sibling::android.view.View[1]")
    private WebElement categorylistHorizontalElm7ElevenTabForRestaurantWithoutBanner;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Search 7-Eleven']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='text_searchBarPlaceholder'][@text='Search 7-Eleven']")
    private List<WebElement> searchBarListFor7Eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Search 7-Eleven') or contains(@name, 'What are you craving?') or contains(@name, \"What're you craving?\") or contains(@name, 'Search')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='text_searchBarPlaceholder']")
    private List<WebElement> searchBarFor7Eleven;

    @iOSXCUITFindBy(accessibility = "button_searchBar")
    @AndroidFindBy(id = "view_searchBarContainer")
    private WebElement searchBarRestaurant;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Again']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Again']")
    private List<WebElement> orderAgainText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[2]")
    @AndroidFindBy(xpath = "//android.widget.EditText[@resource-id='view_searchBarContainer']/following-sibling::android.view.View[2]")
    private WebElement categorylistHorizontalElm7ElevenTabOrderAgain;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='New to Delivery']//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='New to Delivery']//following-sibling:: android.widget.Button")
    private WebElement newToDelivery;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Closed\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Closed' and @visible='true']")
    private WebElement verifyClose;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Opens')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Opens') and @visible='true']")
    private WebElement openAtLabelRestaurant;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='list_cuisines']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='list_cuisines']")
    private WebElement restaurantCategory;

    @AndroidFindBy(id = "button_cuisineItem_american")
    @iOSXCUITFindBy(accessibility = "button_cuisineItem_american")
    private WebElement americaCategory;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='listItem_merchant']")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='listItem_merchant']")
    private List<WebElement> allRestaurents;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Order Again']")
    private List<WebElement> order_again;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='text_deliveryInfo'][contains(@text,'mi')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='text_deliveryInfo'][contains(@label,'mi')]")
    private List<WebElement> restaurantDistanceLabels;

    @AndroidFindBy(id = "button_cuisineItem_burger")
    @iOSXCUITFindBy(accessibility = "button_cuisineItem_burger")
    private WebElement burgerFoodButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='New to Delivery']//preceding-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "ic_arrow_left")
    private WebElement newToBack;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Wood-fired Pizza']//following-sibling::android.view.View")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'Hand-tossed and wood-fired in our brick oven.')])[3]")
    private WebElement productDescription;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Extra Toppings heading']//following-sibling::android.view.View")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Extra Toppings'])[2]//following-sibling::XCUIElementTypeButton")
    private List<WebElement> productModifiers;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='list_cuisines']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='list_cuisines']")
    private WebElement cuisineList;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='list_filters']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='list_filters']")
    private WebElement restaurantList;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='text_deliveryInfo'][contains(@text,'mi')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='text_deliveryInfo'][contains(@label,'mi')][@visible='true']")
    private WebElement distanceAndTimeETA;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@resource-id='image_productImage']/following-sibling::android.view.View[2]")
    @iOSXCUITFindBy(accessibility = "AddComments")
    private WebElement editButtonInPdp;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='image_merchantHeroImage']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[4]//XCUIElementTypeImage[@name='image_merchantHeroImage']")
    private List<WebElement> getResNames;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Fastest near you']/following-sibling::XCUIElementTypeScrollView//XCUIElementTypeOther[@name='listItem_merchant'][1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Fastest near you']/parent::android.view.View/following-sibling::android.view.View//android.view.View[@resource-id='listItem_merchant'])[1]")
    private WebElement resFastest;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$']")
    @iOSXCUITFindBy(accessibility = "$")
    private WebElement opt1;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$$']")
    @iOSXCUITFindBy(accessibility = "$$")
    private WebElement opt2;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$$$']")
    @iOSXCUITFindBy(accessibility = "$$$")
    private WebElement opt3;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='$$$$']")
    @iOSXCUITFindBy(accessibility = "$$$$")
    private WebElement opt4;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Filter by Price\"]")
    @iOSXCUITFindBy(accessibility = "Filter by Price")
    private WebElement filterByPriceSheet;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Apply\"]")
    @iOSXCUITFindBy(accessibility = "Apply")
    private WebElement applyBtn;

    @AndroidFindBy(id = "button_filterItem_price")
    @iOSXCUITFindBy(accessibility = "button_filterItem_price")
    private WebElement priceFilter;

    @AndroidFindBy(xpath = "//android.view.View[@resource-id='text_promotion']//android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='text_promotion'][@visible='true']")
    private WebElement promoMLP;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Clear Filter\" or @text='Clear filter']")
    @iOSXCUITFindBy(accessibility = "Clear Filter")
    private List<WebElement> clearFilter;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Clear Filter\"]/parent::android.view.View[1]/preceding-sibling::android.widget.TextView[contains(@text,'results') or contains(@name,'result')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Clear Filter']/preceding-sibling::XCUIElementTypeStaticText[contains(@name,'results') or contains(@name,'result')]")
    private List<WebElement> newResults;

    @AndroidFindBy(id = "button_filterItem_deals")
    @iOSXCUITFindBy(accessibility = "button_filterItem_deals")
    private WebElement dealFilter;

    @AndroidFindBy(id = "button_filterItem_new")
    @iOSXCUITFindBy(accessibility = "button_filterItem_new")
    private WebElement newFilter;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeScrollView[@name='view_filterList']")
    private WebElement categoryListHorizontal;

    public void theUserAddMultipleProductFromRestaurantProductListPage(int count, String product) throws InterruptedException {
        scrollToText(product);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement plusBtn = androidDriver.findElement(By.xpath("//android.view.View[@resource-id='card_merchantProduct']//android.widget.TextView[@resource-id='text_merchantProductName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_merchantProduct']//android.widget.Button"));
            WebElement plusBtn2;
            for (int i = 1; i <= count; i++) {
                if (i > 1) {
                    WebElement plusBtnStep = androidDriver.findElement(By.xpath("(//android.view.View[@resource-id='iconButton_stepperIncrease'])[2]//android.widget.Button"));
                    plusBtnStep.click();
                    plusBtn2 = androidDriver.findElement(By.xpath("//android.view.View[@resource-id='card_merchantProduct']//android.widget.TextView[@resource-id='text_merchantProductName'][@text='" + product + "']/ancestor::android.view.View[@resource-id='card_merchantProduct']//android.widget.Button[last()]"));
                    plusBtn.click();
                } else {
                    plusBtn.click();
                }
                waitForSeconds(10);
            }
        } else {
            if (orderagainflag == 1) {
                WebElement orderagainplus = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[2]/following-sibling::XCUIElementTypeButton[@name='stepperExpandingPlusButton'][1]"));
                for (int i = 1; i <= count; i++) {
                    if (i > 1) {
                        orderagainplus = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[2]/following-sibling::XCUIElementTypeButton[1]"));
                        orderagainplus.click();
                        WebElement plusBtnStepper = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[2]/following-sibling::XCUIElementTypeButton[last()]"));
                        plusBtnStepper.click();
                    } else {
                        clickElement(orderagainplus);
                    }
                    waitForSeconds(10);
                }

            } else {
                WebElement iosstepper = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]/following-sibling::XCUIElementTypeButton[@name='stepperExpandingPlusButton'][1]"));
                for (int i = 1; i <= count; i++) {
                    if (i > 1) {
                        iosstepper = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]/following-sibling::XCUIElementTypeButton[1]"));
                        iosstepper.click();
                        WebElement plusBtnStepper = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + product + "'])[1]/following-sibling::XCUIElementTypeButton[last()]"));
                        plusBtnStepper.click();
                    } else {
                        clickElement(iosstepper);
                    }
                    waitForSeconds(10);
                }
            }
        }
    }

    public void theUserAddMultipleProductFromRestaurantProductDetailPage(int count, String product) throws InterruptedException {

        scrollToText(product);
        clickElementByName(product);
        waitForSeconds(4);
        for (int i = 1; i < count; i++) {
            clickElement(plusButtonAddToCart);


//            clickElement(addItemToCart.get(0));
//            String imagePath = "src/main/resources/imgElements/AddToCart_QSR.png";
//            WebElement element = findElementByImage(imagePath);
//            element.click();
            waitForSeconds(3);
        }
        if (!addItemToCart.isEmpty()) {
            waitForElementToAppear(15, addItemToCart.get(0));
            clickElement(addItemToCart.get(0));
        }
    }

    public void tapOnItemSelectionWithModifiers() {
        config = Configuration.getInstance().loadConfiguration();
        clickElement(plusButton);
        int count = 0;
        waitForElementToAppear(5, rightArrowFirstModifier, androidDriver);
        if (rightArrowFirstModifier.isDisplayed()) {
            clickElement(rightArrowFirstModifier);
            count++;
        }
        waitForSeconds(5);
        for (int i = 1; i <= 5; i++) {
            if (!rightArrowSecondModifier.isEmpty()) {
                clickElement(rightArrowSecondModifier.get(0));
                count++;
            } else {
                waitForElementToAppear(2, radioBtnModifier.get(0), androidDriver);
                clickElement(radioBtnModifier.get(0));
                break;
            }
        }

        System.out.println("Number of modifiers to save is : " + count);

        for (int i = 1; i <= count; i++) {
            if (!requiredEle.isEmpty()) {
                waitForElementToAppear(2, saveSelectionBtn.get(0), androidDriver);
                clickElement(saveSelectionBtn.get(0));
                System.out.println("save clicked");
            } else if (requiredEle.isEmpty()) {
                break;
            }
        }
        waitForSeconds(3);
        //addtocart element is not in DOM for android
//        clickElement(addTocart);
    }

    public void verifyRestaurantsNotAvailableForPickupMessage() {
        if (!restaurantsNotAvailableForPickupMsg.isEmpty()) {
            Assert.assertTrue(restaurantsNotAvailableForPickupMsg.get(0).isDisplayed(), "'Restaurants not available for pickup' message is displayed as expected");
            Reporter.writeLog("Message : " + restaurantsNotAvailableForPickupMsg.get(0).getText() + " is displayed");
        } else {
            Assert.fail("'Restaurants not available for pickup' message is not displayed");
        }
    }

    public void searchClosedRestaurantAndVerifyNextOpenTimeDisplay(String product) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + product + "']"));
            if (!elements.isEmpty()) {
                System.out.println("Element found without scrolling.");
                waitForSeconds(3);
            } else {
                waitForSeconds(3);
                scrollToText(product);
                waitForSeconds(3);
            }
        } else {
            waitForSeconds(3);
            scrollToText(product);
            waitForSeconds(3);
        }
        List<WebElement> productEle;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            productEle = androidDriver.findElements(By.xpath("//android.view.View[@resource-id='text_productName'][@content-desc='" + product + "']/following-sibling::android.widget.TextView[contains(@text,'Opens')]"));
        } else {
            productEle = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + product + "') and contains(@name,'Opens')][@visible='true']"));
        }

        if (!productEle.isEmpty()) {
            Assert.assertTrue(productEle.get(0).isDisplayed(), "Closed restaurant is displayed with next open time info message: " + productEle.get(0).getText());
            Reporter.writeLog("Message for closed restaurant : '" + productEle.get(0).getText() + "' is displayed");
        } else {
            Assert.fail("Closed restaurant not found");
        }
    }

    public void bannerMessageForClosedRestaurantInRestaurantPage() {
        Assert.assertTrue(!closedMsgInRestaurantPage.isEmpty(), "'This restaurant is currently closed.' is not displayed in restaurant page. ");
    }

    public void clickBackArrowInRestaurantPage() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (!backArrow.isEmpty()) {
                    clickElement(backArrow.get(0));
                    Reporter.writeLog("Clicked back arrow icon in restaurant page");
                } else if (backFromRestaurant.isDisplayed()) {
                    backFromRestaurant.click();
                    Reporter.writeLog("Clicked back arrow icon in restaurant page");
                } else {
                    Assert.fail("Back arrow icon in restaurant page is not available");
                }
            } else {
               if (backFromRestaurant2.isDisplayed()) {
                    backFromRestaurant2.click();
                    Reporter.writeLog("Clicked back arrow icon in restaurant page");
                } else if (backFromRestaurant.isDisplayed()) {
                    backFromRestaurant.click();
                    Reporter.writeLog("Clicked back arrow icon in restaurant page");
                } else {
                    Assert.fail("Back arrow icon in restaurant page is not available");
                }
            }
            waitForSeconds(3);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Back arrow element not found: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("An unexpected exception occurred: " + e.getMessage());
        }
    }

    public void clickOnBackArrowFromRestaurantPage() {
        try {
            clickElement(backArrow.get(0));
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Back arrow element not found: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("An unexpected exception occurred: " + e.getMessage());
        }
    }

    public void userTapsOnSearchBarWithinRestaurant() {
        try {
            clickElement(waitForElementToAppear(10, resSearchBar));
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the restaurant search bar: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyRestaurantClosed() {
        waitForSeconds(5);
        Assert.assertTrue(restaurantClosed.isDisplayed());
        Reporter.writeLog("selected Restaurant is closed currently");
        Reporter.writeLog(restaurantClosed.getText());


    }


    public void clicksOnRestaurantIcon() {
        WebElement ResaurantIcon;
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            ResaurantIcon = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Restaurants' and not(@resource-id='text_title')]"));
            Reporter.writeLog("Android");
        } else {
            ResaurantIcon = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Home']/following-sibling::XCUIElementTypeButton[2]"));

        }
        clickElement(ResaurantIcon);


    }

    public void selectSearchedRestaurant() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(10, searchResultedRestrnt, androidDriver);
        } else {
            waitForElementToAppear(10, searchResultedRestrnt, iosDriver);
        }
        clickElement(searchResultedRestrnt);
        Reporter.writeLog("Searched Restaurant is selected");
    }

    public void verifyRestaurantMenuListingPageDisplay() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForElementToAppear(3, restaurantMenuListPage, androidDriver);
        } else {
            waitForElementToAppear(3, restaurantMenuListPage, iosDriver);
        }
        if (restaurantMenuListPage.isDisplayed()) {
            Assert.assertTrue(restaurantMenuListPage.isDisplayed(), "Restaurant Menu Listing page is displayed");
            Reporter.writeLog("Restaurant Menu Listing page is displayed");
        } else {
            Assert.fail("Restaurant Menu Listing page is not displayed");
        }
    }


    public void deleteMiddlePositionedRestActiveCart() {
        waitForSeconds(2);
//        clickElement(deletingMiddleElement);
        Reporter.writeLog("User try to delete entire cart of middle positioned out of three selected restaurants ");
    }

    public void selectSearchedRestarant() {
//       waitForElementToAppear(10,searchResultedRestrnt,androidDriver);
        if (isElementPresent(10, searchResultedRestrnt)) {
            clickElement(searchResultedRestrnt);
            Reporter.writeLog("Searched Restaurant is selected");
        }
    }

    public void searchForRestaurantFoodItem(String foodItemType) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {


            typeText2(searchRestFoodItem, foodItemType);

        } else {
            waitForElementToAppear(5, searchRestFoodItem, iosDriver);
            searchRestFoodItem.click();
            waitForElementToAppear(searchFieldAfterClick, iosDriver);
            searchFieldAfterClick.click();
            searchFieldAfterClick.sendKeys(foodItemType);
            Actions actions = new Actions(iosDriver);
            actions.sendKeys(Keys.ENTER).perform();

        }
        Reporter.writeLog("Food Items of type " + " " + foodItemType + " " + "are visible to be selected by user");
    }


    public void backToRestaurantPageFromSelRestrt() {
        waitForElementToAppear(5, backbtn_restrt, androidDriver);
        clickElement(backbtn_restrt);
        waitForElementToAppear(5, cancelbtnSearch, androidDriver);
        clickElement(cancelbtnSearch);

        waitForSeconds(3);
    }

    public void goTOActiveCartScreen() {
        waitForElementToAppear(5, backbtn_restrt, androidDriver);
        clickElement(backbtn_restrt);
        waitForSeconds(2);
    }

    public void bannerMessageForOutOfDeliveryRangeRestaurantActiveCart() {
        try {
            SoftAssert sf = new SoftAssert();
            // sf.assertTrue(getWebElement("This store is not available in your area.").isDisplayed(), "Banner message: 'This store is out of delivery range' is displayed on Active cart page");
            sf.assertTrue(outOfDeliveryRangeText.get(0).isDisplayed());
            Reporter.writeLog("Out of delivery range is popup is  displayed in Restaurant page ");


        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: 'This store is out of delivery range.' - " + e.getMessage());
            Assert.fail("Element not found: 'This store is out of delivery range.'");
        }
    }

    public void bannerMessageForOutOfDeliveryRangeRestaurantInRestaurantListingPage() {
        try {
            SoftAssert sf = new SoftAssert();
            // sf.assertTrue(getWebElement("This store is not available in your area.").isDisplayed(), "Banner message: 'This store is out of delivery range' is displayed on Active cart page");
            sf.assertTrue(outOfDeliveryRangeText.get(0).isDisplayed());
            Reporter.writeLog("Out of delivery range is popup is  displayed in checkout page ");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: 'This store is out of delivery range.' - " + e.getMessage());
            Assert.fail("Element not found: 'This store is out of delivery range.'");
        } catch (Exception e) {
            Assert.fail("Unexpected error occurred while checking 'out of delivery range' banner: " + e.getMessage());
        }
    }

    public void selectProductCategory(String categoryName, String restaurentName) {
        waitForSeconds(3); // Allow UI to settle
        WebElement categoryBar;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            categoryBar = androidDriver.findElement(By.xpath(
                    "//android.view.View[@resource-id='view_filterList']"));
        } else {
            // Locate the scrollable category bar below the restaurant title
            categoryBar = iosDriver.findElement(By.xpath(
                    "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[1]"));
        }
        int maxSwipes = 10;
        boolean found = false;
        for (int i = 0; i < maxSwipes; i++) {
            waitForSeconds(1); // Optional small wait between swipes
            try {
                WebElement category;
                if (config.getPlatform().equalsIgnoreCase("android")) {
                    category = androidDriver.findElement(By.xpath(
                            "//android.view.View[@resource-id='view_filterTab_" + categoryName.toLowerCase().replace(" ", "") + "']"));
                } else {
                    category = iosDriver.findElement(By.xpath(
                            "//XCUIElementTypeButton[@name='" + categoryName + "'][@visible='true']"));
                }

                if (isElementVisibleInElement(categoryBar, category)) {
                    waitForSeconds(1);
                    category.click();
                    System.out.println("Category selected: " + categoryName);
                    found = true;
                    break;
                } else {
                    System.out.println("Category found in DOM but not visible. Swiping...");
                    swipeInsideElement(categoryBar);
                }

            } catch (NoSuchElementException e) {
                System.out.println("Category not found yet, swiping...");
                swipeInsideElement(categoryBar);  // Custom swipe method below
            }
        }
        if (!found) {
            throw new RuntimeException("Category '" + categoryName + "' not found after swiping.");
        }
        waitForSeconds(5);
    }

    public void clickPlusIconToSelectAnItem(int count, String itemName) {
        try {
            WebElement plusIcon;
            scrollToText(itemName);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                plusIcon = androidDriver.findElement(By.xpath(
                        "//android.view.View[@resource-id='card_merchantProduct']//android.widget.TextView[@resource-id='text_merchantProductName'][@text='" + itemName + "']/ancestor::android.view.View[@resource-id='card_merchantProduct']//android.widget.Button"));
            } else {
                plusIcon = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + itemName + "'][@visible='true']/following-sibling::XCUIElementTypeButton[@name='stepperExpandingPlusButton']"));
//                       "dummy"));
            }
            for (int i = 1; i <= count; i++) {
                clickElement(plusIcon);
            }

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Plus icon element of an item " + itemName + " is not present");
        } catch (Exception e) {
            Assert.fail("Exception during clicking plus icon of an item " + itemName + "");
        }
    }

    public void verifyDetailsOnRestaurantMenuListingScreen(String restaurantName) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement resImage = androidDriver.findElement(By.xpath("//android.widget.TextView[@resource-id='text_merchantName'][@text='" + restaurantName + "']"));
                WebElement resBackButton = androidDriver.findElement(By.id("iconButton_back"));
                Assert.assertTrue(resImage.isDisplayed(), "Restaurant image is not displayed.");
                Assert.assertTrue(resBackButton.isDisplayed(), "Back button is not displayed.");
            } else {
                scrollUp();
                scrollUp();
                waitForElementToAppear(5, resImageIOS, iosDriver);
                Assert.assertTrue(resImageIOS.isDisplayed(), "iOS restaurant image is not displayed.");
                Assert.assertTrue(backFromRestaurant2.isDisplayed(), "iOS back button is not displayed.");
            }

            Assert.assertTrue(expectedDeliveryTime.isDisplayed(), "Expected delivery time is not displayed.");
            Assert.assertTrue(closingTime.isDisplayed(), "Closing time is not displayed.");
            Assert.assertTrue(restaurantNameEle.isDisplayed(), "Restaurant name element is not displayed.");
            Assert.assertEquals(restaurantNameEle.getText(), restaurantName, "The actual and expected restaurant name are not the same.");
            Reporter.writeLog("Restaurant Name is : " + restaurantNameEle.getText());

            Assert.assertTrue(cuisineType.isDisplayed(), "Cuisine type is not displayed.");
            Assert.assertTrue(resSearchBar.isDisplayed(), "Search bar is not displayed.");
            Assert.assertTrue(resMenuCategories.isDisplayed(), "Menu categories are not displayed.");
            Assert.assertTrue(resMenuItems.isDisplayed(), "Menu items are not displayed.");

            if (!resViewCart.isEmpty()) {
                Reporter.writeLog("View cart is displayed");
                Assert.assertTrue(resViewCart.get(0).isDisplayed(), "View cart button is not displayed.");
                Assert.assertTrue(itemsCountOnViewCart.isDisplayed(), "Item count on view cart is not displayed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Exception in verifying restaurant menu listing screen: " + e.getMessage());
            Assert.fail("Failed to verify restaurant menu listing screen due to exception: " + e.getMessage());
        }
    }

    public void userScrollAndTapsOnNames(String name) {
        try {
            waitForSeconds(3);
            scrollToText(name);
            waitForSeconds(3);
            elementToCenter(name);
            waitForSeconds(3);
            clickElementByName(name);
            waitForSeconds(3);
        } catch (Exception e) {
            Reporter.writeLog("Scroll is not working: " + e.getMessage());
            throw new RuntimeException("Scroll is not working", e);
        }
    }

    //Nishanka
    public void clickUpArrowOfOrderDetails(String name) {
        WebElement upArrow;
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                upArrow = androidDriver.findElement(By.xpath(
                        "//android.widget.TextView[@text='" + name + "']/following-sibling::android.widget.ImageView[1]"));
                upArrow.click();
                Reporter.writeLog("Clicked on the " + name + " Up Arrow icon in Android.");
            } else {
                upArrow = iosDriver.findElement(By.xpath(
                        "//XCUIElementTypeStaticText[@name='" + name + "']/following-sibling::XCUIElementTypeImage[1]"));
                upArrow.click();
                Reporter.writeLog("Clicked on the " + name + " Up Arrow icon in iOS.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the " + name + " Up Arrow icon: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clickDownArrowOfOrderDetails(String name) {
        WebElement downArrow;
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                downArrow = androidDriver.findElement(By.xpath(
                        "//android.widget.TextView[@text='" + name + "']/following-sibling::android.widget.ImageView[1]"));
                downArrow.click();
                Reporter.writeLog("Clicked on the " + name + " down arrow icon in Android.");
            } else {
                downArrow = iosDriver.findElement(By.xpath(
                        "//XCUIElementTypeStaticText[@name='" + name + "']/following-sibling::XCUIElementTypeImage[1]"));
                downArrow.click();
                Reporter.writeLog("Clicked on the " + name + " down arrow icon in iOS.");
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the " + name + " down arrow icon: " + e.getMessage());
            e.printStackTrace();
        }
    }

    //adding more items in view cart to bundle the order
    public void addMoreItems() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, addItemsNowBtn, androidDriver);
                clickElement(addItemsNowBtn);
                waitForSeconds(2);
            } else {
                waitForSeconds(5);
                // iOS doesn't allow direct click on addmoreItems, so use coordinate-based tap
                int x = 0;
                int y = 349;
                iosDriver.executeScript("mobile: tap", Map.of("x", x, "y", y));
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void bundeleBtn() {
        try {
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                scrollToWebElementiOS("Continue to Checkout");
            } else {
                scrollToText("Continue to Checkout");
            }
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, bundleBtn, androidDriver);
                clickElement(bundleBtn);
              //  waitForSeconds(2);
            } else {
                waitForElementToAppear(5, bundleBtn, iosDriver);
                clickElement(bundleBtn);
               // waitForSeconds(2);
            }
            waitForSeconds(7);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void anyItemsNowButton() {

        SoftAssert softAssert = new SoftAssert();
        try {
            softAssert.assertFalse(addItemsNowBtn.isDisplayed(), "Expected element 'Any Items Now' should not to be visible");
            Reporter.writeLog("No such element found on cart screen as expected ");
        } catch (Exception e) {
            Reporter.writeLog(e.getMessage());
        }
    }

    public void validateCheckoutForDeliveryAddress(String deliveryAddress) {
        try {
            String delivery_Address = deliveryAddressQsr.getText();
            String[] words = deliveryAddress.split(",");
            Assert.assertEquals(delivery_Address, words[0], "The displayed address is the same as user's saved address.");
            Reporter.writeLog("Delivery address validation passed.");
        } catch (AssertionError ae) {
            Reporter.writeLog("Assertion failed: " + ae.getMessage());
            throw ae;  // re-throw if you want test to fail
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while validating delivery address: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clickOnRestaurantSubcategoryCategory(String subcategory) {
        waitForSeconds(10);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String restaurantName = RunTimeData.getData("Restaurant_Name", String.class);
            System.out.println("Restaurant name is : " + restaurantName);
            Reporter.writeLog("Restaurant name is : " + restaurantName);
            int maxRetries = 10;
            int retryCount = 0;
            while (getWebElements(subcategory).isEmpty() && retryCount < maxRetries) {
                if (orderAgainText.isEmpty()) {
                    swipeHorizontallyAndroid(categorylistHorizontalElm7ElevenTab, "left");
                    retryCount++;
                    waitForSeconds(2);
                } else {
                    swipeHorizontallyAndroid(categorylistHorizontalElm7ElevenTabOrderAgain, "left");
                    retryCount++;
                    waitForSeconds(2);
                }
            }
            waitForSeconds(2);
            clickElement(getWebElement(subcategory));
            waitForSeconds(10);

        } else {

            if (verifyOrderAgainDisplayed()) {
                orderagainflag = 1;
                Reporter.writeLog("Order again is displayed,xpath is adjusted");
            } else {
                Reporter.writeLog("Order again is not displayed,xpath is not adjusted");
                orderagainflag = 0;
            }
            int maxSwipes = 8;
            boolean found = false;
            for (int i = 0; i < maxSwipes; i++) {
                try {
                    String subcategory_lowercase = subcategory.toLowerCase();
                    swipeHorizontallyIOS(categoryListHorizontal, "left");
                    WebElement element = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='button_filterTab_" + subcategory_lowercase + "']"));
                    Point location = element.getLocation();
                    int elementX = location.getX();
                    Dimension screenSize = iosDriver.manage().window().getSize();
                    int screenWidth = screenSize.getWidth();
                    System.out.println("Element X: " + elementX + ", Screen width: " + screenWidth);
                    if (elementX >= 0 && elementX <= screenWidth) {
                        element.click();
                        found = true;
                        break;
                    }
                } catch (NoSuchElementException | ElementClickInterceptedException e) {
                    // Optional logging
                }
                // Always perform swipe if not found/clicked yet

                if (orderAgainText.isEmpty()) {
                    WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[1]")); // or your specific section
                    swipeHorizontallyIOS(scrollSection, "left");
                } else {
                    WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[2]")); // or your specific section
                    swipeHorizontallyIOS(scrollSection, "left");
                }
            }
            if (!found) {
                throw new RuntimeException("Subcategory '" + subcategory + "' not found on screen.");
            }
        }


    }

    public void messageValidationBundle() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, bundleInfoIcon, androidDriver);
                clickElement(bundleInfoIcon);
                Assert.assertTrue(BundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + BundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryFeeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryFeeBundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryTypeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryTypeBundleOrderMsg.getText() + " is displayed");
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, bundleInfoIcon, iosDriver);
                clickElement(bundleInfoIcon);
                Assert.assertTrue(BundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + BundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryFeeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryFeeBundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryTypeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryTypeBundleOrderMsg.getText() + " is displayed");
                waitForSeconds(2);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clickonGotItBtn() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, gotItBtnBundle, androidDriver);
                clickElement(gotItBtnBundle);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, gotItBtnBundle, iosDriver);
                clickElement(gotItBtnBundle);
                waitForSeconds(2);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void userScrollAndSelectRestaurant(String name) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + name + "']"));
                if (!elements.isEmpty()) {
                    System.out.println("Element found without scrolling.");
                    waitForSeconds(3);
                    clickElementByName(name);
                    waitForSeconds(3);
                } else {
                    waitForSeconds(3);
                    scrollToTextForRestaurant(name);
                    waitForSeconds(3);
                    clickElementByName(name);
                    waitForSeconds(3);
                }

            } else {
                waitForSeconds(1);
                scrollToTextForRestaurant(name);
                waitForSeconds(1);
                WebElement restaurantName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + name + "')][@visible='true']"));
                restaurantName.click();
                //clickElementByName(name);
                waitForSeconds(1);

            }
        } catch (Exception e) {
            Reporter.writeLog("Restaurant / Category is not available: " + e.getMessage());
            throw new RuntimeException("Restaurant / Category is not available: ", e);
        }
    }

    public void tapOnRestaurantName(String name) {
        try {
            waitForSeconds(2);
            List<WebElement> elements = null;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + name + "']"));
            }
            else {
//                elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='" + name + "'][@visible='true'][@label='" + name + "']"));
                elements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + name + "')][@visible='true']"));

            }
            if (!elements.isEmpty()) {
                Reporter.writeLog("Element found without scrolling.");
                elements.get(0).click();
            } else {
                scrollToTextForRestaurant(name);
                waitForSeconds(1);
                clickElementByName(name);
            }
            waitForSeconds(3);
        } catch (Exception e) {
            Reporter.writeLog("Restaurant / Category is not available: " + e.getMessage());
            throw new RuntimeException("Restaurant / Category is not available: ", e);
        }
    }

    public void selectRestaurant(String restaurantName) {
        try {
            WebElement name1, name2;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']"));

                if (!elements.isEmpty()) {
                    System.out.println("Element found without scrolling.");
                    waitForSeconds(3);
                    name1 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']"));
                    name1.click();
                    waitForSeconds(3);
                } else {
                    waitForSeconds(3);
                    scrollToText(restaurantName);
                    waitForSeconds(3);
                    name1 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']"));
                    name1.click();
                    waitForSeconds(3);
                }

            } else {
                waitForSeconds(3);
                scrollToText(restaurantName);
                waitForSeconds(3);
                name2 = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + restaurantName + "')][@visible='true']"));
                name2.click();
                waitForSeconds(3);
            }

        } catch (Exception e) {
            Reporter.writeLog("Restaurant / Category is not available: " + e.getMessage());
            throw new RuntimeException("Restaurant / Category is not available: ", e);
        }
    }

    public void addProductWithModifiers(String product) throws InterruptedException {
        scrollToText(product);
        clickElementByName(product);
        waitForSeconds(4);
        clickElement(plusButtonAddToCart);
        waitForSeconds(3);
        clickElement(chooseSize);
        waitForSeconds(3);
        clickElement(extraDip);
        waitForSeconds(3);

        if (!addItemToCart.isEmpty()) {
            waitForElementToAppear(15, addItemToCart.get(0));
            clickElement(addItemToCart.get(0));
        }
    }


    public void clickOnSearch() {
        try {
            clickSearch.click();
            Reporter.writeLog("Clicked on search successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on search: " + e.getMessage());
        }
    }

    public void orderStatusBarValidation() {
        config = Configuration.getInstance().loadConfiguration();
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                if (isElementVisible(10, searchBarAndroid, searchBarAndroid)) {
                    Reporter.writeLog("Order status bar is visible for store items");
                } else {
                    Reporter.writeLog("Order status bar is not visible for store items in order status screen");
                    Assert.fail("Order status bar is not visible for store items in order status screen");
                }
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                if (isElementVisible(10, searchBarIos, searchBarIos)) {
                    Reporter.writeLog("Order status bar is visible for store items");
                } else {
                    Reporter.writeLog("Order status bar is not visible for store items in order status screen");
                    Assert.fail("Order status bar is not visible for store items in order status screen");
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to locate element: " + e.getMessage());
        }
    }

    public void validateRestaurantCart(String restaurantName) {

        try {
            WebElement name1, name2;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']"));

                if (!elements.isEmpty()) {
                    System.out.println("Element found without scrolling.");
                    waitForSeconds(3);
                    name1 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']"));
                    Reporter.writeLog("Restaurant is displayed in cart screen" + name1.getText());
                    waitForSeconds(3);
                } else {
                    waitForSeconds(3);
                    scrollToText(restaurantName);
                    waitForSeconds(3);
                    name1 = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']"));
                    Reporter.writeLog("Restaurant is displayed in cart screen" + name1.getText());
                    waitForSeconds(3);
                }

            } else {
                waitForSeconds(3);
                scrollToText(restaurantName);
                waitForSeconds(3);
                name2 = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + restaurantName + "')][@visible='true']"));
                Reporter.writeLog("Restaurant is displayed in cart screen" + name2.getText());
                waitForSeconds(3);
            }

        } catch (Exception e) {
            Reporter.writeLog("Restaurant is not displayed in cart screen" + e.getMessage());
            throw new RuntimeException("Restaurant is not displayed in cart screen", e);
        }

    }

    public void addProductWithModifiersForRestaurant(String product, String modifiers) throws InterruptedException {
        scrollToText(product);
        clickElementByName(product);
        waitForSeconds(4);
        //clickElement(plusButtonAddToCart);
        // waitForSeconds(3);

        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> modifier = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + modifiers + "']"));
            if (!modifier.isEmpty()) {
                waitForElementToAppear(15, modifier.get(0));
                clickElement(modifier.get(0));
            }
        } else {
            List<WebElement> modifier = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@label='" + modifiers + "'][@visible='true']"));
            if (!modifier.isEmpty()) {
                waitForElementToAppear(15, modifier.get(0));
                clickElement(modifier.get(0));
            }
        }
        waitForSeconds(3);
        if (!addItemToCart.isEmpty()) {
            waitForElementToAppear(15, addItemToCart.get(0));
            clickElement(addItemToCart.get(0));
        }
    }


    public void bundeleBtnAfterIncreasingProductQty() {
        try {
            waitForSeconds(10);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, bundleBtnAfterIncreasingQty, androidDriver);
                clickElement(bundleBtnAfterIncreasingQty);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, bundleBtnAfterIncreasingQty, iosDriver);
                clickElement(bundleBtnAfterIncreasingQty);
                waitForSeconds(2);
            }
            waitForSeconds(7);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void add711ItemsInRestaurantPageForBundle(int productNum) {

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                for (int i = 1; i <= productNum; i++) {

                    List<WebElement> plusButton = androidDriver.findElements(
                            By.xpath("//android.widget.TextView[@text='Bundle with 7-Eleven items']//parent::android.view.View//following-sibling::android.view.View[2]//child::android.view.View//android.widget.Button")
                    );

                    if (!plusButton.isEmpty()) {
                        // Click on the first available plus button
                        clickElement(plusButton.get(i - 1));

                        // Attempt to find and click on the "Add to Cart" button
                        if (!getWebElements("Add to Cart").isEmpty()) {
                            clickElement(getWebElement("Add to Cart"));
                        }

                        waitForSeconds(10); // used hardcoded wait to stabilize the UI
                        Reporter.writeLog("Added 1 711 product to the cart for bundling with restaurant items");

                    } else {
                        // If the plus button is not found, scroll and try again
                        Reporter.writeLog("Product is either out of stock or unavailable and hence scrolling down");
                    }
                }
            } else {
                // iOS implementation
                for (int i = 1; i <= productNum; i++) {
                    List<WebElement> plusButton = iosDriver.findElements(
                            By.xpath("//XCUIElementTypeOther[@name='add-ons-banner']/following-sibling::XCUIElementTypeScrollView[2]//XCUIElementTypeOther/XCUIElementTypeButton[@name='stepperExpandingPlusButton']")
                    );

                    if (!plusButton.isEmpty()) {
                        clickElement(plusButton.get(0));
                        if (!getWebElements("Add to Cart").isEmpty()) {
                            clickElement(getWebElement("Add to Cart"));
                        }
                        Reporter.writeLog("Added 1 711 product to the cart for bundling with restaurant items");
                    } else {
                        Reporter.writeLog("Product is either out of stock or unavailable ");
                    }
                }
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void clickOnRestaurantSubcategoryCategoryWithbanner(String subcategory) {
        waitForSeconds(10);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String restaurantName = RunTimeData.getData("Restaurant_Name", String.class);
            System.out.println("Restaurant name is : " + restaurantName);
            Reporter.writeLog("Restaurant name is : " + restaurantName);
            int maxRetries = 10;
            int retryCount = 0;
            while (getWebElements(subcategory).isEmpty() && retryCount < maxRetries) {
                swipeHorizontallyAndroid(categorylistHorizontalElm7ElevenTabForRestaurant, "left");
                retryCount++;
                waitForSeconds(2);
            }

            waitForSeconds(2);
            clickElement(getWebElement(subcategory));
            waitForSeconds(10);

        } else {

            int maxSwipes = 6;
            boolean found = false;
            for (int i = 0; i < maxSwipes; i++) {
                try {
                    WebElement element = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@label='" + subcategory + "']"));
                    Point location = element.getLocation();
                    int elementX = location.getX();
                    Dimension screenSize = iosDriver.manage().window().getSize();
                    int screenWidth = screenSize.getWidth();
                    System.out.println("Element X: " + elementX + ", Screen width: " + screenWidth);
                    if (elementX >= 0 && elementX <= screenWidth) {
                        element.click();
                        found = true;
                        break;
                    }
                } catch (NoSuchElementException | ElementClickInterceptedException e) {
                    // Optional logging
                }
                // Always perform swipe if not found/clicked yet
                WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[1]")); // or your specific section
                swipeHorizontallyIOS(scrollSection, "left");
            }
            if (!found) {
                throw new RuntimeException("Subcategory '" + subcategory + "' not found on screen.");
            }
        }
    }

    public void tapOnAddMoreItemFromCart() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                JavascriptExecutor js = (JavascriptExecutor) androidDriver;
                Map<String, Object> clickParams = new HashMap<>();
                clickParams.put("x", 450);
                clickParams.put("y", 1100);
                js.executeScript("mobile: clickGesture", clickParams);

            } else {
                waitForSeconds(5);
                JavascriptExecutor js = (JavascriptExecutor) iosDriver;
                Map<String, Object> tapObject = new HashMap<>();
                tapObject.put("x", 222);
                tapObject.put("y", 441);
                js.executeScript("mobile: tap", tapObject);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void bundleValidationForClosedRestaurant() {
        try {

//            if (contact_SupportButton.isDisplayed()) {
//                Assert.assertTrue(true);
//                Reporter.writeLog("Message : " + BundleOrderMsg.getText() + " is displayed");
//            }


            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, bundleInfoIcon, androidDriver);
                clickElement(bundleInfoIcon);
                Assert.assertTrue(BundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + BundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryFeeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryFeeBundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryTypeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryTypeBundleOrderMsg.getText() + " is displayed");

            } else {
                waitForElementToAppear(5, bundleInfoIcon, iosDriver);
                clickElement(bundleInfoIcon);
                Assert.assertTrue(BundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + BundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryFeeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryFeeBundleOrderMsg.getText() + " is displayed");
                Assert.assertTrue(deliveryTypeBundleOrderMsg.isDisplayed(), "Bundle your 7-Eleven and restaurant orders.");
                Reporter.writeLog("Message : " + deliveryTypeBundleOrderMsg.getText() + " is displayed");

            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clickOnRestaurantSubcategoryCategoryWithoutBanner(String subcategory) {
        waitForSeconds(10);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String restaurantName = RunTimeData.getData("Restaurant_Name", String.class);
            System.out.println("Restaurant name is : " + restaurantName);
            Reporter.writeLog("Restaurant name is : " + restaurantName);
            int maxRetries = 10;
            int retryCount = 0;
            while (getWebElements(subcategory).isEmpty() && retryCount < maxRetries) {
                swipeHorizontallyAndroid(categorylistHorizontalElm7ElevenTabForRestaurantWithoutBanner, "left");
                retryCount++;
                waitForSeconds(2);
            }

            waitForSeconds(2);
            clickElement(getWebElement(subcategory));
            waitForSeconds(10);

        } else {

            int maxSwipes = 6;
            boolean found = false;
            for (int i = 0; i < maxSwipes; i++) {
                try {
                    WebElement element = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@label='" + subcategory + "']"));
                    Point location = element.getLocation();
                    int elementX = location.getX();
                    Dimension screenSize = iosDriver.manage().window().getSize();
                    int screenWidth = screenSize.getWidth();
                    System.out.println("Element X: " + elementX + ", Screen width: " + screenWidth);
                    if (elementX >= 0 && elementX <= screenWidth) {
                        element.click();
                        found = true;
                        break;
                    }
                } catch (NoSuchElementException | ElementClickInterceptedException e) {
                    // Optional logging
                }
                // Always perform swipe if not found/clicked yet
                WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[1]")); // or your specific section
                swipeHorizontallyIOS(scrollSection, "left");
            }
            if (!found) {
                throw new RuntimeException("Subcategory '" + subcategory + "' not found on screen.");
            }
        }
    }

    public void clickRestaurantAgain() {
        Assert.assertTrue(restaurantEle.isDisplayed(), "Restaurant element not visible to click!");
        restaurantEle.click();
    }

    public void userSearchAndSelectClosedRestaurant(String name) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> elements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='" + name + "']"));
                if (!elements.isEmpty()) {
                    System.out.println("Element found without scrolling.");
                    waitForSeconds(3);
                    clickElementByName(name);
                    waitForSeconds(3);
                } else {
                    waitForSeconds(3);
                    scrollToTextForRestaurant(name);
                    waitForSeconds(3);
                    clickElementByName(name);
                    waitForSeconds(3);
                }

            } else {

                //searchBar.sendKeys(item);
                if (!searchBarListFor7Eleven.isEmpty()) {
                    typeText(searchBarFor7Eleven.get(0), name);
                    Actions actions = new Actions(iosDriver);
                    actions.sendKeys(Keys.ENTER).perform();
                } else {
                    waitForElementToAppear(searchBarRestaurant, iosDriver);
                    searchBarRestaurant.click();
                    waitForElementToAppear(searchFieldAfterClick, iosDriver);
                    searchFieldAfterClick.sendKeys(name);
                    Actions actions = new Actions(iosDriver);
                    actions.sendKeys(Keys.ENTER).perform();
                }

                userScrollAndSelectRestaurant(name);
//                waitForSeconds(3);
//                scrollToTextForRestaurant(name);
//                waitForSeconds(3);
//                WebElement restaurantName = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + name + "'][@visible='true']"));
//                restaurantName.click();
//                //clickElementByName(name);
//                waitForSeconds(3);

            }
        } catch (Exception e) {
            Reporter.writeLog("Restaurant / Category is not available: " + e.getMessage());
            throw new RuntimeException("Restaurant / Category is not available: ", e);
        }
    }

    public void tapAnyPartOfTheScreenRandomlyToClosePopup() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                JavascriptExecutor js = (JavascriptExecutor) androidDriver;
                Map<String, Object> clickParams = new HashMap<>();
                clickParams.put("x", 664);
                clickParams.put("y", 664);
                js.executeScript("mobile: clickGesture", clickParams);

            } else {
                waitForSeconds(5);
                JavascriptExecutor js = (JavascriptExecutor) iosDriver;
                Map<String, Object> tapObject = new HashMap<>();
                tapObject.put("x", 664);
                tapObject.put("y", 664);
                js.executeScript("mobile: tap", tapObject);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyNewDeliverySection() {
        try {
            waitForElementToAppear(10, newToDelivery);
            Assert.assertTrue(newToDelivery.isDisplayed());
            clickElement(newToDelivery);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyRestaurentIsAvailableInSearchResult(String restaurantName) {
        try {
            WebElement searchRestaurent;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                waitForElementToAppear(50, searchRestaurent = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']//parent::android.view.View")));
            } else {
                waitForElementToAppear(50, searchRestaurent = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + restaurantName + "')][@visible='true']")));
            }
            Assert.assertTrue(searchRestaurent.isDisplayed(), "Search " + restaurantName + " Restaurant is not available in Search result");
        } catch (Exception e) {
            Reporter.writeLog("Element is not visible" + e.getMessage());
            e.printStackTrace();
        }
    }

    @iOSXCUITFindBy(accessibility = "button_cuisineItem_american")
    @AndroidFindBy(id = "button_cuisineItem_american")
    private WebElement verifycategory1;

    @iOSXCUITFindBy(accessibility = "button_cuisineItem_burger")
    @AndroidFindBy(id = "button_cuisineItem_burger")
    private WebElement verifycategory2;


    public void verifyCategoryList() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Now")) {

                Reporter.writeLog("7NOW: Verifying category list.");

                assertEquals(verifycategory1.getText(), "American",
                        "Category 1 text does not match expected value.");
                assertEquals(verifycategory2.getText(), "American",
                        "Category 2 text does not match expected value.");
            } else {

                Reporter.writeLog("7-ELEVEN: Category verification skipped as per requirement.");
            }

        } catch (AssertionError | Exception e) {
            Reporter.writeLog("Error in verifyCategoryList(): " + e.getMessage());
            Assert.fail("Failed during category list verification: " + e.getMessage());
        }
    }


    @AndroidFindBy(xpath = "//android.view.View[@resource-id='listItem_merchant']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeOther[@name='listItem_merchant'][@visible='true']")
    private List<WebElement> restaurantcard;

    public void verifyrestaurantcard() {
        if (!restaurantcard.isEmpty()) {
            Reporter.writeLog("Restaurant card has been verified");
        } else {
            Reporter.writeLog("Restaurant card is not verified");
        }

    }

    public void verifyrestaurantcardDetails(String image, String name, String offer) {

        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {

                // Dynamic XPaths
                String nameXpath = "//android.widget.TextView[@resource-id='text_merchantName'][@text='" + name + "']";
                String imageXpath = "//android.view.View[@resource-id='image_merchantHeroImage'][@content-desc='" + image + "']";
                String offerXpath = "//android.view.View[@resource-id='text_promotion']//android.widget.TextView[@text='" + offer + "']";
//                String distXpath = "//android.widget.TextView[@text='" + distance + "']";
                String distXpath = "//android.widget.TextView[@resource-id='text_merchantName'][@text='" + name + "']/following-sibling::android.widget.TextView[@resource-id='text_deliveryInfo']";

                Reporter.writeLog("Generated Name XPath: " + nameXpath);
                Reporter.writeLog("Generated Image XPath: " + imageXpath);
                Reporter.writeLog("Generated Offer XPath: " + offerXpath);
                Reporter.writeLog("Generated Offer XPath: " + distXpath);

                // Locate elements
                WebElement nameElement = androidDriver.findElement(By.xpath(nameXpath));
                WebElement imageElement = androidDriver.findElement(By.xpath(imageXpath));
                WebElement offerElement = androidDriver.findElement(By.xpath(offerXpath));
                WebElement distElement = androidDriver.findElement(By.xpath(distXpath));

                // Assertions
                Assert.assertTrue(nameElement.isDisplayed(), "Restaurant name not displayed");
                Assert.assertTrue(imageElement.isDisplayed(), "Restaurant image not displayed");
                Assert.assertTrue(offerElement.isDisplayed(), "Offer category not displayed");
                Assert.assertTrue(distElement.isDisplayed(), "distance not displayed");


                Reporter.writeLog("Restaurant card validated successfully: " + name);

            } else {

                // iOS XPaths (if needed)
                String nameXpath = "//XCUIElementTypeStaticText[@name='text_merchantName'][@label='" + name + "'][@visible='true']";
//                String imageXpath = "//XCUIElementTypeOther[@name=\"" + image + "\"]/XCUIElementTypeOther/XCUIElementTypeImage";
                String offerXpath = "//XCUIElementTypeStaticText[@name='text_promotion'][@label='" + offer + "'][@visible='true']";

//                Reporter.writeLog("Generated iOS XPaths: " + nameXpath + " | " + imageXpath + " | " + offerXpath);

                WebElement nameElement = iosDriver.findElement(By.xpath(nameXpath));
//                WebElement imageElement = iosDriver.findElement(By.xpath(imageXpath));
                WebElement offerElement = iosDriver.findElement(By.xpath(offerXpath));

                Assert.assertTrue(nameElement.isDisplayed(), "Restaurant name not displayed on iOS");
//                Assert.assertTrue(imageElement.isDisplayed(), "Restaurant image not displayed on iOS");
                Assert.assertTrue(offerElement.isDisplayed(), "Offer category not displayed on iOS");

                Reporter.writeLog("Restaurant card validated successfully (iOS): " + name);
            }

        } catch (NoSuchElementException e) {
            Reporter.writeLog(" Element not found: " + e.getMessage());
            Assert.fail("Element not found: " + e.getMessage());

        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog(" Unexpected error: " + e.getMessage());
            Assert.fail("Unexpected exception: " + e.getMessage());
        }
    }

    public void verifynexttime(String openTime) {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {


                String openTimeXpath = "//android.widget.TextView[@text=\"" + openTime + "\"]";

                Reporter.writeLog("Generated Open Time XPath: " + openTimeXpath);

                // Find element
                WebElement openTimeElement = androidDriver.findElement(By.xpath(openTimeXpath));

                // Assert
                Assert.assertTrue(openTimeElement.isDisplayed(), "Open time text not displayed");

                Reporter.writeLog("Open time displayed: " + openTimeElement.getText());
            } else {

                String openTimeXpath = "//XCUIElementTypeStaticText[@name='" + openTime + "'][@visible='true']";

                Reporter.writeLog("Generated iOS Open Time XPath: " + openTimeXpath);

                WebElement openTimeElement = iosDriver.findElement(By.xpath(openTimeXpath));

                Assert.assertTrue(openTimeElement.isDisplayed(), "Open time text not displayed on iOS");

                Reporter.writeLog("Open time displayed (iOS): " + openTimeElement.getText());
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

    public void verifiesSwipeFunctionalityForRestaurantCategories() {
        try {
            waitForElementToAppear(20, restaurantCategory);
            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(restaurantCategory));
            Reporter.writeLog("Starting horizontal swipe verification...");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(restaurantCategory, "left");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                swipeHorizontallyIOS(restaurantCategory, "left");
            }
            Reporter.writeLog("Swiped right to end");
            // Then swipe left
//            WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[contains(@name,'Search')]//following-sibling::XCUIElementTypeScrollView[1]")); // or your specific section
//            swipeHorizontallyIOS(scrollSection, "left");

            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(restaurantCategory, "right");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                swipeHorizontallyIOS(restaurantCategory, "right");
            }
            Reporter.writeLog("Swiped left to end");
            Reporter.writeLog("Swipe functionality verified successfully!");

            clickElement(americaCategory);
            Reporter.writeLog("Clicking on Category is working.");

        } catch (Exception e) {
            Reporter.writeLog("Swipe verification failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyScrollFunctionForRestaurantsOnRestaurantLandingPage() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollUp();
            Reporter.writeLog("Scroll up is working fine.");
            scrollDown();
            Reporter.writeLog("Scroll down is working fine");
        } else {
            scrollToWebElementiOS("Closed");
        }

    }


    public void verifiesRestaurantIsCurrentlyClosedAndAlsoVerifiesTheOpeningTime() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            scrollToText("Closed");
            if(verifyClose.isDisplayed()) {
                Assert.assertTrue(verifyClose.isDisplayed(), "Closed label is not displayed for the specific restaurant.");
                Reporter.writeLog("Closed label is displayed for the specific restaurant.");

                Assert.assertTrue(openAtLabelRestaurant.getText().contains("Opens"), "Restaurant 'Opens at__' label is not displayed.");
                Reporter.writeLog("Restaurant 'Opens at__' label is displayed.");
            } else {
                Reporter.writeLog("Restaurant is Open. Skipping 'Closed / Opens at' validation.");
            }
        } else {
            if(verifyClose.isDisplayed()) {
                scrollDownToElement(openAtLabelRestaurant);
                Assert.assertTrue(verifyClose.isDisplayed(), "Closed label is not displayed for the specific restaurant.");
                Reporter.writeLog("Closed label is displayed for the specific restaurant.");
            } else {
                Reporter.writeLog("Restaurant is Open. Skipping 'Closed / Opens at' validation.");
            }
        }
    }

    public void clickOnProductToViewPDP(String prodName) {
        try {
//            WebElement prod;
//
//            if (config.getPlatform().equalsIgnoreCase("android")) {
//                prod = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + prodName + "']"));
//
//            } else {
//                prod = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + prodName + "'])[1]"));
//            }
//            clickElement(prod);
            waitForElementToAppear(10, getWebElement(prodName));
            clickElement(getWebElement(prodName));
            Reporter.writeLog("Successfully clicked on product: " + prodName);

        } catch (Exception e) {
            Reporter.writeLog("Failed to click on product: " + prodName);
            e.printStackTrace();
        }
    }

    public void clickOnOtherRestaurant() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            for (int i = 1; i <= allRestaurents.size(); i = i + 2) {
                WebElement currentRestaurentName;
                waitForElementToAppear(20, allRestaurents.get(i - 1));
                WebElement restaurantName = androidDriver.findElement(By.xpath("(//android.view.View[@resource-id='listItem_merchant'])[" + i + "]//android.widget.TextView[@resource-id='text_merchantName']"));

                if (restaurantName.getText().contains("Opens at")) {
                    WebElement closedRestaunrantName = androidDriver.findElement(By.xpath("(//android.view.View[@resource-id='listItem_merchant'])[" + i + "]//android.widget.TextView[@resource-id='text_deliveryInfo']"));
                    Reporter.writeLog("Restaurant is closed");
                    currentRestaurentName = closedRestaunrantName;
                } else {
                    currentRestaurentName = restaurantName;
                }

                Reporter.writeLog("Restaurant name is : " + currentRestaurentName.getText());
                String name = currentRestaurentName.getText();
                if (currentRestaurentName.getText().equalsIgnoreCase("Laredo Taco Company")) {
                    Reporter.writeLog("Laredo Taco Company restaurant is displaying");
                } else {
                    Reporter.writeLog(currentRestaurentName.getText() + " restaurant is available along with 'Laredo Taco Company' restaurant");
                }
                waitForElementToAppear(20, allRestaurents.get(i));
                clickElement(allRestaurents.get(i));
                clickBackArrowInRestaurantPage();
            }
        } else {
            for (int i = 1; i <= allRestaurents.size() / 2; i++) {
                WebElement currentRestaurentName;
                waitForElementToAppear(20, allRestaurents.get(i-1));
                WebElement restaurantName = iosDriver.findElement(By.xpath("(//XCUIElementTypeOther[@name='listItem_merchant'])[" + i + "]/XCUIElementTypeStaticText[@name='text_merchantName']"));

                if (restaurantName.getText().contains("Opens at")) {
                    int j=i+1;
                    WebElement closedRestaunrantName = iosDriver.findElement(By.xpath("(//XCUIElementTypeOther[@name='listItem_merchant'])[" + j + "]/XCUIElementTypeStaticText[@name='text_deliveryInfo']"));
                    Reporter.writeLog("Restaurant is closed");
                    currentRestaurentName = closedRestaunrantName;
                } else {
                    currentRestaurentName = restaurantName;
                }

                Reporter.writeLog("Restaurant name is : " + currentRestaurentName.getText());
                String name = currentRestaurentName.getText();
                if (currentRestaurentName.getText().equalsIgnoreCase("Laredo Taco Company")) {
                    Reporter.writeLog("Laredo Taco Company restaurant is displaying");
                } else {
                    Reporter.writeLog(currentRestaurentName.getText() + " restaurant is available along with 'Laredo Taco Company' restaurant");
                }
                waitForElementToAppear(20, allRestaurents.get(i - 1));
                clickElement(allRestaurents.get(i - 1));
                clickBackArrowInRestaurantPage();
            }
        }
    }

    public boolean verifyOrderAgainDisplayed() {
        waitForSeconds(2);
        boolean orderagain;
        if (!orderAgainText.isEmpty()) {
            orderagain = true;
            Reporter.writeLog("Order again is displayed");
        } else {
            Reporter.writeLog("Order again is not displayed");
            orderagain = false;
        }
        return orderagain;

    }

    public WebElement validateScreen(String name, String title) {
        WebElement element = null;
        try {
            isContentOrTextDisplayedOnScreen(title);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                element = androidDriver.findElement(By.xpath(String.format("//*[./*[contains(@content-desc,'%s') or contains(@text,'%s')]]//(//*[contains(@content-desc,'%s') or contains(@text,'%s')])", title, title, name, name)));
            } else {
                element = iosDriver.findElement(By.xpath(String.format("//*[.//*[@label='%s'] or @label='%s']//following-sibling::*//*[contains(@label,'%s')][@visible='true']", title, title, name)));
            }
            Assert.assertTrue(isElementPresent(5, element), String.format("'%s' name is not displayed in '%s' screen.", name, title));
            return element;
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail(String.format("Error in validating '%s' name in '%s' screen: %s", name, title, e.getMessage()));
        }
        return element;
    }

    public void tapOnItemPresentInTheScreen(String name, String title) {
        try {
            isContentOrTextDisplayedOnScreen(title);
            WebElement element = validateScreen(name, title);
            element.click();
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail(String.format("Error in clicking '%s' name in '%s' screen: %s", name, title, e.getMessage()));
        }
    }

    public void tapOnItemPresentInTheScreenIfExists(String name, String title) {
        try {
            if (isContentOrTextDisplayedOnScreen(name)) {
                tapOnItemPresentInTheScreen(name, title);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail(String.format("Error in clicking '%s' name in '%s' screen: %s", name, title, e.getMessage()));
        }
    }

    public void verifySortingOrderOfRestaurants() {
        List<Double> extractedDistances = new ArrayList<>();
        Pattern distancePattern = Pattern.compile("(\\d+\\.?\\d*)\\s*mi");

        System.out.println("\n========= DISTANCE SORT DEBUG =========");

        for (WebElement distanceElement : restaurantDistanceLabels) {

            String text = distanceElement.getText().trim();
            System.out.println("Raw text: [" + text + "]");

            if (!text.contains("mi")) {
                System.out.println("Skipping (no distance): " + text);
                continue;
            }

            Matcher matcher = distancePattern.matcher(text);

            Double lastMatch = null;
            while (matcher.find()) {
                lastMatch = Double.parseDouble(matcher.group(1));
            }

            if (lastMatch != null) {
                extractedDistances.add(lastMatch);
                System.out.println("Extracted distance: " + lastMatch);
            } else {
                System.out.println("Skipping (pattern mismatch): " + text);
            }
        }

        System.out.println("Distances extracted: " + extractedDistances);

        List<Double> sortedDistances = new ArrayList<>(extractedDistances);
        Collections.sort(sortedDistances);

        System.out.println("Expected sorted list: " + sortedDistances);

        Assert.assertEquals(
                extractedDistances,
                sortedDistances,
                "Restaurant Distance sorting is incorrect! Restaurants are NOT sorted by nearest first."
        );

        System.out.println("SUCCESS: Restaurants sorted correctly (nearest → farthest).");

    }

    public void clicksOnBurgerFoodButton() {
        try {
            waitForElementToAppear(10, burgerFoodButton);
            clickElement(burgerFoodButton);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the burger icon" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clicksOnEditIconInPdpOfRestaurantItem(String prodName1) {
        try {
            waitForElementToAppear(10, editButtonInPdp, iosDriver);
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                clickElement(editButtonInPdp);
            } else {
                clickElementByName(prodName1);
            }
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the edit icon" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyImageOfItemNameDescriptionAndModifiersFor(String prodName, String modifierName) {
        try {
            WebElement prodNamePDP;
            WebElement prodImagePDP;
            WebElement productDescriptionpdp;
            WebElement productModifier = null;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                prodNamePDP = androidDriver.findElement(By.xpath("//android.view.View[@resource-id='text_productName'][@content-desc='" + prodName + "']"));
                prodImagePDP = androidDriver.findElement(By.id("image_productImage"));
                productDescriptionpdp = androidDriver.findElement(By.id("text_productDescription"));
                productModifier = androidDriver.findElement(By.xpath("//android.widget.TextView[@resource-id='text_optionName'][@text='" + modifierName + "']/preceding-sibling::android.view.View[@resource-id='view_optionCheckmark']"));
            } else {
                prodNamePDP = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + prodName + "'][@visible='true']"));
                prodImagePDP = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + prodName + "'][@visible='true']/preceding-sibling::XCUIElementTypeImage"));
                productDescriptionpdp = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + prodName + "'][@visible='true']//following-sibling::XCUIElementTypeStaticText[1]"));
                productModifier = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + modifierName + "'][@visible='true']/preceding-sibling::XCUIElementTypeImage[@name='circle.inset.filled']"));
            }
            Assert.assertTrue(isElementPresent(2, prodNamePDP), "Product name is not visible.");
            Reporter.writeLog("Product name is displayed: " + prodName);
            Assert.assertTrue(isElementPresent(2, prodImagePDP), "Product image is not visible.");
            Reporter.writeLog("Product image is displayed for: " + prodName);
            Assert.assertTrue(isElementPresent(2, productDescriptionpdp), "Product description is not visible.");
            Reporter.writeLog("Product description is displayed for: " + productDescriptionpdp);
            Assert.assertTrue(isElementPresent(2, productModifier), "Product modifiers are NOT displayed, which is unexpected. Product modifiers should be visible for Product: " + prodName + ", Modifier: " + modifierName);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Error while verifying product details: " + e.getMessage());
        }
    }

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"TCS_Automation_4\"]/child::XCUIElementTypeImage[@name='RightChevron']")

    /// /    @AndroidFindBy(xpath = "(//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.seven.eleven.phoenix.uat:id/])[2]/android.view.View/android.view.View[1]/android.view.View/android.view.View[2]/android.view.View[1]/android.widget.Button")
//    @AndroidFindBy(xpath = "(//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.seven.eleven.phoenix.uat:id/compose_view\"])[2]/android.view.View/android.view.View[1]/android.view.View[2]/android.view.View[2]/android.widget.Button")
    public void validateDetailsOnRestaurantMenuPage() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement resImage = androidDriver.findElement(By.xpath("//android.widget.ImageView[@resource-id='image_merchantHeroImage']"));
                Assert.assertTrue(resImage.isDisplayed(), "Restaurant image is not displayed.");
            } else {
                scrollUp();
                scrollUp();
                waitForElementToAppear(5, resImageIOS, iosDriver);
                Assert.assertTrue(resImageIOS.isDisplayed(), "iOS restaurant image is not displayed.");
                Assert.assertTrue(backFromRestaurant2.isDisplayed(), "iOS back button is not displayed.");
            }

            Assert.assertTrue(expectedDeliveryTime.isDisplayed(), "Expected delivery time is not displayed.");
            Assert.assertTrue(closingTime.isDisplayed(), "Closing time is not displayed.");
            Assert.assertTrue(restaurantNameEle.isDisplayed(), "Restaurant name element is not displayed.");
            Assert.assertTrue(restaurantNameEle.isDisplayed(), "Restaurant name is not displayed.");
            Reporter.writeLog("Restaurant Name is : " + restaurantNameEle.getText());

            Assert.assertTrue(cuisineType.isDisplayed(), "Cuisine type is not displayed.");
            Assert.assertTrue(resSearchBar.isDisplayed(), "Search bar is not displayed.");
            Assert.assertTrue(resMenuCategories.isDisplayed(), "Menu categories are not displayed.");
//            Assert.assertTrue(resMenuItems.isDisplayed(), "Menu items are not displayed.");

            if (!resViewCart.isEmpty()) {
                Reporter.writeLog("View cart is displayed");
                Assert.assertTrue(resViewCart.get(0).isDisplayed(), "View cart button is not displayed.");
                Assert.assertTrue(itemsCountOnViewCart.isDisplayed(), "Item count on view cart is not displayed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Reporter.writeLog("Exception in verifying restaurant menu listing screen: " + e.getMessage());
            Assert.fail("Failed to verify restaurant menu listing screen due to exception: " + e.getMessage());
        }
    }


    public void verifyRestaurantCarouselOnTheHomepage() {
        try {
            if (config.getPlatform().equalsIgnoreCase("IOS")) {
                iosScrollUpBit();
                iosScrollUpBit();
            } else {
                scrollUp();
            }
            Assert.assertTrue(cuisineList.isDisplayed(), "Cuisine categories are not displayed.");
            Reporter.writeLog("Cuisine categories ar displayed.");

            if (config.getPlatform().equalsIgnoreCase("IOS")) {
                iosScrollDownBit();
            }
            waitForElementToAppear(20, restaurantList);
            WebDriverWait wait = new WebDriverWait(androidDriver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(restaurantList));
            Reporter.writeLog("Starting horizontal swipe verification...");
            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(restaurantList, "left");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                swipeHorizontallyIOS(restaurantList, "left");
            }
            Reporter.writeLog("Swiped right to end");
            // Then swipe left
//            WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[contains(@name,'Search')]//following-sibling::XCUIElementTypeScrollView[1]")); // or your specific section
//            swipeHorizontallyIOS(scrollSection, "left");

            if (config.getPlatform().equalsIgnoreCase("android")) {
                swipeHorizontallyAndroid(restaurantList, "right");
            } else if (config.getPlatform().equalsIgnoreCase("iOS")) {
                swipeHorizontallyIOS(restaurantList, "right");
            }
            Reporter.writeLog("Swiped left to end");
            Reporter.writeLog("Swipe functionality verified successfully!");
        } catch (Exception e) {
            Reporter.writeLog("Swipe verification failed: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyRestaurantsAreHavingDistanceAndDeliveryETAOnTheHomepage() {
        Assert.assertTrue(distanceAndTimeETA.isDisplayed(), "Distance and Time ETA is not displayed on the homepage.");
        Reporter.writeLog("Distance and Time ETA is displayed on the homepage.");
    }

    @iOSXCUITFindBy(xpath = "dummy")
    @AndroidFindBy(xpath = "(//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.seven.eleven.phoenix.uat:id/compose_view\"])[2]/android.view.View/android.view.View[1]/android.view.View/android.view.View[2]/android.view.View[1]/android.widget.Button")
    private WebElement arrowbesideres;

    public void clickarrowbesideres() {
        try {
            waitForElementToAppear(10, arrowbesideres);
            clickElement(arrowbesideres);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the burger icon" + e.getMessage());
            e.printStackTrace();
        }
    }

    @iOSXCUITFindBy(accessibility = "ic_arrow_left")
    @AndroidFindBy(xpath = "(//android.widget.Button)[1]")
    private WebElement clickback;

    public void clickback() {
        try {
            waitForElementToAppear(10, clickback);
            clickElement(clickback);
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on the icon" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void newToDeliveryBack() {
        try {
            waitForElementToAppear(15, newToBack);
            newToBack.click();
            Reporter.writeLog("Clicked on new to delivery back");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to click on newToBack as it may not be visible");
            throw new RuntimeException(e);
        }
    }


    public void verifyclosed(String store) throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            waitForSeconds(3);
            scrollToTextForRestaurant(store);
            waitForSeconds(3);
        } else {
            waitForSeconds(3);
            scrollToTextForRestaurant(store);
            waitForSeconds(3);
        }
    }

//    public void clickOnGotItForBundle() {
//        clickElement(ItemsChangedGoptItCTA);
//        waitForSeconds(2);
//    }


    public void verifycategorylist() {

        if (config.getPlatform().equalsIgnoreCase("android")) {

            // ANDROID expected text
            assertEquals(verifycategory1.getText(), "American");
//            assertEquals(verifycategory2.getText(), "Burger");

        } else {

            // iOS expected text
            assertEquals(verifycategory1.getText(), "American selected");
//            assertEquals(verifycategory2.getText(), "Burger selected");
        }
    }

    public void clickOnRestaurantOnFastestNearYouSection() {
        clickElement(resFastest);
    }
    public void validateRankingSortingOrderOfRestaurants() {
        String res1 = "";
        String res2 = "";
        String res3 = "";
        String res4 = "";
        String res5 = "";

        String platformHeader = config.getPlatform().equalsIgnoreCase("android") ? "android" : "ios";
        Response response = getConsumerApiRequestSpecification()
                .header("Authorization", "Bearer " + finalAccessToken.get())
                .header("Content-Type", "application/json")
                .header("X-SEI-PLATFORM", platformHeader)
                .header("x-api-key", "FafReRFQah399nwI7GLsf1YIXVKDkjnR8DQKMshP")
                .when().log().all()
                .get(String.valueOf(URI.create(String.format("/now/unified-catalog/v1/content/homepage?user_tags=signed_in,standard&app_version=4&source=7NOW&mode=partial&page=home&store_id=38077&country=US&home_template=unified&order_type=delivery&limit=20&skip=0&lat=28.488661&lon=-81.404673"))));

        Reporter.writeLog("Response of popular searches API: \n" + response.prettyPrint());
        if(config.getPlatform().equalsIgnoreCase("android")) {
             res1 = getResNames.get(0).getDomAttribute("content-desc");
            scrollDown();
             res2 = getResNames.get(0).getDomAttribute("content-desc");
            scrollDown();
            res3 = getResNames.get(0).getDomAttribute("content-desc");
            scrollDown();
            res4 = getResNames.get(0).getDomAttribute("content-desc");
            scrollDown();
             res5 = getResNames.get(0).getDomAttribute("content-desc");
        } else {

            String baseXPath = "//XCUIElementTypeOther[@name='button_searchBar']/following-sibling::XCUIElementTypeScrollView[4]//XCUIElementTypeOther[@name='listItem_merchant']/XCUIElementTypeStaticText[@name='text_merchantName']";
            for (int i = 1; i <= 5; i++) {

                WebElement element = iosDriver.findElement(
                        By.xpath("(" + baseXPath + ")[" + i + "]")
                );

                String name = element.getDomAttribute("name");

                if (i == 1)  res1 = name;
                if (i == 2) res2 = name;
                if (i == 3) res3 = name;
                if (i == 4) res4 = name;
                if (i == 5) res5 = name;

                scrollDown();
            }

        }

        JSONObject root = new JSONObject(response.asString());
        JSONArray dataArray = root
                .getJSONArray("sections")
                .getJSONObject(3)
                .getJSONObject("content")
                .getJSONArray("data");

        int lastRanking = -1;

        for (int i = 0; i < dataArray.length(); i++) {
            JSONObject restaurant = dataArray.getJSONObject(i);

            String name = restaurant.optString("name");
            String uuid = restaurant.optString("uuid");
            int ranking = restaurant.optInt("merchantRanking", -1);

            if (name.equalsIgnoreCase(res1) ||
                    name.equalsIgnoreCase(res2) ||
                    name.equalsIgnoreCase(res3) ||
                    name.equalsIgnoreCase(res4) ||
                    name.equalsIgnoreCase(res5)) {

                System.out.println("Matched Restaurant:");
                System.out.println("Name: " + name);
                System.out.println("UUID: " + uuid);
                System.out.println("Ranking: " + ranking);
                System.out.println("---------------------------");

                // Validate this ranking relative to the previous one
                if (lastRanking != -1) {
                    if (ranking < lastRanking) {
                        throw new AssertionError(
                                "Sorting error: Current ranking (" + ranking +
                                        ") is not greater than previous ranking (" + lastRanking + ")."
                        );
                    }
                }
                //updating the last ranking to compare the current ranking
                lastRanking = ranking;
            }
        }

        Reporter.writeLog("Validated merchantRanking order successfully.");
    }

    public void userAddItemToCart() {
        try {
            waitForElementToAppear(10, addItemToCart.get(0));
            addItemToCart.get(0).click();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to click on the Add Item/Add to Cart button" + e.getMessage());
        }
    }

    public void userClickOnBundleButtonWhenAvailable() {
        if (isElementPresent(30, bundleBtn)){
            bundleBtn.click();
            Reporter.writeLog("Clicked on bundle button");
        }else {
            Reporter.writeLog("Order already bundled");
        }
    }

    public void clickOnNewFilterOnTheMLPPage() {
        try {
            clickElement(newFilter);
            Reporter.writeLog("Clicked On New Filter.");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to click on the New Filter" + e.getMessage());
        }
    }

    public void verifiesNewResultsAreAppearedWithClearFilterOption() {
        if(!clearFilter.isEmpty()) {
            Assert.assertTrue(clearFilter.get(0).isDisplayed(), "Clear Filter Tab is not displayed.");
            Reporter.writeLog("Clear Filter Tab is displayed.");
        }
        if(!newResults.isEmpty()) {
            Assert.assertTrue(newResults.get(0).isDisplayed(), "New Results are not displayed.");
            Reporter.writeLog("New Results are displayed: " + newResults.get(0).getText());
        }
    }

    public void clickOnDealFilterOnTheMLPPage() {
        try {
            clickElement(dealFilter);
            Reporter.writeLog("Clicked On Deal Filter.");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to click on the Deal Filter" + e.getMessage());
        }
    }


    public void verifyPromoDetailsDisplayedWhenItIsOnDealsFilterOnTheMLP() {
        SoftAssert softAssert = new SoftAssert();
        List<WebElement> promoElements;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            promoElements = androidDriver.findElements(By.xpath("//android.view.View[@resource-id='text_promotion']//android.widget.TextView"));
        } else if (config.getPlatform().equalsIgnoreCase("ios")) {
            promoElements = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='text_promotion'][@visible='true']"));
        } else {
            promoElements = List.of();
        }

        boolean isDisplayed = !promoElements.isEmpty() && promoElements.get(0).isDisplayed();

        softAssert.assertTrue(isDisplayed, "Promo details on the MLP is NOT displayed after clicking on the Deals filter.");

        if (isDisplayed) {
            Reporter.writeLog("Promo details on the MLP displayed: " + promoElements.get(0).getText());
        } else {
            Reporter.writeLog("Promo details on the MLP NOT displayed after clicking on Deals filter.");
        }

    }

    public void validateThatDealsFilterIsUnselected() {
        if(clearFilter.isEmpty()) {
            Assert.assertTrue(true);
            Reporter.writeLog("Clear Filter Tab is NOT displayed.");
        } else{
            Reporter.writeLog("Clear Filter Tab is displayed.");
            Assert.assertTrue(false);
        }
        if(newResults.isEmpty()) {
            Assert.assertTrue(true);
            Reporter.writeLog("New Results are NOT displayed.");
        } else {
            Reporter.writeLog("New Results are displayed.");
            Assert.assertTrue(false);
        }

    }

    public void clickOnPriceFilterOnTheMLPPage() {
        try {
            clickElement(priceFilter);
            Reporter.writeLog("Clicked On Price Filter.");
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to click on the Price Filter" + e.getMessage());
        }
    }

    public void verifyfilterByPriceBottomsheetWithClearFilterAndApplyOption() {
        Assert.assertTrue(filterByPriceSheet.isDisplayed(),"Filter By Price Bottom sheet is NOT displayed.");
        Reporter.writeLog("Filter By Price Bottom sheet is displayed.");

        Assert.assertTrue(applyBtn.isDisplayed(),"Apply Button on the Bottom sheet is NOT displayed.");
        Reporter.writeLog("Apply Button on the Bottom sheet is displayed.");

        Assert.assertTrue(clearFilter.get(0).isDisplayed(),"Clear Filter Button on the Bottom sheet is NOT displayed.");
        Reporter.writeLog("Clear Filter Button on the Bottom sheet is displayed.");
    }

    public void verifyPriceOptionsAndAlsoValidateUserCanMultiSelectThoseOptions() {
        Assert.assertTrue(opt1.isDisplayed(),"$ is NOT displayed.");
        Reporter.writeLog("$ is displayed.");

        Assert.assertTrue(opt2.isDisplayed(),"$$ is NOT displayed.");
        Reporter.writeLog("$$ is displayed.");

        Assert.assertTrue(opt3.isDisplayed(),"$$$ is NOT displayed.");
        Reporter.writeLog("$$$ is displayed.");

        Assert.assertTrue(opt4.isDisplayed(),"$$$$ is NOT displayed.");
        Reporter.writeLog("$$$$ is displayed.");

        clickElement(opt1);
        Reporter.writeLog("Clicked on $.");
        clickElement(opt2);
        Reporter.writeLog("Clicked on $$.");
        clickElement(applyBtn);
    }
}








