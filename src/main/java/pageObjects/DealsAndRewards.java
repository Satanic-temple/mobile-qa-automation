package pageObjects;

import APIUtils.consumerAppAPIHandler;
import base.CommonActions;
import config.Configuration;
import driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import io.restassured.response.Response;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import utils.Reporter;
import utils.ThreadLocalFieldDecorator;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

import static utils.WaitUtils.waitForElementToAppear;
import static utils.WaitUtils.waitForSeconds;


public class DealsAndRewards extends CommonActions {

    private AndroidDriver androidDriver;
    private IOSDriver iosDriver;
    private Configuration config;

    DealsAndRewards() {
        config = Configuration.getInstance().loadConfiguration();
        if(config.getPlatform().equalsIgnoreCase("Android")){
            androidDriver = DriverManager.getAndroidDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(androidDriver, Duration.ofSeconds(10)), this);
        }else {
            iosDriver = DriverManager.getIOSdDriver();
            PageFactory.initElements(new ThreadLocalFieldDecorator(iosDriver, Duration.ofSeconds(10)), this);
        }
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Deals']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Deals']")
    private WebElement deals;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Redeem']")
    @iOSXCUITFindBy(accessibility = "Redeem")
    private WebElement redeem;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='My Rewards']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='My Rewards']")
    private WebElement myRewards;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Show Barcode']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='Show Barcode'])[2]")
    private WebElement showBarcode;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Viewing deals at')]//following-sibling::XCUIElementTypeImage")
    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,'Viewing Deals at')]//following-sibling::android.widget.TextView")
    private WebElement addedAddress;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@label='Change Store']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Change Store']")
    private WebElement changeStorePopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='xmark']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Change Store']//preceding-sibling::android.widget.ImageView")
    private WebElement closeButtonchangeStorePopup;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@label='Nearest Store']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Nearest Store']")
    private List<WebElement> nearestStore;

    @iOSXCUITFindBy(accessibility = "Select Another Store")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select Another Store']")
    private WebElement selectAnotherStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Store address updated']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Store address updated']")
    private List<WebElement> storeAddressUpdatedToastMsg;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeImage[@name='chevron-right']")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='FILTER BY']/following-sibling::android.view.View/parent::android.view.View/child::android.view.View")
    private List<WebElement> addressList;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='FILTER BY']//following-sibling::XCUIElementTypeScrollView[2]//child::XCUIElementTypeOther//child::XCUIElementTypeOther)//child::XCUIElementTypeImage[@name='chevron-right']")
    private List<WebElement> storeList;

    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeStaticText[@name='SUGGESTIONS']//following-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeOther//child::XCUIElementTypeButton)[1]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='SUGGESTIONS']//following-sibling::android.view.View")
    private List<WebElement> selectFirstPostalCode;

    @iOSXCUITFindBy(accessibility = "Confirm Store")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Confirm Store']")
    private WebElement confirmStoreButton;

    @AndroidFindBy(accessibility = "Navigate up")
    @iOSXCUITFindBy(accessibility = "Buttons")
    private WebElement returnRewardBackBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageView")
    @iOSXCUITFindBy(accessibility = "empty-return-reward")
    private WebElement returnRewardErrorImage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='You do not have any rewards eligible for return.']")
    @iOSXCUITFindBy(accessibility = "You do not have any rewards eligible for return.")
    private WebElement returnRewardErrorTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Redeem points for free snacks and goodies']")
    @iOSXCUITFindBy(accessibility = "Redeem points for free snacks and goodies")
    private WebElement returnRewardErrorDescription;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Redeem Now']")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name='Redeem Now'])[last()]")
    private WebElement returnRewardErrorRedeemNowButton;

    @AndroidFindBy(xpath = "//android.widget.TextView[@content-desc='Return Reward']")
    private WebElement returnRewards;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='REWARD YOURSELF']")
    private WebElement clickReturnRewards;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Return this reward?']")
    private List<WebElement> returnRewardsTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Return Reward']//following-sibling::android.widget.Button")
    private WebElement returnRewardsBtn;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Cancel']//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Cancel']")
    private WebElement cancelButton;

    @AndroidFindBy(xpath = "////android.widget.ImageButton[@content-desc='Navigate up']")
    private WebElement backBtn;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc='Close, Button']")
    private WebElement closeBtn;

    @AndroidFindBy(xpath = "////android.view.View[@content-desc='rewards and wallet balance card']//following-sibling::android.view.View[1]//following-sibling::android.widget.TextView[1]")
    private WebElement rewardsPoint;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Redeem Now']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Redeem Now']")
    private WebElement RedeemNow;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Redeem']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Redeem']")
    private WebElement RedeemOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Deals']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Deals']")
    private WebElement dealsTab;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='View Deals']/following-sibling::android.widget.Button[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='View Deals']")
    private WebElement clickviewdeals;
    @AndroidFindBy(xpath = "//android.widget.Button[@content-desc='search']//parent::android.widget.EditText")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Search by Location')]//parent::XCUIElementTypeButton")
    private WebElement searchSuggestionsList;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name='Select Store']")
    private List<WebElement> selectStore;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Search by Location')]")
    private WebElement searchByLocationSearchField;

    @iOSXCUITFindBy(xpath = "((//XCUIElementTypeButton[@name='Show Barcode']//preceding-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeOther[1]//child::XCUIElementTypeScrollView)[2])//child::XCUIElementTypeOther//child::XCUIElementTypeButton[2]")
    @AndroidFindBy(xpath = "(//android.widget.TextView[@text='Show Barcode']//parent::android.view.View//preceding-sibling::android.view.View//child::android.view.View)[2]//child::android.view.View[2]")
    private WebElement categorylistHorizontalElm;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Viewing deals')]//following-sibling::XCUIElementTypeStaticText[2]")
    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Deals']//preceding-sibling::android.widget.TextView")
    private WebElement myPoints;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,'Redeem for')]")
    @AndroidFindBy(xpath = "//android.widget.TextView[(@text,'Redeem for')]")
    private List<WebElement> redeemForPts;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeStaticText[@name='Show My Card']")
    @AndroidFindBy(xpath="//android.widget.TextView[@text='Show My Card']")
    private WebElement showMyCard;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeButton[@name=\"Show My Card\"]//preceding-sibling::XCUIElementTypeScrollView//child::XCUIElementTypeOther)[1]//child::XCUIElementTypeScrollView[2]//child::XCUIElementTypeOther//child::XCUIElementTypeButton[2]")
    @AndroidFindBy(xpath="(//android.widget.TextView[@text='Show My Card']//parent::android.view.View//preceding-sibling::android.view.View//child::android.view.View)[2]//child::android.view.View[2]")
    private WebElement categorylistHorizontalElmSpeedWay;

    @AndroidFindBy(xpath = "//android.view.View[contains(@content-desc,'Store')]")
    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[@name='FILTER BY']//following-sibling::XCUIElementTypeScrollView[2]//child::XCUIElementTypeOther//child::XCUIElementTypeOther)//child::XCUIElementTypeImage[@name='chevron-right']")
    private List<WebElement> storeListSpeedWay;

    @iOSXCUITFindBy(xpath="(//XCUIElementTypeStaticText[contains(@name,'Offer expires')])[1]")
    @AndroidFindBy(xpath="//android.widget.TextView[@text=\"Savings\"]//following-sibling::android.view.View[1]//android.view.View[1]//child::android.view.View[1]")
    private WebElement dealsItem;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[contains(@name,'Redeem for')]")
    @AndroidFindBy(xpath="//android.widget.Button[contains(@text,'Redeem for')]")
    private WebElement confirmRedeem;


    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Sweepstakes & Giveaways\"]")
    @iOSXCUITFindBy(accessibility = "BasicBackNavigation.BarTitle")
    private WebElement sweepstakesAndGiveawaysHeader;

    @AndroidFindBy(accessibility = "Back")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"BasicBackNavigation.BackButton\"]")
    private WebElement BackOnSweepstakesAndGiveaways;

    @AndroidFindBy(accessibility = "Sweepstakes Screen")
    @iOSXCUITFindBy(accessibility = "Sweepstakes Screen")
    private WebElement sweepStakeHeroTileDealsScreen;

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Confirm Store\"]")
    @AndroidFindBy(xpath="//android.widget.ImageView[@content-desc=\"Instant Wins Tap & Match Experience\"]//parent::android.view.View")
    private WebElement heroBannerSwipe;

    @AndroidFindBy(accessibility = "Fuel Gift Card Sweepstakes")
    @iOSXCUITFindBy(accessibility = "Fuel Gift Card Sweepstakes")
    private WebElement purchaseSweepstakeTile;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Redeem Points for Entries\"]")
    @iOSXCUITFindBy(accessibility = "Redeem Points for Entries")
    private WebElement redeemPointsForEntryText;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Daily Entries from Purchase\"]")
    @iOSXCUITFindBy(accessibility = "Daily Entries from Purchase")
    private WebElement dailyEntriesFromPurchaseText;

    @AndroidFindBy(accessibility = "Increase")
    @iOSXCUITFindBy(accessibility = "stepperPlusButton")
    private WebElement increasePointIcon;

    @AndroidFindBy(accessibility = "Decrease")
    @iOSXCUITFindBy(accessibility = "stepperMinusButton")
    private WebElement decreasePointIcon;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Not enough points available.\"]")
    @iOSXCUITFindBy(accessibility = "Not enough points available.")
    private List<WebElement> notEnoughPointsAvailable;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Redeem with\")]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,\"Redeem with\")]")
    private WebElement redeemWithPointsButton;

    @AndroidFindBy(accessibility = "Close")
    @iOSXCUITFindBy(accessibility = "xmark")
    private WebElement closeIcon;

    @AndroidFindBy(xpath = "//android.widget.EditText[@text=\"0\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeTextField[@value=\"0\"]")
    private WebElement pointsTextBox;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"The amount exceeds the daily limit.\"]")
    @iOSXCUITFindBy(accessibility = "The amount exceeds the daily limit.")
    private List<WebElement> exceedsDailyLimitAvailable;

    @iOSXCUITFindBy(accessibility = "Sweepstakes")
    private WebElement SweepstakesText;

    @iOSXCUITFindBy(accessibility = "Delete")
    private WebElement deleteKeyBoardBtn;

    @AndroidFindBy(accessibility = "Monster Lowrider sweepstakes")
    @iOSXCUITFindBy(accessibility = "Monster Lowrider sweepstakes")
    private WebElement purchaseSweepstakeTileSPW;

    @AndroidFindBy(accessibility = "Fifa sweepstakes")
    @iOSXCUITFindBy(accessibility = "Fifa sweepstakes")
    private WebElement pointsSweepstakeTileSPW;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Redeem with\")]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[contains(@name,\"Redeem With\")]")
    private WebElement redeemWithPointsButtonSPW;

    @AndroidFindBy(accessibility = "Open Store Locator")
    @iOSXCUITFindBy(accessibility = "chevron.down")
    private WebElement addressChevronOnDealsPage;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='Select A Store']")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='Select Store']")
    private List<WebElement> selectStoreOnDealsScreen;

    @AndroidFindBy(accessibility = "75 Inch TV Sweepstakes")
    @iOSXCUITFindBy(accessibility = "75 Inch TV Sweepstakes")
    private WebElement pointsSweepstakeTile;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Sweepstakes\")]")
    @iOSXCUITFindBy(accessibility = "Sweepstakes")
    private WebElement sweepstakesTextOnDetailsScreen;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Win a $500 7-Eleven Fuel Gift Card\"]")
    @iOSXCUITFindBy(accessibility = "Win a $500 7-Eleven Fuel Gift Card")
    private WebElement sweepstakesFuelTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"You Could Win a Trip to FIFA Wold Cup 26™ Match\"]")
    @iOSXCUITFindBy(accessibility = "You Could Win a Trip to FIFA Wold Cup 26™ Match")
    private WebElement sweepstakesFifaTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Win a Free Monster Lowrider\"]")
    @iOSXCUITFindBy(accessibility = "Win a Free Monster Lowrider")
    private WebElement sweepstakesMonsterTitleSpw;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Five winners will win a trip to the FIFA quarterfinal match on 7/11/26!\"]")
    @iOSXCUITFindBy(accessibility = "Five winners will win a trip to the FIFA quarterfinal match on 7/11/26!")
    private WebElement sweepstakesFifaSPWTitle;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Expires\")]")
    @iOSXCUITFindBy(accessibility = "Expires 01/01/27")
    private WebElement sweepstakesFuelExpiry;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Expires\")]")
    @iOSXCUITFindBy(accessibility = "Expires 03/03/26")
    private WebElement sweepstakesFifaExpiry;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Expires 01/01/27\"]")
    @iOSXCUITFindBy(accessibility = "Expires 01/01/27")
    private WebElement sweepstakesMonsterExpirySpw;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Expires 03/04/26\"]")
    @iOSXCUITFindBy(accessibility = "Expires 03/04/26")
    private WebElement sweepstakesFifaExpirySpw;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"Total Entries\"]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Total Entries\"]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement sweepstakesTotalEntries;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"DAILY LIMIT:\")]")
    @iOSXCUITFindBy(accessibility = "DAILY LIMIT: 35 ENTRIES")
    private WebElement sweepstakesDailyLimit;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"DAILY LIMIT:\")]")
    @iOSXCUITFindBy(accessibility = "DAILY LIMIT: 10 ENTRIES")
    private WebElement sweepstakesFifaDailyLimit;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"About This Sweepstakes\"]//following-sibling::android.widget.TextView[1]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"About This Sweepstakes\"]//following-sibling::XCUIElementTypeStaticText[1]")
    private WebElement sweepstakesAboutThis;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"See full terms\"]//preceding-sibling::android.widget.TextView[last()]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"How It Works\"]//following-sibling::XCUIElementTypeStaticText[last()]")
    private WebElement sweepstakesLegal;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text=\"How It Works\"]//following-sibling::android.widget.TextView")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"How It Works\"]//following-sibling::XCUIElementTypeStaticText")
    private List<WebElement> howItWorks;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"Show Barcode\")]//following-sibling::android.widget.Button")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Show Barcode\" and @visible='true']")
    private WebElement showBarcodeButton;

    @AndroidFindBy(xpath = "(//android.view.View[@content-desc=\"locked\"])[1]")
    @iOSXCUITFindBy(xpath = "(//XCUIElementTypeButton[@name=\"lock-icon\"])[1]")
    private List<WebElement> lockIconOnRedeem;

    @AndroidFindBy(xpath = "//android.widget.ImageView[@content-desc=\"Added Item\"]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name=\"Stepper Plus\" and @visible='true']")
    private WebElement plusIconForActiveTilesRedeem;

    @AndroidFindBy(xpath = "//android.widget.TextView[contains(@text,\"pts\")]")
    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[contains(@name,\"pts\")]")
    private WebElement availableRedeemPoints;

    public void verifyDealsAndRewardsPage() {
        try {
            waitForElementToAppear(25, deals);
            Assert.assertTrue(deals.isDisplayed(), "Deals hub is not displaying on the page");
            Assert.assertTrue(redeem.isDisplayed(), "Redeem is not displaying on the page");
            Assert.assertTrue(myRewards.isDisplayed(), "My Rewards is not displaying on the page");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void clickOnAddress() {
        try {
            waitForElementToAppear(25, deals);
            Assert.assertTrue(addedAddress.isDisplayed(), "Address is not displayed");
            clickElement(addedAddress);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (ElementClickInterceptedException e) {
            Reporter.writeLog("Unable to click: " + e.getMessage());
        }
    }

    public void validateChangeStorePopup() {
        try {
            waitForElementToAppear(25, changeStorePopup);
            Assert.assertTrue(changeStorePopup.isDisplayed(), "Change Store is not displaying on the page");
            Assert.assertTrue(closeButtonchangeStorePopup.isDisplayed(), "Close button on Change Store popup is not displaying");
            if (!nearestStore.isEmpty()) {
                Assert.assertTrue(nearestStore.get(0).isDisplayed(), "Nearest Store button is not displaying on the page");
            }
            Assert.assertTrue(selectAnotherStore.isDisplayed(), "Select another store button is not displayed");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void clickOnChangeStorePopupButton(String buttonName) {
        try {
            if (buttonName.equalsIgnoreCase(selectAnotherStore.getText())) {
                clickElement(selectAnotherStore);
            } else {
                clickElement(nearestStore.get(0));
            }
            waitForSeconds(3);
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (ElementClickInterceptedException e) {
            Reporter.writeLog("Unable to click: " + e.getMessage());
        }
    }

    public void validateStoreAddressUpdtaedGreenToastMsg() {
        try {
            if(!storeAddressUpdatedToastMsg.isEmpty()) {
                if(storeAddressUpdatedToastMsg.size()==1){
                    Reporter.writeLog("Store address updated toast message is displaying");
                }else{
                    Assert.fail();
                }
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void selectStoreFromTheList() {
        try {
            if(config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(80,storeList.get(0));
                if (!storeList.isEmpty()) {
                    if (storeList.size() >= 2) {
                        waitForElementToAppear(40, addressList.get(1));
                        clickElement(addressList.get(1));
                        waitForElementToAppear(20, confirmStoreButton);
                        clickElement(confirmStoreButton);
                    } else {
                        waitForElementToAppear(40, addressList.get(0));
                        clickElement(addressList.get(0));
                        waitForElementToAppear(20, confirmStoreButton);
                        clickElement(confirmStoreButton);
                    }
                } else {
                    System.out.println("Store list is empty.");
                }
            }else{
                if (!storeListSpeedWay.isEmpty()) {
                    if (storeListSpeedWay.size() >= 2) {
                        clickElement(addressList.get(1));
                        waitForElementToAppear(20, confirmStoreButton);
                        clickElement(confirmStoreButton);
                    } else {
                        clickElement(addressList.get(0));
                        waitForElementToAppear(20, confirmStoreButton);
                        clickElement(confirmStoreButton);
                    }
                } else {
                    System.out.println("Store list is empty.");
                }
            }

        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void selectFirstAddressFromList() {
        try {
            waitForSeconds(2);
            if (!selectFirstPostalCode.isEmpty()) {
                waitForElementToAppear(15, selectFirstPostalCode.get(0));
                clickElement(selectFirstPostalCode.get(0));
                waitForSeconds(3);
            } else {
                Assert.assertTrue(selectFirstPostalCode.get(0).isDisplayed(), "PostalCode is not displaying");
            }
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void enterStoreLocatorInSearch(String storeLocator) {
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
            searchSuggestionsList.click();
            searchByLocationSearchField.sendKeys(storeLocator);
        }
    }

    public void clickOnRedeem() {
        try {
            waitForElementToAppear(5, redeem);
            Assert.assertTrue(redeem.isDisplayed(), "Redeem is not displaying on the page");
            clickElement(redeem);
            if (config.getPlatform().equalsIgnoreCase("ios")) {
            waitForSeconds(15);
            scrollUp();
            scrollUp();
            }
            waitForElementToAppear(10, redeemForPts.get(0));
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void clickOnMyRewards() {
        try {
            waitForElementToAppear(15, myRewards);
            Assert.assertTrue(myRewards.isDisplayed(), "My Rewards is not displaying on the page");
            clickElement(myRewards);
            Reporter.writeLog("Clicked on 'My Rewards'");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void verifyUserGotTheReturnRewardAlert() {
        try {
            if (!returnRewardsTitle.isEmpty()) {
                Reporter.writeLog("'Return this reward?' alert displayed, as expected.");
                Assert.assertTrue(true);
            } else {
                Reporter.writeLog("'Return this reward?' alert is unexpectedly not visible.");
                Assert.fail("'Return this reward?' alert should be visible.");
            }
            Assert.assertEquals(cancelButton.getText(), "Cancel");
            Reporter.writeLog("Cancel button is visible");

            Assert.assertEquals(returnRewardsBtn.getText(), "Return Reward");
            Reporter.writeLog("Return Reward button is visible");

        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Reporter.writeLog("Unexpected exception: " + e.getMessage());
            e.printStackTrace();
            Assert.fail("Test failed due to unexpected exception: " + e.getMessage());
        }
    }

    public void clickOnRedeemNowOption() {
        try {
            waitForElementToAppear(5, RedeemNow);
            clickElement(RedeemNow);
            Reporter.writeLog("RedeemNow option visible to user");
            Assert.assertTrue(RedeemOption.isDisplayed(), "Redeem Now is not displayed.");

        } catch (Exception e) {
            Reporter.writeLog("Failed to verify Redeem Now Button " + e.getMessage());
            Assert.fail("Failed to verify Redeem Now Button");
        }
    }

    public void clickOnViewDealsOption() {
        try {
            waitForElementToAppear(5, clickviewdeals);
            clickElement(clickviewdeals);
            Assert.assertTrue(clickviewdeals.isDisplayed(), "View Deals is not displayed.");
            Reporter.writeLog("View Deals is displayed.");
        } catch (Exception e) {
            Reporter.writeLog("Failed to verify View Deals Button " + e.getMessage());
        }
    }

    public void clickOnReturnReward() {
        waitForElementToAppear(10, returnRewards);
        Assert.assertTrue(returnRewards.isDisplayed());
        Reporter.writeLog("Return Rewards button is displayed");
        clickElement(returnRewards);
        Reporter.writeLog(" User is navigated to Return Rewards");

    }

    public void clickOnRewardToReturnOption() {
        waitForElementToAppear(10, clickReturnRewards);
        Assert.assertTrue(clickReturnRewards.isDisplayed());
        Reporter.writeLog("Return Rewards screen appeared");
        clickElement(clickReturnRewards);
        Reporter.writeLog("Return Rewards screen appeared");

    }

    public void clickOnReturnRewardBtn() {
        waitForElementToAppear(10, returnRewardsBtn);
        Assert.assertTrue(returnRewardsBtn.isDisplayed());
        Reporter.writeLog("Return Rewards screen appeared");
        clickElement(returnRewardsBtn);
        Reporter.writeLog("Return Rewards screen appeared");

    }

    public void addAnyDealsItem() {
        try{
            waitForElementToAppear(10,dealsItem);
            dealsItem.click();
            waitForElementToAppear(10,showBarcode);
            Assert.assertTrue(showBarcode.isDisplayed(),"Show barcode option not displayed in selected deals item");
            showBarcode.click();
            Reporter.writeLog("Navigated to barcode page after clicking on show barcode in deals item");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to show barcode page in deals and rewards tab" +e.getMessage());
            throw new RuntimeException(e);
        }
    }
    @iOSXCUITFindBy(xpath="//XCUIElementTypeImage[@name='chevron.down']")
    @AndroidFindBy(xpath="dummy")
    private WebElement downarrow;
    public void clickondownarrow() {
        downarrow.click();
    }

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"SEActionSheet.ButtonView\" and @label=\"Select Another Store\"]")
    @AndroidFindBy(xpath="dummy")
    private WebElement selectstore;
    public void selectastore() {
        selectstore.click();
    }

    @iOSXCUITFindBy(xpath="//XCUIElementTypeButton[@name=\"Confirm Store\"]")
    @AndroidFindBy(xpath="dummy")
    private WebElement confirmbutton;
    public void cnfrm() {
        confirmbutton.click();
    }

    public void confirmRedeem() {
        waitForElementToAppear(5, confirmRedeem);
        clickElement(confirmRedeem);
        waitForSeconds(3);
    }
    public void userClickOnSweepStakeHeroTileFromDealsScreen() {
        waitForSeconds(10);
       // userSwipesLeftHeroTileOnDealsScreen();
        clickElement(sweepStakeHeroTileDealsScreen);
        waitForElementToAppear(5, sweepstakesAndGiveawaysHeader);
        String sweepstakesAndGiveawaysHeaderText = sweepstakesAndGiveawaysHeader.getText().toLowerCase();
        Assert.assertTrue(sweepstakesAndGiveawaysHeaderText.contains("sweepstakes & giveaways"),
                "Expected 'Header should be'" + sweepstakesAndGiveawaysHeaderText + "'");
        Reporter.writeLog("Sweepstakes & Giveaways header is visible");

        clickElement(BackOnSweepstakesAndGiveaways);

        waitForElementToAppear(5, deals);
        Assert.assertTrue(deals.isDisplayed(),
                "Expected 'Deals screen is displayed'");
        Reporter.writeLog("Deals screen is displayed");
    }


    public void userSwipesLeftHeroTileOnDealsScreen() {
        if (config.getPlatform().equalsIgnoreCase("android")) {
            int maxRetries = 5;
            int retryCount = 0;
            swipeHorizontallyAndroid(heroBannerSwipe, "left");
            while (retryCount < maxRetries) {
                if(!sweepStakeHeroTileDealsScreen.isDisplayed()){
                    swipeHorizontallyAndroid(heroBannerSwipe, "left");
                    retryCount++;
                    waitForSeconds(2);
                }
            }
            waitForSeconds(2);
            clickElement(sweepStakeHeroTileDealsScreen);
            waitForSeconds(10);
//        } else {
////
//            WebElement element;
//            int maxSwipes = 6;
//            boolean found = false;
//            for (int i = 0; i < maxSwipes; i++) {
//                try {
//                    element = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='" + subcategory + " selected']"));
////                    }
//                    Point location = element.getLocation();
//                    int elementX = location.getX();
//                    Dimension screenSize = iosDriver.manage().window().getSize();
//                    int screenWidth = screenSize.getWidth();
//                    System.out.println("Element X: " + elementX + ", Screen width: " + screenWidth);
//                    if (elementX >= 0 && elementX <= screenWidth) {
//                        element.click();
//                        found = true;
//                        break;
//                    }
//                } catch (org.openqa.selenium.NoSuchElementException | ElementClickInterceptedException e) {
//
//                }
//
//                WebElement scrollSection = iosDriver.findElement(By.xpath("//XCUIElementTypeStaticText[@name='Search']//parent::XCUIElementTypeButton//following-sibling::XCUIElementTypeScrollView[1]")); // or your specific section
//                swipeHorizontallyIOS(scrollSection,"left");
//            }
//            if (!found) {
//                throw new RuntimeException("Subcategory '" + subcategory + "' not found on screen.");
//            }
//        }
        }

}
    public void clickOnSweepstakesHeroTile() {
        try{
//            if (config.getPlatform().equalsIgnoreCase("ios")) {
//                waitForSeconds(15);
//                scrollUp();
//                scrollUp();
//            }
            waitForSeconds(5);
            clickElement(sweepStakeHeroTileDealsScreen);
            waitForElementToAppear(5, sweepstakesAndGiveawaysHeader);
            Reporter.writeLog("Sweepstakes & Giveaways header is visible");
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnPurchaseSweepstakes() {
        try{
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                waitForSeconds(15);
                scrollUp();
                scrollUp();
            }

            waitForSeconds(5);
            if(config.getAppName().equalsIgnoreCase("7Eleven")) {
                clickElement(purchaseSweepstakeTile);
                waitForElementToAppear(5, redeemPointsForEntryText);
                String redeemPointsForEntryTexts = redeemPointsForEntryText.getText().toLowerCase();
                Assert.assertTrue(redeemPointsForEntryTexts.contains("redeem points for entries"),
                        "Expected 'Header should be'" + redeemPointsForEntryTexts + "'");
                Reporter.writeLog("Redeem points for entry text is visible");
            }
            else{
                clickElement(purchaseSweepstakeTileSPW);
                waitForElementToAppear(5, redeemPointsForEntryText);
                String redeemPointsForEntryTexts = redeemPointsForEntryText.getText().toLowerCase();
                Assert.assertTrue(redeemPointsForEntryTexts.contains("redeem points for entries"),
                        "Expected 'Header should be'" + redeemPointsForEntryTexts + "'");
                Reporter.writeLog("Redeem points for entry text is visible");
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnIncreaseIconOnSweepstakesDetailsScreenToVerifyNotEnoughPoints(int noOfPoints) {
        try{
            for(int i =0; i<=noOfPoints; i++){
                clickElement(increasePointIcon);
                if(!notEnoughPointsAvailable.isEmpty()){
                    waitForElementToAppear(5, notEnoughPointsAvailable.get(0));
                    String notEnoughPointsAvailableErrorText = notEnoughPointsAvailable.get(0).getText().toLowerCase();
                    Assert.assertTrue(notEnoughPointsAvailableErrorText.contains("not enough points available."),
                            "Expected 'Text should be'" + notEnoughPointsAvailableErrorText + "'");
                    Reporter.writeLog("Not enough points available error text is visible");

                    Assert.assertTrue(redeemWithPointsButton.isDisplayed(), "Redeem with points button is disabled");
                    Reporter.writeLog("Redeem with points button is disabled");
                    break;
                }
            }


        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnCloseIcon() {
        waitForElementToAppear(5, closeIcon);
        clickElement(closeIcon);
        waitForSeconds(3);
    }

    public void enterNumberOfEntriesUsingKeyboardToVerifyNotEnoughPoints(String numberOfEntries) {
        try{
            clickElement(pointsTextBox);
            if(config.getPlatform().equalsIgnoreCase("android")){
                typeText2(pointsTextBox,numberOfEntries);
                androidDriver.hideKeyboard();
            }else{
                for (char digit : numberOfEntries.toCharArray()) {
                    String xpath = "//XCUIElementTypeKey[@name='" + digit + "']";
                    iosDriver.findElement(By.xpath(xpath)).click();
                }
                iosDriver.switchTo()
                        .activeElement()
                        .sendKeys(Keys.ARROW_RIGHT);
                clickElement(deleteKeyBoardBtn);
                clickElement(SweepstakesText);
            }
            if(!notEnoughPointsAvailable.isEmpty()){
                waitForElementToAppear(5, notEnoughPointsAvailable.get(0));
                String notEnoughPointsAvailableErrorText = notEnoughPointsAvailable.get(0).getText().toLowerCase();
                Assert.assertTrue(notEnoughPointsAvailableErrorText.contains("not enough points available."),
                        "Expected 'Text should be'" + notEnoughPointsAvailableErrorText + "'");
                Reporter.writeLog("Not enough points available error text is visible");

                Assert.assertTrue(redeemWithPointsButton.isDisplayed(), "Redeem with points button is disabled");
                Reporter.writeLog("Redeem with points button is disabled");
            }
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnDecreaseIconOnSweepstakesDetailsScreen() {
        try{
            for(int i =0; i<=10; i++){
                clickElement(decreasePointIcon);
                if(notEnoughPointsAvailable.isEmpty()){
                    Reporter.writeLog("Not enough points available error text is not visible");
                    Assert.assertTrue(redeemWithPointsButtonSPW.isDisplayed(), "Redeem with points button is Enabled");
                    Reporter.writeLog("Redeem with points button is Enabled");
                    break;
                }
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnIncreaseIconOnSweepstakesDetailsScreenToVerifyDailyLimitReached(int noOfPoints) {
        try{
            for(int i =0; i<=noOfPoints; i++){
                clickElement(increasePointIcon);
                if(!exceedsDailyLimitAvailable.isEmpty()){
                    waitForElementToAppear(5, exceedsDailyLimitAvailable.get(0));
                    String exceedsDailyLimitErrorText = exceedsDailyLimitAvailable.get(0).getText().toLowerCase();
                    Assert.assertTrue(exceedsDailyLimitErrorText.contains("the amount exceeds the daily limit."),
                            "Expected 'Text should be'" + exceedsDailyLimitErrorText + "'");
                    Reporter.writeLog("Not enough points available error text is visible");

                    Assert.assertTrue(redeemWithPointsButton.isDisplayed(), "Redeem with points button is disabled");
                    Reporter.writeLog("Redeem with points button is disabled");
                    break;
                }
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void enterNumberOfEntriesUsingKeyboardToVerifyDailyLimitReached(String numberOfEntries) {
        try{
            clickElement(pointsTextBox);
            if(config.getPlatform().equalsIgnoreCase("android")){
                typeText2(pointsTextBox,numberOfEntries);
                androidDriver.hideKeyboard();
            }else{
                for (char digit : numberOfEntries.toCharArray()) {
                    String xpath = "//XCUIElementTypeKey[@name='" + digit + "']";
                    iosDriver.findElement(By.xpath(xpath)).click();
                }
                iosDriver.switchTo()
                        .activeElement()
                        .sendKeys(Keys.ARROW_RIGHT);
                clickElement(deleteKeyBoardBtn);
                clickElement(SweepstakesText);
            }

            if(!exceedsDailyLimitAvailable.isEmpty()){
                waitForElementToAppear(5, exceedsDailyLimitAvailable.get(0));
                String exceedsDailyLimitErrorText = exceedsDailyLimitAvailable.get(0).getText().toLowerCase();
                Assert.assertTrue(exceedsDailyLimitErrorText.contains("the amount exceeds the daily limit."),
                        "Expected 'Text should be'" + exceedsDailyLimitErrorText + "'");
                Reporter.writeLog("Not enough points available error text is visible");

                Assert.assertTrue(redeemWithPointsButton.isDisplayed(), "Redeem with points button is disabled");
                Reporter.writeLog("Redeem with points button is disabled");
            }
        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void clickOnDecreaseIconOnSweepstakesDetailsScreenToVerifyDailyLimitReached() {
        try{
            for(int i =0; i<=10; i++){
                clickElement(decreasePointIcon);
                if(exceedsDailyLimitAvailable.isEmpty()){
                    Reporter.writeLog("The amount exceeds the daily limit error text is not visible");
                    Assert.assertTrue(redeemWithPointsButtonSPW.isDisplayed(), "Redeem with points button is Enabled");
                    Reporter.writeLog("Redeem with points button is Enabled");
                    break;
                }
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userSelectStoreIfNotAdded(String address) {
        if (!selectStoreOnDealsScreen.isEmpty()) {
            if(config.getPlatform().equalsIgnoreCase("android")) {
                clickElement(addressChevronOnDealsPage);
                clickElement(selectAnotherStore);
                enterStoreLocatorInSearch(address);
                selectFirstAddressFromList();
                selectStoreFromTheList();
            } else {
                clickElement(addressChevronOnDealsPage);
                clickElement(selectAnotherStore);
                enterStoreLocatorInSearch(address);
                selectFirstAddressFromList();
                selectStoreFromTheList();
            }
        }
    }

    // Return Reward Error Screen Methods
    public void isReturnRewardErrorImageDisplayed() {
        Assert.assertTrue(returnRewardErrorImage.isDisplayed(),
                "Return Reward Error Image is not displayed");
        Reporter.writeLog("Return Reward Error Image is displayed");
    }

    public void isReturnRewardErrorTitleDisplayed() {
        Assert.assertTrue(returnRewardErrorTitle.isDisplayed(),
                "Return Reward Error Title is not displayed");
        Reporter.writeLog("Return Reward Error Title is displayed");
    }

    public void isReturnRewardErrorDescriptionDisplayed() {
        Assert.assertTrue(returnRewardErrorDescription.isDisplayed(),
                "Return Reward Error Description is not displayed");
        Reporter.writeLog("Return Reward Error Description is displayed");
    }

    public void isReturnRewardErrorRedeemNowButtonDisplayed() {
        Assert.assertTrue(returnRewardErrorRedeemNowButton.isDisplayed(),
                "Return Reward Error Redeem Now Button is not displayed");
        Reporter.writeLog("Return Reward Error Redeem Now Button is displayed");
    }

    public void closeReturnRewardScreen() {
        try {
            waitForElementToAppear(10, returnRewardBackBtn);
            Assert.assertTrue(returnRewardBackBtn.isDisplayed(), "Return Reward Back button is not displayed");
            clickElement(returnRewardBackBtn);
            Reporter.writeLog("Clicked on Return Reward Back button to close the screen");
        } catch (NoSuchElementException e) {
            Reporter.writeLog("Element not found: " + e.getMessage());
        } catch (ElementClickInterceptedException e) {
            Reporter.writeLog("Unable to click: " + e.getMessage());
        } catch (AssertionError e) {
            Reporter.writeLog("Assertion failed: " + e.getMessage());
        }
    }

    public void clickOnPointsSweepstakes() {
        try{
            if (config.getPlatform().equalsIgnoreCase("ios")) {
                waitForSeconds(15);
                scrollUp();
                scrollUp();
            }
            waitForSeconds(5);
            if(config.getAppName().equalsIgnoreCase("7Eleven")) {
                clickElement(pointsSweepstakeTile);
                waitForElementToAppear(5, dailyEntriesFromPurchaseText);
                String redeemPointsForEntryTexts = dailyEntriesFromPurchaseText.getText().toLowerCase();
                Assert.assertTrue(redeemPointsForEntryTexts.contains("daily entries from purchase"),
                        "Expected 'Text should be'" + redeemPointsForEntryTexts + "'");
                Reporter.writeLog("Daily entries from purchase text is visible");
            }
            else{
                clickElement(pointsSweepstakeTileSPW);
                waitForElementToAppear(5, dailyEntriesFromPurchaseText);
                String redeemPointsForEntryTexts = dailyEntriesFromPurchaseText.getText().toLowerCase();
                Assert.assertTrue(redeemPointsForEntryTexts.contains("daily entries from purchase"),
                        "Expected 'Test should be'" + redeemPointsForEntryTexts + "'");
                Reporter.writeLog("Daily entries from purchase text is visible");
            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        }
    }
    public void validateThePointsDetailsOnSweepstakesDetailsScreen(String mobNumber) {
        try{
            waitForSeconds(5);
            Response response = consumerAppAPIHandler.getSweepStakesResponse(mobNumber);
            System.out.println("Status _ " + response.getStatusCode());
            Assert.assertEquals(response.getStatusCode(), 200);

            Map<String, Object> game =
                    response.jsonPath()
                            .getMap("find { it.game_slug == '500_fuel_giftcard' }");
            String titleTextAPI =(String) game.get("title");

            if(config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(5, sweepstakesTextOnDetailsScreen);
                String sweepstakesText = sweepstakesTextOnDetailsScreen.getText().toLowerCase();
                Assert.assertTrue(sweepstakesText.contains("sweepstakes"),
                        "Expected 'Text should be'" + sweepstakesText + "'");
                Reporter.writeLog("Sweepstakes text is visible");

                //Title validation
                waitForElementToAppear(5, sweepstakesFuelTitle);
                String sweepstakesTitleText = sweepstakesFuelTitle.getText().trim();
                Assert.assertEquals(sweepstakesTitleText, titleTextAPI,
                        "Sweepstakes title mismatch between UI and API");
                Reporter.writeLog("Sweepstakes title text is visible and matches API");

                //Expiry Date validation
                String expiryAPI = response.jsonPath()
                        .getString("find { it.game_slug == '500_fuel_giftcard' }.ends");
                LocalDateTime apiDate = LocalDateTime.parse(expiryAPI);
                String expectedUIText = "Expires " +
                        apiDate.format(DateTimeFormatter.ofPattern("MM/dd/yy"));
                String actualUIText = sweepstakesFuelExpiry.getText().trim();
                Assert.assertEquals(actualUIText, expectedUIText,
                        "Expiry date mismatch between API and UI");

                //Total Entries
                waitForElementToAppear(5, sweepstakesTotalEntries);
                String sweepstakesTotalEntriesText = sweepstakesTotalEntries.getText().toLowerCase();
                Assert.assertTrue(sweepstakesTotalEntriesText.contains("0"),
                        "Expected 'Text should be'" + sweepstakesTotalEntriesText + "'");
                Reporter.writeLog("Sweepstakes Total Entries is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                scrollToText("DAILY LIMIT: 35 ENTRIES");
                }
                else {
                    scrollToText("DAILY LIMIT: 35 ENTRIES");
                }

                //Total Entries
                waitForElementToAppear(5, sweepstakesDailyLimit);
                String sweepstakesDailyLimitText = sweepstakesDailyLimit.getText().toLowerCase();
                System.out.println(sweepstakesDailyLimit.getText().toLowerCase());
//                Assert.assertTrue(sweepstakesTotalEntriesText.contains("daily limit: 35 entries"),
//                        "Expected 'Text should be'" + sweepstakesDailyLimitText + "'");
                Reporter.writeLog("Sweepstakes Daily Limit is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("How It Works");
                }
                else {
                    scrollToWebElementiOS("How It Works");
                }

                // About This Sweepstakes validation
                waitForElementToAppear(5, sweepstakesAboutThis);
                String sweepstakesAboutText = sweepstakesAboutThis.getText().trim();
                String longDescriptionAPI = response.jsonPath()
                        .getString("find { it.game_slug == '500_fuel_giftcard' }.long_description");
                Assert.assertEquals(sweepstakesAboutText, longDescriptionAPI,
                        "About This Sweepstakes text mismatch between UI and API");
                Reporter.writeLog("About This Sweepstakes text matches API");

                if(config.getPlatform().equalsIgnoreCase("ios")) {
                    scrollToWebElementiOS("See full terms");
                }
                else{
                    scrollToText("See full terms");
                }

                validateHowItWorksSection(response, "500_fuel_giftcard");

                // Wait for legal text element
                waitForElementToAppear(5, sweepstakesLegal);
                String uiLegalText = sweepstakesLegal.getText().trim();

                String apiLegalText = response.jsonPath()
                        .getString("find { it.game_slug == '500_fuel_giftcard' }.how_it_works.legal_text");

                uiLegalText = uiLegalText.replaceAll("\\s+", " ").trim();
                apiLegalText = apiLegalText.replaceAll("\\s+", " ").trim();

                Assert.assertEquals(uiLegalText, apiLegalText,
                        "Legal text mismatch between UI and API");
                Reporter.writeLog("Legal text matches API successfully");

                Assert.assertTrue(redeemWithPointsButton.isDisplayed(), "Redeem with points button is disabled");
                Reporter.writeLog("Redeem with points button is disabled");

            }


        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void validateThePointsDetailsOnSweepstakesDetailsScreenSpeedWay(String mobNumber) {
        try{
            waitForSeconds(5);
            Response response = consumerAppAPIHandler.getSweepStakesResponse(mobNumber);
            System.out.println("Status _ " + response.getStatusCode());
            Assert.assertEquals(response.getStatusCode(), 200);

            Map<String, Object> game =
                    response.jsonPath()
                            .getMap("find { it.game_slug == 'monster_lowrider_spw' }");
            String titleTextAPI =(String) game.get("title");

                waitForElementToAppear(5, sweepstakesTextOnDetailsScreen);
                String sweepstakesText = sweepstakesTextOnDetailsScreen.getText().toLowerCase();
                Assert.assertTrue(sweepstakesText.contains("sweepstakes"),
                        "Expected 'Text should be'" + sweepstakesText + "'");
                Reporter.writeLog("Sweepstakes text is visible");

                //Title validation
                waitForElementToAppear(5, sweepstakesMonsterTitleSpw);
                String sweepstakesTitleText = sweepstakesMonsterTitleSpw.getText().trim();
                Assert.assertEquals(sweepstakesTitleText, titleTextAPI,
                        "Sweepstakes title mismatch between UI and API");
                Reporter.writeLog("Sweepstakes title text is visible and matches API");

                //Expiry Date validation
                String expiryAPI = response.jsonPath()
                        .getString("find { it.game_slug == 'monster_lowrider_spw' }.ends");
                LocalDateTime apiDate = LocalDateTime.parse(expiryAPI);
                String expectedUIText = "Expires " +
                        apiDate.format(DateTimeFormatter.ofPattern("MM/dd/yy"));
                String actualUIText = sweepstakesMonsterExpirySpw.getText().trim();
                Assert.assertEquals(actualUIText, expectedUIText,
                        "Expiry date mismatch between API and UI");

                //Total Entries
                waitForElementToAppear(5, sweepstakesTotalEntries);
                String sweepstakesTotalEntriesText = sweepstakesTotalEntries.getText().toLowerCase();
                Assert.assertTrue(sweepstakesTotalEntriesText.contains("0"),
                        "Expected 'Text should be'" + sweepstakesTotalEntriesText + "'");
                Reporter.writeLog("Sweepstakes Total Entries is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("DAILY LIMIT: 35 ENTRIES");
                }
                else {
                    scrollToText("DAILY LIMIT: 35 ENTRIES");
                }

                //Total Entries
                waitForElementToAppear(5, sweepstakesDailyLimit);
                String sweepstakesDailyLimitText = sweepstakesDailyLimit.getText().toLowerCase();
                System.out.println(sweepstakesDailyLimit.getText().toLowerCase());
//                Assert.assertTrue(sweepstakesTotalEntriesText.contains("daily limit: 35 entries"),
//                        "Expected 'Text should be'" + sweepstakesDailyLimitText + "'");
                Reporter.writeLog("Sweepstakes Daily Limit is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("How It Works");
                }
                else {
                    scrollToWebElementiOS("How It Works");
                }

                // About This Sweepstakes validation
                waitForElementToAppear(5, sweepstakesAboutThis);
                String sweepstakesAboutText = sweepstakesAboutThis.getText().trim();
                String longDescriptionAPI = response.jsonPath()
                        .getString("find { it.game_slug == 'monster_lowrider_spw' }.long_description");
                Assert.assertEquals(sweepstakesAboutText, longDescriptionAPI,
                        "About This Sweepstakes text mismatch between UI and API");
                Reporter.writeLog("About This Sweepstakes text matches API");

                if(config.getPlatform().equalsIgnoreCase("ios")) {
                    scrollToWebElementiOS("See full terms");
                }
                else{
                    scrollToText("See full terms");
                }

                //validateHowItWorksSection(response, "monster_lowrider_spw");

                // Wait for legal text element
                waitForElementToAppear(5, sweepstakesLegal);
                String uiLegalText = sweepstakesLegal.getText().trim();

                String apiLegalText = response.jsonPath()
                        .getString("find { it.game_slug == 'monster_lowrider_spw' }.how_it_works.legal_text");

                uiLegalText = uiLegalText.replaceAll("\\s+", " ").trim();
                apiLegalText = apiLegalText.replaceAll("\\s+", " ").trim();

                Assert.assertEquals(uiLegalText, apiLegalText,
                        "Legal text mismatch between UI and API");
                Reporter.writeLog("Legal text matches API successfully");

                Assert.assertTrue(redeemWithPointsButton.isDisplayed(), "Redeem with points button is disabled");
                Reporter.writeLog("Redeem with points button is disabled");



        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public void validateThePurchaseDetailsOnSweepstakesDetailsScreen(String mobNumber) {
        try{
            waitForSeconds(5);
            Response response = consumerAppAPIHandler.getSweepStakesResponse(mobNumber);
            System.out.println("Status _ " + response.getStatusCode());
            Assert.assertEquals(response.getStatusCode(), 200);

            Map<String, Object> game =
                    response.jsonPath()
                            .getMap("find { it.game_slug == 'fifa_2026_p1' }");
            String titleTextAPI =(String) game.get("title");

            if(config.getAppName().equalsIgnoreCase("7Eleven")) {
                waitForElementToAppear(5, sweepstakesTextOnDetailsScreen);
                String sweepstakesText = sweepstakesTextOnDetailsScreen.getText().toLowerCase();
                Assert.assertTrue(sweepstakesText.contains("sweepstakes"),
                        "Expected 'Text should be'" + sweepstakesText + "'");
                Reporter.writeLog("Sweepstakes text is visible");

                //Title validation
                waitForElementToAppear(5, sweepstakesFifaTitle);
                String sweepstakesTitleText = sweepstakesFifaTitle.getText().trim();
                Assert.assertEquals(sweepstakesTitleText, titleTextAPI,
                        "Sweepstakes title mismatch between UI and API");
                Reporter.writeLog("Sweepstakes title text is visible and matches API");

                //Expiry Date validation
                String expiryAPI = response.jsonPath()
                        .getString("find { it.game_slug == 'fifa_2026_p1' }.ends");
                LocalDateTime apiDate = LocalDateTime.parse(expiryAPI);
                String expectedUIText = "Expires " +
                        apiDate.format(DateTimeFormatter.ofPattern("MM/dd/yy"));
                String actualUIText = sweepstakesFifaExpiry.getText().trim();
                Assert.assertEquals(actualUIText, expectedUIText,
                        "Expiry date mismatch between API and UI");

                //Total Entries
                waitForElementToAppear(5, sweepstakesTotalEntries);
                String sweepstakesTotalEntriesText = sweepstakesTotalEntries.getText().toLowerCase();
                Assert.assertTrue(sweepstakesTotalEntriesText.contains("0"),
                        "Expected 'Text should be'" + sweepstakesTotalEntriesText + "'");
                Reporter.writeLog("Sweepstakes Total Entries is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("DAILY LIMIT: 10 ENTRIES");
                }
                else {
                    scrollToText("DAILY LIMIT: 10 ENTRIES");
                }

                //Total Entries
                waitForElementToAppear(5, sweepstakesFifaDailyLimit);
                String sweepstakesDailyLimitText = sweepstakesFifaDailyLimit.getText().toLowerCase();
//                Assert.assertTrue(sweepstakesTotalEntriesText.contains("daily limit: 35 entries"),
//                        "Expected 'Text should be'" + sweepstakesDailyLimitText + "'");
                Reporter.writeLog("Sweepstakes Daily Limit is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("How It Works");
                }
                else {
                   // scrollToWebElementiOS("How It Works");
                    scrollDown();
                    scrollDown();
                }

                // About This Sweepstakes validation
                waitForElementToAppear(5, sweepstakesAboutThis);
                String sweepstakesAboutText = sweepstakesAboutThis.getText().trim();
                String longDescriptionAPI = response.jsonPath()
                        .getString("find { it.game_slug == 'fifa_2026_p1' }.long_description");
                Assert.assertEquals(sweepstakesAboutText, longDescriptionAPI,
                        "About This Sweepstakes text mismatch between UI and API");
                Reporter.writeLog("About This Sweepstakes text matches API");

                if(config.getPlatform().equalsIgnoreCase("ios")) {
                    //scrollToWebElementiOS("See full terms");
                    scrollDown();
                    scrollDown();
                }
                else{
                    scrollToText("See full terms");
                }

                validateHowItWorksSection(response, "fifa_2026_p1");

                // Wait for legal text element
                waitForElementToAppear(5, sweepstakesLegal);
                String uiLegalText = sweepstakesLegal.getText().trim();

                String apiLegalText = response.jsonPath()
                        .getString("find { it.game_slug == 'fifa_2026_p1' }.how_it_works.legal_text");

                uiLegalText = uiLegalText.replaceAll("\\s+", " ").trim();
                apiLegalText = apiLegalText.replaceAll("\\s+", " ").trim();

                Assert.assertEquals(uiLegalText, apiLegalText,
                        "Legal text mismatch between UI and API");
                Reporter.writeLog("Legal text matches API successfully");

                Assert.assertTrue(showBarcodeButton.isDisplayed(), "Show Barcode button is disabled");
                Reporter.writeLog("RShow Barcode points button is disabled");


            }

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void validateThePurchaseDetailsOnSpeedwaySweepstakesDetailsScreen(String mobNumber) {
        try{
            waitForSeconds(5);
            Response response = consumerAppAPIHandler.getSweepStakesResponse(mobNumber);
            System.out.println("Status _ " + response.getStatusCode());
            Assert.assertEquals(response.getStatusCode(), 200);

            Map<String, Object> game =
                    response.jsonPath()
                            .getMap("find { it.game_slug == 'fifa_2026_p1_spw' }");
            String titleTextAPI =(String) game.get("title");

                waitForElementToAppear(5, sweepstakesTextOnDetailsScreen);
                String sweepstakesText = sweepstakesTextOnDetailsScreen.getText().toLowerCase();
                Assert.assertTrue(sweepstakesText.contains("sweepstakes"),
                        "Expected 'Text should be'" + sweepstakesText + "'");
                Reporter.writeLog("Sweepstakes text is visible");

                //Title validation
                waitForElementToAppear(5, sweepstakesFifaSPWTitle);
                String sweepstakesTitleText = sweepstakesFifaSPWTitle.getText().trim();
                Assert.assertEquals(sweepstakesTitleText, titleTextAPI,
                        "Sweepstakes title mismatch between UI and API");
                Reporter.writeLog("Sweepstakes title text is visible and matches API");

                //Expiry Date validation
                String expiryAPI = response.jsonPath()
                        .getString("find { it.game_slug == 'fifa_2026_p1_spw' }.ends");
                LocalDateTime apiDate = LocalDateTime.parse(expiryAPI);
                String expectedUIText = "Expires " +
                        apiDate.format(DateTimeFormatter.ofPattern("MM/dd/yy"));
                String actualUIText = sweepstakesFifaExpirySpw.getText().trim();
                Assert.assertEquals(actualUIText, expectedUIText,
                        "Expiry date mismatch between API and UI");

                //Total Entries
                waitForElementToAppear(5, sweepstakesTotalEntries);
                String sweepstakesTotalEntriesText = sweepstakesTotalEntries.getText().toLowerCase();
                Assert.assertTrue(sweepstakesTotalEntriesText.contains("0"),
                        "Expected 'Text should be'" + sweepstakesTotalEntriesText + "'");
                Reporter.writeLog("Sweepstakes Total Entries is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("DAILY LIMIT: 10 ENTRIES");
                }
                else {
                    scrollToText("DAILY LIMIT: 10 ENTRIES");
                }

                //Total Entries
                waitForElementToAppear(5, sweepstakesFifaDailyLimit);
                String sweepstakesDailyLimitText = sweepstakesFifaDailyLimit.getText().toLowerCase();
//                Assert.assertTrue(sweepstakesTotalEntriesText.contains("daily limit: 35 entries"),
//                        "Expected 'Text should be'" + sweepstakesDailyLimitText + "'");
                Reporter.writeLog("Sweepstakes Daily Limit is visible");

                if(config.getPlatform().equalsIgnoreCase("android")) {
                    scrollToText("How It Works");
                }
                else {
                    // scrollToWebElementiOS("How It Works");
                    scrollDown();
                    scrollDown();
                }

                // About This Sweepstakes validation
                waitForElementToAppear(5, sweepstakesAboutThis);
                String sweepstakesAboutText = sweepstakesAboutThis.getText().trim();
                String longDescriptionAPI = response.jsonPath()
                        .getString("find { it.game_slug == 'fifa_2026_p1_spw' }.long_description");
                Assert.assertEquals(sweepstakesAboutText, longDescriptionAPI,
                        "About This Sweepstakes text mismatch between UI and API");
                Reporter.writeLog("About This Sweepstakes text matches API");

                if(config.getPlatform().equalsIgnoreCase("ios")) {
                  //  scrollToWebElementiOS("");
                    scrollDown();
                    scrollDown();
                }
                else{
                    scrollToText("See full terms");
                }

                //validateHowItWorksSection(response, "fifa_2026_p1_spw");

                // Wait for legal text element
                waitForElementToAppear(5, sweepstakesLegal);
                String uiLegalText = sweepstakesLegal.getText().trim();

                String apiLegalText = response.jsonPath()
                        .getString("find { it.game_slug == 'fifa_2026_p1_spw' }.how_it_works.legal_text");

                uiLegalText = uiLegalText.replaceAll("\\s+", " ").trim();
                apiLegalText = apiLegalText.replaceAll("\\s+", " ").trim();

                Assert.assertEquals(uiLegalText, apiLegalText,
                        "Legal text mismatch between UI and API");
                Reporter.writeLog("Legal text matches API successfully");

                Assert.assertTrue(showBarcodeButton.isDisplayed(), "Show Barcode button is disabled");
                Reporter.writeLog("Show Barcode points button is disabled");

        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to navigate to Sweepstakes & Giveaways screen" +e.getMessage());
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void validateHowItWorksSection(Response response, String gameSlug) {

        // Get API steps (try new_steps first)
        List<String> apiSteps = response.jsonPath().getList(
                "find { it.game_slug == '" + gameSlug + "' }.how_it_works.new_steps.text"
        );

        // If new_steps not present → fallback to steps[]
        if (apiSteps == null || apiSteps.isEmpty()) {
            apiSteps = response.jsonPath().getList(
                    "find { it.game_slug == '" + gameSlug + "' }.how_it_works.steps"
            );
        }

        Assert.assertNotNull(apiSteps, "API How It Works steps are null for: " + gameSlug);

        // Normalize API text
        List<String> normalizedApiSteps = apiSteps.stream()
                .map(text -> text.replaceAll("\\s+", " ").trim())
                .collect(Collectors.toList());

        // Wait for UI elements
        waitForElementToAppear(5, howItWorks.get(0));

        // Normalize UI text
        List<String> normalizedUITexts = howItWorks.stream()
                .map(e -> e.getText().replaceAll("\\s+", " ").trim())
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());

        // Validate each API step exists in UI
        for (String apiStep : normalizedApiSteps) {

            boolean found = normalizedUITexts.stream()
                    .anyMatch(uiText -> uiText.equals(apiStep));

            Assert.assertTrue(found,
                    "UI does not contain expected How It Works step: \n" + apiStep);
        }

        Reporter.writeLog("How It Works section validated successfully for: " + gameSlug);
    }


    public void userScrollDownAndVerifyActiveAndLockedTilesInRewardTiers() {
        try{
            waitForSeconds(10);
            if(config.getPlatform().equalsIgnoreCase("ios")) {
                scrollToWebElementiOS("lock-icon");
            }
            else{
                scrollToWebElementAndroid("locked");
            }
            if(!lockIconOnRedeem.isEmpty()) {
                Reporter.writeLog("Locked Icon is displayed for product");
            }else{
                Assert.fail("Locked Icon is not displayed for product");
                Reporter.writeLog("Locked Icon is not displayed for product");
            }

            Assert.assertTrue(plusIconForActiveTilesRedeem.isDisplayed(), "Plus Icon is displayed for active product");
            Reporter.writeLog("Plus Icon is displayed for active product");


        } catch (RuntimeException e) {
            Reporter.writeLog("Unable to find the active and locked tiles in Redeem tiers" +e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public void userVerifyMorePointsThanHighestPointsValue() {
        try {
            waitForSeconds(10);
            // Get points text from UI
            String pointsText = availableRedeemPoints.getText();

            // Remove commas and non-numeric characters
            pointsText = pointsText.replaceAll("[^0-9]", "");
            int userAvailablePoints = Integer.parseInt(pointsText);
            int requiredPoints;

            if (config.getAppName().equalsIgnoreCase("7Eleven")) {
                requiredPoints = 5000;
            } else {
                requiredPoints = 202000;
            }

            //Validate user has more than required points
            Assert.assertTrue(userAvailablePoints > requiredPoints,
                    "User does NOT have more than required points. Available: "
                            + userAvailablePoints + " Required: " + requiredPoints);

            Reporter.writeLog("User has more than required points. Available: "
                    + userAvailablePoints);

            scrollDown();
            scrollDown();
            // After scrolling, lock should NOT be displayed
            if(lockIconOnRedeem.isEmpty()){
                Reporter.writeLog("User can see all tiers active without the lock on redemption items.");
            } else {
                Assert.fail("Lock icon still displayed even though user has more than required points.");
            }

        } catch (Exception e) {
            Reporter.writeLog("Unable to validate redeem tiers: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }





}
