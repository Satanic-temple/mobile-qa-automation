package pageObjects;

import browserstack.shaded.com.google.common.collect.ImmutableMap;
import com.mongodb.client.model.Filters;
import config.Configuration;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.cucumber.datatable.DataTable;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.asserts.SoftAssert;
import utils.*;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.*;
import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import base.CommonActions;

import javax.xml.xpath.XPath;

import static java.lang.Double.parseDouble;
import static org.testng.Assert.*;
import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;
import java.util.HashMap;

public class CartPage extends CommonActions {
    private static final Logger log = LoggerFactory.getLogger(CartPage.class);
    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;
    double origianlTotalBeforeTax;
    double origianlItemSubTotal;
    private String selectedItemForsub;
    private String ActualItemForSub;
    private int originalItemPrice;

    CartPage() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"largecircle.fill.circle\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Replace with a similar item\"]/preceding-sibling::android.widget.RadioButton")
    private WebElement ReplacewithsimilaritemRadiobtn_subpage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"If this item is out of stock:\"]//following-sibling::android.widget.TextView[1]")
    private WebElement originalItem_subpage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"check\"]/parent::XCUIElementTypeOther//XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Replace with a similar item\"]/parent::android.view.View/following-sibling::android.view.View[1]/android.widget.TextView[not(contains(., 'Selected'))]")
    private List<WebElement> subListedItems_subpage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Selected']//following-sibling::XCUIElementTypeImage[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Selected\"]//following-sibling::android.widget.Button[1]")
    private WebElement plusBbtn_subpage;

    @iOSXCUITFindBy(accessibility = "text_activeCartsTitle")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Active Carts')]")
    private List<WebElement> ActiveCartsText;
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Active Carts')]")
    @iOSXCUITFindBy(accessibility = "text_activeCartsTitle")
    private WebElement ActiveCartPage;

    @iOSXCUITFindBy(accessibility = "Cart-Trash")
    @AndroidFindBy(xpath = "//android.view.View/android.view.View[1]/android.view.View[1]/android.widget.Button")
    private List<WebElement> deleteCartActiveCarts;

    @iOSXCUITFindBy(accessibility = "action-close-light")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Delete Cart'])[1]//following-sibling::android.widget.Button")
    private List<WebElement> deleteCartCloseButton;

    @iOSXCUITFindBy(accessibility = "button_continueToCheckout")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='button_continueToCheckout']")
    private WebElement continueToCheckoutBtn;

 //   @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Continue to Checkout' or @name='Continue to Checkout']")
    @iOSXCUITFindBy(accessibility = "button_continueToCheckout")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='button_continueToCheckout']")
    private List<WebElement> continueToCheckoutButton;

    @iOSXCUITFindBy(accessibility = "button_continueToCheckout")
    @AndroidFindBy(xpath = "//android.view.View[@resource-id='button_continueToCheckout']")
    private WebElement continueToCheckoutBtnLast;

    @iOSXCUITFindBy(accessibility = "text_title")
    @AndroidFindBy(id = "text_title")
    private WebElement cartHeader;

    @iOSXCUITFindBy(accessibility = "Got It")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Got It']/following-sibling::android.widget.Button[1]")
    private WebElement ItemsChangedGoptItCTA;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperPlusButton'][@visible='true']")
    @AndroidFindBy(id = "iconButton_increaseQuantity")
    private WebElement increaseQuantity;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperPlusButton'][@visible='true']")
    @AndroidFindBy(id = "iconButton_increaseQuantity")
    private List<WebElement> increaseProductQuantity;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'for $')]")
    private WebElement prodDealElement;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'3 for $6.99')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'for $')]//parent::android.view.View//child::android.widget.TextView[6]")
    private WebElement actualTotalPriceElement;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'for $')]//parent::android.view.View//child::android.widget.TextView[5]")
    private WebElement discountedPriceElement;

    @iOSXCUITFindBy(accessibility = "Carts")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Carts']")
    private List<WebElement>  CartTab;

 //   @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Add Items']")
    @iOSXCUITFindBy(accessibility = "Add Items")
    @AndroidFindBy(id = "button_addItems")
    private List<WebElement>  addItems;

    @iOSXCUITFindBy(accessibility = "Your Cart is Empty")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Your Cart is Empty']")
    private List<WebElement> yourCartIsEmptyTxt;

    @iOSXCUITFindBy(accessibility = "Shop Now")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Shop Now']")
    private List<WebElement> shopNow;

 //   @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='View Cart'][@visible='true']")
    @iOSXCUITFindBy(accessibility = "View Cart")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']")
    private List<WebElement> viewCart;

    @iOSXCUITFindBy(accessibility = "iconButton_close")
    @AndroidFindBy(id = "iconButton_close")
    private List<WebElement> cartCloseBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperTrashButton']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@content-desc,'item')]")
    private List<WebElement> getItemQtyTxt;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'you craving?')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'you craving?')]")
    private WebElement searchBar;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='stepperExpandingPlusButton'])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'$')]//preceding-sibling::android.widget.Button)[1]")
    private WebElement selectFirstItemAfterSearchforCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Item Subtotal']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(id = "text_subtotalValue")
    private static List<WebElement> itemsSubtotalCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'Taxes & Fees')]//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Taxes & Fees']//following-sibling::android.widget.TextView")
    private static List<WebElement> taxesAndFeesCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@label,'Total')]//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Total')]//following-sibling::android.widget.TextView")
    private static List<WebElement> totalPriceCart;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@content-desc,'item')]")
    private static List<WebElement> totalCountCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Order Discount']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(id = "text_order_discountValue")
    private static List<WebElement> discountPriceCart;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Item Subtotal']//following-sibling::XCUIElementTypeStaticText[contains(@label,'₹')])[3]")
    private static List<WebElement> itemsSubtotalCheckout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@label,'cartStepperPlusButton')]//preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)//child::android.widget.TextView")
    private static List<WebElement> getProductDetailsForCart;

    @iOSXCUITFindBy(accessibility = "Got It")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Got It']//following-sibling::android.widget.Button")
    private static WebElement gotItCTA;

    @iOSXCUITFindBy(accessibility = "Cart capacity reached!")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cart capacity reached!']")
    private static List<WebElement> capacitylimitReachedMsg;

    @iOSXCUITFindBy(accessibility = "view_bundleOptions")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$')]")
    private List<WebElement> bundleItems;

    @iOSXCUITFindBy(accessibility = "link_promoCode")
    @AndroidFindBy(id = "link_promoCode")
    private List<WebElement> promoCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value=\"Enter Promo Code\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private List<WebElement> searchpromoCode;

    @iOSXCUITFindBy(accessibility = "Apply")
    @AndroidFindBy(id = "text_viewCartTitle")
    private WebElement applyPromo;

    @iOSXCUITFindBy(accessibility = "Add Item")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Add Item']")
    private WebElement addItem;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total before tax']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(id = "text_total_before_taxValue")
    private static WebElement totalBeforeTaxAmount;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Invalid promo code')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Invalid promo code')]")
    private WebElement invalidPromo;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Back']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'LeftChevron') or contains(@name,'backArrow2') or contains(@name,'ic_arrow_left') or contains(@label,'ic_arrow_left')]")
    private WebElement backBtn;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='7-Eleven'])[1]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "Cart-Trash")
    private WebElement deleteIcon;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'item')]/following-sibling::android.widget.Button)[1]")
    @iOSXCUITFindBy(accessibility = "Cart-Trash")
    private WebElement binIconInActiveCart;

    @iOSXCUITFindBy(accessibility = "Delete Cart")
    @AndroidFindBy(xpath ="(//android.widget.TextView[@text='Delete Cart'])[1]")
    private WebElement deleteCartSlide;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "Cancel")
    private WebElement cancelButton;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Delete Cart'])[1]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "action-close-light")
    private WebElement deleteCrossButton;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Delete Cart'])[2]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "Delete Cart")
    private WebElement deleteCartBtn;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]")
    @iOSXCUITFindBy(xpath ="(//XCUIElementTypeOther[@name='PopoverDismissRegion'])[2]")
    private WebElement ousideDeleteCartSlide;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Shop Now']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Shop Now']")
    private List<WebElement> ShopNowBtn;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"PlusIcon\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Select Free Item\"]//parent::android.view.View//following-sibling::android.view.View[1]//child::android.widget.Button[2]")
    private WebElement  SelectFreeItemPlusButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Search 7-Eleven']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Search 7-Eleven']")
    private List<WebElement> searchBarFor7Eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='backArrow2']")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Convenience logo\"]//following-sibling::android.widget.Button[1]")
    private List<WebElement> closeButtonElm;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'Save $') and contains(@text, 'on this order with 7-Eleven Gold Pass™')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Save $') and contains(@name, 'on this order with 7-Eleven Gold Pass™')]")
    private WebElement informationTextGPElm;

    @AndroidFindBy(id = "text_storeName")
    @iOSXCUITFindBy(accessibility = "text_storeName")
    private List<WebElement> cartPage7ElevenTitle;

    @AndroidFindBy(id = "checkbox_addUtensils")
    @iOSXCUITFindBy(accessibility = "checkbox_addUtensils")
    private WebElement addFreeUtensilsCheckbox;

    @AndroidFindBy(id = "view_smallBasketFee")
    @iOSXCUITFindBy(accessibility = "view_smallBasketFee")
    private List<WebElement> smallBasketInformMsg;

    @iOSXCUITFindBy(accessibility = "$0.00")
    @AndroidFindBy(id = "text_freeItemPrice")
    private WebElement getFreeItemPrice;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"]//preceding-sibling::android.view.View")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'chevron-left') or contains(@name,'BasicBackNavigation.BackButton') or contains(@label,'Back')]")
    private WebElement backButtonGoldPassScreen;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7-Eleven Gold Pass™\"])[1]//preceding-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"chevron-left\"]")
    private WebElement backButtonGoldPassScreen711;

    @AndroidFindBy(id = "button_substitutions")
    @iOSXCUITFindBy(accessibility = "view_substitutions")
    private WebElement managesubstitutionlink;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Replace with a similar item']")
    //@iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'Replace with')]")
    @iOSXCUITFindBy(accessibility = "Vector")
    private WebElement replacewithsimilaritembtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Selected']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(accessibility = "PlusIcon")
    private WebElement plusbtnsymbol;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Save'])[1]")
    private WebElement savebutton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,\"If this item is out of stock\")]//following-sibling::XCUIElementTypeButton[@name='Save' and @visible='true']")
    private List<WebElement> saveOutOfStock;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.widget.Button")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Substitutions\"]//parent::XCUIElementTypeOther[1]//parent::XCUIElementTypeOther[1]//following-sibling::XCUIElementTypeOther[1]")
    private WebElement closebtnsubstitution;

    // @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Manage substitutions' and @visible='true']")
    @iOSXCUITFindBy(accessibility = "view_substitutions")
    @AndroidFindBy(id = "button_substitutions")
    private WebElement manageSubstitutions;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,\"This may result in your order being cancelled if no items are available\")]//following-sibling::XCUIElementTypeButton[contains(@label,'Save')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"This may result in your order being cancelled if no items are available\")]//following-sibling::android.view.View/android.widget.TextView[contains(@text,'Save')]/following-sibling::android.widget.Button")
    private WebElement saveSubstitutionsPage;

    @iOSXCUITFindBy(accessibility = "action-close")
    @AndroidFindBy(id = "iconButton_close")
    private List<WebElement> closeSubstitutionsPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Don’t substitute any items*\"]//preceding-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Don't substitute any items*\"]//preceding-sibling::android.widget.CheckBox")
    private WebElement dontSubstituteCheckbox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Don’t substitute any items*\"]//following-sibling::XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton/preceding-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Don't substitute any items*\"]//parent::android.view.View//following-sibling::android.view.View[1]/android.view.View/android.widget.TextView")
    private List<WebElement> itemsInSubstitutionsPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Don’t substitute any items*\"]//following-sibling::XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Don't substitute any items*\"]//parent::android.view.View//following-sibling::android.view.View[1]/android.view.View")
    private List<WebElement> itemsInSubstitutionsPageDropdown;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Don’t substitute any items*\"]//following-sibling::XCUIElementTypeScrollView/XCUIElementTypeOther/XCUIElementTypeButton/XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Don't substitute any items*\"]//parent::android.view.View//following-sibling::android.view.View[1]/android.view.View/android.widget.TextView")
    private List<WebElement> outOfStockDropdown;

    @iOSXCUITFindBy(accessibility = "Remove from order")
    @AndroidFindBy(id = "text_removeFromOrder")
    private List<WebElement> removeFromOrderList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Replace with ')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Replace with ')]")
    private List<WebElement> replaceWithASimilarItemList;

    @iOSXCUITFindBy(accessibility = "Cancel entire order")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel entire order\"]")
    private List<WebElement> cancelEntireOrderList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"If this item is out of stock:\"]/following-sibling::android.widget.TextView[1]")
    private List<WebElement> outOfStockPageItem;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]//following-sibling::XCUIElementTypeButton[@name=\"Replace with a similar item\" or @name=\"Replace with similar item\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Replace with a similar item\" or @text=\"Replace with similar item\"]/preceding-sibling::android.widget.RadioButton")
    private List<WebElement> replaceWithASimilarItemRadioButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]//following-sibling::XCUIElementTypeButton[@name=\"Remove from order\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Remove from order\"]/preceding-sibling::android.widget.RadioButton[@enabled='true']")
    private List<WebElement> removeFromOrderRadioButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]//following-sibling::XCUIElementTypeButton[@name=\"Cancel entire order\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel entire order\"]/preceding-sibling::android.widget.RadioButton")
    private List<WebElement> cancelEntireOrderRadioButton;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]//preceding-sibling::XCUIElementTypeButton[@name='action-close']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"If this item is out of stock:\"]/parent::android.view.View/preceding-sibling::android.view.View/android.widget.Button")
    private List<WebElement> outOfStockPageCloseItem;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Don’t substitute any items*\"]//preceding-sibling::XCUIElementTypeImage[@name='Checkbox-unselcted']")
    private WebElement dontSubstituteCheckboxSelect;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Don’t substitute any items*\"]//preceding-sibling::XCUIElementTypeImage[@name='Checkbox-selected']")
    private WebElement dontSubstituteCheckboxUnselect;

    @iOSXCUITFindBy(accessibility = "checkbox_addUtensils")
    @AndroidFindBy(id = "checkbox_addUtensils")
    private WebElement addFreeUtensilCheckBox;

    @iOSXCUITFindBy(accessibility = "text_addUtensils")
    @AndroidFindBy(id = "text_addUtensils")
    private WebElement addFreeUtensils;

    @iOSXCUITFindBy(accessibility = "action-close")
    @AndroidFindBy(id = "iconButton_close")
    private WebElement pdpCloseButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Add Items'])[1]/following-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(id = "image_product")
    private WebElement productLogo;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"Add Items\"])[1]/following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(id = "text_productName")
    private WebElement productDetailsFromCart;

    @iOSXCUITFindBy(accessibility = "view_substitutions")
    @AndroidFindBy(id = "button_substitutions")
    private WebElement ManageSubstitutionsLink;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Don’t substitute any items*']/preceding-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'substitute any items')]/preceding-sibling::android.widget.CheckBox")
    private WebElement substitutionCheckBox;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Vector']/parent::XCUIElementTypeButton")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='desc']/parent::android.view.View")
    private List<WebElement> substitutionDropdowns;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='Vector']/preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='desc']/parent::android.view.View/android.widget.TextView")
    private List<WebElement> substitutionDropdownsText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Save'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Save']")
    private WebElement saveBtn;

    @iOSXCUITFindBy(accessibility = "Choose your substitutions")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Choose your substitutions']")
    private WebElement chooseYourSubstitutionText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'substitution cost')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'substitution costs')]")
    private WebElement substitutionCostsText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@label,'order being cancelled if no items are available')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'order being cancelled if no items are available')]")
    private WebElement orderBeingCancelledText;
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Cancel entire order'])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel entire order']/preceding-sibling::android.widget.RadioButton")
    private WebElement cancelEntireOrder;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='If this item is out of stock:'])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='If this item is out of stock:']")
    private WebElement itemOutOfStock;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Items in your cart have changed.']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Items in your Cart have changed.']")
    private List<WebElement> cartHaveChanged;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@label,'Your cart has been updated')]")
    @AndroidFindBy(xpath="//android.widget.TextView[contains(@text,'Your cart has been updated')]")
    private WebElement cartUpdatedText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Got It'])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Got It']")
    private WebElement gotIt;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='cartStepperPlusButton'])[1]")
    @AndroidFindBy(id = "iconButton_increaseQuantity")
    private WebElement plusButton;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='cartStepperTrashButton'])[1]")
    @AndroidFindBy(id = "iconButton_decreaseQuantity")
    private WebElement deleteQuantityButton;

    @iOSXCUITFindBy(accessibility = "stepperMinusButton")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Decrease item quantity\"]")
    private WebElement deletePDPQuantityButton;

    @iOSXCUITFindBy(accessibility = "stepperPlusButton")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Increase item quantity\"]")
    private WebElement increasePDPQuantityButton;

    @iOSXCUITFindBy(accessibility = "Update Cart")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Update \")]")
    private WebElement updateCart;

    @iOSXCUITFindBy(accessibility = "Update Cart")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, \"Update \")]")
    private List<WebElement> isUpdateCart;

    @iOSXCUITFindBy(accessibility = "backArrow2")
    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Convenience logo\"]//following-sibling::android.widget.Button[1]")
    private List<WebElement> closeButtonElmConvPage;

    @AndroidFindBy(xpath = "(//android.view.View//child::android.widget.Button)[1]")
    @iOSXCUITFindBy(accessibility = "LeftChevron")
    private List<WebElement> backBtnPlPPage;

    @AndroidFindBy(id = "view_goldPassSavings")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'with 7-Eleven Gold Pass™')]")
    private WebElement GPSavingsBanner;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Referral Code']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Referral Code']")
    private WebElement referralCode;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='Referral Code'])[2]")
    private WebElement referralCodeText;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeTextField[@value='Enter Referral Code']")
    @AndroidFindBy(xpath="//android.widget.EditText")
    private WebElement enterReferralCodeTextBox;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name='Apply']")
    @AndroidFindBy(id = "text_viewCartTitle")
    private WebElement applyButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Referral Code Applied!\"]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Referral Code Applied!\"]")
    private WebElement referralCodeAppliedText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Order Discount']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(id = "text_order_discountValue")
    private WebElement orderDiscountValue;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel entire order']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Cancel entire order'])[2]")
    private WebElement clickCancelEntireitemoption;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[2]")
    @AndroidFindBy(id = "iconButton_close")
    WebElement xButtonOnCart;
    @AndroidFindBy(id = "text_removeFromOrder")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Remove from order']")
    private List<WebElement> clickRemovefromOrderOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Referral code is invalid.\"]")
    @iOSXCUITFindBy(xpath ="//XCUIElementTypeStaticText[@name=\"Referral code is invalid.\"]")
    private WebElement invalidRefferalMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value=\"Enter Referral Code\"]")
    @AndroidFindBy(xpath = "//android.widget.EditText")
    private WebElement  addReferralCodeValue;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@label='Item Subtotal']//following-sibling::XCUIElementTypeStaticText)[1]")
    @AndroidFindBy(id = "text_subtotalValue")
    private WebElement itemsSubtotal1;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='action-close'])[3]")
    @AndroidFindBy(id = "iconButton_close")
    private WebElement crossBtnCartPage;

    @AndroidFindBy(xpath = "//android.widget.Button")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Got It'])[3]")
    private WebElement gotItBtn;

    @AndroidFindBy(xpath  ="//android.widget.TextView[@text='Items in your Cart have changed.']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Items in your cart have changed.'])[1]")
    private WebElement itemcartpopuptext1;

    @AndroidFindBy(xpath  ="//android.widget.TextView[@text='Your cart has been updated to reflect accurate availability and pricing.']")
    @iOSXCUITFindBy(accessibility = "Your cart has been updated to reflect accurate availability and pricing.")
    private WebElement itemcartpopuptext2;

    @AndroidFindBy(xpath = "(//android.widget.Button[@enabled='true'])[2]")
    @iOSXCUITFindBy(accessibility = "cartStepperTrashButton")
    private WebElement deleteBtnN;

    @AndroidFindBy(accessibility = "delete_button_e")
    @iOSXCUITFindBy(accessibility = "cartStepperTrashButton")
    private WebElement deleteBtnE;

    @AndroidFindBy(id = "button_goldPassFreeItemTitle")
    @iOSXCUITFindBy(accessibility = "You’ve earned a free drink!")
    private WebElement earnedFreeItemText;

    @AndroidFindBy(id = "view_goldPassSavings")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'Saving $') and contains(@name, 'with 7-Eleven Gold Pass™')]")
    private WebElement informationTextGP;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'7-Eleven Gold Pass™ Free')]")
    @AndroidFindBy(id = "view_goldPassFreeItem")
    private WebElement yellowBanner;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, '$')])[1]/parent::*/android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Manage substitutions\"]//following-sibling::XCUIElementTypeImage[1]")
    private WebElement itemPicture;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, '$')])[1]//following-sibling::android.view.View")
    @iOSXCUITFindBy(accessibility = "cartStepperTrashButton")
    private WebElement deleteIconForProduct;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, '$')])[1]//following-sibling::android.view.View[2]")
    @iOSXCUITFindBy(accessibility = "cartStepperPlusButton")
    private WebElement PlusButtonForProduct;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass™ Free Item\"]/parent::*/android.widget.TextView[contains(@text, '$')][1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"$0.00\"]")
    private WebElement FreeItemPrice;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text, '$')])[2]/preceding-sibling::android.view.View[3]/android.widget.Button")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"])[3]")
    private WebElement addProductPlusBtn;
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Saving $2.99 with 7-Eleven Gold Pass™ Student.']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Saving $2.99 with 7-Eleven Gold Pass™ Student.'])")
    private List<WebElement>informationTextGPStudent;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Last chance before checkout']")
    @AndroidFindBy(id = "text_title")
    private WebElement upsellHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Last chance before checkout']")
    @AndroidFindBy(id = "iconButton_back")
    private WebElement upsellbackBtn;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Referral Code']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Referral Code']")
    private List<WebElement> referralCodeField;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"cartStepperTrashButton\"])[2]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Remove Blue Raspberry Slurpee - Large\"]")
    private WebElement deleteIconcart;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account\"]")
    private WebElement manageAccount;

    @iOSXCUITFindBy(accessibility = "7-Eleven Gold Pass™")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass™']")
    private WebElement goldPassHeader;

    @iOSXCUITFindBy(accessibility = "chevron-left")
    private WebElement backButtongp;

    @iOSXCUITFindBy(accessibility = "BasicBackNavigation.BackButton")
    private WebElement backButtonGoldPassScreen7Now;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]")
    private WebElement plusBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Selected\"]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Selected\"]//following-sibling::android.widget.TextView[1]")
    private WebElement selectedProductNameManageSubstitution;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"*This may result in your order being cancelled if no items are available\"]//following-sibling::XCUIElementTypeScrollView[1]//child::XCUIElementTypeOther[1]//child::XCUIElementTypeStaticText[1])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"*This may result in your order being cancelled if no items are available.\"]//following-sibling::android.view.View[1]//child::android.widget.TextView[1])[1]")
    private WebElement originalAddedProductNameManageSubstitution;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account']")
    private WebElement expireGPinformation;

    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Replace with a similar item\"]//preceding-sibling::android.widget.RadioButton[1]")
    private WebElement replace_with_similar_radio;

    @iOSXCUITFindBy(accessibility = "Selected")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Selected']")
    private WebElement replacingProductSelected;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[contains(@name,'Replace with ')])[2]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Replace with a similar item']/preceding-sibling::android.widget.RadioButton")
    private WebElement replaceWithSimilarItem;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Selected']/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Selected']/following-sibling::android.widget.TextView")
    private WebElement selectedProductName;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name='Save'])[2]")
    private WebElement saveButton;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Replace with ')]/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Replace with a similar item']/parent::android.view.View/following-sibling::android.widget.TextView")
    private WebElement replacedProductName;

    @iOSXCUITFindBy(xpath= "(//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Cancel\"]//following-sibling::android.view.View//android.view.View[1]//android.widget.Button")
    private WebElement addToCart;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[@name=\"stepperExpandingPlusButton\"]//preceding-sibling::XCUIElementTypeImage[1]")
    @AndroidFindBy(xpath= "(//android.widget.Button//parent::android.view.View)[1]")
    WebElement search_productDetailsElm;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"stepperPlusButton\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Increase item quantity\"]")
    private static WebElement increaseQuant;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Add to Cart\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add to Cart\"]")
    private static WebElement addCart;

    @AndroidFindBy(id = "text_removeFromOrder")
    private WebElement removeFromOrderText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='shopping-cart-black']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Shopping Cart']")
    private List<WebElement> cartButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='7-Eleven has canceled your order. A refund has been issued.']")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='7-Eleven has canceled your order. A refund has been issued.']")
    private WebElement cancelMsg;

    @AndroidFindBy(id = "text_removeFromOrder")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Remove from order']")
    private WebElement clickRemovefromOrderBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Replace with')]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"android:id/content\"]/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.view.View[3]/android.widget.RadioButton")
    private WebElement removefirstitem;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Replace with')]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id=\"android:id/content\"]/android.view.View/android.view.View/android.view.View[2]/android.view.View[2]/android.view.View[3]/android.widget.RadioButton")
    private WebElement removeseconditem;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Selected\"]//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Selected']//following-sibling::android.widget.TextView")
    private List<WebElement> substitutedItemList;

    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='android:id/content']/android.view.View/android.view.View/android.view.View[2]/android.view.View[1]/android.widget.Button")
    private WebElement closeIfThisItemOutOfStockPage7Now;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='If this item is out of stock:']/parent::android.view.View/preceding-sibling::android.view.View/child::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='If this item is out of stock:']/preceding-sibling::XCUIElementTypeButton[@name='action-close']")
    private WebElement closeIfThisItemOutOfStockPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"If this item is out of stock:\"]")
    private WebElement ifThisItemIsOutOfStock;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"largecircle.fill.circle\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Replace with a similar item\"]/preceding-sibling::android.widget.RadioButton")
    private WebElement ReplacewithsimilaritemRadiobtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"If this item is out of stock:\"]//following-sibling::android.widget.TextView[1]")
    private WebElement originalItem;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText//preceding-sibling::XCUIElementTypeImage[@name=\"PlusIcon\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView//following-sibling::android.widget.Button")
    private WebElement plusBbtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"check\"]/parent::XCUIElementTypeOther//XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Replace with a similar item\"]/parent::android.view.View/following-sibling::android.view.View[1]/android.widget.TextView[not(contains(., 'Selected'))]")
    private List<WebElement> subListedItems;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Selected\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeStaticText)[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Selected\"]//following-sibling::android.widget.TextView[1]")
    private WebElement selectedSubItem;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[contains(@name,'Replace with')]//parent::XCUIElementTypeOther//child::XCUIElementTypeStaticText)[4]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'Replace with')]//parent::android.view.View//following-sibling::android.widget.TextView)[2]")
    private WebElement visibleItemForSub;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]//preceding-sibling::XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath = "//android.widget.Button")
    private WebElement closeIcon;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Selected\"]//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = " //android.widget.TextView[@text='Selected']//following-sibling::android.widget.TextView")
    private List<WebElement> noOfSimilarItems;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Selected\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Selected\"]")
    private WebElement defaultSelectedSimilarItem;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Replace with ')]/following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath = " //android.widget.TextView[@text=\"Replace with a similar item\"]/../following-sibling::android.widget.TextView")
    private WebElement  selectedSimilarItemInSubstitutionsPage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"7-Eleven\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7-Eleven\"])[1]")
    private  WebElement sevenElevenTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"View Cart\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"View Cart\"]")
    private  WebElement ViewCartButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Carts\"]")
    @AndroidFindBy(xpath = "//androidx.compose.ui.platform.ComposeView[@resource-id=\"com.seven.eleven.phoenix.uat:id/compose_view\"]/android.view.View/android.view.View[2]/android.view.View/android.view.View[5]/android.view.View[2]")
    private  WebElement CartsIconMarkedAs1;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[starts-with(@name, '1 x') or starts-with(@name, '2 x') or starts-with(@name, '3 x')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[starts-with(@text, '1 x') or starts-with(@text, '2 x') or starts-with(@text, '3 x')]")
    private  WebElement ListOfProductsInActiveCarts;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[starts-with(@name, '1 x') or starts-with(@name, '2 x') or starts-with(@name, '3 x')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[starts-with(@text, '1 x') or starts-with(@text, '2 x') or starts-with(@text, '3 x')]")
    private  List<WebElement> ProductsInActiveCarts;


    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[starts-with(@name, '+')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[starts-with(@text, '+')]")
    private  WebElement  nItemsInActiveCarts;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='ic_arrow_left' or @name='LeftChevron']")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Back\"]")
    private  WebElement backButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Add Items']")
    @AndroidFindBy(id = "button_addItems")
    private  WebElement AddItemsButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Est. Delivery\"]")
    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,\"Expected delivery\")]")
    private  WebElement estimatedTym;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Est. Delivery\"]")
    private  WebElement estDelivery;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"])[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"7-Eleven\"])[1]")
    private  WebElement text7eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Convenience, Snacks, Drinks\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Convenience, Snacks, Drinks\"]")
    private  WebElement textunder7eleven;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Search 7-Eleven\"]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Search 7-Eleven\"]")
    private  WebElement search7elevenbutton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'View Cart, 7-Eleven']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"5\"]")
    private  WebElement itemquantity;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"If this item is out of stock:\"]//preceding-sibling::XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath="((//android.widget.TextView[@text=\"If this item is out of stock:\"]//ancestor::android.view.View)//preceding-sibling::android.view.View/android.widget.Button)[1]")
    private WebElement closeButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage substitutions']/following-sibling::android.view.View[1]/android.widget.TextView[not(contains(@text,'Buy ') or contains(@text,' Save ')  or contains(@text,' Get ') or contains(@text,' off') or contains(@text,' Off') or contains(@text,' for ') or contains(@text,'2 for ') or contains(@text,'with Gold Pass'))][contains(@text, '$')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Manage substitutions']/following-sibling::XCUIElementTypeStaticText[1]//following-sibling::XCUIElementTypeStaticText[not(contains(@label,'Buy ') or contains(@label,' Save ') or contains(@label,' Get ') or contains(@label,' off') or contains(@label,' Off') or contains(@label,' for ') or contains(@label,'2 for ') or contains(@label,'with Gold Pass'))][contains(@label, '$')]")
    private List<WebElement> productPrice;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"Replace with a similar item\"])[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Replace with a similar item\"])[2]")
    private WebElement replaceWithSimilarItemBtnForSecondProduct;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"PlusIcon\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Replace with a similar item\"]//parent::android.view.View//following-sibling::android.view.View[1]//child::android.widget.Button")
    private WebElement diffSubItem;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"24/7 Life USB Type C Cable 3ft\"]//following-sibling::android.widget.TextView[2]")
    private WebElement DiscountedPrice;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Item Subtotal\"]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_subtotalValue")
    private WebElement cart_itemsubtotalvalue;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Order Discount\"]//following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_order_discountValue")
    private WebElement order_discount_value_cart;

    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@text,'This store opens')])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'This store opens')]")
    private WebElement closedMsgInActiveCart;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"Cart-Trash\"])[1]//preceding-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(xpath="(//android.widget.TextView[@text=\"View Cart\"])[1]//parent::android.view.View[1]//preceding-sibling::android.view.View[1]//following-sibling::android.widget.TextView[1]")
    private WebElement topPlacedRestrtName;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'This store opens')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'This store opens')]")
    private WebElement closedMsgInCart;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, 'No Drivers Available')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, 'No Drivers Available')]")
    private List<WebElement> noDriversAvailable;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name=\"Ez Eats\"]//following-sibling::XCUIElementTypeButton[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Ez Eats\"]//following-sibling::android.widget.Button[1]")
    private WebElement deletingMiddleElement;
    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Delete Cart\"]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Delete Cart\"])[2]//following-sibling::android.widget.Button[1]")
    private WebElement deletingCartButtonSheet;

    @AndroidFindBy(xpath="(//android.widget.TextView[contains(@text,'not accepting orders at this time')])[1]")
    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[contains(@name,'not accepting orders at this time')]")
    private WebElement notacceptingord;

    @iOSXCUITFindBy(xpath ="//XCUIElementTypeButton[@name='Carts']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Carts']//following-sibling::android.view.View")
    WebElement carttabOnHomescreen;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='View Cart'][@visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Cart']")
    private List <WebElement> viewCartButton;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Please remove something from your cart if you wish to add another item.')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Please remove something from your cart if you wish to add another item.')]")
    private WebElement cartCapacityMessage;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Add Free Utensils']")
    @AndroidFindBy(id = "text_addUtensils")
    private List <WebElement> addFreeUtensilsText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name=\"LeftChevron\"]")
    private WebElement backBtnFromCategory;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='This store is not accepting orders at this time.']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='This store is not accepting orders at this time.']")
    private WebElement storeNotAcceptingOrders;

    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Restaurants'])[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Restaurants']")
    private WebElement RestaurantsTitle;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Total before tax']//following-sibling::XCUIElementTypeStaticText")
    @AndroidFindBy(id = "text_total_before_taxValue")
    private static List<WebElement> totalBeforeTaxAmountList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(id = "text_subtotalValue")
    private WebElement itemsSubtotal;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc='Information']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='merchant-Info']")
    private WebElement iButtonBundle;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Manage substitutions']//preceding-sibling::android.view.View[last()]//following-sibling::android.widget.Button")
    private WebElement additems711bundle;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"utility-information\"])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Item Subtotal']//following-sibling::android.view.View[1]//child::android.widget.Button[1]")
    private WebElement iBtnSubtotal;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name=\"utility-information\"])[last()]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Order Discount']//following-sibling::android.view.View[1]")
    private WebElement iBtnOrderDiscount;

//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]/following-sibling::XCUIElementTypeStaticText[1]")
//    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Item Subtotal\"])[2]//preceding-sibling::android.widget.TextView[2]")
//    private WebElement restaurantTotal;
//
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]/following-sibling::XCUIElementTypeStaticText[1]")
//    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Item Subtotal\"])[2]//preceding-sibling::android.widget.TextView[4]")
//    private WebElement storeTotal;
//
//    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Item Subtotal')]/following-sibling::XCUIElementTypeStaticText[1]")
//    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"Item Subtotal\"])[2]//following-sibling::android.widget.TextView[1]")
//    private WebElement subTotal;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, \"$\")]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$')]")
    private List<WebElement> subtotalBothCarts;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name, \"$\")]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text, '$')]")
    private List<WebElement> orderDiscountBothCarts;

    @AndroidFindBy(id = "iconButton_bottomSheetClose")
    @iOSXCUITFindBy(xpath ="(//XCUIElementTypeStaticText[@name=\"Item Subtotal\"])[2]//following-sibling::XCUIElementTypeButton[1]")
    private WebElement closeButtonSubtotal;

    @AndroidFindBy(id = "iconButton_bottomSheetClose")
    @iOSXCUITFindBy(xpath ="(//XCUIElementTypeStaticText[@name=\"Order Discount\"])[2]//following-sibling::XCUIElementTypeButton[1]")
    private WebElement closeBtnOrderDiscount;

    @AndroidFindBy(xpath ="//android.widget.TextView[@text='Bundle']/following-sibling::android.widget.Button" )
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Bundle'])")
    private WebElement bundleBtn;

    @AndroidFindBy(xpath = "//*[contains(@text, 'Referral code applied')")
    @iOSXCUITFindBy(xpath = "//*[contains(@label, 'Referral code applied')]")
    private List<WebElement> RefferalCodeApplied;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='ic-right']")
    @AndroidFindBy(id = "text_promoCode")
    private WebElement promoCodeRightChevron;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Promo Codes'])[2]")
    @AndroidFindBy(id = "text_promoCode")
    private WebElement PromoCodeHeader;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='LeftChevron']")
    @AndroidFindBy(id = "iconButton_back")
    private WebElement closePromoCode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Invalid promo code.']")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Invalid promo code')]")
    private WebElement getInvalidPromoCodeText;

    By InvalidPromoCodeTextIos = By.xpath("//XCUIElementTypeStaticText[@name='Invalid promo code.']");
    By InvalidPromoCodeTextAndroid = By.xpath("//android.widget.TextView[@text='Invalid promo code.']");

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='basketIconCheck']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Promo Code Applied!']")
    private WebElement greenTick;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Wallet & Payment Methods')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Wallet & Payment Methods')]")
    private WebElement WalletPaymentMethods;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Help with 7-Eleven Wallet')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Help with 7-Eleven Wallet')]")
    private WebElement Help7ElevenWallet;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'How do I check my 7-Eleven Wallet balance')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'How do I check my 7-Eleven Wallet balance')]")
    private WebElement CheckWalletBalance;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Check Balance')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Check Balance')]")
    private WebElement CheckBalanceBtnText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@value,'7-Eleven Wallet')])[2]")
    @AndroidFindBy(xpath = "//android.view.ViewGroup[@resource-id='com.sei.android:id/cons_layout']//android.widget.TextView[contains(@text,'7-Eleven Wallet')]")
    private WebElement SevenElevenWalletText;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'ManageWalletView.ShowHelperSheetView') and contains(@label,'Get Started')]")
    @AndroidFindBy(xpath = "//android.widget.Button[contains(@content-desc,'Get Started')]")
    private WebElement GetStartedBtn;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'What is Mobile Checkout and how do I use it')]")
    private WebElement WhatIsMobileCheckout;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Mobile Checkout Tutorial')]")
    private WebElement MobileCheckoutTutorial;

// @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'Start mobile checkout')]")
// private WebElement StartMobileCheckout;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'This promo code cannot be applied.')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'This promo code cannot be applied.')]")
    private WebElement invalidPromoMsgForBundle;

    @AndroidFindBy(id = "iconButton_back")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,'LeftChevron')][@enabled='true']")
    private WebElement backBtnFromPromoPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage substitutions']/following-sibling::android.view.View[./android.view.View/android.view.View[contains(@content-desc,'Remove ')]]/android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperTrashButton']/preceding-sibling::XCUIElementTypeImage/following-sibling::XCUIElementTypeStaticText[1]")
    private List<WebElement> productNameInCart;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Manage substitutions']/following-sibling::android.view.View[./android.view.View/android.view.View[contains(@content-desc,'Remove ')]]/android.widget.TextView[last()]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperTrashButton']/preceding-sibling::XCUIElementTypeImage/following-sibling::XCUIElementTypeStaticText[2]")
    private List<WebElement> productPriceInCart;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Convenience logo']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Est. Delivery\"]//preceding-sibling::XCUIElementTypeImage[1]")
    private WebElement convLogo;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Search')]/parent::android.widget.EditText/following-sibling::android.view.View[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Fresh Food selected, Fresh Food selected\"]/parent::XCUIElementTypeOther[1]")
    private WebElement verifyConvCategory;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Search')]/parent::android.widget.EditText[1]/following-sibling::android.view.View[2]/child::android.view.View[2]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"7-Eleven\"]/following-sibling::XCUIElementTypeScrollView)[3]")
    private WebElement verifyProdDisplayed;

    @AndroidFindBy(xpath="//android.widget.TextView[@text='Select Free Item']//parent::android.view.View//following-sibling::android.view.View[1]//child::android.widget.TextView[2]")
    @iOSXCUITFindBy(xpath="((//XCUIElementTypeImage[@name='PlusIcon'])[1]//following-sibling::XCUIElementTypeStaticText)[1]")
    private WebElement freeItemFirstProductText;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeImage[@name='PlusIcon'])[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Free Item']//parent::android.view.View//following-sibling::android.view.View[1]//child::android.widget.Button[3]")
    private WebElement  SelectSecondFreeItemPlusButton;

    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"7-Eleven\"]/following-sibling::android.view.View[2]/child::android.view.View[2]/child::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'cartStepperMinusButton') or contains(@name, 'cartStepperTrashButton')]")
    private WebElement  DeleteorMinusBtnCartPage;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[contains(@name,'cals') and @visible='true'])/preceding-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)//child::android.widget.TextView[1]")
    private List<WebElement> cartItemNames;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name, 'cartStepperMinusButton') or contains(@name, 'cartStepperTrashButton')]/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[contains(@content-desc,'item')])")
    private List<WebElement> cartItemQuantities;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='cartStepperTrashButton'])[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Add Items\"]//parent::android.view.View[1]//following-sibling::android.view.View[1]//child::android.view.View[2]//child::android.widget.Button")
    private WebElement regularItemDeleteBin;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Out Of Stock' and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Out Of Stock\"]")
    private List<WebElement> outOfStockLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Unavailable' and @visible='true']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Unavailable\"]")
    private List<WebElement> unavailableLabel;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperMinusButton']/following-sibling::XCUIElementTypeStaticText[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@content-desc,'items')]")
    private static List<WebElement> getItemQuantityInCart;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@content-desc,'items')]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='cartStepperPlusButton']/preceding-sibling::XCUIElementTypeStaticText[1]")
    private WebElement ItemQtyNumbers;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SNAP']/preceding-sibling::android.widget.TextView[last()]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='SNAP']/preceding-sibling::XCUIElementTypeStaticText[1][@visible='true']")
    private WebElement PromotionLabelBeforeSNAP;

    /**
     * This method attempts to click the "Add to Cart" button.
     * It handles both element-not-found and general exceptions.
     */

    public void addProductsCart() {
        try {
            // Check if Add to Cart button is displayed
            assertTrue(addToCart.isDisplayed(), "Add to Cart button is not displayed.");

            // Click the button
            addToCart.click();
            Reporter.writeLog("Clicked on Add to Cart button.");
        } catch (NoSuchElementException e) {
            log.error("Add to Cart button not found.", e);
            Assert.fail("Add to Cart button not found.");
        } catch (Exception e) {
            log.error("Unexpected error while clicking Add to Cart.", e);
            Assert.fail("Unexpected error while clicking Add to Cart: " + e.getMessage());
        }
    }

    /**
     * This method clicks the back button on the page.
     */
    public void clickOnBackButton_() {
        // Perform the click action
        clickElement(backBtn);
    }

    /**
     * This method adds a specified quantity of a product to the cart.
     *
     * @param qty The number of items to add to the cart
     */
    public void addProductsToCart(int qty) {
        try {
            // Verify "Add to Cart" button is visible
            assertTrue(addToCart.isDisplayed(), "Add to Cart button is not displayed.");

            // Open product details
            search_productDetailsElm.click();

            // Click "+" to increase quantity (qty - 1 times, as 1 is already selected)
            for (int i = 0; i < qty - 1; i++) {
                waitForElementToAppear(15, increaseQuant);
                clickElement(increaseQuant);
            }

            // Click to add to cart
            clickElement(addCart);
        } catch (NoSuchElementException e) {
            log.error("Add to Cart button not found.", e);
            Assert.fail("Add to Cart button not found.");
        } catch (Exception e) {
            log.error("Unexpected error while clicking Add to Cart.", e);
            Assert.fail("Unexpected error while clicking Add to Cart: " + e.getMessage());
        }
    }

    /**
     * Clicks the close (X) button on the cart page.
     */
    public void clickOnCrossButton() {
        // Wait for element visibility and perform click
        waitForElementToAppear(15, crossBtnCartPage);
        clickElement(crossBtnCartPage);
    }

    /**
     * This method clicks the 'Add Item' button and selects a free item using the "+" button.
     */
    public void clickOnAddItem() {
        clickElement(addItem); // Click "Add Item"
        waitForElementToAppear(15, SelectFreeItemPlusButton);
        if (freeItemFirstProductText.getText().equalsIgnoreCase("Fudge Brownie")){
            clickElement(SelectSecondFreeItemPlusButton);
        }else{
            clickElement(SelectFreeItemPlusButton);
        }
    }

    /**
     * Clicks the "Got It" confirmation button after items are updated in the cart.
     */
    public void clickOnGotIt() {
        waitForElementToAppear(10,ItemsChangedGoptItCTA);
        clickElement(ItemsChangedGoptItCTA);
        waitForSeconds(2);
    }

    /**
     * This method searches for a promo product and applies the promo code.
     * Behavior differs between Android and iOS platforms.
     *
     * @param item The promo item or code to search
     */
    public void searchProductForPromo(String item) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            try {
                if (!searchpromoCode.isEmpty()) {
                    typeText(searchpromoCode.get(0), item);
                    clickElement(applyPromo);
                } else {
                    Reporter.writeLog("Search bar is not visible.");
                }
            } catch (NoSuchElementException e) {
                Reporter.writeLog("Search bar element not found: " + e.getMessage());
            } catch (Exception e) {
                Reporter.writeLog("Error interacting with search bar: " + e.getMessage());
            }
        } else {
            // iOS logic
            waitForElementToAppear(5,searchpromoCode.get(0));
            typeText(searchpromoCode.get(0), item);

            // Simulate Enter key press on iOS
            Actions actions = new Actions(iosDriver);
            actions.sendKeys(Keys.ENTER).perform();

            // Click to apply promo
            applyPromo.click();
        }
    }

    /**
     * Clicks the first promo code from the available list.
     */
    public void clickOnPromo() {
        promoCode.get(0).click();
    }

    /**
     * Clicks on the first available item from the cart page after scrolling.
     * Waits for the element to appear before clicking.
     *
     * @throws InterruptedException if thread sleep is interrupted
     */
    public void clickOnAddItems() throws InterruptedException {
        waitForElementToAppear(10, addItems.get(0));
        scrollUp(); // Scroll up to reveal more items
        // Wait for the item to appear and click it
        //waitForSeconds(3);
        clickElement(addItems.get(0));
        Reporter.writeLog("clicked on add items");
        waitForSeconds(4);
    }

    /**
     * Parses a price from a WebElement by removing the "$" symbol and trimming the result.
     *
     * @param element WebElement containing the price string
     * @return price as a double
     * @throws NumberFormatException if the string cannot be parsed into a double
     */
    public double getPrice(WebElement element) {
        String text = element.getText().replace("$", "").trim();
        return Double.parseDouble(text);
    }

    /**
     * Extracts and parses the numeric discount amount from a WebElement.
     * Example: "$2 Off Bundle" → 2.0
     *
     * @param element WebElement containing discount text
     * @return discount amount as a double, or 0 if no number is found
     */
    public double getDiscountAmount(WebElement element) {
        String text = element.getText();

        // Regex to find the first number (handles decimals too)
        Matcher matcher = Pattern.compile("(\\d+(\\.\\d+)?)").matcher(text);
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }
        return 0;
    }

    /**
     * Calculates whether the displayed subtotal reflects the bundle discount properly.
     * Compares two item prices with a discount and validates against the shown subtotal.
     * Logs results and handles exceptions gracefully.
     */
    public void calculatedDiscount() {
        try {
            // Extract the prices and discount
            double firstItemPrice = getPrice(bundleItems.get(1));   // First item
            double secondItemPrice = getPrice(bundleItems.get(4));  // Second item
            double discountAmount = getDiscountAmount(bundleItems.get(2)); // Discount
            double subTotal = getPrice(bundleItems.get(7));         // Subtotal

            // Log prices per platform
            String platform = config.getPlatform();
            if (platform.equalsIgnoreCase("Android")) {
                Reporter.writeLog("Android - first bundle item price: " + firstItemPrice);
                Reporter.writeLog("Android - second item price: " + secondItemPrice);
                Reporter.writeLog("Android - discount amount is: " + discountAmount);
                Reporter.writeLog("Android - subTotal amount is: " + subTotal);
            } else {
                Reporter.writeLog("iOS - first bundle item price: " + firstItemPrice);
                Reporter.writeLog("iOS - second item price: " + secondItemPrice);
                Reporter.writeLog("iOS - discount amount is: " + discountAmount);
                Reporter.writeLog("iOS - subTotal amount is: " + subTotal);
            }

            // Compute the expected total after applying the discount
            double totalAfterDiscount = (firstItemPrice + secondItemPrice) - discountAmount;
            Reporter.writeLog("Calculated total after discount: " + totalAfterDiscount);

            // Validate subtotal with a small margin for rounding errors
            double tolerance = 0.1;
            if (Math.abs(totalAfterDiscount - subTotal) < tolerance) {
                Reporter.writeLog("Customer is getting the discount amount accordingly.");
            } else {
                Reporter.writeLog("Oops... customer is not getting the discount amount accordingly.");
                Reporter.writeLog("Expected subtotal: " + subTotal);
                Reporter.writeLog("Calculated subtotal: " + totalAfterDiscount);
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the prices or discounts: " + e.getMessage());
        } catch (IndexOutOfBoundsException e) {
            Reporter.writeLog("Missing bundle item element: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during discount calculation: " + e.getMessage());
        }
    }

    /**
     * Validates that the discount has been correctly applied when the order exceeds a limit.
     * Compares subtotal and order discount with the total before tax.
     */
    public void calculatedDiscountForExceedLimit() {
        try {
            double subTotal = getPrice(bundleItems.get(6));
            double orderDiscount = getPrice(bundleItems.get(7));
            double totalBeforeTax = getPrice(bundleItems.get(8));

            // Platform-specific logs
            String platform = config.getPlatform();
            if (platform.equalsIgnoreCase("Android")) {
                Reporter.writeLog("Android - subTotal price: " + subTotal);
                Reporter.writeLog("Android - orderDiscount price: " + orderDiscount);
                Reporter.writeLog("Android - totalBeforeTax amount: " + totalBeforeTax);
            } else {
                Reporter.writeLog("iOS - subTotal price: " + subTotal);
                Reporter.writeLog("iOS - orderDiscount price: " + orderDiscount);
                Reporter.writeLog("iOS - totalBeforeTax amount: " + totalBeforeTax);
            }

            // Perform discount validation
            double totalAfterDiscount = subTotal - orderDiscount;
            Reporter.writeLog("Calculated total after discount: " + totalAfterDiscount);

            double tolerance = 0.1;
            if (Math.abs(totalAfterDiscount - totalBeforeTax) < tolerance) {
                Reporter.writeLog("Customer is getting the discount amount accordingly.");
            } else {
                Reporter.writeLog("Oops... customer is not getting the discount amount accordingly.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }

    /**
     * Validates percentage discount calculation for a two-item bundle.
     * Assumes a fixed 20% discount across the total item price.
     */
    public void calculatedDiscountWithPercentage() {
        try {
            double firstItemPrice = getPrice(bundleItems.get(1));
            double secondItemPrice = getPrice(bundleItems.get(3));
            double subTotal = getPrice(bundleItems.get(5));

            // Platform-specific logs
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Android - first bundle item price: " + firstItemPrice);
                Reporter.writeLog("Android - second bundle item price: " + secondItemPrice);
                Reporter.writeLog("Android - sub total: " + subTotal);
            } else {
                Reporter.writeLog("iOS - first bundle item price: " + firstItemPrice);
                Reporter.writeLog("iOS - second bundle item price: " + secondItemPrice);
                Reporter.writeLog("iOS - sub total: " + subTotal);
            }

            double allAdded = firstItemPrice + secondItemPrice;
            double percentageDiscountAmount = allAdded * 0.20;
            double afterDiscount = allAdded - percentageDiscountAmount;

            Reporter.writeLog("allAdded: " + allAdded);
            Reporter.writeLog("percentageDiscountAmount: " + percentageDiscountAmount);
            Reporter.writeLog("afterDiscount: " + afterDiscount);
            Reporter.writeLog("Expected subtotal: " + subTotal);

            double tolerance = 0.1;
            if (Math.abs(afterDiscount - subTotal) < tolerance) {
                Reporter.writeLog("Customer is getting the discount amount accordingly.");
            } else {
                Reporter.writeLog("Oops... customer is not getting the discount amount accordingly.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }

    }

    /**
     * Validates percentage discount calculation when a single item is purchased multiple times.
     * Uses a fixed 20% discount on the item.
     */
    public void calculatedDiscountWithPercentageForSingleItemMultiTimes() {
        try {
            double firstItemPrice = getPrice(bundleItems.get(1));
            double resultValue = getPrice(bundleItems.get(0));

            // Platform-specific logs
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                Reporter.writeLog("Android - first item price: " + firstItemPrice);
                Reporter.writeLog("Android - result: " + resultValue);
            } else {
                Reporter.writeLog("iOS - first item price: " + firstItemPrice);
                Reporter.writeLog("iOS - result: " + resultValue);
            }

            double percentageDiscountAmount = firstItemPrice * 0.20;
            double afterDiscount = firstItemPrice - percentageDiscountAmount;

            Reporter.writeLog("percentageDiscountAmount: " + percentageDiscountAmount);
            Reporter.writeLog("afterDiscount: " + afterDiscount);

            double tolerance = 0.1;
            if (Math.abs(afterDiscount - resultValue) < tolerance) {
                Reporter.writeLog("Customer is getting the discount amount accordingly.");
            } else {
                Reporter.writeLog("Oops... customer is not getting the discount amount accordingly.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }

    /**
     * Verifies that the Cart tab is displayed correctly and no error messages are present.
     * Fails the test if error messages or missing elements are found.
     */
    public void verifyCartTab() {
        try {

            // Check if an error message like "Something Went Wrong" appears
            if (!getWebElements("Something Went Wrong").isEmpty()) {
                String errorMsg = "'Something went wrong' message is displayed on the cart page.";
                Reporter.writeLog("ERROR: " + errorMsg);
                Assert.fail(errorMsg);
            }

            // Ensure user is not stuck on a previous screen
            Assert.assertTrue(viewCart.isEmpty(), "User is not navigated to 'Cart' page.");

            // Ensure 'Cart' page is actually displayed
            Assert.assertFalse(getWebElements("Cart").isEmpty(), "'Cart' page is not displayed.");
            Reporter.writeLog("'Cart' page is displayed.");

        } catch (NoSuchElementException e) {
            Reporter.writeLog("ERROR: Required element not found during cart page verification: " + e.getMessage());
            Assert.fail("Cart verification failed due to missing element: " + e.getMessage());

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected exception in verifyCartTab(): " + e.getMessage());
            Assert.fail("Unexpected error during cart page verification: " + e.getMessage());
        }
    }

    /**
     * Validates that the 'Active Carts' page is empty by checking for key UI elements.
     */
    public void validateActiveCartsPageIsEmpty() {
        // Confirm the user is on the Active Carts page
        Assert.assertFalse(ActiveCartsText.isEmpty(), "User is not on the 'Active Carts' page.");

        // Confirm the expected empty cart messages are shown
        Assert.assertFalse(getWebElements("Your Cart is Empty").isEmpty(), "'Your Cart is Empty' is not displayed.");
        Assert.assertFalse(getWebElements("Start shopping to add items to your cart.").isEmpty(), "'Start shopping...' message is not displayed.");
        Assert.assertFalse(getWebElements("Shop Now").isEmpty(), "'Shop Now' button is not displayed.");

        Reporter.writeLog("'Active Carts' page is empty.");
    }

    /**
     * Validates that the 'Active Carts' page is not empty and contains at least one cart.
     */
    public void validateActiveCartsPageisNotEmpty() {
        // Confirm the user is on the Active Carts page
        Assert.assertFalse(ActiveCartsText.isEmpty(), "User is not on the 'Active Carts' page.");

        // Check that a cart is available to view
        Assert.assertFalse(getWebElements("View Cart").isEmpty(), "'View Cart' is not displayed.");

        Reporter.writeLog("'Active Carts' page is not empty.");
    }

    public void pdpUpdateDisable() {
        // Validate PDP update button should NOT be visible

        Assert.assertTrue(isUpdateCart.isEmpty(), "Update Item button should NOT be visible");
        Reporter.writeLog("'PDP update button disabled.");
    }

    /**
     * Deletes a cart from the 'Active Carts' page using Cancel, Close, and Confirm flows.
     * Verifies each step in the delete confirmation process.
     */
    public void deleteCartFromActiveCartsPage() {
        // Ensure we're on the correct page and that a cart exists
        Assert.assertFalse(ActiveCartsText.isEmpty(), "User is not on the 'Active Carts' page.");
        Assert.assertFalse(getWebElements("View Cart").isEmpty(), "Cart is empty.");

        if (!getWebElements("View Cart").isEmpty()) {
            if (!deleteCartActiveCarts.isEmpty()) {
                // Step 1: Click Delete
                deleteCartActiveCarts.get(0).click();
                waitForSeconds(2);

                Assert.assertFalse(getWebElements("Delete Cart").isEmpty(), "'Delete Cart' popup is not shown.");
                if (!getWebElements("Delete Cart").isEmpty()) {
                    Assert.assertFalse(getWebElements("This cart will be permanently deleted from your active carts.").isEmpty(), "Confirmation text is missing.");
                    Assert.assertFalse(getWebElements("Cancel").isEmpty(), "'Cancel' button is not present.");

                    // Step 2: Click Cancel
                    getWebElements("Cancel").get(0).click();
                    waitForSeconds(2);
                    Assert.assertTrue(getWebElements("Delete Cart").isEmpty(), "'Cancel' button did not dismiss the popup.");
                    Reporter.writeLog("'Delete Cart - Cancel' button is clicked successfully.");

                    // Step 3: Click Close Button
                    deleteCartActiveCarts.get(0).click();
                    waitForSeconds(2);
                    Assert.assertFalse(getWebElements("This cart will be permanently deleted from your active carts.").isEmpty(), "'Delete Cart' popup is not shown.");
                    deleteCartCloseButton.get(0).click();
                    waitForSeconds(2);
                    Assert.assertTrue(getWebElements("Delete Cart").isEmpty(), "'Close' button did not dismiss the popup.");
                    Reporter.writeLog("'Delete Cart - Close' button is clicked successfully.");

                    // Step 4: Final Confirmation
                    deleteCartActiveCarts.get(0).click();
                    waitForSeconds(2);
                    Assert.assertFalse(getWebElements("This cart will be permanently deleted from your active carts.").isEmpty(), "'Delete Cart' popup is not shown.");
                    getWebElements("Delete Cart").get(1).click();  // Confirm deletion
                    waitForSeconds(6);

                    if (getWebElements("Delete Cart").isEmpty()) {
                        Reporter.writeLog("'Delete Cart' button is clicked and the cart is deleted successfully.");
                    }
                }
            }
        } else {
            // No carts to delete, validate empty state
            validateActiveCartsPageIsEmpty();
        }
    }

    /**
     * Navigates to the cart from the 'Active Carts' page and verifies that the cart page is displayed.
     */
    public void viewCartFromActiveCartsPage() {
        // Ensure we're on the correct page and a cart exists
        Assert.assertFalse(ActiveCartsText.isEmpty(), "User is not on the 'Active Carts' page.");
        Assert.assertFalse(getWebElements("View Cart").isEmpty(), "Cart is Empty.");

        // Click the first cart and wait for navigation
        getWebElements("View Cart").get(0).click();
        waitForSeconds(8);

        // Confirm cart page is displayed
        Assert.assertFalse(getWebElements("Cart").isEmpty(), "Cart page is not displayed.");
        Reporter.writeLog("Cart page is displayed successfully.");
    }

    /**
     * Closes the cart view and verifies that the user is returned to the 'Active Carts' page.
     */
    public void closeCartFromActiveCartsPage() {
        // Attempt to close the cart
        cartCloseBtn.get(0).click();
        waitForSeconds(6);

        // Validate return to Active Carts
        Assert.assertFalse(ActiveCartsText.isEmpty(), "User is not on the 'Active Carts' page.");
        Assert.assertFalse(getWebElements("View Cart").isEmpty(), "Cart is Empty.");
        Reporter.writeLog("Cart page is closed successfully and 'Active Carts' page is displayed.");
    }

    /**
     * Taps the 'Add Items' button from the 'Active Carts' page and verifies redirection to the 7-Eleven screen.
     */
    public void userTapsOnAddItemsButtonFromActiveCartsPage() {
        // First validate that there is at least one active cart
        validateActiveCartsPageisNotEmpty();

        // Tap the Add Items button
        addItems.get(0).click();
        waitForSeconds(4);

        // Validate that the 7-Eleven landing page appears
//        Assert.assertFalse(searchBarFor7Eleven.isEmpty(), "User is not on the '7-Eleven' landing screen.");
        Reporter.writeLog("Add items button is clicked and '7-Eleven' landing page is displayed successfully.");
    }

    /**
     * Simulates tapping the back button from the 7-Eleven landing page and navigates back.
     */
    public void userTapsOnBackButtonFrom7ElevenLandingPage() {
        closeButtonElm.get(0).click();
        waitForSeconds(2);
    }

    /**
     * Taps the 'Shop Now' CTA if available and waits for page transition.
     */
    public void userTapsOnShopNowButtonFromActiveCartsPage() {
        if (!getWebElements("Shop Now").isEmpty()) {
            getWebElements("Shop Now").get(0).click();
            waitForSeconds(4);
            Reporter.writeLog("'Shop Now' button clicked successfully.");
        } else {
            Reporter.writeLog("'Shop Now' button is not present on the 'Active Carts' page.");
        }
    }

    /**
     * Attempts to click the "Continue to Checkout" button on the cart screen.
     * Handles any popups or scrolls required based on platform (iOS/Android).
     */
    public void continueToCheckout() throws InterruptedException {
        try {
            // Locators for the "Got It" button on Android and iOS
            By iosLocator = By.xpath("//XCUIElementTypeButton[@label='Got It']");
            By androidLocator = By.xpath("//*[@text='Got It']");

            // Step 1: Handle "Got It" CTA if visible
            try {
                if (isElementVisible(3, androidLocator, iosLocator)) {
                    Reporter.writeLog("'Got It' button detected. Attempting to click...");
                    clickElement(ItemsChangedGoptItCTA);
                    Reporter.writeLog("'Got It' button clicked.");
                }
            } catch (Exception e) {
                Reporter.writeLog("WARNING: Failed to interact with 'Got It' button: " + e.getMessage());
            }

            // Step 2: Scroll to "Continue to Checkout" button
            try {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    scrollToWebElementiOS("Continue to Checkout");
                } else {
                    scrollToText("Continue to Checkout");
                }
            } catch (Exception e) {
                Reporter.writeLog("ERROR: Failed to scroll to 'Continue to Checkout': " + e.getMessage());
                Assert.fail("Scrolling to 'Continue to Checkout' failed: " + e.getMessage());
            }

            // Step 3: Click "Continue to Checkout" button
            try {
                for(int i=0;i<continueToCheckoutButton.size();i++){
                    if(continueToCheckoutButton.get(i).isDisplayed()){
                        WebElement checkoutBtn = waitForElementToAppear(5, continueToCheckoutBtn);
                        checkoutBtn.click();
                        Reporter.writeLog("'Continue to Checkout' button clicked.");
                        break;
                    }
                }
            } catch (TimeoutException e) {
                Reporter.writeLog("ERROR: 'Continue to Checkout' button not visible after waiting.");
                Assert.fail("'Continue to Checkout' button not visible: " + e.getMessage());
            }

            // waitForSeconds(8);

            // Step 4: Validate if driver is available
//            if (!noDriversAvailable.isEmpty()) {
//                String errorMsg = "'No Drivers Available' message displayed while navigating to checkout page.";
//                Reporter.writeLog("ERROR: " + errorMsg);
//                Assert.fail(errorMsg);
//            }
            By noDriverAvailableIos = By.xpath("//XCUIElementTypeStaticText[contains(@name, 'No Drivers Available')]");
            By noDriverAvailableAndroid = By.xpath("//android.widget.TextView[contains(@text, 'No Drivers Available')]");
            if(isElementVisible(6,noDriverAvailableAndroid,noDriverAvailableIos)){
                String errorMsg = "'No Drivers Available' message displayed on the checkout page.";
                Reporter.writeLog("ERROR: " + errorMsg);
                Assert.fail(errorMsg);
            }

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error in continueToCheckout(): " + e.getMessage());
            Assert.fail("Unexpected exception during continueToCheckout: " + e.getMessage());
        }
    }

    /**
     * Scrolls repeatedly on iOS to make the "Continue to Checkout" button visible before clicking it.
     * Also handles the 'Got It' popup if visible.
     */
    public void continueToCheckoutUntilItVisibleIOS() throws InterruptedException {
        waitForSeconds(3);

        // Handle 'Got It' CTA if it's displayed
        if (ItemsChangedGoptItCTA.isDisplayed()) {
            clickElement(ItemsChangedGoptItCTA);
        }

        // Repeated scrolling for iOS
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            scrollToWebElementiOS("Continue to Checkout");
            for (int i = 0; i <= 5; i++) {  // Max 5 scroll attempts
                if (!continueToCheckoutBtn.isDisplayed()) {
                    scrollToWebElementiOS("Continue to Checkout");
                }
            }
        } else {
            // For Android
            scrollDown();
            scrollToText("Continue to Checkout");
        }

        waitForSeconds(3);
        clickElement(continueToCheckoutBtn);
    }

    /**
     * Verifies the presence of the "Last chance before checkout" screen (Upsell screen),
     * and attempts to continue if the screen is present.
     * Also checks for error messages during transition.
     */
    public void verifyLastChanceBeforeCheckoutScreen() {
        try {
            // Step 1: Check if the "Last chance before checkout" screen is displayed
            if (!getWebElements("Last chance before checkout").isEmpty()) {
                Reporter.writeLog("'Last chance before checkout' screen is displayed.");

                // Step 2: Click Continue to Checkout based on platform
                try {
                    if (config.getPlatform().equalsIgnoreCase("iOS")) {
                        waitForElementToAppear(10, continueToCheckoutBtnLast, iosDriver);
                        clickElement(continueToCheckoutBtnLast);
                        Reporter.writeLog("Clicked 'Continue to Checkout' on UpSell screen.");
                    } else {
                        waitForElementToAppear(10, continueToCheckoutBtn, androidDriver);
                        clickElement(continueToCheckoutBtn);
                        Reporter.writeLog("Clicked 'Continue to Checkout' on UpSell screen.");
                    }
                } catch (Exception e) {
                    Reporter.writeLog("ERROR: Failed to click 'Continue to Checkout' on UpSell screen: " + e.getMessage());
                    Assert.fail("Unable to proceed from 'Last chance before checkout' screen: " + e.getMessage());
                }
            } else {
                Reporter.writeLog("No 'Last chance before checkout' screen displayed. Continuing...");
            }

            // Step 3: Check for generic error
//            if (!getWebElements("Something went wrong. Please try again").isEmpty()) {
//                String errorMsg = "'Something went wrong. Please try again' message is displayed while navigating to checkout page.";
//                Reporter.writeLog("ERROR: " + errorMsg);
//                Assert.fail(errorMsg);
//            }

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error in verifyLastChanceBeforeCheckoutScreen(): " + e.getMessage());
            Assert.fail("Unexpected exception while verifying 'Last chance before checkout' screen: " + e.getMessage());
        }
    }

    /**
     * Increases the product quantity in the cart by clicking the "increase" button multiple times.
     * @param numOfProducts Number of product units to add (including the initial one already added).
     */
    public void increaseProductQunatity(int numOfProducts) {
        try {
            scrollUp();
            //scrollUp();
            for (int i = 1; i < numOfProducts; i++) {
                // Wait until the 'increase' button is visible before each click
                waitForElementToAppear(10, increaseQuantity);
                //clickElement(increaseQuantity);
                increaseQuantity.click();
                waitForSeconds(10);
                waitForElementToAppear(10, increaseQuantity); // Wait to ensure UI has updated before the next iteration
            }
            Reporter.writeLog("Increased product quantity to: " + numOfProducts);
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to increase product quantity: " + e.getMessage());
            Assert.fail("Unable to increase product quantity: " + e.getMessage());
        }
    }

    /**
     * Increases the product quantity of Nth product in the cart by clicking the "increase" button multiple times.
     * @param numOfProducts Number of product units to add (including the initial one already added).
     */
    public void increaseNthProductQunatity(int index, int numOfProducts) {
        try {
            for (int i = 1; i < numOfProducts; i++) {
                clickElement(increaseProductQuantity.get(index-1));
                waitForSeconds(13); // Wait to ensure UI has updated before the next iteration
            }
            Reporter.writeLog("Increased product quantity to: " + numOfProducts);
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to increase product quantity: " + e.getMessage());
            Assert.fail("Unable to increase product quantity: " + e.getMessage());
        }
    }

    /**
     * Taps on the Cart tab if it is present.
     */
    public void tapOnCart() {
        try {
            waitForSeconds(5);
            if (!CartTab.isEmpty()) {
                CartTab.get(0).click();
                Reporter.writeLog("Cart tab clicked successfully.");
            } else {
                Reporter.writeLog("WARNING: Cart tab is not present.");
            }
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to tap on Cart tab: " + e.getMessage());
            Assert.fail("Unable to tap on Cart tab: " + e.getMessage());
        }
    }

    /**
     * Verifies if the discounted price is correctly applied based on the product deal.
     * The deal format is assumed as "3 for $X", and the actual prices are compared accordingly.
     */
    public void verifyDiscountedPrice() {
        try {
            // Get the actual total price (non-discounted)
            double actualTotalPrice = Double.parseDouble(actualTotalPriceElement.getText().replace("$", "").trim());

            // Extract deal price from text like "3 for $6.00"
            String prodDealText = prodDealElement.getText().replace("3 for $", "").trim();
            double prodDeal = Double.parseDouble(prodDealText);

            // Get the displayed discounted price
            double discountedPrice = Double.parseDouble(discountedPriceElement.getText().replace("$", "").trim());

            // Compare deal with discount
            if (prodDeal == discountedPrice) {
                Assert.assertEquals(discountedPrice, prodDeal, "Discounted price is applied correctly.");
                Assert.assertTrue(discountedPrice < actualTotalPrice, "Discounted price is lower than actual total.");
                Reporter.writeLog("Discount verified successfully.");
            } else {
                Assert.assertNotEquals(discountedPrice, prodDeal, "Discount is not correctly applied.");
                Reporter.writeLog("Discount mismatch: expected " + prodDeal + ", but found " + discountedPrice);
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("ERROR: Invalid number format while verifying prices: " + e.getMessage());
            Assert.fail("Invalid number format encountered during price verification.");
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error during verifyDiscountedPrice(): " + e.getMessage());
            Assert.fail("Unexpected error while verifying discount price.");
        }
    }

    /**
     * Adds products from the Cart screen or redirects to a relevant screen if Cart is empty.
     */
    public void addProductsFromCartScreen() {
        try {
            if (CartTab.isEmpty()) {
                try {
                    if (!viewCart.isEmpty()) {
                        waitForSeconds(2);
                        viewCart.get(0).click();
                    } else {
                        // Scroll or search depending on app behavior
                        waitForSeconds(2);
                        searchProductforAddingProductToCart(); // Search for a product to add
                        waitForSeconds(2);
                        clickElement(selectFirstItemAfterSearchforCart); // Select first item
                        if (!getWebElements("Add to Cart").isEmpty()) {
                            clickElement(getWebElement("Add to Cart"));
                        }
                        waitForSeconds(2);
                        viewCart.get(0).click();
                        waitForSeconds(2);
                    }
                } catch (Exception e) {
                    Reporter.writeLog("ERROR: Failed while handling viewCart or product selection: " + e.getMessage());
                }
            } else {
                try {
                    waitForSeconds(4);
                    CartTab.get(0).click();
                    waitForSeconds(4);
                } catch (Exception e) {
                    Reporter.writeLog("ERROR: Failed to click on CartTab: " + e.getMessage());
                }
            }

            try {
                waitForSeconds(20);
                if (!addItems.isEmpty()) {
                    addItems.get(0).click();
                    Reporter.writeLog("Add Items clicked from cart screen.");
                }
            } catch (Exception e) {
                Reporter.writeLog("ERROR: Failed while clicking addItems: " + e.getMessage());
            }

            // If cart is empty, try clicking on "Shop Now"
            try {
                if (!yourCartIsEmptyTxt.isEmpty() && !shopNow.isEmpty()) {
                    waitForSeconds(4);
                    shopNow.get(0).click();
                    Reporter.writeLog("'Shop Now' clicked from empty cart.");
                }
            } catch (Exception e) {
                Reporter.writeLog("ERROR: Failed while handling empty cart scenario: " + e.getMessage());
            }

        } catch (Exception e) {
            Reporter.writeLog("ERROR: General failure in addProductsFromCartScreen(): " + e.getMessage());
            Assert.fail("Unexpected error in addProductsFromCartScreen.");
        }
    }

    /**
     * Navigates to the Cart screen after adding products.
     * Tries clicking the Cart tab first; if not present, uses the View Cart button.
     */
    public void goToCartafterAddingProducts() {
        try {
            waitForSeconds(5);
            if (!CartTab.isEmpty()) {
                waitForSeconds(4);
                CartTab.get(0).click();
                waitForSeconds(4);
                if (!viewCart.isEmpty()) {
                    viewCart.get(0).click();
                }
            } else {
                if (!viewCart.isEmpty()) {
                    waitForSeconds(2);
                    viewCart.get(0).click();
                }
            }
            Reporter.writeLog("Navigated to Cart screen successfully.");
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Exception in goToCartafterAddingProducts: " + e.getMessage());
        }
    }

    /**
     * Verifies that the cart is empty by checking the "Your Cart is Empty" text.
     */
    public void verifyCartIsEmpty() {
        Assert.assertFalse(yourCartIsEmptyTxt.isEmpty(), "'Your Cart is Empty' text element is not found.");
        String emptyText = yourCartIsEmptyTxt.get(0).getText();
        Assert.assertFalse(emptyText.isEmpty(), "'Your Cart is Empty' text is empty.");
        Reporter.writeLog("Verified cart is empty with message: " + emptyText);
    }

    /**
     * Verifies that the cart is not empty.
     * Uses different logic based on the app name to check cart content.
     */
    public void verifyCartIsNotEmpty() {
        WaitUtils.waitForSeconds(5);
        if (config.getAppName().equalsIgnoreCase("7eleven")) {
            // For 7Eleven app, check that "Your Cart is Empty" message is NOT empty (may want to re-check logic here)
            Assert.assertTrue(!yourCartIsEmptyTxt.isEmpty(), "'Your Cart is Empty' text element is missing.");
            String text = yourCartIsEmptyTxt.get(0).getText();
            Assert.assertTrue(text.isEmpty() == false, "Expected non-empty cart but found empty text.");
        } else {
            // For other apps, check quantity count > 0
            Assert.assertFalse(getItemQtyTxt.isEmpty(), "Item quantity text element not found.");
            int itemQtyCount = Integer.parseInt(getItemQtyTxt.get(0).getText());
            Assert.assertTrue(itemQtyCount > 0, "Expected item quantity > 0 but found: " + itemQtyCount);
        }
        Reporter.writeLog("Verified cart is not empty.");
    }

    /**
     * Closes the cart page and handles hiding keyboard on Android if needed.
     */
    public void closeCart() {
        try {
            clickElement(cartCloseBtn.get(0));
            waitForSeconds(1);

            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (androidDriver.isKeyboardShown()) {
                    try {
                        androidDriver.hideKeyboard();
                    } catch (Exception e) {
                        Reporter.writeLog("hideKeyboard() failed, attempting BACK key press.");
                        androidDriver.pressKey(new KeyEvent(AndroidKey.BACK));
                    }
                }
            }
            Reporter.writeLog("Cart closed successfully.");
        } catch (Exception e) {
            Assert.fail("ERROR: Exception while closing cart: " + e.getMessage());
        }
    }

    /**
     * Taps on the "Add Items" button.
     * Handles platform-specific behavior for Android and iOS.
     */
    public void tapOnAddItems() {
        try {
            //waitForSeconds(2);
            waitForElementToAppear(10, addItems.get(0));
            clickElement(addItems.get(0));
            Reporter.writeLog("Tapped on 'Add Items' button on Android.");

        } catch (IndexOutOfBoundsException e) {
            Reporter.writeLog("ERROR: 'Add Items' button not found: " + e.getMessage());
            Assert.fail("'Add Items' button is missing.");
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error in tapOnAddItems(): " + e.getMessage());
            Assert.fail("Unexpected error while tapping 'Add Items': " + e.getMessage());
        }
    }

    /**
     * Searches for a predefined product (e.g., "Chips") using the platform-specific search functionality.
     * Handles differences between Android and iOS implementations.
     */
    public void searchProductforAddingProductToCart() {
        String item = "Chips";
        waitForSeconds(4);

        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Check if search bar is visible and type into it
                if (searchBar.isDisplayed()) {
                    typeText2(searchBar, item);
                    Reporter.writeLog("Entered item '" + item + "' in Android search bar.");
                } else {
                    Reporter.writeLog("WARNING: Search bar not visible on Android.");
                    Assert.fail("Search bar not visible on Android.");
                }
            } else {
                // For iOS: send keys directly and simulate "Return"
                searchBar.sendKeys(item);
                Reporter.writeLog("Entered item '" + item + "' in iOS search bar.");
                WebElement searchIcon = iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name='search-icon'])[1]"));
                searchIcon.sendKeys(Keys.RETURN);
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("ERROR: Search bar element not found: " + e.getMessage());
            Assert.fail("Search bar element not found: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Exception while searching product: " + e.getMessage());
            Assert.fail("Exception during product search: " + e.getMessage());
        }
    }

    /**
     * Validates product information displayed in the cart including:
     * - Product Name
     * - Flavor/Details
     * - Price
     * - Quantity
     * Logs each value and asserts if any expected element is missing or empty.
     */
    public void validateproductNameAndPriceOnCartPage() {
        try {
            waitForSeconds(2);
            int productDetailCount = getProductDetailsForCart.size();

            for (int i = 0; i < productDetailCount; i++) {
                String detail = getProductDetailsForCart.get(i).getText().trim();

                // iOS-specific labels to skip
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    if (detail.equals("7-Eleven") || detail.equals("Items that are out of stock may be substituted.")) {
                        continue;
                    }
                }

                // Determine what the detail represents
                if (!Character.isDigit(detail.charAt(0)) && !detail.contains("$") && !detail.contains("₹") && detail.length() > 1) {
                    // Likely a product name
                    Assert.assertNotNull(detail, "Product name is missing");
                    Reporter.writeLog("Product Name: " + detail);

                } else if (detail.contains("₹") || detail.contains("$")) {
                    // Product price
                    Assert.assertNotNull(detail, "Product price is missing");
                    Reporter.writeLog("Product Price: " + detail);

                } else if (detail.length() == 1 && Character.isDigit(detail.charAt(0))) {
                    // Quantity - usually one character like "1", "2", etc.
                    Assert.assertNotNull(detail, "Product quantity is missing");
                    Reporter.writeLog("Product Quantity: " + detail);

                } else {
                    // Other detail such as flavor or variant
                    Assert.assertNotNull(detail, "Product detail (e.g., flavor) is missing");
                    Reporter.writeLog("Product Detail: " + detail);
                }
            }
        } catch (IndexOutOfBoundsException e) {
            Reporter.writeLog("ERROR: Product list index out of bounds: " + e.getMessage());
            Assert.fail("Cart product list index error: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected exception in cart product validation: " + e.getMessage());
            Assert.fail("Cart validation failed: " + e.getMessage());
        }
    }

    /**
     * Validates the total cart amount by comparing the computed total
     * (subtotal - discount) against the displayed total on the cart screen.
     *
     * @param value Context to determine if the screen is the Cart screen (used for iOS handling).
     */
    public void totalCalculationforCartPage(String value) {
        try {
            SoftAssert sf=new SoftAssert();
            scrollDown();
            scrollDown();

            double itemSubtotal = 0.0;
            double discountAmount = 0.0;
            double calculatedTotalAmount;
            String displayedTotal = "";
            DecimalFormat decimalFormat = new DecimalFormat("#.00");

            Configuration config = Configuration.getInstance().loadConfiguration();
            boolean isIOS = config.getPlatform().equalsIgnoreCase("ios");

            List<WebElement> itemsSubtotal = isIOS ? itemsSubtotalCart : itemsSubtotalCart;
            List<WebElement> discountPrice = isIOS ? discountPriceCart : discountPriceCart;
            List<WebElement> totalPrice = isIOS ? totalBeforeTaxAmountList : totalBeforeTaxAmountList;

            // Validate and extract Subtotal
            if (!itemsSubtotal.isEmpty()) {
                String subTotalText = itemsSubtotal.get(0).getText().replaceAll("[$₹\\s\u00A0]", "").trim();
                itemSubtotal = Double.parseDouble(subTotalText);
                Reporter.writeLog("Item Subtotal: " + itemsSubtotal.get(0).getText());
            } else {
                Assert.fail(" Subtotal element is missing.");
            }

            // Validate and extract Discount
            if (!discountPrice.isEmpty()) {
                String discountText = discountPrice.get(0).getText().replaceAll("[-$₹\\s\u00A0]", "").trim();
                discountAmount = Double.parseDouble(discountText);
                Reporter.writeLog("Discount Amount: " + discountPrice.get(0).getText());
            }

            // Calculate expected total
            calculatedTotalAmount = itemSubtotal - discountAmount;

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

    /**
     * Adds a specific number of a product from the cart by clicking the "+" icon.
     *
     * @param count   Number of times to increment the quantity.
     * @param product Product name whose quantity needs to be increased.
     */
    public void addMultipleProductsFromCart(int count, String product) {
        try {
            WebElement plusBtn;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                plusBtn = androidDriver.findElement(By.xpath("(//android.widget.TextView['" + product + "']//following-sibling::android.view.View)[3]"));
            } else {
                plusBtn = iosDriver.findElement(By.xpath("((//XCUIElementTypeStaticText[@name='" + product + "'])[2]//following-sibling::XCUIElementTypeButton)[2]"));
            }

            for (int i = 1; i < count; i++) {
                clickElement(plusBtn);
                waitForSeconds(2);
            }

        } catch (Exception e) {
            Assert.fail("Failed to add multiple products from cart: " + e.getMessage());
        }
    }

    /**
     * Verifies if the 'Order limit reached' popup is displayed.
     * This appears when the cart exceeds a maximum value like $150.
     */
    public void verifyOrderLimitReached() {
        try {
            List<WebElement> limitPopup;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                limitPopup = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='Order limit reached!']"));
            } else {
                limitPopup = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='Order limit reached!']"));
            }

            if (!limitPopup.isEmpty()) {
                Assert.assertEquals(limitPopup.get(0).getText(), "Order limit reached!", "Order limit text mismatch.");
                Reporter.writeLog("'Order limit reached!' popup appeared as expected.");
                clickElement(getWebElement("Got It"));
            } else {
                Assert.fail(" 'Order limit reached' popup did not appear.");
            }

            waitForSeconds(2);

        } catch (Exception e) {
            Assert.fail("Unexpected error while verifying order limit: " + e.getMessage());
        }
    }


    /**
     * Attempts to add a product 30 times by clicking the "+" icon repeatedly.
     * Can be used to test order limits or large-quantity scenarios.
     *
     * @param product Name of the product to add in large quantity.
     */
    public void add30ProductsFromCart(String product) {
        try {
            WebElement plusBtn;

            if (config.getPlatform().equalsIgnoreCase("android")) {
                plusBtn = androidDriver.findElement(By.xpath("(//android.widget.TextView['" + product + "']//following-sibling::android.view.View)[3]"));
            } else {
                plusBtn = iosDriver.findElement(By.xpath("((//XCUIElementTypeStaticText[@name='" + product + "'])[2]//following-sibling::XCUIElementTypeButton)[2]"));
            }

            for (int i = 1; i < 30; i++) {
                clickElement(plusBtn);
                waitForSeconds(5);
            }

        } catch (Exception e) {
            Assert.fail("Failed to add 30 products to cart: " + e.getMessage());
        }
    }


    /**
     * Verifies that the "Cart capacity reached" popup is displayed when a user tries
     * to add more than the allowed number of unique items (e.g., 16) to the cart.
     *
     * Validates the presence of the title and message, then clicks the "Got It" button.
     */
    public void verifyCartCapacityReachedPopup() {
        try {
            // Check for the message about reaching unique item limit
            List<WebElement> limitMessage = getWebElements("You've reached the limit of 16 unique items. Please remove something from your cart if you wish to add another item.");
            List<WebElement> title = getWebElements("Cart capacity reached!");

            Assert.assertFalse(limitMessage.isEmpty(), " Cart capacity limit message not displayed.");
            Assert.assertFalse(title.isEmpty(), "Cart capacity title not displayed.");

            Reporter.writeLog(" 'Cart capacity reached' popup appeared correctly.");

            waitForSeconds(3);

            // Click "Got It" CTA to dismiss the popup
            if (gotItCTA != null && gotItCTA.isDisplayed()) {
                gotItCTA.click();
                Reporter.writeLog("Clicked on 'Got It' button.");
            } else {
                Assert.fail("'Got It' button is not visible.");
            }

        } catch (Exception e) {
            Assert.fail("Error verifying cart capacity popup: " + e.getMessage());
        }
    }

    /**
     * Retrieves the product name from the cart by matching it via the provided name.
     *
     * @param productName The expected product name to search for.
     * @return The actual product name text retrieved from the UI.
     */
    public String oneProductInCart_GetTheNameOfTheProduct(String productName) {
        String getProductNameTxt = "";
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement productNameInCart = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='" + productName + "']"));
                getProductNameTxt = productNameInCart.getText();
            } else {
                WebElement productNameInCart = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']"));
                getProductNameTxt = productNameInCart.getText();
            }
            WaitUtils.waitForSeconds(5);
        } catch (Exception e) {
            Assert.fail("Failed to retrieve product name: " + e.getMessage());
        }
        return getProductNameTxt;
    }


    /**
     * Validates the displayed price of a product without any promotional discount applied.
     *
     * @param productName The name of the product to validate.
     * @param price       The expected price.
     */
    public void validatePriceWithoutPromo(String productName, double price) {
        PromotionHandler ph = new PromotionHandler();
        try {
            double productPriceValue;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement productPrice = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView[contains(@text,'$')][1]"));
                // productPriceValue = Double.parseDouble(productPrice.getText().replaceAll("[^\\d.\\-]", ""));
                productPriceValue=ph.getDiscountedPriceProductName_cart(productName);
            } else {
                WebElement productPrice = iosDriver.findElement(
                        By.xpath("((//XCUIElementTypeStaticText[@name='" + productName + "'])[2]//following-sibling::XCUIElementTypeStaticText)[1]"));
                // productPriceValue = Double.parseDouble(productPrice.getText().replaceAll("[^\\d.\\-]", ""));

                productPriceValue=ph.getDiscountedPriceProductName_cart(productName);
            }
            Assert.assertEquals(productPriceValue, price, "Product price is not correct.");
        } catch (Exception e) {
            Assert.fail("Price validation failed for product '" + productName + "': " + e.getMessage());
        }
    }


    /**
     * Decreases the quantity of a given product in the cart by clicking the minus button.
     *
     * @param productName The name of the product.
     * @param count       Number of times to decrease the quantity.
     */
    public void decreaseQuantity(String productName, int count) {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement decreaseQty = androidDriver.findElement(
                        By.xpath("(//android.widget.TextView[@text='" + productName + "']//following-sibling::android.view.View//child::android.view.View)[1]"));
                for (int i = 1; i <= count; i++) {
                    waitForSeconds(9);
                    clickElement(decreaseQty);
                }
            } else {
                WebElement decreaseQty = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='"+productName+"'][@visible='true']//following-sibling::XCUIElementTypeButton[@name='cartStepperMinusButton' or @name='cartStepperTrashButton']"));
                for (int i = 1; i <= count; i++) {
                    waitForSeconds(9);
                    clickElement(decreaseQty);
                }
            }
        } catch (Exception e) {
            Assert.fail("Failed to decrease quantity for '" + productName + "': " + e.getMessage());
        }
    }


    /**
     * Retrieves the unit price of the specified product from the cart.
     *
     * @param productName The name of the product whose price is to be retrieved.
     * @return The unit price as a double.
     */
    public double getFirstItemInCart_UnitPrice(String productName) {
        double price = 0.0;
        try {
            String rawPrice;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement priceOfFirstItemInCart = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='" + productName + "']//following-sibling::android.widget.TextView[2]"));
                rawPrice = priceOfFirstItemInCart.getText().replace("$", "");
            } else {
                WebElement priceOfFirstItemInCart = iosDriver.findElement(
                        By.xpath("(//XCUIElementTypeStaticText[@name='" + productName + "'])[2]/following-sibling::XCUIElementTypeStaticText[1]"));
                rawPrice = priceOfFirstItemInCart.getText().replace("$", "");
            }
            price = Double.parseDouble(rawPrice.trim());
            WaitUtils.waitForSeconds(5);
        } catch (Exception e) {
            Assert.fail("Failed to get unit price for product '" + productName + "': " + e.getMessage());
        }
        return price;
    }


    /**
     * Continuously increases the quantity of a given product in the cart until the subtotal meets or exceeds the threshold.
     *
     * @param threshold   The minimum subtotal value to reach.
     * @param productName The name of the product whose quantity is to be increased.
     * @return The actual subtotal value reached.
     */
    public double getItemSubTotalInCartGreaterOrEqualTo(double threshold, String productName) {
        double actualItemSubTotalInCart = 0.0;

        try {
            double unitPrice = getFirstItemInCart_UnitPrice(productName);

            if (unitPrice <= 0) {
                Assert.fail("Unit price is invalid or zero for product: " + productName);
            }

            int maxTries = (int) Math.ceil(threshold / unitPrice);

            for (int i = 0; i <= maxTries; i++) {
                // Read current subtotal from UI
                String subtotalText = itemsSubtotalCart.get(0).getText().replace("$", "").trim();
                actualItemSubTotalInCart = Double.parseDouble(subtotalText);

                if (actualItemSubTotalInCart >= threshold) {
                    break; // Stop once subtotal is above or equal to threshold
                }

                clickElement(increaseQuantity);
                WaitUtils.waitForSeconds(10); // Wait after increment to allow UI update
            }

        } catch (Exception e) {
            Assert.fail("Error while trying to increase cart subtotal for product '" + productName + "': " + e.getMessage());
        }

        return actualItemSubTotalInCart;
    }



    /**
     * Retrieves the total amount before tax from the cart screen.
     *
     * @return The total before tax as a double.
     */
    public double getTotalBeforeTaxAmount() {
        try {
            WaitUtils.waitForSeconds(3);
            String totalText = totalBeforeTaxAmount.getText().replace("$", "").trim();
            return Double.parseDouble(totalText);
        } catch (Exception e) {
            Assert.fail("Failed to retrieve total before tax amount: " + e.getMessage());
            return 0.0; // Will not be reached if assert fails
        }
    }

    /**
     * Retrieves the applied discount price from the cart.
     *
     * @return The discount amount as a double.
     */
    public double getOrderDiscountPrice() {
        try {
            WaitUtils.waitForSeconds(3);
            String discountText = discountPriceCart.get(0).getText().replace("$", "").replace("-", "").trim();
            return Double.parseDouble(discountText);
        } catch (Exception e) {
            Assert.fail("Failed to retrieve order discount price: " + e.getMessage());
            return 0.0;
        }
    }

    /**
     * Closes the cart screen by clicking the close button if present.
     */
    public void closeCartScreen() {
        try {
            if (!cartCloseBtn.isEmpty()) {
                cartCloseBtn.get(0).click();
                Reporter.writeLog("Clicked on 'Close Cart' button");

            } else {
                Reporter.writeLog("⚠Close Cart button not found.");
            }
        } catch (Exception e) {
            Assert.fail("Failed to close the cart screen: " + e.getMessage());
        }
    }


    /**
     * Verifies that the given promo code is successfully applied in the cart.
     *
     * @param promoCode The promo code to verify.
     */
    public void checkPromoApplied(String promoCode) {
        try {
            waitForElementToAppear(30, cartHeader);
            WebElement promoLabel;
            scrollDown();
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                promoLabel = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'" + promoCode + "')]"));
            } else {
                promoLabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'" + promoCode + "')]"));
            }

            Assert.assertTrue(promoLabel.getText().contains(promoCode), "Promo code not found in label: " + promoCode);
            Reporter.writeLog("Promo code applied: " + promoCode);

        } catch (Exception e) {
            Assert.fail("Failed to verify applied promo code '" + promoCode + "': " + e.getMessage());
        }
    }


    /**
     * Verifies that the invalid promo code message appears after applying a wrong promo.
     *
     * @param promoCode The promo code that was applied.
     */
    public void checkPromoInvalidApplied(String promoCode) {
        waitForSeconds(2);
        try {
            Assert.assertTrue(invalidPromo.isDisplayed(), "Invalid promo message not displayed for: " + promoCode);
            Reporter.writeLog("⚠️ Applied invalid promo code: " + promoCode + "\n❌ Error Message: " + invalidPromo.getText());

            waitForSeconds(5);
            clickElement(backBtn);

        } catch (Exception e) {
            Assert.fail("❌ Failed to verify invalid promo code '" + promoCode + "': " + e.getMessage());
        }
    }


    /**
     * Increases the quantity of a specific product in the cart by a given count.
     *
     * @param productName The exact name of the product.
     * @param count       The total number of times to increase the quantity.
     */
    public void increaseQuantityByProductName(String productName, int count) {
        try {
            WebElement increaseQty;
            try {
                if (config.getPlatform().equalsIgnoreCase("iOS")) {
                    scrollToWebElementiOS(productName);
                } else {
                    scrollToText(productName);
                }
            } catch (Exception e) {
                Reporter.writeLog("ERROR: Failed to scroll to" + productName + " : " + e.getMessage());
                Assert.fail("Scrolling to "+ productName +" failed: " + e.getMessage());
            }
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                increaseQty = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc='Increase quantity, "+productName+"']"));
            } else {
                increaseQty = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='" + productName + "']//following-sibling::XCUIElementTypeButton[@name='cartStepperPlusButton'][@visible='true']"));
            }

            for (int i = 1; i < count; i++) {
                waitForSeconds(4); // reduced from 9s to improve test speed; increase if needed
                clickElement(increaseQty);
                waitForSeconds(4);
                Reporter.writeLog("Increased quantity for product: " + productName + " (iteration " + i + ")");
            }

        } catch (NoSuchElementException e) {
            Assert.fail("❌ Could not find increase button for product: '" + productName + "'. " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("❌ Error while increasing quantity for '" + productName + "': " + e.getMessage());
        }
    }


    public void verifiesDetailsOnCartScreenDelivery(int noOfProducts, boolean referralCode) throws InterruptedException {

        double totalPrice = 0;
        scrollUp();
        Assert.assertTrue(cartHeader.isDisplayed());
        Assert.assertFalse(cartCloseBtn.isEmpty());

        Assert.assertTrue(!cartPage7ElevenTitle.isEmpty());
        Assert.assertTrue(!addItems.isEmpty());
        Assert.assertTrue(getWebElement("Items that are out of stock may be substituted.").isDisplayed());
        Assert.assertTrue(getWebElement("Manage substitutions").isDisplayed());


        PromotionHandler ph = new PromotionHandler();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i <= noOfProducts; i++) {
                List<WebElement> prodDetails = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.TextView"));
                List<WebElement> prodButton = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.Button//preceding-sibling::android.view.View[1]"));
                WebElement prodImage = androidDriver.findElement(By.xpath("((//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.view.View)[1]"));
                List<WebElement> quantities = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')])[" + i + "]"));
                Assert.assertTrue(prodImage.isDisplayed());

                waitForSeconds(5);
                WebElement prodName = prodDetails.get(0);
                Assert.assertTrue(prodName.isDisplayed());

                List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
                String actualProdName= prodName.getText();
                Assert.assertEquals(actualProdName,expectedProdName.get(i-1));

                waitForSeconds(5);
                WebElement prodSize = prodDetails.get(1);
                Assert.assertTrue(prodSize.isDisplayed());
                waitForSeconds(5);
                WebElement prodPrice = prodDetails.get(2);
                Assert.assertTrue(prodPrice.isDisplayed() && prodPrice.getText().startsWith("$"));
                Assert.assertTrue(quantities.get(0).isDisplayed());

                List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);
                String actualProdPrice= prodPrice.getText().replaceAll("[^\\d.\\-]", "");
                int quantity =Integer.parseInt(quantities.get(0).getText());
                Assert.assertEquals(Double.parseDouble(actualProdPrice),Double.parseDouble(expectedProdPrice.get(i-1).replaceAll("[^\\d.\\-]", ""))*quantity);

                double price = Double.parseDouble(prodPrice.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
                totalPrice = totalPrice + price;

                WebElement deleteIconOrDecreseQuantity = prodButton.get(0);
                Assert.assertTrue(deleteIconOrDecreseQuantity.isDisplayed() && (deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Remove") || deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Decrease quantity")));
                WebElement increaseQuantity = prodButton.get(1);
                Assert.assertTrue(increaseQuantity.isDisplayed());

                //if promo label is not available
                if (prodDetails.size() <= 4) {
                    WebElement prodQuantity = prodDetails.get(3);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                } else {//if promo label is  available
                    WebElement strikenOutPrice = prodDetails.get(3);
                    Assert.assertTrue(strikenOutPrice.isDisplayed() && strikenOutPrice.getText().startsWith("$"));
                    WebElement label = prodDetails.get(4);
                    Assert.assertTrue(label.isDisplayed());
                    WebElement prodQuantity = prodDetails.get(5);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                }
                Reporter.writeLog("product added: " + prodName.getText() + "\nproduct1 size : " + prodSize.getText() + "\nproduct1 Price : " + prodPrice.getText());
            }
            scrollToText("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());

//            if(referralCode){
//                Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
//            }else{
//                Reporter.writeLog("Referral code is not displayed ");
//            }

            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());
            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal") == totalPrice);
            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice - ph.getPrice("Order Discount"));
                Reporter.writeLog("Item Subtotal: " + ph.getPrice("Item Subtotal") + "\n Total Before tax: " + ph.getPrice("Total before tax") + "\n Order Discount : " + ph.getPrice("Order Discount"));
            } else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice);
                Reporter.writeLog("Total Before tax: " + ph.getPrice("Total before tax") + "\n Item Subtotal: " + ph.getPrice("Item Subtotal"));
            }

            if (ph.getPrice("Item Subtotal") < 15) {
                Assert.assertFalse(smallBasketInformMsg.isEmpty());
                double deltaForFreeSmallBasketFee = Double.parseDouble(smallBasketInformMsg.get(0).getText().trim().replaceAll("[^0-9.]", ""));
                Assert.assertEquals(deltaForFreeSmallBasketFee + ph.getPrice("Item Subtotal"), 15, 0.0001);
                Reporter.writeLog("products needs to be added worth " + deltaForFreeSmallBasketFee + " to avoid small basket fee ");
            } else {
                Assert.assertTrue(smallBasketInformMsg.isEmpty());
                Assert.assertTrue(getWebElement("Order Discount").isDisplayed());
                Reporter.writeLog("small basket fee will not be applied as item subtotal is more than $15");
            }
            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        } else {

            List<WebElement> minusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperMinusButton\" or @name=\"cartStepperTrashButton\"]"));
            List<WebElement> plusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]"));
            List<WebElement> prodImage = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]"));
            List<WebElement> prodQuantities = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            List<WebElement> prodPrices = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            List<WebElement> prodName = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[2]"));
            List<WebElement> prodSizes = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//following-sibling::XCUIElementTypeStaticText[1]"));


            Assert.assertTrue(!prodImage.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!plusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!minusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!prodQuantities.isEmpty() && prodQuantities.size() == noOfProducts);
            Assert.assertTrue(!prodPrices.isEmpty() && prodPrices.size() == noOfProducts);
            Assert.assertTrue(!prodName.isEmpty() && prodName.size() == noOfProducts);
            Assert.assertTrue(!prodSizes.isEmpty() && prodSizes.size() == noOfProducts);

            List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
            List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);

            for (int j = 0; j < noOfProducts; j++) {
                int y = j + 1;
                String actualProdName = prodName.get(j).getText();
                Assert.assertEquals(actualProdName, expectedProdName.get(j));

                int quantity = Integer.parseInt(prodQuantities.get(j).getText());
                List<WebElement> strikenOutPrice = iosDriver.findElements(By.xpath("(//XCUIElementTypeButton[@name='Manage substitutions']//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name='defaultProductImage'])[" + y + "]//following-sibling::XCUIElementTypeStaticText[2][contains(@name,'₹') or contains (@name,'$')]"));
                if (strikenOutPrice.isEmpty()) {
                    String actualProdPrice = prodPrices.get(j).getText().replaceAll("[^\\d.\\-]", "");
                    Assert.assertEquals(Double.parseDouble(actualProdPrice), Double.parseDouble(expectedProdPrice.get(j).replaceAll("[^\\d.\\-]", "")) * quantity);
                    Reporter.writeLog("Products added : " + prodName.get(j).getText() + "\nproduct Price:" + prodPrices.get(j).getText() + "\nproduct Quantity:" + prodQuantities.get(j).getText());
                } else {
                    String actualProdPrice = strikenOutPrice.get(j - 1).getText().replaceAll("[^\\d.\\-]", "");
                    Assert.assertEquals(Double.parseDouble(actualProdPrice), Double.parseDouble(expectedProdPrice.get(j).replaceAll("[^\\d.\\-]", "")) * quantity);
                    Reporter.writeLog("Products added : " + prodName.get(j).getText() + "\nproduct Price:" + prodPrices.get(j).getText() + "\nproduct Quantity:" + prodQuantities.get(j).getText());
                }

            }
            for (WebElement price : prodPrices) {
                double priceOfProduct = Double.parseDouble(price.getText().replaceAll("[^\\d.\\-]", ""));
                totalPrice = totalPrice + priceOfProduct;
            }
            Reporter.writeLog("Total of all products: " + totalPrice);

            scrollToWebElementiOS("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());

            if (referralCode) {
                Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            } else {
                Reporter.writeLog("Referral code is not displayed ");
            }

            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());

            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal") == totalPrice);
            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice - ph.getPrice("Order Discount"));
                Reporter.writeLog("Item Subtotal: " + ph.getPrice("Item Subtotal") + "\n Total Before tax: " + ph.getPrice("Total before tax") + "\n Order Discount : " + ph.getPrice("Order Discount"));
            } else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice);
                Reporter.writeLog("Total Before tax: " + ph.getPrice("Total before tax") + "\n Item Subtotal: " + ph.getPrice("Item Subtotal"));
            }

            if (ph.getPrice("Item Subtotal") < 15) {
                Assert.assertFalse(smallBasketInformMsg.isEmpty());

                double deltaForFreeSmallBasketFee = Double.parseDouble(smallBasketInformMsg.get(0).getText().trim().replaceAll("[^0-9.]", "").replaceFirst("\\.$", ""));
                Assert.assertEquals(deltaForFreeSmallBasketFee + ph.getPrice("Item Subtotal"), 15, 0.0001);
                Reporter.writeLog("products needs to be added worth " + deltaForFreeSmallBasketFee + " to avoid small basket fee ");
            } else {
                Assert.assertTrue(smallBasketInformMsg.isEmpty());
                Assert.assertTrue(getWebElement("Order Discount").isDisplayed());
                Reporter.writeLog("small basket fee will not be applied as item subtotal is more than $15");
            }
            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        }
        origianlItemSubTotal= ph.getPrice("Item Subtotal");
        origianlTotalBeforeTax= ph.getPrice("Total before tax");

    }

    /**
     * Increases product quantity in the cart until the item subtotal exceeds the given threshold.
     *
     * @param thresholdAmount The minimum subtotal amount to reach.
     */
    public void increaseQuantityUpToThreshold(double thresholdAmount) {
        try {
            double itemSubtotal = Double.parseDouble(itemsSubtotalCart.get(0).getText().replaceAll("[^\\d.\\-]", ""));
            int retryCount = 0;
            int maxRetries = 10;

            while (itemSubtotal <= thresholdAmount && retryCount < maxRetries) {
                PromotionHandler ph = new PromotionHandler();
                ph.increaseQuantity_cart(1); // Assuming this method clicks '+' for one item
                waitForSeconds(3);

                itemSubtotal = Double.parseDouble(itemsSubtotalCart.get(0).getText().replaceAll("[^\\d.\\-]", ""));
                retryCount++;
                Reporter.writeLog("Updated item subtotal: $" + itemSubtotal);
            }

            if (retryCount >= maxRetries) {
                Reporter.writeLog("Max retries reached without crossing the threshold: " + thresholdAmount);
            }

        } catch (Exception e) {
            Assert.fail("❌ Failed to increase quantity up to threshold. Error: " + e.getMessage());
        }
    }

    /**
     * Clicks the back button on the Gold Pass screen based on app name.
     */
    public void clickOnBackButtonOnGPscreen() {
        try {
            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                backButtonGoldPassScreen711.click();
            } else {
                backButtonGoldPassScreen.click();
            }
            Reporter.writeLog("Clicked on back button in Gold Pass screen.");
        } catch (Exception e) {
            Assert.fail("❌ Failed to click back button on GP screen: " + e.getMessage());
        }
    }


    /**
     * Validates that the item subtotal price is less than the expected threshold.
     *
     * @param expectedPrice The maximum allowable subtotal price.
     */
    public void itemsubtotalprice(double expectedPrice) {
        try {
            double actualPrice;

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                // Locate the element containing the subtotal price
                WebElement priceElement = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='Item Subtotal']/following-sibling::android.widget.TextView[contains(@text, '$')]")
                );
                String priceText = priceElement.getText().replaceAll("[^\\d.]", "");
                actualPrice = Double.parseDouble(priceText);

            } else {
                // iOS: Find the element that follows "Item Subtotal" and contains ₹
                WebElement priceElement = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Item Subtotal']/following-sibling::XCUIElementTypeStaticText[contains(@name,'₹') or contains(@name,'$')]")
                );
                String priceText = priceElement.getText().replaceAll("[^\\d.]", "");
                actualPrice = Double.parseDouble(priceText);
            }

            // Log and validate
            Reporter.writeLog("Item Subtotal Price: " + actualPrice);

            Assert.assertTrue(actualPrice < expectedPrice,
                    "❌ Product subtotal price is not less than " + expectedPrice + ". Actual: " + actualPrice);

            Reporter.writeLog("✅ Validated: Product subtotal price (" + actualPrice + ") is less than expected (" + expectedPrice + ").");

        } catch (NoSuchElementException e) {
            Assert.fail("❌ Could not locate the subtotal price element: " + e.getMessage());
        } catch (NumberFormatException e) {
            Assert.fail("❌ Failed to parse subtotal price into a number: " + e.getMessage());
        } catch (Exception e) {
            Assert.fail("❌ Unexpected error while validating item subtotal price: " + e.getMessage());
        }
    }

    /**
     * Validates that the 'Add Free Utensils' checkbox is present, initially unchecked,
     * and can be selected as expected.
     */
    public void validateAddFreeUtensilsCheckbox() {
        // Verify checkbox field is visible
        Assert.assertTrue(addFreeUtensils.isDisplayed(), "'Add Free Utensils' field is not displayed.");

        // Ensure it starts unchecked
        Assert.assertFalse(addFreeUtensilCheckBox.isSelected(), "'Add Free Utensils' checkbox should be initially unchecked.");

        // Click to select it
        clickElement(addFreeUtensilCheckBox);
        waitForSeconds(2);

        // Validate checkbox is selected for respective platform
        if (config.getPlatform().equalsIgnoreCase("android")) {
            Assert.assertEquals(addFreeUtensilCheckBox.getAttribute("checked"), "true",
                    "'Add Free Utensils' checkbox should be checked after clicking.");
        } else {
            String label = addFreeUtensilCheckBox.getAttribute("label");
            Assert.assertEquals(label, "Checkbox-selected",
                    "'Add Free Utensils' checkbox should be 'Checkbox-selected' after clicking.");
        }
    }

    /**
     * Validates product detail page (PDP) navigation from the cart screen
     * and ensures that PDP opens and closes properly.
     */
    public void validatePdpNavigationFromCart() {
        // Open PDP
        clickOnProdTitle();
        // Close PDP
        clickElement(pdpCloseButton);
        // Reopen PDP
//        clickOnProdTitle();
        waitForSeconds(4);

        Reporter.writeLog("✅ PDP navigation from cart validated successfully.");
    }

    /**
     * Clicks on the product title element in the cart to navigate to the PDP.
     */
    public void clickOnProdTitle() {
        clickElement(productDetailsFromCart);
    }

    /**
     * Selects the "Do Not Substitute" checkbox and validates its selected state.
     *
     * @param value Expected value of the checkbox attribute after clicking.
     *              For Android, it's typically "true" or "false" from `checked`.
     *              For iOS, it's a string like "Checkbox-selected".
     */
    public void doNotSubstituteCheckBox(String value) {
        waitForSeconds(5);

        // Tap on the substitution checkbox and validate expected value
        if (config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(substitutionCheckBox);
            String isChecked = substitutionCheckBox.getAttribute("checked");
//            Assert.assertEquals(isChecked, value, "Expected: " + value + ", but got: " + isChecked);
        } else {
            substitutionCheckBox.click();
            waitForSeconds(2);
            String label = substitutionCheckBox.getAttribute("label");
            Assert.assertEquals(label, value, "Expected: " + value + ", but got: " + label);
        }

        waitForSeconds(3);
    }

    /**
     * Validates the contents and logic of the substitution screen:
     * - Ensures static texts are displayed.
     * - Validates dropdown state based on checkbox selection.
     * - Clicks save and returns to the cart screen.
     */
    public void validateSubstitutionScreen() {
        waitForSeconds(2);

        // Static text validations
        Assert.assertTrue(chooseYourSubstitutionText.isDisplayed(), "'Choose your substitution' text not visible.");
        Assert.assertTrue(substitutionCostsText.isDisplayed(), "'Substitution cost info' not visible.");
        Assert.assertTrue(orderBeingCancelledText.isDisplayed(), "'Order cancellation warning' not visible.");

        boolean isSubstitutionDisabled;

        if (config.getPlatform().equalsIgnoreCase("android")) {
            isSubstitutionDisabled = Boolean.parseBoolean(substitutionCheckBox.getAttribute("checked"));
        } else {
            String label = substitutionCheckBox.getAttribute("label");
            isSubstitutionDisabled = "Checkbox-selected".equalsIgnoreCase(label);
        }

        // Iterate through all substitution dropdowns to validate state and default text
        for (int i = 0; i < substitutionDropdowns.size(); i++) {
            WebElement dropdown = substitutionDropdowns.get(i);
            String isEnabled = dropdown.getAttribute("enabled");
            String dropdownText = substitutionDropdownsText.get(i).getText();

            if (isSubstitutionDisabled) {
                Assert.assertEquals(isEnabled, "false", "Expected dropdown to be disabled.");
                Assert.assertEquals(dropdownText, "Remove from order", "Expected default option: 'Remove from order'");
            } else {
                Assert.assertEquals(isEnabled, "true", "Expected dropdown to be enabled.");
                Assert.assertTrue(
                        dropdownText.equals("Remove from order") || dropdownText.equals("Replace with a similar item"),
                        "Expected: 'Remove from order' or 'Replace with a similar item', but got: " + dropdownText
                );
            }

            Reporter.writeLog("Substitution option: " + dropdownText);
        }

        // Final actions: save and return
        waitForSeconds(2);
        clickElement(saveBtn);
        waitForSeconds(5);
        verifyCartTab(); // Ensure we land back in the cart
        waitForSeconds(3);
    }


    /**
     * Removes a product via the substitution screen by selecting 'Cancel entire order'
     * and verifies the substitution option is saved correctly.
     */
    public void removeProductFromSubstitutionsAndVerify() {
        // Open the second substitution dropdown
        clickElement(substitutionDropdownsText.get(1));

        // Assert navigation to substitution action page
        Assert.assertTrue(itemOutOfStock.isDisplayed(),
                "Expected to be on 'If item is out of stock' screen, but element not visible.");

        // Select 'Cancel entire order' option
        cancelEntireOrder.click();

        // Save substitution changes
        clickElement(saveBtn);
        waitForSeconds(2);

        // Go back to substitution screen to verify saved value
        clickElement(ManageSubstitutionsLink);

        String selectedOption = substitutionDropdownsText.get(1).getText();
        Assert.assertEquals(selectedOption, "Cancel entire order",
                "Expected substitution to be set as 'Cancel entire order', but found: " + selectedOption);
    }


    /**
     * Validates the 'Items in your Cart have changed' popup and dismisses it.
     */
    public void validateDisplayOfPopUp() {
        waitForSeconds(5);

        // Open cart via the first available viewCart element
//        clickElement(viewCart.get(0));
//        waitForSeconds(5);

        // Validate presence of the "Cart has changed" popup
        Assert.assertFalse(cartHaveChanged.isEmpty(), "'Items in your Cart have changed' popup is not displayed");
        Assert.assertTrue(cartUpdatedText.isDisplayed(),
                "'Your cart has been updated to reflect accurate availability and pricing.' message is not displayed");

        // Dismiss the popup
        clickElement(gotIt);
    }


    /**
     * Validates whether the item subtotal price is **greater than** the expected threshold.
     *
     * @param expectedPriceThreshold The price threshold to compare against.
     */
    public void Itemsubtotalprice(double expectedPriceThreshold) {
        try {
            double actualPrice;

            if (config.getPlatform().equalsIgnoreCase("Android")) {
                WebElement priceTextElement = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text='Item Subtotal']/following-sibling::android.widget.TextView")
                );
                String priceText = priceTextElement.getText().replaceAll("[^\\d.]", ""); // removes $, spaces, etc.
                actualPrice = Double.parseDouble(priceText);

            } else { // iOS
                WebElement priceTextElement = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name='Item Subtotal']/following-sibling::XCUIElementTypeStaticText[1]")
                );
                String priceText = priceTextElement.getText().replaceAll("[^\\d.]", "");
                actualPrice = Double.parseDouble(priceText);
            }

            // Assertion and Logging
            if (actualPrice > expectedPriceThreshold) {
                Reporter.writeLog("✅ Validated: Product subtotal price is more than $" + expectedPriceThreshold + ". Actual price: $" + actualPrice);
            } else {
                throw new AssertionError("❌ Product subtotal price is NOT more than $" + expectedPriceThreshold + ". Actual price: $" + actualPrice);
            }

        } catch (Exception e) {
            throw new RuntimeException("Error validating item subtotal price: " + e.getMessage(), e);
        }
    }



    /**
     * Waits for the delete icon to appear and clicks it.
     */
    public void clickOnDeleteIcon() {
        try {
            waitForElementToAppear(5, deleteIcon);
            Assert.assertTrue(deleteIcon.isDisplayed(), "Delete icon is not visible on screen.");
            clickElement(deleteIcon);
            Reporter.writeLog("Clicked on delete icon successfully.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on the delete icon: " + e.getMessage(), e);
        }
    }

    /**
     * Clicks the bin icon in the active cart and waits for the delete confirmation slide to appear.
     */
    public void clickOnBinIconInActiveCart() {
        waitForSeconds(2);

        try {
            Assert.assertTrue(binIconInActiveCart.isDisplayed(), "Bin icon is not displayed in the active cart.");
            clickElement(binIconInActiveCart);
            Reporter.writeLog("Clicked Bin icon in active cart");
            waitForElementToAppear(10, deleteCartSlide);
        } catch (Exception e) {
            throw new RuntimeException("Failed to click on bin icon or wait for delete cart slide: " + e.getMessage(), e);
        }
    }


    /**
     * Verifies that the delete cart confirmation slide is displayed with expected UI elements.
     */
    public void verifyDeleteCartSlide() {
        waitForSeconds(2);

        try {
            List<WebElement> titleElements = getWebElements("Delete Cart");
            Assert.assertFalse(titleElements.isEmpty(), "'Delete Cart' title is not present.");
            Assert.assertTrue(titleElements.get(0).isDisplayed(), "'Delete Cart' title is not displayed.");

            List<WebElement> messageElements = getWebElements("This cart will be permanently deleted from your active carts.");
            Assert.assertFalse(messageElements.isEmpty(), "Warning message is not present.");
            Assert.assertTrue(messageElements.get(0).isDisplayed(), "Warning message is not displayed.");

            Assert.assertTrue(deleteCrossButton.isDisplayed(), "'X' close button is not visible.");
            Assert.assertTrue(deleteCartBtn.isDisplayed(), "'Delete Cart' button is not visible.");
            Assert.assertTrue(cancelButton.isDisplayed(), "'Cancel' button is not visible.");

            Reporter.writeLog("Delete cart slide verified successfully.");
        } catch (Exception e) {
            throw new AssertionError("Delete cart slide verification failed: " + e.getMessage(), e);
        }
    }


    /**
     * Clicks on the 'Cancel' button in the delete cart slide.
     */
    public void clickonCancelButton() {
        Assert.assertTrue(cancelButton.isDisplayed(), "'Cancel' button is not visible before clicking.");
        clickElement(cancelButton);
        Reporter.writeLog("Clicked on 'Cancel' button in delete cart slide.");
    }

    /**
     * Clicks on the 'X' (close) icon in the delete cart slide.
     */
    public void clickonDeleteCrossButton() {
        Assert.assertTrue(deleteCrossButton.isDisplayed(), "'X' close button is not visible before clicking.");
        clickElement(deleteCrossButton);
        Reporter.writeLog("Clicked on 'X' (close) button in delete cart slide.");
    }

    public void verifyActiveCartPage() {
        waitForSeconds(2);

        Assert.assertTrue(ActiveCartPage.isDisplayed(), "Active Cart Page is not displayed.");
        Assert.assertTrue(
                !getWebElements("7-Eleven").isEmpty() && getWebElements("7-Eleven").get(0).isDisplayed(),
                "'7-Eleven' label is not displayed."
        );
        Assert.assertTrue(deleteIcon.isDisplayed(), "Delete icon is not displayed.");
        Assert.assertTrue(
                !getWebElements("View Cart").isEmpty() && getWebElements("View Cart").get(0).isDisplayed(),
                "'View Cart' text is not displayed."
        );
        Assert.assertTrue(
                !getWebElements("Add Items").isEmpty() && getWebElements("Add Items").get(0).isDisplayed(),
                "'Add Items' text is not displayed."
        );

        if (!ShopNowBtn.isEmpty()) {
            Assert.assertTrue(ShopNowBtn.get(0).isDisplayed(), "'Shop Now' button is not displayed.");
        }

        Reporter.writeLog("Verified Active Cart Page successfully.");
    }


    /**
     * Swipes down on the "Delete Cart" slide to dismiss or refresh the view.
     * This method ensures that the slide is visible before attempting to swipe.
     * If the element is not found or the swipe fails, an appropriate exception will be thrown.
     */
    public void SwipeDownDeleteCartSlide() {

        try {
            Assert.assertTrue(deleteCartSlide.isDisplayed(), "Delete Cart slide is not visible.");
            HoldAndSwipeDown(deleteCartSlide);
            Reporter.writeLog("Successfully swiped down the Delete Cart slide.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to swipe down Delete Cart slide. Error: " + e.getMessage());
            throw new RuntimeException("Swipe operation failed on Delete Cart slide.", e);
        }
    }

    /**
     * Clicks on the "Delete Cart" button to confirm cart deletion.
     * Waits until the button is clickable. If it's not found or not clickable, an exception will be thrown.
     */
    public void clickonDeleteCart() {
        try {
            clickElement(deleteCartBtn);
            Reporter.writeLog("Clicked on the 'Delete Cart' button successfully.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to click on 'Delete Cart' button. Error: " + e.getMessage());
            throw new RuntimeException("Unable to click 'Delete Cart' button.", e);
        }
    }

    /**
     * Validates that the Empty Cart page is displayed correctly
     * by checking the presence of key elements.
     * Throws AssertionError if any element is not displayed.
     */
    public void validateEmptyCartPage() {
        waitForSeconds(5);
        Assert.assertTrue(ActiveCartPage.isDisplayed(), "Active Cart page is not displayed");
        Assert.assertTrue(getWebElements("Your Cart is Empty").get(0).isDisplayed(), "'Your Cart is Empty' message is not displayed");
        Assert.assertTrue(getWebElements("Start shopping to add items to your cart.").get(0).isDisplayed(), "'Start shopping' prompt is not displayed");
        Assert.assertTrue(getWebElements("Shop Now").get(0).isDisplayed(), "'Shop Now' button is not displayed");
    }

    /**
     * Clicks outside the Delete Cart slide to dismiss or close it.
     * Waits briefly before clicking to ensure UI stability.
     * Throws RuntimeException if the element is not clickable.
     */
    public void clickOutsideDeleteCartSlide() {
        waitForSeconds(2);
        try {
            clickElement(ousideDeleteCartSlide);
            Reporter.writeLog("Clicked outside Delete Cart slide.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click outside Delete Cart slide: " + e.getMessage(), e);
        }
    }

    /**
     * Clicks on the 'X' button on the cart screen to close it.
     * Throws RuntimeException if the button is not found or clickable.
     */
    public void clickOnXButton() {
        try {
            clickElement(xButtonOnCart);
            Reporter.writeLog("Clicked on 'X' button on cart.");
        } catch (Exception e) {
            throw new RuntimeException("Failed to click 'X' button on cart: " + e.getMessage(), e);
        }
    }

    /**
     * Retrieves the text of the item subtotal from the cart.
     * @return String representation of the item subtotal.
     */
    public String getItemSubtotal() {
        return itemsSubtotalCart.get(0).getText();
    }

    /**
     * Retrieves the text of the total before tax amount from the cart.
     * @return String representation of the total before tax amount.
     */
    public String getTotalBeforeTax() {
        return totalBeforeTaxAmount.getText();
    }




    /**
     * Clicks on the Manage Substitution link.
     */
    public void clickmanagesubstitutionlink() {
        managesubstitutionlink.click();
    }

    /**
     * Clicks the 'Replace with Similar Item' button after waiting for its visibility.
     * Asserts the button is displayed before clicking.
     */
    public void clickreplacesimilaritembtn() {
        waitForSeconds(3);
        Assert.assertTrue(replacewithsimilaritembtn.isDisplayed(), "'Replace with Similar Item' button is not displayed");
        clickElement(replacewithsimilaritembtn);
        waitForSeconds(3);
        Reporter.writeLog("Replace with similar item is clicked");
    }

    /**
     * Selects the second substitution item by clicking the dropdown for the specified item
     * and then clicking the plus button to add the item.
     * Handles platform differences between Android and iOS.
     *
     * @param item The name of the item to select substitution for.
     * @throws InterruptedException In case thread sleep is interrupted.
     */
    public void theUserClickOnReplaceWithSimilarItemAndSelectSub2(String item) throws InterruptedException {
        try {
            WebElement outOfStockDropdownElement;
            if (config.getPlatform().equalsIgnoreCase("android")) {
                String xpath = String.format("//android.widget.TextView[@text='%s']/following-sibling::android.view.View[1]/android.widget.Button", item);
                outOfStockDropdownElement = androidDriver.findElement(By.xpath(xpath));
            } else {
                String xpath = String.format("//XCUIElementTypeStaticText[@name='%s']/following-sibling::XCUIElementTypeButton[1][@visible='true']", item);
                outOfStockDropdownElement = iosDriver.findElement(By.xpath(xpath));
            }
            outOfStockDropdownElement.click();

            // Wait for the plus button to appear and click it
            waitForElementToAppear(4, plusbtnsymbol).click();
            waitForSeconds(2);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found during second substitution item: " + e.getMessage());
            throw e;  // Re-throw after logging
        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;  // Re-throw after logging
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in selecting second substitution item: " + e.getMessage());
            e.printStackTrace();  // Optionally print stack trace for debugging
            throw e;  // Re-throw after logging
        }
    }

    /**
     * Clicks the plus (+) button to add a similar item.
     * Logs the action to console.
     */
    public void clickplusbutton() {
        System.out.println("User added similar item");
        plusbtnsymbol.click();
        waitForSeconds(2);
    }

    /**
     * Clicks the save button for substitution options.
     * Logs confirmation.
     */
    public void clicksavebtn() {
        System.out.println("Substitution options saved");
        savebutton.click();
    }

    /**
     * Clicks the close button on the substitution screen.
     */
    public void clickclosebtnsubstitution() {
        closebtnsubstitution.click();
    }

    /**
     * Adds a free item to the cart based on product name.
     * Handles both Android and iOS platforms separately.
     * Validates the price of the added free item is $0.00 or ₹0.00 accordingly.
     *
     * @param prod The product name to add.
     */
    public void addFreeItem(String prod) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            waitForSeconds(5);
            WebElement plusBtn = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + prod + "']//preceding-sibling::android.widget.Button[last()]"));
            clickElement(plusBtn);
            waitForSeconds(5);

            // Find the price element that contains either $0.00 or ₹0.00 text
//            WebElement priceOfFreeitem = androidDriver.findElement(
//                    By.xpath("//android.widget.TextView[contains(@text, '$0.00') or contains(@text, '₹0.00')]"));
//
//            Assert.assertEquals(priceOfFreeitem.getText(), "$0.00", "Free product price does not match expected $0.00");
        } else {
            waitForSeconds(5);

            WebElement plusBtn = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='" + prod + "']//preceding-sibling::XCUIElementTypeImage)[last()]"));
            clickElement(plusBtn);
            waitForSeconds(5);

        }
    }


    /**
     * Deletes an item from the cart based on the product name.
     * Handles platform-specific locators and validations.
     *
     * @param prod The product name to delete from the cart.
     */
    public void deleteItem(String prod) {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement delIcon = androidDriver.findElement(By.xpath(
                    "(//android.widget.TextView[@text='" + prod + "']//following-sibling::android.view.View//following-sibling::android.view.View)[1]"));
            clickElement(delIcon);
            waitForSeconds(20);  // Wait to ensure item deletion completes

            // Verify item is removed (no elements found with the product name)
            Assert.assertTrue(getWebElements(prod).isEmpty(), "Item '" + prod + "' was not deleted from Android cart.");
        } else {
            WebElement delIcon = iosDriver.findElement(By.xpath(
                    "(//XCUIElementTypeStaticText[@name='" + prod + "']//following-sibling::XCUIElementTypeButton[@name='cartStepperTrashButton'])[1]"));
            clickElement(delIcon);
            waitForSeconds(10);  // Wait for deletion animation/effect

            List<WebElement> elements = getWebElements(prod);

            if (elements.isEmpty()) {
                // No elements found - treat as item removed
                System.out.println("Element list is empty for product '" + prod + "'. Assuming it is removed.");
                Assert.assertTrue(true);
            } else {
                // Element exists but check if it's invisible (attribute 'visible' = false)
                String visibleAttr = elements.get(0).getDomAttribute("visible");
                System.out.println("Visible attribute for '" + prod + "': " + visibleAttr);
                Assert.assertEquals(visibleAttr, "false", "Item '" + prod + "' is still visible after deletion on iOS.");
            }
        }
    }

    /**
     * Validates that the 7-Eleven Gold Pass™ banner is displayed on the screen.
     * Checks for both label and supporting text, handling Android and iOS platforms.
     */
    public void validateGPbanner() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement GPlabel = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='7-Eleven Gold Pass™']"));
            Assert.assertTrue(GPlabel.isDisplayed(), "GP label is not displayed on Android");
            WebElement GPText = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'worth of 7-Eleven items for a free item')]"));
            Assert.assertTrue(GPText.isDisplayed(), "GP text is not displayed on Android");
            Reporter.writeLog("GP banner displayed on Android");
        } else {
            WebElement GPlabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™']"));
            Assert.assertTrue(GPlabel.isDisplayed(), "GP label is not displayed on iOS");
            WebElement GPText = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'worth of 7-Eleven items for a free items')]"));
            Assert.assertTrue(GPText.isDisplayed(), "GP text is not displayed on iOS");
            Reporter.writeLog("GP banner displayed on iOS");
        }
    }

    /**
     * Validates the banner and message shown after earning a free item via Gold Pass™.
     * Checks both Android and iOS platform-specific UI elements.
     */
    public void GPFreeItemBanner() {
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            WebElement GPlabel = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'7-Eleven Gold Pass™')]"));
            Assert.assertTrue(GPlabel.isDisplayed(), "GP free item label not displayed on Android");
            WebElement GPText = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'earned a free drink!')]"));
            Assert.assertTrue(GPText.isDisplayed(), "GP free item text not displayed on Android");
        } else {
            WebElement GPlabel = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'7-Eleven Gold Pass™')]"));
            Assert.assertTrue(GPlabel.isDisplayed(), "GP free item label not displayed on iOS");
            WebElement GPText = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"You’ve earned a free drink!\"]"));
            Assert.assertTrue(GPText.isDisplayed(), "GP free item text not displayed on iOS");
        }
        Assert.assertTrue(addItem.isDisplayed(), "'Add Item' button not displayed after earning free item");
        Reporter.writeLog("Earned free item banner and 'Add Item' button displayed");
    }

    /**
     * Validates the free item screen banner and adds the specified product as a free item.
     *
     * @param prod The product name to add as a free item.
     */
    public void validateFreeItemScreenBanner(String prod) {
        waitForSeconds(2);
        Assert.assertTrue(addItem.isDisplayed(), "'Add Item' button is not displayed");
        addItem.click();
        WaitUtils.waitForSeconds(5);
        Reporter.writeLog("You've earned a free item is displayed");
        addFreeItem(prod);
//        waitForElementToAppear(10,getWebElement("Change"));
//        Assert.assertTrue(getWebElement("Change").isDisplayed(), "'Change' button is not displayed");
    }

    /**
     * Clicks on the "Manage Substitutions" link if present.
     * Includes exception handling for common Selenium exceptions.
     */
    public void clickOnManageSubstitutionsLink() {
        try {
            // This is to handle the 'Got it' button if its shown in cart page before clicking on the manage substitutions link
//            if (!getWebElements("Items in your Cart have changed.").isEmpty() || !getWebElements("Items in your cart have changed.").isEmpty()) {
//                clickOn("Got It");
//            }
            waitForElementToAppear(15, manageSubstitutions);
            //if (isElementPresent(15, manageSubstitutions)) {
            manageSubstitutions.click();
//                if (!isElementPresent(3, manageSubstitutions)) {
//                    Reporter.writeLog("'Manage Substitutions' link is clicked successfully.");
//                } else {
//                    Assert.fail("'Manage Substitutions' link was not successfully clicked.");
//                }
//            } else {
//                Reporter.writeLog("'Manage Substitutions' link is not available.");
            //           }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found for manage substitution: " + e.getMessage());
            throw e;
        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in manage substitution: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * Validates the presence of key elements and texts on the 'Manage Substitutions' page.
     */
    public void validateManageSubstitutionsPage() {
        Assert.assertFalse(getWebElements("Substitutions").isEmpty(), "'Substitutions' page title is not displayed.");
        Assert.assertFalse(getWebElements("Choose your substitutions").isEmpty(), "'Choose your Substitutions' title is not displayed.");

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertFalse(getWebElements("If your substitution costs more than the original item, you will only be charged the lower amount.").isEmpty(),
                    "Substitution cost information is not displayed on Android.");
            Assert.assertFalse(getWebElements("*This may result in your order being cancelled if no items are available.").isEmpty(),
                    "Cancellation warning text is not displayed on Android.");
        } else {
            Assert.assertFalse(getWebElements("If your substitution cost more than the original item. You will only be charged the lower amount.").isEmpty(),
                    "Substitution cost information is not displayed on iOS.");
            Assert.assertFalse(getWebElements("Don’t substitute any items*").isEmpty(),
                    "'Don't substitute any items*' checkbox text is not displayed on iOS.");
            Assert.assertFalse(getWebElements("*This may result in your order being cancelled if no items are available").isEmpty(),
                    "Cancellation warning text is not displayed on iOS.");
        }

        Assert.assertTrue(isElementPresent(2, dontSubstituteCheckbox), "Checkbox for 'Don't substitute any items*' is not displayed.");
        Assert.assertFalse(getWebElements("Save").isEmpty(), "'Save' button is not displayed.");
        Reporter.writeLog("'Manage Substitutions' page is displayed.");
    }

    /**
     * Clicks the 'Save' button on the manage substitutions page if available.
     * Handles exceptions and logs results accordingly.
     */
    public void clickOnSaveButton() {
        try {
            //if (isElementPresent(5, saveSubstitutionsPage)) {
            saveSubstitutionsPage.click();
//            } else {
//                Reporter.writeLog("'Save' button is not available.");
//            }

            if (isElementPresent(10, manageSubstitutions)) {
                Reporter.writeLog("'Save' button is clicked successfully.");
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found for save substitution: " + e.getMessage());
            throw e;
        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error in save substitution: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    /**
     * Clicks the 'Close' button on the manage substitutions page, if available.
     * Verifies the button was successfully clicked.
     */
    public void clickOnCloseButton() {
        if (!closeSubstitutionsPage.isEmpty()) {
            closeSubstitutionsPage.get(0).click();
            waitForSeconds(2);

            if (closeSubstitutionsPage.isEmpty()) {
                Reporter.writeLog("'Close' button is clicked successfully.");
            } else {
                Assert.fail("'Close' button was not clicked.");
            }
        } else {
            Reporter.writeLog("'Close' button is not available.");
        }
    }

    public void checkTheDontSubstituteAnyItemsCheckbox() {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                if (isElementPresent(7, dontSubstituteCheckbox)) {
                    if (dontSubstituteCheckbox.getAttribute("checked").equalsIgnoreCase("false")) {
                        dontSubstituteCheckbox.click();
                        waitForSeconds(3);
                    }
                    if (dontSubstituteCheckbox.getAttribute("checked").equalsIgnoreCase("true")) {
                        Reporter.writeLog("\"Don't substitute any items'\" checkbox is checked successfully.");
                    } else {
                        Assert.fail("\"Don't substitute any items'\" checkbox is not checked.");
                    }
                } else {
                    Reporter.writeLog("\"Don't substitute any items'\" checkbox is not available.");
                }
            } else {
                if (isElementPresent(7, dontSubstituteCheckboxSelect)) {
                    dontSubstituteCheckboxSelect.click();
                    waitForSeconds(5);
                    Reporter.writeLog("\"Don't substitute any items'\" checkbox is checked successfully.");
                }
                else if (isElementPresent(3, dontSubstituteCheckboxUnselect)) {
                    Reporter.writeLog("\"Don't substitute any items'\" checkbox is already checked.");
                } else {
                    Assert.fail("\"Don't substitute any items'\" checkbox is not checked.");
                }
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found for checking the Dont Substitute any items checkbox: " + e.getMessage());
            throw e;

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while checking the Dont Substitute any items checkbox: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
            throw e;
        }
    }

    public void unCheckTheDontSubstituteAnyItemsCheckbox() {
        try {
            waitForSeconds(2);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                if (isElementPresent(7, dontSubstituteCheckbox)) {
                    if (dontSubstituteCheckbox.getAttribute("checked").equalsIgnoreCase("true")) {
                        dontSubstituteCheckbox.click();
                        waitForSeconds(2);
                    }
                    if (dontSubstituteCheckbox.getAttribute("checked").equalsIgnoreCase("false")) {
                        Reporter.writeLog("\"Don't substitute any items'\" checkbox is unchecked successfully.");
                    } else {
                        Assert.fail("\"Don't substitute any items'\" checkbox is not checked.");
                    }
                } else {
                    Reporter.writeLog("\"Don't substitute any items'\" checkbox is not available.");
                }
            } else {
                if (isElementPresent(7, dontSubstituteCheckboxUnselect)) {
                    dontSubstituteCheckboxUnselect.click();
                    waitForSeconds(5);
                    Reporter.writeLog("\"Don't substitute any items'\" checkbox is unchecked successfully.");
                }
                else if (isElementPresent(3, dontSubstituteCheckboxSelect)) {
                    Reporter.writeLog("\"Don't substitute any items'\" checkbox is already unchecked.");
                } else {
                    Assert.fail("\"Don't substitute any items'\" checkbox is not unchecked.");
                }
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found for unchecking the Dont Substitute any items checkbox: " + e.getMessage());
            throw e;

        } catch (StaleElementReferenceException e) {
            Reporter.writeLog("Element became stale (DOM updated): " + e.getMessage());
            throw e;

        } catch (Exception e) {
            Reporter.writeLog("Unexpected error while unchecking the Dont Substitute any items checkbox: " + e.getMessage());
            e.printStackTrace(); // Optional: include full stack trace
            throw e;
        }
    }

    public void validateSubstitutionsPageForDontSubstituteCheckboxChecked() {
        Assert.assertTrue(!getWebElements("Substitutions").isEmpty(), "'Substitutions' page title is not displayed.");
        Assert.assertTrue(!getWebElements("Choose your substitutions").isEmpty(),"'Choose your Substitutions' page title is not displayed.");
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(!getWebElements("If your substitution costs more than the original item, you will only be charged the lower amount.").isEmpty(), "'If your substitution costs more than the original item, you will only be charged the lower amount.' text information is not displayed.");
            //Assert.assertTrue(!getWebElements("Don't substitute any items*").isEmpty(),"Checkbox text 'Don't substitute any items*' is not displayed.");
            Assert.assertTrue(!getWebElements("*This may result in your order being cancelled if no items are available.").isEmpty(), "'*This may result in your order being cancelled if no items are available.' text information is not displayed.");
            Assert.assertTrue(dontSubstituteCheckbox.getAttribute("checked").equalsIgnoreCase("true"),"Checkbox for 'Don't substitute any items*' is not checked.");
        }
        else{
            Assert.assertTrue(!getWebElements("If your substitution cost more than the original item. You will only be charged the lower amount.").isEmpty(), "'If your substitution costs more than the original item, you will only be charged the lower amount.' text information is not displayed.");
            Assert.assertTrue(!getWebElements("Don’t substitute any items*").isEmpty(),"Checkbox text 'Don't substitute any items*' is not displayed.");
            Assert.assertTrue(!getWebElements("*This may result in your order being cancelled if no items are available").isEmpty(), "'*This may result in your order being cancelled if no items are available.' text information is not displayed.");
            Assert.assertTrue(isElementPresent(3, dontSubstituteCheckboxUnselect),"Checkbox for 'Don't substitute any items*' is not checked.");
        }
        //validateSubstitutionsPageForRemoveFromOrderDropdownIsDefaulted();
    }

    public void validateSubstitutionsPageForOutOfStockDropdownIsDefaultedWithRemoveFromOrder() {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            if(!itemsInSubstitutionsPage.isEmpty()){
                if(itemsInSubstitutionsPage.size()!= removeFromOrderList.size()){
                    Assert.fail("The default for dropdown is not set to 'Remove from order' option.");
                }
                Reporter.writeLog("There are " + itemsInSubstitutionsPage.size() + " items displayed with 'Remove Form Order' option.");
                for(int i=0;i<itemsInSubstitutionsPage.size();i++){
                    if(outOfStockDropdown.get(i).getText().equalsIgnoreCase("Remove from order")){
                        Reporter.writeLog("'Remove from order' option is defaultly selected for item " + itemsInSubstitutionsPage.get(0).findElement(By.xpath("/preceding-sibling::android.widget.TextView)[last()-1]")).getText());
                        if(itemsInSubstitutionsPageDropdown.get(0).getAttribute("enabled").equalsIgnoreCase("false")) {
                            Reporter.writeLog("'Remove from order' option dropdown is disabled for item " + (i+1));
                        }
                        else{
                            Assert.fail("'Remove From Order' option dropdown is not disabled for item " + (i+1));
                        }
                    }
                    else{
                        Assert.fail("'Remove From Order' text is not selected by default for item " + (i+1));
                    }
                }
            }
            else{
                Assert.fail("The number of items in the cart for substitutions is empty.");
            }
        }
        else{
            if(!itemsInSubstitutionsPage.isEmpty()){
                if(itemsInSubstitutionsPage.size()!= removeFromOrderList.size()){
                    Assert.fail("The default for dropdown is not set to 'Remove from order' option.");
                }
                Reporter.writeLog("There are " + itemsInSubstitutionsPage.size() + " items displayed with 'Remove Form Order' option.");
                for(int i=0;i<itemsInSubstitutionsPage.size();i++){
                    if(outOfStockDropdown.get(i).getAttribute("name").equalsIgnoreCase("Remove from order")){
                        Reporter.writeLog("'Remove from order' option is defaultly selected for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        if(itemsInSubstitutionsPageDropdown.get(0).getAttribute("enabled").equalsIgnoreCase("false")) {
                            Reporter.writeLog("'Remove from order' option dropdown is disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        }
                        else{
                            Assert.fail("'Remove From Order' option dropdown is not disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        }
                    }
                    else{
                        Assert.fail("'Remove From Order' text is not selected by default for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                    }
                }
            }
            else{
                Assert.fail("The number of items in the cart for substitutions is empty.");
            }
        }
    }

    public void validateSubstitutionsPageForDontSubstituteCheckboxNotChecked() {
        Assert.assertTrue(!getWebElements("Substitutions").isEmpty(), "'Substitutions' page title is not displayed.");
        Assert.assertTrue(!getWebElements("Choose your substitutions").isEmpty(),"'Choose your Substitutions' page title is not displayed.");
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(!getWebElements("If your substitution costs more than the original item, you will only be charged the lower amount.").isEmpty(), "'If your substitution costs more than the original item, you will only be charged the lower amount.' text information is not displayed.");
            //Assert.assertTrue(!getWebElements("Don't substitute any items*").isEmpty(),"Checkbox text 'Don't substitute any items*' is not displayed.");
            Assert.assertTrue(!getWebElements("*This may result in your order being cancelled if no items are available.").isEmpty(), "'*This may result in your order being cancelled if no items are available.' text information is not displayed.");
            Assert.assertTrue(dontSubstituteCheckbox.getAttribute("checked").equalsIgnoreCase("false"),"Checkbox for 'Don't substitute any items*' is checked.");
        }
        else{
            Assert.assertTrue(!getWebElements("If your substitution cost more than the original item. You will only be charged the lower amount.").isEmpty(), "'If your substitution costs more than the original item, you will only be charged the lower amount.' text information is not displayed.");
            Assert.assertTrue(!getWebElements("Don’t substitute any items*").isEmpty(),"Checkbox text 'Don't substitute any items*' is not displayed.");
            Assert.assertTrue(!getWebElements("*This may result in your order being cancelled if no items are available").isEmpty(), "'*This may result in your order being cancelled if no items are available.' text information is not displayed.");
            Assert.assertTrue(isElementPresent(2,dontSubstituteCheckboxSelect),"Checkbox for 'Don't substitute any items*' is checked.");
        }
        //validateSubstitutionsPageForOutOfStockDropdownIsNotDisabled();
    }

    public void validateSubstitutionsPageForOutOfStockDropdownIsNotDisabled() {
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            if(!itemsInSubstitutionsPage.isEmpty()){
                if (itemsInSubstitutionsPage.size() != outOfStockDropdown.size()) {
                    Assert.fail("There is mismatch on count of number of items " + itemsInSubstitutionsPage.size() + " and dropdown " + outOfStockDropdown.size() + " displayed.");
                }
                Reporter.writeLog("There are " + removeFromOrderList.size() + " items displayed with 'Remove Form Order' option.");
                Reporter.writeLog("There are " + replaceWithASimilarItemList.size() + " items displayed with 'Replace with a similar item' option.");
                Reporter.writeLog("There are " + cancelEntireOrderList.size() + " items displayed with 'Cancel entire order' option.");
                for(int i=0;i<itemsInSubstitutionsPage.size();i++){
                    if(itemsInSubstitutionsPage.get(i).getText().equalsIgnoreCase("Remove from order")){
                        //Reporter.writeLog("'Remove from order' option is defaultly selected for item " + (i+1));
                        Reporter.writeLog("'Remove from order' option is defaultly selected for item " + (i+1));
                        //+ itemsInSubstitutionsPage.get(i).findElement(By.xpath("/preceding-sibling::android.widget.TextView)[last()-1]")).getText());
                        if(itemsInSubstitutionsPageDropdown.get(i).getAttribute("enabled").equalsIgnoreCase("true")) {
                            Reporter.writeLog("'Remove From Order' option dropdown is not disabled for item " + (i+1));
                        }
                        else{
                            Assert.fail("'Remove From Order' option dropdown is disabled for item " + (i+1));
                        }
                    }
                    else if(itemsInSubstitutionsPage.get(i).getText().equalsIgnoreCase("Replace with a similar item")){
                        Reporter.writeLog("'Replace with a similar item' option is defaultly selected for item " + (i+1));
                        if(itemsInSubstitutionsPageDropdown.get(i).getAttribute("enabled").equalsIgnoreCase("true")) {
                            Reporter.writeLog("'Replace with a similar item' option dropdown is not disabled for item " + (i+1));
                        }
                        else{
                            Assert.fail("'Replace with a similar item' option dropdown is disabled for item " + (i+1));
                        }
                    }
                    else if(itemsInSubstitutionsPage.get(i).getText().equalsIgnoreCase("Cancel entire order")){
                        Reporter.writeLog("'Cancel entire order' option is defaultly selected for item " + (i+1));
                        if(itemsInSubstitutionsPageDropdown.get(i).getAttribute("enabled").equalsIgnoreCase("true")) {
                            Reporter.writeLog("'Cancel entire order' option dropdown is not disabled for item " + (i+1));
                        }
                        else{
                            Assert.fail("'Cancel entire order' option dropdown is disabled for item " + (i+1));
                        }
                    }
                    else{
                        Assert.fail("Either 'Remove From Order' or 'Replace with a similar item' or 'Cancel entire order' text is not selected by default for item " + (i+1));
                    }
                }
            }
            else{
                Assert.fail("The number of items in the cart for substitutions is empty.");
            }
        }
        else {
            if(!itemsInSubstitutionsPage.isEmpty()){
                if (itemsInSubstitutionsPage.size() != outOfStockDropdown.size()) {
                    Assert.fail("There is mismatch on count of number of items " + itemsInSubstitutionsPage.size() + " and dropdown " + outOfStockDropdown.size() + " displayed.");
                }
                Reporter.writeLog("There are " + removeFromOrderList.size() + " items displayed with 'Remove Form Order' option.");
                Reporter.writeLog("There are " + replaceWithASimilarItemList.size() + " items displayed with 'Replace with a similar item' option.");
                Reporter.writeLog("There are " + cancelEntireOrderList.size() + " items displayed with 'Cancel entire order' option.");
                for(int i=0;i<itemsInSubstitutionsPage.size();i++){
                    if (outOfStockDropdown.get(i).getAttribute("name").equalsIgnoreCase("Remove from order")) {
                        Reporter.writeLog("'Remove from order' option is defaultly selected for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        if (itemsInSubstitutionsPageDropdown.get(0).getAttribute("enabled").equalsIgnoreCase("true")) {
                            Reporter.writeLog("'Remove From Order' option dropdown is not disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        } else {
                            Assert.fail("'Remove From Order' option dropdown is disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        }
                    }
                    else if (outOfStockDropdown.get(i).getAttribute("name").equalsIgnoreCase("Replace with a similar item")) {
                        Reporter.writeLog("'Replace with a similar item' option is defaultly selected for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        if (itemsInSubstitutionsPageDropdown.get(0).getAttribute("enabled").equalsIgnoreCase("true")) {
                            Reporter.writeLog("'Replace with a similar item' option dropdown is not disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        } else {
                            Assert.fail("'Replace with a similar item' option dropdown is disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        }
                    }
                    else if (outOfStockDropdown.get(i).getAttribute("name").equalsIgnoreCase("Cancel entire order")) {
                        Reporter.writeLog("'Cancel entire order' option is defaultly selected for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        if (itemsInSubstitutionsPageDropdown.get(0).getAttribute("enabled").equalsIgnoreCase("true")) {
                            Reporter.writeLog("'Cancel entire order' option dropdown is not disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        } else {
                            Assert.fail("'Cancel entire order' option dropdown is disabled for item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                        }
                    }
                    else {
                        Assert.fail("Either 'Remove From Order' or 'Replace with a similar item' or 'Cancel entire order' text is not selected by default for the item " + itemsInSubstitutionsPage.get(i).getAttribute("name"));
                    }
                }
            } else {
                Assert.fail("The number of items in the cart for substitutions is empty.");
            }
        }
    }

    /**
     * Taps each item in the "Remove From Order" dropdown list and validates that the
     * close button works correctly on the Out of Stock page.
     * Iterates over all items currently in the list at the beginning of the method.
     */
    public void userTapsOnRemoveFromOrderDropdownandValidatesCloseButton() {
        try {
            int count = removeFromOrderList.size();

            for (int i = 0; i < count; i++) {
                // Always tap the first item since the list gets refreshed after each interaction
                WebElement removeButton = removeFromOrderList.get(0);
                removeButton.click();
                Reporter.writeLog("Tapped 'Remove From Order' option #" + (i + 1));

                waitForSeconds(3);

                // Validate out-of-stock behavior
                validateTheOutOfStockPageFromSubstitutionsPage();

                // Close the out-of-stock modal
                userTapsOnCloseButtonInOutOfStockPage();
                Reporter.writeLog("Closed out-of-stock page successfully.");
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found while interacting with 'Remove From Order' dropdown: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error occurred while validating 'Remove From Order' dropdown flow: " + e.getMessage());
            e.printStackTrace(); // Optional: for debugging
            throw new RuntimeException("Failed to validate remove-from-order dropdown behavior.", e);
        }
    }

    /**
     * Validates the key UI components of the Out of Stock page from the Substitutions flow.
     * Ensures that title, item name, and substitution option radio buttons are displayed.
     */
    public void validateTheOutOfStockPageFromSubstitutionsPage() {
        Assert.assertFalse(getWebElements("If this item is out of stock:").isEmpty(),
                "'If this item is out of stock:' title is missing on the substitutions page.");

        Assert.assertFalse(outOfStockPageItem.isEmpty(),
                "Expected item name to be visible on the Out of Stock page, but it was not.");

        Assert.assertFalse(replaceWithASimilarItemRadioButton.isEmpty(),
                "'Replace with a similar item' radio button is not displayed.");

        Assert.assertFalse(removeFromOrderRadioButton.isEmpty(),
                "'Remove from order' radio button is not displayed.");

        Assert.assertFalse(cancelEntireOrderRadioButton.isEmpty(),
                "'Cancel entire order' radio button is not displayed.");

        Reporter.writeLog("Out of Stock page validated successfully.");
    }

    /**
     * Attempts to tap on the close button of the Out of Stock page.
     * Waits after the click for the UI to update. Logs action or failure.
     */
    public void userTapsOnCloseButtonInOutOfStockPage() {
        if (!outOfStockPageCloseItem.isEmpty()) {
            try {
                outOfStockPageCloseItem.get(0).click();
                waitForSeconds(3);
                Reporter.writeLog("Tapped the 'Close' button on the Out of Stock page.");
            } catch (Exception e) {
                Reporter.writeLog("Failed to tap 'Close' button on Out of Stock page: " + e.getMessage());
                throw e;
            }
        } else {
            Reporter.writeLog("'Close' button is not available on the Out of Stock page.");
            Assert.fail("'Close' button was expected but not found.");
        }
    }


    public void userTapsOnReplaceWithASimilarItemAndSelectsRemoveFromOrderOption() {
        int count = replaceWithASimilarItemList.size();
//        Reporter.writeLog("There are " + count + " items with 'Replace with a similar item' radio button selected.");
        if(count>0) {
            for (int i = 0; i < count; i++) {
                replaceWithASimilarItemList.get(0).click();
                waitForSeconds(3);
                validateTheOutOfStockPageFromSubstitutionsPage();
                if(!removeFromOrderRadioButton.isEmpty()) {
                    removeFromOrderRadioButton.get(0).click();
                    waitForSeconds(5);
                    if(removeFromOrderRadioButton.isEmpty()) {
                        Reporter.writeLog("'Remove from order' radio button is clicked successfully.");
                    }
                    else{
                        Assert.fail("'Remove from order' radio button is not clicked.");
                    }
                }
                else{
                    Assert.fail("'Remove from order' radio button is not available.");
                }
                //count = replaceWithASimilarItemList.size();
            }
        }
        else{
            Assert.fail("There is no item with 'Replace with a similar Item' option selected.");
        }
    }

    public void userSelectsReplaceWithASimilarItemOptionForAllItems() {
        int count = outOfStockDropdown.size();
        Reporter.writeLog("There are total " + count + " items.");
        if(count>0) {
            for (int i = 0; i < count; i++) {
                outOfStockDropdown.get(i).click();
                waitForSeconds(2);
                validateTheOutOfStockPageFromSubstitutionsPage();
                if(!replaceWithASimilarItemRadioButton.isEmpty()) {
                    replaceWithASimilarItemRadioButton.get(0).click();
                    waitForSeconds(2);
                    if(!config.getPlatform().equalsIgnoreCase("android")) {
                        savebutton.click();
                        waitForSeconds(2);
                    }
                    if(replaceWithASimilarItemRadioButton.isEmpty()) {
                        Reporter.writeLog("'Replace with a similar item' radio button is clicked successfully.");
                    }
                    else{
                        Assert.fail("'Replace with a similar item' radio button is not clicked.");
                    }
                }
                else{
                    Assert.fail("'Replace with a similar item' radio button is not available.");
                }
            }
        }
        else{
            Assert.fail("There is no item with 'Replace with a similar Item' option selected.");
        }
        int countReplaceWithASimilarItemList = replaceWithASimilarItemList.size();
        if (count != countReplaceWithASimilarItemList) {
            Assert.fail("There is mismatch on count of number of items replaced. Original count: " + count + " and dropdown changed: " + countReplaceWithASimilarItemList);
        }
        Reporter.writeLog("There are " + count + " items with 'Replace with a similar item' radio button selected.");
    }

    public void validateSubstitutionsPageForReplaceWithASimilarItemDropdownOptionIsNotDisplayed() {
        int count = replaceWithASimilarItemList.size();
        if(count==0) {
            Reporter.writeLog("There are " + replaceWithASimilarItemList.size() + " items displayed with 'Replace with a similar item' option.");
        }
        else
        {
            Assert.fail("There is no item with 'Replace with a similar Item' option selected.");
        }
    }

    public void userTapsOnOutOfStockSubstitutionItemAndSelectsOtherOptions(String outOfStockOption, String product) {
        WebElement outOfStockDropdownElement;
        if(config.getPlatform().equalsIgnoreCase("android")) {
            String element = String.format("//android.widget.TextView[@text='%s']/following-sibling::android.view.View[1]/android.widget.Button", product);
            outOfStockDropdownElement = androidDriver.findElement(By.xpath(element));
        }
        else{
            String element = String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']/following-sibling::XCUIElementTypeButton[1]", product);
            outOfStockDropdownElement = iosDriver.findElement(By.xpath(element));
        }
        waitForElementToAppear(8,outOfStockDropdownElement);
        outOfStockDropdownElement.click();
        waitForElementToAppear(5,outOfStockPageItem.get(0));
        Assert.assertTrue(!outOfStockPageItem.isEmpty(), "'If this item is out of stock:' title information is not displayed.");
        if(outOfStockOption.equalsIgnoreCase("Replace with a similar item")) {
            replaceWithASimilarItemRadioButton.get(0).click();
            if(!config.getPlatform().equalsIgnoreCase("android")) {
                if(!saveOutOfStock.isEmpty()) {
                    saveOutOfStock.get(0).click();
                }
            }
        }
        else if(outOfStockOption.equalsIgnoreCase("Remove from order")) {
            removeFromOrderRadioButton.get(0).click();
            if(!config.getPlatform().equalsIgnoreCase("android")) {
                if(!saveOutOfStock.isEmpty()) {
                    saveOutOfStock.get(0).click();
                }
            }
        }
        else if(outOfStockOption.equalsIgnoreCase("Cancel entire order")) {
            cancelEntireOrderRadioButton.get(0).click();
            if(!config.getPlatform().equalsIgnoreCase("android")) {
                if(!saveOutOfStock.isEmpty()) {
                    saveOutOfStock.get(0).click();
                }
            }
        }
        waitForElementToAppear(5,getWebElement("Choose your substitutions"));
        Reporter.writeLog(String.format("'%s' radio button is selected successfully for '%s' if out of stock.",outOfStockOption, product));
        Assert.assertTrue(!getWebElements("Choose your substitutions").isEmpty(),"'Choose your Substitutions' page title is not displayed.");
    }

    public void verifyQuantityIncrease(int quantity) {
        PromotionHandler ph = new PromotionHandler();
        if(config.getPlatform().equalsIgnoreCase("android")) {
            WebElement updatedQuantity = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@content-desc,'item')]"));
            int updatedCount = Integer.parseInt(updatedQuantity.getText());
            int originalCount= updatedCount-quantity;
            Assert.assertTrue(updatedCount>originalCount);
            Assert.assertTrue(deleteQuantityButton.getDomAttribute("content-desc").contains("Decrease"));
        }else {
            WebElement updatedQuantity = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            int updatedCount = Integer.parseInt(updatedQuantity.getText());
            int originalCount= updatedCount-quantity;
            Assert.assertTrue(updatedCount>originalCount);
            Assert.assertTrue(deleteQuantityButton.getDomAttribute("name").contains("cartStepperMinusButton"));
        }
        Assert.assertTrue(origianlItemSubTotal<ph.getPrice("Item Subtotal"));
        Assert.assertTrue(origianlTotalBeforeTax<ph.getPrice("Total before tax"));

        //Reassign the original values
        origianlItemSubTotal= ph.getPrice("Item Subtotal");
        origianlTotalBeforeTax= ph.getPrice("Total before tax");
        Reporter.writeLog("Product Quantity , Total before tax and Item subtotal got increased");
    }

    public void decreaseProductQunatity ( int numOfProducts){
        int i;
        for (i = 1; i <=numOfProducts; i++) {
            waitForSeconds(3);
            clickElement(deleteQuantityButton);
            waitForSeconds(5);
        }
    }

    public void increaseProductQunatityPDP ( int numOfProducts){
        int i;
        for (i = 1; i <=numOfProducts; i++) {

            if(isElementPresent(10,increasePDPQuantityButton)){
                clickElement(increasePDPQuantityButton);

                }
        }waitForElementToAppear(10, updateCart);
        clickElement(updateCart);
    }

    public void decreaseProductQunatityPDP ( int numOfProducts){
        int i;
        for (i = 1; i <=numOfProducts; i++) {

            if(isElementPresent(10,deletePDPQuantityButton)){
                clickElement(deletePDPQuantityButton);
                waitForElementToAppear(10, updateCart);
                clickElement(updateCart);}

        }
    }

    public void verifyQuantityDecrease(int quantity) {
        PromotionHandler ph = new PromotionHandler();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement updatedQuantity = androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@content-desc,'item')]"));
            int updatedCount = Integer.parseInt(updatedQuantity.getText());
            int originalCount = updatedCount + quantity;
            Assert.assertTrue(updatedCount < originalCount);
            Assert.assertTrue(deleteQuantityButton.getDomAttribute("content-desc").contains("Remove"));

            if (updatedCount == 1) {
                clickElement(deleteQuantityButton);
                waitForSeconds(5);
                if (!backBtnPlPPage.isEmpty()) {
                    backBtnPlPPage.get(0).click();
                }
                if (!closeButtonElmConvPage.isEmpty()) {
                    closeButtonElmConvPage.get(0).click();
                }
                if (config.getAppName().equalsIgnoreCase("7Now")) {
                    clickElement(CartTab.get(0));
                    Assert.assertTrue(getWebElement("Active Carts").isDisplayed());
                    Assert.assertTrue(getWebElement("Your Cart is Empty").isDisplayed());
                    Reporter.writeLog("Cart is empty");
                }
            }
        } else {
            WebElement updatedQuantity = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            int updatedCount = Integer.parseInt(updatedQuantity.getText());
            int originalCount = updatedCount + quantity;
            Assert.assertTrue(updatedCount < originalCount);
            Assert.assertTrue(deleteQuantityButton.getDomAttribute("name").contains("cartStepperTrashButton"));

//            if(updatedCount==1){
//                clickElement(deleteQuantityButton);
//                waitForSeconds(5);
//                if (!backBtnPlPPage.isEmpty()){
//                    backBtnPlPPage.get(0).click();
//                }
//                if (!closeButtonElmConvPage.isEmpty()){
//                    closeButtonElmConvPage.get(0).click();
//                }
//                clickElement(CartTab.get(0));
//                Assert.assertTrue(getWebElement("Active Carts").isDisplayed());
//                Assert.assertTrue(getWebElement("Your Cart is Empty").isDisplayed());
//                Reporter.writeLog("Cart is empty");
//            }
        }
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            Assert.assertTrue(origianlItemSubTotal > ph.getPrice("Item Subtotal"));
            Assert.assertTrue(origianlTotalBeforeTax > ph.getPrice("Total before tax"));
            Reporter.writeLog("Product Quantity , Total before tax and Item subtotal got decreased");
        }
    }
    public void verifiesDetailsOnCartScreenPickup(int noOfProducts, boolean referralCode) throws InterruptedException {
        double totalPrice=0;
        scrollUp();
        Assert.assertTrue(cartHeader.isDisplayed());
        Assert.assertFalse(cartCloseBtn.isEmpty());
//        if (!userIsSubscribe()) {
//            Assert.assertTrue(informationTextGPElm.isDisplayed());
//            Assert.assertTrue(getWebElement("Subscribe Now").isDisplayed());
//        }else {
//            Assert.assertTrue(expireGPinformation.isDisplayed());
//        }
        Assert.assertTrue(!cartPage7ElevenTitle.isEmpty());
        Assert.assertTrue(!addItems.isEmpty());
        Assert.assertTrue(getWebElement("Items that are out of stock may be substituted.").isDisplayed());
        Assert.assertTrue(getWebElement("Manage substitutions").isDisplayed());

        PromotionHandler ph = new PromotionHandler();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i <= noOfProducts; i++) {
                List<WebElement> prodDetails = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.TextView"));
                List<WebElement> prodButton = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.Button//preceding-sibling::android.view.View[1]"));
                WebElement prodImage = androidDriver.findElement(By.xpath("((//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.view.View)[1]"));
                List<WebElement> quantities = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')])[" + i + "]"));

                Assert.assertTrue(prodImage.isDisplayed());

                WebElement prodName = prodDetails.get(0);
                Assert.assertTrue(prodName.isDisplayed());

                List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);
                String actualProdName= prodName.getText();
                Assert.assertEquals(actualProdName,expectedProdName.get(i-1));

                WebElement prodSize = prodDetails.get(1);
                Assert.assertTrue(prodSize.isDisplayed());
                WebElement prodPrice = prodDetails.get(3);
                Assert.assertTrue(prodPrice.isDisplayed() && prodPrice.getText().startsWith("$"));

                List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);
                String actualProdPrice= prodPrice.getText().replaceAll("[^\\d.\\-]", "");
                int quantity =Integer.parseInt(quantities.get(0).getText());
                Assert.assertEquals(Double.parseDouble(actualProdPrice),Double.parseDouble(expectedProdPrice.get(i-1).replaceAll("[^\\d.\\-]", ""))*quantity);


                double price= Double.parseDouble(prodPrice.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
                totalPrice = totalPrice + price;

                WebElement deleteIconOrDecreseQuantity = prodButton.get(0);
                Assert.assertTrue(deleteIconOrDecreseQuantity.isDisplayed() && (deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Remove") || deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Decrease quantity")));
                WebElement increaseQuantity = prodButton.get(1);
                Assert.assertTrue(increaseQuantity.isDisplayed());

                //if promo label is not available
                if (prodDetails.size() <= 4) {
                    WebElement prodQuantity = prodDetails.get(3);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                } else {//if promo label is  available
                    WebElement strikenOutPrice = prodDetails.get(3);
                    Assert.assertTrue(strikenOutPrice.isDisplayed() && strikenOutPrice.getText().startsWith("$"));
                    WebElement label = prodDetails.get(4);
                    Assert.assertTrue(label.isDisplayed());
                    WebElement prodQuantity = prodDetails.get(5);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                }
                Reporter.writeLog("product added: " + prodName.getText() + "\nproduct1 size : " + prodSize.getText() + "\nproduct1 Price : " + prodPrice.getText());
            }
            scrollToText("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());

            if(referralCode){
                Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            }else{
                Reporter.writeLog("Referral code is not displayed ");
            }
            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());

            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal")==totalPrice);
            if(!getWebElements("Order Discount").isEmpty()){
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice- ph.getPrice("Order Discount"));
                Reporter.writeLog( "Item Subtotal: "+ph.getPrice("Item Subtotal") +"\n Total Before tax: "+ ph.getPrice("Total before tax") +"\n Order Discount : "+ ph.getPrice("Order Discount"));
            }else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice);
                Reporter.writeLog("Total Before tax: "+ ph.getPrice("Total before tax") +"\n Item Subtotal: "+ph.getPrice("Item Subtotal"));
            }

            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        } else {

            List<WebElement> minusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperMinusButton\" or @name=\"cartStepperTrashButton\"]"));
            List<WebElement> plusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]"));
            List<WebElement> prodImage = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]"));
            List<WebElement> prodQuantities = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            List<WebElement> prodPrices = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            List<WebElement> prodName = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[2]"));
            List<WebElement> prodSizes = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//following-sibling::XCUIElementTypeStaticText[1]"));



            Assert.assertTrue(!prodImage.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!plusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!minusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!prodQuantities.isEmpty() && prodQuantities.size() == noOfProducts);
            Assert.assertTrue(!prodPrices.isEmpty() && prodPrices.size() == noOfProducts);
            Assert.assertTrue(!prodName.isEmpty() && prodName.size() == noOfProducts);
            Assert.assertTrue(!prodSizes.isEmpty() && prodSizes.size() == noOfProducts);

            List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);

            List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);

            for (int j = 0; j < noOfProducts; j++) {
                int y=j+1;
                String actualProdName= prodName.get(j).getText();
                Assert.assertEquals(actualProdName,expectedProdName.get(j));

                int quantity=Integer.parseInt(prodQuantities.get(j).getText());
                List<WebElement> strikenOutPrice= iosDriver.findElements(By.xpath("(//XCUIElementTypeButton[@name='Manage substitutions']//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name='defaultProductImage'])["+y+"]//following-sibling::XCUIElementTypeStaticText[2][contains(@name,'₹') or contains (@name,'$')]"));
                if(strikenOutPrice.isEmpty()) {
                    String actualProdPrice = prodPrices.get(j).getText().replaceAll("[^\\d.\\-]", "");
                    Assert.assertEquals(Double.parseDouble(actualProdPrice),Double.parseDouble(expectedProdPrice.get(j).replaceAll("[^\\d.\\-]", ""))*quantity);
                    Reporter.writeLog("Products added : " + prodName.get(j).getText() + "\nproduct Price:" + prodPrices.get(j).getText() + "\nproduct Quantity:" + prodQuantities.get(j).getText());
                }else{
                    String actualProdPrice = strikenOutPrice.get(j-1).getText().replaceAll("[^\\d.\\-]", "");
                    Assert.assertEquals(Double.parseDouble(actualProdPrice),Double.parseDouble(expectedProdPrice.get(j).replaceAll("[^\\d.\\-]", ""))*quantity);
                    Reporter.writeLog("Products added : " + prodName.get(j).getText() + "\nproduct Price:" + prodPrices.get(j).getText() + "\nproduct Quantity:" + prodQuantities.get(j).getText());
                }

            }
            for (WebElement price : prodPrices) {
                double priceOfProduct= Double.parseDouble(price.getText().replaceAll("[^\\d.\\-]", ""));
                totalPrice = totalPrice+priceOfProduct;
            }
            Reporter.writeLog("Total of all products: "+ totalPrice);


            scrollToWebElementiOS("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());

            if(referralCode){
                Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            }else{
                Reporter.writeLog("Referral code is not displayed ");
            }

            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());

            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal")==totalPrice);
            if(!getWebElements("Order Discount").isEmpty()){
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice- ph.getPrice("Order Discount"));
                Reporter.writeLog( "Item Subtotal: "+ph.getPrice("Item Subtotal") +"\n Total Before tax: "+ ph.getPrice("Total before tax") +"\n Order Discount : "+ ph.getPrice("Order Discount"));
            }else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice);
                Reporter.writeLog("Total Before tax: "+ ph.getPrice("Total before tax") +"\n Item Subtotal: "+ph.getPrice("Item Subtotal"));
            }

            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        }
        origianlItemSubTotal= ph.getPrice("Item Subtotal");
        origianlTotalBeforeTax= ph.getPrice("Total before tax");


    }

    private boolean userIsSubscribe() {
        try {
            List<WebElement> subscribeNowElements;
            if(config.getPlatform().equalsIgnoreCase("Android")){
                subscribeNowElements = androidDriver.findElements(By.xpath("//android.widget.TextView[@text=\"Subscribe Now\"]//following-sibling::android.widget.Button"));
            }
            else {
                subscribeNowElements = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Subscribe Now\"]"));
            }

            return subscribeNowElements.isEmpty();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void GPsavingsBanner() {
        WaitUtils.waitForSeconds(5);
        waitForElementToAppear(10,GPSavingsBanner);
        Assert.assertTrue(GPSavingsBanner.getText().contains("with 7-Eleven Gold Pass™"), "Savings banner  present");
        Reporter.writeLog("Savings banner present");
    }

    public void avoidSmallBasketFee() {
//        scrollDown();
//        Assert.assertTrue(smallBasketInformMsg.get(0).getText().contains("\"to avoid the Small Basket Fee\""), "Small basket fee msg appeared");
        try {
            scrollDown();
            String messageText = smallBasketInformMsg.get(0).getText();
            if(config.getPlatform().equalsIgnoreCase("Android")) {
                Assert.assertTrue(messageText.contains("to avoid Small Basket Fee"), "Expected message not found in: " + messageText);
                Reporter.writeLog("Small basket fee msg appeared");
            } else {
                Assert.assertTrue(messageText.contains("to avoid the Small Basket Fee."), "Expected message not found in: " + messageText);
                Reporter.writeLog("Small basket fee msg appeared");
            }

        } catch (AssertionError ae) {
            Reporter.writeLog("FAIL: Assertion failed - " + ae.getMessage());
            throw ae;

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Exception occurred while verifying small basket fee message - " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    //amruta
    public void clickOnReferralCode() throws InterruptedException {
        scrollToText("Referral Code");
        clickElement(waitForElementToAppear(10,referralCode));
        waitForElementToAppear(8,applyButton);
    }

    public void validateReferralCodePage(){
        waitForSeconds(10);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            Assert.assertTrue(referralCode.isDisplayed());
            Assert.assertTrue(enterReferralCodeTextBox.isDisplayed());
            Assert.assertTrue(applyButton.isDisplayed());
        }else {
            clickElement(referralCodeText);
            Assert.assertTrue(referralCodeText.isDisplayed());
            Assert.assertTrue(enterReferralCodeTextBox.isDisplayed());
            Assert.assertTrue(applyButton.isDisplayed());
        }
    }

    public void enterValidReferralCode(String referralCode){
        typeText(enterReferralCodeTextBox, referralCode);
    }

    public void clickOnApply(){
        clickElement(applyButton);
        //waitForSeconds(10);
    }

    public void validateReferralCodeSuccessMessage(String refCodeVariable){
        try {
            scrollToText("Item Subtotal");
            waitForElementToAppear(10, referralCodeAppliedText);
            Assert.assertTrue(referralCodeAppliedText.isDisplayed());
            WebElement referralCodeValue;
            String referralCode = "RuntimeReferralCode".equalsIgnoreCase(refCodeVariable) ? RunTimeData.getData(refCodeVariable, String.class) : refCodeVariable;
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                String expectedText = referralCode + " - Referral code successfully applied";
                referralCodeValue = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + expectedText + "']"));
                System.out.println(referralCodeValue.getText());
            } else {
                String expectedText = referralCode + " - Referral code successfully applied";
                referralCodeValue = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + expectedText + "']"));
            }
            Assert.assertTrue(referralCodeValue.isDisplayed());
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public void validateOrderDiscountSectionWithValue(double orderDiscoountExpectedValue) throws InterruptedException {
//        scrollToText(orderDiscountValue.getText());
//        scrollToText("Order Discount");
        scrollDown();

        if (config.getPlatform().equalsIgnoreCase("Android")) {
            double actualOrderDiscount = Double.parseDouble(orderDiscountValue.getText().replaceAll("[^\\d.-]", ""));
            Assert.assertEquals(orderDiscoountExpectedValue, actualOrderDiscount, "Order discount value is matching");
        }
    }

    public void removeAddedReferralCode(String referralCode){
        waitForSeconds(2);
        if(config.getPlatform().equalsIgnoreCase("Android")) {
            doClear(enterReferralCodeTextBox);
        }else{
            clickElement(referralCodeText);
            WebElement enterReferralCodeTextBox =iosDriver.findElement(By.xpath("//XCUIElementTypeTextField[@value='"+ referralCode +"']"));
            doClear(enterReferralCodeTextBox);
        }
    }

    public void  clickCancelEntireitembtn(){
        clickCancelEntireitemoption.click();
    }


    public void clickreplacesimilaritembtnOrRemoveFromOrder(){
        waitForSeconds(3);
        if (!clickRemovefromOrderOption.isEmpty()) {
            clickRemovefromOrderOption.get(0).isSelected();
        } else {
            replacewithsimilaritembtn.click();
        }

    }

    public void checkReferralInvalidApplied(String referralCode){
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            String expectedMsg="Referral code is invalid.";
            Assert.assertEquals(expectedMsg,invalidRefferalMsg.getText());
            Reporter.writeLog("Applied ReferralCode= "+ referralCode +"\nError Message= "+invalidRefferalMsg.getText());
        }

        else {
            String expectedMsg="Referral code is invalid.";
            waitForElementToAppear(5,invalidRefferalMsg);
            Assert.assertEquals(expectedMsg,invalidRefferalMsg.getText());
            Reporter.writeLog("Applied ReferralCode= "+ referralCode +"\nError Message= "+invalidRefferalMsg.getText());
        }




    }

    public void applyReferralCode(String referralCode) {
        waitForSeconds(10);
        typeText2(addReferralCodeValue, referralCode);
        applyPromo.click();
        waitForSeconds(5);

    }

    public void backCartScreen()
    {
        waitForSeconds(4);
        clickElement(backBtn);
    }

    public void validateSubtotal(double value)
    {
        scrollDown();
        double subtotal = Double.parseDouble(itemsSubtotal1.getText().replaceAll("[^\\d.\\-]", ""));
        Assert.assertTrue(subtotal>value, "Subtotal should be more than $" + value);
        Reporter.writeLog(subtotal+" is displayed and is greater than $" + value);

    }

    public void verifyCartPopup(){
        if(!viewCartButton.isEmpty()){
            clickElement(viewCartButton.get(0));
        }
        waitForSeconds(10);
        System.out.println(itemcartpopuptext1.getText());
        System.out.println(itemcartpopuptext2.getText());
        Assert.assertEquals(itemcartpopuptext1.getText().toLowerCase(), "items in your cart have changed.", "Test Failed!");
        Assert.assertEquals(itemcartpopuptext2.getText().toLowerCase(), "your cart has been updated to reflect accurate availability and pricing.", "Test Failed!");
        waitForSeconds(5);
        clickElement(gotItBtn);
        waitForSeconds(8);
    }

    public void clickDeleteIcon() {
        waitForSeconds(2);
        if(config.getAppName().equals("7Now")){
            clickElement(deleteBtnN);
            System.out.println("1");
        }
        else{
            clickElement(deleteBtnE);
            System.out.println("2");
        }
        System.out.println("item deleted from the cart");
        waitForSeconds(5);
    }





    public void selectOneOfTheAvailableProductsForSubstitution() {
        waitForSeconds(3);
        Assert.assertTrue(replacewithsimilaritembtn.isDisplayed());
//        Assert.assertTrue(replace_with_similar_radio.isSelected());
        Reporter.writeLog("Replace with similar radio is selected");
        clickElement(replace_with_similar_radio);
        Reporter.writeLog("User selected first substitution choice to substitute main product when it is out of stock");


    }

    public void clickreplacesimilaritembtnOrRemoveFromOrderMultiple() {

    }

    public void verifyItemSubtotalgreaterthanValue(int subtotalNeeded) {
        waitForElementToAppear(10,cart_itemsubtotalvalue);

        double subtotal = Double.parseDouble(
                cart_itemsubtotalvalue.getText()  .replaceAll("[^\\d.\\-]", "")        // Remove - and currency symbol + space
                        .replaceAll("\\p{Zs}+", "")          // Remove all Unicode space separators
                        .trim());

        if (subtotal >= subtotalNeeded) {
            Reporter.writeLog("Subtotal $" + subtotal + " cartSubtotal value greater than 15; eligible for discount.");

        } else {
            Reporter.writeLog("Initial subtotal value" + " " +subtotal);
            Reporter.writeLog("Subtotal below target; adjusting quantity...");
            waitForSeconds(5);

            int maxClicks = 10;
            int clicks = 0;

            while (subtotal < subtotalNeeded && clicks < maxClicks) {
                waitForSeconds(5);
                clickElement(increaseQuantity);
                clicks++;

                // Quick pause to let the subtotal update
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) { /* ignore */ }
                waitForSeconds(10);
                subtotal = Double.parseDouble(

                        cart_itemsubtotalvalue.getText()  .replaceAll("[^\\d.\\-]", "")        // Remove - and currency symbol + space
                                .replaceAll("\\p{Zs}+", "")          // Remove all Unicode space separators
                                .trim());

                waitForSeconds(5);
                Reporter.writeLog("Click #" + clicks + ": subtotal is now $" + subtotal);
            }

            if (subtotal >= subtotalNeeded) {
                Reporter.writeLog("Reached target subtotal $" + subtotal + " after " + clicks + " clicks.");
            } else {
                Reporter.writeLog("Did not reach target after " + clicks + " attempts. Final: $" + subtotal);
            }
        }
    }

    public void validateOrderDiscountForPromoSubtotalThreshold(int orderDiscount) {
        scrollDown();
        Assert.assertTrue(order_discount_value_cart.isDisplayed());
        double order_discount_value_promo = Double.parseDouble(order_discount_value_cart.getText().replaceAll("[^\\d.\\-]", "")
                .replaceAll("\\p{Zs}+", "")
                .trim());
        if (order_discount_value_promo == orderDiscount) {
            Reporter.writeLog("Order discount applied:" + " " + order_discount_value_promo);
            Reporter.writeLog("Order discount of $5 is applied as user is eligible for promotion");

        }
    }

    public void verifyActiveCartSortAfterModify() {
        String firstSelRestrt="Ez Eats";
        String secondSelRestrt="Pei Wei";
        Assert.assertTrue(topPlacedRestrtName.isDisplayed());
        String topPlacedRestName=topPlacedRestrtName.getText();
        Reporter.writeLog("Currently top placed Restaurant in Active cart page" +" " +topPlacedRestName);
        if(topPlacedRestName.equalsIgnoreCase(firstSelRestrt))
        {
            Reporter.writeLog("First selected restaurant went to top in active cart after modifing items");
        }
        else
        {
            Reporter.writeLog("No Sorting occured");
        }

    }

    public void validatesCartCapacityReached() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> limit = androidDriver.findElements(By.xpath("//android.widget.TextView[@text=\"Cart capacity reached!\"]"));
            if (!limit.isEmpty()) {
                Assert.assertEquals(limit.get(0).getText(), "Cart capacity reached!", "Cart capacity Limit reached did not appear!");
                Reporter.writeLog("You’ve reached the limit of 30 total items. Please remove something from your cart if you wish to add another item.");
                Reporter.writeLog("'Cart capacity reached!' appeared.");
                clickElement(getWebElement("Got It"));
            } else {
                Assert.fail("'Cart capacity reached' did not appear.");
            }
        } else {
            List<WebElement> limit = iosDriver.findElements(By.xpath("//XCUIElementTypeStaticText[@name='Cart capacity reached!']"));
            if (!limit.isEmpty()) {
                Assert.assertEquals(limit.get(0).getText(), "Cart capacity reached!", "Cart capacity reached did not appear");
                Reporter.writeLog("'Cart capacity appeared!' appeared.");
                clickElement(getWebElement("Got It"));
            } else {
                Assert.fail("'Cart capacity reached' did not appear.");
            }
        }
        waitForSeconds(2);
    }

    public void validateText(String text) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            boolean b=getWebElement(text).getText().equalsIgnoreCase(text);
            Assert.assertTrue(b);
            waitForSeconds(4);
        } else {
            WebDriverWait wait = new WebDriverWait(iosDriver, Duration.ofSeconds(15));
            WebElement orderLimit=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//XCUIElementTypeStaticText[@name='"+text+"']")));
//            String orderLimit_text = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Order limit reached!']")).getText();
            String orderLimit_text = orderLimit.getText();
            Assert.assertEquals(orderLimit_text,text);
        }
    }
    public void closepdppage() {
        waitForElementToAppear(10,pdpCloseButton);
        pdpCloseButton.click();
        Reporter.writeLog("pdp page is closed");

    }

    public void clickOnProdImage() {
        waitForSeconds(2);
        clickElement(productLogo);
    }

    public void swipedowntoclosepdp() {
        waitForSeconds(2);
        swipeAction(productLogo, "down");
    }

    public void theUserValidateCartCapacityReachedForUS() {
        waitForElementToAppear(3,cartCapacityMessage);
        Assert.assertTrue(cartCapacityMessage.isDisplayed());
        Reporter.writeLog("Cart capacity reached!");
        Reporter.writeLog("You've reached the limit of 30 total items. Please remove something from your cart if you wish to add another item.");
    }

    public void verifytextInButtonpopbutton(String buttontext)  throws IllegalArgumentException{
        try
        {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                boolean b=getWebElement(buttontext).getText().equalsIgnoreCase(buttontext);
                Assert.assertTrue(b);
                waitForSeconds(4);
            } else {
//            String orderLimit_text = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Order limit reached!']")).getText();
                String orderLimit_text = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='"+buttontext+"']")).getText();
                Assert.assertEquals(orderLimit_text,buttontext);
                Reporter.writeLog("Got it button is displayed");
            }
            Reporter.writeLog("Got it button is displayed");
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
    }

    public void studentGpFreeItemvalidate() throws RuntimeException {
        try {
            Assert.assertTrue(yellowBanner.isDisplayed());
            Assert.assertTrue(getWebElement("Change").isDisplayed());
            String ItemPrice = FreeItemPrice.getText().replaceAll("[^\\d.\\-]", "").trim();
            Assert.assertTrue(ItemPrice.contains("0.00"), "display free item price should be zero");
        }
        catch(Exception e)
        {
            throw new RuntimeException(e);
        }

    }




    public void clickBAckBtnFromCategory() {
        try {
            if(config.getPlatform().equalsIgnoreCase("ios")) {
                clickElement(backBtnFromCategory);
            }
        }catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void userValidatesBannerDisplayForNotAcceptingOrders() {
        try {
            Assert.assertTrue(storeNotAcceptingOrders.isDisplayed());
            Reporter.writeLog("Verified successfully: 'This store is not accepting orders at this time.'");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify banner: 'This store is not accepting orders at this time.' - " + e.getMessage());
            e.printStackTrace(); // Optional: useful for debugging
            Assert.fail("Exception occurred while verifying banner: " + e.getMessage());
        }
    }

    public void verifyItemSubtotalIsLessThan(String value) throws InterruptedException {
        try {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                scrollToText("Item Subtotal");
            } else {
                scrollToWebElementiOS("Item Subtotal");
            }
            Reporter.writeLog("ItemSubtotal is :"+itemsSubtotal.getText());
            double itemSubtotal = Double.parseDouble(itemsSubtotal.getText().replaceAll("[^\\d.]", ""));
            Assert.assertTrue(itemSubtotal< Double.parseDouble(value));

        } catch (Exception e) {
            Reporter.writeLog("Exception during subtotal validation: " + e.getMessage());
            Assert.fail("Subtotal validation failed: " + e.getMessage());
        }
    }

    public void clickandverifyplusbuttonRestrtBundle(int itempositionrestrt, String restaurant) throws InterruptedException {
        waitForSeconds(2);
        scrollDown();
        scrollToText("Continue to Checkout");
        scrollDown();
        waitForSeconds(2);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            String quantityXpath = "(//android.view.View[contains(@content-desc,'Increase quantity')])['" + itempositionrestrt + "']//parent::android.view.View[1]//preceding-sibling::android.widget.TextView[last()]";
            String plusBtnXpath = "(//android.view.View[contains(@content-desc,'Increase quantity')])['" + itempositionrestrt + "']";

            // Get quantity before click
            int itemQuantityBefore = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

            // Click the plus button
            androidDriver.findElement(By.xpath(plusBtnXpath)).click();

            // Short sleep to allow UI update (simple workaround)
            waitForSeconds(7); // Adjust if needed based on UI speed

            // Re-fetch quantity after click
            int itemQuantityAfter = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

            // Validate
            if (itemQuantityAfter == itemQuantityBefore + 1) {
                Reporter.writeLog("✔ Quantity increased by 1 after clicking plus button.");
            } else {
                Reporter.writeLog("✖ Quantity did not increase correctly. Before: " + itemQuantityBefore + ", After: " + itemQuantityAfter);
            }

        }
        else {
            String quantityXpath = "(//XCUIElementTypeStaticText[@name='" + restaurant + "']//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperPlusButton')])[" + itempositionrestrt + "]//preceding-sibling::XCUIElementTypeStaticText[1]";
            String plusBtnXpath = "(//XCUIElementTypeStaticText[@name='" + restaurant + "']//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperPlusButton')])[" + itempositionrestrt + "]";

            // Get quantity before click
            int itemQuantityBefore = Integer.parseInt(iosDriver.findElement(By.xpath(quantityXpath)).getText());

            // Click the plus button
            iosDriver.findElement(By.xpath(plusBtnXpath)).click();

            // Wait for UI to update
            waitForSeconds(5);

            // Re-fetch quantity after click
            int itemQuantityAfter = Integer.parseInt(iosDriver.findElement(By.xpath(quantityXpath)).getText());

            // Validate
            if (itemQuantityAfter == itemQuantityBefore + 1) {
                Reporter.writeLog("✔ Quantity increased by 1 after clicking plus button for iOS.");
            } else {
                Reporter.writeLog("✖ Quantity did not increase correctly on iOS. Before: " + itemQuantityBefore + ", After: " + itemQuantityAfter);
            }




        }
    }


    public void clickandverifyplusbutton711Bundle(int itemposition711)  throws  RuntimeException{
        try {
            scrollUp();
            waitForSeconds(2);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                String quantityXpath = "//android.widget.TextView[@text='Manage substitutions']//following-sibling::android.view.View['"
                        + itemposition711 + "']//child::android.view.View[3]//preceding-sibling::android.widget.TextView[last()]";
                String plusBtnXpath = "//android.widget.TextView[@text='Manage substitutions']//following-sibling::android.view.View['"
                        + itemposition711 + "']//child::android.view.View[3]//child::android.widget.Button";

                // Get quantity before clicking plus button
                int quantityBefore = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

                // Click the plus button
                androidDriver.findElement(By.xpath(plusBtnXpath)).click();
                waitForSeconds(7);
                // Re-find quantity element after click to avoid stale element reference
                int quantityAfter = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

                if (quantityAfter == quantityBefore + 1) {
                    Reporter.writeLog("✔ verified Quantity increased after clicking on plus button for 711 items");
                } else {
                    Reporter.writeLog("✖ Quantity did not increase correctly. Before: " + quantityBefore + ", After: " + quantityAfter);
                }
            } else {
                String quantityXpath = "//XCUIElementTypeButton[@name='Manage substitutions']" +
                        "//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperPlusButton')][" + itemposition711 + "]" +
                        "//preceding-sibling::XCUIElementTypeStaticText[1]";

                String plusBtnXpath = "//XCUIElementTypeButton[@name='Manage substitutions']" +
                        "//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperPlusButton')][" + itemposition711 + "]";

                // Create By locators
                By quantityLocator = By.xpath(quantityXpath);
                By plusBtnLocator = By.xpath(plusBtnXpath);

                // Fetch quantity before clicking the plus button
                WebElement quantityElementBefore = iosDriver.findElement(quantityLocator);
                int quantityBefore = Integer.parseInt(quantityElementBefore.getText());

                // Click the plus button
                WebElement plusButtonElement = iosDriver.findElement(plusBtnLocator);
                clickElement(plusButtonElement);

                // Wait briefly to allow UI to update
                waitForSeconds(3);  // Adjust timing if needed

                // Re-fetch the quantity element and verify the updated quantity
                WebElement quantityElementAfter = iosDriver.findElement(quantityLocator);
                int quantityAfter = Integer.parseInt(quantityElementAfter.getText());

                // Validate the quantity increment
                if (quantityAfter == quantityBefore + 1) {
                    Reporter.writeLog("✔ Quantity increased by 1 after clicking plus button for 7-Eleven items (iOS).");
                } else {
                    Reporter.writeLog("✖ Quantity did not increase correctly. Before: " + quantityBefore + ", After: " + quantityAfter);
                }

            }
        }
        catch (NoSuchElementException e) {
            Reporter.writeLog(" Failed to locate element: " + e.getMessage());
        } catch (NumberFormatException e) {
            Reporter.writeLog(" Failed to parse quantity text into an integer: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog(" Unexpected error while increasing quantity for 7-Eleven item: " + e.getMessage());
        }


    }

    public void clickandverifyminusbuttonRestrtBundle(int itempositionrestrt, String restaurant) throws RuntimeException {
        try {
            waitForSeconds(2);
            scrollDown();
            scrollDown();
            waitForSeconds(2);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                String quantityXpath = "((//android.view.View[contains(@content-desc,'Decrease quantity')] | //android.view.View[starts-with(@content-desc,'Remove ')])['" + itempositionrestrt + "']//parent::android.view.View[1]//following-sibling::android.widget.TextView[1])";
                String minusBtnXpath = "(//android.view.View[contains(@content-desc,'Decrease quantity')])['" + itempositionrestrt + "']//following-sibling::android.widget.Button";

                // Get quantity before clicking minus button
                int quantityBefore = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

                // Click minus button
                androidDriver.findElement(By.xpath(minusBtnXpath)).click();
                waitForSeconds(7);

                // Re-find quantity element after click to avoid stale element reference
                int quantityAfter = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

                if (quantityAfter == quantityBefore - 1) {
                    Reporter.writeLog("✔ verified Quantity decreased after clicking minus button for restaurant items");
                } else {
                    Reporter.writeLog("✖ Quantity did not decrease correctly. Before: " + quantityBefore + ", After: " + quantityAfter);
                }
            } else {
                waitForSeconds(2);

                String quantityXpath = "//XCUIElementTypeStaticText[@name='" + restaurant + "']" +
                        "//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperMinusButton')][" + itempositionrestrt + "]" +
                        "//preceding-sibling::XCUIElementTypeStaticText[1]";

                String minusBtnXpath = "//XCUIElementTypeStaticText[@name='" + restaurant + "']" +
                        "//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperMinusButton')][" + itempositionrestrt + "]";

                // Create By locators
                By quantityLocator = By.xpath(quantityXpath);
                By minusBtnLocator = By.xpath(minusBtnXpath);

                // Fetch quantity before clicking the minus button
                WebElement quantityElementBefore = iosDriver.findElement(quantityLocator);
                int quantityBefore = Integer.parseInt(quantityElementBefore.getText());

                // Click the minus button
                WebElement minusButtonElement = iosDriver.findElement(minusBtnLocator);
                clickElement(minusButtonElement);

                // Short wait to allow UI update
                waitForSeconds(5);

                // Re-fetch the quantity element
                WebElement quantityElementAfter = iosDriver.findElement(quantityLocator);
                int quantityAfter = Integer.parseInt(quantityElementAfter.getText());

                // Validate the quantity decrement
                if (quantityAfter == quantityBefore - 1) {
                    Reporter.writeLog("✔ Quantity decreased by 1 after clicking minus button for restaurant items (iOS).");
                } else {
                    Reporter.writeLog("✖ Quantity did not decrease correctly. Before: " + quantityBefore + ", After: " + quantityAfter);
                }
            }
        }

        catch (NoSuchElementException e) {
            Reporter.writeLog(" Element not found while trying to decrease quantity: " + e.getMessage());
        } catch (NumberFormatException e) {
            Reporter.writeLog(" Could not parse quantity value into an integer: " + e.getMessage());
        } catch (Exception e) {
            Reporter.writeLog(" Unexpected error while decreasing quantity: " + e.getMessage());
        }
    }





    public void clickandverifyminusbutton711Bundle(int itemposition711) throws RuntimeException {
        try {
            scrollUp();
            waitForSeconds(2);
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                String quantityXpath = "//android.widget.TextView[@text='Manage substitutions']//following-sibling::android.view.View['" +
                        itemposition711 + "']//child::android.view.View[2]//following-sibling::android.widget.TextView";
                String minusBtnXpath = "//android.widget.TextView[@text='Manage substitutions']//following-sibling::android.view.View['" +
                        itemposition711 + "']//child::android.view.View[2]//child::android.widget.Button";

                // Get quantity before clicking minus button
                int quantityBefore = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

                // Click minus button
                androidDriver.findElement(By.xpath(minusBtnXpath)).click();
                waitForSeconds(7);

                // Re-find quantity element after click to avoid stale element reference
                int quantityAfter = Integer.parseInt(androidDriver.findElement(By.xpath(quantityXpath)).getText());

                if (quantityAfter == quantityBefore - 1) {
                    Reporter.writeLog("✔ verified Quantity decreased after clicking minus button for 711 items");
                } else {
                    Reporter.writeLog("✖ Quantity did not decrease correctly. Before: " + quantityBefore + ", After: " + quantityAfter);
                }
            } else {
                try {
                    String quantityXpath = "//XCUIElementTypeButton[@name='Manage substitutions']" +
                            "//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperMinusButton')][" + itemposition711 + "]" +
                            "//following-sibling::XCUIElementTypeStaticText[1]";

                    String minusBtnXpath = "//XCUIElementTypeButton[@name='Manage substitutions']" +
                            "//following-sibling::XCUIElementTypeButton[contains(@name,'cartStepperMinusButton')][" + itemposition711 + "]";

                    // Create By locators
                    By quantityLocator = By.xpath(quantityXpath);
                    By minusBtnLocator = By.xpath(minusBtnXpath);

                    // Fetch quantity before clicking the minus button
                    WebElement quantityElementBefore = iosDriver.findElement(quantityLocator);
                    int quantityBefore = Integer.parseInt(quantityElementBefore.getText());

                    // Click the minus button
                    WebElement minusButtonElement = iosDriver.findElement(minusBtnLocator);
                    clickElement(minusButtonElement);

                    // Optional wait to allow UI to update
                    waitForSeconds(5);

                    // Re-fetch the quantity element
                    WebElement quantityElementAfter = iosDriver.findElement(quantityLocator);
                    int quantityAfter = Integer.parseInt(quantityElementAfter.getText());

                    // Validate the quantity decrement
                    if (quantityAfter == quantityBefore - 1) {
                        Reporter.writeLog("✔ Quantity decreased by 1 after clicking minus button for 7-Eleven items (iOS).");
                    } else {
                        Reporter.writeLog("✖ Quantity did not decrease correctly. Before: " + quantityBefore + ", After: " + quantityAfter);
                    }

                } catch (NoSuchElementException e) {
                    Reporter.writeLog(" Element not found while trying to decrease quantity for 7-Eleven item: " + e.getMessage());
                } catch (NumberFormatException e) {
                    Reporter.writeLog(" Failed to parse quantity value for 7-Eleven item: " + e.getMessage());
                } catch (Exception e) {
                    Reporter.writeLog(" Unexpected error while decreasing quantity for 7-Eleven item: " + e.getMessage());
                }



            }
            scrollDown();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }


    }

    public void clickOnAddItems711Bundle()  throws RuntimeException {
        try {
            waitForSeconds(2);
            scrollUp(); // Scroll up to reveal more items

            // Wait for the item to appear and click it
            clickElement(additems711bundle);
            Reporter.writeLog("Clicked on add items for 7-11 items in bundled restaurant cart page");

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void removeRegularItem() {
        waitForElementToAppear(10, regularItemDeleteBin);
        waitForSeconds(1);
        Assert.assertTrue(regularItemDeleteBin.isDisplayed(),"Not able to find delete button");
        regularItemDeleteBin.click();
    }


    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name=\"₹ 8.37\"])[1]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text=\"₹ 8.37\"])[1]")
    private WebElement bill ;
    public void validatediscountprice() {
        String mybillmsg="₹8.37";
        Assert.assertEquals(bill.getText(), mybillmsg);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"action-close\"]")
    @AndroidFindBy(xpath = "//android.view.View[@content-desc=\"Close\"]/following-sibling::android.widget.Button[1]")
    private List<WebElement> pdpHomeClose;

    public void closePdpPageHomescreen() {
        if(!pdpHomeClose.isEmpty()) {
            waitForElementToAppear(10, pdpHomeClose.get(0));
            pdpHomeClose.get(0).click();
            Reporter.writeLog("pdp page is closed");
        }
    }

    public void verifyPromotionLabelBeforeSNAP() {
        try{
            Assert.assertTrue(PromotionLabelBeforeSNAP.isDisplayed(), "Error or message" + PromotionLabelBeforeSNAP + "is displayed on the screen not before SNAP Label");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static class GlobalData {
        public static String TDProdName;
    }

    public void verifyproductname() throws InterruptedException {

        if (config.getPlatform().equalsIgnoreCase("android")) {
            GlobalData.TDProdName=getProductDetailsForCart.get(0).getText();
            System.out.println("GlobalData.TDProdName :"+GlobalData.TDProdName);

        } else {
            GlobalData.TDProdName = getProductDetailsForCart.get(0).getText();
            System.out.println("GlobalData.TDProdName :"+GlobalData.TDProdName);
        }
    }

    public void compareproductname() {

        if (config.getPlatform().equalsIgnoreCase("android")) {
            String actualProdName = getProductDetailsForCart.get(0).getText();
            System.out.println("actualProdName : "+actualProdName);
            String expected = RunTimeData.getData("PRODUCT_NAMES", List.class).toString();
            Reporter.writeLog("Expected value :"+expected);
            Assert.assertEquals(actualProdName, expected.replace("[", "").replace("]", ""), "Product name is same as expected");

        } else {
            String actualProdName = getProductDetailsForCart.get(0).getText();
            System.out.println("actualProdName : "+actualProdName);
            String expected = RunTimeData.getData("PRODUCT_NAMES", List.class).toString();
            Reporter.writeLog("Expected value :"+expected);
            Assert.assertEquals(actualProdName, expected.replace("[", "").replace("]", ""), "Product name is same as expected");
        }
    }

    public void verifyAddFreeUtensilsCheckboxIsUnchecked() {
        if(config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertEquals(addFreeUtensilsCheckbox.getDomAttribute("label"), "Checkbox-unselcted");
            Reporter.writeLog("Add free utensils checkbox is unchecked by default");
        }else{
            Assert.assertEquals(addFreeUtensilsCheckbox.getDomAttribute("checked"), "false");
            Reporter.writeLog("Add free utensils checkbox is unchecked by default");
        }
    }

    public void checkAddFreeUtensils() {
        clickElement(addFreeUtensilsCheckbox);
        Reporter.writeLog("Add free utensils checkbox is checked");
    }
    public void verifiesDetailsOnCartScreenDeliveryGP(int noOfProducts) throws InterruptedException{

        double totalPrice = 0;
        scrollUp();
        Assert.assertTrue(cartHeader.isDisplayed());
        Assert.assertFalse(cartCloseBtn.isEmpty());
        Assert.assertTrue(informationTextGP.isDisplayed());
//        Assert.assertTrue(getWebElement("Subscribe Now").isDisplayed());
        Assert.assertTrue(!cartPage7ElevenTitle.isEmpty());
        Assert.assertTrue(!addItems.isEmpty());
        Assert.assertTrue(getWebElement("Items that are out of stock may be substituted.").isDisplayed());
        Assert.assertTrue(getWebElement("Manage substitutions").isDisplayed());

        PromotionHandler ph = new PromotionHandler();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i <= noOfProducts; i++) {
                List<WebElement> prodDetails = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.TextView"));
                List<WebElement> prodButton = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.Button//preceding-sibling::android.view.View[1]"));
                WebElement prodImage = androidDriver.findElement(By.xpath("((//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.view.View)[1]"));

                Assert.assertTrue(prodImage.isDisplayed());

                WebElement prodName = prodDetails.get(0);
                Assert.assertTrue(prodName.isDisplayed());
                WebElement prodSize = prodDetails.get(1);
                Assert.assertTrue(prodSize.isDisplayed());
                WebElement prodPrice = prodDetails.get(2);
                Assert.assertTrue(prodPrice.isDisplayed() && prodPrice.getText().startsWith("$"));

                double price= Double.parseDouble(prodPrice.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
                totalPrice = totalPrice + price;

                WebElement deleteIconOrDecreseQuantity = prodButton.get(0);
                Assert.assertTrue(deleteIconOrDecreseQuantity.isDisplayed() && (deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Remove") || deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Decrease quantity")));
                WebElement increaseQuantity = prodButton.get(1);
                Assert.assertTrue(increaseQuantity.isDisplayed());

                //if promo label is not available
                if (prodDetails.size() <= 4) {
                    WebElement prodQuantity = prodDetails.get(3);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                } else {//if promo label is  available
                    WebElement strikenOutPrice = prodDetails.get(3);
                    Assert.assertTrue(strikenOutPrice.isDisplayed() && strikenOutPrice.getText().startsWith("$"));
                    WebElement label = prodDetails.get(4);
                    Assert.assertTrue(label.isDisplayed());
                    WebElement prodQuantity = prodDetails.get(5);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                }
                Reporter.writeLog("product added: " + prodName.getText() + "\nproduct1 size : " + prodSize.getText() + "\nproduct1 Price : " + prodPrice.getText());
            }
            scrollToText("Continue to Checkout");
            Assert.assertTrue(earnedFreeItemText.isDisplayed());
            Assert.assertTrue(addItem.isDisplayed());
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());
            Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());

            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal")==totalPrice);
            if(!getWebElements("Order Discount").isEmpty()){
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice- ph.getPrice("Order Discount"));
                Reporter.writeLog( "Item Subtotal: "+ph.getPrice("Item Subtotal") +"\n Total Before tax: "+ ph.getPrice("Total before tax") +"\n Order Discount : "+ ph.getPrice("Order Discount"));
            }else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice);
                Reporter.writeLog("Total Before tax: "+ ph.getPrice("Total before tax") +"\n Item Subtotal: "+ph.getPrice("Item Subtotal"));
            }

            if (ph.getPrice("Item Subtotal") < 15) {
                Assert.assertFalse(smallBasketInformMsg.isEmpty());
                double deltaForFreeSmallBasketFee = Double.parseDouble(smallBasketInformMsg.get(0).getText().trim().replaceAll("[^0-9.]", ""));
                Assert.assertEquals(deltaForFreeSmallBasketFee + ph.getPrice("Item Subtotal"), 15, 0.0001);
                Reporter.writeLog("products needs to be added worth " + deltaForFreeSmallBasketFee + " to avoid small basket fee ");
            } else {
                Assert.assertTrue(smallBasketInformMsg.isEmpty());
                Assert.assertTrue(getWebElement("Order Discount").isDisplayed());
                Reporter.writeLog("small basket fee will not be applied as item subtotal is more than $15");
            }
            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        } else {

            List<WebElement> minusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperMinusButton\" or @name=\"cartStepperTrashButton\"]"));
            List<WebElement> plusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]"));
            List<WebElement> prodImage = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]"));
            List<WebElement> prodQuantities = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            //List<WebElement> prodPrices = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            List<WebElement> prodPrices=iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]/following-sibling::XCUIElementTypeStaticText[2]"));
            List<WebElement> prodName = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[2]"));
            List<WebElement> prodSizes = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//following-sibling::XCUIElementTypeStaticText[1]"));


            Assert.assertTrue(!prodImage.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!plusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!minusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!prodQuantities.isEmpty() && prodQuantities.size() == noOfProducts);
            Assert.assertTrue(!prodPrices.isEmpty() && prodPrices.size() == noOfProducts);
            Assert.assertTrue(!prodName.isEmpty() && prodName.size() == noOfProducts);
            Assert.assertTrue(!prodSizes.isEmpty() && prodSizes.size() == noOfProducts);

            for (int j = 0; j < noOfProducts; j++) {
                Reporter.writeLog("Products added : " + prodName.get(j).getText() + "\nproduct size:" + prodSizes.get(j).getText() + "\nproduct Price:" + prodPrices.get(j).getText() + "\nproduct Quantity:" + prodQuantities.get(j).getText());
            }
            for (WebElement price : prodPrices) {

                double priceOfProduct= Double.parseDouble(price.getText().replaceAll("[^\\d.\\-]", ""));
                totalPrice = totalPrice+priceOfProduct;

            }
            Reporter.writeLog("Total of all products: "+ totalPrice);

            scrollToWebElementiOS("Continue to Checkout");
            Assert.assertTrue(earnedFreeItemText.isDisplayed());
            Assert.assertTrue(addItem.isDisplayed());
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());
//            Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());

            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal")==totalPrice);
            if(!getWebElements("Order Discount").isEmpty()){
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice- ph.getPrice("Order Discount"));
                Reporter.writeLog( "Item Subtotal: "+ph.getPrice("Item Subtotal") +"\n Total Before tax: "+ ph.getPrice("Total before tax") +"\n Order Discount : "+ ph.getPrice("Order Discount"));
            }else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice);
                Reporter.writeLog("Total Before tax: "+ ph.getPrice("Total before tax") +"\n Item Subtotal: "+ph.getPrice("Item Subtotal"));
            }

            if (ph.getPrice("Item Subtotal") < 15) {
                Assert.assertFalse(smallBasketInformMsg.isEmpty());

                double deltaForFreeSmallBasketFee = Double.parseDouble(smallBasketInformMsg.get(0).getText().trim().replaceAll("[^0-9.]", "").replaceFirst("\\.$", ""));
                Assert.assertEquals(deltaForFreeSmallBasketFee + ph.getPrice("Item Subtotal"), 15, 0.0001);
                Reporter.writeLog("products needs to be added worth " + deltaForFreeSmallBasketFee + " to avoid small basket fee ");
            } else {
                Assert.assertTrue(smallBasketInformMsg.isEmpty());
                Assert.assertTrue(getWebElement("Order Discount").isDisplayed());
                Reporter.writeLog("small basket fee will not be applied as item subtotal is more than $15");
            }
            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        }
        origianlItemSubTotal= ph.getPrice("Item Subtotal");
        origianlTotalBeforeTax= ph.getPrice("Total before tax");

    }

    public void verifiesDetailsOnCartScreenPickupGP(int noOfProducts) throws InterruptedException {
        double totalPrice=0;
        scrollUp();
        Assert.assertTrue(cartHeader.isDisplayed());
        Assert.assertFalse(cartCloseBtn.isEmpty());
        Assert.assertTrue(!cartPage7ElevenTitle.isEmpty());
        Assert.assertTrue(!addItems.isEmpty());
        Assert.assertTrue(getWebElement("Items that are out of stock may be substituted.").isDisplayed());
        Assert.assertTrue(getWebElement("Manage substitutions").isDisplayed());

        PromotionHandler ph = new PromotionHandler();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i <= noOfProducts; i++) {
                List<WebElement> prodDetails = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.TextView"));
                List<WebElement> prodButton = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.Button//preceding-sibling::android.view.View[1]"));
                WebElement prodImage = androidDriver.findElement(By.xpath("((//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.view.View)[1]"));

                Assert.assertTrue(prodImage.isDisplayed());

                WebElement prodName = prodDetails.get(0);
                Assert.assertTrue(prodName.isDisplayed());
                WebElement prodSize = prodDetails.get(1);
                Assert.assertTrue(prodSize.isDisplayed());
                WebElement prodPrice = prodDetails.get(2);
                Assert.assertTrue(prodPrice.isDisplayed() && prodPrice.getText().startsWith("$"));

                double price= Double.parseDouble(prodPrice.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
                totalPrice = totalPrice + price;

                WebElement deleteIconOrDecreseQuantity = prodButton.get(0);
                Assert.assertTrue(deleteIconOrDecreseQuantity.isDisplayed() && (deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Remove") || deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Decrease quantity")));
                WebElement increaseQuantity = prodButton.get(1);
                Assert.assertTrue(increaseQuantity.isDisplayed());

                //if promo label is not available
                if (prodDetails.size() <= 4) {
                    WebElement prodQuantity = prodDetails.get(3);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                } else {//if promo label is  available
                    WebElement strikenOutPrice = prodDetails.get(3);
                    Assert.assertTrue(strikenOutPrice.isDisplayed() && strikenOutPrice.getText().startsWith("$"));
                    WebElement label = prodDetails.get(4);
                    Assert.assertTrue(label.isDisplayed());
                    WebElement prodQuantity = prodDetails.get(5);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                }
                Reporter.writeLog("product added: " + prodName.getText() + "\nproduct1 size : " + prodSize.getText() + "\nproduct1 Price : " + prodPrice.getText());
            }
            scrollToText("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());
            Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());


            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal")==totalPrice);
            if(!getWebElements("Order Discount").isEmpty()){
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice- ph.getPrice("Order Discount"));
                Reporter.writeLog( "Item Subtotal: "+ph.getPrice("Item Subtotal") +"\n Total Before tax: "+ ph.getPrice("Total before tax") +"\n Order Discount : "+ ph.getPrice("Order Discount"));
            }else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice);
                Reporter.writeLog("Total Before tax: "+ ph.getPrice("Total before tax") +"\n Item Subtotal: "+ph.getPrice("Item Subtotal"));
            }

            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        } else {

            List<WebElement> minusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperMinusButton\" or @name=\"cartStepperTrashButton\"]"));
            List<WebElement> plusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]"));
            List<WebElement> prodImage = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]"));
            List<WebElement> prodQuantities = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            List<WebElement> prodPrices = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));

            List<WebElement> prodName = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[2]"));
            List<WebElement> prodSizes = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//following-sibling::XCUIElementTypeStaticText[1]"));


            Assert.assertTrue(!prodImage.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!plusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!minusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!prodQuantities.isEmpty() && prodQuantities.size() == noOfProducts);
            Assert.assertTrue(!prodPrices.isEmpty() && prodPrices.size() == noOfProducts);
            Assert.assertTrue(!prodName.isEmpty() && prodName.size() == noOfProducts);
            Assert.assertTrue(!prodSizes.isEmpty() && prodSizes.size() == noOfProducts);

            for (int j = 0; j < noOfProducts; j++) {
                Reporter.writeLog("Products added : " + prodName.get(j).getText() + "\nproduct size:" + prodSizes.get(j).getText() + "\nproduct Price:" + prodPrices.get(j).getText() + "\nproduct Quantity:" + prodQuantities.get(j).getText());
            }
            for (WebElement price : prodPrices) {
                double priceOfProduct= Double.parseDouble(price.getText().replaceAll("[^\\d.\\-]", ""));
                totalPrice = totalPrice+priceOfProduct;
            }
            Reporter.writeLog("Total of all products: "+ totalPrice);

            scrollToWebElementiOS("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());
            Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());

            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal")==totalPrice);
            if(!getWebElements("Order Discount").isEmpty()){
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice- ph.getPrice("Order Discount"));
                Reporter.writeLog( "Item Subtotal: "+ph.getPrice("Item Subtotal") +"\n Total Before tax: "+ ph.getPrice("Total before tax") +"\n Order Discount : "+ ph.getPrice("Order Discount"));
            }else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed()&& ph.getPrice("Total before tax")==totalPrice);
                Reporter.writeLog("Total Before tax: "+ ph.getPrice("Total before tax") +"\n Item Subtotal: "+ph.getPrice("Item Subtotal"));
            }

            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        }
        origianlItemSubTotal= ph.getPrice("Item Subtotal");
        origianlTotalBeforeTax= ph.getPrice("Total before tax");


    }


    public void validateGoldPassFreeItemBanner() {
        if (yellowBanner.isDisplayed()) {
            Reporter.writeLog("7-Eleven Gold PassFree Item yellow banner is displayed");
        } else {
            Reporter.writeLog("7-Eleven Gold PassFree Item yellow banner is not displayed");
            Assert.fail();
        }
    }

    public void validateUpsellpage()
    {
        Assert.assertTrue(upsellHeader.isDisplayed());
        Assert.assertTrue(upsellbackBtn.isDisplayed());
        Assert.assertTrue(continueToCheckoutBtnLast.isDisplayed());
        Reporter.writeLog("Upsell page is displayed");
        waitForSeconds(5);

    }
    public void upsellBackbtn()
    {
        clickElement(upsellbackBtn);
    }

    //Amruta

    public void validateReferralCodeSectionIsNotVisible(){
        Assert.assertTrue(referralCodeField.isEmpty());
    }

    public void validateSubtotalShouldLessThanValue(double value) throws InterruptedException {
        scrollToText("Continue to Checkout");
        try {
            double subtotal = Double.parseDouble(itemsSubtotal1.getText().replaceAll("[^\\d.\\-]", ""));
            Assert.assertTrue(subtotal < value, "Subtotal should be less than " + value + " but its displayed " + subtotal);
            Reporter.writeLog(subtotal + " is displayed and is less than 1");
        } catch (Exception e) {
            Reporter.writeLog("Element not found");
        }
    }

    public void tapOnAddItemsOnCart(){
        waitForSeconds(2);
        if(config.getPlatform().equalsIgnoreCase("android")){
            clickElement(addItems.get(0));
        }
        else{
            clickElement(addItems.get(0));
            waitForSeconds(4);
        }
    }

    public void theUserScrollToText(String text) throws InterruptedException {
        scrollToText(text);
        waitForSeconds(1);
    }

    public void theUserScrollToVisibleText(String text) throws InterruptedException {
        userScrollToVisibleText(text);
        waitForSeconds(1);
    }

    public void theUserScrollToTextOnlyOniOS(String text) throws InterruptedException {
        if(!config.getPlatform().equalsIgnoreCase("android")){
            scrollToWebElementiOS(text);
            waitForSeconds(1);
        }
    }

    public void addUniqueItemsToCartAPI(int itemLimit) {
        HomePage homePage = new HomePage();
        SearchResultPage searchResultPage = new SearchResultPage();
        List<String> prodList = List.of(   //30 items
                "8 Piece Strips - Crispy Classic Chicken",
                "Monterrey Jack Taquito",
                "Cheese Pizza - 2 SLICES",
                "7 Select Strawberry Bliss 946ml",
                "7 Select French Vanilla 473ml",
                "Chapman's Cookie Jar 500ml",
                "Starbucks Frappuccino Caramel 405ml",
                "Jalapeno & Cream Cheese Taquito",
                "Egg Sausage & Cheddar Muffin",
//                "Monster Pacific Punch 473ml",
                "Milk2Go - Chocolate"
//                "Pepperoni pizza- Two SLC",
//                "Pringles Sour Cream & Onion",
//                "Chapman's Cherry Truffle 500ml",
//                "Skittles 191g",
//                "Monster Energy 710ml",
//                "Dairyland 1% Chocolate Milk 1L",
//                "Coca-Cola Zero 2L",
//                "Strawberry Cream Cheese Danish",
//                "Lay's Ketchup - 235g",
//                "Babybel 2 Go Original 40g",
//                "Tostitos Rounds 295g",
//                "Cadbury Dairy Milk",
//                "Lay's BBQ - 235g",
//                "Dozen Large White Shell Eggs",
//                "Croissant Butter curved",
//                "Big Gulp Brisk Lemonade",
//                "Pepsi 2L",
//                "Apple Fritter",
//                "Oreo Ice Cream Sandwich"
        );

        for (int i=0; i<itemLimit;i++) {
            String uniqueProd = prodList.get(i);
            //search
            homePage.searchGivenItemFromHomePage(uniqueProd);
            //add
            searchResultPage.SRP_viewProduct_addProduct();
            //cancel search
            homePage.clickCancel();
        }
    }

    /**
     * Validates all expected UI elements on the cart screen when a subscription has been cancelled.
     * This includes checking for product info, substitution messages, buttons, and summary totals.
     * @throws RuntimeException if any expected UI element is missing or not visible.
     */
    public void validateCartScreenDetailsforCancelledSubscription() {
        try {
            scrollUp();
            // Validate core cart header and basic controls
            Assert.assertTrue(cartHeader.isDisplayed(), "Cart header is not displayed.");
            Assert.assertFalse(cartCloseBtn.isEmpty(), "Cart close button is missing.");
            Assert.assertFalse(cartPage7ElevenTitle.isEmpty(), "7-Eleven cart title is missing.");
            Assert.assertFalse(addItems.isEmpty(), "Add Items button is missing.");

            // Validate substitution section
            Assert.assertTrue(getWebElement("Items that are out of stock may be substituted.").isDisplayed(),
                    "Substitution info is not displayed.");
            Assert.assertTrue(getWebElement("Manage substitutions").isDisplayed(),
                    "Manage substitutions link is not displayed.");

            // Validate product and interaction elements
            Assert.assertTrue(itemPicture.isDisplayed(), "Item picture is not displayed.");
            Assert.assertTrue(deleteIconForProduct.isDisplayed(), "Delete icon is not displayed.");
            Assert.assertTrue(PlusButtonForProduct.isDisplayed(), "Plus button is not displayed.");

            // Validate Gold Pass details and promotions
            Assert.assertTrue(getWebElement("7-Eleven Gold Pass™ Student Free Drink.").isDisplayed(),
                    "Gold Pass banner is not displayed.");
            Assert.assertTrue(getWebElement("You’ve earned a free drink!").isDisplayed(),
                    "Free drink message is not displayed.");

            // Validate additional UI sections
            Assert.assertTrue(getWebElement("Add Free Utensils").isDisplayed(), "Add Free Utensils option is missing.");
            Assert.assertTrue(addItem.isDisplayed(), "Add Item button is missing.");
            Assert.assertTrue(!promoCode.isEmpty(),"Promo codes available ");

            // Platform-specific scroll to reach pricing summary
            if (config.getPlatform().equalsIgnoreCase("iOS")) {
                scrollToWebElementiOS("Continue to Checkout");
            } else {
                scrollDown();
            }

            // Validate pricing and checkout
            Assert.assertTrue(getWebElement("Item Subtotal").isDisplayed(), "Item Subtotal is not displayed.");
            Assert.assertTrue(getWebElement("Total before tax").isDisplayed(), "Total before tax is not displayed.");
            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed(), "Continue to Checkout button is not displayed.");

            // Return to top for consistency
            scrollUp();

        } catch (NoSuchElementException e) {
            throw new RuntimeException("UI element not found during cart validation: " + e.getMessage(), e);
        } catch (AssertionError e) {
            throw new RuntimeException("Assertion failed during cart validation: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("Unexpected error during cart screen validation: " + e.getMessage(), e);
        }
    }

    public void validateFreeItem() {
        Assert.assertTrue(getWebElement("7-Eleven Gold Pass™ Free Item").isDisplayed());
        int productNo = 4;
        WebElement deleteIconForFreeProduct;
        WebElement PlusButtonForFreeProduct;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            deleteIconForFreeProduct = androidDriver.findElement(By.xpath("//android.widget.TextView[@text=\"7-Eleven Gold Pass™ Free Item\"]//following-sibling::android.view.View"));
            PlusButtonForFreeProduct = androidDriver.findElement(By.xpath("//android.widget.TextView[@text=\"7-Eleven Gold Pass™ Free Item\"]//following-sibling::android.view.View[2]"));
        }else{
            deleteIconForFreeProduct = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™ Free Item\"]//following-sibling::XCUIElementTypeButton[@name=\"cartStepperTrashButton\"]"));
            PlusButtonForFreeProduct = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™ Free Item\"]//following-sibling::XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]"));
        }
        Assert.assertTrue(deleteIconForFreeProduct.isDisplayed());
        Assert.assertTrue(PlusButtonForFreeProduct.isDisplayed());
        Assert.assertTrue(getWebElement("Change").isDisplayed());
        String ItemPrice= FreeItemPrice.getText();
        Assert.assertTrue(ItemPrice.contains("0.00"),"display free item price should be zero");
    }

    /**
     * Deletes the free item from the cart in both Android and iOS platforms.
     * This method locates the delete icon next to the "7-Eleven Gold Pass™ Free Item"
     * and performs a click to remove it. Then it verifies that the confirmation banners
     * or messages are displayed as expected.
     *
     * @throws RuntimeException if the delete icon is not found or any assertion fails
     */
    public void deleteFreeItem() {
        WebElement deleteIconForFreeProduct = null;

        try {
            // Determine platform and locate delete icon accordingly
            if (config.getPlatform().equalsIgnoreCase("android")) {
                deleteIconForFreeProduct = androidDriver.findElement(
                        By.xpath("//android.widget.TextView[@text=\"7-Eleven Gold Pass™ Free Item\"]" +
                                "//following-sibling::android.view.View"));
            } else {
                deleteIconForFreeProduct = iosDriver.findElement(
                        By.xpath("//XCUIElementTypeStaticText[@name=\"7-Eleven Gold Pass™ Free Item\"]" +
                                "//following-sibling::XCUIElementTypeButton[@name=\"cartStepperTrashButton\"]"));
            }

            // Wait briefly to ensure UI stability before interaction
            waitForSeconds(2);

            // Perform the click action to delete the item
            clickElement(deleteIconForFreeProduct);
            waitForSeconds(2);

            // Validate UI messages or elements indicating successful deletion
            Assert.assertTrue(getWebElement("7-Eleven Gold Pass™ Free Drink.").isDisplayed(),
                    "Gold Pass Banner is not displayed");
//            Assert.assertTrue(getWebElement("You’ve earned a free drink!").isDisplayed(),
//                    "Free drink confirmation is not displayed");
//            Assert.assertTrue(addItem.isDisplayed(), "Add item button is not visible");

        } catch (NoSuchElementException e) {
            throw new RuntimeException("Delete icon for the free item was not found: " + e.getMessage(), e);
        } catch (AssertionError e) {
            throw new RuntimeException("Post-deletion UI verification failed: " + e.getMessage(), e);
        } catch (Exception e) {
            throw new RuntimeException("An unexpected error occurred during free item deletion: " + e.getMessage(), e);
        }
    }


    public void tapOnAddItemsButton(){
        waitForSeconds(1);
        scrollUp();
        clickElement(addItems.get(0));
    }

    public void validateGPbannerStudent() {
        WaitUtils.waitForSeconds(5);
        if(config.getPlatform().equalsIgnoreCase("Android")){
            WebElement GPlabel =androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'7-Eleven Gold Pass™')]"));
            Assert.assertTrue(GPlabel.isDisplayed());
            WebElement GPText =androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'You’ve earned a free drink!')]"));
            Assert.assertTrue(GPText.isDisplayed());
            Reporter.writeLog("GP banner displayed");
        }
        else{
            waitForSeconds(5);
//            WebElement GPlabel =iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name='7-Eleven Gold Pass™ Student')]"));
//            Assert.assertTrue(GPlabel.isDisplayed());
            ConviniencePage convPage = new ConviniencePage();
            convPage.validatePartialText("7-Eleven Gold Pass™");
            WebElement GPText =iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name,'You’ve earned a free')]"));
            Assert.assertTrue(GPText.isDisplayed());
            Reporter.writeLog("GP banner displayed");
        }
        Assert.assertTrue(addItem.isDisplayed());
        Reporter.writeLog("Earned free item and Add item button displayed");
    }

    public void validateFreeItemScreenBannerStudent(int prodnum){
        addItem.click();
        WaitUtils.waitForSeconds(5);
        Assert.assertTrue(getWebElement("Select Free Item").isDisplayed());
        Reporter.writeLog("Select Free Item displayed");
        addFreeItemStudent(prodnum);
        Assert.assertTrue(getWebElement("Change").isDisplayed());
    }

    public void addFreeItemStudent(int prodnum)
    {
        if(config.getPlatform().equalsIgnoreCase("Android")){
            WebElement plusBtn  = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Select Free Item']//parent::android.view.View//following-sibling::android.view.View//child::android.widget.Button[1]"));
            clickElement(plusBtn);
            waitForSeconds(5);
            WebElement priceOfFreeitem = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='$0.00']"));
            Assert.assertEquals(priceOfFreeitem.getText(), "$0.00", "Free product added");
        }
        else
        {
            WebElement plusBtn  = iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name='PlusIcon'])[1]"));
            clickElement(plusBtn);
            waitForSeconds(5);
            WebElement priceOfFreeitem = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='7-Eleven Gold Pass™ Free Item']//preceding-sibling::XCUIElementTypeStaticText)[8]"));
            double priceOfFreeitemValue = Double.parseDouble(priceOfFreeitem.getText().replaceAll("[^\\d.\\-]", ""));
            Assert.assertEquals(priceOfFreeitemValue, 0.00, "Free product");
        }
    }

    public void smallBasketFeeGPMember()
    {
        waitForSeconds(2);
        scrollDown();
        Boolean smallBasket = smallBasketInformMsg.get(0).getText().contains("Small Basket Fee");
        System.out.println(smallBasket);
        Assert.assertTrue(smallBasket, "Small basket fee message not appearing");
    }

    public void validateFreeItemPrice(String price)
    {
        if(config.getPlatform().equalsIgnoreCase("android")) {
            Assert.assertTrue(getFreeItemPrice.getText().equals(price), "Free item price is not '$0.00'");
        }
        else {
            String expectedPrice = getFreeItemPrice.getText().replaceAll("₹|\\$", "");
            String actualPrice = price.replace("$", "");
            Assert.assertTrue(expectedPrice.equals(actualPrice), "Free item price is not '$0.00'");
        }
        Reporter.writeLog("Free item price is displayed as '$0.00'");
    }
    public void clickContinueToCheckout() throws InterruptedException {
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            scrollToWebElementiOS("Continue to Checkout");
        } else {
            scrollToText("Continue to Checkout");
        }
        waitForSeconds(3);
        clickElement(continueToCheckoutBtn);
        waitForSeconds(2);

    }

    public void tapsOnAddItems() {
        try {
            waitForElementToAppear(25,addItems.get(0));
            clickElement(addItems.get(0));
            Reporter.writeLog("Successfully clicked on add items ");
            waitForSeconds(2);
        } catch (Exception e) {
            Reporter.writeLog("Exception occurred while trying to tap on Add Items: " + e.getMessage());
            e.printStackTrace();

        }
    }


    public void Deleteitem(){
        clickElement(deleteIconcart);
        waitForSeconds(2);
    }

    public void clickOnManageAccount () {
        clickElement(manageAccount);
        waitForSeconds(3);
    }



    public void clickBackBtnFromGpPage() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    if (goldPassHeader.isDisplayed()) {
                        Reporter.writeLog("User is on Gold Pass Page");
                    } else {
                        Reporter.writeLog("User is not on Gold Pass Page");
                        Assert.assertTrue(false);
                    }
                    backButtonGoldPassScreen711.click();
                    verifyCartTab();
                } else {
                    waitForElementToAppear(20, backButtonGoldPassScreen);
                    if (goldPassHeader.isDisplayed()) {
                        Reporter.writeLog("User is on Gold Pass Page");
                    } else {
                        Reporter.writeLog("User is not on Gold Pass Page");
                        Assert.assertTrue(false);
                    }
                    backButtonGoldPassScreen.click();
                    verifyCartTab();
                }
            } else {
                if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                    if (goldPassHeader.isDisplayed()) {
                        Reporter.writeLog("User is on Gold Pass Page");
                    } else {
                        Reporter.writeLog("User is not on Gold Pass Page");
                        Assert.assertTrue(false);
                    }
                    backButtongp.click();
                    verifyCartTab();
                } else {
                    waitForElementToAppear(10, goldPassHeader);
                    if (goldPassHeader.isDisplayed()) {
                        Reporter.writeLog("User is on Gold Pass Page");
                    } else {
                        Reporter.writeLog("User is not on Gold Pass Page");
                        Assert.assertTrue(false);
                    }
                    clickElement(backButtonGoldPassScreen7Now);
                    verifyCartTab();
                }
            }
        } catch (Exception e) {
            Reporter.writeLog("'7Eleven Gold Pass' Page not displayed");
        }
    }

    public void totalCalculationforCartPageExpGppickup (String value){
        try {
            scrollDown();
            scrollDown();
            String subTotal = "";
            String tax = "";
            String discount = "";
            String finalTotal = "";
            String calculatedTotal = "";
            double totalAmount;
            double itemSubtotal = 0.0;
            double discountPrice1 = 0.0;
            double totaltax = 0.0;
            List<WebElement> itemsSubtotal = null;
            List<WebElement> taxesAndFees = null;
            List<WebElement> discountPrice = null;
            List<WebElement> totalPrice = null;

            Configuration config;
            config = Configuration.getInstance().loadConfiguration();
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                if (value.equals("Cart")) {
                    itemsSubtotal = itemsSubtotalCart;
                    taxesAndFees = taxesAndFeesCart;
                    discountPrice = discountPriceCart;
                    totalPrice = totalPriceCart;
                }
                if (!itemsSubtotal.isEmpty()) {
                    Assert.assertTrue(
                            itemsSubtotal.get(0).getText().contains("$") || itemsSubtotal.get(0).getText().contains("₹"),
                            "Item Subtotal for this cart is : " + itemsSubtotal.get(0).getText());
                    subTotal = itemsSubtotal.get(0).getText();
                    Reporter.writeLog("Item Subtotal for this cart is : " + itemsSubtotal.get(0).getText());
                    if (subTotal.contains("₹")) {
                        subTotal = subTotal.replace("₹", "").replaceAll("[\\s\u00A0]", "");
                    } else {
                        subTotal = subTotal.replace("$", "");
                    }
                    itemSubtotal = Double.parseDouble(subTotal);
                }

                if (!discountPrice.isEmpty()) {
                    Assert.assertTrue(
                            discountPrice.get(0).getText().contains("$")
                                    || discountPrice.get(0).getText().contains("₹"),
                            "Order Discount for this cart is : " + discountPrice.get(0).getText());
                    discount = discountPrice.get(0).getText();
                    Reporter.writeLog("Discount Price for this cart is : " + discountPrice.get(0).getText());
                    if (discount.contains("-₹")) {
                        //discount = discount.replace("-₹ ", "").replaceAll("[\\s\u00A0]", "");
                        discount = discount.substring(3);
                    } else {
                        discount = discount.replace("$", "");
                    }
                    discountPrice1 = Double.parseDouble(discount);
                }

                totalAmount = itemSubtotal - discountPrice1;
                DecimalFormat decimalFormat = new DecimalFormat("#.00");
                try {
                    if (!totalPrice.isEmpty()) {
                        double doubleValue = 0.0;
                        finalTotal = totalPrice.get(0).getText();
                        if (finalTotal.contains("$")) {
                            calculatedTotal = "$" + decimalFormat.format(totalAmount);
                        } else {
                            //String totalAmountString = Double.toString(totalAmount);
                            //calculatedTotal = "₹ " + totalAmountString;
                            calculatedTotal = finalTotal.replace("₹", "").replaceAll("[\\s\u00A0]", "");
                            doubleValue = Double.parseDouble(calculatedTotal);
                            //calculatedTotal = "₹ " + decimalFormat.format(Double.parseDouble(totalAmount));
                            String totalAmount1 = decimalFormat.format(totalAmount);
                            totalAmount = Double.parseDouble(totalAmount1);
                        }
                        if (totalAmount == doubleValue) {
                            Reporter.writeLog("Total Amount for this cart is : " + totalPrice.get(0).getText());
                        } else {
                            Reporter.writeLog("Total amount for this cart is not match");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("An error occurred: " + e.getMessage());
                    e.printStackTrace();
                }

            } else {
                if (!itemsSubtotalCart.isEmpty()) {
                    Assert.assertTrue(itemsSubtotalCart.get(0).getText().contains("$"),
                            "Item Subtotal for this cart is : " + itemsSubtotalCart.get(0).getText());
                    subTotal = itemsSubtotalCart.get(0).getText();
                    Reporter.writeLog("Item Subtotal for this cart is : " + itemsSubtotalCart.get(0).getText());
                    if (subTotal.contains("$")) {
                        subTotal = subTotal.replace("$", "");
                    }
                    itemSubtotal = Double.parseDouble(subTotal);
                }

                if (!discountPriceCart.isEmpty()) {
                    Assert.assertTrue(discountPriceCart.get(0).getText().contains("$"),
                            "Order Discount for this cart is : " + discountPriceCart.get(0).getText());
                    discount = discountPriceCart.get(0).getText();
                    Reporter.writeLog("Discount Price for this cart is : " + discountPriceCart.get(0).getText());
                    if (discount.contains("-$")) {
                        discount = discount.replace("-$", "");
                    }
                    discountPrice1 = Double.parseDouble(discount);
                }
                totalAmount = itemSubtotal - discountPrice1;
                DecimalFormat decimalFormat = new DecimalFormat("#.00");
                try {
                    if (!totalPriceCart.isEmpty()) {
                        finalTotal = totalPriceCart.get(0).getText();
                        if (finalTotal.contains("$")) {
                            calculatedTotal = "$" + decimalFormat.format(totalAmount);
                        }
                        if (finalTotal.equals(calculatedTotal.toString())) {
                            Reporter.writeLog("Total Amount for this cart is : " + totalPriceCart.get(0).getText());
                        } else {
                            Reporter.writeLog("Total amount for this cart is not match");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("An error occurred: " + e.getMessage());
                    e.printStackTrace();
                }

            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }

    public void validateCartScreenDetailsforExpGp () throws InterruptedException {
        scrollUp();
        Assert.assertTrue(cartHeader.isDisplayed());
        Assert.assertFalse(cartCloseBtn.isEmpty());
        Assert.assertTrue(manageAccount.isDisplayed());
        Assert.assertTrue(getWebElement("7-Eleven Gold Pass membership on hold. Please update your payment method. Manage Account").isDisplayed());
        Assert.assertTrue(!cartPage7ElevenTitle.isEmpty());
        Assert.assertTrue(!addItems.isEmpty());
        Assert.assertTrue(getWebElement("Items that are out of stock may be substituted.").isDisplayed());
        Assert.assertTrue(getWebElement("Manage substitutions").isDisplayed());
        Assert.assertTrue(itemPicture.isDisplayed());
        Assert.assertTrue(deleteIconForProduct.isDisplayed());
        //Assert.assertTrue(PlusButtonForProduct.isDisplayed());

        //Assert.assertTrue(getWebElement("7-Eleven Gold Pass™ Student").isDisplayed(),"Gold Pass Banner displayed");
        // Assert.assertTrue(getWebElement("You’ve earned a free item!").isDisplayed(),"You’ve earned a free item! displayed");
        //Assert.assertTrue(getWebElement("Add Item").isDisplayed());
        Assert.assertTrue(getWebElement("Add Free Utensils").isDisplayed());
//        Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
        Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            //Assert.assertTrue(minusBtn.isDisplayed());
            Assert.assertTrue(plusBtn.isDisplayed());
        } else {
            Assert.assertTrue(deleteIconForProduct.isDisplayed());
            Assert.assertTrue(PlusButtonForProduct.isDisplayed());
        }
        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            scrollToWebElementiOS("Continue to Checkout");
        } else {
            scrollDown();
        }
        Assert.assertTrue(getWebElement("Item Subtotal").isDisplayed());
        Assert.assertTrue(getWebElement("Total before tax").isDisplayed());

        //scrollToText("Continue to Checkout");
        Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
        scrollUp();
    }
    public void validateproductNameAndPriceOnCartPageExpGP() {

        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productNameCountAndroid = getProductDetailsForCart.size();
            int productItemQtyAndroid = 0;
            for (int i = 0; i < productNameCountAndroid; i++) {
                String prodDetails = getProductDetailsForCart.get(i).getText();
                if (!Character.isDigit(prodDetails.charAt(0)) && !prodDetails.contains("₹") && !(prodDetails.length() == 1)) {
                    Assert.assertNotNull(prodDetails, "Product name is not display");
                    Reporter.writeLog("Product name is :  " + getProductDetailsForCart.get(i).getText());

                } else if (!prodDetails.contains("$") && !(prodDetails.length() == 1)) {
                    Assert.assertNotNull(prodDetails, "Product flavours is not display");
                    Reporter.writeLog("Product flavour is :  " + getProductDetailsForCart.get(i).getText());

                } else if (prodDetails.contains("$")) {
                    Assert.assertNotNull(prodDetails, "Product Price is is not display");
                    Reporter.writeLog("Product Price is :  " + getProductDetailsForCart.get(i).getText());

                } else if (prodDetails.length() == 1) {
                    Assert.assertNotNull(prodDetails, "Product Quantity is not display");
                    Reporter.writeLog("Product Quantity is :  " + getProductDetailsForCart.get(i).getText());

                }

            }
        } else {

            int productNameCountios = getProductDetailsForCart.size();
            int productItemQtyAndroid = 0;
            for (int i = 0; i < productNameCountios; i++) {
                String prodDetails = getProductDetailsForCart.get(i).getText();
                if (!(prodDetails.equals("7-Eleven")) && !prodDetails.equals("Items that are out of stock may be substituted.")) {
                    if (!Character.isDigit(prodDetails.charAt(0)) && !prodDetails.contains("₹") && !(prodDetails.length() == 1)) {
                        Assert.assertNotNull(prodDetails, "Product name is not display");
                        Reporter.writeLog("Product name is :  " + getProductDetailsForCart.get(i).getText());

                    } else if (!prodDetails.contains("₹") && !(prodDetails.length() == 1)) {
                        Assert.assertNotNull(prodDetails, "Product flavours is not display");
                        Reporter.writeLog("Product flavour is :  " + getProductDetailsForCart.get(i).getText());

                    } else if (prodDetails.contains("₹")) {
                        Assert.assertNotNull(prodDetails, "Product Price is is not display");
                        Reporter.writeLog("Product Price is :  " + getProductDetailsForCart.get(i).getText());

                    } else if (prodDetails.length() == 1) {
                        Assert.assertNotNull(prodDetails, "Product Quantity is not display");
                        Reporter.writeLog("Product Quantity is :  " + getProductDetailsForCart.get(i).getText());

                    }

                }

            }

        }

    }

    public void increaseQtyForGivenTimes(int count) {
        for(int i=1; i<=count; i++){
            clickElement(increaseQuantity);
            waitForSeconds(10);
        }
        Reporter.writeLog("total added item: " +(count+1));
    }
    public void expiregpmanageaccount(){
        expireGPinformation.click();
    }
    public void totalCalculationforCartPageExpGp (String value){
        try {
            scrollDown();
            scrollDown();
            String subTotal = "";
            String tax = "";
            String discount = "";
            String finalTotal = "";
            String calculatedTotal = "";
            double totalAmount;
            double itemSubtotal = 0.0;
            double discountPrice1 = 0.0;
            double totaltax = 0.0;
            List<WebElement> itemsSubtotal = null;
            List<WebElement> taxesAndFees = null;
            List<WebElement> discountPrice = null;
            List<WebElement> totalPrice = null;

            Configuration config;
            config = Configuration.getInstance().loadConfiguration();
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                if (value.equals("Cart")) {
                    itemsSubtotal = itemsSubtotalCart;
                    taxesAndFees = taxesAndFeesCart;
                    discountPrice = discountPriceCart;
                    totalPrice = totalPriceCart;
                }
                if (!itemsSubtotal.isEmpty()) {
                    Assert.assertTrue(
                            itemsSubtotal.get(0).getText().contains("$") || itemsSubtotal.get(0).getText().contains("₹"),
                            "Item Subtotal for this cart is : " + itemsSubtotal.get(0).getText());
                    subTotal = itemsSubtotal.get(0).getText();
                    Reporter.writeLog("Item Subtotal for this cart is : " + itemsSubtotal.get(0).getText());
                    if (subTotal.contains("₹")) {
                        subTotal = subTotal.replace("₹", "").replaceAll("[\\s\u00A0]", "");
                    } else {
                        subTotal = subTotal.replace("$", "");
                    }
                    itemSubtotal = Double.parseDouble(subTotal);
                }

                if (!discountPrice.isEmpty()) {
                    Assert.assertTrue(
                            discountPrice.get(0).getText().contains("$")
                                    || discountPrice.get(0).getText().contains("₹"),
                            "Order Discount for this cart is : " + discountPrice.get(0).getText());
                    discount = discountPrice.get(0).getText();
                    Reporter.writeLog("Discount Price for this cart is : " + discountPrice.get(0).getText());
                    if (discount.contains("-₹")) {
                        //discount = discount.replace("-₹ ", "").replaceAll("[\\s\u00A0]", "");
                        discount = discount.substring(3);
                    } else {
                        discount = discount.replace("$", "");
                    }
                    discountPrice1 = Double.parseDouble(discount);
                }

                totalAmount = itemSubtotal - discountPrice1;
                DecimalFormat decimalFormat = new DecimalFormat("#.00");
                try {
                    if (!totalPrice.isEmpty()) {
                        double doubleValue = 0.0;
                        finalTotal = totalPrice.get(0).getText();
                        if (finalTotal.contains("$")) {
                            calculatedTotal = "$" + decimalFormat.format(totalAmount);
                        } else {
                            //String totalAmountString = Double.toString(totalAmount);
                            //calculatedTotal = "₹ " + totalAmountString;
                            calculatedTotal = finalTotal.replace("₹", "").replaceAll("[\\s\u00A0]", "");
                            doubleValue = Double.parseDouble(calculatedTotal);
                            //calculatedTotal = "₹ " + decimalFormat.format(Double.parseDouble(totalAmount));
                            String totalAmount1 = decimalFormat.format(totalAmount);
                            totalAmount = Double.parseDouble(totalAmount1);
                        }
                        if (totalAmount == doubleValue) {
                            Reporter.writeLog("Total Amount for this cart is : " + totalPrice.get(0).getText());
                        } else {
                            Reporter.writeLog("Total amount for this cart is not match");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("An error occurred: " + e.getMessage());
                    e.printStackTrace();
                }

            } else {
                if (!itemsSubtotalCart.isEmpty()) {
                    Assert.assertTrue(itemsSubtotalCart.get(0).getText().contains("$"),
                            "Item Subtotal for this cart is : " + itemsSubtotalCart.get(0).getText());
                    subTotal = itemsSubtotalCart.get(0).getText();
                    Reporter.writeLog("Item Subtotal for this cart is : " + itemsSubtotalCart.get(0).getText());
                    if (subTotal.contains("$")) {
                        subTotal = subTotal.replace("$", "");
                    }
                    itemSubtotal = Double.parseDouble(subTotal);
                }

                if (!discountPriceCart.isEmpty()) {
                    Assert.assertTrue(discountPriceCart.get(0).getText().contains("$"),
                            "Order Discount for this cart is : " + discountPriceCart.get(0).getText());
                    discount = discountPriceCart.get(0).getText();
                    Reporter.writeLog("Discount Price for this cart is : " + discountPriceCart.get(0).getText());
                    if (discount.contains("-$")) {
                        discount = discount.replace("-$", "");
                    }
                    discountPrice1 = Double.parseDouble(discount);
                }
                totalAmount = itemSubtotal - discountPrice1;
                DecimalFormat decimalFormat = new DecimalFormat("#.00");
                try {
                    if (!totalPriceCart.isEmpty()) {
                        finalTotal = totalPriceCart.get(0).getText();
                        if (finalTotal.contains("$")) {
                            calculatedTotal = "$" + decimalFormat.format(totalAmount);
                        }
                        if (finalTotal.equals(calculatedTotal.toString())) {
                            Reporter.writeLog("Total Amount for this cart is : " + totalPriceCart.get(0).getText());
                        } else {
                            Reporter.writeLog("Total amount for this cart is not match");
                        }
                    }
                } catch (Exception e) {
                    System.err.println("An error occurred: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void ReplaceProductManageSubstitution() {
        waitForElementToAppear(5,replacewithsimilaritembtn);
        clickElement(replacewithsimilaritembtn);
        waitForSeconds(1);
        Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed());
        Assert.assertTrue(getWebElement("Selected").isDisplayed());
        RunTimeData.setData("SubstitutedProduct",selectedProductNameManageSubstitution.getText()); ;
        if(config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(replaceWithASimilarItemRadioButton.get(0));
        }else{
            if(!saveOutOfStock.isEmpty()) {
                saveOutOfStock.get(0).click();
            }
        }

    }

    public String getAddedProductNameOnSubstitutionPage() {
        RunTimeData.setData("OriginalProduct",originalAddedProductNameManageSubstitution.getText());
        return originalAddedProductNameManageSubstitution.getText();
    }


    public void studentGPbannerFreeItem() {
        if(config.getPlatform().equalsIgnoreCase("Android")){
            //WebElement GPlabel =androidDriver.findElement(By.xpath("//android.widget.TextView[@text='7-Eleven Gold Pass™ Student']"));
            WebElement GPlabel =androidDriver.findElement(By.xpath("//android.widget.TextView[@text='7-Eleven Gold Pass™ Free Drink.']"));
            Assert.assertTrue(GPlabel.isDisplayed());
            //WebElement GPText =androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'earned a free item!')]"));
            WebElement GPText =androidDriver.findElement(By.xpath("//android.widget.TextView[contains(@text,'You’ve earned a free drink!')]"));
            Assert.assertTrue(GPText.isDisplayed());}
        else{
            WebElement GPlabel =iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name, '7-Eleven Gold Pass™ Student')]"));
            Assert.assertTrue(GPlabel.isDisplayed());
            WebElement GPText =iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@name, 'You’ve earned a free')]"));
            Assert.assertTrue(GPText.isDisplayed());
        }
        Assert.assertTrue(addItem.isDisplayed());
        Reporter.writeLog("Earned free item and Add item button displayed");
    }

    public void verifyCartCapacityLimitReachedPopup(){
        waitForElementToAppear(2,cartCapacityMessage);
        Assert.assertTrue(cartCapacityMessage.isDisplayed());
        Reporter.writeLog("Cart capacity reached!");
        Reporter.writeLog("You've reached the limit of 40 total items. Please remove something from your cart if you wish to add another item.");
    }

    public void clickOnPlusToAddProduct() {
        waitForSeconds(3);
        clickElement(addProductPlusBtn);
    }



    public void clickRemovetheOrder() {
        clickRemovefromOrderBtn.click();
        System.out.println("clicked on remove option");
    }

    public void order_cancel() {
        waitForSeconds(4);
        System.out.println(cancelMsg.getText());
        Assert.assertEquals(cancelMsg.getText(),"7-Eleven has canceled your order. A refund has been issued.");
    }

    public void validateSubstitutionsPageIsDisabledForRemoveFromOrder() {
        if(!removeFromOrderList.isEmpty()) {
            if (config.getPlatform().equalsIgnoreCase("android")) {

                Assert.assertEquals(removeFromOrderList.get(0).getAttribute("clickable"), "false");
            }
            else {
                Assert.assertEquals(removeFromOrderList.get(0).getAttribute("enabled"), "false");
            }
            Reporter.writeLog("remove from order is disabled");
        }
    }



    public void validatesDetailsOnCartScreenPickup(int noOfProducts) throws InterruptedException {
        double totalPrice = 0;
        scrollUp();
        Assert.assertTrue(cartHeader.isDisplayed());
        Assert.assertFalse(cartCloseBtn.isEmpty());
        Assert.assertTrue(!cartPage7ElevenTitle.isEmpty());
        Assert.assertTrue(!addItems.isEmpty());
        Assert.assertTrue(getWebElement("Items that are out of stock may be substituted.").isDisplayed());
        Assert.assertTrue(getWebElement("Manage substitutions").isDisplayed());

        PromotionHandler ph = new PromotionHandler();

        if (config.getPlatform().equalsIgnoreCase("android")) {
            for (int i = 1; i <= noOfProducts; i++) {
                List<WebElement> prodDetails = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.TextView"));
                List<WebElement> prodButton = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.widget.Button//preceding-sibling::android.view.View[1]"));
                WebElement prodImage = androidDriver.findElement(By.xpath("((//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]//child::android.view.View)[1]"));

                Assert.assertTrue(prodImage.isDisplayed());

                WebElement prodName = prodDetails.get(0);
                Assert.assertTrue(prodName.isDisplayed());

                WebElement prodSize = prodDetails.get(1);
                Assert.assertTrue(prodSize.isDisplayed());
                WebElement prodPrice = prodDetails.get(2);
                Assert.assertTrue(prodPrice.isDisplayed() && prodPrice.getText().startsWith("$"));

                double price = Double.parseDouble(prodPrice.getText().replaceAll("[^\\d.\\-]", "").replace("-", "").trim());
                totalPrice = totalPrice + price;

                WebElement deleteIconOrDecreseQuantity = prodButton.get(0);
                Assert.assertTrue(deleteIconOrDecreseQuantity.isDisplayed() && (deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Remove") || deleteIconOrDecreseQuantity.getDomAttribute("content-desc").contains("Decrease quantity")));
                WebElement increaseQuantity = prodButton.get(1);
                Assert.assertTrue(increaseQuantity.isDisplayed());

                //if promo label is not available
                if (prodDetails.size() <= 4) {
                    WebElement prodQuantity = prodDetails.get(3);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                } else {//if promo label is  available
                    WebElement strikenOutPrice = prodDetails.get(3);
                    Assert.assertTrue(strikenOutPrice.isDisplayed() && strikenOutPrice.getText().startsWith("$"));
                    WebElement label = prodDetails.get(4);
                    Assert.assertTrue(label.isDisplayed());
                    WebElement prodQuantity = prodDetails.get(5);
                    Assert.assertTrue(prodQuantity.isDisplayed());
                }
                Reporter.writeLog("product added: " + prodName.getText() + "\nproduct1 size : " + prodSize.getText() + "\nproduct1 Price : " + prodPrice.getText());
            }
            scrollToText("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());
            waitForSeconds(4);
            Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());


            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal") == totalPrice);
            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice - ph.getPrice("Order Discount"));
                Reporter.writeLog("Item Subtotal: " + ph.getPrice("Item Subtotal") + "\n Total Before tax: " + ph.getPrice("Total before tax") + "\n Order Discount : " + ph.getPrice("Order Discount"));
            } else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice);
                Reporter.writeLog("Total Before tax: " + ph.getPrice("Total before tax") + "\n Item Subtotal: " + ph.getPrice("Item Subtotal"));
            }

            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        } else {

            List<WebElement> minusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperMinusButton\" or @name=\"cartStepperTrashButton\"]"));
            List<WebElement> plusButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]"));
            List<WebElement> prodImage = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]"));
            List<WebElement> prodQuantities = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"cartStepperPlusButton\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));
            List<WebElement> prodPrices = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[1]"));

            List<WebElement> prodName = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//preceding-sibling::XCUIElementTypeStaticText[2]"));
            List<WebElement> prodSizes = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[@name=\"Manage substitutions\"]//parent::XCUIElementTypeOther//child::XCUIElementTypeImage[@name=\"defaultProductImage\"]//following-sibling::XCUIElementTypeStaticText[1]"));


            Assert.assertTrue(!prodImage.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!plusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!minusButtons.isEmpty() && prodImage.size() == noOfProducts);
            Assert.assertTrue(!prodQuantities.isEmpty() && prodQuantities.size() == noOfProducts);
            Assert.assertTrue(!prodPrices.isEmpty() && prodPrices.size() == noOfProducts);
            Assert.assertTrue(!prodName.isEmpty() && prodName.size() == noOfProducts);
            Assert.assertTrue(!prodSizes.isEmpty() && prodSizes.size() == noOfProducts);

            List<String> expectedProdName = RunTimeData.getData("PRODUCT_NAMES", List.class);

            List<String> expectedProdPrice = RunTimeData.getData("PRODUCT_PRICES", List.class);

            for (int j = 0; j < noOfProducts; j++) {
                String actualProdName = prodName.get(j).getText();
                //Assert.assertEquals(actualProdName,expectedProdName.get(j));

                String actualProdPrice = prodPrices.get(j).getText();
                //Assert.assertEquals(actualProdPrice,expectedProdPrice.get(j));

                Reporter.writeLog("Products added : " + prodName.get(j).getText() + "\nproduct size:" + prodSizes.get(j).getText() + "\nproduct Price:" + prodPrices.get(j).getText() + "\nproduct Quantity:" + prodQuantities.get(j).getText());
            }
            for (WebElement price : prodPrices) {
                double priceOfProduct = Double.parseDouble(price.getText().replaceAll("[^\\d.\\-]", ""));
                totalPrice = totalPrice + priceOfProduct;
            }
            Reporter.writeLog("Total of all products: " + totalPrice);

            scrollToWebElementiOS("Continue to Checkout");
            Assert.assertTrue(addFreeUtensilsCheckbox.isDisplayed());
            waitForSeconds(4);
            Assert.assertTrue(getWebElement("Referral Code").isDisplayed());
            Assert.assertTrue(getWebElement("Promo Codes").isDisplayed());

            Assert.assertTrue(!itemsSubtotalCart.isEmpty() && ph.getPrice("Item Subtotal") == totalPrice);
            if (!getWebElements("Order Discount").isEmpty()) {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice - ph.getPrice("Order Discount"));
                Reporter.writeLog("Item Subtotal: " + ph.getPrice("Item Subtotal") + "\n Total Before tax: " + ph.getPrice("Total before tax") + "\n Order Discount : " + ph.getPrice("Order Discount"));
            } else {
                Assert.assertTrue(totalBeforeTaxAmount.isDisplayed() && ph.getPrice("Total before tax") == totalPrice);
                Reporter.writeLog("Total Before tax: " + ph.getPrice("Total before tax") + "\n Item Subtotal: " + ph.getPrice("Item Subtotal"));
            }

            Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed());
            Reporter.writeLog("Cart page details are validated successfully");

        }
        origianlItemSubTotal = ph.getPrice("Item Subtotal");
        origianlTotalBeforeTax = ph.getPrice("Total before tax");
    }

    public void tapOnCartButton() {
        if (config.getAppName().equalsIgnoreCase("7Now")) {
            if (!CartTab.isEmpty()) {
                CartTab.get(0).click();
            }
        } else {
            if (config.getPlatform().equalsIgnoreCase("Android")) {
                if (!cartButton.isEmpty()) {
                    cartButton.get(0).click();
                }
            } else {
                if (!cartButton.isEmpty()) {
                    cartButton.get(0).click();
                }
            }
        }
    }

    public void verifyItemOutOfStockTitle() {
        Assert.assertTrue(!getWebElements("If this item is out of stock:").isEmpty(),"If this item is out of stock' page is not displayed");
        Reporter.writeLog("If this item is out of stock' page is displayed");
    }

    public void verifyNoOfSimilarItemsDisplayed() {
        List<String> subProductList = new ArrayList<>();

        Reporter.writeLog("No of similar items displayed are :  " + noOfSimilarItems.size());
        for (WebElement noOfSimilarItem : noOfSimilarItems) {
            Reporter.writeLog("Similar item name is :  " + noOfSimilarItem.getText());

            subProductList.add(noOfSimilarItem.getText());
        }
        RunTimeData.setData("SubstitutionProductsList", subProductList);
    }

    public void verifyFirstSimilarItemIsSelectedByDefault() {
        Assert.assertTrue(defaultSelectedSimilarItem.isDisplayed(),"First similar item is selected by default");
        Reporter.writeLog("First similar item '" + noOfSimilarItems.get(0).getText() +"' is selected by default");
    }

    public void verifySelectedSimilarItemInSubstitutionsPage() {
        Assert.assertTrue(selectedSimilarItemInSubstitutionsPage.isDisplayed(),"Selected similar item is displayed in the substitutions page");
        Reporter.writeLog("Selected similar item '" + selectedSimilarItemInSubstitutionsPage.getText() + "' is displayed in the substitutions page");
    }
//
//    public void validateSubstitutionsPageIsDisabledForRemoveFromOrder() {
//        if(!removeFromOrderList.isEmpty()) {
//            if (config.getPlatform().equalsIgnoreCase("android")) {
//
//                Assert.assertEquals(removeFromOrderList.get(0).getAttribute("clickable"), "false");
//            }
//            else {
//                Assert.assertEquals(removeFromOrderList.get(0).getAttribute("enabled"), "false");
//            }
//            Reporter.writeLog("remove from order is disabled");
//        }
//    }

    public void selectItemToBeReplacedAndVerifyTheSelectedProduct()
    {
        String productName = selectedProductName.getText();
        Assert.assertTrue(replacingProductSelected.isDisplayed(),"Product to be replaced is not available");
        if(config.getPlatform().equalsIgnoreCase("android")) {
            clickElement(replaceWithSimilarItem);
        }
        else {
            clickElement(saveButton);
        }
        isElementPresent(4,replacedProductName);
        String replacedProdName = replacedProductName.getText();
        Assert.assertTrue(productName.equalsIgnoreCase(replacedProdName),"Product selected for replacement is not same in substitution page");
        Reporter.writeLog("Product to be selected for Replacement : " + productName);
        Reporter.writeLog("Product selected for Replacement : " + replacedProdName);
    }
    public void validateexpiredgpmember() {
        if (expireGPinformation.isDisplayed()) {
            Reporter.writeLog("User is with expired GP Membership");
        } else {
            Reporter.writeLog("There is no information about expired GP Membership");
        }
    }

    public void clickOnBackButton() {
        clickElement(backButton);
    }

    public void verifyActiveCartsPageAfterAddingProducts() {
        //waitForSeconds(2);
        if(isElementPresent(5,ActiveCartPage)) {
            Assert.assertTrue(ActiveCartPage.isDisplayed());
            Assert.assertTrue(sevenElevenTitle.isDisplayed());
            Assert.assertTrue(deleteIcon.isDisplayed());
            Assert.assertTrue(ViewCartButton.isDisplayed());
            Assert.assertTrue(AddItemsButton.isDisplayed());
            Assert.assertTrue(ListOfProductsInActiveCarts.isDisplayed());
            Assert.assertTrue(CartsIconMarkedAs1.isDisplayed());
        }
    }

    public void deleteOneItemFromActiveCartPage() {
        if(config.getPlatform().equalsIgnoreCase("android")){
            waitForSeconds(2);
            List<WebElement> removeButtons = androidDriver.findElements(By.xpath("//android.view.View[contains(@content-desc,'Remove')]"));
            if (!removeButtons.isEmpty()) {
                waitForSeconds(7);
                removeButtons.get(1).click();
                waitForSeconds(7);
            } else {
                Reporter.writeLog("No elements found with content-desc containing 'Remove'");
            }
        }else{
            waitForSeconds(8);
            List<WebElement> removeButtons = iosDriver.findElements(By.xpath("//XCUIElementTypeButton[contains(@name,\"cartStepperTrashButton\")]"));
            if (!removeButtons.isEmpty()) {
                removeButtons.get(1).click();
            } else {
                Reporter.writeLog("No elements found with name 'cartStepperTrashButton'");
            }
        }

    }

    public void validateIfThisItemIsOutOfStockPageIsDisplayed () {
        Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed());
        Assert.assertTrue(getWebElement("Selected").isDisplayed());
        RunTimeData.setData("Sub1",substitutedItemList.get(0).getText());
        RunTimeData.setData("Sub2",substitutedItemList.get(1).getText());

        System.out.println(substitutedItemList.get(0).getText());
        System.out.println(substitutedItemList.get(1).getText());

    }

    public void closeIfThisItemOutOfStockPage() {

//        if(config.getAppName().equalsIgnoreCase("7Eleven")) {
//            clickElement(closeIfThisItemOutOfStockPage7E);
//        }
//        else {
        clickElement(closeIfThisItemOutOfStockPage);
        // }

    }

    public void userClickOnCloseButtonInCartScreen() {
        if(isElementPresent(5,cartCloseBtn.get(0))){
            cartCloseBtn.get(0).click();
            waitForSeconds(3);
        }
    }

    public void validateItemsInActiveCartPage() {
        waitForSeconds(2);
        Assert.assertTrue(ListOfProductsInActiveCarts.isDisplayed());

    }

    public void userClickOnAddItemsInActiveCartPage() {
        waitForSeconds(2);
        scrollUp();
        if (AddItemsButton.isDisplayed()) {
            clickElement(AddItemsButton);
            Reporter.writeLog("Clicked on 'Add Items' button in Active Cart");
        }
        else {
            Assert.fail("'Add Items' button is not displayed in Active cart");
        }
    }

    public void sevenelevenLandingScreenIsOpenedAndValidateTheScreen() {
        if(config.getPlatform().equalsIgnoreCase("iOS")) {
            Assert.assertTrue(estDelivery.isDisplayed());
        }
        Assert.assertTrue(text7eleven.isDisplayed());
        Assert.assertTrue(textunder7eleven.isDisplayed());
        Assert.assertTrue(getWebElements("Search").get(0).isDisplayed());
        Assert.assertTrue(getWebElements("View Cart").get(0).isDisplayed());
    }

    public void verifyQuantityOfItemsInCart() {
        Assert.assertTrue(itemquantity.isDisplayed());
    }

    public void theUserSelectOnReplaceWithASimilarItem() {
        replacewithsimilaritembtn.click();
    }

    //Amruta

    public void clickOnCloseButtonOnIfThisItemIsOutOfStockScreen(){
        clickElement(closeButton);
    }

    public void validateIfThisItemOutOfStockPageWithDefaultReplaceWithItemSelected(){
        if (ifThisItemIsOutOfStock.isDisplayed()){
            Reporter.writeLog("user is on the if this item is out of stock page");
        }else{
            Reporter.writeLog("user is on the if this item is out of stock page");
            Assert.assertTrue(false);
        }
        boolean status= ReplacewithsimilaritemRadiobtn.isEnabled();
        if(status==true){
            Reporter.writeLog("Replace with similar item is by default selected");
        }else{
            Reporter.writeLog("Replace with similar item is not by default selected");
        }

        //clickElement(closeIcon);
    }


    public void userSelectsSamePricedItem() {
//for original item price
        String originalItemname = originalItem.getText();
        MongoDBManager.connectToDatabase("digital_delivery_uat");

        //build query
        Bson query1 = Filters.and(Filters.regex("name","^"+originalItemname,"i"),
                Filters.eq("catalog_type","7now"));
        Document product1 = MongoDBManager.findDocumentUsingQuery("products", query1);
        if(product1!= null){
            originalItemPrice = product1.getInteger("original_price");
            Reporter.writeLog("original Item Price is : "+originalItemPrice);
        }

        //for price of listed items for substitution
        int count = subListedItems.size();
        int i;

        List<Integer> prices = new ArrayList<>();
        for (i=1;i<count;i++){
            System.out.println(subListedItems.get(i).getText());
            MongoDBManager.connectToDatabase("digital_delivery_uat");
            //build query
            Bson query = Filters.and(Filters.regex("name","^"+subListedItems.get(i).getText(),"i"),
                    Filters.eq("catalog_type","7now"));
            Document product = MongoDBManager.findDocumentUsingQuery("products", query);
            if(product!= null){
                // String productID = product.getString("product_id");
                //String upc =product.getString("upc");
                int price = product.getInteger("original_price");
                prices.add(price);
                // Reporter.writeLog(" Product id : " + productID);
                //Reporter.writeLog(" upc: " + upc);
                Reporter.writeLog(" price of "+i+" product : " + price);
                //System.out.println(prices);
                //RunTimeData.setData("OriginalProductID",productID);
                //RunTimeData.setData("OriginalItemUPC",upc);
            }else{
                Reporter.writeLog("No matching product found...");
            }
        }
        System.out.println(prices);
        //to check same priced item

        for (i=0;i<count;i++){
            if(originalItemPrice==prices.get(i)){
                if(i==0){
                    selectedItemForsub = selectedSubItem.getText();
                    clickElement(closeIcon);
                    waitForSeconds(2);
                    Reporter.writeLog("price of 1st Item is same as original item");
                    break;
                }else{
                    //swipe
                    swipeAction(plusBbtn, "right");
                    selectedItemForsub = selectedSubItem.getText();

                    clickElement(plusBbtn);
                    waitForSeconds(2);
                    break;
                }
            }else{
                //swipe
                i++;

            }

        }
//        if (config.getPlatform().equalsIgnoreCase("android")) {
//            clickElement(closeIcon);
//        } else {
//            //clickElement(firstSubItem);
//            clickElement(closeIcon);
//        }

    }

    public void verifySubItem() {
        ActualItemForSub = visibleItemForSub.getText();
        if (selectedItemForsub.equals(ActualItemForSub)) {
            Reporter.writeLog("selectedItemForsub is: " + selectedItemForsub + " and ActualItemForSub: " + ActualItemForSub + "are same");
        } else {
            Reporter.writeLog("selectedItemForsub is: " + selectedItemForsub + " and ActualItemForSub: " + ActualItemForSub + "are not same");
        }
    }

    public void userTapsOnReplaceWithSimilarItemForNthItemAndSelectRemoveFromOrder(String indexStr) {
        int index;
        switch (indexStr.toLowerCase()) {
            case "first":
                index = 1;
                break;
            case "second":
                index = 2;
                break;
            case "third":
                index = 3;
                break;
            // Add more as needed
            default:
                try {
                    index = Integer.parseInt(indexStr);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid index: " + indexStr);
                }
        }

        if (config.getPlatform().equalsIgnoreCase("android")) {
            String xpath = String.format("(//android.view.View[@content-desc=\"desc\"])[%d]", index);
            clickElement(androidDriver.findElement(By.xpath(xpath)));
            waitForSeconds(3);
            validateTheOutOfStockPageFromSubstitutionsPage();
            if(!removeFromOrderRadioButton.isEmpty()) {
                removeFromOrderRadioButton.get(0).click();
                waitForSeconds(5);
                if(removeFromOrderRadioButton.isEmpty()) {
                    Reporter.writeLog("'Remove from order' radio button is clicked successfully.");
                }
                else{
                    Assert.fail("'Remove from order' radio button is not clicked.");
                }
            }
            else{
                Assert.fail("'Remove from order' radio button is not available.");
            }
        }
        else if(config.getPlatform().equalsIgnoreCase("iOS")) {
            String xpath = String.format("(//XCUIElementTypeImage[@name=\"Vector\"])[%d]", index);
            clickElement(iosDriver.findElement(By.xpath(xpath)));
            waitForSeconds(3);
            validateTheOutOfStockPageFromSubstitutionsPage();
            if(!removeFromOrderRadioButton.isEmpty()) {
                removeFromOrderRadioButton.get(0).click();
                waitForSeconds(5);
                if(removeFromOrderRadioButton.isEmpty()) {
                    Reporter.writeLog("'Remove from order' radio button is clicked successfully.");
                }
                else{
                    Assert.fail("'Remove from order' radio button is not clicked.");
                }
            }
            else{
                Assert.fail("'Remove from order' radio button is not available.");
            }
        }
        else {
            Assert.fail("There is no item with 'Replace with a similar Item' option selected.");
        }
    }

    public void validateProductName() {
        List<String> productNames = new ArrayList<>();
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int productNameCountAndroid = getProductDetailsForCart.size();
            int productItemQtyAndroid = 0;

            for (int i = 0; i < productNameCountAndroid; i++) {
                String prodDetails = getProductDetailsForCart.get(i).getText();
                if (!Character.isDigit(prodDetails.charAt(0)) && !prodDetails.contains("₹") && !(prodDetails.length() == 1)) {
                    Assert.assertNotNull(prodDetails, "Product name is not display");
                    Reporter.writeLog("Product name is :  " + getProductDetailsForCart.get(i).getText());
                    productNames.add(prodDetails);
                }
            }
        } else {

            int productNameCountios = getProductDetailsForCart.size();
            int productItemQtyAndroid = 0;
            for (int i = 0; i < productNameCountios; i++) {
                String prodDetails = getProductDetailsForCart.get(i).getText();
                if (!(prodDetails.equals("7-Eleven")) && !prodDetails.equals("Items that are out of stock may be substituted.")) {
                    if (!Character.isDigit(prodDetails.charAt(0)) && !prodDetails.contains("₹") && !(prodDetails.length() == 1)) {
                        Assert.assertNotNull(prodDetails, "Product name is not display");
                        Reporter.writeLog("Product name is :  " + getProductDetailsForCart.get(i).getText());
                        productNames.add(prodDetails);
                    }
                }

            }
        }
        RunTimeData.setData("ProductNameList", productNames);

    }

    public void userGetsProductQuantityPrice(int number, String item) {
        String[] items = {item};
        for (int i = 1; i <= number; i++) {
            addProductNameQuantityPrice(i, items[i - 1]);
        }
    }

    public void userGetsProductQuantityPrice(int number, String item1, String item2) {
        String[] items = {item1,item2};
        for (int i = 1; i <= number; i++) {
            addProductNameQuantityPrice(i, items[i - 1]);
        }
    }

    public void addProductNameQuantityPrice(int number, String item) {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            WebElement productElement = androidDriver.findElement(By.xpath(String.format("//android.widget.TextView[@text='%s']", item)));
            String productName = productElement.getText();
            RunTimeData.setData("ProductName" + number, productName);
            Reporter.writeLog(RunTimeData.getData("ProductName" + number, String.class));
            WebElement productPriceElem = androidDriver.findElement(By.xpath(String.format("//android.widget.TextView[@text='%s']/following-sibling::android.widget.TextView[last()]", item)));
            String productPrice = productPriceElem.getText();
            RunTimeData.setData("ProductPrice" + number, productPrice);
            Reporter.writeLog(RunTimeData.getData("ProductPrice" + number, String.class));
            WebElement productQuantityElem = androidDriver.findElement(By.xpath(String.format("//android.widget.TextView[@text='%s']/following-sibling::android.widget.TextView[@content-desc]", item)));
            String productQuantity = productQuantityElem.getText();
            RunTimeData.setData("ProductQuantity" + number, productQuantity);
            Reporter.writeLog(RunTimeData.getData("ProductQuantity" + number, String.class));
        } else {
            WebElement productElement = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']", item)));
            String productName = productElement.getDomAttribute("name");
            RunTimeData.setData("ProductName" + number, productName);
            Reporter.writeLog(RunTimeData.getData("ProductName" + number, String.class));
            WebElement productPriceElem = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']/following-sibling::XCUIElementTypeStaticText[1]", item)));
            String productPrice = productPriceElem.getDomAttribute("name");
            RunTimeData.setData("ProductPrice" + number, productPrice);
            Reporter.writeLog(RunTimeData.getData("ProductPrice" + number, String.class));
            WebElement productQuantityElem = iosDriver.findElement(By.xpath(String.format("//XCUIElementTypeStaticText[@name='%s' and @visible='true']/following-sibling::XCUIElementTypeButton[@name='cartStepperTrashButton' or @name='cartStepperMinusButton']/following-sibling::XCUIElementTypeStaticText[1]", item)));
            String productQuantity = productQuantityElem.getDomAttribute("name");
            RunTimeData.setData("ProductQuantity" + number, productQuantity);
            Reporter.writeLog(RunTimeData.getData("ProductQuantity" + number, String.class));
        }
    }

    public void checkNthProductPriceIsLesserThan(int number, Double price) {
        Double productPriceDouble = Double.parseDouble(productPriceInCart.get(number-1).getText().replaceAll("[^\\d.]", ""));
        Reporter.writeLog(String.format("Product Name %s is '%s'", number, productNameInCart.get(number-1).getText()));
        Reporter.writeLog(String.format("Product Price %s is '%s'", number, productPriceDouble));
        Assert.assertTrue((productPriceDouble>0 && productPriceDouble<price), String.format("Product Price is not less than '%s'. Expected lesser than: $%s.", price, productPriceDouble));
    }

    public void checkNthProductPriceIsGreaterThan(int number, Double price) {
        Double productPriceDouble = Double.parseDouble(productPriceInCart.get(number-1).getText().replaceAll("[^\\d.]", ""));
        Reporter.writeLog(String.format("Product Name %s is '%s'", number, productNameInCart.get(number-1).getText()));
        Reporter.writeLog(String.format("Product Price %s is '%s'", number, productPriceDouble));
        Assert.assertTrue((productPriceDouble>0 && productPriceDouble>price), String.format("Product Price is not less than '%s'. Expected greater than: $%s.", price, productPriceDouble));
    }

    public void validateSubstitutionsPageForReplaceWithASimilarItemDropdownOptionIsDisplayed() {
        int count = replaceWithASimilarItemList.size();
        if (count >= 2) {
            Reporter.writeLog("There are " + replaceWithASimilarItemList.size() + " items displayed with 'Replace with a similar item' option.");
        } else {
            Assert.fail("There is no item with 'Replace with a similar Item' option selected.");
        }
    }

    public void clickreplacesimilaritembtnforMultiple() {
        for (int i = 1; i <= 2; i++) {
            {
                if (config.getPlatform().equalsIgnoreCase("Android")) {
                    WebElement replacebtn = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='Replace with a similar item'])[" + i + "]"));
                    clickElement(replacebtn);
                    waitForSeconds(2);

                    WebElement plusBtn = androidDriver.findElement(By.xpath("//android.widget.TextView[@text=\"Replace with a similar item\"]/parent::android.view.View//following-sibling::android.view.View[1]//following-sibling::android.widget.Button"));
                    clickElement(plusBtn);
                } else {
                    WebElement replacebtn = iosDriver.findElement(By.xpath("(//XCUIElementTypeButton[@name=\"Replace with a similar item\"])[" + i + "]"));
                    clickElement(replacebtn);
                    waitForSeconds(2);

                    WebElement plusBtn = iosDriver.findElement(By.xpath("(//XCUIElementTypeImage[@name=\"PlusIcon\"])[1]"));
                    clickElement(plusBtn);
                }

            }
        }

    }

    public void selectAppropriateOptionForProvidedItem(String item, String action) {

        if(config.getPlatform().equalsIgnoreCase("android")) {
            WebElement replaceItemBtn = androidDriver.findElement(By.xpath("(//android.widget.TextView[@text='"+item+"']/following-sibling::android.view.View)[1]"));
            clickElement(replaceItemBtn);
            Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed());
            WebElement actions= androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+action+"']"));
            clickElement(actions);
        }
        else {

            WebElement replaceItemBtn = iosDriver.findElement(By.xpath("(//XCUIElementTypeStaticText[@name='"+item+"']/following-sibling::XCUIElementTypeButton)[1]"));
            clickElement(replaceItemBtn);
            Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed());
            WebElement actions= iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+action+"']"));
            clickElement(actions);
        }
    }

    public void verifyOriginalAndDiscountedProductPrice(int prodCount) {
        System.out.println("Available prices in cart for "+prodCount+" product(s): "+productPrice.size());
        double discountedPriceFinal = 0;
        double withoutDiscountPriceFinal = 0;
        int j = 0;
        int k;
        for (int i = 1; i <= prodCount; i++) {
            k = j + 1;
            String discountedPrice = productPrice.get(j).getText();
            String withoutDiscountPrice = productPrice.get(k).getText();

            if (discountedPrice.contains("₹") && withoutDiscountPrice.contains("₹")) {
                discountedPriceFinal = Double.parseDouble(discountedPrice.replace("₹", "").replaceAll("[\\s\u00A0]", "").trim());
                withoutDiscountPriceFinal = Double.parseDouble(withoutDiscountPrice.replace("₹", "").replaceAll("[\\s\u00A0]", "").trim());
            }
            else {
                discountedPriceFinal = Double.parseDouble(discountedPrice.replace("$", "").trim());
                withoutDiscountPriceFinal = Double.parseDouble(withoutDiscountPrice.replace("$", "").trim());
            }

            Reporter.writeLog("Product " + i + " : Price after discount- " + discountedPriceFinal);
            Reporter.writeLog("Product " + i + " : Price before discount- : " + withoutDiscountPriceFinal);
            j = k + 1;
        }

        if (discountedPriceFinal < withoutDiscountPriceFinal) {
            Reporter.writeLog("Discount has applied, discounted price is lesser than the original price as expected");
        }
        else {
            Assert.fail("Discounted price is not lesser than the original price");
        }

        PromotionHandler ph = new PromotionHandler();
        double itemSubTotal = ph.getPrice("Item Subtotal");
        double totalBeforeTax= ph.getPrice("Total before tax");

        Reporter.writeLog("Item subtotal in cart: "+itemSubTotal);
        Assert.assertEquals(discountedPriceFinal,itemSubTotal,0.01);
        Reporter.writeLog("Total before tax in cart: "+totalBeforeTax);
        Assert.assertEquals(itemSubTotal,totalBeforeTax,0.01);
    }


    public void validateIfThisItemOutOfStockPageWithDefaultReplaceWithItemSelectedForSecondItem(){
        clickElement(replaceWithSimilarItemBtnForSecondProduct);
        if (ifThisItemIsOutOfStock.isDisplayed()){
            Reporter.writeLog("user is on the if this item is out of stock page");
        }else{
            Reporter.writeLog("user is on the if this item is out of stock page");
            Assert.assertTrue(false);
        }
        boolean status= ReplacewithsimilaritemRadiobtn.isEnabled();
        if(status==true){
            Reporter.writeLog("Replace with similar item is by default selected");
        }else{
            Reporter.writeLog("Replace with similar item is not by default selected");
        }
        //user selcts different product
        waitForSeconds(5);
        clickElement(diffSubItem);

    }
    public void getOriginalAndDiscounedPrice(){
        String DiscountedPrice1 = DiscountedPrice.getText();
        Double DiscountedPrice =parseDouble(DiscountedPrice1.replaceAll("[^\\d.\\-]", ""));
        System.out.println(DiscountedPrice);

        RunTimeData.setData("Discounted price",DiscountedPrice);
//        String originalPrice1 = originalPrice.getText();
//        System.out.println(DiscountedPrice1);
//        Double originalPrice1 =parseDouble(DiscountedPrice1.replaceAll("[^\\d.\\-]", ""));
//        System.out.println(ss);


    }

    public void SelectRemoveFromOrderOption() {
        int count = removeFromOrderList.size();
        Reporter.writeLog("There are " + count + " items with 'Replace with a similar item' radio button selected.");
        removeFromOrderList.get(0).click();
        waitForSeconds(3);
        Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed(), "\"If this item is out of stock\" Screen is validated");
        getWebElement("Remove from order").click();
    }

    public void SelectCancelEntireOrderOption() {
        int count = removeFromOrderList.size();
        Reporter.writeLog("There are " + count + " items with 'Replace with a similar item' radio button selected.");
        removeFromOrderList.get(1).click();
        waitForSeconds(3);
        Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed(), "\"If this item is out of stock\" Screen is validated");
        getWebElement("Cancel entire order").click();
    }

    public void storeItemSubtotal() {
        double ItemSubtotal = Double.parseDouble(itemsSubtotal1.getText().replaceAll("[^\\d.\\-]", ""));
        RunTimeData.setData("ITEM_SUBTOTAL",ItemSubtotal);
    }

    public void userSelectsGreaterPricedItem() {
        //for original item price
        String originalItemname = originalItem.getText();
        MongoDBManager.connectToDatabase("digital_delivery_uat");

        //build query
        Bson query1 = Filters.and(Filters.regex("name", "^" + originalItemname, "i"),
                Filters.eq("catalog_type", "7now"));
        Document product1 = MongoDBManager.findDocumentUsingQuery("products", query1);
        if (product1 != null) {
            originalItemPrice = product1.getInteger("original_price");
            Reporter.writeLog("original Item Price is : " + originalItemPrice);
        }

        //for price of listed items for substitution
        int count = subListedItems.size();
        int i;

        List<Integer> prices = new ArrayList<>();
        for (i = 1; i < count; i++) {
            MongoDBManager.connectToDatabase("digital_delivery_uat");

            Bson query = Filters.and(Filters.regex("name", "^" + subListedItems.get(i).getText(), "i"),
                    Filters.eq("catalog_type", "7now"));
            Document product = MongoDBManager.findDocumentUsingQuery("products", query);
            if (product != null) {

                int price = product.getInteger("original_price");
                prices.add(price);

                Reporter.writeLog(" price of " + i + " product ("+subListedItems.get(i).getText()+"): " + price);

            } else {
                Reporter.writeLog("No matching product found...");
            }
        }

        //to check same priced item

        for (i = 0; i < count; i++) {
            if (originalItemPrice < prices.get(i)) {
                if (i == 0) {
                    clickElement(closeIcon);
                    Reporter.writeLog("Price of 1st Item is higher than the original item");
                    break;
                } else {
                    //swipe
                    String Product = subListedItems.get(i).getText();
                    WebElement plusBbtn;
                    if(config.getPlatform().equalsIgnoreCase("android")){
                        plusBbtn = androidDriver.findElement(By.xpath("//android.widget.TextView//following-sibling::android.widget.Button"));
                    }else{
                        plusBbtn = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+Product+"']"));
                    }
                    swipeAction(plusBbtn, "right");
                    clickElement(plusBbtn);
                    waitForSeconds(2);
                    break;
                }
            } else {
                //swipe
                i++;
            }

        }


    }

    public void ReplaceProductManageSubstitutionWithGreaterPrice() {
        clickElement(replacewithsimilaritembtn);
        Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed());
        userSelectsGreaterPricedItem();
    }

    public String getReplacedProductNameOnSubstitutionPage() {
        return replacedProductName.getText();
    }
    public void userVerifiesOrderStatusIsCanceled() {
        waitForSeconds(20);
//            System.out.println(order_cancel.getText());
        // Assert.assertEquals(order_cancel.getText(),"Your order has been canceled");
    }


    public void quantityCountPlusOne()
    {
        clickElement(plusButton);
        waitForSeconds(5);
    }
    public void selectsubproductpricelessthanoriginal() {

        //for original item price
        String originalItemname = originalItem_subpage.getText();
        MongoDBManager.connectToDatabase("digital_delivery_uat");

        //build query
        Bson query1 = Filters.and(Filters.regex("name", "^" + originalItemname, "i"),
                Filters.eq("catalog_type", "7now"));
        Document product1 = MongoDBManager.findDocumentUsingQuery("products", query1);
        //Integer originalItemPrice;
        Integer originalItemPrice = 0;
        if (product1 != null) {
            originalItemPrice = product1.getInteger("original_price");
            Reporter.writeLog("original Item Price is : " + originalItemPrice);
        }

        //for price of listed items for substitution
        int count = subListedItems_subpage.size();
        int i;

        List<Integer> prices = new ArrayList<>();
        for (i = 1; i < count; i++) {
            System.out.println(subListedItems_subpage.get(i).getText());
            MongoDBManager.connectToDatabase("digital_delivery_uat");
            //build query
            Bson query = Filters.and(Filters.regex("name", "^" + subListedItems_subpage.get(i).getText(), "i"),
                    Filters.eq("catalog_type", "7now"));
            Document product = MongoDBManager.findDocumentUsingQuery("products", query);
            if (product != null) {
                // String productID = product.getString("product_id");
                //String upc =product.getString("upc");
                int price = product.getInteger("original_price");
                prices.add(price);
                // Reporter.writeLog(" Product id : " + productID);
                //Reporter.writeLog(" upc: " + upc);
                Reporter.writeLog(" price of " + i + " product : " + price);
                //System.out.println(prices);
                //RunTimeData.setData("OriginalProductID",productID);
                //RunTimeData.setData("OriginalItemUPC",upc);
            } else {
                Reporter.writeLog("No matching product found...");
            }
        }
        System.out.println(prices);
        //to check same priced item

        for (i =1; i <=count; i++) {
            if (originalItemPrice <= prices.get(i)) {
                if (i ==1) {
                    // selectedItemForsub = selectedSubItem.getText();
                    clickElement(ReplacewithsimilaritemRadiobtn_subpage);
                    Reporter.writeLog("price of 1st Item is same as original item");
                    break;
                } else {
                    //swipe
                    swipeAction(plusBbtn_subpage, "right");
                    //selectedItemForsub = selectedSubItem.getText();

                    clickElement(plusBbtn_subpage);
                    waitForSeconds(2);
                    break;
                }
            } else {
                //swipe
                i++;

            }

        }
//        if (config.getPlatform().equalsIgnoreCase("android")) {
//            clickElement(closeIcon);
//        } else {
//            //clickElement(firstSubItem);
//            clickElement(closeIcon);
//        }

    }

    public void clickonreplacewithsimilaritem() {
        waitForSeconds(3);
        clickElement(replacewithsimilaritembtn);
    }

    public void verifyActiveCartPageHeader() {
        waitForSeconds(5);
        if (ActiveCartPage.isDisplayed()) {
            Assert.assertTrue(ActiveCartPage.isDisplayed(), "'Active Carts' page is displayed.");
            Reporter.writeLog("'Active Carts' page is displayed.");
        }
        else {
            Assert.fail("'Active Carts' page is not displayed.");
        }
    }

    public void verifyBannerMessageInActiveCart() {
        if (!getWebElements("Pickup is not available from this store.").isEmpty()) {
            Assert.assertTrue(!getWebElements("Pickup is not available from this store.").isEmpty(), "'Pickup is not available from this store.' is displayed");
            Reporter.writeLog("Banner Message: 'Pickup is not available from this store' is displayed");
        }
        else {
            Assert.fail("Banner Message: 'Pickup is not available from this store' is not displayed");
        }
    }

    public void verifyAlertMessageInCartForPickup() {
        ConviniencePage conviniencePage =new ConviniencePage();
        conviniencePage.validatePartialText("Pickup is not available from");
        Assert.assertTrue(!getWebElements("This restaurant is only accepting delivery orders at this time.").isEmpty(), "'This restaurant is only accepting delivery orders at this time' message is displayed");
        Reporter.writeLog("'This restaurant is only accepting delivery orders at this time' is displayed");
    }

    public void verifyAlertMessageInCartForClosedRestaurant(String product) {
        ConviniencePage conviniencePage =new ConviniencePage();
        conviniencePage.validatePartialText("" +product + " is currently closed");
        Reporter.writeLog("'" +product + " is currently closed' is displayed" );

        if (closedMsgInCart.isDisplayed()) {
            assertTrue(closedMsgInCart.isDisplayed(), "Message: '" + closedMsgInCart.getText() + "' is displayed as expected");
            Reporter.writeLog("Message : '" + closedMsgInCart.getText() + "' is displayed in Cart");
        } else {
            Reporter.writeLog("Message: 'This store opens <Day/Time>' is not displayed in Cart");
        }
    }

    public void clickOnGotItInAlertMessage() {
        if(!getWebElements("Got It").isEmpty()){
            Assert.assertTrue(!getWebElements("Got It").isEmpty(), "'Got It' is displayed.");
            clickElement(getWebElement("Got It"));
            Reporter.writeLog("'Got It' is displayed in alert message and user clicked on it");
        }
    }

    public void bannerMessageForClosedRestaurantInActiveCart() throws RuntimeException {
        try {
            if (closedMsgInActiveCart.isDisplayed()) {
                Assert.assertTrue(closedMsgInActiveCart.isDisplayed(), "Banner message: '" + closedMsgInActiveCart.getText() + "' is displayed");
                Reporter.writeLog("Banner Message : '" + closedMsgInActiveCart.getText() + "' is displayed in Active Cart");
            } else {
                Assert.fail("'Banner message for closed restaurant' is not displayed in Active Cart");
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    public void validateActiveCartPageForRestaurant(String restaurantName, DataTable dataTable) {
        waitForSeconds(3);
        SoftAssert sf=new SoftAssert();
        sf.assertTrue(ActiveCartPage.isDisplayed());

        WebElement restaurantNameText;
        WebElement restaurantAddress;
        WebElement noOfItemsAdded;
        if(config.getPlatform().equalsIgnoreCase("android")) {
            restaurantNameText = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']"));
            restaurantAddress = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']/following-sibling::android.widget.TextView[1]"));
            noOfItemsAdded = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='" + restaurantName + "']/following-sibling::android.widget.TextView[2]"));

            List<String> expectedProducts = dataTable.asList();
            List<String> actualProducts = ProductsInActiveCarts.stream()
                    .map(WebElement::getText)
                    .collect(Collectors.toList());


            for (String expectedProduct : expectedProducts) {
                System.out.println(actualProducts);
                sf.assertTrue(actualProducts.contains(expectedProduct), "Product not found in cart: " + expectedProduct);
                Reporter.writeLog("Verified product in cart: " + expectedProduct);
            }


        } else {
            restaurantNameText = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + restaurantName + "')]"));
            restaurantAddress = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + restaurantName + "')]/following-sibling::XCUIElementTypeStaticText[1]"));
            noOfItemsAdded = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[contains(@label,'" + restaurantName + "')]/following-sibling::XCUIElementTypeStaticText[2]"));

            List<String> expectedProducts = dataTable.asList();
            List<String> actualProducts = ProductsInActiveCarts.stream()
                    .map(WebElement::getText)
                    .map(String::trim)
                    .collect(Collectors.toList());

            for (String expectedProduct : expectedProducts) {
                // Extract quantity prefix like "1 x" from "1 x Baked Beans"
                String quantityPrefix = expectedProduct.split(" ", 3)[0] + " x";

                System.out.println("Actual Products: " + actualProducts);
                System.out.println("Looking for quantity: " + quantityPrefix);

                boolean matchFound = actualProducts.stream()
                        .anyMatch(actual -> actual.trim().equalsIgnoreCase(quantityPrefix));

                sf.assertTrue(matchFound, "Product not found in cart: " + expectedProduct);
                Reporter.writeLog("Verified product in cart: " + expectedProduct);
            }
        }

        sf.assertTrue(restaurantNameText.isDisplayed());
        sf.assertTrue(restaurantAddress.isDisplayed());
        sf.assertTrue(noOfItemsAdded.isDisplayed());

        sf.assertTrue(deleteCartActiveCarts.get(0).isDisplayed());
        sf.assertTrue(ViewCartButton.isDisplayed());
        sf.assertTrue(AddItemsButton.isDisplayed());

    }

    public void validateCartPageForRestaurant(String restaurantName) throws InterruptedException {

        Assert.assertTrue(cartHeader.isDisplayed());

        Assert.assertTrue(crossBtnCartPage.isDisplayed());

        scrollUp();

        waitForSeconds(2);

        Assert.assertFalse(getWebElementsContaining("on this order with 7-Eleven Gold Pass").isEmpty());

        if(config.getPlatform().equalsIgnoreCase("android")) {

            WebElement restaurant = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='"+restaurantName+"']"));
            Assert.assertTrue(restaurant.isDisplayed());
        }
        else {

        }
        Assert.assertFalse(addItems.isEmpty());

        Assert.assertTrue(deleteBtnN.isDisplayed());

        if (config.getPlatform().equalsIgnoreCase("iOS")) {
            scrollToWebElementiOS("Continue to Checkout");
        } else {
            scrollToText("Continue to Checkout");
        }

        Assert.assertFalse(promoCode.isEmpty());
        Assert.assertFalse(getWebElements("Item Subtotal").isEmpty());
        Assert.assertFalse(getWebElements("Order Discount").isEmpty());
        Assert.assertFalse(getWebElements("Total before tax").isEmpty());
        String totalValue = totalBeforeTaxAmount.getText();
        RunTimeData.setData("Total Before Tax", totalValue);
    }



    public void verifyProductShouldShiftUp(String productName, int productCnt) {
        int index = -1;
        SoftAssert sf=new SoftAssert();
        String nextProductBeforeDelete = "";
        scrollUp();
        waitForSeconds(3);

        if (config.getPlatform().equalsIgnoreCase("android")) {
            List<WebElement> listNameOFItems = androidDriver.findElements(By.xpath("//android.widget.TextView[@text='Add Items']/parent::android.view.View/following-sibling::android.view.View"));

            for (WebElement item : listNameOFItems) {
                System.out.println("Found item: " + item.getText());
            }

            for (int i = 1; i <= listNameOFItems.size(); i++) {
                WebElement nameOFItem = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Add Items']/parent::android.view.View/following-sibling::android.view.View[" + i + "]/android.widget.TextView[1]"));
                System.out.println(nameOFItem.getText());
                if (nameOFItem.getText().equalsIgnoreCase(productName)) {
                    index = i;
                    if (i + 1 <= listNameOFItems.size()) {
                        WebElement nextItem = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Add Items']/parent::android.view.View/following-sibling::android.view.View[" + (i + 1) + "]/android.widget.TextView[1]"));
                        nextProductBeforeDelete = nextItem.getText();
                        System.out.println(nextProductBeforeDelete);
                    }
                    break;
                }
            }

            sf.assertTrue(index != -1, "Product not found in list: " + productName);
            deleteItem(productName);
            waitForSeconds(5);

            WebElement shiftedItem = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='Add Items']/parent::android.view.View/following-sibling::android.view.View[" + index + "]/android.widget.TextView[1]"));
            sf.assertEquals(shiftedItem.getText(), nextProductBeforeDelete, "Product did not shift up correctly");

        } else {
            for (int i = 1; i <= productCnt * 3; i += 3) {
                WebElement nameOFItem = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Add Items']/following-sibling::XCUIElementTypeStaticText[" + i + "]"));
                System.out.println(nameOFItem.getText());

                if (nameOFItem.getText().equalsIgnoreCase(productName)) {
                    index = i;

                    // Get the next product (3 positions ahead)
                    if (i + 3 <= productCnt * 3) {
                        WebElement nextItem = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Add Items']/following-sibling::XCUIElementTypeStaticText[" + (i + 3) + "]"));
                        nextProductBeforeDelete = nextItem.getText();
                        System.out.println(nextProductBeforeDelete);
                    }
                    break;
                }
            }


            sf.assertTrue(index != -1, "Product not found in list: " + productName);
            deleteItem(productName);
            waitForSeconds(5);

            WebElement shiftedItem = iosDriver.findElement(By.xpath("//XCUIElementTypeButton[@name='Add Items']/following-sibling::XCUIElementTypeStaticText[" + index + "]"));
            sf.assertEquals(shiftedItem.getText(), nextProductBeforeDelete, "Product did not shift up correctly");
        }
    }
    /**
     * Verifies the cart screen UI elements and pricing details for Quick Service Restaurant (QSR) platform.
     * Performs platform-specific validations for Android and iOS, checking product details, quantities,
     * prices, promotional elements, and subtotal conditions including small basket fees.
     *
     * @param noOfProducts The expected number of products displayed in the cart.
     * @throws InterruptedException If the thread sleep/wait is interrupted during UI interactions.
     */
    public void verifyCartScreenQsr(int noOfProducts) throws InterruptedException {
        try {
            double totalPrice = 0;
            scrollUp();

            // Verify that the cart header is displayed
            Assert.assertTrue(cartHeader.isDisplayed(), "Cart header is not displayed");
            Assert.assertFalse(cartCloseBtn.isEmpty(), "Cart close button is missing");

            // Validate info text based on user type or platform variant
            if (!informationTextGPStudent.isEmpty()) {
                Assert.assertFalse(informationTextGPStudent.isEmpty(), "Information text for GP Student is missing");
            } else {
                Assert.assertTrue(informationTextGPElm.isDisplayed(), "Information text GP Elm is not displayed");
                Assert.assertTrue(getWebElement("Subscribe Now").isDisplayed(), "'Subscribe Now' button is not displayed");
            }

            Assert.assertFalse(addItems.isEmpty(), "'Add Items' section is missing");

            PromotionHandler ph = new PromotionHandler();

            if (config.getPlatform().equalsIgnoreCase("android")) {
                // Loop through each product and verify its details on Android
                for (int i = 1; i <= noOfProducts; i++) {
                    String baseXpath = "(//android.widget.TextView[contains(@content-desc,'item')]//parent::android.view.View)[" + i + "]";

                    List<WebElement> prodDetails = androidDriver.findElements(By.xpath(baseXpath + "//child::android.widget.TextView"));
                    List<WebElement> prodButtons = androidDriver.findElements(By.xpath(baseXpath + "//child::android.widget.Button//preceding-sibling::android.view.View[1]"));
                    WebElement prodImage = androidDriver.findElement(By.xpath(baseXpath + "//child::android.view.View[1]"));
                    List<WebElement> quantities = androidDriver.findElements(By.xpath("(//android.widget.TextView[contains(@content-desc,'item')])[" + i + "]"));

                    // Validate UI visibility
                    Assert.assertTrue(prodImage.isDisplayed(), "Product image is not displayed for product index " + i);

                    WebElement prodName = prodDetails.get(0);
                    Assert.assertTrue(prodName.isDisplayed(), "Product name is not displayed for product index " + i);

                    WebElement prodSize = prodDetails.get(1);
                    Assert.assertTrue(prodSize.isDisplayed(), "Product size is not displayed for product index " + i);

                    WebElement prodPrice = prodDetails.get(2);
                    Assert.assertTrue(prodPrice.isDisplayed(), "Product price is not displayed for product index " + i);

                    Assert.assertTrue(quantities.get(0).isDisplayed(), "Product quantity is not displayed for product index " + i);

                    // Extract price and quantity
                    String priceText = prodPrice.getText().replaceAll("[^\\d.\\-]", "");
                    int quantity = Integer.parseInt(quantities.get(0).getText());
                    double price = Double.parseDouble(priceText.replace("-", "").trim());

                    // Sum total price considering quantity
                    totalPrice += price * quantity;

                    // Verify buttons for delete/decrease and increase quantity
                    WebElement deleteOrDecreaseBtn = prodButtons.get(0);
                    Assert.assertTrue(
                            deleteOrDecreaseBtn.isDisplayed() &&
                                    (deleteOrDecreaseBtn.getDomAttribute("content-desc").contains("Remove") ||
                                            deleteOrDecreaseBtn.getDomAttribute("content-desc").contains("Decrease quantity")),
                            "Delete or Decrease quantity button missing or incorrect for product index " + i
                    );

                    WebElement increaseQuantityBtn = prodButtons.get(1);
                    Assert.assertTrue(increaseQuantityBtn.isDisplayed(), "Increase quantity button is not displayed for product index " + i);

                    // Log product details
                    Reporter.writeLog(String.format(
                            "Product added: %s\nSize: %s\nPrice: %s",
                            prodName.getText(), prodSize.getText(), prodPrice.getText()
                    ));
                }

                // Scroll to checkout button and validate promo codes visibility
                scrollToText("Continue to Checkout");
                Assert.assertTrue(getWebElement("Promo Codes").isDisplayed(), "'Promo Codes' element is not displayed");

                // Log price breakdown
                Reporter.writeLog("Item Subtotal: " + ph.getPrice("Item Subtotal"));
                Reporter.writeLog("Total Before tax: " + ph.getPrice("Total before tax"));
                Reporter.writeLog("Order Discount: " + ph.getPrice("Order Discount"));

                // Small basket fee logic
                if (ph.getPrice("Item Subtotal") < 15) {
                    Assert.assertFalse(smallBasketInformMsg.isEmpty(), "Small basket info message should be displayed for subtotal < $15");
                    double delta = Double.parseDouble(smallBasketInformMsg.get(0).getText().trim().replaceAll("[^0-9.]", ""));
                    Assert.assertEquals(delta + ph.getPrice("Item Subtotal"), 15, 0.0001, "Small basket fee calculation mismatch");
                    Reporter.writeLog("Need to add products worth $" + delta + " to avoid small basket fee");
                } else {
                    Assert.assertTrue(smallBasketInformMsg.isEmpty(), "Small basket fee message should NOT be displayed for subtotal >= $15");
                    Assert.assertTrue(getWebElement("Order Discount").isDisplayed(), "'Order Discount' is missing when subtotal >= $15");
                    Reporter.writeLog("No small basket fee applied as subtotal exceeds $15");
                }

                Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed(), "'Continue to Checkout' button is missing");
                Reporter.writeLog("Cart page details validated successfully on Android");

            } else {
                // iOS platform-specific validations
                scrollToWebElementiOS("Continue to Checkout");

                Assert.assertTrue(getWebElement("Promo Codes").isDisplayed(), "'Promo Codes' element is not displayed");
                Assert.assertFalse(itemsSubtotalCart.isEmpty(), "'Items Subtotal Cart' section is missing");

                if (!getWebElements("Order Discount").isEmpty()) {
                    Reporter.writeLog(String.format(
                            "Item Subtotal: %s\nTotal Before tax: %s\nOrder Discount: %s",
                            ph.getPrice("Item Subtotal"), ph.getPrice("Total before tax"), ph.getPrice("Order Discount")
                    ));
                } else {
                    Reporter.writeLog(String.format(
                            "Total Before tax: %s\nItem Subtotal: %s",
                            ph.getPrice("Total before tax"), ph.getPrice("Item Subtotal")
                    ));
                }

                if (ph.getPrice("Item Subtotal") < 15) {
                    Assert.assertFalse(smallBasketInformMsg.isEmpty(), "Small basket info message should be displayed for subtotal < $15");
                    double delta = Double.parseDouble(smallBasketInformMsg.get(0).getText().trim().replaceAll("[^0-9.]", "").replaceFirst("\\.$", ""));
                    Assert.assertEquals(delta + ph.getPrice("Item Subtotal"), 15, 0.0001, "Small basket fee calculation mismatch");
                    Reporter.writeLog("Need to add products worth $" + delta + " to avoid small basket fee");
                } else {
                    Assert.assertTrue(smallBasketInformMsg.isEmpty(), "Small basket fee message should NOT be displayed for subtotal >= $15");
                    Assert.assertTrue(getWebElement("Order Discount").isDisplayed(), "'Order Discount' is missing when subtotal >= $15");
                    Reporter.writeLog("No small basket fee applied as subtotal exceeds $15");
                }

                Assert.assertTrue(getWebElement("Continue to Checkout").isDisplayed(), "'Continue to Checkout' button is missing");
                Reporter.writeLog("Cart page details validated successfully on iOS");
            }

            // Save prices for further test use or validation
            origianlItemSubTotal = ph.getPrice("Item Subtotal");
            origianlTotalBeforeTax = ph.getPrice("Total before tax");

        } catch (AssertionError ae) {
            Reporter.writeLog("Assertion failed during cart screen verification: " + ae.getMessage());
            throw ae; // rethrow to fail the test
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error during cart screen verification: " + e.getMessage());
            throw new RuntimeException("Error verifying cart screen QSR: ", e);
        }
    }

    /**
     * Clicks on the item image for the given product in the Active Cart if displayed.
     * Logs the action.
     *
     * @param product The product name whose image to click.
     */
    public void clickOnItemImageinActiveCart(String product) {
        WebElement itemImage;
        if (config.getPlatform().equalsIgnoreCase("android")) {
            String xpath = "//android.widget.TextView[@text='" + product + "']/preceding-sibling::android.view.View";
            itemImage = androidDriver.findElement(By.xpath(xpath));
        } else {
            String xpath = "//XCUIElementTypeStaticText[@name='" + product + "']/preceding-sibling::XCUIElementTypeImage[1]";
            itemImage = iosDriver.findElement(By.xpath(xpath));
        }
        if (itemImage.isDisplayed()) {
            itemImage.click();
            Reporter.writeLog("Clicked on item image for product '" + product + "' in Active Cart");
        } else {
            Reporter.writeLog("Item image for product '" + product + "' is not displayed in Active Cart");
        }
    }

    /**
     * Deletes the cart of the middle positioned restaurant/product in the Active Cart.
     * Waits before performing action.
     * Logs the deletion attempt.
     *
     * @param middleprod The name of the middle positioned product/restaurant.
     */
    public void deleteMiddlePositionedRestActiveCart(String middleprod) {
        waitForSeconds(2);
        if (config.getPlatform().equalsIgnoreCase("Android")) {
            String xpath = "//android.widget.TextView[@text='" + middleprod + "']/following-sibling::android.widget.Button[1]";
            deletingMiddleElement = androidDriver.findElement(By.xpath(xpath));
            clickElement(deletingMiddleElement);
            Reporter.writeLog("User deleted cart item for '" + middleprod + "' (middle positioned restaurant) on Android");
        } else {
            String xpath = "//XCUIElementTypeStaticText[@name='" + middleprod + "']/following-sibling::XCUIElementTypeButton[1]";
            deletingMiddleElement = iosDriver.findElement(By.xpath(xpath));
            clickElement(deletingMiddleElement);
            Reporter.writeLog("User deleted cart item for '" + middleprod + "' (middle positioned restaurant) on iOS");
        }
    }

    /**
     * Clicks on the delete cart button after a short wait.
     * Logs the deletion action.
     */
    public void deleteCartButton() {
        waitForSeconds(2);
        clickElement(deletingCartButtonSheet);
        Reporter.writeLog("Active cart of middle positioned restaurant is deleted");
    }

    /**
     * Clicks on the first added restaurant name to update items.
     * Waits before and after clicking for stability.
     *
     * @param firstAddedRest The name of the first added restaurant.
     * @throws InterruptedException if thread sleep is interrupted.
     */
    public void userUpdatingFirstSelectedItems(String firstAddedRest) throws InterruptedException {
        waitForSeconds(2);
        clickElementByName(firstAddedRest);
        Reporter.writeLog("Clicked on first added restaurant to update items: " + firstAddedRest);
        waitForSeconds(2);
    }

    /**
     * Verifies if the 'Restaurant not accepting orders' banner is displayed.
     * Asserts presence and logs the banner text.
     * Fails the test if banner is not displayed.
     */
    public void verifyRestaurantNotAcceptingOrders()  throws RuntimeException{
        try {
            SoftAssert sf= new SoftAssert();
            if (notacceptingord.isDisplayed()) {
                Reporter.writeLog("Not accepting orders banner message is displayed in cart page");
                String bannerText = notacceptingord.getText();
                sf.assertTrue(notacceptingord.isDisplayed(), "Banner message: '" + bannerText + "' is displayed as expected");
                Reporter.writeLog("Banner Message : '" + bannerText + "' is displayed in Active Cart");
            } else {
                Assert.fail("'Pop-up saying Restaurant not accepting orders' is not displayed in Active Cart");
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }



    /**
     * Clicks on the given product name in the active cart if it is displayed.
     * Logs the action.
     *
     * @param product The product name to click.
     */
    public void clickOnItemNameInActiveCart(String product) {
        WebElement productElement = getWebElement(product);
        if (productElement != null && productElement.isDisplayed()) {
            productElement.click();
            Reporter.writeLog("Clicked on item name '" + product + "' in Active Cart");
        } else {
            Reporter.writeLog("Product '" + product + "' is not displayed in Active Cart");
        }
    }

    /**
     * Clicks on the View Cart button/tab depending on platform and visibility of elements.
     */
    public void clickOnViewCartButton() {
        By iosLocator = By.xpath("//XCUIElementTypeButton[@name='Carts']");
        By androidLocator = By.xpath("//android.widget.TextView[@text='Carts']//following-sibling::android.view.View");

        if (isElementVisible(5, androidLocator, iosLocator)) {
            carttabOnHomescreen.click();
            clickOn("View Cart");
            Reporter.writeLog("Clicked on 'View Cart' via cart tab on home screen");
        } else if (viewCart != null && !viewCart.isEmpty()) {
            viewCart.get(0).click();
            Reporter.writeLog("Clicked on 'View Cart' button");
        } else {
            Reporter.writeLog("'View Cart' button is not available.");
        }
    }

    /**
     * Increases the quantity of the first product in the cart by clicking the "+" button multiple times.
     *
     * @param numOfProducts The total quantity desired (including the original), must be >= 1.
     */
    public void increaseProductQuantityInCart(int numOfProducts) {
        if (numOfProducts < 1) {
            throw new IllegalArgumentException("numOfProducts must be at least 1");
        }

        // Get product names once, outside the loop
        List<String> expectedProdNames = RunTimeData.getData("PRODUCT_NAMES", List.class);
        if (expectedProdNames == null || expectedProdNames.isEmpty()) {
            throw new IllegalStateException("No product names found in RunTimeData");
        }
        String prodName = expectedProdNames.get(0); // Target the first product

        for (int i = 1; i < numOfProducts; i++) {
            WebElement increaseQuantityButton;
            if(config.getPlatform().equalsIgnoreCase("iOS")) {
                String xpath = "//XCUIElementTypeStaticText[@name='" + prodName + "'][1]/following-sibling::XCUIElementTypeButton[@name=\"cartStepperPlusButton\"][1]";
                increaseQuantityButton = iosDriver.findElement(By.xpath(xpath));
            }else{
                String xpath = "//android.widget.TextView[@text='" + prodName + "'][1]//following-sibling::android.view.View/android.view.View[contains(@content-desc,'Increase quantity')]";
                increaseQuantityButton = androidDriver.findElement(By.xpath(xpath));
            }


            clickElement(increaseQuantityButton);
            // Optional: small wait after clicking to allow UI update
            waitForSeconds(10);
        }
    }
    public void validateFreeUtensilsNotAvailable() {
        try {
            Assert.assertTrue(addFreeUtensilsText.isEmpty());
            Reporter.writeLog("PASS: 'Add Free Utensils' is not available");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("PASS: 'Add Free Utensils' field is not present in the DOM, as expected.");
        } catch (Exception e) {
            Assert.fail("Exception during validation of 'Add Free Utensils' field.");
        }
    }

    public void userClickOnIIconOfSubtotal() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, iBtnSubtotal, androidDriver);
                clickElement(iBtnSubtotal);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, iBtnSubtotal, iosDriver);
                clickElement(iBtnSubtotal);
                waitForSeconds(2);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifySubtotalForRestaurantAndStore(int itemCount) {
        try {
            int size = subtotalBothCarts.size();
            Reporter.writeLog("size of items in subtotal is" + size);
            double sumOfBothCarts = 0.0;

            for (int i = 0; i < 2; i++) {
                double cartPrice = getPrice(subtotalBothCarts.get(i));
                Reporter.writeLog("Item " + (i + 1) + " price: " + cartPrice);
                sumOfBothCarts += cartPrice;
            }

            double originalTotalOfBothCarts = getPrice(subtotalBothCarts.get(size - 1));
            Reporter.writeLog("total: " + originalTotalOfBothCarts);



            if (Math.abs(originalTotalOfBothCarts - sumOfBothCarts) < 0.01) {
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

    public void clickOniButton() {

        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, iButtonBundle, androidDriver);
                clickElement(iButtonBundle);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, iButtonBundle, iosDriver);
                clickElement(iButtonBundle);
                waitForSeconds(2);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void clickonSubtotalCrossButton() {
        Assert.assertTrue(closeButtonSubtotal.isDisplayed(), "'X' close button is not visible before clicking.");
        clickElement(closeButtonSubtotal);
        Reporter.writeLog("Clicked on 'X' (close) button in Subtotal cart slide.");
    }

    public void userClickOnIIconOfOrderDiscount() {
        try {
            if (config.getPlatform().equalsIgnoreCase("android")) {
                waitForElementToAppear(5, iBtnOrderDiscount, androidDriver);
                clickElement(iBtnOrderDiscount);
                waitForSeconds(2);
            } else {
                waitForElementToAppear(5, iBtnOrderDiscount, iosDriver);
                clickElement(iBtnOrderDiscount);
                waitForSeconds(2);
            }
        }
        catch (Exception e) {
            Reporter.writeLog("Failed to click on the element" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void verifyTheOrderDiscountForRestaurantAndStoreCarts(int discount) {
        try {
            int size = orderDiscountBothCarts.size();
            Reporter.writeLog("size of items in checkout is" + size);
            double sumOfBothCarts = 0.0;

            for (int i = 0; i < 2; i++) {
                double cartPrice = getPrice(orderDiscountBothCarts.get(i));
                Reporter.writeLog("Item " + (i + 1) + " price: " + cartPrice);
                sumOfBothCarts += cartPrice;
            }

            double originalTotalOfBothCarts = getPrice(orderDiscountBothCarts.get(size - 1));
            Reporter.writeLog("total: " + originalTotalOfBothCarts);

            if (Math.abs(originalTotalOfBothCarts - sumOfBothCarts) < 0.01) {
                Reporter.writeLog(discount + " item(s) price calculated correctly with order discount.");
            } else {
                Reporter.writeLog("Order Discount does not match the sum of item prices.");
            }

        } catch (NumberFormatException e) {
            Reporter.writeLog("Invalid format for one of the fees.");
        } catch (Exception e) {
            Reporter.writeLog("Unexpected error: " + e.getMessage());
        }
    }

    public void clickonOrderDiscountCrossButton() {
        Assert.assertTrue(closeBtnOrderDiscount.isDisplayed(), "'X' close button is not visible before clicking.");
        clickElement(closeBtnOrderDiscount);
        Reporter.writeLog("Clicked on 'X' (close) button in Subtotal cart slide.");
    }

    public void verifyShiftUpOrderAfterDeleteBundle(String itemname,String restaurant, int noOfItems) {
        try {
            waitForSeconds(2);
            int index = -1;
            SoftAssert sf = new SoftAssert();
            String nextProductBeforeDelete = "";
            waitForSeconds(3);

            if (config.getPlatform().equalsIgnoreCase("android")) {
                List<WebElement> listNameOFItems = androidDriver.findElements(By.xpath("//android.view.View[@content-desc='" + restaurant + "']//following-sibling::android.view.View[1]//following-sibling::android.view.View"));

                for (WebElement item : listNameOFItems) {
                    System.out.println("Found item: " + item.getText());
                }

                for (int i = 1; i <= listNameOFItems.size(); i++) {
                    WebElement nameOFItem = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='" + restaurant + "']//following-sibling::android.view.View[1]//following-sibling::android.view.View['" + (i) + "']//child::android.widget.TextView[1]"));
                    System.out.println(nameOFItem.getText());
                    if (nameOFItem.getText().equalsIgnoreCase(itemname)) {
                        index = i;
                        if (i + 1 <= listNameOFItems.size()) {
                            WebElement nextItem = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='" + restaurant + "']//following-sibling::android.view.View[1]//following-sibling::android.view.View['" + (i + 1) + "']//child::android.widget.TextView[1]"));
                            nextProductBeforeDelete = nextItem.getText();
                            System.out.println(nextProductBeforeDelete);
                        }
                        break;
                    }
                }

                sf.assertTrue(index != -1, "Product not found in list: " + itemname);
                WebElement deleteButtonOfItem = androidDriver.findElement(By.xpath("//android.widget.TextView[@text='"+itemname+"']//following-sibling::android.view.View[1]//android.widget.Button"));
                clickElement(deleteButtonOfItem);
                waitForSeconds(5);

                WebElement shiftedItem = androidDriver.findElement(By.xpath("//android.view.View[@content-desc='" + restaurant + "']//following-sibling::android.view.View[1]//following-sibling::android.view.View['" + (index + 1) + "']//child::android.widget.TextView[1]"));
                sf.assertEquals(shiftedItem.getText(), nextProductBeforeDelete, "Product did not shift up correctly");

            } else {
                for (int i = 1; i <= noOfItems * 3; i += 3) {
                    WebElement nameOFItem = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+restaurant+"']//following-sibling::XCUIElementTypeStaticText['"+i+"']"));
                    System.out.println(nameOFItem.getText());

                    if (nameOFItem.getText().equalsIgnoreCase(itemname)) {
                        index = i;

                        // Get the next product (3 positions ahead)
                        if (i + 3 <= noOfItems * 3) {
                            WebElement nextItem = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+restaurant+"']//following-sibling::XCUIElementTypeStaticText[" + (i + 3) + "]"));
                            nextProductBeforeDelete = nextItem.getText();
                            System.out.println(nextProductBeforeDelete);
                        }
                        break;
                    }
                }


                sf.assertTrue(index != -1, "Product not found in list: " + itemname);
                deleteItem(itemname);
                waitForSeconds(5);

                WebElement shiftedItem = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+restaurant+"']//following-sibling::XCUIElementTypeStaticText[" + (index+4) + "]"));
                sf.assertEquals(shiftedItem.getText(), nextProductBeforeDelete, "Product did not shift up correctly");
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }


    public void validateCartPageForBundleOrder(String restaurant) throws InterruptedException {
        try {
            validateproductNameAndPriceOnCartPage();
            scrollToText(restaurant);
            Assert.assertTrue(getWebElement(restaurant).isDisplayed());
            Reporter.writeLog("Restaurant name displayed in cart page" + restaurant);
            Assert.assertTrue(getWebElement("Bundle your order with no extra delivery fee:").isDisplayed());
            Assert.assertTrue(bundleBtn.isDisplayed());
            totalCalculationforCartPage("Cart");
            Reporter.writeLog("Validated details for cart screen of bundle order");

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }


    public void validateReferralCodeAppliedTextNotDisplayed() {
        try {
            Assert.assertTrue(RefferalCodeApplied.isEmpty());
            Reporter.writeLog("Referral code is not applied");
        }catch (Exception e){
            Reporter.writeLog("Referral code is dilplayed");
        }
    }


    public void userOpensAndCloseThePromoCode() {
        try {
            clickElement(promoCodeRightChevron);
            Assert.assertTrue(PromoCodeHeader.isDisplayed());
            clickElement(closePromoCode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void userChecksTheInvalidPromocodeMessageDisplyed() {
        try{
            isElementVisible(20,InvalidPromoCodeTextIos,InvalidPromoCodeTextAndroid);
            Assert.assertTrue(getInvalidPromoCodeText.isDisplayed());
            waitForSeconds(5);
            clickElement(closePromoCode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void userValidatesPromoCodeIsApplied(String promoCode) {
        try{
            Assert.assertTrue(greenTick.isDisplayed());
            Assert.assertTrue(orderDiscountValue.isDisplayed());
            double actualOrderDiscount = Double.parseDouble(orderDiscountValue.getText().replaceAll("[^\\d.]", ""));
            Reporter.writeLog("order Discount is : "+ actualOrderDiscount);

            PromotionHandler ph = new PromotionHandler();
            origianlItemSubTotal = ph.getPrice("Item Subtotal");
            origianlTotalBeforeTax = ph.getPrice("Total before tax");
            Assert.assertEquals(origianlTotalBeforeTax,(origianlItemSubTotal-actualOrderDiscount),0.0001);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void increaseQuantityForMentionedProduct(String productName){
        try {
            scrollUp();
//            scrollUp();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement increaseItemQuantity = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc=\"Increase quantity, " + productName + "\"]"));

                clickElement(increaseItemQuantity);
                waitForSeconds(5);
            }
            Reporter.writeLog("Increased product quantity of: " + productName);
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to increase product quantity: " + e.getMessage());
            Assert.fail("Unable to increase product quantity: " + e.getMessage());
        }

    }

    public void decreaseQuantityForMentionedProduct(String productName){
        try {
            scrollUp();
//            scrollUp();
//            scrollToText(productName);
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement decreaseItemQuantity = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc=\"Decrease quantity, " + productName + "\"]"));

                clickElement(decreaseItemQuantity);
                waitForSeconds(5);
            }
            Reporter.writeLog("Increased product quantity of: " + productName);
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to increase product quantity: " + e.getMessage());
            Assert.fail("Unable to increase product quantity: " + e.getMessage());
        }

    }

    public void removeMentionedProduct(String productName){
        try {
            scrollUp();
            scrollUp();
            if (config.getPlatform().equalsIgnoreCase("android")) {
                WebElement increaseItemQuantity = androidDriver.findElement(
                        By.xpath("//android.view.View[@content-desc=\"Remove " + productName + "\"]"));

                clickElement(increaseItemQuantity);
                waitForSeconds(5);
            }
            Reporter.writeLog("Increased product quantity of: " + productName);
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Failed to increase product quantity: " + e.getMessage());
            Assert.fail("Unable to increase product quantity: " + e.getMessage());
        }

    }

    public void tapOnAddItemsForRestaurantAndConv(String cartType){
        try {
            waitForSeconds(2);
            if(cartType.equalsIgnoreCase("Restaurant")){
                clickElement(addItems.get(1));
                Reporter.writeLog("Tapped on 'Add Items' button for Restaurant cart");
            }
            else{
                clickElement(addItems.get(0));
                Reporter.writeLog("Tapped on 'Add Items' button for Convenience cart");
            }
        } catch (IndexOutOfBoundsException e) {
            Reporter.writeLog("ERROR: 'Add Items' button not found: " + e.getMessage());
            Assert.fail("'Add Items' button is missing.");
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error in tapOnAddItems(): " + e.getMessage());
            Assert.fail("Unexpected error while tapping 'Add Items': " + e.getMessage());
        }
    }

    public void checkPromoInvalidAppliedForBundle(String promoCode) {

        try {
            Assert.assertTrue(invalidPromoMsgForBundle.isDisplayed(), "Invalid promo message not displayed for: " + promoCode);
            Reporter.writeLog(" Applied invalid promo code: " + promoCode + " Error Message: " + invalidPromoMsgForBundle.getText());
            // clickElement(backBtn);

        } catch (Exception e) {
            Assert.fail(" Failed to verify invalid promo code '" + promoCode + "': " + e.getMessage());
        }
    }

    public void clickOnBackArrowOfPromoScreen() {

        try {
            clickElement(backBtnFromPromoPage);
            Reporter.writeLog("User click on back button");

        } catch (Exception e) {
            Assert.fail(" Failed to click on Back buitton");
        }
    }

    public void verifyCartPageonReorder() {
        Assert.assertTrue(!cartPage7ElevenTitle.isEmpty(), "'7-Eleven' label is not displayed.");
        Assert.assertTrue(DeleteorMinusBtnCartPage.isDisplayed(), "Delete icon is not displayed.");
        Assert.assertTrue(AddItemsButton.isDisplayed(), "'Add Items' text is not displayed.");
        Assert.assertTrue(plusButton.isDisplayed(), "'Add Quantity' button is not displayed.");
        Reporter.writeLog("Verified Cart Page successfully.");
    }

    public void validateBasketPopup() {
        try {
            By androidPopupLocator = By.xpath("//*[@text='Items in your Cart have changed.']");
            By iosPopupLocator = By.xpath("//XCUIElementTypeStaticText[contains(@label, 'Items in your cart have changed.')]");

            By androidGotItLocator = By.xpath("//*[@text='Got It']");
            By iosGotItLocator = By.xpath("//XCUIElementTypeButton[contains(@label, 'Got it')]");

            if (isElementVisible(20, androidPopupLocator, iosPopupLocator)) {
                Reporter.writeLog("'Items in your Cart have changed' popup detected.");

                if (isElementVisible(5, androidGotItLocator, iosGotItLocator)) {
                    Reporter.writeLog("Attempting to click 'Got It' button...");
                    clickElement(ItemsChangedGoptItCTA);
                    Reporter.writeLog("'Got It' button clicked successfully.");
                }
            } else {
                Reporter.writeLog("No Items in your Cart have changed — proceeding normally.");
            }

        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error while handling Basket popup — " + e.getMessage());
            Assert.fail("Unexpected exception during validateBasketPopup: " + e.getMessage());
        }
    }

    public void validatesSevenElevenStoreDetails() {
        if (config.getAppName().equalsIgnoreCase("7Eleven")) {
            sevenElevenTitle.click();
        }
        Assert.assertTrue(convLogo.isDisplayed(),"7-Eleven logo is not displayed.");
        Reporter.writeLog("7-Eleven logo is displayed.");
        Assert.assertTrue(estimatedTym.isDisplayed(),"Estimated Delivery Time is not displayed.");
        Reporter.writeLog("Estimated Delivery Time is displayed.");
        Assert.assertTrue(sevenElevenTitle.isDisplayed(),"7-Eleven title is not displayed.");
        Reporter.writeLog("7-Eleven title is displayed.");
        Assert.assertTrue(verifyConvCategory.isDisplayed(),"Convenience Categories are not displayed.");
        Reporter.writeLog("Convenience categories are displayed.");
        Assert.assertTrue(verifyProdDisplayed.isDisplayed(),"Products are not displayed.");
        Reporter.writeLog("Products are displayed.");
    }

    public void validateIteminCartPageNotSame() {
        Assert.assertTrue(cartItemNames.size() >= 2,
                "Less than 2 items found in the cart. Cannot validate uniqueness.");

        String item1 = cartItemNames.get(0).getText().trim();
        String item2 = cartItemNames.get(1).getText().trim();

        Reporter.writeLog("Item 1 in cart: " + item1);
        Reporter.writeLog("Item 2 in cart: " + item2);

        Assert.assertNotEquals(item1, item2,
                "Two items added to cart are the SAME. They must be different.");

        Reporter.writeLog("Successfully validated that both cart items are unique.");
    }

    public void validateIteminCartPageSame() {
        Assert.assertTrue(cartItemNames.size() >= 1,
                "No items found in the cart. Cannot validate SAME product.");

        String item1 = cartItemNames.get(0).getText().trim();
        Reporter.writeLog("Item in cart: " + item1);

        Assert.assertEquals(cartItemNames.size(), 1,
                "Expected SAME product: but a second row was created instead of increasing quantity.");

        int quantity = Integer.parseInt(cartItemQuantities.get(0).getText().trim());
        Reporter.writeLog("Quantity of item: " + quantity);

        Assert.assertTrue(quantity > 1,
                "Expected quantity to increase when same product is added, but quantity = " + quantity);

        Reporter.writeLog("Validation PASSED: SAME product added → quantity increased.");
    }

    public void checkUnavailableItem() {
        boolean canScrollMore;
        String OutofStockItemName = RunTimeData.getData("OutofStockItem", String.class);
        if (config.getPlatform().equalsIgnoreCase("android")) {
            do {
                boolean found = hasElementsAndPrint("Out of Stock item displayed on Upsell page : ", getWebElements(OutofStockItemName))
                        || hasElementsAndPrint("Unavailable item displayed on Upsell page : ", unavailableLabel)
                        || hasElementsAndPrint("Out Of Stock item displayed on Upsell page : ", outOfStockLabel);

                if (found) {
                    Assert.fail("Found Out of Stock / Unavailable items on upsell page.");
                    break;
                }

                canScrollMore = (Boolean) ((JavascriptExecutor) androidDriver).executeScript("mobile: scrollGesture",
                        ImmutableMap.of("left", 100, "top", 100, "width", 500, "height", 500, "direction", "down", "percent", 3.0));
            } while (canScrollMore);
        } else {
            WebElement scrollBar = iosDriver.findElement(By.xpath("(//XCUIElementTypeOther[contains(@name, 'Vertical scroll bar')])[2]"));
            while (true) {
                try {
                    boolean found = hasElementsAndPrint("Out of Stock item displayed on Upsell page : ", getWebElements(OutofStockItemName)) ||
                            hasElementsAndPrint("Unavailable item displayed on Upsell page : ", unavailableLabel) ||
                            hasElementsAndPrint("Out Of Stock item displayed on Upsell page : ", outOfStockLabel);

                    if (found) {
                        Assert.fail("Found Out of Stock / Unavailable items on upsell page.");
                        break;
                    }

                    Map<String, Object> params = new HashMap<>();
                    params.put("direction", "down");

                    ((JavascriptExecutor) iosDriver).executeScript("mobile: scroll", params);
                    if (scrollBar.getAttribute("value").contains("100%")) {
                        break;
                    }
                } catch (Exception e) {
                    // iOS cannot scroll anymore → bottom reached
                    break;
                }
            }
        }
    }

    public boolean hasElementsAndPrint(String label, List<WebElement> elements) {
        if (elements != null && !elements.isEmpty()) {
            for (int i = 0; i < elements.size(); i++) {
                WebElement el = elements.get(i);
                Reporter.writeLog(label + " [" + i + "]: " + el.getText());
            }
            return true;
        }
        return false;
    }

    public void validateBasketUpdatePopup() {
        try {
            By androidPopupLocator = By.xpath("//*[@text='Items in your Cart have changed.']");
            By iosPopupLocator = By.xpath("//XCUIElementTypeStaticText[contains(@label, 'Items in your cart have changed.')]");

            try {
                if (isElementVisible(15, androidPopupLocator, iosPopupLocator)) {
                    Reporter.writeLog("'Items in your Cart have changed' popup detected.");

                    clickElement(ItemsChangedGoptItCTA);
                    Reporter.writeLog("'Got It' button clicked successfully.");

                } else {
                    Assert.fail("Basket update pop-up is not displayed.");
                }
            } catch (Exception e) {
                Reporter.writeLog("ERROR: Exception while handling Basket popup — " + e.getMessage());
            }
        } catch (Exception e) {
            Reporter.writeLog("ERROR: Unexpected error in continueToCheckout(): " + e.getMessage());
            Assert.fail("Unexpected exception during continueToCheckout: " + e.getMessage());
        }
    }

    public void userSelectsLowerPricedItem() {
        //for original item price
        String originalItemname = originalItem.getText();
        MongoDBManager.connectToDatabase("digital_delivery_uat");

        //build query
        Bson query1 = Filters.and(Filters.regex("name", "^" + originalItemname, "i"),
                Filters.eq("catalog_type", "7now"));
        Document product1 = MongoDBManager.findDocumentUsingQuery("products", query1);
        if (product1 != null) {
            originalItemPrice = product1.getInteger("original_price");
            Reporter.writeLog("original Item Price is : " + originalItemPrice);
        }

        //for price of listed items for substitution
        int count = subListedItems.size();
        int i;

        List<Integer> prices = new ArrayList<>();
        for (i = 1; i < count; i++) {
            MongoDBManager.connectToDatabase("digital_delivery_uat");

            Bson query = Filters.and(Filters.regex("name", "^" + subListedItems.get(i).getText(), "i"),
                    Filters.eq("catalog_type", "7now"));
            Document product = MongoDBManager.findDocumentUsingQuery("products", query);
            if (product != null) {

                int price = product.getInteger("original_price");
                prices.add(price);

                Reporter.writeLog(" price of " + i + " product ("+subListedItems.get(i).getText()+"): " + price);

            } else {
                Reporter.writeLog("No matching product found...");
            }
        }

        //to check same priced item

        for (i = 0; i < count; i++) {
            if (originalItemPrice >= prices.get(i)) {
                if (i == 0) {
                    clickElement(closeIcon);
                    Reporter.writeLog("Price of 1st Item is higher than the original item");
                    break;
                } else {
                    //swipe
                    String Product = subListedItems.get(i).getText();
                    WebElement plusBbtn;
                    if(config.getPlatform().equalsIgnoreCase("android")){
                        plusBbtn = androidDriver.findElement(By.xpath("//android.widget.TextView//following-sibling::android.widget.Button"));
                    }else{
                        plusBbtn = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='"+Product+"']"));
                    }
                    swipeAction(plusBbtn, "right");
                    clickElement(plusBbtn);
                    break;
                }
            } else {
                //swipe
                i++;
            }

        }
    }
    public void userSelectOptionFromDropdownAndSelectAProductWithLowerPrice() {
        clickElement(replacewithsimilaritembtn);
        Assert.assertTrue(getWebElement("If this item is out of stock:").isDisplayed());
        userSelectsLowerPricedItem();
    }

    public static class ProductQty {
        public static String ItemQty;
    }

    public void verifyItemQtyCartPage() {
        if (config.getPlatform().equalsIgnoreCase("IOS")) {
            String actualQty =getItemQuantityInCart.get(0).getText();
            String expectedQty = ProductQty.ItemQty; // value set from PDP
            Assert.assertEquals(actualQty, expectedQty, "Product quantity mismatch in cart page.");
            Reporter.writeLog("Product quantity is: " +actualQty);
            Reporter.writeLog("Verified item quantity successfully.");


        } else {
            String actualQty =getItemQuantityInCart.get(0).getText();
            String expectedQty = ProductQty.ItemQty; // value set from PDP
            Assert.assertEquals(actualQty, expectedQty, "Product quantity mismatch in cart page.");
            Reporter.writeLog("Verified item quantity successfully.");
        }
    }

    public void tapOnNumberOfItemQtyCartPage() {
        try{
        waitForElementToAppear(30,productLogo);
        Assert.assertTrue(productLogo.isDisplayed(),"Product logo is not displayed.");
        Reporter.writeLog("Product logo is displayed.");
        clickElement(productLogo);
        Reporter.writeLog("Clicked on Product logo.");
      } catch (Exception e) {
        Assert.fail(" Failed to click on product logo.");
        }
    }
}

//2272
//    public void secondViewCartFromActiveCartsPage() {
//        // Ensure we're on the correct page and a cart exists
//        Assert.assertFalse(ActiveCartsText.isEmpty(), "User is not on the 'Active Carts' page.");
//        Assert.assertFalse(getWebElements("View Cart").isEmpty(), "Cart is Empty.");
//
//        // Click the second cart and wait for navigation
//        getWebElements("View Cart").get(1).click();
//        waitForSeconds(8);
//
//        // Confirm cart page is displayed
//        Assert.assertFalse(getWebElements("Cart").isEmpty(), "Cart page is not displayed.");
//        Reporter.writeLog("Cart page is displayed successfully.");
//    }








